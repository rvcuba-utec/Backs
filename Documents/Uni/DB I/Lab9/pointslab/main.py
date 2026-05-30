# This is a sample Python script.

# Press Mayús+F10 to execute it or replace it with your code.
# Press Double Shift to search everywhere for classes, files, tool windows, actions, and settings.
from config import get_connection
from tienda import registrarVentaDetalle

if __name__ == "__main__":
    registrarVentaDetalle(5001, 1, 101, 10, 350.00)