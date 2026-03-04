package latihan1;

public abstract class Animal implements Comparable<Animal>{
	protected int weight; 
	private int colour;
	private String name;
	
	
	private Animal() {
		System.out.println("sebuah objek animal baru saja di-create dengan default constructor");		
	}
	
	public Animal(String name) {
		this.name = name;
		//System.out.println("parameterize construsctor from class Animal only name: " + this.name);
	}
	
	public Animal(String name, int weight) {
		this.name = name;
		this.weight = weight;
		//System.out.println("sebuah objek animal baru saja di-create dengan parameterize constructor " + name + " " + weight);
	}
	
	public void bersuara() {
		System.out.print(" - bersuara");
	}


	//Method getter dan setter
	public String getName() {
		return name;
	}
	
	public int getWeight() {
		return weight;
	}
	
	public void setWeight(int weight) {
		this.weight = weight;
	}
	
	public int compareTo(Animal hewan) {
		return this.weight - hewan.weight;
//		if(this.weight < hewan.weight) {
//			return -1;
//		}
//		else if(this.weight == hewan.weight){
//			return 0;
//		}
//		else {
//			return 1;
//		}
	}
}

/*  Diagram UML untuk project ReviewOOP
@startuml
abstract class Animal{
 #int weight
 -String name
 -Animal()
 +Animal(name, weight)
 +void bersuara()
 +String getName()
 +int getWeight()
 +void setWeight()
}

class Mammal{
 +Mammal(name, weight)
 +void menyusui()
}
class Reptils{
 +Reptils(name, weight)
 +void bertelur()
}

Animal <|-- Mammal
Animal <|-- Reptils

interface ICircus{
 +void circusShow()
}

ICircus <|-- Human
ICircus <|-- Dog
ICircus <|-- Snake

class Human{
 +Human(name, weight)
}

class Cat{
 +Cat(name, weight)
}

class Dog{
 +Dog(name, weight)
}

Mammal <|-- Human
Mammal <|-- Cat
Mammal <|-- Dog

class Snake{
 +Snake(name, weight)
}

class Lizard{
 +Lizard(name, weight)
}

Reptils <|-- Snake
Reptils <|-- Lizard

 */

