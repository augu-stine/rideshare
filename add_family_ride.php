<?php

include 'connection.php'; // Include your DB connection
$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
$polyline = isset($_POST['route']) ? $_POST['route'] : '';
$vehicle = isset($_POST['vehicle']) ? $_POST['vehicle'] : '';
$start = isset($_POST['from_location']) ? $_POST['from_location'] : '';
$end = isset($_POST['to_location']) ? $_POST['to_location'] : '';
$slat = isset($_POST['slat']) ? $_POST['slat'] : '';
$slon = isset($_POST['slon']) ? $_POST['slon'] : '';
$elat = isset($_POST['elat']) ? $_POST['elat'] : '';
$elon = isset($_POST['elon']) ? $_POST['elon'] : '';
$date_time = isset($_POST['dateTime']) ? $_POST['dateTime'] : '';
$price = isset($_POST['price']) ? $_POST['price'] : '';

$sql = "INSERT INTO tbl_family_ride (uid, vehicle, start, end, polyline, slat, slon, elat, elon, date_time, price) VALUES ('$uid', '$vehicle', '$start', '$end', '$polyline', '$slat', '$slon', '$elat', '$elon', '$date_time', '$price')";
if(mysqli_query($con, $sql)){
    echo json_encode([
        "status" => "success",
        "message" => "Family ride added successfully"
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to add family ride: " . mysqli_error($con)
    ]);
}

?>