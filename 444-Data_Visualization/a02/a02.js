// 
// a02.js
// Assignment 02 implementation for CSC444, Fall 2025
// Arsha Wissinger <arshawissinger@arizona.edu>
//
// This file includes all of the code that fills the divs with svg elements
// and creats the plots.

///////////////////////////////////////////////////////////////////////////////
// FIRST PLOT
var div1 = document.getElementById("div1")
let data1 = {
    width: 500,
    height: 500,
    id: "svg1"
}
var svg1 = make("svg", data1)
div1.appendChild(svg1)
var plot1 = {
    cx: function(data){return data.SATV/1.6-50}, // 800/500 = 1.6, -50 for translation
    cy: function(data){return 500-data.SATM/1.6+50}, // 800/500 = 1.6, +50 for translation
    r: function(){return 3.5},
    fill: function(){return "blue"}
}
plotAll(svg1, scores, "circle", plot1)
// FIRST PLOT AXIS
let xAxisData = {
    x1: 50,
    x2: 450,
    y1: 450,
    y2: 450,
    stroke: "black"
}
var xAxis = make("line", xAxisData)
let yAxisData = {
    x1: 50,
    x2: 50,
    y1: 450,
    y2: 50,
    stroke: "black"
}
var yAxis = make("line", yAxisData)
// FIRST PLOT AXIS LABELS
let xLabelData = {
    x: 250,
    y: 475,
    "font-size": 12.5,
    text: "SATV"
}
var xLabel = make("text", xLabelData)
let yLabelData = {
    x: 25,
    y: 250,
    "font-size": 12.5,
    text: "SATM",
    transform: "rotate(270 25 250)"
}
var yLabel = make("text", yLabelData)
svg1.appendChild(xLabel)
svg1.appendChild(yLabel)
svg1.appendChild(yAxis)
svg1.appendChild(xAxis)
// FIRST PLOT TICK MARKS
// x axis tick marks
var xVal = 75
var xLabel = 67.5
var labelText = 200
for (var i=0;i<4;i++){
    let axisData = {
    x1: xVal,
    x2: xVal,
    y1: 460,
    y2: 440,
    stroke: "black"
    }
    let labelData = {
    x: xLabel,
    y: 470,
    "font-size": 10,
    text: labelText
    }
    var label = make("text", labelData)
    var line = make("line", axisData)
    svg1.appendChild(line)
    svg1.appendChild(label)
    xVal+=125
    xLabel+=125
    labelText+=200
}
// y axis tick marks
var yVal = 425
var yLabel = 428
var labelText = 200
for (var i=0;i<4;i++){
    let axisData = {
    x1: 40,
    x2: 60,
    y1: yVal,
    y2: yVal,
    stroke: "black"
    }
    let labelData = {
    x: 19.5,
    y: yLabel,
    "font-size": 10,
    text: labelText
    }
    var label = make("text", labelData)
    var line = make("line", axisData)
    svg1.appendChild(line)
    svg1.appendChild(label)
    yVal-=125
    yLabel-=125
    labelText+=200
}

///////////////////////////////////////////////////////////////////////////////
// SECOND PLOT
var div2 = document.getElementById("div2")
let data2 = {
    width: 500,
    height: 500,
    id: "svg2"
}
var svg2 = make("svg", data2)
div2.appendChild(svg2)
var plot2 = {
    cx: function(data){return 50+(data.GPA-1)*(400/3)}, // range 50 to 450 = 400, gpa from 1 to 4 = 3
    cy: function(data){return 450-(data.ACT-12)*(400/24)}, // range 50 to 450 = 400, act from 12 to 36 = 24
    r: function(data){return data.SATV/800*10},
    fill: function(data){return rgb(data.SATM/800,data.SATM/800,0)}
}
plotAll(svg2, scores, "circle", plot2)
// SECOND PLOT AXIS
let xAxisData2 = {
    x1: 50,
    x2: 450,
    y1: 450,
    y2: 450,
    stroke: "black"
}
var xAxis = make("line", xAxisData2)
let yAxisData2 = {
    x1: 50,
    x2: 50,
    y1: 450,
    y2: 50,
    stroke: "black"
}
var yAxis = make("line", yAxisData2)
// SECOND PLOT AXIS LABELS
let xLabelData2 = {
    x: 250,
    y: 475,
    "font-size": 12.5,
    text: "GPA"
}
var xLabel = make("text", xLabelData2)
let yLabelData2 = {
    x: 25,
    y: 250,
    "font-size": 12.5,
    text: "ACT",
    transform: "rotate(270 25 250)"
}
var yLabel = make("text", yLabelData2)
svg2.appendChild(xLabel)
svg2.appendChild(yLabel)
svg2.appendChild(yAxis)
svg2.appendChild(xAxis)
// SECOND PLOT TICK MARKS
// x axis tick marks
var xVal = 75
var xLabel = 72.5
var labelText = 1
for (var i=0;i<4;i++){
    let axisData = {
    x1: xVal,
    x2: xVal,
    y1: 460,
    y2: 440,
    stroke: "black"
    }
    let labelData = {
    x: xLabel,
    y: 475,
    "font-size": 10,
    text: labelText
    }
    var label = make("text", labelData)
    var line = make("line", axisData)
    svg2.appendChild(line)
    svg2.appendChild(label)
    xVal+=125
    xLabel+=125
    labelText+=1
}
// y axis tick marks
var yVal = 425
var yLabel = 428
var labelText = 12
for (var i=0;i<4;i++){
    let axisData = {
    x1: 40,
    x2: 60,
    y1: yVal,
    y2: yVal,
    stroke: "black"
    }
    let labelData = {
    x: 25,
    y: yLabel,
    "font-size": 10,
    text: labelText
    }
    var label = make("text", labelData)
    var line = make("line", axisData)
    svg2.appendChild(line)
    svg2.appendChild(label)
    yVal-=125
    yLabel-=125
    labelText+=8
}

///////////////////////////////////////////////////////////////////////////////
// THIRD PLOT
var div3 = document.getElementById("div3")
let data3 = {
    width: 500,
    height: 500,
    id: "svg3"
}
var svg3 = make("svg", data3)
div3.appendChild(svg3)
var plot3 = {
    cx: function(data){return 50+(data.SATV+data.SATM-700)*(400/900)}, // range from 50 to 450 = 400, satv+satm range from 700 to 1600 = 900, -700 to get back to 0 to fit all scores(-800 leaves a point off graph)
    cy: function(data){return 450-(data.GPA-1)*(400/3)}, // range 50 to 450 = 400, gpa from 1 to 4 = 3
    r: function(){return 5},
    fill: function(data){return rgb(data.ACT/36,0,data.ACT/36)}
}
plotAll(svg3, scores, "circle", plot3)
// THIRD PLOT AXIS
let xAxisData3 = {
    x1: 50,
    x2: 450,
    y1: 450,
    y2: 450,
    stroke: "black"
}
var xAxis = make("line", xAxisData3)
let yAxisData3 = {
    x1: 50,
    x2: 50,
    y1: 450,
    y2: 50,
    stroke: "black"
}
var yAxis = make("line", yAxisData3)
// THIRD PLOT AXIS LABELS
let xLabelData3 = {
    x: 240,
    y: 475,
    "font-size": 12.5,
    text: "SAT-SUM"
}
var xLabel = make("text", xLabelData3)
let yLabelData3 = {
    x: 25,
    y: 250,
    "font-size": 12.5,
    text: "GPA",
    transform: "rotate(270 25 250)"
}
var yLabel = make("text", yLabelData3)
svg3.appendChild(xLabel)
svg3.appendChild(yLabel)
svg3.appendChild(yAxis)
svg3.appendChild(xAxis)
// THIRD PLOT TICK MARKS
// x axis tick marks
var xVal = 75
var xLabel = 67.5
var labelText = 400
for (var i=0;i<4;i++){
    let axisData = {
    x1: xVal,
    x2: xVal,
    y1: 460,
    y2: 440,
    stroke: "black"
    }
    let labelData = {
    x: xLabel,
    y: 470,
    "font-size": 10,
    text: labelText
    }
    var label = make("text", labelData)
    var line = make("line", axisData)
    svg3.appendChild(line)
    svg3.appendChild(label)
    xVal+=125
    xLabel+=123.5
    labelText+=400
}
// y axis tick marks
var yVal = 425
var yLabel = 428
var labelText = 1
for (var i=0;i<4;i++){
    let axisData = {
    x1: 40,
    x2: 60,
    y1: yVal,
    y2: yVal,
    stroke: "black"
    }
    let labelData = {
    x: 30,
    y: yLabel,
    "font-size": 10,
    text: labelText
    }
    var label = make("text", labelData)
    var line = make("line", axisData)
    svg3.appendChild(line)
    svg3.appendChild(label)
    yVal-=125
    yLabel-=125
    labelText+=1
}