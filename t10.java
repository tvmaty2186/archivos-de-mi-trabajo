package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t10 implements s10, nr0 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public Object f;

    public t10(o10 o10Var) {
        this.a = 0;
        hl7 hl7Var = o10Var.c;
        this.f = hl7Var;
        hl7Var.A(12);
        this.c = hl7Var.t() & 255;
        this.b = hl7Var.t();
    }

    @Override // defpackage.s10, defpackage.nr0
    public int a() {
        switch (this.a) {
        }
        return -1;
    }

    public void b(int i2) {
        int i3 = this.d;
        int[] iArr = (int[]) this.f;
        if (i3 == iArr.length) {
            int length = iArr.length << 1;
            if (length < 0) {
                g0.e();
                return;
            }
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i4 = this.b;
            int i5 = length2 - i4;
            System.arraycopy(iArr, i4, iArr2, 0, i5);
            System.arraycopy((int[]) this.f, 0, iArr2, i5, i4);
            this.b = 0;
            this.c = this.d - 1;
            this.f = iArr2;
            this.e = length - 1;
        }
        int i6 = (this.c + 1) & this.e;
        this.c = i6;
        ((int[]) this.f)[i6] = i2;
        this.d++;
    }

    public int c() {
        int i2 = this.d;
        if (i2 == 0) {
            gha.e();
            return 0;
        }
        int[] iArr = (int[]) this.f;
        int i3 = this.b;
        int i4 = iArr[i3];
        this.b = (i3 + 1) & this.e;
        this.d = i2 - 1;
        return i4;
    }

    @Override // defpackage.s10, defpackage.nr0
    public int getSampleCount() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.s10, defpackage.nr0
    public int readNextSampleSize() {
        switch (this.a) {
            case 0:
                hl7 hl7Var = (hl7) this.f;
                int i2 = this.c;
                if (i2 == 8) {
                    return hl7Var.q();
                }
                if (i2 == 16) {
                    return hl7Var.v();
                }
                int i3 = this.d;
                this.d = i3 + 1;
                if (i3 % 2 != 0) {
                    return this.e & 15;
                }
                int iQ = hl7Var.q();
                this.e = iQ;
                return (iQ & PsExtractor.VIDEO_STREAM_MASK) >> 4;
            default:
                gl7 gl7Var = (gl7) this.f;
                int i4 = this.c;
                if (i4 == 8) {
                    return gl7Var.t();
                }
                if (i4 == 16) {
                    return gl7Var.z();
                }
                int i5 = this.d;
                this.d = i5 + 1;
                if (i5 % 2 != 0) {
                    return this.e & 15;
                }
                int iT = gl7Var.t();
                this.e = iT;
                return (iT & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    public t10() {
        this.a = 2;
        this.b = 0;
        this.c = -1;
        this.d = 0;
        int[] iArr = new int[16];
        this.f = iArr;
        this.e = iArr.length - 1;
    }

    public t10(jo6 jo6Var) {
        this.a = 1;
        gl7 gl7Var = jo6Var.c;
        this.f = gl7Var;
        gl7Var.F(12);
        this.c = gl7Var.x() & 255;
        this.b = gl7Var.x();
    }
}
