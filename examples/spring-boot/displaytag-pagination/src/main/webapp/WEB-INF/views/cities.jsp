<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="display" uri="http://displaytag.sf.net" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <title>Cities</title>
  <style>
    body { font-family: sans-serif; margin: 30px }
    table { border-collapse: collapse }
    td, th { border: 1px solid #999; padding: 4px 10px }
  </style>
</head>
<body>
  <display:table name="cities" id="city" pagesize="10" requestURI="/cities" defaultsort="1">
    <display:column property="id" title="No." sortable="true"/>
    <display:column property="city" title="City" sortable="true" escapeXml="true"/>
    <display:column property="people" title="People" sortable="true"/>
  </display:table>
</body>
</html>
