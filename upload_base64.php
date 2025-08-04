<?php

$data = json_decode(file_get_contents("php://input"), true);
if (isset($data['file_data']) && isset($data['file_name'])) {
    $fileData = base64_decode($data['file_data']);
    $fileName = basename($data['file_name']);
    
    $uploadDir = "uploads/";
    if (!file_exists($uploadDir)) {
        mkdir($uploadDir, 0777, true);
    }

    $filePath = $uploadDir . $fileName;
    if (file_put_contents($filePath, $fileData)) {
        echo json_encode(["status" => "success", "message" => "File saved!"]);
    } else {
        echo json_encode(["status" => "error", "message" => "Failed to save."]);
    }
} else {
    echo json_encode(["status" => "error", "message" => "Invalid input."]);
}


?>