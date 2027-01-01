package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y57 extends du4 {
    public final g28 b;
    public final es6 c;
    public final LinkedHashMap d;
    public no5 e;
    public v18 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4612i;

    public y57(g28 g28Var) {
        g28Var.getClass();
        this.b = g28Var;
        this.c = new es6(new b28[16]);
        this.d = new LinkedHashMap();
        this.f4611h = true;
        this.f4612i = true;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01da  */
    @Override // defpackage.du4
    public final boolean p(LinkedHashMap linkedHashMap, no5 no5Var, hm9 hm9Var, boolean z) {
        LinkedHashMap linkedHashMap2;
        es6 es6Var;
        Object obj;
        boolean z2;
        v18 v18Var;
        int i2;
        no5Var.getClass();
        boolean zP = super.p(linkedHashMap, no5Var, hm9Var, z);
        g28 g28Var = this.b;
        boolean z3 = true;
        if (!g28Var.b) {
            return true;
        }
        this.e = g28Var.a;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap2 = this.d;
            es6Var = this.c;
            int i3 = 0;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long j = ((b28) entry.getKey()).a;
            c28 c28Var = (c28) entry.getValue();
            if (es6Var.f(new b28(j))) {
                ArrayList arrayList = new ArrayList();
                List list = c28Var.j;
                if (list == null) {
                    list = EmptyList.INSTANCE;
                }
                int size = list.size();
                while (i3 < size) {
                    zi4 zi4Var = (zi4) list.get(i3);
                    boolean z4 = z3;
                    long j2 = zi4Var.a;
                    boolean z5 = zP;
                    no5 no5Var2 = this.e;
                    no5Var2.getClass();
                    arrayList.add(new zi4(j2, ((f) no5Var2).c0(no5Var, zi4Var.b)));
                    i3++;
                    z3 = z4;
                    linkedHashMap2 = linkedHashMap2;
                    zP = z5;
                    it = it;
                }
                boolean z6 = zP;
                Iterator it2 = it;
                b28 b28Var = new b28(j);
                no5 no5Var3 = this.e;
                no5Var3.getClass();
                long jC0 = ((f) no5Var3).c0(no5Var, c28Var.f);
                no5 no5Var4 = this.e;
                no5Var4.getClass();
                c28 c28Var2 = new c28(c28Var.a, c28Var.b, ((f) no5Var4).c0(no5Var, c28Var.c), c28Var.d, c28Var.e, jC0, c28Var.g, c28Var.f399h, arrayList, c28Var.f400i);
                c28Var2.k = c28Var.k;
                linkedHashMap2.put(b28Var, c28Var2);
                z3 = z3;
                zP = z6;
                it = it2;
            }
        }
        boolean z7 = zP;
        boolean z8 = z3;
        if (linkedHashMap2.isEmpty()) {
            es6Var.e();
            ((es6) this.a).e();
            return z8;
        }
        int i4 = es6Var.c;
        while (true) {
            i4--;
            if (-1 >= i4) {
                break;
            }
            if (!linkedHashMap.containsKey(new b28(((b28) es6Var.a[i4]).a))) {
                es6Var.m(i4);
            }
        }
        List listQ0 = CollectionsKt.q0(linkedHashMap2.values());
        v18 v18Var2 = new v18(listQ0, hm9Var);
        int size2 = listQ0.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                obj = null;
                break;
            }
            obj = listQ0.get(i5);
            if (hm9Var.d(((c28) obj).a)) {
                break;
            }
            i5++;
        }
        c28 c28Var3 = (c28) obj;
        if (c28Var3 != null) {
            boolean z9 = c28Var3.d;
            if (!z) {
                this.f4611h = false;
            } else if (!this.f4611h && (z9 || c28Var3.g)) {
                no5 no5Var5 = this.e;
                no5Var5.getClass();
                this.f4611h = !l55.P(c28Var3, ((f) no5Var5).c);
            }
            boolean z10 = this.f4611h;
            boolean z11 = this.g;
            if (z10 == z11 || !((i2 = v18Var2.c) == 3 || i2 == 4 || i2 == 5)) {
                int i6 = v18Var2.c;
                if (i6 == 4 && z11 && !this.f4612i) {
                    v18Var2.c = 3;
                } else if (i6 == 5 && z10 && z9) {
                    v18Var2.c = 3;
                }
            } else {
                v18Var2.c = z10 ? 4 : 5;
            }
        }
        if (!z7 && v18Var2.c == 3 && (v18Var = this.f) != null) {
            List list2 = v18Var.a;
            int size3 = list2.size();
            List list3 = v18Var2.a;
            if (size3 == list3.size()) {
                int size4 = list3.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size4) {
                        z2 = false;
                        break;
                    }
                    if (!vc7.a(((c28) list2.get(i7)).c, ((c28) list3.get(i7)).c)) {
                        z2 = z8;
                        break;
                    }
                    i7++;
                }
            } else {
                z2 = z8;
                break;
            }
        } else {
            z2 = z8;
            break;
        }
        this.f = v18Var2;
        return z2;
    }

    @Override // defpackage.du4
    public final void q(hm9 hm9Var) {
        super.q(hm9Var);
        v18 v18Var = this.f;
        if (v18Var == null) {
            return;
        }
        this.g = this.f4611h;
        List list = v18Var.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            c28 c28Var = (c28) list.get(i2);
            boolean z = c28Var.d;
            long j = c28Var.a;
            if (!z && (!hm9Var.d(j) || !this.f4611h)) {
                this.c.k(new b28(j));
            }
        }
        this.f4611h = false;
        this.f4612i = v18Var.c == 5;
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.b + ", children=" + ((es6) this.a) + ", pointerIds=" + this.c + ')';
    }

    public final void v() {
        es6 es6Var = (es6) this.a;
        int i2 = es6Var.c;
        if (i2 > 0) {
            Object[] objArr = es6Var.a;
            int i3 = 0;
            do {
                ((y57) objArr[i3]).v();
                i3++;
            } while (i3 < i2);
        }
        this.b.H();
    }

    public final boolean x(hm9 hm9Var) {
        es6 es6Var;
        int i2;
        LinkedHashMap linkedHashMap = this.d;
        boolean z = false;
        int i3 = 0;
        z = false;
        if (!linkedHashMap.isEmpty()) {
            g28 g28Var = this.b;
            if (g28Var.b) {
                v18 v18Var = this.f;
                v18Var.getClass();
                no5 no5Var = this.e;
                no5Var.getClass();
                g28Var.I(v18Var, PointerEventPass.Final, ((f) no5Var).c);
                if (g28Var.b && (i2 = (es6Var = (es6) this.a).c) > 0) {
                    Object[] objArr = es6Var.a;
                    do {
                        ((y57) objArr[i3]).x(hm9Var);
                        i3++;
                    } while (i3 < i2);
                }
                z = true;
            }
        }
        q(hm9Var);
        linkedHashMap.clear();
        this.e = null;
        return z;
    }

    public final boolean y(Map map, no5 no5Var, hm9 hm9Var, boolean z) {
        es6 es6Var;
        int i2;
        map.getClass();
        no5Var.getClass();
        LinkedHashMap linkedHashMap = this.d;
        int i3 = 0;
        if (!linkedHashMap.isEmpty()) {
            g28 g28Var = this.b;
            if (g28Var.b) {
                v18 v18Var = this.f;
                v18Var.getClass();
                no5 no5Var2 = this.e;
                no5Var2.getClass();
                long j = ((f) no5Var2).c;
                g28Var.I(v18Var, PointerEventPass.Initial, j);
                if (g28Var.b && (i2 = (es6Var = (es6) this.a).c) > 0) {
                    Object[] objArr = es6Var.a;
                    do {
                        y57 y57Var = (y57) objArr[i3];
                        no5 no5Var3 = this.e;
                        no5Var3.getClass();
                        y57Var.y(linkedHashMap, no5Var3, hm9Var, z);
                        i3++;
                    } while (i3 < i2);
                }
                if (g28Var.b) {
                    g28Var.I(v18Var, PointerEventPass.Main, j);
                }
                return true;
            }
        }
        return false;
    }
}
