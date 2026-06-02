package DesignPatterns.CreationalDesignPattern.SingletonPattern.solution;

public class WithSignletonPattern {

    public static void main(String[] args) {
        AppSettings appSettings = AppSettings.getInstance(); //change this code
        AppSettings appSettingsCopy = AppSettings.getInstance();

        System.out.println(appSettingsCopy.getApiKey());
        System.out.println(appSettings.getApiKey());

        System.out.println(appSettingsCopy == appSettings);
    }
}
