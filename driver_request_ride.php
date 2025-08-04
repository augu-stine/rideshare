<?php

include 'connection.php'; // Include your DB connection
$driveId = isset($_POST['drive_id']) ? $_POST['drive_id'] : '';
$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
if(empty($driveId) || empty($uid)){
    echo json_encode([
        "status" => "error",
        "message" => "Drive ID and User ID are required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "INSERT INTO tbl_driver_ride_request (drive_id, driver_id, status, requested_at) VALUES ('$driveId', '$uid', 'requested', NOW())";
// echo $sql;

if(mysqli_query($con, $sql)){
    echo json_encode([
        "status" => "success",
        "message" => "Ride request sent successfully."
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to send ride request: " . mysqli_error($con)
    ]);
}


?>