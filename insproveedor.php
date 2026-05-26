<?php
require_once("Conexion.php");

if(isset($_POST['btenv'])){
	$sql = sprintf("INSERT INTO proveedor(nombre, telefono, mail, direccion) VALUES ('%s','%s','%s','%s')",
		$_POST['txtnom'],$_POST['txttel'],$_POST['txtmai'],$_POST['txtdir'] );
	//echo $sql;
	$rs = mysqli_query($con, $sql) or die("error al crear proveedor");

	}
?>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>proveedor</title>
	<center><h3>Creación de Proveedor<h3></center>
</head>
<body>
	<table>
		<form action="insproveedor.php" method="post">
			<tr>
				<td>Nombre
				<td><input type="text" name="txtnom">
					<tr>
				<td>telefono
				<td><input type="text" name="txttel">
					<tr>
				<td>mail
				<td><input type="text" name="txtmai">
					<tr>
				<td>Dirección
				<td><input type="text" name="txtdir">	
			<tr>
				<td colspan="4">
				<td><input type="submit" name="btenv" value="enviar">
		</form>
	</table>
</body>
</html>