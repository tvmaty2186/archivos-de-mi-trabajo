package defpackage;

import android.os.Handler;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cj5 {
    public final zi5 a;
    public final opb b;
    public final Function0 c;
    public final ArrayList d;
    public long e;
    public final ArrayDeque f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final aj5 f453i;
    public final AtomicInteger j;
    public final AtomicLong k;

    public cj5(zi5 zi5Var, we9 we9Var) {
        opb opbVar = new opb(28);
        r55 r55Var = new r55(1, we9Var, zi5Var);
        zi5Var.getClass();
        this.a = zi5Var;
        this.b = opbVar;
        this.c = r55Var;
        this.d = new ArrayList();
        this.f = new ArrayDeque();
        this.f453i = new aj5(this, 1);
        this.j = new AtomicInteger();
        this.k = new AtomicLong();
    }

    public final void a(int i2, long j, boolean z) {
        if (this.g && j == this.f452h) {
            if (!z) {
                zy5.a.h("CMSRN-JsError", ij6.k(i2, "deliver failed, dropped: ", " event(s)"));
            }
            this.g = false;
            b();
        }
    }

    public final void b() {
        cj5 cj5Var;
        Object objH;
        if (this.g) {
            return;
        }
        List list = (List) this.f.pollFirst();
        if (list == null) {
            if (this.d.isEmpty()) {
                return;
            }
            d();
            return;
        }
        dt8 dt8Var = (dt8) this.c.invoke();
        this.g = true;
        long j = 1 + this.f452h;
        this.f452h = j;
        try {
            px8 px8Var = Result.Companion;
            cj5Var = this;
            try {
                this.a.a.y(list, dt8Var, new qv0(1, j, cj5Var, list));
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th2);
            }
        } catch (Throwable th3) {
            th = th3;
            cj5Var = this;
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            zy5.a.e("CMSRN-JsError", jl5.h("channel.deliver threw: ", thM809exceptionOrNullimpl.getMessage()));
            cj5Var.a(list.size(), j, false);
        }
    }

    public final void c(yi5 yi5Var, long j) {
        Object objH;
        zi5 zi5Var = this.a;
        List list = zi5Var.f;
        int i2 = zi5Var.d;
        List<Function1> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (Function1 function1 : list2) {
                try {
                    px8 px8Var = Result.Companion;
                    Boolean bool = (Boolean) function1.invoke(yi5Var);
                    bool.getClass();
                    objH = Result.m806constructorimpl(bool);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.m812isFailureimpl(objH)) {
                    objH = bool2;
                }
                if (((Boolean) objH).booleanValue()) {
                    return;
                }
            }
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i3 = -1;
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            if (((yi5) obj).a().equals(yi5Var.a())) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            Object obj2 = arrayList.get(i3);
            obj2.getClass();
            yi5 yi5Var2 = (yi5) obj2;
            arrayList.set(i3, new yi5(yi5Var2.a, yi5Var2.b, yi5Var2.c, yi5Var2.d, yi5Var2.e, yi5Var2.f, yi5Var2.g, yi5Var2.f4635h, yi5Var2.f4636i, ((yi5) arrayList.get(i3)).j + yi5Var.j));
        } else if (arrayList.size() >= i2 || this.e + j > zi5Var.e) {
            zy5.a.h("CMSRN-JsError", "staging full, dropped: ".concat(yi5Var.a));
            return;
        } else {
            arrayList.add(yi5Var);
            this.e += j;
        }
        if (arrayList.size() >= i2) {
            d();
            return;
        }
        opb opbVar = this.b;
        opbVar.getClass();
        Handler handler = (Handler) opbVar.b;
        aj5 aj5Var = this.f453i;
        aj5Var.getClass();
        handler.removeCallbacks(aj5Var);
        handler.postDelayed(aj5Var, zi5Var.c);
    }

    public final void d() {
        opb opbVar = this.b;
        opbVar.getClass();
        aj5 aj5Var = this.f453i;
        aj5Var.getClass();
        ((Handler) opbVar.b).removeCallbacks(aj5Var);
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() || this.g) {
            return;
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            this.e = 0L;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                yi5 yi5Var = (yi5) obj;
                String str = yi5Var.g;
                if (str == null) {
                    str = "unknown";
                }
                String str2 = yi5Var.f;
                String strI = js1.i(str, "@", str2 != null ? str2 : "unknown");
                Object arrayList3 = linkedHashMap.get(strI);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(strI, arrayList3);
                }
                ((List) arrayList3).add(obj);
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                arrayDeque.addLast((List) it.next());
            }
            b();
        }
    }
}
