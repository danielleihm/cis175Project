<!DOCTYPE html>
<html>
<head>
    <title>Adoption Application</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<h1>Animal Adoption Application</h1>

<form action="AdoptionServlet" method="post">

    <label>Name:</label>
    <input type="text" name="name">
    <br><br>

    <label>Email:</label>
    <input type="text" name="email">
    <br><br>

    <label>Phone:</label>
    <input type="text" name="phone">
    <br><br>

    <label>Preferred Pet:</label>
    <input type="text" name="pet">
    <br><br>

    <label>Do you have children?</label>
    <select name="children">
        <option value="Yes">Yes</option>
        <option value="No">No</option>
    </select>
    <br><br>

    <label>Do you have other pets?</label>
    <select name="otherPets">
        <option value="Yes">Yes</option>
        <option value="No">No</option>
    </select>
    <br><br>

    <label>Home Size:</label>
    <select name="homeSize">
        <option value="Apartment">Apartment</option>
        <option value="Small House">Small House</option>
        <option value="Large House">Large House</option>
    </select>
    <br><br>

    <button type="submit">
        Submit Application
    </button>

</form>

</body>
</html>