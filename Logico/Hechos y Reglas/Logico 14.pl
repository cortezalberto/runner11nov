sintoma(juan, tos).
sintoma(roman, piel_amarilla).
sintoma(gabriel, debilidad).
enfermedad(resfrio,tos).
enfermedad(ictericia, piel_amarilla).
enfermedad(anemia, debilidad).
diagnostico(P,S,E):- sintoma(P,S), enfermedad(E,S).