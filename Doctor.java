public class Doctor
{
    private String[] arr;
    private int size;



    Doctor(){
        arr=new String[2];
        size=0;
    }
    public void insert(String data){
        if(size==arr.length){
            resize();
        }
        arr[size++]=data;
    }
    public void resize()
    {
        String[] newArr=new String[arr.length*2];
        for(int i=0;i<arr.length;i++){
            newArr[i]=arr[i];
        }
        arr=newArr;
    }
    public String get(int position)
    {
        if(position<0 || position>=size){
            throw new IndexOutOfBoundsException("Invalid position");
        }
        return arr[position];
    }
    public int size(){

        return size;
    }

}
