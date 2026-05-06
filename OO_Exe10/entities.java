package OO_Exe10;

class Termometro {
    double celsius;


    double paraFahrenheit() {
        return celsius * 1.8 + 32;
    }


    double paraKelvin() {
        return celsius + 273.15;
    }
}