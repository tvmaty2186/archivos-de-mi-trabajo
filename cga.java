package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cga {
    public final int a;
    public final View b;

    public cga(int i2, View view) {
        this.a = i2;
        this.b = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cga) && ((cga) obj).a == this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }
}
