<?php

include 'connection.php'; // Include your DB connection
$uid = isset($_POST['uid']) ? $_POST['uid'] :'';
$rid = isset($_POST['rid']) ? $_POST['rid'] :'';
$from_location = isset($_POST['from_loc']) ? $_POST['from_loc'] :'';
$to_location = isset($_POST['to_loc']) ? $_POST['to_loc'] :'';
$slat = isset($_POST['slat']) ? $_POST['slat'] :'';
$slon = isset($_POST['slon']) ? $_POST['slon'] :'';
$elat = isset($_POST['elat']) ? $_POST['elat'] :'';
$elon = isset($_POST['elon']) ? $_POST['elon'] :'';
$route = isset($_POST['polyline']) ? $_POST['polyline'] :'';
$date_time = isset($_POST['date_time']) ? $_POST['date_time'] :'';
$price = isset($_POST['price']) ? $_POST['price'] :'';
// echo $from_location.' '.$to_location.' '.$slat.' '.$slon.' '.$elat.' '.$elon.' '.$route;
if(empty($uid) || empty($rid)){
    echo json_encode([
        "status" => "error",
        "message" => "User ID and Rider ID are required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_riders WHERE id = '$rid'";

if($result = mysqli_query($con, $sql)){
    $row = mysqli_fetch_assoc($result);
    $rider_id = $row['rid'];

    $insert_sql = "INSERT INTO tbl_ride_request (ride_id, rider_id, seeker_id, start, end, slat, slon, elat, elon, polyline, date_time, price, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    $stmt = $con->prepare($insert_sql);
    $status = "pending";
    $stmt->bind_param("sssssssssssss", $rid, $rider_id, $uid, $from_location, $to_location, $slat, $slon, $elat, $elon, $route, $date_time, $price, $status);
    if ($stmt->execute()) {
        echo json_encode([
            "status" => "success",
            "message" => "Ride request sent successfully."
        ]);
    } else {
        echo json_encode([
            "status" => "error",
            "message" => "Failed to send ride request: " . $stmt->error
        ]);
    }
    $stmt->close();     
}else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch rider details: " . mysqli_error($con)
    ]);
}

?>