<?php

include 'connection.php'; // Include your DB connection

$name = $_POST['name'] ?? '';
$email = $_POST['email'] ?? '';
$phone = $_POST['phone'] ?? '';
$password = $_POST['password'] ?? '';
$aadhaar = $_POST['aadhaar'] ?? '';

$aadhaar_file = $_POST['aadhaar_file'] ?? '';
$fileAadhaar = base64_decode($aadhaar_file);
$fileNameAadhaar = $phone."_seeker_aadhaar.".pathinfo(basename($aadhaar), PATHINFO_EXTENSION);

$uploadDir = "backend/media/";
$folder = "seeker/";
$DIR = $uploadDir . $folder;

if (!file_exists($DIR)) {
    mkdir($uploadDir, 0777, true);
}

$filePathAadhaar = $DIR . $fileNameAadhaar;
if (file_put_contents($filePathAadhaar, $fileAadhaar)) {
} else {
    echo json_encode(["status" => "error", "message" => "Failed to save."]);
    exit;
}

$Aadhaar = $folder.$fileNameAadhaar;


$sql = "INSERT INTO tbl_seeker (name, email, phone, password, aadhaar) VALUES 
                               ('$name', '$email', '$phone', '$password', '$Aadhaar')";
if(mysqli_query($con, $sql)){
    echo json_encode([
        "status" => "success",
        "message" => "Registered successfully"
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to register: " . mysqli_error($con)
    ]);
}

?>