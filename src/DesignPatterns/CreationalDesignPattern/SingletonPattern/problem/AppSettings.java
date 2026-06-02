package DesignPatterns.CreationalDesignPattern.SingletonPattern.problem;

public class AppSettings {
    private String databaseURL;
    private String apiKey;

    public AppSettings(){
        //Read settings from a config file
        databaseURL = "jdbc:mysql://localhost:3306/mydatabase";
        apiKey = "12345-ABCDE";
    }

    public String getDatabaseURL(){
        return databaseURL;
    }

    public String getApiKey(){
        return apiKey;
    }
}
