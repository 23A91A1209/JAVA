package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

abstract class LibraryItem {
    private int id;
    private String title;
    private boolean available;

    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.available=true;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }
    abstract int getLoanDays();
    public abstract double calculatedFine(int daysLate);

    public void checkOut(){
      if(!available){
          throw new IllegalStateException("Item is already checked out");
      }
      available=false;
    }

    public void checkIn(){

        if(available){
            throw new IllegalStateException("Item is already checked in");
        }
        available=true;

    }
    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(!(obj instanceof LibraryItem)){
            return false;
        }
        LibraryItem other = (LibraryItem) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode(){
        return Integer.hashCode(id);
    }
}







