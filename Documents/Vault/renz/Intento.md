## 1
$$
R_1 <- pi_"username, cantidad" (space_"<username>" F_("COUNT <server>" -> "cantidad") ("User")) \
R_2 <- pi_"username" (sigma_("cantidad" = 2) (R_1)) \ 
R_3 <- "U.user" space F_"COUNT" space  "id" ("message") \
R_4 <- R_2 join_("username" = "U.user") R_3 \ 
R_5 <- F_"MAX" "count" (R_4) \
R_6 <- R_4 join_(R_5."count" = R_3"count")
$$

## 2
$$
sigma_("Id.casa" = "Calle ") ("Arrendatario"join"Arrienda")
$$

$$
R_1 &= pi_("dni.d") (sigma_("nombre" = "Maria" and "apellido" = "Paula") ("Dueño")) \
R_2 &= R_1 join "Casa" \ 
R_3 &= ""_"<dni_a>"F_"<SUM(deuda)>"R_2 join "Arrienda" \
$$

## 3
$$
R_1 = ""_"<dni.d, nombre, apellido>" F_("COUNT <id.casa>" -> "ncasas") ("Dueño" join "Casa") \
$$
## 4
$$
R_1 = ""_"dni.a" F_"COUNT <fono>" (("Arrendatario" times_("A.dni.a" = T."dni") "Telefono")0
$$