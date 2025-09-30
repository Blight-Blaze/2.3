public class HorseCreate {
    public static void main (String[] args) {
        Horse horse1=new Horse("Abigail",1997);
        Horse horse2=new Horse("Jamie",2005);
        Horse horse3=new Horse("Apple",2036);
        horse2.changeName("SnowPelt");
        horse3.age(2013);
        System.out.println(horse1.toString() + " was born in " + horse1.toInt() + ".");
        System.out.println(horse2.toString() + " was born in " + horse2.toInt() + ".");
        System.out.println(horse3.toString() + " was born in " + horse3.toInt() + ".");
    }
}
