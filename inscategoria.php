<?php
require_once("Conexion.php");

if(isset($_POST['btenv'])){
	$sql = sprintf("INSERT INTO categoria(nomc) VALUES ('%s')",$_POST['txtnom']);
	//echo $sql;
	$rs = mysqli_query($con, $sql) or die("error al crear categoria");

}


?>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Categoria</title>
	<center><h3>Creación de categorias<h3></center>
</head>
<body>
	<table>
		<form action="inscategoria.php" method="post">
			<tr>
				<td>Nombre
				<td><input type="text" name="txtnom">
			<tr>
				<td colspan="2">
				<td><input type="submit" name="btenv" value="enviar">
		</form>
	</table>
</body>
</html>