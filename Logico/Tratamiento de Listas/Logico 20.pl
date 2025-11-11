inversa([],[]).
inversa([C|Q],I):-inversa(Q,N), append(N,[C],I).