package com.project.runner;

    import java.io.File;

    import org.testng.annotations.Listeners;
    import org.testng.annotations.Test;

    import com.aventstack.extentreports.testng.listener.ExtentITestListenerClassAdapter;

    import io.cucumber.testng.AbstractTestNGCucumberTests;

    @Listeners({ExtentITestListenerClassAdapter.class})
    public class TestRunner extends AbstractTestNGCucumberTests {
        
        @Test(priority = 0)
        public void runBankingapplicationsutilizeae() {
            runCucumberFeature("src/test/resources/com/TAP-Demo1/features/BankingApplicationsUtilizeAe.feature");
        }
    
    @Test(priority = 1)
        public void runManagerolesinusermanagement() {
            runCucumberFeature("src/test/resources/com/TAP-Demo1/features/ManageRolesInUserManagement.feature");
        }
    
    @Test(priority = 2)
        public void runLoginscreenforrecruiters() {
            runCucumberFeature("src/test/resources/com/TAP-Demo1/features/LoginScreenForRecruiters.feature");
        }
    
    @Test(priority = 3)
        public void runSheet1() {
            runCucumberFeature("src/test/resources/com/TAP-Demo1/features/Sheet1.feature");
        }
    
    @Test(priority = 4)
        public void runDashboardnavigationandexport() {
            runCucumberFeature("src/test/resources/com/TAP-Demo1/features/DashboardNavigationAndExport.feature");
        }
    
            
    private void runCucumberFeature(String featurePath) {
            String featureName = new File(featurePath).getName().replace(".feature", "");

            String[] argv = new String[] {
                featurePath,
                "--plugin", "pretty",
                "--plugin", "html:target/cucumber-reports/html-" + featureName + ".html",
                "--plugin", "json:target/cucumber-reports/" + featureName + ".json",
                "--plugin", "junit:target/cucumber-reports/" + featureName + ".xml"
            };

            io.cucumber.core.cli.Main.run(argv, Thread.currentThread().getContextClassLoader());
        }
    }
    