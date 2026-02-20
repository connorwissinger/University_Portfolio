var fs = require('fs')

fs.readFile('my_file.json', {'encoding':'utf8'}, function(err, out){
    if(err==undefined){
        console.log(out)
    }
    else{
        console.log(err)
    }
})