<?php

include 'connection.php'; // Include your DB connection
$uid = isset($_POST['uid']) ? $_POST['uid'] : '1';
// Check if the user ID is provided
if(empty($uid)){
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_family WHERE id = '$uid'";
if ($result = mysqli_query($con, $sql)) {
    if (mysqli_num_rows($result) > 0) {
        $row = mysqli_fetch_assoc($result);
        $family[] = $row;
        echo json_encode([
            "status" => "success",
            "family" => $family
        ]);
    } else {
        echo json_encode([
            "status" => "error",
            "message" => "Driver not found"
        ]);
    }
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch driver profile: " . mysqli_error($con)
    ]);
}


?>