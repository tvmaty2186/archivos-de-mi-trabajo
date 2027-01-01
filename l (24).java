package androidx.compose.runtime;

import android.util.Log;
import defpackage.abc;
import defpackage.am1;
import defpackage.co6;
import defpackage.du4;
import defpackage.e94;
import defpackage.es6;
import defpackage.hd1;
import defpackage.hya;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mp7;
import defpackage.nd3;
import defpackage.nl4;
import defpackage.or1;
import defpackage.px8;
import defpackage.ur6;
import defpackage.wo9;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.xo9;
import defpackage.xr6;
import defpackage.xz0;
import defpackage.yh5;
import defpackage.yl1;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends yl1 {
    public static final f0 u = abc.d(mp7.e);
    public static final AtomicReference v = new AtomicReference(Boolean.FALSE);
    public final b a;
    public final Object b;
    public xh5 c;
    public Throwable d;
    public final ArrayList e;
    public List f;
    public ur6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final es6 f120h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f121i;
    public final ArrayList j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public ArrayList m;
    public LinkedHashSet n;
    public zz0 o;
    public du4 p;
    public final f0 q;
    public final yh5 r;
    public final CoroutineContext s;
    public final nl4 t;

    public l(CoroutineContext coroutineContext) {
        b bVar = new b(new Function0<Unit>() { // from class: androidx.compose.runtime.Recomposer$broadcastFrameClock$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m55invoke() {
                xz0 xz0VarT;
                l lVar = this.this$0;
                synchronized (lVar.b) {
                    xz0VarT = lVar.t();
                    if (((Recomposer$State) lVar.q.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                        throw e94.a("Recomposer shutdown; frame clock awaiter will never resume", lVar.d);
                    }
                }
                if (xz0VarT != null) {
                    px8 px8Var = Result.Companion;
                    ((zz0) xz0VarT).resumeWith(Result.m806constructorimpl(Unit.a));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m55invoke();
                return Unit.a;
            }
        });
        this.a = bVar;
        this.b = new Object();
        this.e = new ArrayList();
        this.g = new ur6();
        this.f120h = new es6(new or1[16]);
        this.f121i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.q = abc.d(Recomposer$State.Inactive);
        yh5 yh5Var = new yh5((xh5) coroutineContext.get(xj6.f4567h));
        yh5Var.r(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1
            {
                super(1);
            }

            public final void invoke(@Nullable final Throwable th) {
                CancellationException cancellationExceptionA = e94.a("Recomposer effect job completed", th);
                final l lVar = this.this$0;
                synchronized (lVar.b) {
                    try {
                        xh5 xh5Var = lVar.c;
                        if (xh5Var != null) {
                            lVar.q.j(Recomposer$State.ShuttingDown);
                            f0 f0Var = l.u;
                            xh5Var.h(cancellationExceptionA);
                            lVar.o = null;
                            xh5Var.r(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(@Nullable Throwable th2) {
                                    l lVar2 = lVar;
                                    Object obj = lVar2.b;
                                    Throwable th3 = th;
                                    synchronized (obj) {
                                        if (th3 == null) {
                                            th3 = null;
                                        } else if (th2 != null) {
                                            try {
                                                if (th2 instanceof CancellationException) {
                                                    th2 = null;
                                                }
                                                if (th2 != null) {
                                                    nd3.a(th3, th2);
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        lVar2.d = th3;
                                        lVar2.q.j(Recomposer$State.ShutDown);
                                        Unit unit = Unit.a;
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return Unit.a;
                                }
                            });
                        } else {
                            lVar.d = cancellationExceptionA;
                            lVar.q.j(Recomposer$State.ShutDown);
                            Unit unit = Unit.a;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }
        });
        this.r = yh5Var;
        this.s = coroutineContext.plus(bVar).plus(yh5Var);
        this.t = new nl4(15);
    }

    public static final or1 p(l lVar, final or1 or1Var, final ur6 ur6Var) {
        LinkedHashSet linkedHashSet;
        xr6 xr6VarB;
        lVar.getClass();
        if (!((am1) or1Var).q.E && !((am1) or1Var).r && ((linkedHashSet = lVar.n) == null || !linkedHashSet.contains(or1Var))) {
            Recomposer$readObserverOf$1 recomposer$readObserverOf$1 = new Recomposer$readObserverOf$1(or1Var);
            Recomposer$writeObserverOf$1 recomposer$writeObserverOf$1 = new Recomposer$writeObserverOf$1(or1Var, ur6Var);
            wo9 wo9VarK = androidx.compose.runtime.snapshots.c.k();
            xr6 xr6Var = wo9VarK instanceof xr6 ? (xr6) wo9VarK : null;
            if (xr6Var == null || (xr6VarB = xr6Var.B(recomposer$readObserverOf$1, recomposer$writeObserverOf$1)) == null) {
                j2b.h("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    wo9 wo9VarJ = xr6VarB.j();
                    if (ur6Var != null) {
                        try {
                            if (ur6Var.c()) {
                                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.runtime.Recomposer$performRecompose$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m56invoke() {
                                        ur6 ur6Var2 = ur6Var;
                                        or1 or1Var2 = or1Var;
                                        Object[] objArr = ur6Var2.b;
                                        long[] jArr = ur6Var2.a;
                                        int length = jArr.length - 2;
                                        if (length < 0) {
                                            return;
                                        }
                                        int i2 = 0;
                                        while (true) {
                                            long j = jArr[i2];
                                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                                for (int i4 = 0; i4 < i3; i4++) {
                                                    if ((255 & j) < 128) {
                                                        ((am1) or1Var2).v(objArr[(i2 << 3) + i4]);
                                                    }
                                                    j >>= 8;
                                                }
                                                if (i3 != 8) {
                                                    return;
                                                }
                                            }
                                            if (i2 == length) {
                                                return;
                                            } else {
                                                i2++;
                                            }
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m56invoke();
                                        return Unit.a;
                                    }
                                };
                                d dVar = ((am1) or1Var).q;
                                if (dVar.E) {
                                    iw6.o("Preparing a composition while composing is not supported");
                                    throw null;
                                }
                                dVar.E = true;
                                try {
                                    function0.invoke();
                                    dVar.E = false;
                                } catch (Throwable th) {
                                    dVar.E = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            wo9.p(wo9VarJ);
                            throw th2;
                        }
                    }
                    boolean zS = ((am1) or1Var).s();
                    wo9.p(wo9VarJ);
                    r(xr6VarB);
                    if (zS) {
                        return or1Var;
                    }
                } catch (Throwable th3) {
                    r(xr6VarB);
                    throw th3;
                }
            }
        }
        return null;
    }

    public static final boolean q(l lVar) {
        List listW;
        synchronized (lVar.b) {
            boolean z = true;
            if (lVar.g.b()) {
                if (!lVar.f120h.j() && !lVar.u()) {
                    z = false;
                }
                return z;
            }
            androidx.compose.runtime.collection.a aVar = new androidx.compose.runtime.collection.a(lVar.g);
            lVar.g = new ur6();
            synchronized (lVar.b) {
                listW = lVar.w();
            }
            try {
                int size = listW.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((am1) ((or1) listW.get(i2))).t(aVar);
                    if (((Recomposer$State) lVar.q.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (lVar.b) {
                    lVar.g = new ur6();
                    Unit unit = Unit.a;
                }
                synchronized (lVar.b) {
                    if (lVar.t() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (!lVar.f120h.j() && !lVar.u()) {
                        z = false;
                    }
                }
                return z;
            } catch (Throwable th) {
                synchronized (lVar.b) {
                    ur6 ur6Var = lVar.g;
                    ur6Var.getClass();
                    for (Object obj : aVar) {
                        ur6Var.b[ur6Var.f(obj)] = obj;
                    }
                    throw th;
                }
            }
        }
    }

    public static void r(xr6 xr6Var) {
        try {
            if (xr6Var.v() instanceof xo9) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            xr6Var.c();
        } catch (Throwable th) {
            xr6Var.c();
            throw th;
        }
    }

    public static final void y(ArrayList arrayList, l lVar, am1 am1Var) {
        arrayList.clear();
        synchronized (lVar.b) {
            Iterator it = lVar.j.iterator();
            if (it.hasNext()) {
                ((co6) it.next()).getClass();
                throw null;
            }
            Unit unit = Unit.a;
        }
    }

    public final void A(Exception exc, am1 am1Var) throws Exception {
        if (!((Boolean) v.get()).booleanValue() || (exc instanceof ComposeRuntimeError)) {
            synchronized (this.b) {
                du4 du4Var = this.p;
                if (du4Var != null) {
                    throw ((Exception) du4Var.a);
                }
                this.p = new du4(exc);
                Unit unit = Unit.a;
            }
            throw exc;
        }
        synchronized (this.b) {
            try {
                Lazy lazy = a.a;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f121i.clear();
                this.f120h.e();
                this.g = new ur6();
                this.j.clear();
                this.k.clear();
                this.l.clear();
                this.p = new du4(exc);
                if (am1Var != null) {
                    B(am1Var);
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B(or1 or1Var) {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.m = arrayList;
        }
        if (!arrayList.contains(or1Var)) {
            arrayList.add(or1Var);
        }
        this.e.remove(or1Var);
        this.f = null;
    }

    public final Object C(Continuation continuation) throws Throwable {
        Object objS = ki1.S(this.a, new Recomposer$recompositionRunner$2(this, new Recomposer$runRecomposeAndApplyChanges$2(this, null), hya.D(continuation.getContext()), null), continuation);
        if (objS != m55.getCOROUTINE_SUSPENDED()) {
            objS = Unit.a;
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    @Override // defpackage.yl1
    public final void a(am1 am1Var, androidx.compose.runtime.internal.a aVar) throws Exception {
        xr6 xr6VarB;
        boolean z = am1Var.q.E;
        try {
            Recomposer$readObserverOf$1 recomposer$readObserverOf$1 = new Recomposer$readObserverOf$1(am1Var);
            Recomposer$writeObserverOf$1 recomposer$writeObserverOf$1 = new Recomposer$writeObserverOf$1(am1Var, null);
            wo9 wo9VarK = androidx.compose.runtime.snapshots.c.k();
            xr6 xr6Var = wo9VarK instanceof xr6 ? (xr6) wo9VarK : null;
            if (xr6Var == null || (xr6VarB = xr6Var.B(recomposer$readObserverOf$1, recomposer$writeObserverOf$1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                wo9 wo9VarJ = xr6VarB.j();
                try {
                    am1Var.k(aVar);
                    Unit unit = Unit.a;
                    wo9.p(wo9VarJ);
                    r(xr6VarB);
                    if (!z) {
                        androidx.compose.runtime.snapshots.c.k().m();
                    }
                    synchronized (this.b) {
                        if (((Recomposer$State) this.q.getValue()).compareTo(Recomposer$State.ShuttingDown) > 0 && !w().contains(am1Var)) {
                            this.e.add(am1Var);
                            this.f = null;
                        }
                    }
                    try {
                        synchronized (this.b) {
                            ArrayList arrayList = this.j;
                            if (arrayList.size() > 0) {
                                ((co6) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            am1Var.f();
                            am1Var.h();
                            if (z) {
                                return;
                            }
                            androidx.compose.runtime.snapshots.c.k().m();
                        } catch (Exception e) {
                            A(e, null);
                        }
                    } catch (Exception e2) {
                        A(e2, am1Var);
                    }
                } catch (Throwable th) {
                    wo9.p(wo9VarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                r(xr6VarB);
                throw th2;
            }
        } catch (Exception e3) {
            A(e3, am1Var);
        }
    }

    @Override // defpackage.yl1
    public final boolean c() {
        return ((Boolean) v.get()).booleanValue();
    }

    @Override // defpackage.yl1
    public final boolean d() {
        return false;
    }

    @Override // defpackage.yl1
    public final boolean e() {
        return false;
    }

    @Override // defpackage.yl1
    public final int g() {
        return 1000;
    }

    @Override // defpackage.yl1
    public final CoroutineContext h() {
        return this.s;
    }

    @Override // defpackage.yl1
    public final void i(am1 am1Var) {
        xz0 xz0VarT;
        synchronized (this.b) {
            if (this.f120h.f(am1Var)) {
                xz0VarT = null;
            } else {
                this.f120h.b(am1Var);
                xz0VarT = t();
            }
        }
        if (xz0VarT != null) {
            px8 px8Var = Result.Companion;
            ((zz0) xz0VarT).resumeWith(Result.m806constructorimpl(Unit.a));
        }
    }

    @Override // defpackage.yl1
    public final void l(am1 am1Var) {
        synchronized (this.b) {
            try {
                LinkedHashSet linkedHashSet = this.n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.n = linkedHashSet;
                }
                linkedHashSet.add(am1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.yl1
    public final void o(am1 am1Var) {
        synchronized (this.b) {
            this.e.remove(am1Var);
            this.f = null;
            this.f120h.k(am1Var);
            this.f121i.remove(am1Var);
            Unit unit = Unit.a;
        }
    }

    public final void s() {
        synchronized (this.b) {
            try {
                if (((Recomposer$State) this.q.getValue()).compareTo(Recomposer$State.Idle) >= 0) {
                    this.q.j(Recomposer$State.ShuttingDown);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.r.h(null);
    }

    public final xz0 t() throws DispatchException {
        Recomposer$State recomposer$State;
        f0 f0Var = this.q;
        int iCompareTo = ((Recomposer$State) f0Var.getValue()).compareTo(Recomposer$State.ShuttingDown);
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.f121i;
        es6 es6Var = this.f120h;
        if (iCompareTo <= 0) {
            this.e.clear();
            this.f = EmptyList.INSTANCE;
            this.g = new ur6();
            es6Var.e();
            arrayList2.clear();
            arrayList.clear();
            this.m = null;
            zz0 zz0Var = this.o;
            if (zz0Var != null) {
                zz0Var.a(null);
            }
            this.o = null;
            this.p = null;
            return null;
        }
        if (this.p != null) {
            recomposer$State = Recomposer$State.Inactive;
        } else if (this.c == null) {
            this.g = new ur6();
            es6Var.e();
            recomposer$State = u() ? Recomposer$State.InactivePendingWork : Recomposer$State.Inactive;
        } else {
            recomposer$State = (es6Var.j() || this.g.c() || !arrayList2.isEmpty() || !arrayList.isEmpty() || u()) ? Recomposer$State.PendingWork : Recomposer$State.Idle;
        }
        f0Var.j(recomposer$State);
        if (recomposer$State != Recomposer$State.PendingWork) {
            return null;
        }
        zz0 zz0Var2 = this.o;
        this.o = null;
        return zz0Var2;
    }

    public final boolean u() {
        return this.a.f.get() != 0;
    }

    public final boolean v() {
        boolean z;
        synchronized (this.b) {
            z = this.g.c() || this.f120h.j() || u();
        }
        return z;
    }

    public final List w() {
        List arrayList = this.f;
        if (arrayList == null) {
            ArrayList arrayList2 = this.e;
            arrayList = arrayList2.isEmpty() ? EmptyList.INSTANCE : new ArrayList(arrayList2);
            this.f = arrayList;
        }
        return arrayList;
    }

    public final Object x(Continuation continuation) {
        Object objK = kotlinx.coroutines.flow.e.k(this.q, new Recomposer$join$2(null), continuation);
        return objK == m55.getCOROUTINE_SUSPENDED() ? objK : Unit.a;
    }

    public final List z(List list, ur6 ur6Var) {
        xr6 xr6Var;
        xr6 xr6VarB;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i2 = 0;
        while (true) {
            xr6Var = null;
            if (i2 >= size) {
                break;
            }
            Object obj2 = list.get(i2);
            ((co6) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
            i2++;
        }
        for (Map.Entry entry : map.entrySet()) {
            or1 or1Var = (or1) entry.getKey();
            List list2 = (List) entry.getValue();
            iw6.U(!((am1) or1Var).q.E);
            Recomposer$readObserverOf$1 recomposer$readObserverOf$1 = new Recomposer$readObserverOf$1(or1Var);
            Recomposer$writeObserverOf$1 recomposer$writeObserverOf$1 = new Recomposer$writeObserverOf$1(or1Var, ur6Var);
            wo9 wo9VarK = androidx.compose.runtime.snapshots.c.k();
            xr6 xr6Var2 = wo9VarK instanceof xr6 ? (xr6) wo9VarK : xr6Var;
            if (xr6Var2 == null || (xr6VarB = xr6Var2.B(recomposer$readObserverOf$1, recomposer$writeObserverOf$1)) == null) {
                j2b.h("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                wo9 wo9VarJ = xr6VarB.j();
                try {
                    synchronized (this.b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            co6 co6Var = (co6) list2.get(i3);
                            LinkedHashMap linkedHashMap = this.k;
                            co6Var.getClass();
                            List list3 = (List) linkedHashMap.get(xr6Var);
                            if (list3 == null) {
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(0);
                                if (list3.isEmpty()) {
                                    linkedHashMap.remove(null);
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new Pair(co6Var, obj));
                            i3++;
                            xr6Var = null;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        if (((Pair) arrayList.get(i4)).getSecond() != null) {
                            int size4 = arrayList.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                if (((Pair) arrayList.get(i5)).getSecond() == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i6 = 0; i6 < size5; i6++) {
                                        Pair pair = (Pair) arrayList.get(i6);
                                        if (pair.getSecond() == null) {
                                        }
                                    }
                                    synchronized (this.b) {
                                        hd1.s(arrayList3, this.j);
                                        Unit unit = Unit.a;
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i7 = 0; i7 < size6; i7++) {
                                        Object obj3 = arrayList.get(i7);
                                        if (((Pair) obj3).getSecond() != null) {
                                            arrayList4.add(obj3);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    ((am1) or1Var).n(arrayList);
                    Unit unit2 = Unit.a;
                    wo9.p(wo9VarJ);
                    r(xr6VarB);
                    xr6Var = null;
                } catch (Throwable th) {
                    wo9.p(wo9VarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                r(xr6VarB);
                throw th2;
            }
        }
        return CollectionsKt.q0(map.keySet());
    }

    @Override // defpackage.yl1
    public final void j(Set set) {
    }
}
