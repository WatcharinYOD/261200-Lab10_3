// คลาส File ใช้เก็บข้อมูลของไฟล์ เช่น ชื่อ ประเภท และ path
public class File {

    private String name;
    private String type;
    private String path;

    // constructor สำหรับกำหนดค่าของไฟล์
    public File(String name, String type, String path) {
        this.name = name;
        this.type = type;
        this.path = path;
    }

    // คืนค่าชื่อไฟล์
    public String getName() {
        return name;
    }

    // คืนค่าประเภทไฟล์
    public String getType() {
        return type;
    }

    // คืนค่า path ของไฟล์
    public String getPath() {
        return path;
    }
}