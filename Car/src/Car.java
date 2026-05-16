//package Car;这个包，在全是public的情况下可以用，有private的好像要引用两次

class Car{
    private String brand;
    private String name;
    private int price;
    private int engine;

//    public Car(String brand,String name,int price,int engine){
  //this.brand=brand;
//  this.name=name;
//  this.price=price;
//  this.engine=engine;
//为解决封装无法访问的问题我们使用以下方法
// setter方法
     public void setBrand(String brand){
         this.brand=brand;

    }

    //getter方法
     public String getBrand(){
         return this.brand;//返回语句
     }
     public void setName(String name){
         this.name=name;
     }
     public String getName(){
         return  this.name;
     }
     public void setPrice(int price){
         this.price=price;
     }

     public int getPrice() {
         return this.price;
     }
     public void setEngine(int engine){
         this.engine=engine;
     }

     public int getEngine() {
         return this.engine;
     }
 }

