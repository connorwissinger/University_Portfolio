var http = require('http')
var url = require('url')
var entries = []

http.createServer(function (req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    var parsedUrl = url.parse(req.url, true)
    var query = parsedUrl.query
    var name = query.name
    var email = query.email
    entries.push([name, email])
    var html = `<!DOCTYPE html>
    <html>
        <body style="background-color: black; color: white; font-size:20px">
            <form method="GET">
                Name: <input type="text" name="name"><br>
                Email: <input type="email" name="email"><br>
                <input type="submit">
            </form>
            <ul>`;
    for (var i=0;i<entries.length;i++){
        html+="<li>"+entries[i][0]+" "+entries[i][1]+"</li>"
    }
    html+=`</ul>
    </body>
</html>`;
    res.end(html)
}).listen(8080)