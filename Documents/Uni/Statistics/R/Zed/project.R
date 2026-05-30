# %%
library(knitr)
library(kableExtra)
library(readr)
library(plyr)
library(dplyr)
library(tidyr)
library(tidyverse)
library(ggplot2)
library(stringr)
library(mice)
library(plotrix)

# %%
df <- read_csv("MatrizCuentas.csv")
colnames(df)

# Analisis Descriptivo
# %%
cat("Número de registros (letras):", nrow(df), "\n")
cat("Número de variables:", ncol(df), "\n\n")
# %%
hist(df$Importe,
  main = "Histogram of Importe",
  xlab = "Importe",
  col = "skyblue",
  border = "white",
  breaks = 100
)

# %%
hist(df$Saldo,
  main = "Histogram of Importe",
  xlab = "Importe",
  col = "skyblue",
  border = "white",
  breaks = 100
)

# %%
ggplot(df, aes(x = Estado, fill = Estado)) +
  geom_bar() +
  scale_fill_manual(values = c(
    "Cancelado" = "#27AE60",
    "Por Vencer" = "#F39C12",
    "Vencida" = "#C0392B"
  )) +
  labs(
    title = "Distribución de letras por estado de pago",
    x = "Estado", y = "Cantidad de letras"
  ) +
  theme_minimal() +
  theme(legend.position = "none")

# %%
ggplot(df, aes(x = Situacion)) +
  geom_bar(position = "dodge") +
  theme_minimal() +
  labs(
    title = "Counts of discrete 'estado' values by Estado Group",
    x = "estado (Discrete)",
    y = "Count"
  )
