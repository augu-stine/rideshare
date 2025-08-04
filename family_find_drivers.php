<?php

include 'connection.php'; // Include your DB connection

$rideId = isset($_POST['ride_id']) ? $_POST['ride_id'] : '';
if(empty($rideId)){
    echo json_encode([
        "status" => "error",
        "message" => "Ride ID is required"
    ]);
    exit;
}

$radius = 5;   // search radius in kilometers

// Step 1: Get the ride's starting lat/lon
$rideStmt = $con->prepare("SELECT slat, slon FROM tbl_family_ride WHERE id = ?");
$rideStmt->bind_param("s", $rideId);
$rideStmt->execute();
$rideResult = $rideStmt->get_result();

if ($rideRow = $rideResult->fetch_assoc()) {
    $slat = $rideRow['slat'];
    $slon = $rideRow['slon'];

    // Step 2: Use Haversine formula to find nearby drivers
    $stmt = $con->prepare("
        SELECT *, 
        (6371 * ACOS(
            COS(RADIANS(?)) * COS(RADIANS(lat)) * 
            COS(RADIANS(lng) - RADIANS(?)) + 
            SIN(RADIANS(?)) * SIN(RADIANS(lat))
        )) AS distance 
        FROM tbl_driver 
        HAVING distance < ? 
        ORDER BY distance ASC
    ");
    $stmt->bind_param("dddi", $slat, $slon, $slat, $radius);
    $stmt->execute();
    $result = $stmt->get_result();

    $nearbyDrivers = [];
    while ($row = $result->fetch_assoc()) {
        $nearbyDrivers[] = $row;
    }

    // Output or further processing
    echo json_encode([
        "status" => "success",
        "drivers" => $nearbyDrivers
    ]);

} else {
    echo "Ride not found.";
}



?>