package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fp7 extends c2 implements Map, fl5 {
    public dp7 a;
    public ql4 b = new ql4(13);
    public pka c;
    public Object d;
    public int e;
    public int f;

    public fp7(dp7 dp7Var) {
        this.a = dp7Var;
        this.c = dp7Var.d;
        this.f = dp7Var.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.c = pka.e;
        setSize(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.c.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.c.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.c2
    public final Set getEntries() {
        return new hp7(0, this);
    }

    @Override // defpackage.c2
    public final Set getKeys() {
        return new hp7(1, this);
    }

    @Override // defpackage.c2
    public final int getSize() {
        return this.f;
    }

    @Override // defpackage.c2
    public final Collection getValues() {
        return new jp7(this);
    }

    /* JADX INFO: renamed from: i */
    public dp7 j() {
        pka pkaVar = this.c;
        dp7 dp7Var = this.a;
        if (pkaVar != dp7Var.d) {
            this.b = new ql4(13);
            dp7Var = new dp7(this.c, size());
        }
        this.a = dp7Var;
        return dp7Var;
    }

    public /* bridge */ dp7 j() {
        return j();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.d = null;
        this.c = this.c.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        dp7 dp7VarI = null;
        dp7 dp7Var = map instanceof dp7 ? (dp7) map : null;
        if (dp7Var == null) {
            fp7 fp7Var = map instanceof fp7 ? (fp7) map : null;
            if (fp7Var != null) {
                dp7VarI = fp7Var.j();
            }
        } else {
            dp7VarI = dp7Var;
        }
        if (dp7VarI == null) {
            super.putAll(map);
            return;
        }
        ve2 ve2Var = new ve2();
        ve2Var.a = 0;
        int size = size();
        pka pkaVar = this.c;
        pka pkaVar2 = dp7VarI.d;
        pkaVar2.getClass();
        this.c = pkaVar.m(pkaVar2, 0, ve2Var, this);
        int i2 = (dp7VarI.e + size) - ve2Var.a;
        if (size != i2) {
            setSize(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        pka pkaVarO = this.c.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (pkaVarO == null) {
            pkaVarO = pka.e;
        }
        this.c = pkaVarO;
        return size != size();
    }

    public final void setSize(int i2) {
        this.f = i2;
        this.e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.d = null;
        pka pkaVarN = this.c.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (pkaVarN == null) {
            pkaVarN = pka.e;
        }
        this.c = pkaVarN;
        return this.d;
    }
}
