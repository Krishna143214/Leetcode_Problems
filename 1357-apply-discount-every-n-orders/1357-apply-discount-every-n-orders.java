class Cashier {

    int n=0;
    int dis=0;
    int pro[];
    int pri[];

    int c=0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.dis=discount;

        pro=new int[products.length];

int l=0;
        for(int a:products){
            pro[l]=a;
            l++;
        }

        pri=new int[prices.length];
        int i=0;

  for(int a:prices){
            pri[i]=a;
            i++;
        }




        
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;

        int sum=0;

       for(int i=0;i<product.length;i++){
    for(int j=0;j<pro.length;j++){
        if(product[i] == pro[j]){
            sum = sum + pri[j] * amount[i];
            break;
        }
    }
}

      
      if(c==n){
        c=0;
        double kk = sum * (100.0 - dis) / 100.0;
return kk;
      }

      return sum;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */