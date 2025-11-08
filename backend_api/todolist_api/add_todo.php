<?php
header('Content-Type: application/json; charset=UTF-8');
require 'db_connect.php';

$title = isset($_POST['title']) ? $_POST['title'] : '';
$desc  = isset($_POST['description']) ? $_POST['description'] : '';

if (trim($title) == '') {
    echo json_encode(["status" => "error", "message" => "Judul wajib diisi"]);
    exit;
}

try {
    $stmt = $pdo->prepare("INSERT INTO todos (title, description) VALUES (:title, :description)");
    $stmt->execute([
        ":title" => $title,
        ":description" => $desc
    ]);

    echo json_encode(["status" => "success", "message" => "Todo berhasil ditambah"]);
} catch (PDOException $e) {
    echo json_encode(["status" => "error", "message" => $e->getMessage()]);
}
?>
