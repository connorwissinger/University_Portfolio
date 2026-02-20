// 
// a04.js
// Assignment 04 implementation for CSC444, Fall 2025
// Arsha Wissinger <arshawissinger@arizona.edu>
//
// This file includes all of the code that populates the file index.html containing
// div elements that I will be appending data to using the d3 library.

///////////////////////////////////////////////////////////////////////////////
// SVG PLOT
let div1 = d3.select("#div1")
let svg = div1.append("svg")
svg.attr("width", 500)
svg.attr("height", 500)
svg.attr("id", "chart1")

let cxScale = d3.scaleLinear()
    .domain([250,d3.max(scores, function(data){return data.SATV})])
    .range([50, 450]); // 50 padding for axis

let cxCombScale = d3.scaleLinear()
    .domain([700,d3.max(scores, function(data){return data.SATV})+d3.max(scores, function(data){return data.SATM})])
    .range([50, 450]); // 50 padding for axis

let cyScale = d3.scaleLinear()
    .domain([14,36])
    .range([450, 50]); // 50 padding for axis

let rScale = d3.scaleSqrt()
    .domain([d3.min(scores, function(data){return data.SATM}),d3.max(scores, function(data){return data.SATM})])
    .range([2, 12]);

let brScale = d3.scaleLinear() // blue, red scale
    .domain([d3.min(scores, function(data){return data.GPA}),d3.max(scores, function(data){return data.GPA})])
    .range(["blue", "red"]);

let byrScale = d3.scaleLinear() // blue, yellow, red scale, domain is [min, (min+max)/2, max]
    .domain([d3.min(scores, function(data){return data.GPA}),(d3.min(scores, function(data){return data.GPA})+d3.max(scores, function(data){return data.GPA}))/2,d3.max(scores, function(data){return data.GPA})])
    .range(["#2c7bb6", "#ffffbf","#d7191c"]);

let roylbbScale = d3.scaleQuantize() // red, orange, yellow, light blue, blue scale
    .domain([d3.min(scores, function(data){return data.GPA}),d3.max(scores, function(data){return data.GPA})])
    .range(["#2c7bb6", "#abd9e9", "#ffffbf", "#fdae61", "#d7191c"]);

function newColor(scale){
    svg.selectAll("circle")
        .transition()
        .duration(1500)
        .attr("fill", function(data){return scale(data.GPA)});
}

function satVAxis(scale){
    svg.selectAll("circle")
        .transition()
        .duration(1500)
        .attr("cx", function(data){return scale(data.SATV)});
    svg.select(".xAxis")
        .transition()
        .duration(1500)
        .call(d3.axisBottom(scale));
    svg.select("#xLabel")
        .transition()
        .duration(1500)
        .text("SATV");
}

function satCombAxis(scale){
    svg.selectAll("circle")
        .transition()
        .duration(1500)
        .attr("cx", function(data){return scale(data.SATV+data.SATM)});
    svg.select(".xAxis")
        .transition()
        .duration(1500)
        .call(d3.axisBottom(scale));
    svg.select("#xLabel")
        .transition()
        .duration(1500)
        .text("SAT-cumulative");
}

svg.selectAll("circle")
    .data(scores)
    .enter()
    .append("circle")
    .attr("cx", function(data){return cxScale(data.SATV)})
    .attr("cy", function(data){return cyScale(data.ACT)})
    .attr("r", function(data){return rScale(data.SATM)})
    .attr("fill", function(data){return brScale(data.GPA)})

svg.append("g")
    .attr("class", "xAxis")
    .attr("transform", "translate(0,450)")
    .call(d3.axisBottom(cxScale))
    .append("text")
    .attr("fill", "#000")
    .attr("x", 250)
    .attr("y", 35)
    .attr("font-size", "17px")
    .text("SATV")
    .attr("id","xLabel")

svg.append("g")
    .attr("class", "yAxis")
    .attr("transform", "translate(50,0)")
    .call(d3.axisLeft(cyScale))
    .append("text")
    .attr("fill", "#000")
    .attr("transform", "rotate(-90)")
    .attr("x", -250)
    .attr("y", -35)
    .attr("font-size", "17px")
    .text("ACT")
    .attr("id","yLabel")