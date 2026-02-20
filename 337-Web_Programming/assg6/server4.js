var http = require('http')
var url = require('url')
var entries = []

http.createServer(function (req, res){
    if (req.method == "GET"){
        res.writeHead(200, {'Content-Type':'text/html'})
        res.end(`
<!DOCTYPE html>
<html>
    <body style="background-color: black; color: white; font-size:20px">
        <form method="POST">
            Username: <input type="text" name="username"><br>
            Password: <input type="password" name="password"><br>
            <input type="submit">
        </form>
        <ul></ul>
    </body>
</html>
        `)
    } else {
        var parsedUrl = url.parse(req.url, true)
        var query = parsedUrl.query
        var username = query.username
        var password = query.password
        entries.push([username, password])
        res.end(`
            <!DOCTYPE html>
            <html>
                <body style="background-color: black; color: white; font-size:20px">
                    <h1>Form Submitted Successfully</h1><br>
                    <p>Your username has been recieved</p>
                </body>
            </html>
                `)  
    }
}).listen(8080)