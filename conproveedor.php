<?php
require_once("Conexion.php");

$sql = sprintf("SELECT * FROM proveedor");
$jgcat = mysqli_query($con, $sql);
?>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Consulta Proveedor</title>
	<h3><center>Consulta de proveedor</center></h3>
</head>
<body>
	<table align="center" border="4">
		<tr>
			<td>Codigo
			<td>Nombre
			<td>Telefono	
			<td>Email
			<td>Direccion
			<td>Editar
			<td>Eliminar	
		<?php
		while ($rs = mysqli_fetch_assoc($jgcat)) {
		
			echo'<tr>';
			echo'<td>'.$rs['id_proveedor'];
			echo'<td>'.$rs['nombre'];
			echo'<td>'.$rs['telefono'];
			echo'<td>'.$rs['mail'];
			echo'<td>'.$rs['direccion'];
			echo'<td><a href="actproveedor.php?pepe='.$rs['id_proveedor'].'"> Editar</a>';
			echo'<td>';
		}
		?>
	</table>

</body>
</html>