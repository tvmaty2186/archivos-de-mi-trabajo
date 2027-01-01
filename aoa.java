package defpackage;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class aoa extends GuardedRunnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ UIManagerModule c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aoa(UIManagerModule uIManagerModule, ReactApplicationContext reactApplicationContext, int i2, Object obj) {
        super(reactApplicationContext);
        this.c = uIManagerModule;
        this.a = i2;
        this.b = obj;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        zna znaVar = this.c.mUIImplementation;
        vg9 vg9Var = znaVar.d;
        int i2 = this.a;
        yk8 yk8VarA = vg9Var.a(i2);
        if (yk8VarA != null) {
            yk8VarA.f(this.b);
            znaVar.f();
        } else {
            xi3.o("ReactNative", "Attempt to set local data for view with unknown tag: " + i2);
        }
    }
}
