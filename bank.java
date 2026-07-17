public  abstract class bank{
    abstract void saving();
    abstract void salary();
    abstract void join();
   // abstract void branchdetails(){
    //    System.out.println("chennai");
   // }
}
public class axisblank extends bank{
    public void saving(){
        System.out.println("saving regular");
    }
    public void salary(){
        System.out.println("salary");
    }
    public void join(){
        System.out.println("joint");
    }
}
public void main (String[]args){
    axisblank info = new axisblank();
    //info.branchdetails();
    info.salary();
    info.saving();
    info.join();
}
