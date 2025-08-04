<?php

include 'connection.php'; // Include your DB connection
$email = $_POST['email'] ?? '';
$password = $_POST['password'] ?? '';
if(empty($email) || empty($password)){
    echo json_encode([
        "status" => "error",
        "message" => "Username and password are required"
    ]);
    exit;
}

// Prepare and execute the SQL statement to prevent SQL injection
$sql = "SELECT * FROM tbl_seeker WHERE email = '$email' AND password = '$password'";
//echo $sql;

if($result = mysqli_query($con, $sql)){
    $seeker = [];
    while($row = mysqli_fetch_assoc($result)){
        $seeker[] = $row;
    } 
    if(mysqli_num_rows($result) == 0){
        echo json_encode([
            "status" => "error",
            "message" => "Invalid Credentials"
        ]);
        exit;
    }else {
        $login_status = $seeker[0]['status'];
        if($login_status == 'Accepted'){
            // If login is successful, return the seeker data
            echo json_encode([
            "status" => "success",
            "seeker" => $seeker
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
        
    }

    mysqli_free_result($result);
    
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed please try again"
    ]);
}

?>