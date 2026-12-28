public class TestMyUtils {
    public static void main(String[] args){
        test_strlen();
    }

    private static void test_strlen() {
        assert MyUtils.strlen("cica") == 4;
        assert MyUtils.strlen("kiscica") == 7;
        assert MyUtils.strlen("") == 0;
        assert MyUtils.strlen("a") == 1;
    }
}
