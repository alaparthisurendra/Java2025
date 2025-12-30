package surendra;


import java.util.ArrayList;
import java.util.List;

public class Orders {

    private Integer orderId;
    private List<Item> itemList;
    private Double orderAmt;

    public Orders(Integer orderId, List<Item> itemList, Double orderAmt) {
        this.orderId = orderId;
        this.itemList = itemList;
        this.orderAmt = orderAmt;
    }

    public Integer getOrderId() {

        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public List<Item> getItemList() {
        return itemList;
    }

    public void setItemList(List<Item> itemList) {
        this.itemList = itemList;
    }

    public Double getOrderAmt() {
        return orderAmt;
    }

    public void setOrderAmt(Double orderAmt) {
        this.orderAmt = orderAmt;
    }


    public static void main(String[] args){
        List<Item> itemList =  new ArrayList<>();

        Item item =  new Item("Electronics", "phone", 58000.0);
        Item item1 =  new Item("Electronics", "TV", 80000.0);

        Item item2 =  new Item("Pharma", "tablet", 5000);
        Item item3 =  new Item("Pharma", "liquid", 8000);


        Item item4 =  new Item("EV", "Tata Harrier", 255000);
        Item item5 =  new Item("EV", "Tata Nexon", 180000);

        Item item6 =  new Item("Steel", "Tata Teskon", 85000);
        Item item7 =  new Item("Steel", "JSW Panther", 80000);
        Item item8 =  new Item("Steel", "Jindal", 60000);


        itemList.add(item);
        itemList.add(item1);
        itemList.add(item2);  itemList.add(item);  itemList.add(item);  itemList.add(item);  itemList.add(item);



       // Orders orders =  new Orders(1,)
    }
}
