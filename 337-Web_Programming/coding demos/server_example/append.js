var fs = require('fs')


var myObj2 = {
    'k4':'v6',
    'k5':'v5',
    'k6':'v6'
}

fs.appendFile('my_file.json', JSON.stringify(myObj2), {'encoding':'utf8'}, function(err){
    if(err==undefined){
        console.log('Appending successful!')
    }
    else{
        console.log(err)
    }
})