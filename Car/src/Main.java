//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        //与car中的对应，类的内部，也就是car中全为public时
//    Car sf24=new Car("Ferrari","sf24",99999999,6);
//    Car rb20=new Car("redbull","rb20",99999999,6);
//    Car RS6=new Car("Audi","RS6",15000000,6);//System.out.println(RS6.brand);//在类的外部用setter getter，car中为private
      Car sf24=new Car();
      sf24.setBrand("Ferrari");
      sf24.setName("sf24");
      sf24.setPrice(1616161);
      sf24.setEngine(6);
      System.out.println("车子的品牌是"+sf24.getBrand());
      System.out.println("车子的名字是"+sf24.getName());
      System.out.println("车子的价格是"+sf24.getPrice());
      System.out.println("车子采用的引擎是v"+sf24.getEngine());

      Driver Ver=new Driver();
      Ver.setName("Max Verstappen");
      Ver.setPrix(60);
      Ver.setGrade(567);
      Ver.setAge(27);
      Ver.setNumber(33);
      Ver.setSalary(10000000);
      Ver.setTeam("red bull racing");
      System.out.println("车手的名字是；"+Ver.getName());
      System.out.println("车手的年龄是"+Ver.getAge());
      System.out.println("车手的薪水："+Ver.getSalary());
      System.out.println("车手获得的分冠有:"+Ver.getPrix());
      System.out.println("车手的积分是"+Ver.getGrade());
      Driver Lec=new Driver();
      Lec.setName("Charles Leclerc");
      Lec.setNumber(16);
      Lec.setTeam("Ferrari");
        Team redbull=new Team ("red bull","RB20",544,33 );
        Team Ferrari=new Team ("Ferrari","SF24",557,16);
        Team Mclaren=new Team ("Mclaren","木瓜车",500,4);
        int r=redbull.integral;
        int f=Ferrari.integral;
        int m=Mclaren.integral;
        int Max=0;
        System.out.println(r+"/"+f+"/"+m);
        if(r>f){
            Max=r;
            if(r>m){
                Max=r;
            } else if (r<m) {
                Max=m;

            }
        } else if (r<f) {
            Max=f;
            if(f>m){
                Max=f;
            } else if (f<m) {
                Max=m;

            }

        }
        System.out.println("最高积分的车队是"+Max);
        if(Max==m){
            System.out.println("WCC的车队是Mclaren");
        }else if (Max==f){
            System.out.println("WCC的车队是Ferrari");
        }else if(Max==r){
            System.out.println("wcc的车队是red bull");
            System.out.println(redbull.brand);
        }
        Ver.teamradior();



    }

}