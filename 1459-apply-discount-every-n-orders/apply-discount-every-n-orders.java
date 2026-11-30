class Cashier {
    static Map<Integer,Integer> map;
    static int cid;
    static int n;
    static int discount;



    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.cid = 0;
        this.map = new HashMap<>();
        for(int i = 0;i < products.length;i++){
            map.put(products[i],prices[i]);
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        cid++;
        double bill = 0.0;

            for(int j = 0;j < product.length;j++){
                bill += map.get(product[j])*amount[j];
            }
            if(cid%n == 0){
                bill -= (bill * discount)/100.0;
            }
            return bill;
        
        }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */