(* sample unit tests for LA1 *)
(* Usage:
    cat la1-parse.sml la1-tests.sml > cat.sml
    poly --script cat.sml
*)

(**** Tests for lexer function ****)
val () =
  Unit.checkExpectWith (Unit.listString tokenToString)
  "lexer 'RECTANGLE 20 20 300 250 red'"
  (fn () => lexer "RECTANGLE 20 20 300 250 red")
  [TokenRECTANGLE, TokenNUM 20, TokenNUM 20, TokenNUM 300,
   TokenNUM 250, TokenCOLOR "red", TokenEOF]

val () =
  Unit.checkExpectWith (Unit.listString tokenToString)
  "lexer 'RECTANGLE 40 40 600 500 black'"
  (fn () => lexer "RECTANGLE 40 40 600 500 black")
  [TokenRECTANGLE, TokenNUM 40, TokenNUM 40, TokenNUM 600,
   TokenNUM 500, TokenCOLOR "black", TokenEOF]

val () =
  Unit.checkExpectWith (Unit.listString tokenToString)
  "lexer 'CIRCLE 100 100 50 blue'"
  (fn () => lexer "CIRCLE 100 100 50 blue")
  [TokenCIRCLE, TokenNUM 100, TokenNUM 100, TokenNUM 50,
   TokenCOLOR "blue", TokenEOF]

val () =
  Unit.checkExpectWith (Unit.listString tokenToString)
  "lexer 'CIRCLE 200 200 100 yellow'"
  (fn () => lexer "CIRCLE 200 200 100 yellow")
  [TokenCIRCLE, TokenNUM 200, TokenNUM 200, TokenNUM 100,
   TokenCOLOR "yellow", TokenEOF]

val () =
  Unit.checkExpectWith (Unit.listString tokenToString)
  "lexer 'LINE 10 20 30 40 green'"
  (fn () => lexer "LINE 10 20 30 40 green")
  [TokenLINE, TokenNUM 10, TokenNUM 20, TokenNUM 30,
    TokenNUM 40, TokenCOLOR "green", TokenEOF]

val () =
  Unit.checkExpectWith (Unit.listString tokenToString)
  "lexer 'LINE 20 40 60 80 white'"
  (fn () => lexer "LINE 20 40 60 80 white")
  [TokenLINE, TokenNUM 20, TokenNUM 40, TokenNUM 60,
    TokenNUM 80, TokenCOLOR "white", TokenEOF]

(**** Tests for parser function ****)
val () =
  Unit.checkExpectWith astToString
  "parser 'RECTANGLE 20 20 300 250 red'"
  (fn () => parser (lexer "RECTANGLE 20 20 300 250 red"))
  (Program [StmtRectangle (20, 20, 300, 250, "red")]);

val () =
  Unit.checkExpectWith astToString
  "parser 'CIRCLE 100 100 50 blue'"
  (fn () => parser (lexer "CIRCLE 100 100 50 blue"))
  (Program [StmtCircle (100, 100, 50, "blue")]);

val () =
  Unit.checkExpectWith astToString
  "parser 'LINE 10 10 200 200 green'"
  (fn () => parser (lexer "LINE 10 10 200 200 green"))
  (Program [StmtLine (10, 10, 200, 200, "green")]);

(**** Tests for svgGen function ****)
val () =
  Unit.checkExpectWith (fn x => x)
  "svgGen for RECTANGLE 20 20 300 250 red"
  (fn () =>
    svgGen (parser (lexer "RECTANGLE 20 20 300 250 red")) )
  "<svg xmlns=\"http://www.w3.org/2000/svg\">\n\
  \<rect x=\"20\" y=\"20\" width=\"300\" height=\"250\" \
  \fill=\"red\" />\n\
  \</svg>\n";

val () =
  Unit.checkExpectWith (fn x => x)
  "svgGen for CIRCLE 100 100 50 blue"
  (fn () =>
    svgGen (parser (lexer "CIRCLE 100 100 50 blue")) )
  "<svg xmlns=\"http://www.w3.org/2000/svg\">\n\
  \<circle cx=\"100\" cy=\"100\" r=\"50\" fill=\"blue\" />\n\
  \</svg>\n";

val () =
  Unit.checkExpectWith (fn x => x)
  "svgGen for LINE 10 10 200 200 green"
  (fn () =>
    svgGen (parser (lexer "LINE 10 10 200 200 green")) )
  "<svg xmlns=\"http://www.w3.org/2000/svg\">\n\
  \<line x1=\"10\" y1=\"10\" x2=\"200\" y2=\"200\" \
  \stroke=\"green\" />\n\
  \</svg>\n";
  
(**** Test for svgCircle function ****)
val () =
  Unit.checkExpectWith (fn x => x)
  "svgCircle for cx=200, cy=200, r=100, fill=yellow"
  (fn () => svgCircle (200, 200, 100, "yellow"))
  "<circle cx=\"200\" cy=\"200\" r=\"100\" fill=\"yellow\" />";

(**** Test for svgLine function ****)
val () =
  Unit.checkExpectWith (fn x => x)
  "svgLine for x1=10, y1=20, x2=30, y2=40, stroke=black"
  (fn () => svgLine (10, 20, 30, 40, "black"))
  "<line x1=\"10\" y1=\"20\" x2=\"30\" y2=\"40\" stroke=\"black\" />";

(**** Test for svgRectangle function ****)
val () =
  Unit.checkExpectWith (fn x => x)
  "svgRectangle for x=50, y=60, width=200, height=100, fill=blue"
  (fn () => svgRectangle (50, 60, 200, 100, "blue"))
  "<rect x=\"50\" y=\"60\" width=\"200\" height=\"100\" fill=\"blue\" />";

val () = Unit.report()
val () = Unit.reportWhenFailures () (* put me at the _end_ *)
