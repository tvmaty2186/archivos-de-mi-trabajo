package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zka {
    public final byte[] a;
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public zka(int i2) {
        switch (i2) {
            case 1:
                this.a = new byte[10];
                break;
            default:
                this.a = new byte[10];
                break;
        }
    }

    public void a(cha chaVar, aha ahaVar) {
        if (this.c > 0) {
            chaVar.c(this.d, this.e, this.f, this.g, ahaVar);
            this.c = 0;
        }
    }

    public void b(dha dhaVar, bha bhaVar) {
        if (this.c > 0) {
            dhaVar.c(this.d, this.e, this.f, this.g, bhaVar);
            this.c = 0;
        }
    }

    public void c(cha chaVar, long j, int i2, int i3, int i4, aha ahaVar) {
        bxb.l("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i3 + i4);
        if (this.b) {
            int i5 = this.c;
            int i6 = i5 + 1;
            this.c = i6;
            if (i5 == 0) {
                this.d = j;
                this.e = i2;
                this.f = 0;
            }
            this.f += i3;
            this.g = i4;
            if (i6 >= 16) {
                a(chaVar, ahaVar);
            }
        }
    }

    public void d(dha dhaVar, long j, int i2, int i3, int i4, bha bhaVar) {
        if (!(this.g <= i3 + i4)) {
            j2b.h("TrueHD chunk samples must be contiguous in the sample queue.");
            return;
        }
        if (this.b) {
            int i5 = this.c;
            int i6 = i5 + 1;
            this.c = i6;
            if (i5 == 0) {
                this.d = j;
                this.e = i2;
                this.f = 0;
            }
            this.f += i3;
            this.g = i4;
            if (i6 >= 16) {
                b(dhaVar, bhaVar);
            }
        }
    }

    public void e(di3 di3Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        int i2 = 0;
        di3Var.peekFully(bArr, 0, 10);
        di3Var.resetPeekPosition();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i2 = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i2 == 0) {
            return;
        }
        this.b = true;
    }

    public void f(ei3 ei3Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        int i2 = 0;
        ei3Var.peekFully(bArr, 0, 10);
        ei3Var.resetPeekPosition();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i2 = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i2 == 0) {
            return;
        }
        this.b = true;
    }
}
