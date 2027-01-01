package defpackage;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class eu5 implements ma0 {
    public final ImmutableList a;
    public final int b;

    public eu5(int i2, ImmutableList immutableList) {
        this.b = i2;
        this.a = immutableList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static eu5 b(int i2, hl7 hl7Var) {
        String str;
        ma0 by9Var;
        String str2;
        int i3;
        int i4 = 4;
        rv.k(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i5 = hl7Var.c;
        int i6 = 0;
        int i7 = -2;
        int i8 = 0;
        while (hl7Var.a() > 8) {
            int iF = hl7Var.f();
            int iF2 = hl7Var.b + hl7Var.f();
            hl7Var.z(iF2);
            if (iF != 1414744396) {
                ua0 ua0Var = null;
                switch (iF) {
                    case 1718776947:
                        if (i7 != 2) {
                            if (i7 == 1) {
                                int iJ = hl7Var.j();
                                if (iJ == 1) {
                                    str = MimeTypes.AUDIO_RAW;
                                } else if (iJ == 85) {
                                    str = MimeTypes.AUDIO_MPEG;
                                } else if (iJ == 255) {
                                    str = MimeTypes.AUDIO_AAC;
                                } else if (iJ != 8192) {
                                    str = iJ != 8193 ? null : MimeTypes.AUDIO_DTS;
                                } else {
                                    str = MimeTypes.AUDIO_AC3;
                                }
                                if (str != null) {
                                    int iJ2 = hl7Var.j();
                                    int iF3 = hl7Var.f();
                                    hl7Var.B(6);
                                    int iO = iya.o(hl7Var.v());
                                    int iJ3 = hl7Var.j();
                                    byte[] bArr = new byte[iJ3];
                                    hl7Var.c(bArr, i6, iJ3);
                                    nx3 nx3Var = new nx3();
                                    nx3Var.k = str;
                                    nx3Var.x = iJ2;
                                    nx3Var.y = iF3;
                                    if (MimeTypes.AUDIO_RAW.equals(str) && iO != 0) {
                                        nx3Var.z = iO;
                                    }
                                    if (MimeTypes.AUDIO_AAC.equals(str) && iJ3 > 0) {
                                        nx3Var.m = ImmutableList.of(bArr);
                                    }
                                    by9Var = new by9(new ox3(nx3Var));
                                } else {
                                    hw6.u0();
                                }
                            } else {
                                "Ignoring strf box for unsupported track type: ".concat(iya.t(i7));
                                hw6.u0();
                            }
                            by9Var = ua0Var;
                            break;
                        } else {
                            hl7Var.B(i4);
                            int iF4 = hl7Var.f();
                            int iF5 = hl7Var.f();
                            hl7Var.B(i4);
                            switch (hl7Var.f()) {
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
                                nx3 nx3Var2 = new nx3();
                                nx3Var2.p = iF4;
                                nx3Var2.q = iF5;
                                nx3Var2.k = str2;
                                by9Var = new by9(new ox3(nx3Var2));
                            } else {
                                hw6.u0();
                                by9Var = ua0Var;
                            }
                        }
                        break;
                    case 1751742049:
                        int iF6 = hl7Var.f();
                        hl7Var.B(8);
                        int iF7 = hl7Var.f();
                        int iF8 = hl7Var.f();
                        hl7Var.B(i4);
                        hl7Var.f();
                        hl7Var.B(12);
                        by9Var = new sa0(iF6, iF7, iF8);
                        break;
                    case 1752331379:
                        int iF9 = hl7Var.f();
                        hl7Var.B(12);
                        hl7Var.f();
                        int iF10 = hl7Var.f();
                        int iF11 = hl7Var.f();
                        hl7Var.B(i4);
                        int iF12 = hl7Var.f();
                        int iF13 = hl7Var.f();
                        hl7Var.B(8);
                        ua0Var = new ua0(iF9, iF10, iF11, iF12, iF13);
                        by9Var = ua0Var;
                        break;
                    case 1852994675:
                        by9Var = new fy9(hl7Var.o(hl7Var.a(), w51.c));
                        break;
                    default:
                        by9Var = ua0Var;
                        break;
                }
            } else {
                by9Var = b(hl7Var.f(), hl7Var);
            }
            if (by9Var != null) {
                if (by9Var.getType() == 1752331379) {
                    int i9 = ((ua0) by9Var).a;
                    if (i9 == 1935960438) {
                        i7 = 2;
                    } else if (i9 != 1935963489) {
                        if (i9 != 1937012852) {
                            Integer.toHexString(i9);
                            hw6.u0();
                            i3 = -1;
                        } else {
                            i3 = 3;
                        }
                        i7 = i3;
                    } else {
                        i7 = 1;
                    }
                }
                int i10 = i8 + 1;
                int iC = yu4.c(objArrCopyOf.length, i10);
                if (iC > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                }
                objArrCopyOf[i8] = by9Var;
                i8 = i10;
            }
            hl7Var.A(iF2);
            hl7Var.z(i5);
            i4 = 4;
            i6 = 0;
        }
        return new eu5(i2, ImmutableList.asImmutableList(objArrCopyOf, i8));
    }

    public final ma0 a(Class cls) {
        cva it = this.a.iterator();
        while (it.hasNext()) {
            ma0 ma0Var = (ma0) it.next();
            if (ma0Var.getClass() == cls) {
                return ma0Var;
            }
        }
        return null;
    }

    @Override // defpackage.ma0
    public final int getType() {
        return this.b;
    }
}
