package defpackage;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class boa extends GuardedRunnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ UIManagerModule d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public boa(UIManagerModule uIManagerModule, ReactApplicationContext reactApplicationContext, int i2, int i3, int i4) {
        super(reactApplicationContext);
        this.d = uIManagerModule;
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        UIManagerModule uIManagerModule = this.d;
        vg9 vg9Var = uIManagerModule.mUIImplementation.d;
        int i2 = this.a;
        yk8 yk8VarA = vg9Var.a(i2);
        if (yk8VarA == null) {
            xi3.o("ReactNative", "Tried to update non-existent root tag: " + i2);
        } else {
            zk8 zk8Var = (zk8) yk8VarA;
            zk8Var.v = Integer.valueOf(this.b);
            zk8Var.w = Integer.valueOf(this.c);
        }
        uIManagerModule.mUIImplementation.e(-1);
    }
}
