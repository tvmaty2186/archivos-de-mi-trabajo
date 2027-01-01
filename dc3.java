package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.events.EventBeatManager;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dc3 implements Choreographer.FrameCallback {
    public final /* synthetic */ int a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dc3(Object obj, int i2) {
        this.a = i2;
        this.d = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.a) {
            case 0:
                UiThreadUtil.assertOnUiThread();
                if (this.c) {
                    this.b = false;
                } else {
                    fh8 fh8Var = fh8.f;
                    if (fh8Var == null) {
                        j2b.h("ReactChoreographer needs to be initialized.");
                        return;
                    }
                    fh8Var.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, ((ec3) this.d).j);
                }
                Trace.beginSection(rv.r0("ScheduleDispatchFrameCallback"));
                try {
                    ec3.a((ec3) this.d);
                    if (!((ec3) this.d).p) {
                        ((ec3) this.d).p = true;
                        rv.e(((ec3) this.d).k.get(), "ScheduleDispatchFrameCallback");
                        ec3 ec3Var = (ec3) this.d;
                        ec3Var.a.runOnJSQueueThread(ec3Var.f);
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            default:
                UiThreadUtil.assertOnUiThread();
                if (this.c) {
                    this.b = false;
                } else {
                    fh8 fh8Var2 = fh8.f;
                    if (fh8Var2 == null) {
                        j2b.h("ReactChoreographer needs to be initialized.");
                        return;
                    }
                    fh8Var2.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, ((bj3) this.d).e);
                }
                Trace.beginSection(rv.r0("BatchEventDispatchedListeners"));
                try {
                    Iterator it = ((bj3) this.d).d.iterator();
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
