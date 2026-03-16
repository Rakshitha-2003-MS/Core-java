class Dance{

    int danceId;
    String dancerName;
    String country;
    Form form;

    public void getDanceDetails(){
        System.out.println("Dance Id: "+this.danceId);
        System.out.println("Dancer Name: "+this.dancerName);
        System.out.println("Country: "+this.country);
        this.form.getFormDetails();
        System.out.println("--------------------");
    }
}