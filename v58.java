package defpackage;

import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.ViewManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v58 implements MountItem {
    public final int a;
    public final String b;
    public final ReadableMapBuffer c;

    public v58(int i2, String str, ReadableMapBuffer readableMapBuffer) {
        str.getClass();
        readableMapBuffer.getClass();
        this.a = i2;
        this.b = str;
        this.c = readableMapBuffer;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        ao6Var.getClass();
        int i2 = this.a;
        g3a g3aVarA = ao6Var.a(i2);
        if (g3aVarA != null) {
            String str = this.b;
            ReadableMapBuffer readableMapBuffer = this.c;
            if (g3aVarA.a) {
                return;
            }
            ViewManager viewManagerA = g3aVarA.g.a(str);
            qba qbaVar = g3aVarA.c;
            yzb.f(qbaVar);
            viewManagerA.experimental_prefetchResources(i2, qbaVar, readableMapBuffer);
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return this.a;
    }

    public final String toString() {
        return "PrefetchResourcesMountItem";
    }
}
