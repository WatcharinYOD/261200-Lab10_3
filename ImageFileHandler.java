// Handler สำหรับจัดการไฟล์ประเภท image
public class ImageFileHandler implements Handler {

    private Handler next; // handler ถัดไปใน chain
    private String name;  // ชื่อของ handler

    public ImageFileHandler(String name) {
        this.name = name;
    }

    // กำหนด handler ตัวถัดไป
    public void setNext(Handler next) {
        this.next = next;
    }

    // ตรวจสอบประเภทไฟล์และประมวลผล
    public void process(File file) {
        if (file.getType().equals("image")) {
            System.out.println(name + " processed image file: " + file.getName());
        } else if (next != null) {
            next.process(file); // ส่งต่อ handler ถัดไป
        } else {
            System.out.println("No handler found for file type: " + file.getType());
        }
    }
}