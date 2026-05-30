# %%
import pandas as pd

# %%
matches = pd.read_csv("WorldCupMatches.csv")
players = pd.read_csv("WorldCupPlayers.csv")
cup = pd.read_csv("WorldCups.csv")

# 2
# %%
len(
    matches[
        (
            (matches["Home Team Name"] == "Argentina")
            | (matches["Home Team Name"] == "Brazil")
        )
        & (
            (matches["Away Team Name"] == "Argentina")
            | (matches["Away Team Name"] == "Brazil")
        )
    ]
)

# 4
# %%
pd.merge(players, matches[["Year"]], on="RoundID", how="inner")
