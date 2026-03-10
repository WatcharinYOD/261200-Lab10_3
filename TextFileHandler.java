// Handler สำหรับจัดการไฟล์ประเภท text
public class TextFileHandler implements Handler {

    private Handler next; // handler ถัดไปใน chain
    private String name;  // ชื่อของ handler

    public TextFileHandler(String name) {
        this.name = name;
    }

    // กำหนด handler ตัวถัดไป
    public void setNext(Handler next) {
        this.next = next;
    }

    // ตรวจสอบประเภทไฟล์และประมวลผล
    public void process(File file) {
        if (file.getType().equals("text")) {
            System.out.println(name + " processed text file: " + file.getName());
        } else if (next != null) {
            next.process(file); // ส่งต่อไป handler ถัดไป
        } else {
            System.out.println("No handler found for file type: " + file.getType());
        }
    }
}