package defpackage;

import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class mhb {
    public static final Lazy a = a.b(new ehb(2));
    public static final Lazy b = a.b(new ehb(3));
    public static final Lazy c = a.b(new ehb(4));
    public static final Lazy d = a.b(new ehb(5));

    public static sq4 a(int i2) {
        Lazy lazy = a;
        if (i2 != 1) {
            return i2 != 2 ? (fu9) lazy.getValue() : (eh) b.getValue();
        }
        return (fu9) lazy.getValue();
    }
}
