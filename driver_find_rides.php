<?php
include 'connection.php';

// Driver's current location (you'll pass this via POST from Android)
$driverLat = isset($_POST['lat']) ? $_POST['lat'] : '9.9540565';
$driverLon = isset($_POST['lon']) ? $_POST['lon'] : '76.2427552';

// Set the search radius (in kilometers)
$radius = 10;

// Haversine formula in SQL
$sql = "
SELECT fr.*, v.model_name,
       (6371 * ACOS(
           COS(RADIANS('$driverLat')) * COS(RADIANS(fr.slat)) *
           COS(RADIANS(fr.slon) - RADIANS('$driverLon')) +
           SIN(RADIANS('$driverLat')) * SIN(RADIANS(fr.slat))
       )) AS distance
FROM tbl_family_ride fr
JOIN tbl_vehicles v ON fr.vehicle = v.id
HAVING distance <= '$radius'
ORDER BY distance ASC";

if($result = mysqli_query($con, $sql)) {
    $rides = [];
    while($row = mysqli_fetch_assoc($result)){
        $rides[] = $row;
    }

    if(mysqli_num_rows($result) == 0){
        echo json_encode([
            "status" => "error",
            "message" => "No rides found within the specified radius"
        ]);
        exit;
    } else {
        echo json_encode([
            "status" => "success",
            "rides" => $rides
        ]);
    }
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch rides: " . mysqli_error($con)
    ]);
}


/* $stmt = $con->prepare($sql);
$stmt->bind_param("dddi", $driverLat, $driverLon, $driverLat, $radius);
$stmt->execute();
$result = $stmt->get_result();

$rides = [];
while ($row = $result->fetch_assoc()) {
    $rides[] = $row;
}

echo json_encode(["rides" => $rides]); */
?>
