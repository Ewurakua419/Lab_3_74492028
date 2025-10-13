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
    public static void main(String[] args){
        ClothingType clothes=ClothingType.DRESS;
        switch (clothes){
            case DRESS:
                System.out.println("Elegant wear made from traditional wear");
                break;
            case SHIRT:
                System.out.println("Perfect for casual African wear ");
                break;
            case TROUSER:
                System.out.println("Perfect for formal and casual wear");
                break;
            case JACKET:
                System.out.println("A cool fashion statement from traditional fabrics");
                break;
            case ACCESSORY:
                System.out.println("A statement peice to complement your outfits");
                break;
            default:
                System.out.println("Not in selection yet!");
        }

        ClothingItem[] inventory= new ClothingItem[5];
        inventory[0]=new ClothingItem();
        inventory[1]=new ClothingItem("dressy shirt", ClothingType.SHIRT);
        inventory[2]=new ClothingItem("jacket", ClothingType.JACKET);
        inventory[3]= new ClothingItem("rings", ClothingType.ACCESSORY, Size.XS,45.9);
        inventory[4]=new ClothingItem("bracelet", ClothingType.ACCESSORY, Size.S,59.9);

        for (int i=0; i<inventory.length;i++){
            System.out.println (inventory[i].displayInfo());
        }
        int counter=ClothingItem.getItemCount();
        System.out.println("count is :"+counter);
        for (int i=0; i<inventory.length;i++){
            System.out.println((i+1)+":");
            inventory[i].applyDiscount();
        }

        double average=0;
        for (int i=0; i<inventory.length;i++){
            average+=inventory[i].getprice();
            average/=inventory.length;
           
        }
        System.out.println("average is "+ Math.round(average*100));

    }

}
