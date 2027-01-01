package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x24 {
    public final dha a;
    public fha d;
    public oa2 e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4541i;
    public boolean l;
    public final tga b = new tga(1);
    public final hl7 c = new hl7();
    public final hl7 j = new hl7(1);
    public final hl7 k = new hl7();

    public x24(dha dhaVar, fha fhaVar, oa2 oa2Var) {
        this.a = dhaVar;
        this.d = fhaVar;
        this.e = oa2Var;
        this.d = fhaVar;
        this.e = oa2Var;
        dhaVar.b(fhaVar.a.f);
        d();
    }

    public final rga a() {
        if (!this.l) {
            return null;
        }
        tga tgaVar = this.b;
        oa2 oa2Var = (oa2) tgaVar.o;
        int i2 = iya.a;
        int i3 = oa2Var.a;
        rga rgaVar = (rga) tgaVar.p;
        if (rgaVar == null) {
            rgaVar = this.d.a.k[i3];
        }
        if (rgaVar == null || !rgaVar.a) {
            return null;
        }
        return rgaVar;
    }

    public final boolean b() {
        this.f++;
        if (!this.l) {
            return false;
        }
        int i2 = this.g + 1;
        this.g = i2;
        int[] iArr = this.b.f;
        int i3 = this.f4540h;
        if (i2 != iArr[i3]) {
            return true;
        }
        this.f4540h = i3 + 1;
        this.g = 0;
        return false;
    }

    public final int c(int i2, int i3) {
        hl7 hl7Var;
        rga rgaVarA = a();
        if (rgaVarA == null) {
            return 0;
        }
        int length = rgaVarA.d;
        tga tgaVar = this.b;
        if (length != 0) {
            hl7Var = (hl7) tgaVar.q;
        } else {
            byte[] bArr = rgaVarA.e;
            int i4 = iya.a;
            int length2 = bArr.length;
            hl7 hl7Var2 = this.k;
            hl7Var2.y(bArr, length2);
            length = bArr.length;
            hl7Var = hl7Var2;
        }
        boolean z = tgaVar.j && tgaVar.k[this.f];
        boolean z2 = z || i3 != 0;
        hl7 hl7Var3 = this.j;
        hl7Var3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        hl7Var3.A(0);
        dha dhaVar = this.a;
        dhaVar.d(1, hl7Var3);
        dhaVar.d(length, hl7Var);
        if (!z2) {
            return length + 1;
        }
        hl7 hl7Var4 = this.c;
        if (!z) {
            hl7Var4.x(8);
            byte[] bArr2 = hl7Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i3 & 255);
            bArr2[4] = (byte) ((i2 >> 24) & 255);
            bArr2[5] = (byte) ((i2 >> 16) & 255);
            bArr2[6] = (byte) ((i2 >> 8) & 255);
            bArr2[7] = (byte) (i2 & 255);
            dhaVar.d(8, hl7Var4);
            return length + 9;
        }
        hl7 hl7Var5 = (hl7) tgaVar.q;
        int iV = hl7Var5.v();
        hl7Var5.B(-2);
        int i5 = (iV * 6) + 2;
        if (i3 != 0) {
            hl7Var4.x(i5);
            byte[] bArr3 = hl7Var4.a;
            hl7Var5.c(bArr3, 0, i5);
            int i6 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i3;
            bArr3[2] = (byte) ((i6 >> 8) & 255);
            bArr3[3] = (byte) (i6 & 255);
        } else {
            hl7Var4 = hl7Var5;
        }
        dhaVar.d(i5, hl7Var4);
        return length + 1 + i5;
    }

    public final void d() {
        tga tgaVar = this.b;
        tgaVar.c = 0;
        tgaVar.m = 0L;
        tgaVar.n = false;
        tgaVar.j = false;
        tgaVar.l = false;
        tgaVar.p = null;
        this.f = 0;
        this.f4540h = 0;
        this.g = 0;
        this.f4541i = 0;
        this.l = false;
    }
}
