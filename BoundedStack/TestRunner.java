
/**
 * TestRunner
 */
public class TestRunner {
    private static int passed = 0;
    private static int failed = 0;

    /**
     * helper กลาง - พิมพ์ PASS/FAIL และนับจำนวนให้เอง
     */
    private static void check(String name, boolean condition){
        if (condition) {
            passed++;
            System.out.println("[PASS]" + name);
        } else{
            failed++;
            System.out.println("[faIL]" + name);
        }
    }

    public static void main(String[] args) {
        //ทดสอบ assertion
        boolean assertsOn = false;
        assert assertsOn = true;
        if (!assertsOn) {
            System.out.println("assertion disabled");
        }
        System.out.println("=== stack test ===\n");

        //เรียกใช้งาน test ต่างๆ
        TestCreator();
        TestPush();
        Testpop();
        Testpeek();

        //สรุปผลทดสอบ
        System.out.println("\n=== Summary ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total : " + (passed + failed));
        System.out.println(failed == 0 ? "ALL TESTS PASSED" : "SOME TESTS FAILED");

        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void TestCreator(){
        System.out.println("-- creator Test --");
        //
    }

    private static void TestPush(){
        System.out.println("-- Push Test --");
        //
    }
     private static void Testpop(){
        System.out.println("-- Pop Test --");
        //
    }
    
    private static void Testpeek(){
        System.out.println("-- peek Test --");
        //
    }
}