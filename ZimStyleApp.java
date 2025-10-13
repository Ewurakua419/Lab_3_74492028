public class ZimStyleApp{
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

        ClothingItem item1=new ClothingItem();
        System.out.println("item 1: "+item1.displayInfo());
        ClothingItem item2= new ClothingItem("Formal",ClothingType.SHIRT );
        System.out.println("item 2: "+item2.displayInfo(false));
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
