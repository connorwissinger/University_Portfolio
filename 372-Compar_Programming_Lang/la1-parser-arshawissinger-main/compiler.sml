(* la1-parse.sml *)
(* Name: Arsha Wissinger *)
(* Time spent on LA1: 10 Hours *)

(* Collaborators and references: ChatGPT *)

use "Unit.sml"; (* for Unit.listString *)

(* Token datatype *)
datatype token =
    TokenCIRCLE
  | TokenLINE
  | TokenRECTANGLE
  | TokenNUM of int
  | TokenCOLOR of string
  | TokenEOF

(* Function to convert a token to its string representation *)
fun tokenToString TokenCIRCLE = "CIRCLE"
  | tokenToString TokenLINE = "LINE"
  | tokenToString TokenRECTANGLE = "RECTANGLE"
  | tokenToString (TokenNUM n)= "NUM " ^ Int.toString n
  | tokenToString (TokenCOLOR color) = "Color " ^ color
  | tokenToString TokenEOF = "EOF"

(* Function to convert a string representation to its token *)
fun toToken word =
  case word of
    "RECTANGLE" => TokenRECTANGLE
  | "CIRCLE" => TokenCIRCLE
  | "LINE" => TokenLINE
  | _ =>
      if String.isPrefix "0" word andalso word <> "0" then
        raise Fail ("Invalid number format: " ^ word)
      else
        case Int.fromString word of
          SOME n => TokenNUM n
        | NONE =>
            if List.exists (fn c => c = word) 
              ["red", "green", "blue", "black", "white", "yellow"] then
              TokenCOLOR word
            else
              raise Fail ("Unrecognized token: " ^ word)

(* lexer takes a string and returns a list of tokens *)
(* hint: consider using String.tokens *)
fun lexer input_str = 
  let
    val words = String.tokens (fn c => Char.isSpace c orelse c = #"\n") 
      input_str
    val tokens = map toToken words
  in
    tokens @ [TokenEOF]
  end

(* Abstract Syntax Tree (AST) datatype *)
datatype ast =
    Program of ast list
  | StmtCircle of int * int * int * string
  | StmtLine of int * int * int * int * string
  | StmtRectangle of int * int * int * int * string

(* Function to convert an AST node to its string representation *)
fun astToString (Program stmts) =
   "Program [" ^ String.concatWith "; " (List.map astToString stmts) ^ "]"
  | astToString (StmtCircle (x, y, r, color)) = "Circle(" ^ Int.toString x
    ^ ", " ^ Int.toString y ^ ", " ^ Int.toString r ^ ", \"" ^ color ^ "\")"
  | astToString (StmtLine (x1, y1, x2, y2, color)) = "Line(" ^ Int.toString x1
    ^ ", " ^ Int.toString y1 ^ ", " ^ Int.toString x2 ^ ", " ^ Int.toString y2
    ^ ", \"" ^ color ^ "\")"
  | astToString (StmtRectangle (x1, y1, w, h, color)) =
    "Rectangle(" ^ Int.toString x1 ^ ", " ^ Int.toString y1 ^ ", "
    ^ Int.toString w ^ ", " ^ Int.toString h ^ ", \"" ^ color ^ "\")"

(* match expected token, otherwise throw exception *)
(* Implementation provided for you.  *)
(* Why do we use a case statement instead of function pattern clauses? *)
(* We need to do more than pattern matchiing such as raising exceptions. *)
fun match tokens expect =
  case tokens of
    [] => raise Fail ("Parse error: expected " ^ tokenToString expect 
                      ^ ", but got empty list")
  | given :: ts =>
      if given = expect then ts
      else raise Fail ("Parse error: expected " ^ tokenToString expect 
                       ^ ", but found " ^ tokenToString given)

(* stmt ::= CIRCLE NUMBER NUMBER NUMBER STRING
           | LINE NUMBER NUMBER NUMBER NUMBER STRING
           | RECTANGLE NUMBER NUMBER NUMBER NUMBER STRING *)
(* Input is a list of tokens and output is a tuple of the ast for this
   statement and a list of the remaining tokens *)
fun parseStmt tokens =
  case tokens of
    TokenCIRCLE :: TokenNUM x :: TokenNUM y :: TokenNUM r :: TokenCOLOR color
     :: ts => (StmtCircle (x, y, r, color), ts)
  | TokenLINE :: TokenNUM x1 :: TokenNUM y1 :: TokenNUM x2 :: TokenNUM y2 :: 
      TokenCOLOR color :: ts => (StmtLine (x1, y1, x2, y2, color), ts)
  | TokenRECTANGLE :: TokenNUM x1 :: TokenNUM y1 :: TokenNUM w :: TokenNUM h
     :: TokenCOLOR color :: ts => (StmtRectangle (x1, y1, w, h, color), ts)
  | token :: _ =>
      raise Fail ("Parse error in parseStmt: Unexpected token " ^ tokenToString 
        token ^ " with remaining tokens: " ^ String.concatWith " " 
        (List.map tokenToString tokens))
  | [] =>
      raise Fail "Parse error in parseStmt: No tokens left"
  
(* Possible function clauses to include.
  | parseStmt (tok::ts) = raise Fail ("Parse error in parseStmt at " ^ tokenToString tok)
  | parseStmt [] = raise Fail ("Parse error in parseStmt, no tokens left")
*)

(* stmts ::= stmt stmts | epsilon *)
(* Input is a list of tokens and output is a tuple of a list of 
   asts and a list of the remaining tokens *)
fun parseStmts tokens =
  case tokens of
    [] => ([], [])
  | TokenEOF :: ts => ([], [TokenEOF])
  | _ =>
      let
        val (stmt, remainingAfterStmt) = parseStmt tokens
        val (moreStmts, finalTokens) = parseStmts remainingAfterStmt
      in
        (stmt :: moreStmts, finalTokens)
      end
 
(* Function for "program" non-terminal.  Evalutes to an AST. *)
(* program ::= stmts EOF *)
(* Implementation has been provided. Feel free to change. *)
fun parseProgram [TokenEOF] = Program []
  | parseProgram ts =
    let
        val (stmts, ts1) = parseStmts ts
        val _ = match ts1 TokenEOF
    in
        Program stmts
    end

(* Function that performs recursive descent parsing and creates AST *)
fun parser tokens = parseProgram tokens

(* SVG output functions, only svgCircle is provided.  You might want others. *)
fun svgCircle (cx, cy, r, fill) =
    "<circle cx=\"" ^ Int.toString cx ^
    "\" cy=\"" ^ Int.toString cy ^
    "\" r=\"" ^ Int.toString r ^
    "\" fill=\"" ^ fill ^ "\" />";

(* SVG output function for line *)
fun svgLine (x1, y1, x2, y2, color) =
    "<line x1=\"" ^ Int.toString x1 ^ "\" y1=\"" ^ Int.toString y1 ^
    "\" x2=\"" ^ Int.toString x2 ^ "\" y2=\"" ^ Int.toString y2 ^
    "\" stroke=\"" ^ color ^ "\" />";

(* SVG output function for rectangle *)
fun svgRectangle (x, y, w, h, color) =
    "<rect x=\"" ^ Int.toString x ^ "\" y=\"" ^ Int.toString y ^
    "\" width=\"" ^ Int.toString w ^ "\" height=\"" ^ Int.toString h ^
    "\" fill=\"" ^ color ^ "\" />";

(* codegen function *)
fun svgGen (Program stmts) = 
      "<svg xmlns=\"http://www.w3.org/2000/svg\">\n"
      ^ String.concatWith "\n" (List.map svgGen stmts)
      ^ "\n</svg>\n"
  | svgGen(StmtCircle(x, y, r, color)) = svgCircle(x, y, r, color)
  | svgGen(StmtLine(x1, y1, x2, y2, color)) = svgLine(x1, y1, x2, y2, color)
  | svgGen(StmtRectangle(x, y, w, h, color)) = svgRectangle(x, y, w, h, color)

(* shapes2svg.sml *)
(* Usage:
    cat la1-parse.sml shapes2svg.sml > compiler.sml
    poly --script compiler.sml < infile.shapes > infile-out.svg
*)

(* Main entry point *)
val () =
  let
    val infile_as_str = TextIO.inputAll TextIO.stdIn
    val tokens = lexer infile_as_str
    val ast = parser tokens
    val outfile_as_str = svgGen ast
  in
    TextIO.output (TextIO.stdOut, outfile_as_str)
  end
