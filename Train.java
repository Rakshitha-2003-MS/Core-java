class Train{
   int trainId;
   String trainName;
   String source;
   Boggie boggie;

   public void getTrainDetails(){
      System.out.println("The train Id is "+ this.trainId);
      System.out.println("The train name is "+this.trainName);
      System.out.println("The source is "+this.source);
      this.boggie.getBoggieDetails();
      System.out.println("-----------------------------------");
   }
}