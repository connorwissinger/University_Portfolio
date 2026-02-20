// 
// a08.js
// CSC444 Assignment 08, Fall 2025
// Arsha Wissinger <arshawissinger@arizona.edu>
//
// This file provides the code for A08, providing an implementation
// for how to initialize and draw tree maps  
//


////////////////////////////////////////////////////////////////////////
// Global variables for the dataset 

// HINT: Start with one of the smaller test datesets included in
// test-cases.js instead of the larger tree in flare.js
//let data = test_1;
//let data = test_2;
let data = flare;



////////////////////////////////////////////////////////////////////////
// Tree related helper functions

function setTreeSize(tree)
{
  if (tree.children !== undefined) {
    let size = 0;
    for (let i=0; i<tree.children.length; ++i) {
      size += setTreeSize(tree.children[i]);
    }
    tree.size = size;
  }
  if (tree.children === undefined) {
    // do nothing, tree.size is already defined for leaves
  }
  return tree.size;
};

function setTreeCount(tree)
{
  if (tree.children !== undefined) {
    let count = 0;
    for (let i=0; i<tree.children.length; ++i) {
      count += setTreeCount(tree.children[i]);
    }
    tree.count = count;
  }
  if (tree.children === undefined) {
    tree.count = 1;
  }
  return tree.count;
}

function setTreeDepth(tree, depth)
{
  tree.depth = depth
  let max = depth
  if (tree.children !== undefined){
    for (let i=0; i<tree.children.length; ++i) {
      let cur = setTreeDepth(tree.children[i], depth+1);
      if (max<cur){
        max=cur
      }
    }
  }
  return max
};


// Initialize the size, count, and depth variables within the tree
setTreeSize(data);
setTreeCount(data);
let maxDepth = setTreeDepth(data, 0);



////////////////////////////////////////////////////////////////////////
// Main Code for the Treemapping Technique

function setRectangles(rect, tree, attrFun)
{
  tree.rect = rect;

  if (tree.children !== undefined) {
    let cumulativeSizes = [0];
    for (let i=0; i<tree.children.length; ++i) {
      cumulativeSizes.push(cumulativeSizes[i] + attrFun(tree.children[i]));
    }

    let rectWidth = rect.x2 - rect.x1;
    let rectHeight = rect.y2 - rect.y1; 
    let border = 5;

    var newX1, newX2, newY1, newY2;
    if (rectWidth<10||rectHeight<10){
      newX1 = 0
      newX2 = 0
      newY1 = 0
      newY2 = 0
    } else {
      newX1 = rect.x1 + border
      newX2 = rect.x2 - border
      newY1 = rect.y1 + border
      newY2 = rect.y2 - border
    }

    let scale = d3.scaleLinear()
                  .domain([0, cumulativeSizes[cumulativeSizes.length-1]]);

    // check split direction
    let split = (tree.depth%2)==0
    if (split){
      scale.range([newX1, newX2])
    } else {
      scale.range([newY1, newY2])
    }

    for (let i=0; i<tree.children.length; ++i) {
      if (split){
        var newRect = {x1: scale(cumulativeSizes[i]), x2: scale(cumulativeSizes[i+1]), y1: newY1, y2: newY2}
      } else {
        var newRect = {x1: newX1, x2: newX2, y1: scale(cumulativeSizes[i]), y2: scale(cumulativeSizes[i+1])}
      }
      setRectangles(newRect, tree.children[i], attrFun);
    }
  }
}

function bestRectangles(rect, tree, attrFun)
{
  tree.rect = rect;

  if (tree.children !== undefined) {
    let cumulativeSizes = [0];
    for (let i=0; i<tree.children.length; ++i) {
      cumulativeSizes.push(cumulativeSizes[i] + attrFun(tree.children[i]));
    }
    
    let rectWidth = rect.x2 - rect.x1;
    let rectHeight = rect.y2 - rect.y1; 
    let border = 5;

    var newX1, newX2, newY1, newY2;
    if (rectWidth<10||rectHeight<10){
      newX1 = 0
      newX2 = 0
      newY1 = 0
      newY2 = 0
    } else {
      newX1 = rect.x1 + border
      newX2 = rect.x2 - border
      newY1 = rect.y1 + border
      newY2 = rect.y2 - border
    }

    let scale = d3.scaleLinear()
                  .domain([0, cumulativeSizes[cumulativeSizes.length-1]]);

    // check split direction
    let split = (rectWidth>=rectHeight)
    if (split){
      scale.range([newX1, newX2])
    } else {
      scale.range([newY1, newY2])
    }

    for (let i=0; i<tree.children.length; ++i) {
      if (split){
        var newRect = {x1: scale(cumulativeSizes[i]), x2: scale(cumulativeSizes[i+1]), y1: newY1, y2: newY2}
      } else {
        var newRect = {x1: newX1, x2: newX2, y1: scale(cumulativeSizes[i]), y2: scale(cumulativeSizes[i+1])}
      }
      bestRectangles(newRect, tree.children[i], attrFun);
    }
  }
}

// initialize the tree map
let winWidth = window.innerWidth;
let winHeight = window.innerHeight;

// compute the rectangles for each tree node
setRectangles(
  {x1: 0, y1: 0, x2: winWidth, y2: winHeight}, data,
  function(t) { return t.size; }
);

// make a list of all tree nodes;
function makeTreeNodeList(tree, lst)
{
  lst.push(tree);
  if (tree.children !== undefined) {
    for (let i=0; i<tree.children.length; ++i) {
      makeTreeNodeList(tree.children[i], lst);
    }
  }
}

let treeNodeList = [];
makeTreeNodeList(data, treeNodeList);



////////////////////////////////////////////////////////////////////////
// Visual Encoding portion

// d3 selection to draw the tree map 
let gs = d3.select("#svg")
           .attr("width", winWidth)
           .attr("height", winHeight)
           .selectAll("g")
           .data(treeNodeList)
           .enter()
           .append("g");

function setAttrs(sel) {

  let colorScale = d3.scaleLinear()
    .domain([0, maxDepth])
    .range(["purple", "white"])

  sel.attr("width", function(treeNode) { return (treeNode.rect.x2 - treeNode.rect.x1) })
     .attr("height", function(treeNode) { return (treeNode.rect.y2 - treeNode.rect.y1) })
     .attr("x", function(treeNode) { return treeNode.rect.x1 })
     .attr("y", function(treeNode) { return treeNode.rect.y1 })
     .attr("fill", function(treeNode) { return colorScale(treeNode.depth) })
     .attr("stroke", "black")
     .attr("stroke-width", 1)
}

gs.append("rect").call(setAttrs);



////////////////////////////////////////////////////////////////////////
// Callbacks for buttons

d3.select("#size").on("click", function() {
  setRectangles(
    {x1: 0, x2: winWidth, y1: 0, y2: winHeight}, data, 
    function(t) { return t.size; }
  );
  d3.selectAll("rect").transition().duration(1000).call(setAttrs);
});

d3.select("#count").on("click", function() {
  setRectangles(
    {x1: 0, x2: winWidth, y1: 0, y2: winHeight}, data,
    function(t) { return t.count; }
  );
  d3.selectAll("rect").transition().duration(1000).call(setAttrs);
});

d3.select("#best-size").on("click", function() {
  bestRectangles(
    {x1: 0, x2: winWidth, y1: 0, y2: winHeight}, data,
    function(t) { return t.size; }
  );
  d3.selectAll("rect").transition().duration(1000).call(setAttrs);
});

d3.select("#best-count").on("click", function() {
  bestRectangles(
    {x1: 0, x2: winWidth, y1: 0, y2: winHeight}, data,
    function(t) { return t.count; }
  );
  d3.selectAll("rect").transition().duration(1000).call(setAttrs);
});
