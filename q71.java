package defpackage;

import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q71 extends Property {
    public static final q71 a = new q71(s71.class, "circularReveal");

    @Override // android.util.Property
    public final Object get(Object obj) {
        return ((t71) obj).getRevealInfo();
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ((t71) obj).setRevealInfo((s71) obj2);
    }
}
