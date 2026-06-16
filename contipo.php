<?php
require_once("Conexion.php");

$sql = sprintf("SELECT * FROM tipo_usuario");
$jgcat = mysqli_query($con, $sql);
?>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Consulta Categoria</title>
	<h3><center>Consulta de Categorias</center></h3>
</head>
<body>
	<table align="center" border="4">
		<tr>
			<td>Codigo
			<td>Tipo de usuario
			<td>Editar
			<td>Eliminar	
		<?php
		while ($rs = mysqli_fetch_assoc($jgcat)) {
		
			echo'<tr>';
			echo'<td>'.$rs['id_tipo'];
			echo'<td>'.$rs['nombre_rol'];
			echo'<td><a href="acttipo.php?pepe='.$rs['id_tipo'].'"> Editar</a>';
			echo'<td>';
		}
		?>
	</table>

</body>
</html>