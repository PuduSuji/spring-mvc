<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Employee Leave Application</h1>
<form action="leave" method="post">
   <label>Employee id :</label><br>
   <input  type="text" name="id"><br><br>
   <label>Leave type :</label><br>
   <input  type="text" name="leavetype"><br><br>
   <label>Start Date :</label><br>
   <input  type="date" name="startdate"><br><br>
   <label>End Date :</label><br>
   <input  type="date" name="enddate"><br><br>
   <label>Reason :</label><br>
   <input  type="text" name="reason"><br><br>
   
   <button type="submit">Submit</button>
   </form>
</body>
</html>