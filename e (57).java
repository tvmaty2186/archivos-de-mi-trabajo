package androidx.compose.runtime.snapshots;

import defpackage.cd1;
import defpackage.es6;
import defpackage.gf8;
import defpackage.ij6;
import defpackage.iw6;
import defpackage.lp9;
import defpackage.n39;
import defpackage.qr6;
import defpackage.sr6;
import defpackage.ur6;
import defpackage.vo9;
import defpackage.wo9;
import defpackage.xla;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public final Function1 a;
    public boolean c;
    public vo9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public lp9 f124h;
    public final AtomicReference b = new AtomicReference(null);
    public final Function2 d = new Function2<Set<? extends Object>, wo9, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$applyObserver$1
        {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(@NotNull Set<? extends Object> set, @NotNull wo9 wo9Var) {
            Collection collectionB0;
            AtomicReference atomicReference = this.this$0.b;
            while (true) {
                Object obj = atomicReference.get();
                if (obj == null) {
                    collectionB0 = set;
                } else if (obj instanceof Set) {
                    collectionB0 = cd1.i(obj, set);
                } else {
                    if (!(obj instanceof List)) {
                        iw6.p("Unexpected notification");
                        throw null;
                    }
                    collectionB0 = CollectionsKt.b0(kotlin.collections.a.b(set), (Collection) obj);
                }
                do {
                    if (atomicReference.compareAndSet(obj, collectionB0)) {
                        if (e.a(this.this$0)) {
                            final e eVar = this.this$0;
                            eVar.a.invoke(new Function0<Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$sendNotifications$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Code duplicated, block: B:24:0x006b A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0082, LOOP:2: B:14:0x0029->B:25:0x006d, LOOP_END, TryCatch #0 {all -> 0x0082, blocks: (B:8:0x000e, B:10:0x0014, B:11:0x0017, B:14:0x0029, B:16:0x003e, B:18:0x004a, B:20:0x0054, B:22:0x0062, B:27:0x0074, B:25:0x006d), top: B:47:0x000e, outer: #1 }] */
                                /* JADX WARN: Code duplicated, block: B:55:0x0074 A[EDGE_INSN: B:55:0x0074->B:27:0x0074 BREAK  A[LOOP:2: B:14:0x0029->B:25:0x006d], SYNTHETIC] */
                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m70invoke() {
                                    Object[] objArr;
                                    do {
                                        e eVar2 = eVar;
                                        synchronized (eVar2.f) {
                                            try {
                                                if (!eVar2.c) {
                                                    eVar2.c = true;
                                                    try {
                                                        es6 es6Var = eVar2.f;
                                                        int i2 = es6Var.c;
                                                        if (i2 > 0) {
                                                            Object[] objArr2 = es6Var.a;
                                                            int i3 = 0;
                                                            while (true) {
                                                                lp9 lp9Var = (lp9) objArr2[i3];
                                                                ur6 ur6Var = lp9Var.g;
                                                                Function1 function1 = lp9Var.a;
                                                                Object[] objArr3 = ur6Var.b;
                                                                long[] jArr = ur6Var.a;
                                                                int length = jArr.length - 2;
                                                                if (length >= 0) {
                                                                    int i4 = 0;
                                                                    while (true) {
                                                                        long j = jArr[i4];
                                                                        objArr = objArr2;
                                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                            if (i4 != length) {
                                                                                break;
                                                                                break;
                                                                            } else {
                                                                                i4++;
                                                                                objArr2 = objArr;
                                                                            }
                                                                        } else {
                                                                            int i5 = 8;
                                                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                                            int i7 = 0;
                                                                            while (i7 < i6) {
                                                                                if ((j & 255) < 128) {
                                                                                    function1.invoke(objArr3[(i4 << 3) + i7]);
                                                                                }
                                                                                j >>= i5;
                                                                                i7++;
                                                                                i5 = i5;
                                                                            }
                                                                            if (i6 != i5) {
                                                                                break;
                                                                            }
                                                                            if (i4 != length) {
                                                                                break;
                                                                            }
                                                                            i4++;
                                                                            objArr2 = objArr;
                                                                        }
                                                                    }
                                                                } else {
                                                                    objArr = objArr2;
                                                                }
                                                                ur6Var.e();
                                                                i3++;
                                                                if (i3 >= i2) {
                                                                    break;
                                                                } else {
                                                                    objArr2 = objArr;
                                                                }
                                                            }
                                                        }
                                                        eVar2.c = false;
                                                    } catch (Throwable th) {
                                                        eVar2.c = false;
                                                        throw th;
                                                    }
                                                }
                                                Unit unit = Unit.a;
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    } while (e.a(eVar));
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m70invoke();
                                    return Unit.a;
                                }
                            });
                            return;
                        }
                        return;
                    }
                } while (atomicReference.get() == obj);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Set<? extends Object>) obj, (wo9) obj2);
            return Unit.a;
        }
    };
    public final Function1 e = new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$readObserver$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m69invoke(@NotNull Object obj) {
            e eVar = this.this$0;
            eVar.getClass();
            synchronized (eVar.f) {
                lp9 lp9Var = eVar.f124h;
                lp9Var.getClass();
                Object obj2 = lp9Var.b;
                obj2.getClass();
                int i2 = lp9Var.d;
                qr6 qr6Var = lp9Var.c;
                if (qr6Var == null) {
                    qr6Var = new qr6();
                    lp9Var.c = qr6Var;
                    lp9Var.f.i(obj2, qr6Var);
                    Unit unit = Unit.a;
                }
                lp9Var.c(obj, i2, obj2, qr6Var);
                Unit unit2 = Unit.a;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m69invoke(obj);
            return Unit.a;
        }
    };
    public final es6 f = new es6(new lp9[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f125i = -1;

    public e(Function1 function1) {
        this.a = function1;
    }

    public static final boolean a(e eVar) {
        boolean z;
        Set set;
        Set set2;
        synchronized (eVar.f) {
            z = eVar.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = eVar.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                objSubList = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        iw6.p("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set2 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (eVar.f) {
                try {
                    es6 es6Var = eVar.f;
                    int i2 = es6Var.c;
                    if (i2 > 0) {
                        Object[] objArr = es6Var.a;
                        int i3 = 0;
                        do {
                            z2 = ((lp9) objArr[i3]).b(set) || z2;
                            i3++;
                        } while (i3 < i2);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f) {
            try {
                es6 es6Var = this.f;
                int i2 = es6Var.c;
                if (i2 > 0) {
                    Object[] objArr = es6Var.a;
                    int i3 = 0;
                    do {
                        lp9 lp9Var = (lp9) objArr[i3];
                        ((sr6) lp9Var.e.b).a();
                        lp9Var.f.a();
                        ((sr6) lp9Var.k.b).a();
                        lp9Var.l.clear();
                        i3++;
                    } while (i3 < i2);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Object obj, Function1 function1, Function0 function0) {
        Object obj2;
        lp9 lp9Var;
        synchronized (this.f) {
            es6 es6Var = this.f;
            int i2 = es6Var.c;
            if (i2 <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = es6Var.a;
            int i3 = 0;
            while (true) {
                obj2 = objArr[i3];
                if (((lp9) obj2).a == function1) {
                    break;
                }
                i3++;
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
            }
            lp9Var = (lp9) obj2;
            if (lp9Var == null) {
                function1.getClass();
                xla.e(1, function1);
                lp9Var = new lp9(function1);
                es6Var.b(lp9Var);
            }
        }
        lp9 lp9Var2 = this.f124h;
        long j = this.f125i;
        if (j == -1 || j == gf8.r()) {
            try {
                this.f124h = lp9Var;
                this.f125i = gf8.r();
                lp9Var.a(obj, this.e, function0);
                return;
            } finally {
                this.f124h = lp9Var2;
                this.f125i = j;
            }
        }
        StringBuilder sbR = ij6.r(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
        sbR.append(gf8.r());
        sbR.append(", name=");
        sbR.append(Thread.currentThread().getName());
        sbR.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        n39.J(sbR.toString());
        throw null;
    }

    public final void d() {
        Function2 function2 = this.d;
        c.f(c.a);
        synchronized (c.c) {
            c.f122h = CollectionsKt.c0(c.f122h, function2);
            Unit unit = Unit.a;
        }
        this.g = new vo9(function2);
    }
}
