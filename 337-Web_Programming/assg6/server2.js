var http = require('http')
var url = require('url')

http.createServer(function (req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    var parsedUrl = url.parse(req.url, true)
    var query = parsedUrl.query
    var first = parseInt(query.num1)
    var second = parseInt(query.num2)
    var op = query.operation
    if (op == "add"){
        var value = first + second
        res.end(`
            <!DOCTYPE html>
            <html>
                <body style="background-color: black; color: white; font-size:20px">
                    <h1>${value}</h1>
                </body>
            </html>
                `)
        console.log(first+second)
    } else if (op == "subtract"){
        var value = first - second
        res.end(`
            <!DOCTYPE html>
            <html>
                <body style="background-color: black; color: white; font-size:20px">
                    <h1>${value}</h1>
                </body>
            </html>
                `)
        console.log(first-second)
    } else if (op == "multiply"){
        var value = first * second
        res.end(`
            <!DOCTYPE html>
            <html>
                <body style="background-color: black; color: white; font-size:20px">
                    <h1>${value}</h1>
                </body>
            </html>
                `)
        console.log(first*second)
    } else {
        var value = first / second
        res.end(`
            <!DOCTYPE html>
            <html>
                <body style="background-color: black; color: white; font-size:20px">
                    <h1>${value}</h1>
                </body>
            </html>
                `)
        console.log(first/second)
    }
}).listen(8080)