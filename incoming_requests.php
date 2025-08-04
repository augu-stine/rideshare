<?php

include 'connection.php'; // Include your DB connection
$ride_id = isset($_POST['ride_id']) ? $_POST['ride_id'] : '';

if(empty($ride_id)){
    echo json_encode([
        "status" => "error",
        "message" => "Ride ID is required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_ride_request WHERE ride_id = '$ride_id' AND status = 'pending' ORDER BY date_time DESC";
if($result = mysqli_query($con, $sql)){
    $requests = [];
    while($row = mysqli_fetch_assoc($result)){
        $requests[] = array(
            'id' => $row['id'],
            'ride_id' => $row['ride_id'],
            'rider_id' => $row['rider_id'],
            'seeker_id' => $row['seeker_id'],
            'start' => $row['start'],
            'end' => $row['end'],
            'slat' => $row['slat'],
            'slon' => $row['slon'],
            'elat' => $row['elat'],
            'elon' => $row['elon'],
            'polyline' => $row['polyline'],
            'date_time' => $row['date_time'],
            'status' => $row['status'],
            'price' => $row['price']
        );
    } 
    if(mysqli_num_rows($result) == 0){
        echo json_encode([
            "status" => "error",
            "message" => "No incoming requests found"
        ]);
        exit;
    }else {
        echo json_encode([
            "status" => "success",
            "requests" => $requests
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