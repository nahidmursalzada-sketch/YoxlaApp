package suite;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import runners.*;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        WrongRunner.class,
        OwnerApartmentRunner.class,
        MtkRunner.class,
        WritetousRunner.class,
        LanguageRunner.class,
        UsageRulesRunner.class,
        CityRunner.class,
        ChosenRunner.class,
        SubscriberRunner.class

})
public class YoxlaSuite {

}
