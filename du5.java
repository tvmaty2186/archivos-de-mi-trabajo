package defpackage;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class du5 implements la0 {
    public final ImmutableList a;
    public final int b;

    public du5(int i2, ImmutableList immutableList) {
        this.b = i2;
        this.a = immutableList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static du5 b(int i2, gl7 gl7Var) {
        String str;
        la0 ay9Var;
        String str2;
        int i3 = 4;
        rv.k(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = gl7Var.c;
        int iA = -2;
        int i5 = 0;
        while (gl7Var.a() > 8) {
            int i6 = gl7Var.i();
            int i7 = gl7Var.b + gl7Var.i();
            gl7Var.E(i7);
            if (i6 != 1414744396) {
                ta0 ta0Var = null;
                switch (i6) {
                    case 1718776947:
                        if (iA != 2) {
                            if (iA == 1) {
                                int iM = gl7Var.m();
                                if (iM == 1) {
                                    str = MimeTypes.AUDIO_RAW;
                                } else if (iM == 85) {
                                    str = MimeTypes.AUDIO_MPEG;
                                } else if (iM == 255) {
                                    str = MimeTypes.AUDIO_AAC;
                                } else if (iM != 8192) {
                                    str = iM != 8193 ? null : MimeTypes.AUDIO_DTS;
                                } else {
                                    str = MimeTypes.AUDIO_AC3;
                                }
                                if (str != null) {
                                    int iM2 = gl7Var.m();
                                    int i8 = gl7Var.i();
                                    gl7Var.G(6);
                                    int iA2 = jya.A(gl7Var.m());
                                    int iM3 = gl7Var.a() > 0 ? gl7Var.m() : 0;
                                    mx3 mx3Var = new mx3();
                                    mx3Var.m = rk6.p(str);
                                    mx3Var.C = iM2;
                                    mx3Var.D = i8;
                                    if (str.equals(MimeTypes.AUDIO_RAW) && iA2 != 0) {
                                        mx3Var.E = iA2;
                                    }
                                    if (str.equals(MimeTypes.AUDIO_AAC) && iM3 > 0) {
                                        byte[] bArr = new byte[iM3];
                                        gl7Var.e(bArr, 0, iM3);
                                        mx3Var.p = ImmutableList.of(bArr);
                                    }
                                    ay9Var = new ay9(new b(mx3Var));
                                } else {
                                    ij6.t(iM, "Ignoring track with unsupported format tag ");
                                }
                            } else {
                                te6.J0("Ignoring strf box for unsupported track type: ".concat(jya.E(iA)));
                            }
                            ay9Var = ta0Var;
                            break;
                        } else {
                            gl7Var.G(i3);
                            int i9 = gl7Var.i();
                            int i10 = gl7Var.i();
                            gl7Var.G(i3);
                            int i11 = gl7Var.i();
                            switch (i11) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = MimeTypes.VIDEO_MP4V;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                mx3 mx3Var2 = new mx3();
                                mx3Var2.t = i9;
                                mx3Var2.u = i10;
                                mx3Var2.m = rk6.p(str2);
                                ay9Var = new ay9(new b(mx3Var2));
                            } else {
                                ij6.t(i11, "Ignoring track with unsupported compression ");
                                ay9Var = ta0Var;
                            }
                        }
                        break;
                    case 1751742049:
                        int i12 = gl7Var.i();
                        gl7Var.G(8);
                        int i13 = gl7Var.i();
                        int i14 = gl7Var.i();
                        gl7Var.G(i3);
                        gl7Var.i();
                        gl7Var.G(12);
                        ay9Var = new ra0(i12, i13, i14);
                        break;
                    case 1752331379:
                        int i15 = gl7Var.i();
                        gl7Var.G(12);
                        gl7Var.i();
                        int i16 = gl7Var.i();
                        int i17 = gl7Var.i();
                        gl7Var.G(i3);
                        int i18 = gl7Var.i();
                        int i19 = gl7Var.i();
                        gl7Var.G(i3);
                        ta0Var = new ta0(i15, i16, i17, i18, i19, gl7Var.i());
                        ay9Var = ta0Var;
                        break;
                    case 1852994675:
                        ay9Var = new ey9(gl7Var.r(gl7Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        ay9Var = ta0Var;
                        break;
                }
            } else {
                ay9Var = b(gl7Var.i(), gl7Var);
            }
            if (ay9Var != null) {
                if (ay9Var.getType() == 1752331379) {
                    iA = ((ta0) ay9Var).a();
                }
                int i20 = i5 + 1;
                int iC = yu4.c(objArrCopyOf.length, i20);
                if (iC > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                }
                objArrCopyOf[i5] = ay9Var;
                i5 = i20;
            }
            gl7Var.F(i7);
            gl7Var.E(i4);
            i3 = 4;
        }
        return new du5(i2, ImmutableList.asImmutableList(objArrCopyOf, i5));
    }

    public final la0 a(Class cls) {
        cva it = this.a.iterator();
        while (it.hasNext()) {
            la0 la0Var = (la0) it.next();
            if (la0Var.getClass() == cls) {
                return la0Var;
            }
        }
        return null;
    }

    @Override // defpackage.la0
    public final int getType() {
        return this.b;
    }
}
