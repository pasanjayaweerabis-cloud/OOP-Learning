public class User {
     private String userName;
     private String userID;
     private String email;
     private String password;



     // Getting , no need parameters just need return type
    public String getUserName(){
         return  userName;
     }

     // Setting
    public void setUserName(String userName){
        this.userName = userName;
        System.out.println(userName);
        System.out.println(this.userName);
    }


}
