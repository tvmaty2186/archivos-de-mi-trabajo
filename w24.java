package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w24 {
    public final cha a;
    public eha d;
    public na2 e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4442i;
    public final String j;
    public boolean m;
    public final tga b = new tga(0);
    public final gl7 c = new gl7();
    public final gl7 k = new gl7(1);
    public final gl7 l = new gl7();

    public w24(cha chaVar, eha ehaVar, na2 na2Var, String str) {
        this.a = chaVar;
        this.d = ehaVar;
        this.e = na2Var;
        this.j = str;
        e(ehaVar, na2Var);
    }

    public final int a() {
        int i2;
        if (this.m) {
            i2 = this.b.f4200i[this.f] ? 1 : 0;
        } else {
            i2 = this.d.g[this.f];
        }
        return b() != null ? 1073741824 | i2 : i2;
    }

    public final qga b() {
        if (!this.m) {
            return null;
        }
        tga tgaVar = this.b;
        na2 na2Var = (na2) tgaVar.o;
        int i2 = jya.a;
        int i3 = na2Var.a;
        qga qgaVar = (qga) tgaVar.p;
        if (qgaVar == null) {
            qgaVar = this.d.a.l[i3];
        }
        if (qgaVar == null || !qgaVar.a) {
            return null;
        }
        return qgaVar;
    }

    public final boolean c() {
        this.f++;
        if (!this.m) {
            return false;
        }
        int i2 = this.g + 1;
        this.g = i2;
        int[] iArr = this.b.f;
        int i3 = this.f4441h;
        if (i2 != iArr[i3]) {
            return true;
        }
        this.f4441h = i3 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i2, int i3) {
        gl7 gl7Var;
        qga qgaVarB = b();
        if (qgaVarB == null) {
            return 0;
        }
        int length = qgaVarB.d;
        tga tgaVar = this.b;
        if (length != 0) {
            gl7Var = (gl7) tgaVar.q;
        } else {
            byte[] bArr = qgaVarB.e;
            int i4 = jya.a;
            int length2 = bArr.length;
            gl7 gl7Var2 = this.l;
            gl7Var2.D(bArr, length2);
            length = bArr.length;
            gl7Var = gl7Var2;
        }
        boolean z = tgaVar.j && tgaVar.k[this.f];
        boolean z2 = z || i3 != 0;
        gl7 gl7Var3 = this.k;
        gl7Var3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        gl7Var3.F(0);
        cha chaVar = this.a;
        chaVar.a(gl7Var3, 1, 1);
        chaVar.a(gl7Var, length, 1);
        if (!z2) {
            return length + 1;
        }
        gl7 gl7Var4 = this.c;
        if (!z) {
            gl7Var4.C(8);
            byte[] bArr2 = gl7Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i3 & 255);
            bArr2[4] = (byte) ((i2 >> 24) & 255);
            bArr2[5] = (byte) ((i2 >> 16) & 255);
            bArr2[6] = (byte) ((i2 >> 8) & 255);
            bArr2[7] = (byte) (i2 & 255);
            chaVar.a(gl7Var4, 8, 1);
            return length + 9;
        }
        gl7 gl7Var5 = (gl7) tgaVar.q;
        int iZ = gl7Var5.z();
        gl7Var5.G(-2);
        int i5 = (iZ * 6) + 2;
        if (i3 != 0) {
            gl7Var4.C(i5);
            byte[] bArr3 = gl7Var4.a;
            gl7Var5.e(bArr3, 0, i5);
            int i6 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i3;
            bArr3[2] = (byte) ((i6 >> 8) & 255);
            bArr3[3] = (byte) (i6 & 255);
        } else {
            gl7Var4 = gl7Var5;
        }
        chaVar.a(gl7Var4, i5, 1);
        return length + 1 + i5;
    }

    public final void e(eha ehaVar, na2 na2Var) {
        this.d = ehaVar;
        this.e = na2Var;
        mx3 mx3VarA = ehaVar.a.g.a();
        mx3VarA.l = rk6.p(this.j);
        this.a.d(new b(mx3VarA));
        f();
    }

    public final void f() {
        tga tgaVar = this.b;
        tgaVar.c = 0;
        tgaVar.m = 0L;
        tgaVar.n = false;
        tgaVar.j = false;
        tgaVar.l = false;
        tgaVar.p = null;
        this.f = 0;
        this.f4441h = 0;
        this.g = 0;
        this.f4442i = 0;
        this.m = false;
    }
}
