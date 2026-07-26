import java.util.*;


public class Bounder {


   private final List<String> elements;
   private final int capacity; 

   // ===== Creator =====
   /**
    * สร้างObjectว่าง
    */
   public Bounder() {
        this.elements = new ArrayList<>();
        this.capacity = 0;
        
    }
    /**
     * สร้างArrayListจากข้อมูลที่ใส่
     * @param element คือ ข้อมูลเริ่มต้น
     */
    public Bounder(List<String> element) {
        this.elements = new ArrayList<>(element);
        this.capacity = elements.size();
    }
    
   
    // Push Mutators
    /**
     * เพิ่มข้อมูลลงในArrayListตัวแหน่งสุดท้าย
     * @param s ข้อมูลที่ต้องการเพิ่ม
     * @return true เมื่อเพิ่มลงในArrayListสำเร็จ
     */
    public boolean push(String s) {
        if(elements.isEmpty() ) return false;
        if(elements.size() >capacity)  return false;
        elements.add(s);
        return true;
    }
    //Mutators
    /**
     * ลบข้อมูลล่าสุด
     * @return true เมื่อลบสำเร็จ
     */
    public boolean pop() {
        if(elements.isEmpty()) return false;
        elements.remove(capacity-1);
        return true;   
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
        return true;
    }
    /**
     * หาขนาดของArrayList
     * @return ขนาดของArrayList
     */

    public int size() {
        return capacity;   
    }
    /**
     * หาข้อมูลในArrayList
     * @param s ข้อมูลที่ต้องการหา
     * @return true เมื่อเจอข้อมูลที่ต้องการ 
     */

    public boolean contains(String s) {
        return elements.contains(s);
    }

    /**
     * คืนข้อมูลทั้งหมด
     * @return คืนข้อมูลทั้งหมด
     */

     public List<String> elements() {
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
        return new Bounder(copy);   
    }   

}








 