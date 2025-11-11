aplica::(Int->Int->Int)->[Int]->[Int]
aplica f []=[]
aplica f (ca:co)= (ca):(aplica f co)