suma(0,[]).
suma(S,[C|Q]):-suma(N,Q), S is C+N.