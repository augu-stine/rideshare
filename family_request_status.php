<?php

include 'connection.php'; // Include your DB connection
$status = isset($_POST['status']) ? $_POST['status'] : '';
$ride_id = isset($_POST['ride_id']) ? $_POST['ride_id'] : '';
$driver_id = isset($_POST['driver_id']) ? $_POST['driver_id'] : '';
if(empty($status) || empty($ride_id) || empty($driver_id)){
    echo json_encode([
        "status" => "error",
        "message" => "Status, Ride ID, and Driver ID are required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "UPDATE tbl_driver_ride_request SET status = '$status' WHERE drive_id = '$ride_id' AND driver_id = '$driver_id'";
if(mysqli_query($con, $sql)){
    if($status == 'accepted'){
        $message = "Request has been accepted.";
    } elseif($status == 'rejected') {
        $message = 'Request has been rejected';
    }

    echo json_encode([
        "status" => "success",
        "message" => $message
    ]);
    exit;
    
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to update ride request status: " . mysqli_error($con)
    ]);
}

?>