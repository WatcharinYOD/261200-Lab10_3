// Handler สำหรับจัดการไฟล์ประเภท document
public class DocumentFileHandler implements Handler {

    private Handler next; // handler ถัดไปใน chain
    private String name;  // ชื่อของ handler

    public DocumentFileHandler(String name) {
        this.name = name;
    }

    // กำหนด handler ถัดไป
    public void setNext(Handler next) {
        this.next = next;
    }

    // ตรวจสอบประเภทไฟล์และประมวลผล
    public void process(File file) {
        if (file.getType().equals("document")) {
            System.out.println(name + " processed document file: " + file.getName());
        } else if (next != null) {
            next.process(file); // ส่งต่อ handler ถัดไป
        } else {
            System.out.println("No handler found for file type: " + file.getType());
        }
    }
}