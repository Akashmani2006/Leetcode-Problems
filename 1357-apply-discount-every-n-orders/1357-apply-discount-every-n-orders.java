class Cashier {
     HashMap<Integer,Integer>map=new HashMap<>();
     int n;
     int count=0;
     double discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++)
        {
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double ans=0;
        count++;
        for(int i=0;i<product.length;i++)
        {
           ans+=(amount[i]*map.get(product[i]));
        }
        if(count%n==0)
        {
            ans=(ans*(((double)100-discount)/100));
        }
        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */