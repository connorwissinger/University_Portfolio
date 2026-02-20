var fs = require('fs')

var myObj = {
    'k1':'v1',
    'k2':'v2',
    'k3':'v3'
}

fs.writeFile('my_file.json', JSON.stringify(myObj), {'encoding':'utf8'}, function(err){
    if(err==undefined){
        console.log('Writing successful!')
    }
    else{
        console.log(err)
    }
})