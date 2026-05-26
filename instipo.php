<?php
require_once("Conexion.php");

if(isset($_POST['btenv'])){
	$sql = sprintf("INSERT INTO tipo_usuario(nombre_rol) VALUES ('%s')",$_POST['txtn']);
	echo $sql;
	$rs = mysqli_query($con, $sql) or die("error al crear tipo");

}


?>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>tipo de usuario</title>
	<center><h3>Creación de tipo de usuario<h3></center>
</head>
<body>
	<table>
		<form action="instipo.php" method="post">
			<tr>
				<td>tipo de usuario
				<td><input type="text" name="txtn">
			<tr>
				<td colspan="2">
				<td><input type="submit" name="btenv" value="enviar">
		</form>
	</table>
</body>
</html>




0