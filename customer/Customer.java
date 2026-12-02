package customer;

public class Customer {
    private int num=101;
    private String customerId="C_101";
        private String name;   
         private String email;    
         private String phone;
         Customer(String customerId,String name,String email,String phone){
            
            this.customerId="C_"+this.num;
            this.name=name;
            this.email = email;
            this.phone = phone;
            this.num++;
         }
         public String getCustomerID(){
            return this.customerId;
         }

         public void setCustomerID(String customerId){
             this.customerId= customerId;
         }
         public String getName(){
            return this.name;
         }
         public void setName(String name){
            this.name = name;
         }
         public String getEmail(){
            return this.email;
         }
         public void setEmail(String email){
            this.email = email;
         }
         public String getPhone(){
            return this.phone;
         }
         public void setPhone(String phone){
            this.phone = phone;
         }

         public String toString(){
            return "Customer ID:"+this.customerId+"\nCustomer Name:"+this.name+"\nEmail:"+this.email+"\nPhone:"+this.phone;
         }

         
         
}
