package designpatterns;
import java.net.URI;
import java.util.*;
public final class TestConfig {
    private final String browser,url; private final int timeout;
    private TestConfig(Builder b) { browser=b.browser; url=b.url; timeout=b.timeout; }
    public static class Builder {
        private String browser="chrome",url; private int timeout=10;
        public Builder browser(String value) { browser=value; return this; }
        public Builder url(String value) { url=value; return this; }
        public Builder timeout(int value) { timeout=value; return this; }
        public TestConfig build() {
            if(browser==null || !Set.of("chrome","edge","firefox").contains(browser) || url==null || timeout<=0) throw new IllegalArgumentException("Invalid configuration");
            URI uri=URI.create(url); if(!Set.of("http","https").contains(String.valueOf(uri.getScheme())) || uri.getHost()==null) throw new IllegalArgumentException("Invalid URL");
            return new TestConfig(this);
        }
    }
    public String toString() { return browser+" | "+url+" | "+timeout+" seconds"; }
}
