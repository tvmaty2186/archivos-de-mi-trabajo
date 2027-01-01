package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ooa extends rc4 {
    public final int b;
    public final /* synthetic */ zoa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ooa(zoa zoaVar, ReactApplicationContext reactApplicationContext, int i2) {
        super(reactApplicationContext);
        this.c = zoaVar;
        this.b = i2;
    }

    @Override // defpackage.rc4
    public final void a(long j) {
        zoa zoaVar = this.c;
        if (zoaVar.l) {
            xi3.o("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
            return;
        }
        Trace.beginSection(rv.r0("dispatchNonBatchedUIOperations"));
        try {
            b(j);
            Trace.endSection();
            zoaVar.c();
            fh8 fh8Var = fh8.f;
            if (fh8Var != null) {
                fh8Var.b(ReactChoreographer$CallbackType.DISPATCH_UI, this);
            } else {
                j2b.h("ReactChoreographer needs to be initialized.");
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void b(long j) throws Exception {
        voa voaVar;
        while (16 - ((System.nanoTime() - j) / 1000000) >= this.b) {
            synchronized (this.c.d) {
                try {
                    if (this.c.j.isEmpty()) {
                        return;
                    } else {
                        voaVar = (voa) this.c.j.pollFirst();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                voaVar.execute();
                zoa zoaVar = this.c;
                zoaVar.n = (SystemClock.uptimeMillis() - jUptimeMillis) + zoaVar.n;
            } catch (Exception e) {
                this.c.l = true;
                throw e;
            }
        }
    }
}
