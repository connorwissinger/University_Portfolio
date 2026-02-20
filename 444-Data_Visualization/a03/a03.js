// 
// a03.js
// Assignment 03 implementation for CSC444, Fall 2025
// Arsha Wissinger <arshawissinger@arizona.edu>
//
// This file includes all of the code that fills the divs with svg elements
// and creats the plots using d3.js.

///////////////////////////////////////////////////////////////////////////////
// FIRST PLOT
let div1 = d3.select("#div1")
let svg1 = div1.append("svg")
svg1.attr("width", 600)
svg1.attr("height", 300)
svg1.attr("id", "chart1")
svg1.style("background-color", "#fee")
svg1.style("fill", "#bbb")

let fillScale = d3.scaleLinear()
    .domain([0, 2500])
    .range(["white", "darkcyan"]); 

svg1.selectAll("rect")
    .data(ukDriverFatalities)
    .enter()
    .append("rect")
    .attr("width", function() { return Math.ceil(600 / (1984 - 1969 + 1)); })
    .attr("height", function() { return Math.ceil(300 / 12); })
    .attr("x", function(row) { return Math.ceil(600 / (1984 - 1969 + 1)) * (row.year - 1969); })
    .attr("y", function(row) { return Math.ceil(300 / 12) * (11 - row.month); })
    .attr("fill", function(row) { return fillScale(row.count); })

///////////////////////////////////////////////////////////////////////////////
// SECOND PLOT
let div2 = d3.select("#div2")
let svg2 = div2.append("svg")
svg2.attr("width", 600)
svg2.attr("height", 300)
svg2.attr("id", "chart2")
svg2.style("background-color", "#fee")
svg2.style("fill", "#bbb")

svg2.selectAll("circle")
    .data(ukDriverFatalities)
    .enter()
    .append("circle")
    .attr("cx", function(row) { return Math.ceil(600 / (1984 - 1969 + 1)) * (row.year - 1969 + 0.5); })
    .attr("cy", function(row) { return Math.ceil(300 / 12) * (11 - row.month + 0.5); })
    .attr("r", function(row) {return row.count / 500 * 3; })
    .attr("stroke", function() { return "white"; })
    .attr("fill", function() { return "blue"; })

///////////////////////////////////////////////////////////////////////////////
// THIRD PLOT
let div3 = d3.select("#div3")
let svg3 = div3.append("svg")
svg3.attr("width", 600)
svg3.attr("height", 300)
svg3.attr("id", "chart3")
svg3.style("background-color", "#fee")
svg3.style("fill", "#bbb")

svg3.selectAll("rect")
    .data(ukDriverFatalities)
    .enter()
    .append("rect")
    .attr("width", function() { return Math.ceil(600 / ukDriverFatalities.length); })
    .attr("height", function(row) { return row.count / 2500 * 300; })
    .attr("x", function(row, index) { return index * 600 / ukDriverFatalities.length; })
    .attr("y", function(row) { return 300 - (row.count / 2500 * 300); })
    .attr("fill", "#bbb")

///////////////////////////////////////////////////////////////////////////////
// FOURTH PLOT
let div4 = d3.select("#div4")
let svg4 = div4.append("svg")
svg4.attr("width", 500)
svg4.attr("height", 500)
svg4.attr("id", "scatterplot2")

let fillScale2 = d3.scaleLinear()
    .domain([0, 800])
    .range(["black", "yellow"]); 

svg4.selectAll("circle")
    .data(scores)
    .enter()
    .append("circle")
    .attr("cx", function(data){return 50+(data.GPA-1)*(400/3)}) // range 50 to 450 = 400, gpa from 1 to 4 = 3
    .attr("cy", function(data){return 450-(data.ACT-12)*(400/24)}) // range 50 to 450 = 400, act from 12 to 36 = 24
    .attr("r", function(data){return data.SATV/800*10})
    .attr("fill", function(data){return fillScale2(data.SATM)})