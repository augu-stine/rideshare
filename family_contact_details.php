<?php

include 'connection.php'; // Include your DB connection
$ride_id = isset($_POST['ride_id']) ? $_POST['ride_id'] : '1';
if(empty($ride_id)){
    echo json_encode([
        "status" => "error",
        "message" => "Ride ID is required"
    ]);
    exit;
}

        $drive_sql = "SELECT * FROM tbl_family_ride WHERE id = '$ride_id'";
         $drive_result = mysqli_query($con, $drive_sql);
        if(mysqli_num_rows($drive_result) > 0){
            $drive_row = mysqli_fetch_assoc($drive_result);
            $family_id = $drive_row['uid'];
        } else {
            echo json_encode([
                "status" => "error",
                "message" => "Family ride details not found"
            ]);
            exit;
        }
        
        // Fetch family contact details
        $contact_sql = "SELECT * FROM tbl_family WHERE id = '$family_id'";
         $contact_result = mysqli_query($con, $contact_sql);
        if(mysqli_num_rows($contact_result) > 0){
            $contact_row = mysqli_fetch_assoc($contact_result);
            $response = [
                "status" => "success",
                "family_contact" => [
                    "name" => $contact_row['name'],
                    "phone" => $contact_row['phone'],
                    "email" => $contact_row['email']
                ]
            ];
        } else {
            $response = [
                "status" => "error",
                "message" => "Family contact details not found"
            ];
        }

echo json_encode($response);


?>