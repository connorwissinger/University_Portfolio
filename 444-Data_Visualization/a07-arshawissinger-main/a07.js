// 
// a07.js
// Arsha Wissinger <arshawissinger@arizona.edu>
//
// This file provides the code for A07, providing an implementation
// for initializing and drawing the parallel coordinates plot  
//



////////////////////////////////////////////////////////////////////////
// Global variables for the dataset 

let data = penguins
//this would instead work with a smaller random subset:
//let data = d3.shuffle(penguins).slice(0,50)

// dims will store the four axes in left-to-right display order
let dims = [
  "bill_length",
  "bill_depth",
  "flipper_length",
  "body_mass"
];

// mapping from dimension id to dimension name used for text labels
let dimNames = {
  "bill_length": "Bill Length",
  "bill_depth": "Bill Depth",
  "flipper_length": "Flipper Length",
  "body_mass": "Body Mass",
};




////////////////////////////////////////////////////////////////////////
// Global variables for the svg

let width = dims.length*125;
let height = 500;
let padding = 50;

let svg = d3.select("#pcplot")
  .append("svg")
  .attr("width", width).attr("height", height);




////////////////////////////////////////////////////////////////////////
// Initialize the x and y scales, axes, and brushes.  
//  - xScale stores a mapping from dimension id to x position
//  - yScales[] stores each y scale, one per dimension id
//  - axes[] stores each axis, one per id
//  - brushes[] stores each brush, one per id
//  - brushRanges[] stores each brush's event.selection, one per id

let xScale = d3.scalePoint()
  .domain(dims)
  .range([padding, width-padding]);

let yScales = {};
let axes = {};
let brushes = {};
let brushRanges = {};

// For each dimension, we will initialize a yScale, axis, brush, and
// brushRange
dims.forEach(function(dim) {
  //create a scale for each dimension
  yScales[dim] = d3.scaleLinear()
    .domain( d3.extent(data, function(datum) { return datum[dim]; }) )
    .range( [height-padding, padding] );

  //set up a vertical axis for each dimensions
  axes[dim] = d3.axisLeft()
    .scale(yScales[dim])
    .ticks(10);
  
  //set up brushes as a 20 pixel width band
  //we will use transforms to place them in the right location
  brushes[dim] = d3.brushY()
    .extent([[-10, padding], [+10, height-padding]]);
  
  //brushes will be hooked up to their respective updateBrush functions
  brushes[dim]
    .on("brush", updateBrush(dim))
    .on("end", updateBrush(dim))

  //initial brush ranges to null
  brushRanges[dim] = null;
});




////////////////////////////////////////////////////////////////////////
// Make the parallel coordinates plots 

let line = d3.line().x(function(data){return data[0]}).y(function(data){return data[1]})

let colorScale = d3.scaleOrdinal()
  .domain(["Adelie", "Chinstrap", "Gentoo"])
  .range(["cyan", "red", "yellow"])

// add the actual polylines for data elements, each with class "datapath"
svg.append("g")
  .selectAll(".datapath")
  .data(data)
  .enter()
  .append("path")
  .attr("class", "datapath")
  .attr("d", function(data){return line(dims.map(function(dims){return [xScale(dims), yScales[dims](data[dims])]}))})
  .attr("stroke", function(data){return colorScale(data.species)})
  .attr("opacity", 0.75)
  .attr("fill", "none")

// add the axis groups, each with class "axis"
svg.selectAll(".axis")
  .data(dims)
  .enter()
  .append("g")
  .attr("class", "axis")
  .attr("transform", function(data){return ("translate("+xScale(data)+", 0)")})
  .each(function(data){return d3.select(this).call(axes[data])})

// add the axes labels, each with class "label"
svg.selectAll(".label")
  .data(dims)
  .enter()
  .append("text")
  .attr("class", "label")
  .attr("x", function(data){return xScale(data)})
  .attr("y", 25)
  .attr("text-anchor", "middle")
  .text(function(data){return dimNames[data]})
  .on("click", onClick)

// add the brush groups, each with class ".brush" 
svg.selectAll(".brush")
  .data(dims)
  .enter()
  .append("g")
  .attr("class", "brush")
  .attr("transform", function(data){return ("translate("+xScale(data)+", 0)")})
  .each(function(data){return d3.select(this).call(brushes[data])})

////////////////////////////////////////////////////////////////////////
// Interaction Callbacks

// Callback for swapping axes when a text label is clicked.
function onClick(event,d) {
  let index = dims.indexOf(d)
  if (index<(dims.length-1)){
    [dims[index], dims[index+1]] = [dims[index+1], dims[index]]
  } else {
    [dims[index], dims[index-1]] = [dims[index-1], dims[index]]
  }
  xScale.domain(dims)
  let transition = svg.transition().duration(1000)
  // need to select class not just name
  transition.selectAll(".axis").attr("transform", function(data){return ("translate("+xScale(data)+", 0)")})
  transition.selectAll(".label").attr("x", function(data){return xScale(data)})
  transition.selectAll(".brush").attr("transform", function(data){return ("translate("+xScale(data)+", 0)")})
  transition.selectAll(".datapath").attr("d", function(data){return line(dims.map(function(dim){return [xScale(dim), yScales[dim](data[dim])]}))})
}

// Returns a callback function that calls onBrush() for the brush
// associated with each dimension
function updateBrush(dim) {
  return function(event) {
    brushRanges[dim] = event.selection;
    onBrush();
  };
}

// Callback when brushing to select elements in the PC plot
function onBrush() {
  let allLines = d3.selectAll(".datapath");

  function isSelected(d) {
    let b0 = brushRanges[dims[0]]
    let b1 = brushRanges[dims[1]]
    let b2 = brushRanges[dims[2]]
    let b3 = brushRanges[dims[3]]

    // if no brushes active
    if (b0==null && b1==null && b2==null && b3==null){
      return true;
    }

    let y0 = yScales[dims[0]](d[dims[0]])
    let y1 = yScales[dims[1]](d[dims[1]])
    let y2 = yScales[dims[2]](d[dims[2]])
    let y3 = yScales[dims[3]](d[dims[3]])

    // if just 1 brush active
    if (b0!=null && b1==null && b2==null && b3==null){
      return y0 >= b0[0] && y0 <= b0[1]
    }
    if (b0==null && b1!=null && b2==null && b3==null){
      return y1 >= b1[0] && y1 <= b1[1]
    }
    if (b0==null && b1==null && b2!=null && b3==null){
      return y2 >= b2[0] && y2 <= b2[1]
    }
    if (b0==null && b1==null && b2==null && b3!=null){
      return y3 >= b3[0] && y3 <= b3[1]
    }

    // if just 2 brushes active
    if (b0!=null && b1!=null && b2==null && b3==null){
      return (y0 >= b0[0] && y0 <= b0[1]) && (y1 >= b1[0] && y1 <= b1[1])
    }
    if (b0!=null && b1==null && b2!=null && b3==null){
      return (y0 >= b0[0] && y0 <= b0[1]) && (y2 >= b2[0] && y2 <= b2[1])
    }
    if (b0!=null && b1==null && b2==null && b3!=null){
      return (y0 >= b0[0] && y0 <= b0[1]) && (y3 >= b3[0] && y3 <= b3[1])
    }
    if (b0==null && b1!=null && b2!=null && b3==null){
      return (y1 >= b1[0] && y1 <= b1[1]) && (y2 >= b2[0] && y2 <= b2[1])
    }
    if (b0==null && b1!=null && b2==null && b3!=null){
      return (y2 >= b2[0] && y2 <= b2[1]) && (y3 >= b3[0] && y3 <= b3[1])
    }
    if (b0==null && b1==null && b2!=null && b3!=null){
      return (y2 >= b2[0] && y2 <= b2[1]) && (y3 >= b3[0] && y3 <= b3[1])
    }

    // if just 3 brushes active
    if (b0!=null && b1!=null && b2!=null && b3==null){
      return (y0 >= b0[0] && y0 <= b0[1]) && (y1 >= b1[0] && y1 <= b1[1]) && (y2 >= b2[0] && y2 <= b2[1])
    }
    if (b0==null && b1!=null && b2!=null && b3!=null){
      return (y1 >= b1[0] && y1 <= b1[1]) && (y2 >= b2[0] && y2 <= b2[1]) && (y3 >= b3[0] && y3 <= b3[1])
    }
    if (b0!=null && b1==null && b2!=null && b3!=null){
      return (y0 >= b0[0] && y0 <= b0[1]) && (y2 >= b2[0] && y2 <= b2[1]) && (y3 >= b3[0] && y3 <= b3[1])
    }
    if (b0!=null && b1!=null && b2==null && b3!=null){
      return (y0 >= b0[0] && y0 <= b0[1]) && (y1 >= b1[0] && y1 <= b1[1]) && (y2 >= b2[0] && y2 <= b2[1])
    }

    // if all brushes active
    if (b0!=null && b1!=null && b2!=null && b3!=null){
      return (y0 >= b0[0] && y0 <= b0[1]) && (y1 >= b1[0] && y1 <= b1[1]) && (y2 >= b2[0] && y2 <= b2[1]) && (y3 >= b3[0] && y3 <= b3[1])
    }

    return false
  }

  let selected = allLines
    .filter(isSelected);
  let notSelected = allLines
    .filter(function(d) { return !isSelected(d); });

  // Update the style of the selected and not selected data

  selected.attr("opacity", 0.75)
  notSelected.attr("opacity", 0.1)
}

