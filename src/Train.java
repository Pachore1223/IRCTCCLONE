public class Train {


    private  int TrainId;

    private  String name;
    private  String source;

    private  String destination;

    private int availableSeats;

    private  int totalSeats;

    public Train(String destination, String name, String source, int totalSeats, int trainId) {
        this.availableSeats = totalSeats;
        this.destination = destination;
        this.name = name;
        this.source = source;
        this.totalSeats = totalSeats;
        TrainId = trainId;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public int getTrainId() {
        return TrainId;
    }

    public void setTrainId(int trainId) {
        TrainId = trainId;
    }

    public boolean BookedSeats(int count){
        if(count<=availableSeats){
             availableSeats-=count;
            return true;
        }
      return  false;

    }
    public  void CancelSeats(int count){
         availableSeats+=count;

    }

    @Override
    public String toString() {
        return TrainId + " | "+name+" | "+source+ " -> "+destination+" Seats Available: "+availableSeats;
    }

}
