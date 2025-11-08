<?php
header('Content-Type: application/json; charset=UTF-8');
require 'db_connect.php';

$id = intval($_POST['id'] ?? 0);

if ($id <= 0) {
    echo json_encode(["status"=>"error","message"=>"ID tidak valid"]);
    exit;
}

$stmt = $pdo->prepare("DELETE FROM todos WHERE id=:i");
$stmt->execute([":i"=>$id]);

echo json_encode(["status"=>"success","message"=>"Todo dihapus"]);
?>
