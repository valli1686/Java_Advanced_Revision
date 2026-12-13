package designpatterns;
public class Main {
    public static void main(String[] args) {
        ConfigurationManager manager=ConfigurationManager.getInstance();
        for(String browser:new String[]{"chrome","firefox","edge"}) {
            TestConfig config=new TestConfig.Builder().browser(browser).url(manager.get("url")).timeout(Integer.parseInt(manager.get("timeout"))).build();
            System.out.println(config);
        }
        System.out.println("Same singleton: "+(manager==ConfigurationManager.getInstance()));
    }
}
