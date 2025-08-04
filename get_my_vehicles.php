<?php

include 'connection.php'; // Include your DB connection
$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
if(empty($uid)){
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required"
    ]);
    exit;
}   

// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_vehicles WHERE uid = '$uid'";
if($result = mysqli_query($con, $sql)){
    $vehicles = [];
    while($row = mysqli_fetch_assoc($result)){
        $vehicles[] = $row;
    }
    if(mysqli_num_rows($result) == 0){
        echo json_encode([
            "status" => "error",
            "message" => "No vehicles found"
        ]);
        exit;
    } else {
        echo json_encode([
            "status" => "success",
            "vehicles" => $vehicles
        ]);
    }
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch vehicles: " . mysqli_error($con)
    ]);
}


?>