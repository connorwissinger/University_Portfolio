var http = require('http')

http.createServer(function (req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    res.end(`
<!DOCTYPE html>
<html>
    <head>
        <title>home</title>
        <h1>Welcome to my Web Page</h1>
    </head>
    <body style="background-color: black; color: white; font-size:20px"> 
        <p>This is a simple page to demonstrate HTML tags.</p>
        <ul>
            <li>1</li>
            <li>2</li>
            <li>3</li>
        </ul>
        <table>
            <tr><th></th>h1<th>h2</th><th>h3</th></tr>
            <tr><td></td>r1<td>r2</td><td>r3</td></tr>
            <tr><td></td>r1<td>r2</td><td>r3</td></tr>
        </table>
        <a href="about.html">about.html</a>
    </body>
</html>
    `)
}).listen(8080)