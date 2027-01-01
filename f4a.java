package defpackage;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f4a implements MountItem {
    public final int a;
    public final ReadableMap b;

    public f4a(int i2, ReadableMap readableMap) {
        readableMap.getClass();
        this.a = i2;
        this.b = readableMap;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        ReadableMap readableMap = this.b;
        int i2 = this.a;
        ao6Var.getClass();
        try {
            ao6Var.g(i2, readableMap);
            UiThreadUtil.assertOnUiThread();
            if (readableMap == null) {
                return;
            }
            ao6Var.d(i2).i(i2, readableMap, Boolean.TRUE);
        } catch (Exception unused) {
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return -1;
    }

    public final String toString() {
        String string = FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT ? this.b.toHashMap().toString() : "<hidden>";
        string.getClass();
        return jl5.f(this.a, "SYNC UPDATE PROPS [", "]: ", string);
    }
}
