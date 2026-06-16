<?php
require_once("Conexion.php");

if (isset($_GET['pepe'])) {
	$id = $_GET['pepe'];
} else{
	$id = $_POST['pepe'];
}

$sql = sprintf("SELECT * FROM tipo_usuario WHERE id_tipo = '%s'", $id);
$jgcat = mysqli_query($con, $sql);
$rs = mysqli_fetch_assoc($jgcat);

if(isset($_POST['btenv'])){
	$sql = sprintf("UPDATE tipo_usuario SET nombre_rol ='%s' WHERE id_tipo = '%s'",$_POST['txtnom'], $id);
	//echo $sql;
	$rs1 = mysqli_query($con, $sql) or die("error al actualizar tipo de usuario");
	}
?>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>tipo de usuario</title>
	<center><h3>Actualizàcion de tipo de usuario<h3></center>
</head>
<body>
	<table align="center">
		<form action="acttipo.php" method="post">
			<input type="hidden" name="pepe" value="<?php echo $rs['id_tipo'];?>">

			<tr>
				<td>Nombre
				<td><input type="text" name="txtnom" value="<?php echo $rs['nombre_rol'];?>">
			<tr>
				<td colspan="2">
				<td><input type="submit" name="btenv" value="enviar">
		</form>
	</table>
<br>
<a href="contipo.php"> Regresar </a>
</body>
</html>