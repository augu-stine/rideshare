<?php

include 'connection.php'; // Include your DB connection

$ride_id = isset($_POST['ride_id']) ? $_POST['ride_id'] : '';
$rider_id = isset($_POST['rider_id']) ? $_POST['rider_id'] : '';

if(empty($ride_id)){
    echo json_encode([
        "status" => "error",
        "message" => "Ride ID is required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_ride_request WHERE rider_id = '$rider_id' AND ride_id = '$ride_id' AND status = 'confirmed' ORDER BY date_time DESC";
if($result = mysqli_query($con, $sql)){
    $requests = [];
    while($row = mysqli_fetch_assoc($result)){
        $seeker_id = $row['seeker_id'];
        $seeker_sql = "SELECT * FROM tbl_seeker WHERE id = '$seeker_id'";
        $seeker_result = mysqli_query($con, $seeker_sql);
        $seeker_row = mysqli_fetch_assoc($seeker_result);
        $requests[] = array(
            'id' => $row['id'],
            'ride_id' => $row['ride_id'],
            'rider_id' => $row['rider_id'],
            'seeker_id' => $row['seeker_id'],
            'seeker_name' => $seeker_row['name'],
            'seeker_phone' => $seeker_row['phone'],
            'start' => $row['start'],
            'end' => $row['end'],
            'slat' => $row['slat'],
            'slon' => $row['slon'],
            'elat' => $row['elat'],
            'elon' => $row['elon'],
            'polyline' => $row['polyline'],
            'date_time' => $row['date_time']
        );
        
    } 
    if(mysqli_num_rows($result) == 0){
        echo json_encode([
            "status" => "error",
            "message" => "No incoming requests found  ".$ride_id." :: ".$rider_id
        ]);
        exit;
    }else {
        echo json_encode([
            "status" => "success",
            "companions" => $requests
        ]);
    }

    mysqli_free_result($result);
    
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch incoming requests: " . mysqli_error($con)
    ]);
}

?>