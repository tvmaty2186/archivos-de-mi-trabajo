package defpackage;

import com.facebook.g0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class gp7 extends ep7 {
    public final fp7 d;
    public Object e;
    public boolean f;
    public int g;

    public gp7(fp7 fp7Var, qka[] qkaVarArr) {
        super(fp7Var.c, qkaVarArr);
        this.d = fp7Var;
        this.g = fp7Var.e;
    }

    public final void c(int i2, pka pkaVar, Object obj, int i3) {
        int i4 = i3 * 5;
        qka[] qkaVarArr = this.a;
        if (i4 <= 30) {
            int I = 1 << mq5.I(i2, i4);
            if (pkaVar.h(I)) {
                qkaVarArr[i3].a(pkaVar.d, Integer.bitCount(pkaVar.a) * 2, pkaVar.f(I));
                this.b = i3;
                return;
            } else {
                int iT = pkaVar.t(I);
                pka pkaVarS = pkaVar.s(iT);
                qkaVarArr[i3].a(pkaVar.d, Integer.bitCount(pkaVar.a) * 2, iT);
                c(i2, pkaVarS, obj, i3 + 1);
                return;
            }
        }
        qka qkaVar = qkaVarArr[i3];
        Object[] objArr = pkaVar.d;
        qkaVar.a(objArr, objArr.length, 0);
        while (true) {
            qka qkaVar2 = qkaVarArr[i3];
            if (Intrinsics.b(qkaVar2.a[qkaVar2.c], obj)) {
                this.b = i3;
                return;
            } else {
                qkaVarArr[i3].c += 2;
            }
        }
    }

    @Override // defpackage.ep7, java.util.Iterator
    public final Object next() {
        if (this.d.e != this.g) {
            cp.m();
            return null;
        }
        if (!this.c) {
            gha.e();
            return null;
        }
        qka qkaVar = this.a[this.b];
        this.e = qkaVar.a[qkaVar.c];
        this.f = true;
        return super.next();
    }

    @Override // defpackage.ep7, java.util.Iterator
    public final void remove() {
        if (!this.f) {
            g0.e();
            return;
        }
        boolean z = this.c;
        fp7 fp7Var = this.d;
        if (!z) {
            xla.c(fp7Var).remove(this.e);
        } else {
            if (!z) {
                gha.e();
                return;
            }
            qka qkaVar = this.a[this.b];
            Object obj = qkaVar.a[qkaVar.c];
            xla.c(fp7Var).remove(this.e);
            c(obj != null ? obj.hashCode() : 0, fp7Var.c, obj, 0);
        }
        this.e = null;
        this.f = false;
        this.g = fp7Var.e;
    }
}
