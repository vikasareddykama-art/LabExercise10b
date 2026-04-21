<%@ page language="java" %>
<html>
<head>
    <title>Student Result Form</title>

    <script>
        function validateForm() {
            let roll = document.forms["f"]["roll"].value;
            let name = document.forms["f"]["name"].value;
            let m1 = document.forms["f"]["m1"].value;
            let m2 = document.forms["f"]["m2"].value;
            let m3 = document.forms["f"]["m3"].value;
            let m4 = document.forms["f"]["m4"].value;
            let m5 = document.forms["f"]["m5"].value;

            if (roll=="" || name=="" || m1=="" || m2=="" || m3=="" || m4=="" || m5=="") {
                alert("All fields are required!");
                return false;
            }

            let marks = [m1,m2,m3,m4,m5];
            for (let i=0;i<marks.length;i++) {
                if (marks[i] < 0 || marks[i] > 100) {
                    alert("Marks must be between 0 and 100");
                    return false;
                }
            }
            return true;
        }
    </script>
</head>
<body>

<h2>Student Marks Entry</h2>

<form name="f" action="ResultServlet" method="post" onsubmit="return validateForm()">

Roll No: <input type="text" name="roll"><br><br>
Name: <input type="text" name="name"><br><br>

Sub1: <input type="number" name="m1"><br><br>
Sub2: <input type="number" name="m2"><br><br>
Sub3: <input type="number" name="m3"><br><br>
Sub4: <input type="number" name="m4"><br><br>
Sub5: <input type="number" name="m5"><br><br>

<input type="submit" value="Calculate Result">

</form>

</body>
</html>