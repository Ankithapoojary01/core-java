class ColinRunner{
	public static void main(String[] current){
		Colin person = new Colin();
		person.colinId = 301;
		person.fullName = "Colin Smith";
		person.age = 28;
		person.occupation = "Software Engineer";
		person.city = "Mangalore";
		person.height = 5.9;
		person.weight = 72.5;
		person.isEmployed = true;
		person.isMarried = false;
		person.nationality = "Indian";
		System.out.println("The Colin id is: " +person.colinId);
		System.out.println("Full name: " +person.fullName);
		System.out.println("Age: " +person.age);
		System.out.println("Occupation: " +person.occupation);
		System.out.println("City: " +person.city);
		System.out.println("Height: " +person.height);
		System.out.println("Weight: " +person.weight);
		System.out.println("Is employed: " +person.isEmployed);
		System.out.println("Is married: " +person.isMarried);
		System.out.println("Nationality: " +person.nationality);
	}
}