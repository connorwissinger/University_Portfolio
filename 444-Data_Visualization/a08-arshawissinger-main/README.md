A08
------------

Author: Arsha Wissinger [arshawissinger@arizona.edu] 
Date: 11/10/2025


## Notes
To run this file you can double click the file, or copy the file path and paste it into your browser of choice. To implement the setTreeDepth function I followed the style of the above functions while changing the recursive call to increase depth + 1 on each iteration. For the setRectangles function, to do the horizontal or vertical slicing I used a scaleLinear and set the range to whether the depth was even or odd to decide which direction we would split. I then set the rect values based off of the scale using the rect.y1 & rect.y2 if it was a vertical split, and rect.x1 & rect.x2 otherwise. For the scale best implementation, I copied the setRectangles function and just changed the split logic to check if rectWidth was greater than or equal to rectHeight rather than node depth being even or odd.


## Included files

* README.md - This file
* a08.js - JavaScript file proving assignment implementation
* d3.js - JavaScript file that contains d3 implementation
* flare.js - JavaScript file that contains dataset used in a08.js
* index.html - HTML file that is being used to display data, filled by a08.js
* test-cases.js - JavaScript file containing test cases used for debugging


## References

* Mike Bostock's Treemap Block - given in assignment specifications in description


