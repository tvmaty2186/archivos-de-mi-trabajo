package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b99 implements hla {
    public final z89 a;
    public final hl7 b = new hl7(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public b99(z89 z89Var) {
        this.a = z89Var;
    }

    @Override // defpackage.hla
    public final void a(int i2, hl7 hl7Var) {
        boolean z = (i2 & 1) != 0;
        int iQ = z ? hl7Var.b + hl7Var.q() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            hl7Var.A(iQ);
            this.d = 0;
        }
        while (hl7Var.a() > 0) {
            int i3 = this.d;
            hl7 hl7Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int iQ2 = hl7Var.q();
                    hl7Var.A(hl7Var.b - 1);
                    if (iQ2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(hl7Var.a(), 3 - this.d);
                hl7Var.c(hl7Var2.a, this.d, iMin);
                int i4 = this.d + iMin;
                this.d = i4;
                if (i4 == 3) {
                    hl7Var2.A(0);
                    hl7Var2.z(3);
                    hl7Var2.B(1);
                    int iQ3 = hl7Var2.q();
                    int iQ4 = hl7Var2.q();
                    this.e = (iQ3 & 128) != 0;
                    int i5 = (((iQ3 & 15) << 8) | iQ4) + 3;
                    this.c = i5;
                    byte[] bArr = hl7Var2.a;
                    if (bArr.length < i5) {
                        hl7Var2.b(Math.min(4098, Math.max(i5, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(hl7Var.a(), this.c - this.d);
                hl7Var.c(hl7Var2.a, this.d, iMin2);
                int i6 = this.d + iMin2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        byte[] bArr2 = hl7Var2.a;
                        int i8 = -1;
                        for (int i9 = 0; i9 < i7; i9++) {
                            i8 = iya.k[((i8 >>> 24) ^ (bArr2[i9] & 255)) & 255] ^ (i8 << 8);
                        }
                        int i10 = iya.a;
                        if (i8 != 0) {
                            this.f = true;
                            return;
                        }
                        hl7Var2.z(this.c - 4);
                    } else {
                        hl7Var2.z(i7);
                    }
                    hl7Var2.A(0);
                    this.a.a(hl7Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.hla
    public final void j(tda tdaVar, gi3 gi3Var, fla flaVar) {
        this.a.j(tdaVar, gi3Var, flaVar);
        this.f = true;
    }

    @Override // defpackage.hla
    public final void seek() {
        this.f = true;
    }
}
