package Hook;
 
import java.io.IOException;

import Base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
public class Hooks {
     @Before
     public void setup() throws IOException {
    	 DriverFactory.initDriver();
     }
     @After
     public void closure() {
    	 DriverFactory.quitDriver();
     }
}
