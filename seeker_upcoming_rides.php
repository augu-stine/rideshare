<?php

include 'connection.php'; // Include your DB connection
$uid = isset($_POST['uid']) ? $_POST['uid'] : '';
if(empty($uid)){
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_ride_request WHERE seeker_id = '$uid' AND status = 'confirmed' AND date_time >= '$date' ORDER BY date_time DESC";
if($result = mysqli_query($con, $sql)){
    $rides = [];
    while($row = mysqli_fetch_assoc($result)){

        $rider_id = $row['rider_id'];
        $rider_sql = "SELECT * FROM tbl_rider WHERE id = '$rider_id'";
        $rider_result = mysqli_query($con, $rider_sql);
        $rider_row = mysqli_fetch_assoc($rider_result); 
        $rider_name = $rider_row['name'];
        $rider_phone = $rider_row['phone_number'];

        $rides[] = array(
            'id' => $row['id'],
            'ride_id' => $row['ride_id'],
            'rider_id' => $row['rider_id'],
            'seeker_id' => $row['seeker_id'],
            'rider_name' => $rider_name,
            'rider_phone' => $rider_phone,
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

    mysqli_free_result($result);
    
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch upcoming rides: " . mysqli_error($con)
    ]);
}
?>