/**
 * name= Ewurakua Amoah
 * Date= 13 October
 * Student ID= 74492028
 * Title= ZimStyle Boutique
 * 
 */
enum ClothingType {
    DRESS,
    SHIRT,
    TROUSER,
    ACCESSORY,
    JACKET
    
}
enum Size{
    XS,
    S,
    M,
    L,
    XL,
    XXL
}
public class ClothingItem{
    private String name;
    private double price;
    private Size size;
    private ClothingType type;
    private static int itemCount=0;

    public String getName(){
        return name;

    }
    public double getprice(){
        return price;
        
    }

    public Size getSize(){
        return size;
        
    }

    public ClothingType getType(){
        return type;
        
    }
    public static int getItemCount(){
        return itemCount;
    }

    public void setName(String inputname){
        name=inputname;
    }

    public void setPrice(double inputPrice){
        price=inputPrice;
    }

    public void setSize(Size inputSize){
        size=inputSize;
    }

    public void setType(ClothingType inputType){
        type=inputType;
    }
    
    public String displayInfo(){
        String name=getName();
        double prices=getprice();
        String strtype=type.name();
        String strSize=size.name();
        String statement= "Name: "+name+ " | Type:"+ strtype+" | Size: "+ strSize+" | Price: "+prices+"ZiG";
        return statement;
    }
    public String displayInfo(boolean showPrice){
        if (showPrice==true){
            String name=getName();
            double prices=getprice();
            String strtype=type.name();
            String strSize=size.name();
            String statement= "Name: "+name+ " | Type:"+ strtype+" | Size: "+ strSize+" | Price: "+prices+" ZiG";
            return statement;
        }
        else{
            String name=getName();
            String strtype=type.name();
            String strSize=size.name();
            String statement= "Name: "+name+ " | Type:"+ strtype+" | Size: "+ strSize+" | Price: n/a ZiG";
            return statement;
        }   
    }

    public void applyDiscount(){
        double prices=getprice();
        if (prices>50){
            double newprices=prices*0.9;
            setPrice(newprices);
            System.out.println("discount is "+prices*0.1+" new price is= "+newprices);
        }
        else{
            System.out.println("no discount applies");
        }
    }


    //default constructor
    public ClothingItem(){
        name= "Generic African Wear";
        type = ClothingType.SHIRT;
        size = Size.M;
        price = 1000;
        itemCount++;
    }

    //partial constructors
    public ClothingItem(String names, ClothingType types){
        name=names;
        type=types;
        size=Size.M;
        price=1000;
        itemCount++;
    }

    //parametized constructor
    public ClothingItem(String newname, ClothingType neWtype, Size neWsize, double newprice){
        name=newname;
        type=neWtype;
        size=neWsize;
        price=newprice;
        itemCount++;

    }
    

}
