<?php
require_once("Conexion.php");

if (isset($_GET['pepe'])) {
	$id = $_GET['pepe'];
} else{
	$id = $_POST['pepe'];
}

$sql = sprintf("SELECT * FROM proveedor WHERE id_proveedor = '%s'", $id);
$jgcat = mysqli_query($con, $sql);
$rs = mysqli_fetch_assoc($jgcat);

if(isset($_POST['btenv'])){
	$sql = sprintf("UPDATE proveedor SET nombre ='%s',telefono ='%s',mail ='%s',direccion ='%s' WHERE id_proveedor = '%s'",$_POST['txtnom'],
	$_POST['txttel'],$_POST['txtmail'],$_POST['txtdir'], $id);
	//echo $sql;
	$rs1 = mysqli_query($con, $sql) or die("error al actualizar categoria");
	}
?>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>proveedor</title>
	<center><h3>Actualizàcion de proveedor<h3></center>
</head>
<body>
	<table align="center">
		<form action="actproveedor.php" method="post">
			<input type="hidden" name="pepe" value="<?php echo $rs['id_proveedor'];?>">

			<tr>
				<td>Nombre
				<td><input type="text" name="txtnom" value="<?php echo $rs['nombre'];?>">
			<tr>
				<td>Telefono
				<td><input type="text" name="txttel" value="<?php echo $rs['telefono'];?>">
			<tr>
				<td>Email
				<td><input type="text" name="txtmail" value="<?php echo $rs['mail'];?>">
			<tr>
				<td>Direccion
				<td><input type="text" name="txtdir" value="<?php echo $rs['direccion'];?>">
			<tr>
				<td colspan="2">
				<td><input type="submit" name="btenv" value="enviar">
		</form>
	</table>
<br>
<a href="conproveedor.php"> Regresar </a>
</body>
</html>