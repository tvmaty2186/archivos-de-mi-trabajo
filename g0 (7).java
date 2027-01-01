package io.adjoe.core.net;

import android.app.Application;
import io.adjoe.internal.lifecycle.AppState;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.logger.JoeLogger;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g0 implements AppStateNotifier {
    public final Application a;
    public final AtomicBoolean b;
    public final LinkedHashSet c;
    public AppState d;
    public final f0 e;

    public g0(Application application) {
        application.getClass();
        this.a = application;
        this.b = new AtomicBoolean(false);
        this.c = new LinkedHashSet();
        this.d = AppState.BACKGROUND;
        this.e = new f0(this);
    }

    public final void a() {
        if (this.b.compareAndSet(false, true)) {
            this.a.registerActivityLifecycleCallbacks(this.e);
        }
    }

    public final void b() {
        if (this.b.compareAndSet(true, false)) {
            try {
                this.a.unregisterActivityLifecycleCallbacks(this.e);
            } catch (Exception e) {
                JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Failed to unregister activity lifecycle callbacks: " + e.getMessage());
                logTrace.withTag(f7.k);
                logTrace.log();
            }
            AppState appState = AppState.BACKGROUND;
            this.d = appState;
            if (this.b.get()) {
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(appState);
                }
            }
        }
    }

    @Override // io.adjoe.internal.lifecycle.AppStateNotifier
    public final AppState getState() {
        return this.d;
    }

    @Override // io.adjoe.internal.lifecycle.AppStateNotifier
    public final void onStateChange(Function1 function1) {
        function1.getClass();
        if (this.c.add(function1)) {
            function1.invoke(this.d);
        }
    }
}
