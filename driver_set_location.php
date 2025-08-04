<?php

include 'connection.php'; // Include your DB connection
$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
$lat = isset($_POST['lat']) ? $_POST['lat'] : '';
$lng = isset($_POST['lng']) ? $_POST['lng'] : '';
$city = isset($_POST['city']) ? $_POST['city'] : '';

if(empty($uid) || empty($lat) || empty($lng)){
    echo json_encode([
        "status" => "error",
        "message" => "User ID, Latitude, and Longitude are required"
    ]);
    exit;
}

$sql = "UPDATE tbl_driver SET lat = '$lat', lng = '$lng', location = '$city' WHERE id = '$uid'";
if(mysqli_query($con, $sql)){
    echo json_encode([
        "status" => "success",
        "message" => "Location updated successfully"
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to update location: " . mysqli_error($con)
    ]);
}

?>