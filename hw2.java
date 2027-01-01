package defpackage;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hw2 extends gw2 {
    public final int b;
    public final int c;
    public final int d;
    public final ReadableArray e;

    public hw2(int i2, int i3, int i4, ReadableArray readableArray) {
        readableArray.getClass();
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = readableArray;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        ao6Var.getClass();
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        ReadableArray readableArray = this.e;
        readableArray.getClass();
        UiThreadUtil.assertOnUiThread();
        g3a g3aVarB = ao6Var.b(i2, "receiveCommand:int");
        if (g3aVarB.a) {
            return;
        }
        f3a f3aVarD = g3aVarB.d(i3);
        if (f3aVarD == null) {
            throw new RetryableMountingLayerException(jl5.e(i3, i4, "Unable to find viewState for tag: [", "] for commandId: "));
        }
        ViewManager viewManager = f3aVarD.d;
        if (viewManager == null) {
            throw new RetryableMountingLayerException(dv9.h("Unable to find viewManager for tag ", i3));
        }
        View view = f3aVarD.a;
        if (view == null) {
            throw new RetryableMountingLayerException(dv9.h("Unable to find viewState view for tag ", i3));
        }
        viewManager.receiveCommand(view, i4, readableArray);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return this.b;
    }

    public final String toString() {
        return jl5.e(this.c, this.d, "DispatchIntCommandMountItem [", "] ");
    }
}
