<?php

// Include the database connection file
include 'connection.php';   

$uid =  isset($_POST['uid']) ? $_POST['uid'] : '';
$feedback = isset($_POST['feedback']) ? $_POST['feedback'] : '';
$user_type = isset($_POST['user_type']) ? $_POST['user_type'] : '';

$sql = "INSERT INTO tbl_feedback (uid, user_type, feedback) VALUES ('$uid', '$user_type', '$feedback')";
if (mysqli_query($con, $sql)) {
    echo json_encode([
        "status" => "success",
        "message" => "Feedback sent successfully"
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to sent feedback: " . mysqli_error($con)
    ]);
}

?>