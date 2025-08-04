<?php

include 'connection.php'; // Include your DB connection

$name = $_POST['name'] ?? '';
$email = $_POST['email'] ?? '';
$phone = $_POST['phone'] ?? '';
$password = $_POST['password'] ?? '';
$license = $_POST['license'] ?? '';
$aadhaar = $_POST['aadhaar'] ?? '';

$license_file = $_POST['license_file'] ?? '';
$aadhaar_file = $_POST['aadhaar_file'] ?? '';

$fileLicence = base64_decode($license_file);
$fileAadhaar = base64_decode($aadhaar_file);

$fileNameLicence = $phone."_licence.".pathinfo(basename($license), PATHINFO_EXTENSION);
$fileNameAadhaar = $phone."_aadhaar.".pathinfo(basename($aadhaar), PATHINFO_EXTENSION);

$uploadDir = "backend/media/";
$folder = "rider/";
$DIR = $uploadDir . $folder;
if (!file_exists($DIR)) {
    mkdir($uploadDir, 0777, true);
}

$filePathLicence = $DIR . $fileNameLicence;
if (file_put_contents($filePathLicence, $fileLicence)) {
} else {
    echo json_encode(["status" => "error", "message" => "Failed to save."]);
    exit;
}

$filePathAadhaar = $DIR . $fileNameAadhaar;
if (file_put_contents($filePathAadhaar, $fileAadhaar)) {
} else {
    echo json_encode(["status" => "error", "message" => "Failed to save."]);
    exit;
}


$Licence = $folder.$fileNameLicence;
$Aadhaar = $folder.$fileNameAadhaar;

$sql = "INSERT INTO tbl_rider (name, email, phone_number, password, license, aadhaar) VALUES ('$name', '$email', '$phone', '$password', '$Licence', '$Aadhaar')";
if(mysqli_query($con, $sql)){
    echo json_encode([
        "status" => "success",
        "message" => "Rider registered successfully"
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to register rider: " . mysqli_error($con)
    ]);
}

?>