package DesignPattern.StructuralDesignPattern.b_CompositeDesignPattern;

public class Main {
    public static void main(String[] args) {
        File resume = new File("Resume.pdf", 10);
        File java = new File("Java.pdf", 20);
        File dsa = new File("DSA.pdf", 30);
        File photo = new File("Photo.jpg", 40);
        File profile = new File("Profile.jpg", 50);

        Folder documents = new Folder("Documents");
        documents.add(java);
        documents.add(dsa);

        Folder personal = new Folder("Personal");
        personal.add(profile);

        Folder images = new Folder("Images");
        images.add(photo);
        images.add(personal);

        Folder root = new Folder("Root");
        root.add(documents);
        root.add(images);
        root.add(resume);

        System.out.println(resume.getSize());
        System.out.println(documents.getSize());
        System.out.println(images.getSize());
        System.out.println(root.getSize());

        root.display();
    }
}
