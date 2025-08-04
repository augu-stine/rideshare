<?php

include 'connection.php'; // Include your DB connection
$uid = $_POST['uid'] ?? '';
if(empty($uid)){
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_ride_request WHERE seeker_id = '$uid' and ( status = 'pending' or status = 'accepted' or status = 'rejected' or status = 'confirmed') ORDER BY date_time DESC";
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
            "message" => "No ride requests found"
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
        "message" => "Failed to fetch ride requests: " . mysqli_error($con)
    ]);
}
mysqli_close($con); // Close the database connection
?>