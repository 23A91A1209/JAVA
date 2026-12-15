package LibraryManagementSystem;


import java.util.ArrayList;
import java.util.List;

class Member{
    List<LibraryItem> items = new ArrayList<>();

    public void borrowItem(LibraryItem item) throws LimitExceededException {
        if(items.size()>=3){
            throw new LimitExceededException("Member cannot borrow more than 3 times");
        }

        if(!item.isAvailable()){
            throw new IllegalArgumentException("Item is already borrowed");
        }
        item.checkOut();
        items.add(item);

    }

    public double returnItem(LibraryItem item,int daysLate){
        if(!items.contains(item)){
            throw new IllegalStateException("this member has not borrowed this item");
        }
        if(daysLate<0){
            throw new IllegalArgumentException("Days late cannot be negative");
        }
        double fine= item.calculatedFine(daysLate);
        item.checkIn();
        items.remove(item);
        return fine;
    }



}
