package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import defpackage.b46;
import defpackage.iy;
import defpackage.jm;
import defpackage.ki1;
import defpackage.km;
import defpackage.ns1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.xz8;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends ns1 {
    public static final Lazy l = kotlin.a.b(new Function0<CoroutineContext>() { // from class: androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CoroutineContext invoke() {
            Choreographer choreographer;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                choreographer = Choreographer.getInstance();
            } else {
                pa2 pa2Var = ow2.a;
                choreographer = (Choreographer) ki1.K(b46.a, new AndroidUiDispatcher$Companion$Main$2$dispatcher$1(null));
            }
            choreographer.getClass();
            Handler handlerW = xz8.w(Looper.getMainLooper());
            handlerW.getClass();
            e eVar = new e(choreographer, handlerW);
            return eVar.plus(eVar.k);
        }
    });
    public static final jm m = new jm(0);
    public final Choreographer b;
    public final Handler c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f160i;
    public final f k;
    public final Object d = new Object();
    public final iy e = new iy();
    public ArrayList f = new ArrayList();
    public ArrayList g = new ArrayList();
    public final km j = new km(this);

    public e(Choreographer choreographer, Handler handler) {
        this.b = choreographer;
        this.c = handler;
        this.k = new f(choreographer);
    }

    public static final void n0(e eVar) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (eVar.d) {
                iy iyVar = eVar.e;
                runnable = (Runnable) (iyVar.isEmpty() ? null : iyVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (eVar.d) {
                    iy iyVar2 = eVar.e;
                    runnable = (Runnable) (iyVar2.isEmpty() ? null : iyVar2.removeFirst());
                }
            }
            synchronized (eVar.d) {
                if (eVar.e.isEmpty()) {
                    z = false;
                    eVar.f159h = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        coroutineContext.getClass();
        runnable.getClass();
        synchronized (this.d) {
            try {
                this.e.addLast(runnable);
                if (!this.f159h) {
                    this.f159h = true;
                    this.c.post(this.j);
                    if (!this.f160i) {
                        this.f160i = true;
                        this.b.postFrameCallback(this.j);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
