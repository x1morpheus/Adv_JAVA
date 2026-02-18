<?php include 'db.php'; ?>


<?php
if (isset($_POST['submit'])) {
    $name  = $_POST['name'];
    $email = $_POST['email'];
    $age   = $_POST['age'];

    $query = "INSERT INTO students (name, email, age)
              VALUES ('$name', '$email', '$age')";

    mysqli_query($conn, $query);
    header("Location: index.php");
}
?>

<form method="post">
    <link rel="stylesheet" href="style.css">

    Name: <input type="text" name="name" required><br><br>
    Email: <input type="email" name="email" required><br><br>
    Age: <input type="number" name="age" required><br><br>
    <button type="submit" name="submit">Add Student</button>
</form>
