// 
// a06.js
// Skeleton for CSC444 Assignment 06, Fall 2025
// Joshua A. Levine <josh@arizona.edu>
//
// This file provides the skeleton code for you to write for A06.  It
// provides partial implementations for a number of functions you will
// implement to visualize scatteplots of the iris dataset with joint
// interactions
//
// Your main task is to complete the functions:
// (1) makeScatterplot(), which is used to generically create plots
// (2) onBrush(), which is the callback used to interact 
//
// You will also need to implement the logic for responding to selection
//



////////////////////////////////////////////////////////////////////////
// Global variables for the dataset and brushes

let data = iris;

// brush1 and brush2 will store the extents of the brushes,
// if brushes exist respectively on scatterplot 1 and 2.
//
// if either brush does not exist, brush1 and brush2 will
// hold the null value.

let brush1 = null;
let brush2 = null;

////////////////////////////////////////////////////////////////////////
// xAccessor and yAccessor allow this to be generic to different data
// fields

function makeScatterplot(sel, xAccessor, yAccessor)
{
  let width = 500;
  let height = 500;
  
  let svg = sel
    .append("svg")
    .attr("width", width).attr("height", height);

  let xScale = d3.scaleLinear()
    .domain([d3.min(data, function(data){return xAccessor(data)}), d3.max(data, function(data){return xAccessor(data)})])
    .range([50, 450])

  let yScale = d3.scaleLinear()
    .domain([d3.min(data, function(data){return yAccessor(data)}), d3.max(data, function(data){return yAccessor(data)})])
    .range([450, 50])
   
  let brush = d3.brush();
  
  svg.append("g")
    .attr("class", "brush")
    .call(brush);
  
  let circles = svg.append("g")
    .selectAll("circle")
    .data(data)
    .enter()
    .append("circle")
    .attr("cx", function(data){return xScale(xAccessor(data))})
    .attr("cy", function(data){return yScale(yAccessor(data))})
    .attr("r", 5)
    .attr("fill", function(data){
      if (data.species == "setosa"){
        return "yellow"
      }
      else if (data.species == "versicolor"){
        return "cyan"
      }
      else{
        return "red"
      }})
    .attr("stroke", "black")
    .attr("stroke-width", "0")
    .on("click", function(event, data){
      d3.select("#table-sepalLength").text(data.sepalLength);
      d3.select("#table-sepalWidth").text(data.sepalWidth);
      d3.select("#table-petalLength").text(data.petalLength);
      d3.select("#table-petalWidth").text(data.petalWidth);
      d3.select("#table-species").text(data.species);
      highlightDot(data);
      return console.log(event)})

  let plotNum = sel.attr("id")

  let xAxis = svg.append("g")
    .attr("class", "xAxis")
    .attr("transform", "translate(0,450)")
    .call(d3.axisBottom(xScale))
    .append("text")
    .attr("fill", "#000")
    .attr("x", 250)
    .attr("y", 35)
    .attr("font-size", "17px")
    .text(function(data)
      {if (plotNum=="scatterplot_1"){
        return "Sepal Length"
      }
      else{
        return "Petal Length"
      }
    })
    .attr("id","xLabel")

  let yAxis = svg.append("g")
    .attr("class", "xAxis")
    .attr("transform", "translate(50,0)")
    .call(d3.axisLeft(yScale))
    .append("text")
    .attr("fill", "#000")
    .attr("transform", "rotate(-90)")
    .attr("x", -200)
    .attr("y", -32.5)
    .attr("font-size", "17px")
    .text(function(data)
      {if (plotNum=="scatterplot_1"){
        return "Sepal Width"
      }
      else{
        return "Petal Width"
      }
    })
    .attr("id","yLabel")

  // finally, return a plot object for global use in the brushes,
  // feel free to change this interface
  return {
    svg: svg,
    brush: brush,
    xScale: xScale,
    yScale: yScale
  };
}

// resets all dots to normal in both plots, filters for exact dot
// enlarges dot and adds stroke width
function highlightDot(dotData) {
  d3.selectAll("circle")
    .attr("stroke-width", 0)
    .attr("r", 5)

  d3.selectAll("circle")
    .filter(function(data) { return data == dotData; })
    .attr("stroke-width", 2)
    .attr("r", 7.5)
}

////////////////////////////////////////////////////////////////////////
// Setup plots

plot1 = makeScatterplot(d3.select("#scatterplot_1"),
                        function(d) { return d.sepalLength; },
                        function(d) { return d.sepalWidth; });

plot2 = makeScatterplot(d3.select("#scatterplot_2"),
                        function(d) { return d.petalLength; },
                        function(d) { return d.petalWidth; });

////////////////////////////////////////////////////////////////////////
// Callback during brushing

function onBrush() {
  let allCircles = d3.select("body").selectAll("circle");
  if (brush1 === null && brush2 === null) {
    allCircles
      .attr("stroke", "black")
      .attr("stroke-width", 0)
    return;
  }

  let x0;
  let y0;
  let x1;
  let y1;

  // only used for brush intersection
  let x20;
  let y20;
  let x21;
  let y21;

  if (brush1!=null && brush2==null){
    x0 = brush1[0][0]
    y0 = brush1[0][1]
    x1 = brush1[1][0]
    y1 = brush1[1][1]
  } else if (brush1==null && brush2!=null){
    x0 = brush2[0][0]
    y0 = brush2[0][1]
    x1 = brush2[1][0]
    y1 = brush2[1][1]
  } else {
    x0 = brush1[0][0]
    y0 = brush1[0][1]
    x1 = brush1[1][0]
    y1 = brush1[1][1]
    x20 = brush2[0][0]
    y20 = brush2[0][1]
    x21 = brush2[1][0]
    y21 = brush2[1][1]
  }

  // Selection filter function
  function isSelected(d) {
    if (brush1!=null && brush2==null){
      let xVal = plot1.xScale(d.sepalLength)
      let yVal = plot1.yScale(d.sepalWidth)
      return (xVal >= x0 && xVal <= x1) && (yVal >= y0 && yVal <= y1)
    }
    if (brush1==null && brush2!=null){
      let xVal = plot2.xScale(d.petalLength)
      let yVal = plot2.yScale(d.petalWidth)
      return (xVal>=x0 && xVal<=x1) && (yVal>=y0 && yVal<=y1)
    }
    if (brush1!=null && brush2!=null){
      let x1Val = plot1.xScale(d.sepalLength)
      let y1Val = plot1.yScale(d.sepalWidth)
      let x2Val = plot2.xScale(d.petalLength)
      let y2Val = plot2.yScale(d.petalWidth)
      return ((x1Val>=x0 && x1Val<=x1) && (y1Val>=y0 && y1Val<=y1)) && ((x2Val>=x20 && x2Val<=x21) && (y2Val>=y20 && y2Val<=y21))
    }
  }
  
  let selected = allCircles
    .filter(isSelected)
    .attr("stroke", "green")
    .attr("stroke-width", 2)
  let notSelected = allCircles
    .filter(function(d) { return !isSelected(d); })
    .attr("stroke", "black")
    .attr("stroke-width", 0)

  // selected and notSelected are d3 selections, write code to set their
  // attributes as per the assignment specification.
}

////////////////////////////////////////////////////////////////////////
//
// d3 brush selection
//
// The "selection" of a brush is the range of values in either of the
// dimensions that an existing brush corresponds to. The brush selection
// is available in the event.selection object.
// 
//   e = event.selection
//   e[0][0] is the minimum value in the x axis of the brush
//   e[1][0] is the maximum value in the x axis of the brush
//   e[0][1] is the minimum value in the y axis of the brush
//   e[1][1] is the maximum value in the y axis of the brush
//
// The most important thing to know about the brush selection is that
// it stores values in *PIXEL UNITS*. Your logic for highlighting
// points, however, is not based on pixel units: it's based on data
// units.
//
// In order to convert between the two of them, remember that you have
// the d3 scales you created with the makeScatterplot function above.
//
// It is not necessary to use, but you might also find it helpful to
// know that d3 scales have a function to *invert* a mapping: if you
// create a scale like this:
//
//  s = d3.scaleLinear().domain([5, 10]).range([0, 100])
//
// then s(7.5) === 50, and s.invert(50) === 7.5. In other words, the
// scale object has a method invert(), which converts a value in the
// range to a value in the domain. This is exactly what you will need
// to use in order to convert pixel units back to data units.
//
//
// NOTE: You should not have to change any of the following:

function updateBrush1(event) {
  brush1 = event.selection;
  onBrush();
}

function updateBrush2(event) {
  brush2 = event.selection;
  onBrush();
}

plot1.brush
  .on("brush", updateBrush1)
  .on("end", updateBrush1);

plot2.brush
  .on("brush", updateBrush2)
  .on("end", updateBrush2);