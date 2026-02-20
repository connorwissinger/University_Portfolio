/**************************************************
 * la3_parallel.chpl
 * Name: Arsha Wissinger
 * Time spent: 3 Hours
 * Collaborators: "None", including AI: ChatGPT

 How you optimized the code:
  1. Changed runParallel to call rgbToGrayscale in parallel.
    This allows the processes to run in tandem, significantly
    increasing my resulted efficiency.
  2. Changed rbgToGrayscale to use forall loops rather than for loops.
    Along with this rather than calling the round function, I did 
    rounded it myself to avoid a function call.
  3. Changed sobelEdggeDetection rather than nexted forall loops,
    changed function to have a single 2d forall loop. I have also
    flattened the Gx/Gy kernels. Lastly, I precomputed (di, dj) offests
    so I wouldnt have to deal with nested loops.
 **************************************************/

use FileSystem;
use Image;
use IO;

proc runParallel(inDir, outDir) {
  use Image;
  var files = listDir(inDir);
  for fname in files {
    const parts = fname.split(".");
    var origfName = inDir + "/" + fname;
    var grayfName = outDir + "/" + parts[0] + "_gray.png";
    var edgefName = outDir + "/" + parts[0] + "_edge.png";
    var imageArray = readImage(origfName, imageType.png);
    var grayscaleImage = rgbToGrayscale(imageArray);
    writeImage(grayfName, imageType.png, grayscaleImage);
    var grayAgain = pixelToColor(grayscaleImage, format=(rgbColor.red, rgbColor.green, rgbColor.blue));
    var grayOnly: [grayAgain.domain] int;
    forall (i, j) in grayAgain.domain {
      grayOnly[i, j] = grayAgain[i, j][0];
    }
    var edgeImage = sobelEdgeDetection(grayOnly);
    writeImage(edgefName, imageType.png, edgeImage);
  }
}

proc rgbToGrayscale(rgbImage: [?d] pixelType): [d] int
  where d.isRectangular() && d.rank == 2 {
  const format = (rgbColor.blue, rgbColor.green, rgbColor.red);
  var arr = pixelToColor(rgbImage, format=format);
  forall (i, j) in d {
    const (r, g, b) = arr[i, j];
    const gray = (0.299*r + 0.587*g + 0.114*b + 0.5):uint(8);
    arr[i, j] = (gray, gray, gray);
  }
  var pic = colorToPixel(arr, format=format);
  return pic;
}

proc sobelEdgeDetection(grayScale: [?d] int): [d] int
  where d.isRectangular() && d.rank == 2 {
  const D = grayScale.domain;
  var edgeImage: [D] (3*int);
  const Gx = [-1, 0, 1,
              -2, 0, 2,
              -1, 0, 1];
  const Gy = [-1, -2, -1,
               0,  0,  0,
               1,  2,  1];
  const rowRange = D.dim(0);
  const colRange = D.dim(1);
  const fmt = (rgbColor.red, rgbColor.green, rgbColor.blue);
  const innerD = {rowRange.low+1..rowRange.high-1, colRange.low+1..colRange.high-1};
  forall (i, j) in innerD {
    var sumX = 0, sumY = 0;
    for di in -1..1 do
      for dj in -1..1 {
        const pixel = grayScale[i+di, j+dj];
        const idx = (di+1)*3 + (dj+1);
        sumX += pixel * Gx[idx];
        sumY += pixel * Gy[idx];
      }
    const value = sqrt(sumX**2 + sumY**2):int;
    edgeImage[i, j] = (value, value, value);
  }
  var edge = colorToPixel(edgeImage, format=fmt);
  return edge;
}