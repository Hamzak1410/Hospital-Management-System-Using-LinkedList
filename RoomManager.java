public class RoomManager {
    private boolean[] Rooms;
    private int TotalRooms;
    private int FreeRooms;

    RoomManager(int TotalRooms){
        this.TotalRooms=TotalRooms;
        this.Rooms=new boolean[TotalRooms];
        this.FreeRooms=TotalRooms;
    }

    public int AssignRoom()
    {
        for(int i=0;i<TotalRooms;i++){
            if(!Rooms[i]){
                Rooms[i]=true;
                FreeRooms--;
                return i+1;
            }
        }
        return -1;

    }
    public boolean ReleaseRoom(String roomNumber)
    {
        int roomNum=Integer.parseInt(roomNumber);//used to convert String into integer
        if(roomNum < 1 || roomNum>TotalRooms || !Rooms[roomNum-1]){
            return false;
        }
       Rooms[roomNum-1]=false;
        FreeRooms++;
        return true;
    }
    public void DisplayRoomStatus(){
        System.out.println("TOTAL ROOMS: " + TotalRooms);
        System.out.println("FREE ROOMS: " + FreeRooms);
        System.out.println("ASSIGNED ROOMS: " + (TotalRooms-FreeRooms));
    }
}
