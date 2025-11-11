suma(1,2).
suma(N,S):-N>0, A is N-1, suma(A,K), S is K+2*N.