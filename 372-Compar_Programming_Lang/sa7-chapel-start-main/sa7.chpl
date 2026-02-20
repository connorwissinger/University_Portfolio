/* Solutions to SA7 assignment, intro to Chapel */

/* Name: Arsha Wissinger */
/* Time spent on SA2: 2.5 hours */

/* Collaborators and references: ChatGPT */

use Image;
use FileSystem, BlockDist;

/* Some example code to get a feel for how this works
config const dir = "ImageDir";              
var fList = findFiles(dir);

// read in the first image in the directory and write out the
// color values for the first 10x10 pixel region for debugging.
var f = fList[0];
var imageArray = readImage(f, imageType.png);
const fmt = (rgbColor.red, rgbColor.green, rgbColor.blue);
// var colors = pixelToColor(imageArray, format=fmt);
// writeln("colors = ", colors);

writeImage(f+".bmp", imageType.bmp, imageArray);
*/

/***** Problem A *****/
// Returns array of files from directory path.
proc getArrayOfFiles(dirPath: string): [] string {
    var files = findFiles(dirPath);
    var count = 0;
    for file in files {
        if endsWith(file, ".png") || endsWith(file, ".bmp") {
            count+=1;
        }
    }
    var dom = {0..<count};
    var result: [dom] string;
    var i = 0;
    for file in files {
        if endsWith(file,".png") || endsWith(file, ".bmp") {
            result[i] = file;
            i+=1;
        }
    }
    return result;
}

/***** Problem B *****/
// Checks if string 's' ends with suffix 'string'.
proc endsWith(s: string, suffix: string): bool {
    if suffix.size>s.size then return false;
    return s[s.size-suffix.size..]==suffix;
}

/***** Problem C *****/
// Converts all .png files in directory to .bmp format.
proc convertPngToBmpInDir(dirPath: string): void {
    var files = getArrayOfFiles(dirPath);
    for file in files {
        if endsWith(file,".png"){
            var image = readImage(file, imageType.png);
            const bmpFile = file[0..#(file.size-4)]+".bmp";
            writeImage(bmpFile,imageType.bmp,image);
        }
    }
}

/***** Problem D *****/
// Returns the size of the image (number of pixels).
proc imageSize(imageArray : [] pixelType): int {
    return imageArray.size;
}

/***** Problem E *****/
// Generates a histogram of image sizes within a specified range of buckets.
proc imageSizeHistogram(dirPath: string, fileExtension: string, numBuckets: int): [0..#numBuckets] int {
    var histogram: [0..#numBuckets] int;
    var min = 999999;
    var max = -999999;
    for file in findFiles(dirPath){
        if endsWith(file,fileExtension){
            var image = readImage(file,imageType.png);
            var size = imageSize(image);
            if size < min {
                min = size;
            }
            if size > max {
                max = size;
            }
        }
    }
    if min==max{
        histogram[0] = numBuckets;
        return histogram;
    }
    for file in findFiles(dirPath){
        if endsWith(file,fileExtension){
            var image = readImage(file,imageType.png);
            var size = imageSize(image);
            var bucket = ((size-min)*numBuckets)/(max-min+1);
            if bucket >= numBuckets then bucket = numBuckets-1;
            histogram[bucket]+=1;
        }
    }
    return histogram;
}

/***** Problem F *****/
// Converts RGB image to grayscale by averaging R, G, B values.
proc rgbToGrayscale(rgbImage : [?d] pixelType) : [d] int
    where d.isRectangular() && d.rank == 2 {
    var grayScale: [rgbImage.domain] int;
    return grayScale;
}

/***** Problem G *****/
// Applies Sobel edge detection to a grayscale image.
proc sobelEdgeDetection(grayScale : [?d] int) : [] int
  where d.isRectangular() && d.rank == 2 {
    var edgeImage: [grayScale.domain] int;
    return edgeImage;
}