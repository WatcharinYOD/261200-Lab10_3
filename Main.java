// คลาส Main ใช้สำหรับทดสอบการทำงานของ Chain of Responsibility
public class Main {

    public static void main(String[] args) {

        // สร้าง handler แต่ละประเภท
        TextFileHandler textHandler = new TextFileHandler("Text Handler");
        DocumentFileHandler documentHandler = new DocumentFileHandler("Document Handler");
        ImageFileHandler imageHandler = new ImageFileHandler("Image Handler");

        // เชื่อม chain ของ handler
        textHandler.setNext(documentHandler);
        documentHandler.setNext(imageHandler);

        // สร้างไฟล์ตัวอย่าง
        File textFile = new File("README.txt", "text", "/home/docs");
        File docFile = new File("Document.doc", "document", "/home/docs");
        File imageFile = new File("Picture.jpg", "image", "/home/images");
        File audioFile = new File("Song.mp3", "audio", "/home/audio");

        // เริ่มประมวลผลไฟล์จาก handler ตัวแรก
        System.out.println("Processing text file:");
        textHandler.process(textFile);

        System.out.println("Processing document file:");
        textHandler.process(docFile);

        System.out.println("Processing image file:");
        textHandler.process(imageFile);

        System.out.println("Processing audio file:");
        textHandler.process(audioFile);
    }
}