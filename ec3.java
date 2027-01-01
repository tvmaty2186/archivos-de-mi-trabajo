package defpackage;

import android.util.LongSparseArray;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventEmitterImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ec3 implements EventDispatcher, LifecycleEventListener {
    public static final u q = new u(27);
    public final ReactApplicationContext a;
    public final Object b = new Object();
    public final Object c = new Object();
    public final LongSparseArray d = new LongSparseArray();
    public final LinkedHashMap e = new LinkedHashMap();
    public final c6 f = new c6(this, 21);
    public final ArrayList g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f2673h = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f2674i = new CopyOnWriteArrayList();
    public final dc3 j = new dc3(this, 0);
    public final AtomicInteger k = new AtomicInteger();
    public wb3[] l = new wb3[16];
    public int m;
    public final EventEmitterImpl n;
    public short o;
    public volatile boolean p;

    public ec3(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
        reactApplicationContext.addLifecycleEventListener(this);
        this.n = new EventEmitterImpl(reactApplicationContext);
    }

    public static final void a(ec3 ec3Var) {
        short sShortValue;
        synchronized (ec3Var.b) {
            synchronized (ec3Var.c) {
                try {
                    int size = ec3Var.g.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Object obj = ec3Var.g.get(i2);
                        obj.getClass();
                        wb3 wb3Var = (wb3) obj;
                        if (wb3Var.a()) {
                            int i3 = wb3Var.c;
                            String strI = wb3Var.i();
                            short sE = wb3Var.e();
                            LinkedHashMap linkedHashMap = ec3Var.e;
                            Short sh = (Short) linkedHashMap.get(strI);
                            if (sh != null) {
                                sShortValue = sh.shortValue();
                            } else {
                                short s = ec3Var.o;
                                ec3Var.o = (short) (s + 1);
                                linkedHashMap.put(strI, Short.valueOf(s));
                                sShortValue = s;
                            }
                            long j = ((((long) sShortValue) & 65535) << 32) | ((long) i3) | ((((long) sE) & 65535) << 48);
                            Integer num = (Integer) ec3Var.d.get(j);
                            wb3 wb3Var2 = null;
                            if (num == null) {
                                ec3Var.d.put(j, Integer.valueOf(ec3Var.m));
                            } else {
                                wb3 wb3Var3 = ec3Var.l[num.intValue()];
                                if (wb3Var3 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                wb3 wb3Var4 = wb3Var.d >= wb3Var3.d ? wb3Var : wb3Var3;
                                if (wb3Var4 != wb3Var3) {
                                    ec3Var.d.put(j, Integer.valueOf(ec3Var.m));
                                    ec3Var.l[num.intValue()] = null;
                                    wb3Var2 = wb3Var3;
                                    wb3Var = wb3Var4;
                                } else {
                                    wb3Var2 = wb3Var;
                                    wb3Var = null;
                                }
                            }
                            if (wb3Var != null) {
                                ec3Var.b(wb3Var);
                            }
                            if (wb3Var2 != null) {
                                wb3Var2.a = false;
                                wb3Var2.j();
                            }
                        } else {
                            ec3Var.b(wb3Var);
                        }
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ec3Var.g.clear();
        }
    }

    public final void b(wb3 wb3Var) {
        int i2 = this.m;
        wb3[] wb3VarArr = this.l;
        if (i2 == wb3VarArr.length) {
            this.l = (wb3[]) Arrays.copyOf(wb3VarArr, wb3VarArr.length * 2);
        }
        wb3[] wb3VarArr2 = this.l;
        int i3 = this.m;
        this.m = i3 + 1;
        wb3VarArr2[i3] = wb3Var;
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void c() {
        UiThreadUtil.runOnUiThread(new qo2(this, 13));
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void d(wb3 wb3Var) {
        if (!wb3Var.a) {
            zg0.p("Dispatched event hasn't been initialized");
            return;
        }
        Iterator it = this.f2673h.iterator();
        it.getClass();
        while (it.hasNext()) {
            wv6 wv6Var = (wv6) it.next();
            wv6Var.getClass();
            if (UiThreadUtil.isOnUiThread()) {
                wv6Var.k(wb3Var);
            } else {
                UiThreadUtil.runOnUiThread(new oi5(18, wv6Var, wb3Var));
            }
        }
        synchronized (this.b) {
            this.g.add(wb3Var);
            String strI = wb3Var.i();
            int i2 = wb3Var.e;
            strI.getClass();
            rv.e(i2, strI);
            Unit unit = Unit.a;
        }
        e();
    }

    public final void e() {
        dc3 dc3Var = this.j;
        if (dc3Var.b) {
            return;
        }
        if (!((ec3) dc3Var.d).a.isOnUiQueueThread()) {
            ((ec3) dc3Var.d).a.runOnUiQueueThread(new qo2(dc3Var, 14));
            return;
        }
        if (dc3Var.b) {
            return;
        }
        dc3Var.b = true;
        fh8 fh8Var = fh8.f;
        if (fh8Var != null) {
            fh8Var.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, ((ec3) dc3Var.d).j);
        } else {
            j2b.h("ReactChoreographer needs to be initialized.");
        }
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void f(wv6 wv6Var) {
        this.f2673h.add(wv6Var);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        UiThreadUtil.assertOnUiThread();
        this.j.c = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        UiThreadUtil.assertOnUiThread();
        this.j.c = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        e();
    }
}
