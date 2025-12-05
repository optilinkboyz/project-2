
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;


public class VendingMachineTest
{
      private VendingMachine vm;
      private ArrayList<Item> items;
      
      @Test
      public void testAddAndGetItemWithOutEnoughMoney(){
        }
      
      @Test
      public void testBuyWithEnoughMoney(){
          vm.pay(50);
          Item bought = vm.getItem("Soda");
          assertNull("Should not return item when there is insufficient money");
          //assertEquals("Money should remain unchange", 50, vm.getChange());
          
          
        }
        @Test
        public void testBuyNonExistingItem(){
            
        }
        @Test
        public void testGetChangeAfterPurchase(){
            vm.pay(200);
            vm.getItem("Choco");
            //assertEquals("Remaining change be 100", 100, vm.getChange());
        }
}