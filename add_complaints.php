<?php

// Include the database connection file
include 'connection.php';

$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
$user_type = isset($_POST['user_type']) ? $_POST['user_type'] : '';
$title = isset($_POST['title']) ? $_POST['title'] : '';
$message = isset($_POST['message']) ? $_POST['message'] : '';

$sql = "INSERT INTO tbl_complaints (uid, user_type, title, message) VALUES ('$uid', '$user_type', '$title', '$message')";

if (mysqli_query($con, $sql)) {
    echo json_encode([
        "status" => "success",
        "message" => "Complaint sent successfully"
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to add complaint: " . mysqli_error($con)
    ]);
}

?>