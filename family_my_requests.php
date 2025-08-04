<?php

include 'connection.php';

$driveId = isset($_POST['ride_id']) ? $_POST['ride_id'] : '';
if(empty($driveId)){
    echo json_encode([
        "status" => "error",
        "message" => "Drive ID is required"
    ]);
    exit;
}

$radius = 50;  // Set radius high if you want the exact driver regardless of distance

// Step 1: Get ride_id and driver_id from tbl_driver_ride_request
$rideReqStmt = $con->prepare("SELECT driver_id, drive_id, status FROM tbl_driver_ride_request WHERE drive_id = ? AND status = 'requested'");
$rideReqStmt->bind_param("i", $driveId);

if ($rideReqStmt->execute()) {

    $rideReqResult = $rideReqStmt->get_result();

    if(mysqli_num_rows( $rideReqResult ) < 1){
        echo json_encode([
            "status" => "error",
            "message" => "No ride requests found"
        ]);
        exit;
    }
    
    while($rideReqRow = $rideReqResult->fetch_assoc()){
        $driver_id = $rideReqRow['driver_id'];
        $ride_id = $rideReqRow['drive_id'];
        $status = $rideReqRow['status'];

        // Step 2: Get slat and slon from tbl_family_ride using ride_id
        $rideStmt = $con->prepare("SELECT slat, slon FROM tbl_family_ride WHERE id = ?");
        $rideStmt->bind_param("i", $ride_id);
        $rideStmt->execute();
        $rideResult = $rideStmt->get_result();

        if ($rideRow = $rideResult->fetch_assoc()) {
            $slat = $rideRow['slat'];
            $slon = $rideRow['slon'];

            // Step 3: Get driver details and distance using Haversine
            $stmt = $con->prepare("
                SELECT d.*, 
                (6371 * ACOS(
                    COS(RADIANS(?)) * COS(RADIANS(d.lat)) * 
                    COS(RADIANS(d.lng) - RADIANS(?)) + 
                    SIN(RADIANS(?)) * SIN(RADIANS(d.lat))
                )) AS distance 
                FROM tbl_driver d
                WHERE d.id = ?
                HAVING distance < ?
            ");
            $stmt->bind_param("dddii", $slat, $slon, $slat, $driver_id, $radius);
            $stmt->execute();
            $result = $stmt->get_result();

            $driver = [];
            while ($driverRow = $result->fetch_assoc()) {
                $driverRow['status'] = $status; // Include the status from ride request
                $driver[] = $driverRow;
                
            }
            echo json_encode([
                    "status" => "success",
                    "driver" => $driver
                ]);

        } else {
            echo json_encode([
                "status" => "error",
                "message" => "Ride not found"
            ]);
        }
    }

} else {
    echo json_encode([
        "status" => "error",
        "message" => "Drive request not found"
    ]);
}


?>