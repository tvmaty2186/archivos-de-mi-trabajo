package defpackage;

import android.os.Trace;
import com.facebook.react.fabric.events.EventBeatManager;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class aj3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ bj3 b;

    public /* synthetic */ aj3(bj3 bj3Var, int i2) {
        this.a = i2;
        this.b = bj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        bj3 bj3Var = this.b;
        switch (i2) {
            case 0:
                bj3Var.a();
                return;
            default:
                bj3Var.f = false;
                Trace.beginSection(rv.r0("BatchEventDispatchedListeners"));
                try {
                    Iterator it = bj3Var.d.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        ((EventBeatManager) ((ii0) it.next())).b();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
        }
    }
}
