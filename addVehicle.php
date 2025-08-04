<?php

include 'connection.php'; // Include your DB connection

$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
$modelName = isset($_POST['modelName']) ? $_POST['modelName'] : '';
$vehicleType = isset($_POST['vehicleType']) ? $_POST['vehicleType'] : '';
$make = isset($_POST['make']) ? $_POST['make'] :'';
$gas = isset($_POST['gas']) ? $_POST['gas'] : '';

if(empty($uid) || empty($modelName) || empty($vehicleType) || empty($make) || empty($gas)){
    echo json_encode([
        "status" => "error",
        "message" => "All fields are required"
    ]);
    exit;
}


$sql = "INSERT INTO tbl_vehicles (uid, model_name, make, type, gas) VALUES ('$uid', '$modelName', '$make', '$vehicleType', '$gas')";
if(mysqli_query($con, $sql)){
    echo json_encode([
        "status" => "success",
        "message" => "Vehicle added successfully"
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to add vehicle: " . mysqli_error($con)
    ]);
}

?>