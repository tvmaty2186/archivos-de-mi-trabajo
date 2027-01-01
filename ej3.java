package defpackage;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.fabric.FabricUIManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ej3 extends GuardedRunnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej3(Object obj, ReactContext reactContext, int i2) {
        super(reactContext);
        this.a = i2;
        this.b = obj;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((FabricUIManager) obj).mMountItemDispatcher.e();
                break;
            default:
                ((zoa) obj).c();
                break;
        }
    }
}
