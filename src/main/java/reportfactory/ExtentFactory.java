package reportfactory;

import com.aventstack.extentreports.ExtentTest;
/**
 * ExtentFactory is a singleton class that manages ExtentTest instances for each thread.
 * It uses ThreadLocal to ensure thread safety when accessing ExtentTest objects.
 */
public class ExtentFactory {
    private static ExtentFactory instance;

    private ExtentFactory() {
    }

    synchronized public static ExtentFactory getInstance() {
        if (instance == null) {
            instance = new ExtentFactory();
        }
        return instance;
    }

    ThreadLocal<ExtentTest> threadedExtent = new ThreadLocal<>();
    public ExtentTest getExtentTest() {
        return threadedExtent.get();
    }

    public void setExtentTest(ExtentTest extentTest) {
        threadedExtent.set(extentTest);
    }

    public void removeExtentTest() {
        if (threadedExtent.get() != null) {
            threadedExtent.remove();
        }
    }
}

