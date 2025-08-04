<?php

include 'connection.php'; // Include your DB connection
$uid = isset($_POST['uid']) ? $_POST['uid'] : '1';

$sql = "SELECT * FROM tbl_rider WHERE id = '$uid'";
if ($result = mysqli_query($con, $sql)) {
    if (mysqli_num_rows($result) > 0) {
        $row = mysqli_fetch_assoc($result);
        $rider[] = $row;
        echo json_encode([
            "status" => "success",
            "rider" => $rider
        ]);
    } else {
        echo json_encode([
            "status" => "error",
            "message" => "Rider not found"
        ]);
    }
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch rider profile: " . mysqli_error($con)
    ]);
}


?>