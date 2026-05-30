- Bar: waybar
- Launcher: rofi

## Popups for Rofi
### Internet Connections (`rofi-network-manager`)
Instead of writing something complex, look up **`rofi-network-manager`** (specifically the popular `ronema` repository or the modern `rofi-wifi-menu` scripts on GitHub).

- **The Backend:** It uses `nmcli` (NetworkManager's official, hyper-fast command-line interface).
- **What it looks like:** When clicked, a fast Rofi grid drops down showing your active connection, nearby Wi-Fi SSIDs with their signal strength, a toggle to turn Wi-Fi/Ethernet on or off, and password prompts right inside the menu if you select a new network.

### Bluetooth Management (`rofi-bluetooth`)
There is a widely used package in the AUR called **`rofi-bluetooth-git`** (originally by nickclyde).

- **The Backend:** It uses `bluetoothctl` (the official bluez utility).
- **What it looks like:** It lists your paired devices, indicates whether they are connected/disconnected, shows their battery level (if the device reports it), and gives you options to pair new devices or toggle the Bluetooth controller entirely.

### Power Profiles (`powerprofilesctl` script)
You don't even need to download a community script for this; it’s so simple you can copy-paste this direct bash menu into your configuration. Arch natively uses `power-profiles-daemon`. You can create a 10-line custom script called `rofi-power-profile`:

Bash
```
#!/usr/bin/env bash

# Define the options
options="󰾆 Performance\n󰾅 Balanced\n󰋑 Power Saver"

# Get choice from Rofi
chosen=$(echo -e "$options" | rofi -dmenu -p "Power Profile:" -theme-str 'window {width: 300px;}')

# Apply the profile using native Arch tools
case "$chosen" in
    *Performance) powerprofilesctl set performance ;;
    *Balanced) powerprofilesctl set balanced ;;
    *Power*) powerprofilesctl set power-saver ;;
esac
```

### Calculator (`rofi calc`)
It doesn't just do `2 + 2`. It uses `libqalculate` (a massive, hyper-advanced math engine) as its backend, meaning it handles complex and natural language expressions effortlessly:

- **Natural Language Fractions & Percentages:** You can type `500 + 25%` or `1/3 of 150` and it parses it instantly.
- **Unit & Currency Conversions:** Type `5000 EUR to USD`, `150 lbs to kg`, or `88 mph to km/h`. It pulls real-time data dynamically.
- **Radix/Base Changes:** Type `150 to hex`, `0b1010 to dec`, or convert numbers to binary on the fly.
- **Algebra & Equations:** It solves basic algebraic structures. Type `60x + 30 = 90` and it outputs `x = 1`.
- **Calculation History:** It keeps a local history file. You can scroll through your previous calculation results, hit `Enter` to copy a result directly to your system clipboard, or even use the last output as the starting number for your next calculation.

### How to Hook Them Seamlessly Into Waybar
Once you have those three clean scripts/commands ready, you just drop them right into your Waybar's `config.jsonc` as custom modules.

When you configure them with `on-click`, they will execute instantly:
Code snippet

```
"custom/network": {
    "format": "󰤨 ",
    "on-click": "rofi-network-manager",
    "tooltip": false
},
"custom/bluetooth": {
    "format": " ",
    "on-click": "rofi-bluetooth",
    "tooltip": false
},
"custom/power": {
    "format": "󰋑 ",
    "on-click": "~/.config/rofi/scripts/rofi-power-profile",
    "tooltip": false
}
```


## Dotfiles
- Yazi
- Mako
- wlogout
- Kitty
- 