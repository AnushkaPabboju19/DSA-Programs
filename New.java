class New{
    String name;
    int id;
    int salary;
    New(String n,int a,int b){
        name=n;
        id=a;
        salary=b;

    }
    public static void main(String[] anu){
        New e=new New("anu",12,400000);
        System.out.println(e.name);
        System.out.println(e.salary);
    }
}