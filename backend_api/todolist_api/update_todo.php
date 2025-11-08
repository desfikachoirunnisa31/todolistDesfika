<?php
header('Content-Type: application/json; charset=UTF-8');
require 'db_connect.php';

$id = intval($_POST['id'] ?? 0);
$title = $_POST['title'] ?? '';
$desc  = $_POST['description'] ?? '';
$is_done = intval($_POST['is_done'] ?? 0);

if ($id <= 0 || trim($title) == '') {
    echo json_encode(["status"=>"error","message"=>"Data tidak valid"]);
    exit;
}

$stmt = $pdo->prepare("UPDATE todos SET title=:t, description=:d, is_done=:s WHERE id=:i");
$stmt->execute([":t"=>$title,":d"=>$desc,":s"=>$is_done,":i"=>$id]);

echo json_encode(["status"=>"success","message"=>"Todo diperbarui"]);
?>
