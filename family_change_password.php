<?php

include 'connection.php'; // Include your DB connection

$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
$password = isset($_POST['password']) ? $_POST['password'] : '';

if ($uid && $password) {
    $sql = "UPDATE tbl_family SET password = '$password' WHERE id = '$uid'";
    
    if (mysqli_query($con, $sql)) {
        echo json_encode([
            "status" => "success",
            "message" => "Password changed successfully"
        ]);
    } else {
        echo json_encode([
            "status" => "error",
            "message" => "Failed to change password: " . mysqli_error($con)
        ]);
    }
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Invalid input"
    ]);
}

?>