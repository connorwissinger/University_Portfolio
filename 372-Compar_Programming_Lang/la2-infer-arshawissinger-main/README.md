[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/yetttbmD)
# la2-typeinfer

Answer the below questions and submit this edited file to Gradescope along with la2-infer.pl.

### fresh prolog variables [2 pts]

Do a trace on some of the lambda test cases in la2-test.pl.  How does the `fresh_type_var` predicate work?

The `fresh_type_var` predicate works by creating new type variables for each input. It does this to make sure the type variables are unique. This type variable is then unified with the actual type.

### why no polymorphism? [2 pts]

Do a trace of the following query:
```
infer(let(f,lambda(x, sml_var(x)),tuple(apply(sml_var(f),int(3)),apply(sml_var(f),bool))),T).
```
Why does it fail?

This fails as we create a fresh_type_var, and when we apply this to int we make the type of fresh_type_var int, we then attempt to apply it to the bool, that already has type int, which creates our error as it is expecting type int, and we give it type bool.

### Explain a trace [4 points]

Trace `infer(lambda(f, lambda(x, apply(sml_var(f), apply(sml_var(f), sml_var(x))))),T).`.
At which point in the trace does the type of `f` go from being `T1 -> T2` to being `T -> T`?

Explain why that happens.

f starts with type T1 -> T2, sml_var(f) is T1 -> T2, and sml_var(x) is T3. When we apply f to x T1 must equal T3, so T1=T3. As T1 -> T2, apply(sml_var(f), sml_var(x)) is type T2. apply(sml_var(f), sml_var(x)) started as T1 -> T2, in the second it applies f to T2, at which point T1 = T2 which makes it T -> T.