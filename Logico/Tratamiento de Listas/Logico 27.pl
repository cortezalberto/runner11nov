insOrden(E,[],E).
insOrden(E,[C|Q],D):-C>E, insertarEn(E,[C|Q],0,D).
insOrden(E,[C|Q],D):-P is E-C, insertarEn(E,[C|Q],P,D).

insertarEn(E,L,1,R):-append([E],L,R).
insertarEn(E,[C|L],P,R):-K is P-1, insertarEn(E,L,K,Y), append([C],Y,R).