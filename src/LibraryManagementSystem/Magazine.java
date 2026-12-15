package LibraryManagementSystem;

class Magazine extends LibraryItem{
    public Magazine(int id, String title) {
        super(id, title);
    }

    @Override
    public int getLoanDays(){
        return 7;
    }
    @Override
    public double calculatedFine(int daysLate){
        return daysLate*1;
    }
}

