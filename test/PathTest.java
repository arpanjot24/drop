import app.drop.Server;

/** Self-check for folder names arriving from other devices. Run: java -ea -cp build/classes:build/t PathTest */
public class PathTest {
    static void is(String in, String want) {
        String got = Server.safePath(in);
        assert got.equals(want) : in + " -> " + got + ", wanted " + want;
    }
    public static void main(String[] a) {
        is("photo.jpg", "photo.jpg");
        is("Trip/day 1/a.jpg", "Trip/day 1/a.jpg");
        is("../../etc/passwd", "etc/passwd");
        is("a/../b/./c.txt", "a/b/c.txt");
        is("C:\\\\Users\\\\x\\\\f.txt", "C:/Users/x/f.txt");
        is("/abs/x", "abs/x");
        is(".hidden/.env", "file.hidden/file.env");
        is("", "file");
        is("../..", "file");
        System.out.println("PATH_OK");
    }
}
