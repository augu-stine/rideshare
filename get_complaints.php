<?php

// Include the database connection file
include 'connection.php';
$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
$user_type = isset($_POST['user_type']) ? $_POST['user_type'] : '';

$sql = "SELECT * FROM tbl_complaints WHERE uid = '$uid' AND user_type = '$user_type' ORDER BY id DESC";
if($result = mysqli_query($con, $sql)) {
    $complaints = [];
    while ($row = mysqli_fetch_assoc($result)) {
        $complaints[] = $row;
    }
    echo json_encode([
        "status" => "success",
        "data" => $complaints
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to retrieve complaints: " . mysqli_error($con)
    ]);
}


?>