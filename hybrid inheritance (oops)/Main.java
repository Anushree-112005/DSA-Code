class A
{
    void gen1()
    {
        System.out.println("silver");
    }
}
class B extends A   // Single inheritance
{
    void gen2()
    {
        System.out.println("Gold");
    }
}
class C extends A
{
    void gen3()
    {
        System.out.println("Platinum");
    }
}
class D extends B // multiple inheritance
{
    void gen4()
    {
        System.out.println("Diamond");
    }
}
class Main
{
    public static void main (String[] args){
        A obj = new A();
        B obj2 = new B();
        C obj3 = new C();
        D  obj4 = new D();
        obj.gen1();
        //obj.gen2();  not accessible
        //obj.gen3(); // not accessible
        obj2.gen1();
        obj2.gen2();
        //obj2.gen3();   not accessible
        obj3.gen1();    // c can access A
        //obj3.gen2();  //not accessible
        obj3.gen3();
        obj4.gen2();
        obj4.gen1();
        obj4.gen3();    // not c extends d
    }
}