import org.junit.Test;
import static com.google.common.truth.Truth.assertThat;

public class class05test {
    @Test
    public void intlisttest() {
        //corner cases are checked in the test
        IntList l2 = new IntList(6, new IntList(67, new IntList(69, null)));
        assertThat(l2.size()).isEqualTo(3);
        assertThat(l2.get(1)).isEqualTo(67);
        assertThat(l2.getiterative(1)).isEqualTo(67);
        IntList incremented=l2.incrementrecursivenondestructive();
        assertThat(incremented.get(1)).isEqualTo(68);
        assertThat(incremented.get(0)).isEqualTo(7);
        assertThat(incremented.size()).isEqualTo(3);




    }
}