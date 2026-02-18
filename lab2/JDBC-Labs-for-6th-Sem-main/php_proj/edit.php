<?php
include 'db.php';
$id = $_GET['id'];

$result = mysqli_query($conn, "SELECT * FROM students WHERE id=$id");
$row = mysqli_fetch_assoc($result);

if (isset($_POST['update'])) {
    $name  = $_POST['name'];
    $email = $_POST['email'];
    $age   = $_POST['age'];

    mysqli_query($conn,
        "UPDATE students SET
         name='$name', email='$email', age='$age'
         WHERE id=$id"
    );
    header("Location: index.php");
}
?>

<form method="post">
    <link rel="stylesheet" href="style.css">

    Name: <input type="text" name="name" value="<?= $row['name']; ?>"><br><br>
    Email: <input type="email" name="email" value="<?= $row['email']; ?>"><br><br>
    Age: <input type="number" name="age" value="<?= $row['age']; ?>"><br><br>
    <button name="update">Update</button>
</form>
