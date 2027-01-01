package defpackage;

import io.bidmachine.media3.common.ParserException;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cd7 {
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public final int[] f;
    public final Object g;

    public cd7(int i2) {
        switch (i2) {
            case 1:
                this.f = new int[255];
                this.g = new hl7(255);
                break;
            default:
                this.f = new int[255];
                this.g = new gl7(255);
                break;
        }
    }

    public boolean a(di3 di3Var, boolean z) throws ParserException, EOFException {
        boolean zPeekFully;
        boolean zPeekFully2;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        gl7 gl7Var = (gl7) this.g;
        gl7Var.C(27);
        try {
            zPeekFully = di3Var.peekFully(gl7Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zPeekFully = false;
        }
        if (zPeekFully && gl7Var.v() == 1332176723) {
            if (gl7Var.t() == 0) {
                this.a = gl7Var.t();
                this.b = gl7Var.j();
                gl7Var.k();
                gl7Var.k();
                gl7Var.k();
                int iT = gl7Var.t();
                this.c = iT;
                this.d = iT + 27;
                gl7Var.C(iT);
                try {
                    zPeekFully2 = di3Var.peekFully(gl7Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    zPeekFully2 = false;
                }
                if (zPeekFully2) {
                    for (int i2 = 0; i2 < this.c; i2++) {
                        int iT2 = gl7Var.t();
                        this.f[i2] = iT2;
                        this.e += iT2;
                    }
                    return true;
                }
            } else if (!z) {
                throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
            }
        }
        return false;
    }

    public boolean b(ei3 ei3Var, boolean z) throws com.google.android.exoplayer2.ParserException, EOFException {
        boolean zPeekFully;
        boolean zPeekFully2;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        hl7 hl7Var = (hl7) this.g;
        hl7Var.x(27);
        try {
            zPeekFully = ei3Var.peekFully(hl7Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zPeekFully = false;
        }
        if (zPeekFully && hl7Var.r() == 1332176723) {
            if (hl7Var.q() == 0) {
                this.a = hl7Var.q();
                this.b = hl7Var.g();
                hl7Var.h();
                hl7Var.h();
                hl7Var.h();
                int iQ = hl7Var.q();
                this.c = iQ;
                this.d = iQ + 27;
                hl7Var.x(iQ);
                try {
                    zPeekFully2 = ei3Var.peekFully(hl7Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    zPeekFully2 = false;
                }
                if (zPeekFully2) {
                    for (int i2 = 0; i2 < this.c; i2++) {
                        int iQ2 = hl7Var.q();
                        this.f[i2] = iQ2;
                        this.e += iQ2;
                    }
                    return true;
                }
            } else if (!z) {
                throw com.google.android.exoplayer2.ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
            }
        }
        return false;
    }

    public boolean c(di3 di3Var, long j) {
        boolean zPeekFully;
        gl7 gl7Var = (gl7) this.g;
        bxb.h(di3Var.getPosition() == di3Var.getPeekPosition());
        gl7Var.C(4);
        while (true) {
            if (j != -1 && di3Var.getPosition() + 4 >= j) {
                break;
            }
            try {
                zPeekFully = di3Var.peekFully(gl7Var.a, 0, 4, true);
            } catch (EOFException unused) {
                zPeekFully = false;
            }
            if (!zPeekFully) {
                break;
            }
            gl7Var.F(0);
            if (gl7Var.v() == 1332176723) {
                di3Var.resetPeekPosition();
                return true;
            }
            di3Var.skipFully(1);
        }
        do {
            if (j != -1 && di3Var.getPosition() >= j) {
                break;
            }
        } while (di3Var.skip(1) != -1);
        return false;
    }

    public boolean d(ei3 ei3Var, long j) {
        boolean zPeekFully;
        hl7 hl7Var = (hl7) this.g;
        jna.d(ei3Var.getPosition() == ei3Var.getPeekPosition());
        hl7Var.x(4);
        while (true) {
            if (j != -1 && ei3Var.getPosition() + 4 >= j) {
                break;
            }
            try {
                zPeekFully = ei3Var.peekFully(hl7Var.a, 0, 4, true);
            } catch (EOFException unused) {
                zPeekFully = false;
            }
            if (!zPeekFully) {
                break;
            }
            hl7Var.A(0);
            if (hl7Var.r() == 1332176723) {
                ei3Var.resetPeekPosition();
                return true;
            }
            ei3Var.skipFully(1);
        }
        do {
            if (j != -1 && ei3Var.getPosition() >= j) {
                break;
            }
        } while (ei3Var.skip(1) != -1);
        return false;
    }
}
