// 
// buttons.js
// Buttons for CSC444 Assignment 04, Fall 2025
// Arsha Wissinger <arshawissinger@arizona.edu>
//
// This file provides the button creation and appends the buttons to the
// index.html page. All buttons are inserted by d3 within a div whose id is controls.
//

// Here is a list with objects that specify some buttons.
var buttonList = [
    {
        id: "colormap-button-1",
        text: "Colormap 1 (continuous RdBu)",
        click: function() { newColor(brScale) }
    },
    {
        id: "colormap-button-2",
        text: "Colormap 2 (continuous RdYlBu)",
        click: function() { newColor(byrScale) }
    },
    {
        id: "colormap-button-3",
        text: "Colormap 3 (quantized RdYlBu-5)",
        click: function() { newColor(roylbbScale) }
    },
    {
        id: "SATV",
        text: "X-Axis SATV",
        click: function() { satVAxis(cxScale) }
    },
    {
        id: "SAT-cumulative",
        text: "X-Axis SAT-cumulative",
        click: function() { satCombAxis(cxCombScale) }
    }
];

d3.select("#controls")
    .selectAll("button")
    .data(buttonList)
    .enter()
    .append("button")
    .attr("id", function(d) { return d.id; })
    .text(function(d) { return d.text; })
    .on("click", function(event, d) { return d.click(); });