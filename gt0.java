package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gt0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gt0(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws InterruptedException {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                it0 it0Var = (it0) obj2;
                jl9 jl9Var = (jl9) obj;
                if (((AtomicBoolean) obj3).get()) {
                    throw new CancellationException();
                }
                wt9 wt9Var = it0Var.g;
                t57 t57Var = it0Var.f;
                o83 o83VarO = wt9Var.O(jl9Var);
                String str = jl9Var.a;
                if (o83VarO != null) {
                    xi3.k(str, it0.class, "Found image for %s in staging area");
                    t57Var.getClass();
                } else {
                    xi3.k(str, it0.class, "Did not find image for %s in staging area");
                    t57Var.getClass();
                    try {
                        zg6 zg6VarC = it0Var.c(jl9Var);
                        if (zg6VarC == null) {
                            return null;
                        }
                        u62 u62VarY = u62.Y(zg6VarC);
                        u62VarY.getClass();
                        try {
                            o83 o83Var = new o83(u62VarY);
                            u62VarY.close();
                            o83VarO = o83Var;
                        } catch (Throwable th) {
                            u62VarY.close();
                            throw th;
                        }
                    } catch (Exception unused) {
                        return null;
                    }
                }
                if (!Thread.interrupted()) {
                    return o83VarO;
                }
                xi3.a.getClass();
                if (nl4.z(2)) {
                    nl4.C(2, it0.class.getSimpleName(), "Host thread was interrupted, decreasing reference count");
                }
                o83VarO.close();
                m53.f();
                return null;
            case 1:
                return ((ed2) obj3).a.submit(new im0(29, (Callable) obj2, (oz6) obj));
            default:
                String str2 = (String) obj;
                WorkDatabase workDatabase = ((w78) obj3).e;
                ((ArrayList) obj2).addAll(((jw) workDatabase.workTagDao()).l(str2));
                return ((jvb) workDatabase.workSpecDao()).h(str2);
        }
    }
}
