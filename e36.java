package defpackage;

import android.os.SystemClock;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e36 implements qg6 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public e36(iza izaVar, l2a l2aVar) {
        new WeakHashMap();
        this.d = izaVar;
        this.b = new wj1(new du4(this, izaVar));
        this.c = new wj1(new du4(this, izaVar));
        this.e = l2aVar;
        sg6 sg6Var = (sg6) l2aVar.get();
        gf8.l(sg6Var, "mMemoryCacheParamsSupplier returned null");
        this.f = sg6Var;
        this.a = SystemClock.uptimeMillis();
    }

    public static ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        kd4.n(parent, "Expected ViewPager2 instance. Got: ");
        return null;
    }

    @Override // defpackage.qg6
    public int b(m48 m48Var) {
        ArrayList arrayListQ;
        ArrayList arrayListQ2;
        synchronized (this) {
            arrayListQ = ((wj1) this.b).q(m48Var);
            arrayListQ2 = ((wj1) this.c).q(m48Var);
            d(arrayListQ2);
        }
        int size = arrayListQ2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListQ2.get(i3);
            i3++;
            u62.p(i((it1) obj));
        }
        int size2 = arrayListQ.size();
        while (i2 < size2) {
            Object obj2 = arrayListQ.get(i2);
            i2++;
        }
        g();
        f();
        return arrayListQ2.size();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    @Override // defpackage.qg6
    public u62 c(Object obj, u62 u62Var) {
        u62 u62VarH;
        u62 u62VarI;
        boolean z;
        obj.getClass();
        u62Var.getClass();
        g();
        synchronized (this) {
            it1 it1Var = (it1) ((wj1) this.c).p(obj);
            u62VarH = null;
            if (it1Var != null) {
                synchronized (this) {
                    gf8.n(!it1Var.d);
                    it1Var.d = true;
                    u62VarI = i(it1Var);
                }
                u62.p(u62VarI);
                f();
                return u62VarH;
            }
            u62VarI = null;
            int iA = ((iza) this.d).a(u62Var.r());
            synchronized (this) {
                if (iA <= ((sg6) this.f).d) {
                    synchronized (this) {
                        int iG = ((wj1) this.c).g() - ((wj1) this.b).g();
                        if (iG <= ((sg6) this.f).b - 1) {
                            synchronized (this) {
                                z = ((wj1) this.c).j() - ((wj1) this.b).j() <= ((sg6) this.f).a - iA;
                            }
                        }
                    }
                }
            }
        }
        if (z) {
            it1 it1Var2 = new it1(obj, u62Var, -1);
            ((wj1) this.c).o(obj, it1Var2);
            u62VarH = h(it1Var2);
        }
        u62.p(u62VarI);
        f();
        return u62VarH;
    }

    public synchronized void d(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                it1 it1Var = (it1) obj;
                synchronized (this) {
                    it1Var.getClass();
                    gf8.n(!it1Var.d);
                    it1Var.d = true;
                }
            }
        }
    }

    @Override // defpackage.qg6
    public synchronized boolean e(kw3 kw3Var) {
        return !((wj1) this.c).h(kw3Var).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b A[LOOP:0: B:18:0x0059->B:19:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[LOOP:1: B:22:0x0071->B:23:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[ORIG_RETURN, RETURN] */
    public void f() {
        int i2;
        int iG;
        int iMin;
        int i3;
        int i4;
        ArrayList arrayListJ;
        int i5;
        int size;
        int size2;
        int i6;
        synchronized (this) {
            ((sg6) this.f).getClass();
            i2 = ((sg6) this.f).b;
            synchronized (this) {
                iG = ((wj1) this.c).g() - ((wj1) this.b).g();
            }
            arrayListJ = j(iMin, Math.min(i3, i4 - (((wj1) this.c).j() - ((wj1) this.b).j())));
            d(arrayListJ);
            i5 = 0;
            if (arrayListJ != null) {
                size2 = arrayListJ.size();
                i6 = 0;
                while (i6 < size2) {
                    Object obj = arrayListJ.get(i6);
                    i6++;
                    u62.p(i((it1) obj));
                }
            }
            if (arrayListJ != null) {
                size = arrayListJ.size();
                while (i5 < size) {
                    Object obj2 = arrayListJ.get(i5);
                    i5++;
                }
            }
        }
        iMin = Math.min(Integer.MAX_VALUE, i2 - iG);
        sg6 sg6Var = (sg6) this.f;
        i3 = sg6Var.c;
        i4 = sg6Var.a;
        synchronized (this) {
            arrayListJ = j(iMin, Math.min(i3, i4 - (((wj1) this.c).j() - ((wj1) this.b).j())));
            d(arrayListJ);
        }
        i5 = 0;
        if (arrayListJ != null) {
            size2 = arrayListJ.size();
            i6 = 0;
            while (i6 < size2) {
                Object obj3 = arrayListJ.get(i6);
                i6++;
                u62.p(i((it1) obj3));
            }
        }
        if (arrayListJ != null) {
            size = arrayListJ.size();
            while (i5 < size) {
                Object obj4 = arrayListJ.get(i5);
                i5++;
            }
        }
    }

    public synchronized void g() {
        long j = this.a;
        ((sg6) this.f).getClass();
        if (j + 300000 > SystemClock.uptimeMillis()) {
            return;
        }
        this.a = SystemClock.uptimeMillis();
        sg6 sg6Var = (sg6) ((l2a) this.e).get();
        gf8.l(sg6Var, "mMemoryCacheParamsSupplier returned null");
        this.f = sg6Var;
    }

    @Override // defpackage.qg6
    public u62 get(Object obj) {
        Object obj2;
        u62 u62VarH;
        obj.getClass();
        synchronized (this) {
            try {
                wj1 wj1Var = (wj1) this.c;
                synchronized (wj1Var) {
                    obj2 = ((LinkedHashMap) wj1Var.d).get(obj);
                }
                it1 it1Var = (it1) obj2;
                u62VarH = it1Var != null ? h(it1Var) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
        f();
        return u62VarH;
    }

    public synchronized u62 h(it1 it1Var) {
        synchronized (this) {
            gf8.n(!it1Var.d);
            it1Var.c++;
        }
        return u62.Z(it1Var.b.r(), new b72(this, 28, it1Var, false), u62.f);
        return u62.Z(it1Var.b.r(), new b72(this, 28, it1Var, false), u62.f);
    }

    public synchronized u62 i(it1 it1Var) {
        it1Var.getClass();
        return (it1Var.d && it1Var.c == 0) ? it1Var.b : null;
    }

    public synchronized ArrayList j(int i2, int i3) {
        Object next;
        int iMax = Math.max(i2, 0);
        int iMax2 = Math.max(i3, 0);
        if (((wj1) this.b).g() <= iMax && ((wj1) this.b).j() <= iMax2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (((wj1) this.b).g() <= iMax && ((wj1) this.b).j() <= iMax2) {
                return arrayList;
            }
            wj1 wj1Var = (wj1) this.b;
            synchronized (wj1Var) {
                next = ((LinkedHashMap) wj1Var.d).isEmpty() ? null : ((LinkedHashMap) wj1Var.d).keySet().iterator().next();
            }
            if (next == null) {
                throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(((wj1) this.b).g()), Integer.valueOf(((wj1) this.b).j())));
            }
            ((wj1) this.b).p(next);
            arrayList.add((it1) ((wj1) this.c).p(next));
        }
    }

    public void k(boolean z) {
        int currentItem;
        Fragment fragment;
        q14 q14Var = (q14) this.f;
        ec0 ec0Var = q14Var.o;
        w06 w06Var = q14Var.k;
        w wVar = q14Var.j;
        if (wVar.N() || ((ViewPager2) this.e).getScrollState() != 0 || w06Var.g() == 0 || q14Var.getItemCount() == 0 || (currentItem = ((ViewPager2) this.e).getCurrentItem()) >= q14Var.getItemCount()) {
            return;
        }
        long itemId = q14Var.getItemId(currentItem);
        if ((itemId != this.a || z) && (fragment = (Fragment) w06Var.b(itemId)) != null && fragment.isAdded()) {
            this.a = itemId;
            a aVarG = y02.g(wVar, wVar);
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            Fragment fragment2 = null;
            for (int i3 = 0; i3 < w06Var.g(); i3++) {
                long jD = w06Var.d(i3);
                Fragment fragment3 = (Fragment) w06Var.h(i3);
                if (fragment3.isAdded()) {
                    if (jD != this.a) {
                        aVarG.l(fragment3, Lifecycle$State.STARTED);
                        ec0Var.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ec0Var.a.iterator();
                        if (it.hasNext()) {
                            throw dv9.e(it);
                        }
                        arrayList.add(arrayList2);
                    } else {
                        fragment2 = fragment3;
                    }
                    fragment3.setMenuVisibility(jD == this.a);
                }
            }
            if (fragment2 != null) {
                aVarG.l(fragment2, Lifecycle$State.RESUMED);
                ec0Var.getClass();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ec0Var.a.iterator();
                if (it2.hasNext()) {
                    throw dv9.e(it2);
                }
                arrayList.add(arrayList3);
            }
            if (aVarG.a.isEmpty()) {
                return;
            }
            aVarG.g();
            Collections.reverse(arrayList);
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ec0Var.getClass();
                ec0.a((List) obj);
            }
        }
    }
}
