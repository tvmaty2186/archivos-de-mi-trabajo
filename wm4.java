package defpackage;

import android.os.Looper;
import android.util.Pair;
import com.facebook.imagepipeline.producers.c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wm4 extends pg0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wm4(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.pg0
    public final void a() {
        boolean zRemove;
        og0 og0Var;
        ArrayList arrayListL;
        ArrayList arrayListJ;
        o83 o83Var;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                if (((Future) this.b).cancel(false)) {
                    pk3 pk3Var = (pk3) ((ee6) this.c).b;
                    og0 og0Var2 = pk3Var.b;
                    og0Var2.c.g(og0Var2, "NetworkFetchProducer");
                    pk3Var.a.c();
                    return;
                }
                return;
            case 1:
                synchronized (((vq6) this.c)) {
                    try {
                        zRemove = ((vq6) this.c).b.remove((Pair) this.b);
                        if (zRemove) {
                            boolean zIsEmpty = ((vq6) this.c).b.isEmpty();
                            vq6 vq6Var = (vq6) this.c;
                            if (zIsEmpty) {
                                og0Var = vq6Var.f;
                                arrayListL = null;
                            } else {
                                ArrayList arrayListK = vq6Var.k();
                                arrayListL = ((vq6) this.c).l();
                                arrayListJ = ((vq6) this.c).j();
                                og0Var = null;
                                arrayList = arrayListK;
                            }
                        } else {
                            og0Var = null;
                            arrayListL = null;
                        }
                        arrayListJ = arrayListL;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                og0.c(arrayList);
                og0.d(arrayListL);
                og0.b(arrayListJ);
                if (og0Var != null) {
                    og0Var.e();
                }
                if (zRemove) {
                    ((jd0) ((Pair) this.b).first).c();
                    return;
                }
                return;
            case 2:
                fy0 fy0Var = (fy0) this.b;
                if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                    ((md7) this.c).n.execute(new zo6(fy0Var, 19));
                    return;
                } else {
                    fy0Var.cancel();
                    return;
                }
            case 3:
                bw8 bw8Var = (bw8) this.c;
                c cVar = bw8Var.g;
                synchronized (cVar) {
                    o83Var = cVar.e;
                    cVar.e = null;
                    cVar.f = 0;
                    break;
                }
                o83.b(o83Var);
                bw8Var.f = true;
                ((jd0) this.b).c();
                return;
            default:
                ((hx5) this.b).a();
                ee6 ee6Var = (ee6) ((uba) this.c).c;
                hx5 hx5Var = (hx5) this.b;
                synchronized (ee6Var) {
                    ((ArrayDeque) ee6Var.c).remove(hx5Var);
                }
                return;
        }
    }

    @Override // defpackage.pg0
    public void b() {
        int i2 = this.a;
        Object obj = this.c;
        switch (i2) {
            case 1:
                og0.b(((vq6) obj).j());
                break;
            case 3:
                bw8 bw8Var = (bw8) obj;
                if (bw8Var.e.f()) {
                    bw8Var.g.c();
                }
                break;
        }
    }

    @Override // defpackage.pg0
    public void c() {
        switch (this.a) {
            case 1:
                og0.c(((vq6) this.c).k());
                break;
        }
    }

    @Override // defpackage.pg0
    public void d() {
        switch (this.a) {
            case 1:
                og0.d(((vq6) this.c).l());
                break;
        }
    }

    public /* synthetic */ wm4(Object obj, int i2, Object obj2, boolean z) {
        this.a = i2;
        this.c = obj;
        this.b = obj2;
    }
}
