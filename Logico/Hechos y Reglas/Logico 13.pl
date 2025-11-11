and(true,true,true).
and(true,false,false).
and(false,false,false).
and(false,true,false).

or(true,false,true).
or(false,true,true).
or(true,true,true).
or(false,false,false).

not(true,false).
not(false,true).
circuito(Q1,Q2,S):- not(Q1,N1), not(Q2,N2), and(N1,Q2,X), and(N2,Q1,Y), or(X,Y,S).