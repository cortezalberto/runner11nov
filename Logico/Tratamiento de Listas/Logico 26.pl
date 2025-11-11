insertarEn(E,L,1,R):-append([E],L,R).
insertarEn(E,[C|L],P,R):-K is P-1, insertarEn(E,L,K,Y), append([C],Y,R).