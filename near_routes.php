<?php

include 'connection.php';

header('Content-Type: application/json');

$route = isset($_POST['route']) ? $_POST['route'] : ''; // Polyline encoded route from frontend
$date_time = isset($_POST['date_time']) ? $_POST['date_time'] : '';
$seekerRoute = decodePolyline($route); // or from frontend

$matchingRiders = [];

$sql = "SELECT * FROM tbl_riders WHERE DATE(date_time) = DATE('$date_time')"; // Fetch riders with rides on the specified date_time
if($result = $con->query($sql)) {
    if ($result->num_rows == 0) {
        echo json_encode([
            "status"=> "error",
            "message" => "No rides found"
        ]);
    }else
    {
        while ($row = $result->fetch_assoc()) { 
            $riderRoute = decodePolyline($row['polyline']); // decoded format in DB (as JSON array)
            if (isRouteMatching($seekerRoute, $riderRoute)) {
                $matchingRiders[] = $row; // collect matching route IDs
            }
        }
        
        echo json_encode([
            "status" => "success",
            "matches" => $matchingRiders
        ]);
    }
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Database query failed:" .  $con->error
    ]);
}

// Fetch all riders and their routes
/* $result = $con->query($sql);
while ($row = $result->fetch_assoc()) {
    
    $riderRoute = decodePolyline($row['polyline']); // decoded format in DB (as JSON array)
    
    if (isRouteMatching($seekerRoute, $riderRoute)) {
         $matchingRiders[] = $row; // collect matching route IDs
    }
}
 */

// Haversine formula to calculate distance between two lat/lng points
function haversineDistance($lat1, $lon1, $lat2, $lon2) {
    $earthRadius = 6371000; // meters
    $lat1 = deg2rad($lat1);
    $lon1 = deg2rad($lon1);
    $lat2 = deg2rad($lat2);
    $lon2 = deg2rad($lon2);

    $dLat = $lat2 - $lat1;
    $dLon = $lon2 - $lon1;

    $a = sin($dLat/2) * sin($dLat/2) +
         cos($lat1) * cos($lat2) *
         sin($dLon/2) * sin($dLon/2);
    $c = 2 * atan2(sqrt($a), sqrt(1-$a));
    return $earthRadius * $c;
}

// Compare seeker polyline with one rider polyline
function isRouteMatching($seekerRoute, $riderRoute, $tolerance = 100, $requiredMatchRatio = 0.8) {
    $matchCount = 0;

    foreach ($seekerRoute as $seekerPoint) {
        foreach ($riderRoute as $riderPoint) {
            $distance = haversineDistance($seekerPoint['lat'], $seekerPoint['lng'], $riderPoint['lat'], $riderPoint['lng']);
            if ($distance <= $tolerance) {
                $matchCount++;
                break; // Go to next seeker point once a match is found
            }
        }
    }

    $matchRatio = $matchCount / count($seekerRoute);
    return $matchRatio >= $requiredMatchRatio;
}

function decodePolyline($encoded) {
    $points = [];
    $index = $lat = $lng = 0;

    while ($index < strlen($encoded)) {
        $result = 1; $shift = 0;
        do {
            $b = ord($encoded[$index++]) - 63 - 1;
            $result += $b << $shift;
            $shift += 5;
        } while ($b >= 0x1f);
        $lat += ($result & 1) ? ~($result >> 1) : ($result >> 1);

        $result = 1; $shift = 0;
        do {
            $b = ord($encoded[$index++]) - 63 - 1;
            $result += $b << $shift;
            $shift += 5;
        } while ($b >= 0x1f);
        $lng += ($result & 1) ? ~($result >> 1) : ($result >> 1);

        $points[] = ['lat' => $lat * 1e-5, 'lng' => $lng * 1e-5];
    }

    return $points;
}


?>