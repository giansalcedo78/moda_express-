<?php
require_once("Conexion.php");

if (isset($_GET['pepe'])) {
	$id = $_GET['pepe'];
} else{
	$id = $_POST['pepe'];
}

$sql = sprintf("SELECT * FROM categoria WHERE id_categoria = '%s'", $id);
$jgcat = mysqli_query($con, $sql);
$rs = mysqli_fetch_assoc($jgcat);

if(isset($_POST['btenv'])){
	$sql = sprintf("UPDATE categoria SET nomc ='%s' WHERE id_categoria = '%s'",$_POST['txtnom'], $id);
	//echo $sql;
	$rs1 = mysqli_query($con, $sql) or die("error al actualizar categoria");
	}
?>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Categoria</title>
	<center><h3>Actualizàcion de categorias<h3></center>
</head>
<body>
	<table align="center">
		<form action="actcategoria.php" method="post">
			<input type="hidden" name="pepe" value="<?php echo $rs['id_categoria'];?>">

			<tr>
				<td>Nombre
				<td><input type="text" name="txtnom" value="<?php echo $rs['nomc'];?>">
			<tr>
				<td colspan="2">
				<td><input type="submit" name="btenv" value="enviar">
		</form>
	</table>
<br>
<a href="concategoria.php"> Regresar </a>
</body>
</html>