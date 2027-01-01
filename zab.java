package defpackage;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zab implements Lazy {
    public final c81 a;
    public final Function0 b;
    public final Function0 c;
    public final Function0 d;
    public xab e;

    public zab(c81 c81Var, Function0 function0, Function0 function1, Function0 function2) {
        this.a = c81Var;
        this.b = function0;
        this.c = function1;
        this.d = function2;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        xab xabVar = this.e;
        if (xabVar != null) {
            return xabVar;
        }
        ebb ebbVar = (ebb) this.b.invoke();
        bbb bbbVar = (bbb) this.c.invoke();
        cw1 cw1Var = (cw1) this.d.invoke();
        ebbVar.getClass();
        bbbVar.getClass();
        cw1Var.getClass();
        pq pqVar = new pq(ebbVar, bbbVar, cw1Var);
        c81 c81Var = this.a;
        String qualifiedName = c81Var.getQualifiedName();
        if (qualifiedName == null) {
            zg0.p("Local and anonymous classes can not be ViewModels");
            return null;
        }
        xab xabVarF = pqVar.f(c81Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        this.e = xabVarF;
        return xabVarF;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.e != null;
    }
}
