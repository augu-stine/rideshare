<?php

include 'connection.php'; // Include your DB connection
$ride_id = isset($_POST['ride_id']) ? $_POST['ride_id'] : '';

if(empty($ride_id)){
    echo json_encode([
        "status" => "error",
        "message" => "Ride ID is required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "UPDATE tbl_ride_request SET status = 'confirmed' WHERE id = '$ride_id'";
if(mysqli_query($con, $sql)){
    echo json_encode([
        "status" => "success",
        "message" => "Ride confirmed successfully."
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to confirm ride: " . mysqli_error($con)
    ]);
}


?>