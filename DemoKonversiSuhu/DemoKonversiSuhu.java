package DemoKonversiSuhu;

public class DemoKonversiSuhu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		KonversiSuhu suhu1 = new KonversiSuhu();
        KonversiSuhu2 suhu2 = new KonversiSuhu2();

        System.out.println("Celcius 100 ke Fahrenheit: " + suhu1.celciusToFahrenheit(100));
        System.out.println("Celcius 100 ke Reamur    : " + suhu1.celciusToReamur(100));
        System.out.println("Fahrenheit 212 ke Reamur : " + suhu2.fahrenheitToReamur(212));
    }

	}


