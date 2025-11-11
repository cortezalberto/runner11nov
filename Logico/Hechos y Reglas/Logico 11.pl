potencia(_,0,1).
potencia(B,E,V):-B>1, A is E-1, potencia(B,A,K), V is K*B.