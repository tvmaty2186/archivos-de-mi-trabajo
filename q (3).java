package j$.time.format;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements e {
    public final j$.time.temporal.o a;
    public final g0 b;
    public final b0 c;
    public volatile i d;

    public q(j$.time.temporal.o oVar, g0 g0Var, b0 b0Var) {
        this.a = oVar;
        this.b = g0Var;
        this.c = b0Var;
    }

    @Override // j$.time.format.e
    public final int D(v vVar, CharSequence charSequence, int i2) {
        b0 b0Var = this.c;
        j$.time.temporal.o oVar = this.a;
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            throw new IndexOutOfBoundsException();
        }
        boolean z = vVar.c;
        DateTimeFormatter dateTimeFormatter = vVar.a;
        g0 g0Var = z ? this.b : null;
        j$.time.chrono.k kVar = vVar.c().c;
        if (kVar == null && (kVar = vVar.a.e) == null) {
            kVar = j$.time.chrono.r.c;
        }
        j$.time.chrono.k kVar2 = kVar;
        Iterator itF = (kVar2 == null || kVar2 == j$.time.chrono.r.c) ? b0Var.f(oVar, g0Var, dateTimeFormatter.b) : b0Var.e(kVar2, oVar, g0Var, dateTimeFormatter.b);
        if (itF != null) {
            while (itF.hasNext()) {
                Map.Entry entry = (Map.Entry) itF.next();
                String str = (String) entry.getKey();
                if (vVar.g(str, 0, charSequence, i2, str.length())) {
                    return vVar.f(this.a, ((Long) entry.getValue()).longValue(), i2, str.length() + i2);
                }
            }
            if (oVar == j$.time.temporal.a.ERA && !vVar.c) {
                for (j$.time.chrono.l lVar : kVar2.C()) {
                    String string = lVar.toString();
                    if (vVar.g(string, 0, charSequence, i2, string.length())) {
                        return vVar.f(this.a, lVar.getValue(), i2, string.length() + i2);
                    }
                }
            }
            if (vVar.c) {
                return ~i2;
            }
        }
        if (this.d == null) {
            this.d = new i(this.a, 1, 19, f0.NORMAL);
        }
        return this.d.D(vVar, charSequence, i2);
    }

    @Override // j$.time.format.e
    public final boolean t(y yVar, StringBuilder sb) {
        Long lA = yVar.a(this.a);
        DateTimeFormatter dateTimeFormatter = yVar.b;
        if (lA == null) {
            return false;
        }
        j$.time.chrono.k kVar = (j$.time.chrono.k) yVar.a.d(j$.time.temporal.p.b);
        String strD = (kVar == null || kVar == j$.time.chrono.r.c) ? this.c.d(this.a, lA.longValue(), this.b, dateTimeFormatter.b) : this.c.c(kVar, this.a, lA.longValue(), this.b, dateTimeFormatter.b);
        if (strD != null) {
            sb.append(strD);
            return true;
        }
        if (this.d == null) {
            this.d = new i(this.a, 1, 19, f0.NORMAL);
        }
        return this.d.t(yVar, sb);
    }

    public final String toString() {
        g0 g0Var = g0.FULL;
        g0 g0Var2 = this.b;
        j$.time.temporal.o oVar = this.a;
        if (g0Var2 == g0Var) {
            return "Text(" + oVar + ")";
        }
        return "Text(" + oVar + "," + g0Var2 + ")";
    }
}
