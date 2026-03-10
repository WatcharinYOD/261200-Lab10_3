// Interface สำหรับ Handler ใน Chain of Responsibility
// กำหนดเมธอดสำหรับตั้ง handler ถัดไป และประมวลผลไฟล์
public interface Handler {

    void setNext(Handler next); // กำหนด handler ตัวถัดไปใน chain

    void process(File file); // ประมวลผลไฟล์ที่รับเข้ามา
}