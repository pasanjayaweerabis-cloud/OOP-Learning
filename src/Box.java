//Constructor
//is a  method create using class name with no return type.

public class Box {
    double length;
    double height;
    double width;
    String color;

    /* (Defaul Constructor ,non-paramiteried constructr ,no-argument constructor)
    This already create by Java when making object. (non-paramitaried constructor)
    Automaticaly call this defaul Method when creating any objects. */
    //method over loading , we can make same name method just changing paramiter counts

    /* To be a Constructor
    - class name = method name
    - no return type
    - public, private, or protected before the class name.
     */

    // Default Constructor / non-paramitarized Constroctor / no-argument Constructor
//    public Box(){
//
//    }
//
//    // Parameterized Constructor
//    public Box(double length ,double height , double width,String color){
//        this.length = length;
//    }


    public double findVolume(double length,double height,double width){
        double volume = length*height*width;
        return volume;
    }






}
