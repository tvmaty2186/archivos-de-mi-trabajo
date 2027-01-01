package defpackage;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wx3 implements pr1 {
    public final ArrayList a = new ArrayList(2);

    public final synchronized void a(pr1 pr1Var) {
        this.a.add(pr1Var);
    }

    public final synchronized void b(String str, Exception exc) {
        Log.e("FdingControllerListener", str, exc);
    }

    @Override // defpackage.pr1
    public final synchronized void d(String str) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                pr1 pr1Var = (pr1) this.a.get(i2);
                if (pr1Var != null) {
                    pr1Var.d(str);
                }
            } catch (Exception e) {
                b("InternalListener exception in onRelease", e);
            }
        }
    }

    @Override // defpackage.pr1
    public final void j(Object obj, String str) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                pr1 pr1Var = (pr1) arrayList.get(i2);
                if (pr1Var != null) {
                    pr1Var.j(obj, str);
                }
            } catch (Exception e) {
                b("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    @Override // defpackage.pr1
    public final synchronized void l(String str, Throwable th) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                pr1 pr1Var = (pr1) this.a.get(i2);
                if (pr1Var != null) {
                    pr1Var.l(str, th);
                }
            } catch (Exception e) {
                b("InternalListener exception in onFailure", e);
            }
        }
    }

    @Override // defpackage.pr1
    public final synchronized void o(String str, Object obj, Animatable animatable) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                pr1 pr1Var = (pr1) this.a.get(i2);
                if (pr1Var != null) {
                    pr1Var.o(str, obj, animatable);
                }
            } catch (Exception e) {
                b("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // defpackage.pr1
    public final synchronized void q(Object obj, String str) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                pr1 pr1Var = (pr1) this.a.get(i2);
                if (pr1Var != null) {
                    pr1Var.q(obj, str);
                }
            } catch (Exception e) {
                b("InternalListener exception in onSubmit", e);
            }
        }
    }

    @Override // defpackage.pr1
    public final void r(String str, Throwable th) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                pr1 pr1Var = (pr1) arrayList.get(i2);
                if (pr1Var != null) {
                    pr1Var.r(str, th);
                }
            } catch (Exception e) {
                b("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }
}
