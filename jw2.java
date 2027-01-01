package defpackage;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jw2 extends gw2 {
    public final int b;
    public final int c;
    public final String d;
    public final ReadableArray e;

    public jw2(int i2, int i3, String str, ReadableArray readableArray) {
        str.getClass();
        readableArray.getClass();
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = readableArray;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        ao6Var.getClass();
        int i2 = this.b;
        int i3 = this.c;
        String str = this.d;
        ReadableArray readableArray = this.e;
        readableArray.getClass();
        UiThreadUtil.assertOnUiThread();
        g3a g3aVarB = ao6Var.b(i2, "receiveCommand:string");
        if (str == null) {
            j2b.h("Required value was null.");
            return;
        }
        if (g3aVarB.a) {
            return;
        }
        f3a f3aVarD = g3aVarB.d(i3);
        if (f3aVarD == null) {
            throw new RetryableMountingLayerException(jl5.f(i3, "Unable to find viewState for tag: ", " for commandId: ", str));
        }
        ViewManager viewManager = f3aVarD.d;
        if (viewManager == null) {
            throw new RetryableMountingLayerException(dv9.h("Unable to find viewState manager for tag ", i3));
        }
        View view = f3aVarD.a;
        if (view == null) {
            throw new RetryableMountingLayerException(dv9.h("Unable to find viewState view for tag ", i3));
        }
        viewManager.receiveCommand(view, str, readableArray);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return this.b;
    }

    public final String toString() {
        return jl5.f(this.c, "DispatchStringCommandMountItem [", "] ", this.d);
    }
}
