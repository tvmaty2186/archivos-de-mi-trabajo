package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class z41 {
    public int a;
    public Object b;

    public z41() {
        this.b = new iy();
    }

    public abstract void a(xsb xsbVar);

    public abstract void c(xsb xsbVar);

    public abstract ktb d(ktb ktbVar, List list);

    public abstract ee6 e(xsb xsbVar, ee6 ee6Var);

    public void f(char[] cArr) {
        cArr.getClass();
        synchronized (this) {
            try {
                int i2 = this.a;
                if (cArr.length + i2 < vy.a) {
                    this.a = i2 + cArr.length;
                    ((iy) this.b).addLast(cArr);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public char[] g(int i2) {
        char[] cArr;
        synchronized (this) {
            iy iyVar = (iy) this.b;
            cArr = null;
            char[] cArr2 = (char[]) (iyVar.isEmpty() ? null : iyVar.removeLast());
            if (cArr2 != null) {
                this.a -= cArr2.length;
                cArr = cArr2;
            }
        }
        return cArr == null ? new char[i2] : cArr;
    }

    public z41(int i2) {
        this.a = i2;
    }
}
