package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class mga {
    public static final x90 a;

    static {
        List list = Collections.EMPTY_LIST;
        if (list.size() <= 32) {
            a = new x90(Collections.unmodifiableList(list));
        } else {
            j2b.h("Invalid size");
        }
    }

    public mga(x90 x90Var) {
        gf8.m(x90Var, "parent");
    }
}
