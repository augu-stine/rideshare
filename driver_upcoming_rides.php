<?php

include 'connection.php'; // Include your DB connection

$driver_id = isset($_POST['driver_id']) ? $_POST['driver_id'] : '';
if(empty($driver_id)){
    echo json_encode([
        "status" => "error",
        "message" => "Driver ID is required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection   
$sql = "SELECT 
    r.id AS ride_id,
    r.vehicle AS vehicle_id,
    v.model_name,
    v.make,
    v.type,
    v.gas,
    r.start,
    r.end,
    r.slat,
    r.slon,
    r.elat,
    r.elon,
    r.date_time,
    r.price,
    r.polyline AS route,
    drr.status,
    drr.requested_at,
    drr.updated_at
FROM tbl_driver_ride_request drr
JOIN tbl_family_ride r ON drr.drive_id = r.id
LEFT JOIN tbl_vehicles v ON r.vehicle = v.id
WHERE drr.driver_id = '$driver_id' AND drr.status = 'accepted' AND r.date_time >= NOW()
ORDER BY drr.requested_at DESC";

if($result = mysqli_query($con, $sql)){
    $requests = [];
    while($row = mysqli_fetch_assoc($result)){
        $requests[] = array(
            'ride_id' => $row['ride_id'],
            'vehicle' => $row['make']." • ".$row['model_name']." • ".$row['type']." • ".$row['gas'],
            'start' => $row['start'],
            'end' => $row['end'],
            'slat' => $row['slat'],
            'slon' => $row['slon'],
            'elat' => $row['elat'],
            'elon' => $row['elon'],
            'route' => $row['route'],
            'date_time' => $row['date_time'],
            'status' => $row['status'],
            'requested_at' => $row['requested_at'],
            'updated_at' => $row['updated_at'],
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
    
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to fetch incoming requests: " . mysqli_error($con)
    ]);
}



?>