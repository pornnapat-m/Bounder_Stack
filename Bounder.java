import java.util.*;

public class Bounder {


   private final List<String> elements;
   private final int capacity; 

   //Abstraction Function:AF(elements) = ข้อมูลที่จะถูกอ่าน/ใช้งาน ตามลำดับ

   //Representation Invariant:
   //ใน elements ต้องมีข้อมูล
   //ข้อมูลใน elements ต้องมีค่าจริงๆ
   //ข้อมูลใน elements ต้องไม่เป็นค่าว่าง

   // ===== Creator =====
   /**
    * สร้างObjectว่าง
    */
   public Bounder() {
        this.elements = new ArrayList<>();
        this.capacity = 0;
        
    }
    /**
     * ในlistต้องข้อมูล
     * ข้อมูลแต่ละตัวจะต้องไม่เป็นค่าว่าง
     */

    private void checkRep(){
        assert elements !=null:"ในlistมีข้อมูล";
        for(String s:elements){
             assert s!=null:"มีข้อมูล";
            assert s.trim()!="":"มีข้อมูล";
        }

    }
    /**
     * สร้างArrayListจากข้อมูลที่ใส่
     * @param element คือ ข้อมูลเริ่มต้น
     */
    public Bounder(List<String> element) {
        if(element == null ) throw new IllegalArgumentException("ไม่มีข้อมูลเริ่มต้น");
        this.elements = new ArrayList<>(element);
        this.capacity = elements.size();
        for (String s : element) {
            if(s.trim()==""){throw new IllegalArgumentException();}
            
        }
       checkRep();
    }
   
    // Push Mutators

    /**
     * เพิ่มข้อมูลลงในArrayListตัวแหน่งสุดท้าย
     * @param s ข้อมูลที่ต้องการเพิ่ม
     * @return true เมื่อเพิ่มลงในArrayListสำเร็จ
     */
    public boolean push(String s) {
        if(s == null || s.trim().isEmpty()) throw new IllegalArgumentException("ไม่มีข้อมูล");
        //if(elements.size() >capacity)  return false;
        elements.add(s);
        checkRep();
        return true;
    }
    //Mutators

    /**
     * ลบข้อมูลล่าสุด
     * @return true เมื่อลบสำเร็จ
     */
    public boolean pop() {
        if(elements.isEmpty()) return false;

        // elements.remove(capacity-1);
        // checkRep();
        // return true;

        boolean isRemove = elements.remove(elements.size()-1) != null;
        if (isRemove) {
            checkRep();
        }
        return isRemove;
    }
    
    //Observer

    /**
     * อ่านข้อมูลล่าสุด
     * @return
     */
    public boolean peek() {
        if (elements.isEmpty()) {
            return false;
        }
        elements.get(capacity - 1);
        checkRep();
        return true;
    }
    /**
     * หาขนาดของArrayList
     * @return ขนาดของArrayList
     */

    public int size() {
        checkRep();
        return elements.size();   
    }
    /**
     * หาข้อมูลในArrayList
     * @param s ข้อมูลที่ต้องการหา
     * @return true เมื่อเจอข้อมูลที่ต้องการ 
     */

    public boolean contains(String s) {
        checkRep();
        return elements.contains(s);
    }

    /**
     * คืนข้อมูลทั้งหมด
     * @return คืนข้อมูลทั้งหมด
     */

     public List<String> elements() {
        checkRep();
        return new ArrayList<> (elements);   
    }

    //producer

    /**
     * คืนข้อมูลใหม่ที่สลับตำแหน่งข้อมูลแล้ว
     * @return ข้อมูลที่สลับตำแหน่งแล้ว
     */
    public Bounder shuffled() {
        List<String> copy = new ArrayList<>(elements);
        Collections.shuffle(copy);
        checkRep();
        return new Bounder(copy);   
    }   
    /**
     * สร้างเฉพาะข้อมูลส่วนที่สนใจออกมา
     * @param startIndex ตำแหน่งแรกของข้อมูลที่สนใจ
     * @param endIndex ตำแหน่งสุดท้ายของข้อมูลที่สนใจ
     * @return ข้อมูลจากตำแหน่งที่สนใจ
     */
    public Bounder subBounder(int startIndex, int endIndex) {
    if (startIndex < 0 || endIndex > elements.size() || startIndex > endIndex) {
        throw new IllegalArgumentException("");
    }

    ArrayList<String> subElement = new ArrayList<>(elements.subList(startIndex, endIndex));
    checkRep();
    return new Bounder(subElement);
    }

    //สารถึงอาจารย์ต่อที่เคารพรัก ในส่วนของ override นี้พวกเราไม่เข้าใจว่าทำงานอย่างไร แต่ เพื่อนสนิท(AI) พาทำแล้วมันทำได้ 
    //หากอาจารย์มีเวลาว่างหรือสามารถอธิบายให้พวกผมเข้าใจได้ สามารถสอนพวกเราได้ที่ jaruphat.ka@ku.th งับ
    @Override
    public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Bounder other = (Bounder) obj;
    // เอา List elements ของทั้งสองตัวมาเทียบกัน
    return this.elements.equals(other.elements);
}
}








 
