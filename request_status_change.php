<?php

include 'connection.php'; // Include your DB connection

$request_id = isset($_POST['request_id']) ? $_POST['request_id'] : '';
$status = isset($_POST['status']) ? $_POST['status'] : '';
if(empty($request_id) || empty($status)){
    echo json_encode([
        "status" => "error",
        "message" => "Request ID and status are required"
    ]);
    exit;
}

// Prepare and execute the SQL statement to prevent SQL injection
$sql = "UPDATE tbl_ride_request SET status = '$status' WHERE id = '$request_id'";
if(mysqli_query($con, $sql)){
    if(mysqli_affected_rows($con) > 0){
        echo json_encode([
            "status" => "success",
            "message" => "Request status updated successfully"
        ]);
    } else {
        echo json_encode([
            "status" => "error",
            "message" => "No request found with the given ID or status is already set"
        ]);
    }
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to update request status: " . mysqli_error($con)
    ]);
}

?>