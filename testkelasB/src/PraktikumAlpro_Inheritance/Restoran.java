package PraktikumAlpro_Inheritance;

public class Restoran {
	
	private String nama_resto;
	private String jenis_makanan;
	
	public Restoran(String nama_resto, String jenis_makanan) {
		this.nama_resto = nama_resto;
		this.jenis_makanan = jenis_makanan;
	}
	
	public void Pelayanan() {
		System.out.println();
	}
	
	public void Porsi() {
		System.out.println();
	}
	
	public void WaktuPenyajian() {
		System.out.println();
	}
	
	public String getNama_Resto() {
		return nama_resto;
	}
	
	public String getJenis_Makanan() {
		return jenis_makanan;
	}
	
	
}

/* Diagram UML
 * @startuml
class Restoran {
  -String nama_resto
  -String jenis_makanan
  +getNama_Resto(): String
  +getJenis_Makanan(): String
  +Pelayanan(): void
  +Porsi(): void
  +WaktuPenyajian(): void
}

class SelfService {
  +Pelayanan(): void
  +Porsi() : void
}

class RegularService {
  +Pelayanan(): void
  +WaktuPenyajian(): void
}

class BasedOnTime {
  +Porsi(): void
}

class BasedOnOrder {
  +Porsi(): void
}

class FastFood {
  +WaktuPenyajian(): void
}

class OrdinaryFood {
  +WaktuPenyajian(): void
}

class AllYouCanEat {
}

class Kakkoi {
}

class ShabuHachi {
}

class Haidilao {
}

class KFC {
}

class McDonald {
}

class Solaria {
}

class Suprek {
}

Restoran <|-- SelfService
Restoran <|-- RegularService
SelfService <|-- BasedOnTime
SelfService <|-- BasedOnOrder
RegularService <|-- FastFood
RegularService <|-- OrdinaryFood
BasedOnTime <|-- AllYouCanEat
BasedOnTime <|-- Kakkoi
BasedOnOrder <|-- Haidilao
BasedOnOrder <|-- ShabuHachi
FastFood <|-- KFC
FastFood <|-- McDonald
OrdinaryFood <|-- Solaria
OrdinaryFood <|-- Suprek
@enduml
*/
