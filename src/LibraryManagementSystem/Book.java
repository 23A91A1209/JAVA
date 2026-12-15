package LibraryManagementSystem;

 class Book extends LibraryItem{
    public Book(int id, String title) {
        super(id, title);
    }

    @Override
    public int getLoanDays(){
        return 14;
    }
    @Override
    public double calculatedFine(int daysLate){
        return daysLate*2;
    }
}