package defpackage;

import com.facebook.react.runtime.BridgelessAtomicRef$State;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class as0 {
    public volatile Object a;
    public final Object b;
    public volatile BridgelessAtomicRef$State c = BridgelessAtomicRef$State.Init;
    public volatile String d = "";

    public as0(b8a b8aVar) {
        this.a = b8aVar;
        this.b = this.a;
    }

    public final synchronized Object a() {
        Object obj;
        obj = this.a;
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return obj;
    }

    public final synchronized Object b() {
        return this.a;
    }

    public final Object c(li8 li8Var) {
        boolean z;
        Object objA;
        Object objA2;
        synchronized (this) {
            BridgelessAtomicRef$State bridgelessAtomicRef$State = this.c;
            BridgelessAtomicRef$State bridgelessAtomicRef$State2 = BridgelessAtomicRef$State.Success;
            if (bridgelessAtomicRef$State == bridgelessAtomicRef$State2) {
                return a();
            }
            if (this.c == BridgelessAtomicRef$State.Failure) {
                throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.d);
            }
            BridgelessAtomicRef$State bridgelessAtomicRef$State3 = this.c;
            BridgelessAtomicRef$State bridgelessAtomicRef$State4 = BridgelessAtomicRef$State.Creating;
            boolean z2 = false;
            if (bridgelessAtomicRef$State3 != bridgelessAtomicRef$State4) {
                this.c = bridgelessAtomicRef$State4;
                z = true;
            } else {
                z = false;
            }
            Unit unit = Unit.a;
            if (z) {
                try {
                    this.a = li8Var.a();
                    synchronized (this) {
                        this.c = bridgelessAtomicRef$State2;
                        notifyAll();
                        objA = a();
                    }
                    return objA;
                } catch (RuntimeException e) {
                    synchronized (this) {
                        this.c = BridgelessAtomicRef$State.Failure;
                        this.d = String.valueOf(e.getMessage());
                        notifyAll();
                        Unit unit2 = Unit.a;
                        x7c.o("BridgelessAtomicRef: Failed to create object.", e);
                        return null;
                    }
                }
            }
            synchronized (this) {
                while (this.c == BridgelessAtomicRef$State.Creating) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                if (this.c == BridgelessAtomicRef$State.Failure) {
                    throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.d);
                }
                objA2 = a();
            }
            return objA2;
        }
    }

    public final synchronized void d() {
        this.a = this.b;
        this.c = BridgelessAtomicRef$State.Init;
        this.d = "";
    }
}
