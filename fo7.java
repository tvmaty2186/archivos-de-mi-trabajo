package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fo7 extends ho7 {
    public final ho7 b;
    public final ko7 c;
    public final String[] d;

    public fo7(ho7 ho7Var, ko7 ko7Var) {
        this.b = ho7Var;
        this.c = ko7Var;
        HashSet hashSet = new HashSet();
        for (String str : ho7Var.b()) {
            hashSet.add(str + new String[]{this.c.b}[0]);
        }
        this.d = (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    @Override // defpackage.ho7
    public final int a(int i2) {
        return this.c.b.length() + this.b.a(i2);
    }

    @Override // defpackage.ho7
    public final String[] b() {
        return (String[]) this.d.clone();
    }

    @Override // defpackage.ho7
    public final int d(int i2, String str) {
        int iD = this.b.d(i2, str);
        return (iD < 0 || (iD = this.c.d(iD, str)) < 0 || !c(d(iD, str) - iD, i2, str)) ? iD : ~i2;
    }

    @Override // defpackage.ho7
    public final void e(StringBuffer stringBuffer, int i2) {
        this.b.e(stringBuffer, i2);
        stringBuffer.append(this.c.b);
    }

    @Override // defpackage.ho7
    public final int f(int i2, String str) {
        ho7 ho7Var = this.b;
        int iF = ho7Var.f(i2, str);
        if (iF >= 0) {
            int iD = ho7Var.d(iF, str);
            ko7 ko7Var = this.c;
            int iF2 = ko7Var.f(iD, str);
            if (iF2 < 0 || !c(ko7Var.d(iF2, str) - iF, i2, str)) {
                return iF > 0 ? iF : iF2;
            }
        }
        return ~i2;
    }
}
