<?php

include("connection.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    // Get route data from POST
    $rid = isset($_POST['rid']) ? trim($_POST['rid']) : '';
    $vehicle_type = isset($_POST['vehicleType']) ? trim($_POST['vehicleType']) : '';
    $route = isset($_POST['route']) ? trim($_POST['route']) : '';
    $from_location = isset($_POST['from_location']) ? trim($_POST['from_location']) : '';
    $to_location = isset($_POST['to_location']) ? trim($_POST['to_location']) : '';
    $slat = isset($_POST['slat']) ? trim($_POST['slat']) : '';
    $slon = isset($_POST['slon']) ? trim($_POST['slon']) : '';
    $elat = isset($_POST['elat']) ? trim($_POST['elat']) : '';
    $elon = isset($_POST['elon']) ? trim($_POST['elon']) : '';
    $seats = isset($_POST['seats']) ? trim($_POST['seats']) : '';
    $dateTime = isset($_POST['dateTime']) ? trim($_POST['dateTime']) : '';

    // Validate required fields
    if (empty($rid) || empty($vehicle_type) || empty($from_location) || empty($to_location) || empty($slat) || empty($slon) || empty($elat) || empty($elon) || empty($dateTime)) {
        echo "All fields are required.";
        exit;
    }

    if (!empty($route)) {

        $stmt = $con->prepare("INSERT INTO tbl_riders(rid, vehicle_type, start, end, polyline, slat, slon, elat, elon, date_time, seats) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        $stmt->bind_param("sssssssssss", $rid, $vehicle_type, $from_location, $to_location, $route, $slat, $slon, $elat, $elon, $dateTime, $seats);

        if ($stmt->execute()) {
            echo "Route added successfully.";
        } else {
            echo "Error: " . $stmt->error;
        }

        $stmt->close();
    } else {
        echo "Route is required.";
    }
} else {
    echo "Invalid request method.";
}
?>