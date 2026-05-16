class Team{
        public String brand;
        public String name;
        public int integral;
        public int driver;
        //这个要放在car这一类里面
        public Team(String brand,String name,int integral,int driver){
            this.brand=brand;//右边传参变量；左边类的成员变量
            this.name=name;
            this.integral=integral;
            this.driver=driver;
        }
    }


