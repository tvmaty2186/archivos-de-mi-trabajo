package defpackage;

import java.util.List;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class id1 extends hd1 {
    public static k86 A(List list) {
        list.getClass();
        return new k86(list);
    }

    public static final int y(int i2, List list) {
        if (i2 >= 0 && i2 <= list.size() - 1) {
            return (list.size() - 1) - i2;
        }
        StringBuilder sbM = js1.m(i2, "Element index ", " must be in range [");
        sbM.append(new IntRange(0, list.size() - 1, 1));
        sbM.append("].");
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    public static final int z(int i2, List list) {
        if (i2 >= 0 && i2 <= list.size()) {
            return list.size() - i2;
        }
        StringBuilder sbM = js1.m(i2, "Position index ", " must be in range [");
        sbM.append(new IntRange(0, list.size(), 1));
        sbM.append("].");
        throw new IndexOutOfBoundsException(sbM.toString());
    }
}
