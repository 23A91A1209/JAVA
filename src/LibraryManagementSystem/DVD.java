package LibraryManagementSystem;

class DVD extends LibraryItem{
    public DVD(int id, String title) {
        super(id, title);
    }

    @Override
    public int getLoanDays(){
        return 3;
    }
    @Override
    public double calculatedFine(int daysLate){
        return daysLate*5;
    }
}
