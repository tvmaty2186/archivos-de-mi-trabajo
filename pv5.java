package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class pv5 {
    public final h5a a;
    public final m5a b;
    public final lv5 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3915i;

    public pv5(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, h5a h5aVar, lv5 lv5Var, boolean z) {
        this.a = h5aVar;
        this.d = copyOnWriteArraySet;
        this.c = lv5Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        this.b = h5aVar.a(looper, new iv5(this, 0));
        this.f3915i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            try {
                if (this.f3914h) {
                    return;
                }
                this.d.add(new nv5(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        f();
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        m5a m5aVar = this.b;
        Handler handler = m5aVar.a;
        Handler handler2 = m5aVar.a;
        if (!handler.hasMessages(1)) {
            k5a k5aVarB = m5a.b();
            Message messageObtainMessage = handler2.obtainMessage(1);
            k5aVarB.a = messageObtainMessage;
            messageObtainMessage.getClass();
            handler2.sendMessageAtFrontOfQueue(messageObtainMessage);
            k5aVarB.a();
        }
        ArrayDeque arrayDeque2 = this.e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i2, jv5 jv5Var) {
        f();
        this.f.add(new u11(new CopyOnWriteArraySet(this.d), i2, jv5Var, 10));
    }

    public final void d() {
        f();
        synchronized (this.g) {
            this.f3914h = true;
        }
        for (nv5 nv5Var : this.d) {
            lv5 lv5Var = this.c;
            nv5Var.d = true;
            if (nv5Var.c) {
                nv5Var.c = false;
                lv5Var.a(nv5Var.a, nv5Var.b.b());
            }
        }
        this.d.clear();
    }

    public final void e(int i2, jv5 jv5Var) {
        c(i2, jv5Var);
        b();
    }

    public final void f() {
        if (this.f3915i) {
            bxb.m(Thread.currentThread() == this.b.a.getLooper().getThread());
        }
    }

    public pv5(Looper looper, h5a h5aVar, lv5 lv5Var) {
        this(new CopyOnWriteArraySet(), looper, h5aVar, lv5Var, true);
    }
}
