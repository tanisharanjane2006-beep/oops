package session_24;



///encapsulation

//1)
// class student{
//    private String name;
//     private int age;

//     student(String name,int age){
//         this. name=name;
//         this.age=age;

//     }

//     void getDetails(){
//         System.out.println(name+"  "+age+" ");

//     }
//     void setDetails(String name,int age){
//         this.name=name;
//         this.age=age;
//     }





// }


// public class oops2 {
//     public static void main(String[]args){
//         student r1=new student("tanisha",20);
      
//         r1.setDetails("sonu",19);
//         r1.getDetails();

//     }



    
// }

//2)medium


class bankaccount{
    private float balance;
    float amount;




//methods
void deposit(float amount){
    if(amount>0){
        System.out.println("can deposit");
        
    }
    if(amount<=0&&amount>balance){
        System.out.println("cannot be deposited");

    }
    else{
        System.out.println("insufficient balance");
    }
}
void withdraw(float amount){
    if(amount>0&&amount<=balance){
        System.out.println("can withdraw");
        
    }
    if(amount<=0){
        System.out.println("cannot be withdrawn");

    }
    else{
        System.out.println("insufficient balance");
    }
}


public class oops2{
    public static void main(String[]args){
        bankaccount b1=new bankaccount();
        b1.amount=5000;
        b1.balance=10000;
        b1.deposit(2000);
        b1.withdraw(2000);

    }
}
}



//3)medium


class employee{
    int id;


    employee(){
        this.id=id;

    }

}
public class oops2{
    public static void main(String[]args){
        employee e1=new employee();
        e1.id=101;
        e1.Details();

        
    }
}
