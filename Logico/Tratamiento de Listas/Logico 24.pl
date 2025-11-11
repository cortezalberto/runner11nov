intersec([],_,[]).
intersec(_,[],[]).
intersec([C|Q1],L2,L3):-not(pertenece(C,L2)), intersec(Q1,L2,L3).
intersec([C|Q1],L2,L3):-pertenece(C,L2), intersec(Q1,L2,R), append([C],R,L3).

pertenece([],[]).
pertenece(A,[A|_]).
pertenece(C,[_|Q]):-pertenece(C,Q).