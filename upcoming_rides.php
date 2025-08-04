<?php

include 'connection.php'; // Include your DB connection

$uid = isset($_POST['uid']) ? $_POST['uid'] : ''; // Default to '1' for testing, replace with actual user ID from request
if(empty($uid)){
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required"
    ]);
    exit;
}

// Prepare and execute the SQL statement to prevent SQL injection  
$sql = "SELECT * FROM tbl_riders WHERE rid = '$uid' AND date_time > '$date' ORDER BY date_time DESC";
if($result = mysqli_query($con, $sql)){
    $rides = [];
    while($row = mysqli_fetch_assoc($result)){
        $rides[] = array(
            'id' => $row['id'],
            'rid' => $row['rid'],
            'start' => $row['start'],
            'vehicle_type' => $row['vehicle_type'],
            'end' => $row['end'],
            'slat' => $row['slat'],
            'slon' => $row['slon'],
            'elat' => $row['elat'],
            'elon' => $row['elon'],
            'polyline' => $row['polyline'],
            'date_time' => $row['date_time'],
            'seats' => $row['seats']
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

    mysqli_free_result($result);
    
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch upcoming rides: " . mysqli_error($con)
    ]);
}

?>