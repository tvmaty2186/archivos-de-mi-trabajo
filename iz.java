package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class iz {
    public static final Object[] a(int i2, Object[] objArr) {
        Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
        objNewInstance.getClass();
        return (Object[]) objNewInstance;
    }

    public static final void b(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        l2c.i(ij6.j(i2, i3, "toIndex (", ") is greater than size (", ")."));
    }
}
