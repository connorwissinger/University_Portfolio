/*
Solutions for LA2 Assignment, Type inference for SML

Name: Arsha Wissinger
Time spent on LA2: 5 hours

Collaborators and references: ChatGPT

*/

% --------------------------------------------------
% Entry point for type inference without needing to provide an environment
infer(Expr, Type) :- infer(Expr, Type, []).

% Used to supress a warning about infer/4 not being
% contiguous with the other infer/4 clauses.
:- discontiguous infer/3.
% --------------------------------------------------
% Basic types
infer(int(_), int, _).
infer(bool(_), bool, _).

% --------------------------------------------------
% Variable type lookup
infer(sml_var(X), Type, Env) :-
    lookup(X, Env, Type).

% --------------------------------------------------
% Generates a fresh Prolog variable for use as a type variable
fresh_type_var(T) :- 
    var(T).

% --------------------------------------------------
% Lambda expression
% Type inference for lambda expressions
% (introducing a fresh environment scope)
infer(lambda(X, E), arrow(T1, T2), Env) :-
    fresh_type_var(T1),
    infer(E, T2, [(X, T1) | Env]).

% --------------------------------------------------
% Function application
infer(apply(E1, E2), T, Env) :-
    infer(E1, arrow(T1, T), Env),
    infer(E2, ArgType, Env),
    T1 = ArgType.

% --------------------------------------------------
% Let bindings
infer(let(X, E1, E2), T, Env) :-
    infer(E1, T1, Env),
    infer(E2, T, [(X, T1) | Env]).

% --------------------------------------------------
% Conditionals
infer(if(E1, E2, E3), T, Env) :-
    infer(E1, bool, Env),
    infer(E2, T, Env),
    infer(E3, T, Env).

% --------------------------------------------------
% Tuples
infer(tuple(E1, E2), tuple(T1, T2), Env) :-
    infer(E1, T1, Env),
    infer(E2, T2, Env).
    
% --------------------------------------------------
% Lookup
lookup(Var, [(Var, Type) | _], Type).
lookup(Var, [_ | Rest], Type) :- 
    lookup(Var, Rest, Type).
