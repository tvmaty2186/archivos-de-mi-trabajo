package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y52 {
    public boolean a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public final Object f;
    public Object g;

    public y52(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, g5a g5aVar, mv5 mv5Var) {
        this.b = g5aVar;
        this.e = copyOnWriteArraySet;
        this.d = mv5Var;
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        this.c = g5aVar.a(looper, new iv5(this, 1));
    }

    public void a(Object obj) {
        if (this.a) {
            return;
        }
        obj.getClass();
        ((CopyOnWriteArraySet) this.e).add(new ov5(obj));
    }

    public void b() {
        n5a n5aVar = (n5a) this.c;
        ArrayDeque arrayDeque = (ArrayDeque) this.f;
        ArrayDeque arrayDeque2 = (ArrayDeque) this.g;
        if (arrayDeque2.isEmpty()) {
            return;
        }
        Handler handler = n5aVar.a;
        Handler handler2 = n5aVar.a;
        if (!handler.hasMessages(0)) {
            l5a l5aVarB = n5a.b();
            Message messageObtainMessage = handler2.obtainMessage(0);
            l5aVarB.a = messageObtainMessage;
            messageObtainMessage.getClass();
            handler2.sendMessageAtFrontOfQueue(messageObtainMessage);
            l5aVarB.a();
        }
        boolean zIsEmpty = arrayDeque.isEmpty();
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        if (zIsEmpty) {
            while (!arrayDeque.isEmpty()) {
                ((Runnable) arrayDeque.peekFirst()).run();
                arrayDeque.removeFirst();
            }
        }
    }

    public void c(int i2, kv5 kv5Var) {
        ((ArrayDeque) this.g).add(new u11(new CopyOnWriteArraySet((CopyOnWriteArraySet) this.e), i2, kv5Var, 9));
    }

    public void d(int i2, kv5 kv5Var) {
        c(i2, kv5Var);
        b();
    }

    public y52(Looper looper, g5a g5aVar, mv5 mv5Var) {
        this(new CopyOnWriteArraySet(), looper, g5aVar, mv5Var);
    }

    public y52(Context context) {
        this.b = context;
        this.c = k20.c;
        this.e = mf9.d;
        this.f = x52.a;
    }
}
