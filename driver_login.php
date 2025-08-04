<?php

include 'connection.php'; // Include your DB connection
$username = $_POST['email'] ?? '';
$password = $_POST['password'] ?? '';
if(empty($username) || empty($password)){
    echo json_encode([
        "status" => "error",
        "message" => "Username and password are required"
    ]);
    exit;
}
if(empty($username) || empty($password)){
    echo json_encode([
        "status" => "error",
        "message" => "Username and password are required"
    ]);
    exit;
}
// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_driver WHERE email = '$username' AND password = '$password'";
//echo $sql;

if($result = mysqli_query($con, $sql)){
    $driver = [];
    while($row = mysqli_fetch_assoc($result)){
        $driver[] = $row;
    } 
    if(mysqli_num_rows($result) == 0){
        echo json_encode([
            "status" => "error",
            "message" => "Invalid Credentials"
        ]);
        exit;
    }else {
        $login_status = $driver[0]['status'];
        if($login_status == 'Accepted'){
            // If login is successful, return the driver data
            echo json_encode([
                "status" => "success",
                "driver" => $driver
            ]);
            exit;
        }else if($login_status == 'Rejected'){
            echo json_encode([
                "status" => "error",
                "message" => "Your account has been rejected. Please contact support."
            ]);
            exit;
        }else if($login_status == 'Pending'){
            echo json_encode([
                "status" => "error",
                "message" => "Your account is pending approval. Please wait for confirmation."
            ]);
            exit;
        }
        /* echo json_encode([
            "status" => "success",
            "driver" => $driver
        ]); */
    }

    mysqli_free_result($result);
    
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed please try again"
    ]);
}

?>