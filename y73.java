package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y73 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public Object f;
    public Object g;

    public y73() {
        this.a = 1;
        this.e = new gc1(17);
        this.f = new HashMap(0, 0.75f);
        this.g = new LinkedHashSet();
    }

    public Object a(Object obj) {
        synchronized (((gc1) this.e)) {
            Object obj2 = ((HashMap) this.f).get(obj);
            if (obj2 == null) {
                this.d++;
                return null;
            }
            ((LinkedHashSet) this.g).remove(obj);
            ((LinkedHashSet) this.g).add(obj);
            this.c++;
            return obj2;
        }
    }

    public void b() {
        tq7 tq7Var = uq7.a;
        int i2 = this.d;
        LayoutDirection layoutDirection = ((cp5) ((ma6) this.f)).a.q;
        Function1 function1 = (Function1) this.g;
        int i3 = uq7.c;
        LayoutDirection layoutDirection2 = uq7.b;
        uq7.c = i2;
        uq7.b = layoutDirection;
        function1.invoke(tq7Var);
        uq7.c = i3;
        uq7.b = layoutDirection2;
    }

    public Object c(Object obj, Object obj2) {
        Object objPut;
        Object objO;
        Object obj3;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (((gc1) this.e)) {
            try {
                this.b = g() + 1;
                objPut = ((HashMap) this.f).put(obj, obj2);
                if (objPut != null) {
                    this.b = g() - 1;
                }
                if (((LinkedHashSet) this.g).contains(obj)) {
                    ((LinkedHashSet) this.g).remove(obj);
                }
                ((LinkedHashSet) this.g).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (((gc1) this.e)) {
                try {
                    if (g() >= 0 && (!((HashMap) this.f).isEmpty() || g() == 0)) {
                        if (((HashMap) this.f).isEmpty() != ((LinkedHashSet) this.g).isEmpty()) {
                            break;
                        }
                        if (g() <= 16 || ((HashMap) this.f).isEmpty()) {
                            objO = null;
                            obj3 = null;
                        } else {
                            objO = CollectionsKt.O((LinkedHashSet) this.g);
                            obj3 = ((HashMap) this.f).get(objO);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            xla.c((HashMap) this.f).remove(objO);
                            xla.a((LinkedHashSet) this.g).remove(objO);
                            int iG = g();
                            objO.getClass();
                            this.b = iG - 1;
                        }
                        Unit unit = Unit.a;
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objO == null && obj3 == null) {
                return objPut;
            }
            objO.getClass();
            obj3.getClass();
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public Object d(Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (((gc1) this.e)) {
            try {
                objRemove = ((HashMap) this.f).remove(obj);
                ((LinkedHashSet) this.g).remove(obj);
                if (objRemove != null) {
                    this.b = g() - 1;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return objRemove;
    }

    public void e() {
        this.b = 1;
        this.f = (ek6) this.e;
        this.d = 0;
    }

    public boolean f() {
        ak6 ak6VarB = ((ek6) this.f).b.b();
        int iA = ak6VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) ak6VarB.d).get(iA + ak6VarB.a) == 0) || this.c == 65039;
    }

    public int g() {
        int i2;
        synchronized (((gc1) this.e)) {
            i2 = this.b;
        }
        return i2;
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (((gc1) this.e)) {
                    try {
                        int i2 = this.c;
                        int i3 = this.d + i2;
                        str = "LruCache[maxSize=16,hits=" + this.c + ",misses=" + this.d + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public y73(int i2, int i3, Map map, ma6 ma6Var, Function1 function1) {
        this.a = 2;
        this.d = i2;
        this.f = ma6Var;
        this.g = function1;
        this.b = i2;
        this.c = i3;
        this.e = map;
    }

    public y73(ek6 ek6Var) {
        this.a = 0;
        this.b = 1;
        this.e = ek6Var;
        this.f = ek6Var;
    }
}
