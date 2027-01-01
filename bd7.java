package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bd7 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public boolean d;
    public final Object e;
    public final Object f;

    public bd7(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.e = new cd7(1);
                this.f = new hl7(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
                this.b = -1;
                break;
            default:
                this.e = new cd7(0);
                this.f = new gl7(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
                this.b = -1;
                break;
        }
    }

    public final int a(int i2) {
        int i3;
        int i4;
        int i5 = this.a;
        Object obj = this.e;
        int i6 = 0;
        switch (i5) {
            case 0:
                this.c = 0;
                do {
                    int i7 = this.c;
                    int i8 = i2 + i7;
                    cd7 cd7Var = (cd7) obj;
                    if (i8 >= cd7Var.c) {
                        break;
                    }
                    int[] iArr = cd7Var.f;
                    this.c = i7 + 1;
                    i3 = iArr[i8];
                    i6 += i3;
                } while (i3 == 255);
                break;
            default:
                this.c = 0;
                do {
                    int i9 = this.c;
                    int i10 = i2 + i9;
                    cd7 cd7Var2 = (cd7) obj;
                    if (i10 >= cd7Var2.c) {
                        break;
                    }
                    int[] iArr2 = cd7Var2.f;
                    this.c = i9 + 1;
                    i4 = iArr2[i10];
                    i6 += i4;
                } while (i4 == 255);
                break;
        }
        return i6;
    }

    public boolean b(di3 di3Var) {
        int i2;
        cd7 cd7Var = (cd7) this.e;
        gl7 gl7Var = (gl7) this.f;
        bxb.m(di3Var != null);
        if (this.d) {
            this.d = false;
            gl7Var.C(0);
        }
        while (!this.d) {
            if (this.b < 0) {
                if (cd7Var.c(di3Var, -1L) && cd7Var.a(di3Var, true)) {
                    int iA = cd7Var.d;
                    if ((cd7Var.a & 1) == 1 && gl7Var.c == 0) {
                        iA += a(0);
                        i2 = this.c;
                    } else {
                        i2 = 0;
                    }
                    try {
                        di3Var.skipFully(iA);
                        this.b = i2;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.b);
            int i3 = this.b + this.c;
            if (iA2 > 0) {
                gl7Var.b(gl7Var.c + iA2);
                try {
                    di3Var.readFully(gl7Var.a, gl7Var.c, iA2);
                    gl7Var.E(gl7Var.c + iA2);
                    this.d = cd7Var.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == cd7Var.c) {
                i3 = -1;
            }
            this.b = i3;
        }
        return true;
    }

    public boolean c(ei3 ei3Var) {
        int i2;
        cd7 cd7Var = (cd7) this.e;
        hl7 hl7Var = (hl7) this.f;
        jna.h(ei3Var != null);
        if (this.d) {
            this.d = false;
            hl7Var.x(0);
        }
        while (!this.d) {
            if (this.b < 0) {
                if (cd7Var.d(ei3Var, -1L) && cd7Var.b(ei3Var, true)) {
                    int iA = cd7Var.d;
                    if ((cd7Var.a & 1) == 1 && hl7Var.c == 0) {
                        iA += a(0);
                        i2 = this.c;
                    } else {
                        i2 = 0;
                    }
                    try {
                        ei3Var.skipFully(iA);
                        this.b = i2;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.b);
            int i3 = this.b + this.c;
            if (iA2 > 0) {
                hl7Var.b(hl7Var.c + iA2);
                try {
                    ei3Var.readFully(hl7Var.a, hl7Var.c, iA2);
                    hl7Var.z(hl7Var.c + iA2);
                    this.d = cd7Var.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == cd7Var.c) {
                i3 = -1;
            }
            this.b = i3;
        }
        return true;
    }
}
