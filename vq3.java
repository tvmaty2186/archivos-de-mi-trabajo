package defpackage;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vq3 {
    public final oz6 a;
    public final /* synthetic */ FloatingActionButton b;

    public vq3(FloatingActionButton floatingActionButton, oz6 oz6Var) {
        this.b = floatingActionButton;
        this.a = oz6Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vq3) && ((vq3) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
