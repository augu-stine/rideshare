<?php

include 'connection.php'; // Include your DB connection

$driver_id = isset($_POST['driver_id']) ? $_POST['driver_id'] : ''; 
$drive_id = isset($_POST['drive_id']) ? $_POST['drive_id'] : ''; 

if(empty($driver_id) || empty($drive_id)){
    echo json_encode([
        "status" => "error",
        "message" => "Driver ID and Drive ID are required"
    ]);
    exit;
}
$sql = "INSERT INTO tbl_driver_ride_request (drive_id, driver_id, status, requested_at) VALUES 
        ('$drive_id', '$driver_id', 'requested', NOW())";

if(mysqli_query($con, $sql)){
    echo json_encode([
        "status" => "success",
        "message" => "Drive request sent successfully"
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to send ride request: " . mysqli_error($con)
    ]);
}


?>