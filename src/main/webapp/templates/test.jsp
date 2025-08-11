<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <meta charset="UTF-8">
  <title>添加头条信息</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      margin: 20px;
    }
    h2 {
      color: red;
    }
    form {
      margin-top: 20px;
    }
    form > div {
      margin-bottom: 10px;
    }
    label {
      display: inline-block;
      width: 120px;
    }
    input[type="text"] {
      padding: 5px;
      width: 300px;
    }
    input[type="submit"] {
      margin-top: 15px;
      padding: 8px 16px;
    }
    h3 {
      margin-top: 15px;
    }
  </style>
</head>
<body>
<h1>📰 添加头条信息</h1>

<form id="headlineInfo" method="post" action="/simpleframework/headline/addHeadLine">
  <div>
    <label for="lineName">头条说明:</label>
    <input type="text" id="lineName" name="lineName">
  </div>
  <div>
    <label for="lineLink">头条链接:</label>
    <input type="text" id="lineLink" name="lineLink">
  </div>
  <div>
    <label for="lineImg">头条图片地址:</label>
    <input type="text" id="lineImg" name="lineImg">
  </div>
  <div>
    <label for="priority">优先级:</label>
    <input type="text" id="priority" name="priority">
  </div>
  <div>
    <input type="submit" value="提交">
  </div>
  <div>
    <h3>状态码: ${result.code} 信息: ${result.msg}</h3>
  </div>
</form>
</body>
</html>