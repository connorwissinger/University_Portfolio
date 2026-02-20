// 
// a05.js
// Skeleton for CSC444 Assignment 05, Fall 2025
// Joshua A. Levine <josh@arizona.edu>
//
// This file provides the skeleton code for you to write for A05.  It
// generates (using index.html and data.js) grids of 50x50 rectangles 
// to visualize the Hurricane Isabel dataset.
//
// Your main task is to complete the four color functions.
// Additionally, you may want to add additional logic to insert color
// legends for each of the four plots.  These can be inserted as new svg
// elements in the spans colorlegend-X for X=1..4 
//



//////////////////////////////////////////////////////////////////////////////
// Global variables, preliminaries to draw the grid of rectangles

var svgSize = 500;
var bands = 50;

var xScale = d3.scaleLinear().domain([0, bands]).  range([0, svgSize]);
var yScale = d3.scaleLinear().domain([-1,bands-1]).range([svgSize, 0]);

function createSvg(sel)
{
    return sel
        .append("svg")
        .attr("width", svgSize)
        .attr("height", svgSize);
}

function createRects(sel)
{
    return sel
        .append("g")
        .selectAll("rect")
        .data(data)
        .enter()
        .append("rect")
        .attr("x", function(d) { return xScale(d.Col); })
        .attr("y", function(d) { return yScale(d.Row); })
        .attr("width", 10)
        .attr("height", 10)
}

d3.selection.prototype.callAndReturn = function(callable)
{
    return callable(this);
};

//////////////////////////////////////////////////////////////////////////////
// Color functions -- Implement these!

let T1 = d3.scaleLinear()
    .domain([d3.min(data, function(data){return data.T}),d3.max(data, function(data){return data.T})])
    .range(["white", "red"])

let T2 = d3.scaleLinear()
    .domain([d3.min(data, function(data){return data.T}),d3.max(data, function(data){return data.T})])
    .range(["white", "red"])
    .interpolate(d3.interpolateHcl)

let P3 = d3.scaleLinear()
    .domain([d3.min(data, function(data){return data.P}),d3.median(data, function(data){return data.P}),d3.max(data, function(data){return data.P})])
    .range(["cyan", "black", "yellow"])
    .interpolate(d3.interpolateHcl)

let PH4 = d3.scaleLinear() // pressure hue
    .domain([d3.min(data, function(data){return data.P}),d3.median(data, function(data){return data.P}),d3.max(data, function(data){return data.P})])
    .range([180, 60]) // cyan to yellow

let PC4 = d3.scaleLinear() // pressure chroma
    .domain([d3.min(data, function(data){return data.P}),d3.median(data, function(data){return data.P}),d3.max(data, function(data){return data.P})])
    .range([50, 0, 50])

let TL4 = d3.scaleLinear() // temp lightness
    .domain([d3.min(data, function(data){return data.T}),d3.median(data, function(data){return data.T}),d3.max(data, function(data){return data.T})])
    .range([10, 50])

function colorT1(d) {
   return T1(d.T);
}

function colorT2(d) {
    return T2(d.T);
}

function colorP3(d) {
    return P3(d.P);
}

function colorPT4(d) {
    return d3.hcl(PH4(d.P), PC4(d.P), TL4(d.T));
}

//////////////////////////////////////////////////////////////////////////////
// Hook up the color functions with the fill attributes for the rects


d3.select("#plot1-temperature")
    .callAndReturn(createSvg)
    .callAndReturn(createRects)
    .attr("fill", colorT1);

d3.select("#plot2-temperature")
    .callAndReturn(createSvg)
    .callAndReturn(createRects)
    .attr("fill", colorT2);

d3.select("#plot3-pressure")
    .callAndReturn(createSvg)
    .callAndReturn(createRects)
    .attr("fill", colorP3);

d3.select("#plot4-bivariate")
    .callAndReturn(createSvg)
    .callAndReturn(createRects)
    .attr("fill", colorPT4);

//////////////////////////////////////////////////////////////////////////////
// Create the color legends

// T1 color legend
d3.select("#colorlegend-1")
    .append("svg")
    .attr("width", 50)
    .attr("height", 500)
    .attr("id", "svgLegend-1")

let rectArray=[]
for (let i=0;i<1000;i++){
    rectArray.push(i);
}

let scaleT1 = d3.scaleLinear()
    .domain([0,999])
    .range(["white", "red"])

d3.select("#svgLegend-1")
    .selectAll("rect")
    .data(rectArray)
    .enter()
    .append("rect")
    .attr("x", 0)
    .attr("y", function(data){return data/2})
    .attr("width", 50)
    .attr("height", .5)
    .attr("fill", function(data){return scaleT1(data)})

// T2 color legend
d3.select("#colorlegend-2")
    .append("svg")
    .attr("width", 50)
    .attr("height", 500)
    .attr("id", "svgLegend-2")

let scaleT2 = d3.scaleLinear()
    .domain([0,999])
    .range(["white", "red"])
    .interpolate(d3.interpolateHcl)

d3.select("#svgLegend-2")
    .selectAll("rect")
    .data(rectArray)
    .enter()
    .append("rect")
    .attr("x", 0)
    .attr("y", function(data){return data/2})
    .attr("width", 50)
    .attr("height", .5)
    .attr("fill", function(data){return scaleT2(data)})

// P3 color legend
d3.select("#colorlegend-3")
    .append("svg")
    .attr("width", 50)
    .attr("height", 500)
    .attr("id", "svgLegend-3")

let scaleT3 = d3.scaleLinear()
    .domain([0,500,999])
    .range(["cyan", "black", "yellow"])
    .interpolate(d3.interpolateHcl)

d3.select("#svgLegend-3")
    .selectAll("rect")
    .data(rectArray)
    .enter()
    .append("rect")
    .attr("x", 0)
    .attr("y", function(data){return data/2})
    .attr("width", 50)
    .attr("height", .5)
    .attr("fill", function(data){return scaleT3(data)})

// PT4 color legend
d3.select("#colorlegend-4")
    .append("svg")
    .attr("width", 50)
    .attr("height", 500)
    .attr("id", "svgLegend-4")

let scalePH4 = d3.scaleLinear()
    .domain([0,500,999])
    .range([180, 60])

let scalePC4 = d3.scaleLinear()
    .domain([0,500,999])
    .range([50, 0, 50])

let scaleTL4 = d3.scaleLinear()
    .domain([0,500,999])
    .range([10, 50])    

d3.select("#svgLegend-4")
    .selectAll("rect")
    .data(rectArray)
    .enter()
    .append("rect")
    .attr("x", 0)
    .attr("y", function(data){return data/2})
    .attr("width", 50)
    .attr("height", .5)
    .attr("fill", function(data){return d3.hcl(scalePH4(data), scalePC4(data), scaleTL4(data))})
