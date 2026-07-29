import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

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
        TestProducer();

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
    //ทดสอบ creater
    private static void TestCreator(){
        System.out.println("-- creator Test --");
        Bounder empty = new Bounder();
        check("ทดสอบขนาดว่าง", empty.size() == 0);
        check("ทดสอบว่าไม่มีข้อมูลจริงๆ", !empty.contains("อะไรซักอย่าง"));

        Bounder s = new Bounder(Arrays.asList("A", "B", "C"));
        check("เช็คขนาด 3", s.size() == 3);
        check("เช็คข้อมูลภายในถูกต้อง", s.contains("B"));
        check("เช็คลำดับถูกต้อง", s.elements().equals(Arrays.asList("A", "B", "C")));

        //เช็คขอบล่าง
        Bounder bottomEmpty = new Bounder(new ArrayList<String>());
        check("new stack ว่าง",  bottomEmpty.size() ==0);

        //ทสอบ exception จาก input ที่ผิด
        /*boolean T1 = false;
        try {
            new Bounder(Arrays.asList("A", null));
        } catch (IllegalArgumentException e) {
            T1 = true;
        }
        check("ไม่มีข้อมูล null", T1);
        */
        boolean T2 = false;
        try {
            new Bounder(null);
        } catch (IllegalArgumentException e) {
            T2 = true;
        }
        check("มีข้อมูลจริง", T2);
    }
    //เช็ค mutator

    //เช็ค push รักษาตำแหน่ง
    private static void TestPush(){
        System.out.println("-- Push Test --");
        
        Bounder s = new Bounder();
        check("เพิ่มข้อมูล", s.push("A"));
        check("ขนาดหลังเพิ่มข้อมูล", s.size() == 1);
        check("ข้อมูลถูกเพิ่มจริง", s.contains("A"));

        s.push("B");
        s.push("C");
        check("ลำดับข้อมูลถูกต้อง", s.elements().equals(Arrays.asList("A", "B", "C")));

        //ทดสอบ exception เมื่อ input ผิดเงื่อนไข
        boolean T1 = false;
        try {
            s.push("");
        } catch (IllegalArgumentException e) {
            T1 = true;
        }
        check("push ค่าว่าง แล้วโยน exception", T1);

        boolean T2 = false;
        try {
            s.push(null);
        } catch (IllegalArgumentException e) {
            T2 = true;
        }
        check("push ค่า null แล้วโยน excetion", T2);

        check("เพิ่มค่าไม่ได้แล้วขนาดเท่าเดิม", s.size() == 3);
    }
    //ทดสอบ mutator

    //เช็ค pop
     private static void Testpop(){
        System.out.println("-- Pop Test --");
        Bounder s = new Bounder(Arrays.asList("A", "B", "C"));
        check("pop 1 ค่า", s.pop());
        check("เช็คขนาดหลัง pop", s.size() == 2);
        check("เช็คว่าค่าถูกpopแล้วจริง", !s.contains("C"));
        check("ลำดับหลังpopเหมือนเดิม", s.elements().equals(Arrays.asList("A", "B")));

        s.pop(); s.pop();
        check("ขนาดหลังจากลบจนหมด", s.size() == 0);
        check("pop ไม่ได้ถ้าไม่มีข้อมูล", !s.pop());
    }
    //ทดสอบ obsever

    //ทดสอย peek
    private static void Testpeek(){
        System.out.println("-- peek Test --");

        Bounder s = new Bounder(Arrays.asList("A", "B"));
        check("ขนาด", s.size() == 2);
        check("เช็คข้อมูลที่มีจริง", s.contains("A"));
        check("เช็คข้อมูลที่ไม่มี", !s.contains("Z"));
        check("เช็คลำดับ", s.elements().equals(Arrays.asList("A", "B")));

        int before = s.size();
        s.size();
        s.contains("A");
        s.elements();
        check("ไม่มี side effect หลังจากใช้งาน", s.size() == before);
    }

    //ทดสอบ producer ต้องไม่แก้ตัวเดิม
    private static void TestProducer(){
        System.out.println("-- producer test (shuffled) --");
        Bounder original = new Bounder(Arrays.asList("A", "B", "C", "D"));
        Bounder shuffled = original.shuffled();

        check("ขนาดหลังสลับเท่าเดิม", shuffled.size() == original.size());
        List<String> a = new ArrayList<String>(original.elements());
        List<String> b = new ArrayList<String>(shuffled.elements());
        Collections.sort(a);
        Collections.sort(b);

        check("หลังสลับข้อมูลเหมือนเดิม", a.equals(b));
        check("การสุ่มไม่ได้เปลี่ยนช้อมูล", original.elements().equals(Arrays.asList("A", "B", "C", "D")));

        //ทดสอบตัวเดิม
        shuffled.push("E");
        check("ตัวเก่าไม่เปลี่ยนเมื่อเพิ่มข้อมูลตัวใหม่", original.size()==4);

        //ทดสอบ subBounder (ที่อุส่าเขียนมาแต่ check แค่2ตัว เพราะคิดไม่ออกแล้วครับว่าจะ test อะไรอีกดี พอดีเป็นมือใหม่หัดเขียน test ครับ)
        System.out.println(" -- test subBounder --");
        Bounder subTest = new Bounder(Arrays.asList("A", "B", "C", "D"));
            //subTest.subBounder(1, 2);
        
            //Bounder tester = new Bounder(Arrays.asList("B", "C"));
        check("ขนาดหลังสับ", subTest.subBounder(1, 3).size() == 2);
        check("ข้อมูลหลังตัดถูกต้อง", subTest.subBounder(1, 3).equals(new Bounder(Arrays.asList("B", "C"))));
    }
}