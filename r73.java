package defpackage;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r73 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile r73 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new zq9(charSequence, cls) : super.newEditable(charSequence);
    }
}
