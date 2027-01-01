package defpackage;

import com.facebook.react.fabric.mounting.mountitems.MountItem;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zg2 implements MountItem {
    public final int a;
    public final int b;

    public zg2(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        ao6Var.getClass();
        g3a g3aVarA = ao6Var.a(this.a);
        if (g3aVarA == null) {
            return;
        }
        g3aVarA.c(this.b);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return this.a;
    }
}
