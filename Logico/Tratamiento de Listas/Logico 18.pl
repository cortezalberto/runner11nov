cantidad([],0).
cantidad([_|Q],N):-cantidad(Q,M), N is M+1.