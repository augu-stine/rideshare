<?php

include 'connection.php'; // Include your DB connection

$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
// Check if the user ID is provided
if(empty($uid)){
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required"
    ]);
    exit;
}

// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT fr.*, v.model_name FROM tbl_family_ride fr LEFT JOIN tbl_vehicles v ON fr.vehicle = v.id WHERE fr.uid = '$uid' AND fr.date_time > NOW() ORDER BY fr.date_time ASC";
if($result = mysqli_query($con, $sql)){
    $rides = [];
    while($row = mysqli_fetch_assoc($result)){
        $rides[] = array(
            'id' => $row['id'],
            'uid' => $row['uid'],
            'vehicle' => $row['vehicle'],
            'model_name' => $row['model_name'],
            'start' => $row['start'],
            'end' => $row['end'],
            'slat' => $row['slat'],
            'slon' => $row['slon'],
            'elat' => $row['elat'],
            'elon' => $row['elon'],
            'polyline' => $row['polyline'],
            'date_time' => $row['date_time'],
            'price' => $row['price']
        );
    } 
    if(mysqli_num_rows($result) == 0){
        echo json_encode([
            "status" => "error",
            "message" => "No upcoming rides found"
        ]);
        exit;
    }else {
        echo json_encode([
            "status" => "success",
            "rides" => $rides
        ]);
    }
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch upcoming rides: " . mysqli_error($con)
    ]);
}

?>