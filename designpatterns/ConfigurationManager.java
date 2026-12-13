package designpatterns;
import java.util.*;
import java.io.*;
import java.nio.file.*;
public final class ConfigurationManager {
    private static final ConfigurationManager INSTANCE=new ConfigurationManager();
    private final Properties properties=new Properties();
    private ConfigurationManager() {
        try(InputStream in=Files.newInputStream(Path.of("designpatterns/config.properties"))) { properties.load(in); }
        catch(IOException e) { throw new UncheckedIOException(e); }
    }
    public static ConfigurationManager getInstance() { return INSTANCE; }
    public String get(String key) { return Objects.requireNonNull(properties.getProperty(key),"Missing property: "+key); }
}
