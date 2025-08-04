<?php

date_default_timezone_set('Asia/Kolkata'); // Set the default timezone

// Database connection
$con = mysqli_connect("localhost", "root", "", "rideshare");
if (!$con) {
    die("Connection failed: " . mysqli_connect_error());
}

// Set the character set to UTF-8
mysqli_set_charset($con, "utf8");

// Check if the connection was successful
if ($con) {
    // echo "Connected successfully";
} else {
    echo "Connection failed: " . mysqli_connect_error();
}

$date = date('Y-m-d H:i:s'); // Get the current date and time
if (!$date) {
    echo "Error getting date: " . mysqli_error($con);
} else {
    // echo "Current date and time: " . $date;
}
?>