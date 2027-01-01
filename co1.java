package defpackage;

import androidx.constraintlayout.widget.c;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class co1 {
    public int[] a;
    public int[] b;
    public int c;
    public int[] d;
    public float[] e;
    public int f;
    public int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f466i;
    public int[] j;
    public boolean[] k;
    public int l;

    public final void a(float f, int i2) {
        int i3 = this.f;
        int[] iArr = this.d;
        if (i3 >= iArr.length) {
            this.d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.e;
            this.e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.d;
        int i4 = this.f;
        iArr2[i4] = i2;
        float[] fArr2 = this.e;
        this.f = i4 + 1;
        fArr2[i4] = f;
    }

    public final void b(int i2, int i3) {
        int i4 = this.c;
        int[] iArr = this.a;
        if (i4 >= iArr.length) {
            this.a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.b;
            this.b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.a;
        int i5 = this.c;
        iArr3[i5] = i2;
        int[] iArr4 = this.b;
        this.c = i5 + 1;
        iArr4[i5] = i3;
    }

    public final void c(int i2, String str) {
        int i3 = this.f466i;
        int[] iArr = this.g;
        if (i3 >= iArr.length) {
            this.g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f465h;
            this.f465h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.g;
        int i4 = this.f466i;
        iArr2[i4] = i2;
        String[] strArr2 = this.f465h;
        this.f466i = i4 + 1;
        strArr2[i4] = str;
    }

    public final void d(int i2, boolean z) {
        int i3 = this.l;
        int[] iArr = this.j;
        if (i3 >= iArr.length) {
            this.j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.k;
            this.k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.j;
        int i4 = this.l;
        iArr2[i4] = i2;
        boolean[] zArr2 = this.k;
        this.l = i4 + 1;
        zArr2[i4] = z;
    }

    public final void e(c cVar) {
        for (int i2 = 0; i2 < this.c; i2++) {
            int i3 = this.a[i2];
            int i4 = this.b[i2];
            if (i3 == 6) {
                cVar.e.D = i4;
            } else if (i3 == 7) {
                cVar.e.E = i4;
            } else if (i3 == 8) {
                cVar.e.K = i4;
            } else if (i3 == 27) {
                cVar.e.F = i4;
            } else if (i3 == 28) {
                cVar.e.H = i4;
            } else if (i3 == 41) {
                cVar.e.W = i4;
            } else if (i3 == 42) {
                cVar.e.X = i4;
            } else if (i3 == 61) {
                cVar.e.A = i4;
            } else if (i3 == 62) {
                cVar.e.B = i4;
            } else if (i3 == 72) {
                cVar.e.g0 = i4;
            } else if (i3 == 73) {
                cVar.e.h0 = i4;
            } else if (i3 == 88) {
                cVar.d.l = i4;
            } else if (i3 == 89) {
                cVar.d.m = i4;
            } else if (i3 == 2) {
                cVar.e.J = i4;
            } else if (i3 == 31) {
                cVar.e.L = i4;
            } else if (i3 == 34) {
                cVar.e.I = i4;
            } else if (i3 == 38) {
                cVar.a = i4;
            } else if (i3 == 64) {
                cVar.d.b = i4;
            } else if (i3 == 66) {
                cVar.d.f = i4;
            } else if (i3 == 76) {
                cVar.d.e = i4;
            } else if (i3 == 78) {
                cVar.c.c = i4;
            } else if (i3 == 97) {
                cVar.e.p0 = i4;
            } else if (i3 == 93) {
                cVar.e.M = i4;
            } else if (i3 != 94) {
                switch (i3) {
                    case 11:
                        cVar.e.Q = i4;
                        break;
                    case 12:
                        cVar.e.R = i4;
                        break;
                    case 13:
                        cVar.e.N = i4;
                        break;
                    case 14:
                        cVar.e.P = i4;
                        break;
                    case 15:
                        cVar.e.S = i4;
                        break;
                    case 16:
                        cVar.e.O = i4;
                        break;
                    case 17:
                        cVar.e.e = i4;
                        break;
                    case 18:
                        cVar.e.f = i4;
                        break;
                    default:
                        switch (i3) {
                            case 21:
                                cVar.e.d = i4;
                                break;
                            case 22:
                                cVar.c.b = i4;
                                break;
                            case 23:
                                cVar.e.c = i4;
                                break;
                            case 24:
                                cVar.e.G = i4;
                                break;
                            default:
                                switch (i3) {
                                    case 54:
                                        cVar.e.Y = i4;
                                        break;
                                    case 55:
                                        cVar.e.Z = i4;
                                        break;
                                    case 56:
                                        cVar.e.a0 = i4;
                                        break;
                                    case 57:
                                        cVar.e.b0 = i4;
                                        break;
                                    case 58:
                                        cVar.e.c0 = i4;
                                        break;
                                    case 59:
                                        cVar.e.d0 = i4;
                                        break;
                                    default:
                                        switch (i3) {
                                            case 82:
                                                cVar.d.c = i4;
                                                break;
                                            case 83:
                                                cVar.f.f2874i = i4;
                                                break;
                                            case 84:
                                                cVar.d.j = i4;
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                cVar.e.T = i4;
            }
        }
        for (int i5 = 0; i5 < this.f; i5++) {
            int i6 = this.d[i5];
            float f = this.e[i5];
            if (i6 == 19) {
                cVar.e.g = f;
            } else if (i6 == 20) {
                cVar.e.x = f;
            } else if (i6 == 37) {
                cVar.e.y = f;
            } else if (i6 == 60) {
                cVar.f.b = f;
            } else if (i6 == 63) {
                cVar.e.C = f;
            } else if (i6 == 79) {
                cVar.d.g = f;
            } else if (i6 == 85) {
                cVar.d.f2702i = f;
            } else if (i6 == 39) {
                cVar.e.V = f;
            } else if (i6 != 40) {
                switch (i6) {
                    case 43:
                        cVar.c.d = f;
                        break;
                    case 44:
                        go1 go1Var = cVar.f;
                        go1Var.n = f;
                        go1Var.m = true;
                        break;
                    case 45:
                        cVar.f.c = f;
                        break;
                    case 46:
                        cVar.f.d = f;
                        break;
                    case 47:
                        cVar.f.e = f;
                        break;
                    case 48:
                        cVar.f.f = f;
                        break;
                    case 49:
                        cVar.f.g = f;
                        break;
                    case 50:
                        cVar.f.f2873h = f;
                        break;
                    case 51:
                        cVar.f.j = f;
                        break;
                    case 52:
                        cVar.f.k = f;
                        break;
                    case 53:
                        cVar.f.l = f;
                        break;
                    default:
                        switch (i6) {
                            case 67:
                                cVar.d.f2701h = f;
                                break;
                            case 68:
                                cVar.c.e = f;
                                break;
                            case 69:
                                cVar.e.e0 = f;
                                break;
                            case 70:
                                cVar.e.f0 = f;
                                break;
                        }
                        break;
                }
            } else {
                cVar.e.U = f;
            }
        }
        for (int i7 = 0; i7 < this.f466i; i7++) {
            int i8 = this.g[i7];
            String str = this.f465h[i7];
            if (i8 == 5) {
                cVar.e.z = str;
            } else if (i8 == 65) {
                cVar.d.d = str;
            } else if (i8 == 74) {
                do1 do1Var = cVar.e;
                do1Var.k0 = str;
                do1Var.j0 = null;
            } else if (i8 == 77) {
                cVar.e.l0 = str;
            } else if (i8 == 90) {
                cVar.d.k = str;
            }
        }
        for (int i9 = 0; i9 < this.l; i9++) {
            int i10 = this.j[i9];
            boolean z = this.k[i9];
            if (i10 == 44) {
                cVar.f.m = z;
            } else if (i10 == 75) {
                cVar.e.o0 = z;
            } else if (i10 == 80) {
                cVar.e.m0 = z;
            } else if (i10 == 81) {
                cVar.e.n0 = z;
            }
        }
    }
}
