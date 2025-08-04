<?php

// header('Content-Type: application/json');
include 'connection.php'; // Include your DB connection


$sql = "SELECT polyline FROM tbl_riders";
$result = $con->query($sql);
while ($row = $result->fetch_assoc()) {
    // echo decodePolyline($row['route']);
    // $decoded = decodePolyline($row['polyline']);
    $decoded = decodePolyline($row['polyline']);
    $allRoutes[][] = $decoded;
}

echo json_encode([
    "status" => "success",
    "routes" => $allRoutes
]);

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