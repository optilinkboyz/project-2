import java.util.ArrayList;


public class VendingMachine
{
    private ArrayList<Item> items;
    private int amountUsed;
    private int insertedAmount;
    private int changeAmount = 0;
    
    public VendingMachine(){
        this.items = new ArrayList<>();
        amountUsed = 0;
        insertedAmount = 0;
        changeAmount = 0;
    }
    
    //Add Item
    public void addItem(Item i){
        if(i != null){
        items.add(i);
    }
    }
    
    //Pay method
    public void pay(int amount){
        if(amount > 0){
            insertedAmount += amount;
        }
    }
        
        //Get Item from the array
        public Item getItem(String name){
            for(int i = 0; i < items.size(); i++){
                Item currItem = items.get(i);
                if(currItem.getName().equals(name)){
                    if(insertedAmount >=  currItem.getPrice()){
                        items.remove(i);
                        insertedAmount -= currItem.getPrice();
                        amountUsed += currItem.getPrice();
                        return currItem;
                    } else{
                        return null;
                    }
                    
                }
            }
            return null;
            
        }
        public int getChange(){
                changeAmount -= insertedAmount;
                
                return changeAmount;
        }
    }