<?php
header('Content-Type: application/json; charset=UTF-8');
require 'db_connect.php';

$stmt = $pdo->prepare("SELECT * FROM todos ORDER BY created_at DESC");
$stmt->execute();
$todos = $stmt->fetchAll(PDO::FETCH_ASSOC);

echo json_encode(["status"=>"success", "data"=>$todos]);
?>
