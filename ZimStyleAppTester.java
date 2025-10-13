public class ZimStyleAppTester{
    public static void main(String[] args){
        ClothingItem item1=new ClothingItem();
        ClothingItem item2= new ClothingItem("Formal",ClothingType.SHIRT );
        
        //Testing getter and setter methods for name
        item1.setName("benedict");
        System.out.println(item1.getName());

        //testing getter and setter method for Size
        item2.setSize(Size.XXL);
        System.out.println(item2.getSize());

        //testing setter and getter for  Clothing type
        item1.setType(ClothingType.JACKET);
        System.out.println(item1.getType());

        System.out.println(ClothingItem.getItemCount());

        //testing setter and getter for  price
        item1.setPrice(2000);
        double avrg= item1.getprice()+item2.getprice();
        avrg=avrg/10;
        System.out.println(avrg);
    }

}
