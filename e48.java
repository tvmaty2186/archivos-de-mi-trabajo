package defpackage;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e48 implements MountItem {
    public final int a;
    public final int b;
    public final ReadableMap c;
    public final pv9 d;
    public final boolean e;
    public final String f;

    public e48(int i2, int i3, String str, ReadableMap readableMap, pv9 pv9Var, boolean z) {
        this.a = i2;
        this.b = i3;
        this.c = readableMap;
        this.d = pv9Var;
        this.e = z;
        String str2 = (String) cj3.a.get(str);
        this.f = str2 != null ? str2 : str;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        ao6Var.getClass();
        g3a g3aVarA = ao6Var.a(this.a);
        if (g3aVarA == null) {
            xi3.f(FabricUIManager.TAG, "Skipping View PreAllocation; no SurfaceMountingManager found for [" + this.a + "]");
            return;
        }
        String str = this.f;
        int i2 = this.b;
        ReadableMap readableMap = this.c;
        pv9 pv9Var = this.d;
        boolean z = this.e;
        UiThreadUtil.assertOnUiThread();
        if (!g3aVarA.a && g3aVarA.d(i2) == null) {
            g3aVarA.b(str, i2, readableMap, pv9Var, null, z);
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return this.a;
    }

    public final String toString() {
        String string;
        String string2;
        StringBuilder sb = new StringBuilder("PreAllocateViewMountItem [");
        sb.append(this.b);
        sb.append("] - component: ");
        sb.append(this.f);
        sb.append(" surfaceId: ");
        sb.append(this.a);
        sb.append(" isLayoutable: ");
        sb.append(this.e);
        if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT) {
            sb.append(" props: ");
            String str = "<null>";
            ReadableMap readableMap = this.c;
            if (readableMap == null || (string = readableMap.toString()) == null) {
                string = "<null>";
            }
            sb.append(string);
            sb.append(" state: ");
            pv9 pv9Var = this.d;
            if (pv9Var != null && (string2 = pv9Var.toString()) != null) {
                str = string2;
            }
            sb.append(str);
        }
        return sb.toString();
    }
}
