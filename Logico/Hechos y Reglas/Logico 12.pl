fibonacci(0,0).
fibonacci(1,1).
fibonacci(N,S):-N>1, A is N-1, B is N-2, fibonacci(A,X), fibonacci(B,Y), S is X+Y.

