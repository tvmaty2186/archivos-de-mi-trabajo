package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hj3 extends rc4 {
    public volatile boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ FabricUIManager e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj3(FabricUIManager fabricUIManager, ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.e = fabricUIManager;
        this.b = true;
        this.c = false;
        this.d = false;
    }

    @Override // defpackage.rc4
    public final void a(long j) {
        this.d = false;
        if (!this.b) {
            xi3.o(FabricUIManager.TAG, "Not flushing pending UI operations: exception was previously thrown");
            return;
        }
        if (this.e.mDestroyed) {
            xi3.o(FabricUIManager.TAG, "Not flushing pending UI operations: FabricUIManager is destroyed");
            return;
        }
        if ((this.e.mDriveCxxAnimations || d12.c.cxxNativeAnimatedEnabled()) && this.e.mBinding != null) {
            this.e.mBinding.driveCxxAnimations();
        }
        if (this.e.mBinding != null) {
            this.e.mBinding.drainPreallocateViewsQueue();
        }
        try {
            try {
                this.e.mMountItemDispatcher.c(j);
                this.e.mMountItemDispatcher.e();
                b();
                this.e.mSynchronousEvents.clear();
            } catch (Exception e) {
                xi3.g(FabricUIManager.TAG, "Exception thrown when executing UIFrameGuarded", e);
                this.b = false;
                throw e;
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }

    public final void b() {
        if (this.d || !this.c) {
            return;
        }
        this.d = true;
        fh8 fh8Var = fh8.f;
        if (fh8Var != null) {
            fh8Var.b(ReactChoreographer$CallbackType.DISPATCH_UI, this);
        } else {
            j2b.h("ReactChoreographer needs to be initialized.");
        }
    }
}
