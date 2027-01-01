package defpackage;

import android.util.Pair;
import com.facebook.g0;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class or0 {
    public static final byte[] a;

    static {
        int i2 = jya.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static r10 a(int i2, gl7 gl7Var) {
        gl7Var.F(i2 + 12);
        gl7Var.G(1);
        b(gl7Var);
        gl7Var.G(2);
        int iT = gl7Var.t();
        if ((iT & 128) != 0) {
            gl7Var.G(2);
        }
        if ((iT & 64) != 0) {
            gl7Var.G(gl7Var.t());
        }
        if ((iT & 32) != 0) {
            gl7Var.G(2);
        }
        gl7Var.G(1);
        b(gl7Var);
        String strF = rk6.f(gl7Var.t());
        if (MimeTypes.AUDIO_MPEG.equals(strF) || MimeTypes.AUDIO_DTS.equals(strF) || MimeTypes.AUDIO_DTS_HD.equals(strF)) {
            return new r10(strF, null, -1L, -1L);
        }
        gl7Var.G(4);
        long jV = gl7Var.v();
        long jV2 = gl7Var.v();
        gl7Var.G(1);
        int iB = b(gl7Var);
        long j = jV2;
        byte[] bArr = new byte[iB];
        gl7Var.e(bArr, 0, iB);
        if (j <= 0) {
            j = -1;
        }
        return new r10(strF, bArr, j, jV > 0 ? jV : -1L);
    }

    public static int b(gl7 gl7Var) {
        int iT = gl7Var.t();
        int i2 = iT & 127;
        while ((iT & 128) == 128) {
            iT = gl7Var.t();
            i2 = (i2 << 7) | (iT & 127);
        }
        return i2;
    }

    public static int c(int i2) {
        return (i2 >> 24) & 255;
    }

    public static po6 d(gl7 gl7Var) {
        long jN;
        long jN2;
        gl7Var.F(8);
        if (c(gl7Var.g()) == 0) {
            jN = gl7Var.v();
            jN2 = gl7Var.v();
        } else {
            jN = gl7Var.n();
            jN2 = gl7Var.n();
        }
        return new po6(jN, jN2, gl7Var.v());
    }

    public static Pair e(gl7 gl7Var, int i2, int i3) throws ParserException {
        qga qgaVar;
        Pair pairCreate;
        int i4;
        int i5;
        int i6 = gl7Var.b;
        while (i6 - i2 < i3) {
            gl7Var.F(i6);
            int iG = gl7Var.g();
            te6.R("childAtomSize must be positive", iG > 0);
            if (gl7Var.g() == 1936289382) {
                int i7 = i6 + 8;
                int i8 = 0;
                int i9 = -1;
                Integer numValueOf = null;
                String strR = null;
                while (i7 - i6 < iG) {
                    gl7Var.F(i7);
                    int iG2 = gl7Var.g();
                    int iG3 = gl7Var.g();
                    if (iG3 == 1718775137) {
                        numValueOf = Integer.valueOf(gl7Var.g());
                    } else if (iG3 == 1935894637) {
                        gl7Var.G(4);
                        strR = gl7Var.r(4, StandardCharsets.UTF_8);
                    } else if (iG3 == 1935894633) {
                        i9 = i7;
                        i8 = iG2;
                    }
                    i7 += iG2;
                }
                byte[] bArr = null;
                if (C.CENC_TYPE_cenc.equals(strR) || C.CENC_TYPE_cbc1.equals(strR) || C.CENC_TYPE_cens.equals(strR) || C.CENC_TYPE_cbcs.equals(strR)) {
                    te6.R("frma atom is mandatory", numValueOf != null);
                    te6.R("schi atom is mandatory", i9 != -1);
                    int i10 = i9 + 8;
                    while (true) {
                        if (i10 - i9 >= i8) {
                            qgaVar = null;
                            break;
                        }
                        gl7Var.F(i10);
                        int iG4 = gl7Var.g();
                        if (gl7Var.g() == 1952804451) {
                            int iC = c(gl7Var.g());
                            gl7Var.G(1);
                            if (iC == 0) {
                                gl7Var.G(1);
                                i5 = 0;
                                i4 = 0;
                            } else {
                                int iT = gl7Var.t();
                                i4 = iT & 15;
                                i5 = (iT & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                            }
                            boolean z = gl7Var.t() == 1;
                            int iT2 = gl7Var.t();
                            byte[] bArr2 = new byte[16];
                            gl7Var.e(bArr2, 0, 16);
                            if (z && iT2 == 0) {
                                int iT3 = gl7Var.t();
                                byte[] bArr3 = new byte[iT3];
                                gl7Var.e(bArr3, 0, iT3);
                                bArr = bArr3;
                            }
                            qgaVar = new qga(z, strR, iT2, bArr2, i5, i4, bArr);
                            break;
                        }
                        i10 += iG4;
                    }
                    te6.R("tenc atom is mandatory", qgaVar != null);
                    int i11 = jya.a;
                    pairCreate = Pair.create(numValueOf, qgaVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i6 += iG;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x027a  */
    /* JADX WARN: Code duplicated, block: B:227:0x0370  */
    /* JADX WARN: Code duplicated, block: B:336:0x0615  */
    /* JADX WARN: Code duplicated, block: B:404:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:416:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:423:0x07da  */
    /* JADX WARN: Code duplicated, block: B:497:0x08de  */
    /* JADX WARN: Code duplicated, block: B:556:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:675:0x09d6 A[SYNTHETIC] */
    public static yu0 f(gl7 gl7Var, int i2, int i3, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        int i4;
        int i5;
        int i6;
        int i7;
        int iIntValue;
        int iRound;
        int i8;
        int i9;
        int i10;
        DrmInitData drmInitData2;
        String str2;
        int i11;
        boolean z2;
        int i12;
        int i13;
        String str3;
        ImmutableList immutableListOf;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z3;
        boolean z4;
        int i21;
        int iB;
        boolean zH;
        int i22;
        int i23;
        String str4;
        int i24;
        long j;
        ImmutableList immutableList;
        gl7 gl7Var2 = gl7Var;
        gl7Var2.F(12);
        int iG = gl7Var2.g();
        yu0 yu0Var = new yu0();
        yu0Var.c = new qga[iG];
        boolean z5 = false;
        yu0Var.b = 0;
        int i25 = 0;
        while (i25 < iG) {
            int i26 = gl7Var2.b;
            int iG2 = gl7Var2.g();
            String str5 = "childAtomSize must be positive";
            te6.R("childAtomSize must be positive", iG2 > 0 ? true : z5);
            int iG3 = gl7Var2.g();
            if (iG3 == 1635148593 || iG3 == 1635148595 || iG3 == 1701733238 || iG3 == 1831958048 || iG3 == 1836070006 || iG3 == 1752589105 || iG3 == 1751479857 || iG3 == 1932670515 || iG3 == 1211250227 || iG3 == 1748121139 || iG3 == 1987063864 || iG3 == 1987063865 || iG3 == 1635135537 || iG3 == 1685479798 || iG3 == 1685479729 || iG3 == 1685481573 || iG3 == 1685481521) {
                gl7Var2 = gl7Var;
                drmInitData = drmInitData;
            } else {
                if (iG3 != 1634760241) {
                    Throwable th = null;
                    if (iG3 == 1836069985 || iG3 == 1701733217 || iG3 == 1633889587 || iG3 == 1700998451 || iG3 == 1633889588 || iG3 == 1835823201 || iG3 == 1685353315 || iG3 == 1685353317 || iG3 == 1685353320 || iG3 == 1685353324 || iG3 == 1685353336 || iG3 == 1935764850 || iG3 == 1935767394 || iG3 == 1819304813 || iG3 == 1936684916 || iG3 == 1953984371 || iG3 == 778924082 || iG3 == 778924083 || iG3 == 1835557169 || iG3 == 1835560241 || iG3 == 1634492771 || iG3 == 1634492791 || iG3 == 1970037111 || iG3 == 1332770163 || iG3 == 1716281667 || iG3 == 1767992678) {
                        gl7Var2.F(i26 + 16);
                        if (z) {
                            int iZ = gl7Var2.z();
                            gl7Var2.G(6);
                            i6 = iZ;
                        } else {
                            gl7Var2.G(8);
                            i6 = 0;
                        }
                        if (i6 == 0 || i6 == 1) {
                            i7 = 4;
                            int iZ2 = gl7Var2.z();
                            gl7Var2.G(6);
                            int iU = gl7Var2.u();
                            gl7Var2.F(gl7Var2.b - 4);
                            int iG4 = gl7Var2.g();
                            if (i6 == 1) {
                                gl7Var2.G(16);
                            }
                            iIntValue = iZ2;
                            iRound = iU;
                            i8 = iG4;
                            i9 = -1;
                        } else {
                            if (i6 == 2) {
                                gl7Var2.G(16);
                                iRound = (int) Math.round(Double.longBitsToDouble(gl7Var2.n()));
                                iIntValue = gl7Var2.x();
                                gl7Var2.G(4);
                                int iX = gl7Var2.x();
                                int iX2 = gl7Var2.x();
                                boolean z6 = (iX2 & 1) != 0;
                                boolean z7 = (iX2 & 2) != 0;
                                i7 = 4;
                                if (z6) {
                                    if (iX == 32) {
                                        i24 = 4;
                                    } else {
                                        i24 = -1;
                                    }
                                } else if (iX == 8) {
                                    i24 = 3;
                                } else if (iX == 16) {
                                    i24 = z7 ? 268435456 : 2;
                                } else if (iX == 24) {
                                    i24 = z7 ? 1342177280 : 21;
                                } else if (iX == 32) {
                                    i24 = z7 ? 1610612736 : 22;
                                } else {
                                    i24 = -1;
                                }
                                gl7Var2.G(8);
                                i9 = i24;
                                i8 = 0;
                            } else {
                                i26 = i26;
                                i4 = iG2;
                                i5 = i25;
                                iG = iG;
                                z5 = false;
                            }
                            gl7Var2 = gl7Var;
                        }
                        if (iG3 == 1767992678) {
                            i10 = -1;
                            iIntValue = -1;
                        } else {
                            if (iG3 == 1935764850) {
                                i10 = 8000;
                            } else if (iG3 == 1935767394) {
                                i10 = 16000;
                            } else {
                                i10 = iRound;
                            }
                            iIntValue = 1;
                        }
                        int i27 = gl7Var2.b;
                        if (iG3 == 1701733217) {
                            Pair pairE = e(gl7Var2, i26, iG2);
                            if (pairE != null) {
                                iG3 = ((Integer) pairE.first).intValue();
                                DrmInitData drmInitDataCopyWithSchemeType = drmInitData == null ? null : drmInitData.copyWithSchemeType(((qga) pairE.second).b);
                                ((qga[]) yu0Var.c)[i25] = (qga) pairE.second;
                                drmInitData2 = drmInitDataCopyWithSchemeType;
                            } else {
                                i26 = i26;
                                drmInitData2 = drmInitData;
                            }
                            gl7Var2.F(i27);
                        } else {
                            i26 = i26;
                            drmInitData2 = drmInitData;
                        }
                        String str6 = "audio/mhm1";
                        if (iG3 == 1633889587) {
                            str2 = MimeTypes.AUDIO_AC3;
                        } else if (iG3 == 1700998451) {
                            str2 = MimeTypes.AUDIO_E_AC3;
                        } else if (iG3 == 1633889588) {
                            str2 = "audio/ac4";
                        } else if (iG3 == 1685353315) {
                            str2 = MimeTypes.AUDIO_DTS;
                        } else if (iG3 == 1685353320 || iG3 == 1685353324) {
                            str2 = MimeTypes.AUDIO_DTS_HD;
                        } else if (iG3 == 1685353317) {
                            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
                        } else if (iG3 == 1685353336) {
                            str2 = "audio/vnd.dts.uhd;profile=p2";
                        } else if (iG3 == 1935764850) {
                            str2 = MimeTypes.AUDIO_AMR_NB;
                        } else if (iG3 == 1935767394) {
                            str2 = MimeTypes.AUDIO_AMR_WB;
                        } else if (iG3 == 1936684916) {
                            str2 = MimeTypes.AUDIO_RAW;
                            i9 = 2;
                        } else if (iG3 == 1953984371) {
                            str2 = MimeTypes.AUDIO_RAW;
                            i9 = 268435456;
                        } else if (iG3 == 1819304813) {
                            if (i9 == -1) {
                                str2 = MimeTypes.AUDIO_RAW;
                                i9 = 2;
                            } else {
                                str2 = MimeTypes.AUDIO_RAW;
                            }
                        } else if (iG3 == 778924082 || iG3 == 778924083) {
                            str2 = MimeTypes.AUDIO_MPEG;
                        } else if (iG3 == 1835557169) {
                            str2 = "audio/mha1";
                        } else if (iG3 == 1835560241) {
                            str2 = "audio/mhm1";
                        } else if (iG3 == 1634492771) {
                            str2 = MimeTypes.AUDIO_ALAC;
                        } else if (iG3 == 1634492791) {
                            str2 = MimeTypes.AUDIO_ALAW;
                        } else if (iG3 == 1970037111) {
                            str2 = MimeTypes.AUDIO_MLAW;
                        } else if (iG3 == 1332770163) {
                            str2 = MimeTypes.AUDIO_OPUS;
                        } else if (iG3 == 1716281667) {
                            str2 = MimeTypes.AUDIO_FLAC;
                        } else if (iG3 == 1835823201) {
                            str2 = MimeTypes.AUDIO_TRUEHD;
                        } else {
                            str2 = iG3 == 1767992678 ? "audio/iamf" : null;
                        }
                        i5 = i25;
                        iG = iG;
                        int i28 = i10;
                        List listOf = null;
                        r10 r10VarA = null;
                        String str7 = null;
                        mr0 mr0Var = null;
                        while (i27 - i26 < iG2) {
                            gl7Var2.F(i27);
                            int iG5 = gl7Var2.g();
                            int i29 = iG2;
                            te6.R(str5, iG5 > 0);
                            int iG6 = gl7Var2.g();
                            r10VarA = r10VarA;
                            if (iG6 == 1835557187) {
                                gl7Var2.F(i27 + 8);
                                gl7Var2.G(1);
                                int iT = gl7Var2.t();
                                gl7Var2.G(1);
                                String str8 = Objects.equals(str2, str6) ? String.format("mhm1.%02X", Integer.valueOf(iT)) : String.format("mha1.%02X", Integer.valueOf(iT));
                                int iZ3 = gl7Var2.z();
                                str7 = str8;
                                byte[] bArr = new byte[iZ3];
                                str2 = str2;
                                gl7Var2.e(bArr, 0, iZ3);
                                listOf = listOf == null ? ImmutableList.of(bArr) : ImmutableList.of(bArr, (byte[]) listOf.get(0));
                            } else {
                                str2 = str2;
                                if (iG6 == 1835557200) {
                                    gl7Var2.F(i27 + 8);
                                    int iT2 = gl7Var2.t();
                                    if (iT2 > 0) {
                                        byte[] bArr2 = new byte[iT2];
                                        gl7Var2.e(bArr2, 0, iT2);
                                        listOf = listOf == null ? ImmutableList.of(bArr2) : ImmutableList.of((byte[]) listOf.get(0), bArr2);
                                    }
                                } else {
                                    if (iG6 == 1702061171) {
                                        i11 = 1702061171;
                                    } else if (z && iG6 == 2002876005) {
                                        i11 = 1702061171;
                                    } else if (iG6 == 1651798644) {
                                        gl7Var2.F(i27 + 8);
                                        gl7Var2.G(i7);
                                        listOf = listOf;
                                        i9 = i9;
                                        mr0Var = new mr0(gl7Var2.v(), gl7Var2.v());
                                        str7 = str7;
                                        str2 = str2;
                                        iG5 = iG5;
                                    } else {
                                        listOf = listOf;
                                        i9 = i9;
                                        if (iG6 == 1684103987) {
                                            gl7Var2.F(i27 + 8);
                                            String string = Integer.toString(i2);
                                            b31 b31Var = new b31(2);
                                            b31Var.o(gl7Var2);
                                            String str9 = str7;
                                            int i30 = jr0.b[b31Var.i(2)];
                                            b31Var.t(8);
                                            int i31 = jr0.d[b31Var.i(3)];
                                            int i32 = b31Var.i(1) != 0 ? i31 + 1 : i31;
                                            str6 = str6;
                                            int i33 = jr0.e[b31Var.i(5)] * 1000;
                                            b31Var.c();
                                            gl7Var2.F(b31Var.f());
                                            mx3 mx3Var = new mx3();
                                            mx3Var.a = string;
                                            mx3Var.m = rk6.p(MimeTypes.AUDIO_AC3);
                                            mx3Var.C = i32;
                                            mx3Var.D = i30;
                                            mx3Var.q = drmInitData2;
                                            mx3Var.d = str;
                                            mx3Var.f3678h = i33;
                                            mx3Var.f3679i = i33;
                                            yu0Var.d = new b(mx3Var);
                                            str7 = str9;
                                        } else {
                                            str6 = str6;
                                            String str10 = str7;
                                            if (iG6 == 1684366131) {
                                                gl7Var2.F(i27 + 8);
                                                String string2 = Integer.toString(i2);
                                                b31 b31Var2 = new b31(2);
                                                b31Var2.o(gl7Var2);
                                                int i34 = b31Var2.i(13) * 1000;
                                                b31Var2.t(3);
                                                int i35 = jr0.b[b31Var2.i(2)];
                                                b31Var2.t(10);
                                                int i36 = jr0.d[b31Var2.i(3)];
                                                if (b31Var2.i(1) != 0) {
                                                    i36++;
                                                }
                                                b31Var2.t(3);
                                                int i37 = b31Var2.i(4);
                                                b31Var2.t(1);
                                                str7 = str10;
                                                if (i37 > 0) {
                                                    b31Var2.t(6);
                                                    if (b31Var2.i(1) != 0) {
                                                        i36 += 2;
                                                    }
                                                    b31Var2.t(1);
                                                }
                                                int i38 = i36;
                                                if (b31Var2.b() > 7) {
                                                    b31Var2.t(7);
                                                    if (b31Var2.i(1) != 0) {
                                                        str4 = MimeTypes.AUDIO_E_AC3_JOC;
                                                    } else {
                                                        str4 = MimeTypes.AUDIO_E_AC3;
                                                    }
                                                } else {
                                                    str4 = MimeTypes.AUDIO_E_AC3;
                                                }
                                                b31Var2.c();
                                                gl7Var2.F(b31Var2.f());
                                                mx3 mx3Var2 = new mx3();
                                                mx3Var2.a = string2;
                                                mx3Var2.m = rk6.p(str4);
                                                mx3Var2.C = i38;
                                                mx3Var2.D = i35;
                                                mx3Var2.q = drmInitData2;
                                                mx3Var2.d = str;
                                                mx3Var2.f3679i = i34;
                                                yu0Var.d = new b(mx3Var2);
                                            } else {
                                                str5 = str5;
                                                str7 = str10;
                                                if (iG6 == 1684103988) {
                                                    gl7Var2.F(i27 + 8);
                                                    String string3 = Integer.toString(i2);
                                                    b31 b31Var3 = new b31(2);
                                                    b31Var3.o(gl7Var2);
                                                    int iB2 = b31Var3.b();
                                                    int i39 = b31Var3.i(3);
                                                    if (i39 > 1) {
                                                        throw ParserException.createForUnsupportedContainerFeature("Unsupported AC-4 DSI version: " + i39);
                                                    }
                                                    int i40 = b31Var3.i(7);
                                                    int i41 = b31Var3.h() ? 48000 : 44100;
                                                    b31Var3.t(4);
                                                    int i42 = b31Var3.i(9);
                                                    if (i40 > 1) {
                                                        if (i39 == 0) {
                                                            throw ParserException.createForUnsupportedContainerFeature("Invalid AC-4 DSI version: " + i39);
                                                        }
                                                        if (b31Var3.h()) {
                                                            b31Var3.t(16);
                                                            if (b31Var3.h()) {
                                                                b31Var3.t(128);
                                                            }
                                                        }
                                                    }
                                                    if (i39 == 1) {
                                                        if (b31Var3.b() < 66) {
                                                            throw ParserException.createForUnsupportedContainerFeature("Invalid AC-4 DSI bitrate.");
                                                        }
                                                        b31Var3.t(66);
                                                        b31Var3.c();
                                                    }
                                                    m3 m3Var = new m3();
                                                    m3Var.d = true;
                                                    m3Var.a = -1;
                                                    m3Var.b = -1;
                                                    m3Var.e = true;
                                                    m3Var.c = 2;
                                                    m3Var.f = 0;
                                                    int i43 = 0;
                                                    while (true) {
                                                        if (i43 < i42) {
                                                            if (i39 == 0) {
                                                                boolean zH2 = b31Var3.h();
                                                                int i44 = b31Var3.i(5);
                                                                i27 = i27;
                                                                i19 = b31Var3.i(5);
                                                                i20 = 0;
                                                                z3 = false;
                                                                z4 = zH2;
                                                                i21 = i44;
                                                                iB = 0;
                                                            } else {
                                                                int i45 = i42;
                                                                int i46 = b31Var3.i(8);
                                                                i27 = i27;
                                                                i20 = b31Var3.i(8);
                                                                if (i20 == 255) {
                                                                    i20 = b31Var3.i(16) + i20;
                                                                }
                                                                if (i46 > 2) {
                                                                    b31Var3.t(i20 * 8);
                                                                    i43++;
                                                                    i42 = i45;
                                                                    i27 = i27;
                                                                } else {
                                                                    iB = (iB2 - b31Var3.b()) / 8;
                                                                    int i47 = b31Var3.i(5);
                                                                    z3 = i47 == 31;
                                                                    i21 = i47;
                                                                    i19 = i46;
                                                                    z4 = false;
                                                                }
                                                            }
                                                            i14 = i28;
                                                            if (z4 || z3 || i21 != 6) {
                                                                m3Var.f = b31Var3.i(3);
                                                                if (b31Var3.h()) {
                                                                    b31Var3.t(5);
                                                                }
                                                                b31Var3.t(2);
                                                                if (i39 == 1 && (i19 == 1 || i19 == 2)) {
                                                                    b31Var3.t(2);
                                                                }
                                                                b31Var3.t(5);
                                                                b31Var3.t(10);
                                                                if (i39 == 1) {
                                                                    if (i19 > 0) {
                                                                        m3Var.d = b31Var3.h();
                                                                    }
                                                                    if (m3Var.d) {
                                                                        if (i19 != 1) {
                                                                            i22 = 2;
                                                                            if (i19 == 2) {
                                                                                i23 = b31Var3.i(5);
                                                                                if (i23 >= 0 && i23 <= 15) {
                                                                                    m3Var.a = i23;
                                                                                }
                                                                                if (i23 >= 11 || i23 > 14) {
                                                                                    i22 = 2;
                                                                                } else {
                                                                                    m3Var.e = b31Var3.h();
                                                                                    i22 = 2;
                                                                                    m3Var.c = b31Var3.i(2);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            i23 = b31Var3.i(5);
                                                                            if (i23 >= 0) {
                                                                                m3Var.a = i23;
                                                                            }
                                                                            if (i23 >= 11) {
                                                                                i22 = 2;
                                                                            } else {
                                                                                i22 = 2;
                                                                            }
                                                                        }
                                                                        b31Var3.t(24);
                                                                    } else {
                                                                        i22 = 2;
                                                                    }
                                                                    if (i19 == 1 || i19 == i22) {
                                                                        if (b31Var3.h() && b31Var3.h()) {
                                                                            b31Var3.t(i22);
                                                                        }
                                                                        if (b31Var3.h()) {
                                                                            b31Var3.s();
                                                                            int i48 = 8;
                                                                            int i49 = b31Var3.i(8);
                                                                            int i50 = 0;
                                                                            while (i50 < i49) {
                                                                                b31Var3.t(i48);
                                                                                i50++;
                                                                                i48 = 8;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (!z4 && !z3) {
                                                                    b31Var3.s();
                                                                    if (i21 == 0 || i21 == 1 || i21 == 2) {
                                                                        if (i19 == 0) {
                                                                            for (int i51 = 0; i51 < 2; i51++) {
                                                                                ju1.L(b31Var3, m3Var);
                                                                            }
                                                                        } else {
                                                                            for (int i52 = 0; i52 < 2; i52++) {
                                                                                ju1.M(b31Var3, m3Var);
                                                                            }
                                                                        }
                                                                    } else if (i21 == 3 || i21 == 4) {
                                                                        if (i19 == 0) {
                                                                            for (int i53 = 0; i53 < 3; i53++) {
                                                                                ju1.L(b31Var3, m3Var);
                                                                            }
                                                                        } else {
                                                                            for (int i54 = 0; i54 < 3; i54++) {
                                                                                ju1.M(b31Var3, m3Var);
                                                                            }
                                                                        }
                                                                    } else if (i21 != 5) {
                                                                        int i55 = b31Var3.i(7);
                                                                        for (int i56 = 0; i56 < i55; i56++) {
                                                                            b31Var3.t(8);
                                                                        }
                                                                    } else if (i19 == 0) {
                                                                        ju1.L(b31Var3, m3Var);
                                                                    } else {
                                                                        int i57 = b31Var3.i(3);
                                                                        for (int i58 = 0; i58 < i57 + 2; i58++) {
                                                                            ju1.M(b31Var3, m3Var);
                                                                        }
                                                                    }
                                                                } else if (i19 == 0) {
                                                                    ju1.L(b31Var3, m3Var);
                                                                } else {
                                                                    ju1.M(b31Var3, m3Var);
                                                                }
                                                                b31Var3.s();
                                                                zH = b31Var3.h();
                                                            } else {
                                                                i19 = i19;
                                                                zH = true;
                                                            }
                                                            if (zH) {
                                                                int i59 = b31Var3.i(7);
                                                                for (int i60 = 0; i60 < i59; i60++) {
                                                                    b31Var3.t(15);
                                                                }
                                                            }
                                                            if (i19 <= 0) {
                                                                i15 = 8;
                                                            } else {
                                                                if (b31Var3.h()) {
                                                                    if (b31Var3.b() < 66) {
                                                                        throw ParserException.createForUnsupportedContainerFeature("Can't parse bitrate DSI.");
                                                                    }
                                                                    b31Var3.t(66);
                                                                }
                                                                if (b31Var3.h()) {
                                                                    b31Var3.c();
                                                                    b31Var3.u(b31Var3.i(16));
                                                                    int i61 = b31Var3.i(5);
                                                                    for (int i62 = 0; i62 < i61; i62++) {
                                                                        b31Var3.t(3);
                                                                        b31Var3.t(8);
                                                                    }
                                                                    i15 = 8;
                                                                } else {
                                                                    i15 = 8;
                                                                }
                                                            }
                                                            b31Var3.c();
                                                            if (i39 == 1) {
                                                                int iB3 = ((iB2 - b31Var3.b()) / i15) - iB;
                                                                if (i20 < iB3) {
                                                                    throw ParserException.createForUnsupportedContainerFeature("pres_bytes is smaller than presentation bytes read.");
                                                                }
                                                                b31Var3.u(i20 - iB3);
                                                            }
                                                            if (m3Var.d && m3Var.a == -1) {
                                                                throw ParserException.createForUnsupportedContainerFeature("Can't determine channel mode of presentation " + i43);
                                                            }
                                                        } else {
                                                            i14 = i28;
                                                            i27 = i27;
                                                            iIntValue = iIntValue;
                                                            i15 = 8;
                                                        }
                                                        if (m3Var.d) {
                                                            int i63 = m3Var.a;
                                                            boolean z8 = m3Var.e;
                                                            int i64 = m3Var.c;
                                                            switch (i63) {
                                                                case 0:
                                                                    i18 = 11;
                                                                    i17 = 1;
                                                                    break;
                                                                case 1:
                                                                    i18 = 11;
                                                                    i17 = 2;
                                                                    break;
                                                                case 2:
                                                                    i18 = 11;
                                                                    i17 = 3;
                                                                    break;
                                                                case 3:
                                                                    i18 = 11;
                                                                    i17 = 5;
                                                                    break;
                                                                case 4:
                                                                    i18 = 11;
                                                                    i17 = 6;
                                                                    break;
                                                                case 5:
                                                                case 7:
                                                                case 9:
                                                                    i18 = 11;
                                                                    i17 = 7;
                                                                    break;
                                                                case 6:
                                                                case 8:
                                                                case 10:
                                                                    i17 = i15;
                                                                    i18 = 11;
                                                                    break;
                                                                case 11:
                                                                    i18 = 11;
                                                                    i17 = 11;
                                                                    break;
                                                                case 12:
                                                                    i18 = 11;
                                                                    i17 = 12;
                                                                    break;
                                                                case 13:
                                                                    i18 = 11;
                                                                    i17 = 13;
                                                                    break;
                                                                case 14:
                                                                    i18 = 11;
                                                                    i17 = 14;
                                                                    break;
                                                                case 15:
                                                                    i18 = 11;
                                                                    i17 = 24;
                                                                    break;
                                                                default:
                                                                    i18 = 11;
                                                                    i17 = -1;
                                                                    break;
                                                            }
                                                            if (i63 == i18 || i63 == 12 || i63 == 13 || i63 == 14) {
                                                                if (!z8) {
                                                                    i17 -= 2;
                                                                }
                                                                if (i64 == 0) {
                                                                    i17 -= 4;
                                                                } else if (i64 == 1) {
                                                                    i17 -= 2;
                                                                }
                                                            }
                                                        } else {
                                                            i16 = m3Var.b + 1;
                                                            if (m3Var.f == 4) {
                                                                i17 = i16 == 17 ? 21 : i16;
                                                            }
                                                            if (i16 > 0) {
                                                                throw ParserException.createForUnsupportedContainerFeature("Can't determine channel count of presentation.");
                                                            }
                                                            mx3 mx3Var3 = new mx3();
                                                            mx3Var3.a = string3;
                                                            mx3Var3.m = rk6.p("audio/ac4");
                                                            mx3Var3.C = i16;
                                                            mx3Var3.D = i41;
                                                            mx3Var3.q = drmInitData2;
                                                            mx3Var3.d = str;
                                                            yu0Var.d = new b(mx3Var3);
                                                            i28 = i14;
                                                            iIntValue = iIntValue;
                                                            i28 = i28;
                                                            str5 = str5;
                                                            iG5 = iG5;
                                                            i27 = i27;
                                                        }
                                                        i16 = i17;
                                                        if (i16 > 0) {
                                                            throw ParserException.createForUnsupportedContainerFeature("Can't determine channel count of presentation.");
                                                        }
                                                        mx3 mx3Var4 = new mx3();
                                                        mx3Var4.a = string3;
                                                        mx3Var4.m = rk6.p("audio/ac4");
                                                        mx3Var4.C = i16;
                                                        mx3Var4.D = i41;
                                                        mx3Var4.q = drmInitData2;
                                                        mx3Var4.d = str;
                                                        yu0Var.d = new b(mx3Var4);
                                                        i28 = i14;
                                                        iIntValue = iIntValue;
                                                        i28 = i28;
                                                        str5 = str5;
                                                        iG5 = iG5;
                                                        i27 = i27;
                                                    }
                                                } else {
                                                    int i65 = i28;
                                                    iG5 = iG5;
                                                    i27 = i27;
                                                    int i66 = iIntValue;
                                                    if (iG6 != 1684892784) {
                                                        if (iG6 == 1684305011 || iG6 == 1969517683) {
                                                            mx3 mx3Var5 = new mx3();
                                                            mx3Var5.a = Integer.toString(i2);
                                                            mx3Var5.m = rk6.p(str2);
                                                            iIntValue = i66;
                                                            mx3Var5.C = iIntValue;
                                                            i28 = i65;
                                                            mx3Var5.D = i28;
                                                            mx3Var5.q = drmInitData2;
                                                            mx3Var5.d = str;
                                                            yu0Var.d = new b(mx3Var5);
                                                        } else if (iG6 == 1682927731) {
                                                            int i67 = iG5 - 8;
                                                            byte[] bArr3 = a;
                                                            byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i67);
                                                            gl7Var2.F(i27 + 8);
                                                            gl7Var2.e(bArrCopyOf, bArr3.length, i67);
                                                            i8 = i8;
                                                            listOf = hw6.N(bArrCopyOf);
                                                            i28 = i65;
                                                            iIntValue = i66;
                                                        } else {
                                                            if (iG6 == 1684425825) {
                                                                byte[] bArr4 = new byte[iG5 - 8];
                                                                bArr4[0] = 102;
                                                                bArr4[1] = 76;
                                                                bArr4[2] = 97;
                                                                bArr4[3] = 67;
                                                                gl7Var2.F(i27 + 12);
                                                                gl7Var2.e(bArr4, 4, iG5 - 12);
                                                                immutableListOf = ImmutableList.of(bArr4);
                                                            } else {
                                                                if (iG6 == 1634492771) {
                                                                    int i68 = iG5 - 12;
                                                                    byte[] bArr5 = new byte[i68];
                                                                    gl7Var2.F(i27 + 12);
                                                                    gl7Var2.e(bArr5, 0, i68);
                                                                    byte[] bArr6 = wb1.a;
                                                                    gl7 gl7Var3 = new gl7(bArr5);
                                                                    gl7Var3.F(9);
                                                                    int iT3 = gl7Var3.t();
                                                                    gl7Var3.F(20);
                                                                    Pair pairCreate = Pair.create(Integer.valueOf(gl7Var3.x()), Integer.valueOf(iT3));
                                                                    int iIntValue2 = ((Integer) pairCreate.first).intValue();
                                                                    iIntValue = ((Integer) pairCreate.second).intValue();
                                                                    i28 = iIntValue2;
                                                                    listOf = ImmutableList.of(bArr5);
                                                                } else if (iG6 == 1767990114) {
                                                                    gl7Var2.F(i27 + 9);
                                                                    long j2 = 0;
                                                                    int i69 = 0;
                                                                    for (int i70 = 9; i69 < i70; i70 = 9) {
                                                                        if (gl7Var2.b == gl7Var2.c) {
                                                                            j2b.h("Attempting to read a byte over the limit.");
                                                                            return null;
                                                                        }
                                                                        long jT = gl7Var2.t();
                                                                        j2 |= (jT & 127) << (i69 * 7);
                                                                        if ((jT & 128) == 0) {
                                                                            break;
                                                                        }
                                                                        i69++;
                                                                    }
                                                                    int iB4 = a.b(j2);
                                                                    byte[] bArr7 = new byte[iB4];
                                                                    gl7Var2.e(bArr7, 0, iB4);
                                                                    immutableListOf = ImmutableList.of(bArr7);
                                                                } else {
                                                                    i28 = i65;
                                                                    iIntValue = i66;
                                                                }
                                                                str5 = str5;
                                                                iG5 = iG5;
                                                                i27 = i27;
                                                            }
                                                            i8 = i8;
                                                            listOf = immutableListOf;
                                                            str5 = str5;
                                                            iG5 = iG5;
                                                            i27 = i27;
                                                            i28 = i65;
                                                            iIntValue = i66;
                                                        }
                                                        i28 = i28;
                                                        str5 = str5;
                                                        iG5 = iG5;
                                                        i27 = i27;
                                                    } else {
                                                        if (i8 <= 0) {
                                                            throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + i8, th);
                                                        }
                                                        i28 = i8;
                                                        i8 = i28;
                                                        iIntValue = 2;
                                                    }
                                                }
                                            }
                                        }
                                        i27 = i27;
                                        i28 = i28;
                                        str5 = str5;
                                        iG5 = iG5;
                                        i27 = i27;
                                    }
                                    if (iG6 != i11) {
                                        int i71 = gl7Var2.b;
                                        if (i71 >= i27) {
                                            i27 = i27;
                                            z2 = true;
                                        } else {
                                            i27 = i27;
                                            z2 = false;
                                        }
                                        te6.R(null, z2);
                                        i12 = i71;
                                        while (true) {
                                            iG5 = iG5;
                                            if (i12 - i27 >= iG5) {
                                                str5 = str5;
                                                i12 = -1;
                                                break;
                                            }
                                            gl7Var2.F(i12);
                                            int iG7 = gl7Var2.g();
                                            str5 = str5;
                                            te6.R(str5, iG7 > 0);
                                            if (gl7Var2.g() == 1702061171) {
                                                break;
                                            }
                                            i12 += iG7;
                                            str5 = str5;
                                            iG5 = iG5;
                                        }
                                    } else {
                                        str5 = str5;
                                        iG5 = iG5;
                                        i12 = i27;
                                        i27 = i12;
                                    }
                                    if (i12 != -1) {
                                        r10VarA = a(i12, gl7Var2);
                                        str2 = r10VarA.a;
                                        byte[] bArr8 = r10VarA.b;
                                        if (bArr8 == null) {
                                            i8 = i8;
                                        } else if (MimeTypes.AUDIO_VORBIS.equals(str2)) {
                                            gl7 gl7Var4 = new gl7(bArr8);
                                            gl7Var4.G(1);
                                            int i72 = 0;
                                            while (gl7Var4.a() > 0 && (gl7Var4.a[gl7Var4.b] & 255) == 255) {
                                                i72 += 255;
                                                gl7Var4.G(1);
                                            }
                                            int iT4 = gl7Var4.t() + i72;
                                            int i73 = 0;
                                            while (true) {
                                                if (gl7Var4.a() <= 0) {
                                                    i8 = i8;
                                                    break;
                                                }
                                                i8 = i8;
                                                if ((gl7Var4.a[gl7Var4.b] & 255) != 255) {
                                                    break;
                                                }
                                                i73 += 255;
                                                gl7Var4.G(1);
                                                i8 = i8;
                                            }
                                            int iT5 = gl7Var4.t() + i73;
                                            byte[] bArr9 = new byte[iT4];
                                            int i74 = gl7Var4.b;
                                            System.arraycopy(bArr8, i74, bArr9, 0, iT4);
                                            int i75 = i74 + iT4 + iT5;
                                            int length = bArr8.length - i75;
                                            byte[] bArr10 = new byte[length];
                                            System.arraycopy(bArr8, i75, bArr10, 0, length);
                                            listOf = ImmutableList.of(bArr9, bArr10);
                                        } else {
                                            i8 = i8;
                                            if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                                x xVarE0 = hya.e0(new b31(bArr8, bArr8.length, 2, (byte) 0), false);
                                                i13 = xVarE0.a;
                                                iIntValue = xVarE0.b;
                                                str3 = xVarE0.c;
                                            } else {
                                                i13 = i28;
                                                str3 = str7;
                                            }
                                            str7 = str3;
                                            r10VarA = r10VarA;
                                            listOf = ImmutableList.of(bArr8);
                                            str2 = str2;
                                            iIntValue = iIntValue;
                                            i28 = i13;
                                        }
                                        i28 = i28;
                                    } else {
                                        i8 = i8;
                                        i28 = i28;
                                        iIntValue = iIntValue;
                                        r10VarA = r10VarA;
                                        str2 = str2;
                                    }
                                    iIntValue = iIntValue;
                                }
                                i27 += iG5;
                                gl7Var2 = gl7Var;
                                str5 = str5;
                                i8 = i8;
                                iG2 = i29;
                                listOf = listOf;
                                i9 = i9;
                                str6 = str6;
                                str7 = str7;
                                th = null;
                                i7 = 4;
                            }
                            listOf = listOf;
                            i9 = i9;
                            str7 = str7;
                            str2 = str2;
                            iG5 = iG5;
                            i27 += iG5;
                            gl7Var2 = gl7Var;
                            str5 = str5;
                            i8 = i8;
                            iG2 = i29;
                            listOf = listOf;
                            i9 = i9;
                            str6 = str6;
                            str7 = str7;
                            th = null;
                            i7 = 4;
                        }
                        i4 = iG2;
                        String str11 = str2;
                        int i76 = i28;
                        List list = listOf;
                        int i77 = i9;
                        r10 r10Var = r10VarA;
                        String str12 = str7;
                        z5 = false;
                        if (((b) yu0Var.d) == null && str11 != null) {
                            mx3 mx3Var6 = new mx3();
                            mx3Var6.a = Integer.toString(i2);
                            mx3Var6.m = rk6.p(str11);
                            mx3Var6.j = str12;
                            mx3Var6.C = iIntValue;
                            mx3Var6.D = i76;
                            mx3Var6.E = i77;
                            mx3Var6.p = list;
                            mx3Var6.q = drmInitData2;
                            mx3Var6.d = str;
                            if (r10Var != null) {
                                mx3Var6.f3678h = a.e(r10Var.c);
                                mx3Var6.f3679i = a.e(r10Var.d);
                            } else if (mr0Var != null) {
                                mr0 mr0Var2 = mr0Var;
                                mx3Var6.f3678h = a.e(mr0Var2.a);
                                mx3Var6.f3679i = a.e(mr0Var2.b);
                            }
                            yu0Var.d = new b(mx3Var6);
                        }
                        gl7Var2 = gl7Var;
                    } else {
                        if (iG3 == 1414810956 || iG3 == 1954034535 || iG3 == 2004251764 || iG3 == 1937010800 || iG3 == 1664495672) {
                            gl7Var2.F(i26 + 16);
                            String str13 = MimeTypes.APPLICATION_TTML;
                            if (iG3 == 1414810956) {
                                immutableList = null;
                                j = Long.MAX_VALUE;
                            } else if (iG3 == 1954034535) {
                                int i78 = iG2 - 16;
                                byte[] bArr11 = new byte[i78];
                                gl7Var2.e(bArr11, 0, i78);
                                ImmutableList immutableListOf2 = ImmutableList.of(bArr11);
                                str13 = MimeTypes.APPLICATION_TX3G;
                                immutableList = immutableListOf2;
                                j = Long.MAX_VALUE;
                            } else {
                                if (iG3 == 2004251764) {
                                    str13 = MimeTypes.APPLICATION_MP4VTT;
                                } else if (iG3 == 1937010800) {
                                    j = 0;
                                    immutableList = null;
                                } else {
                                    if (iG3 != 1664495672) {
                                        g0.e();
                                        return null;
                                    }
                                    yu0Var.b = 1;
                                    str13 = MimeTypes.APPLICATION_MP4CEA608;
                                }
                                immutableList = null;
                                j = Long.MAX_VALUE;
                            }
                            mx3 mx3Var7 = new mx3();
                            mx3Var7.a = Integer.toString(i2);
                            mx3Var7.m = rk6.p(str13);
                            mx3Var7.d = str;
                            mx3Var7.r = j;
                            mx3Var7.p = immutableList;
                            yu0Var.d = new b(mx3Var7);
                        } else if (iG3 == 1835365492) {
                            gl7Var2.F(i26 + 16);
                            if (iG3 == 1835365492) {
                                gl7Var2.o();
                                String strO = gl7Var2.o();
                                if (strO != null) {
                                    mx3 mx3Var8 = new mx3();
                                    mx3Var8.a = Integer.toString(i2);
                                    mx3Var8.m = rk6.p(strO);
                                    yu0Var.d = new b(mx3Var8);
                                }
                            }
                        } else if (iG3 == 1667329389) {
                            mx3 mx3Var9 = new mx3();
                            mx3Var9.a = Integer.toString(i2);
                            mx3Var9.m = rk6.p(MimeTypes.APPLICATION_CAMERA_MOTION);
                            yu0Var.d = new b(mx3Var9);
                        }
                        i26 = i26;
                        i4 = iG2;
                        i5 = i25;
                        iG = iG;
                        z5 = false;
                    }
                }
                gl7Var2.F(i26 + i4);
                i25 = i5 + 1;
                iG = iG;
            }
            h(gl7Var2, iG3, i26, iG2, i2, str, i3, drmInitData, yu0Var, i25);
            i26 = i26;
            i4 = iG2;
            i5 = i25;
            gl7Var2.F(i26 + i4);
            i25 = i5 + 1;
            iG = iG;
        }
        return yu0Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cd A[EDGE_INSN: B:101:0x01cd->B:104:0x01e6 BREAK  A[LOOP:17: B:91:0x01a8->B:102:0x01db]] */
    /* JADX WARN: Code duplicated, block: B:102:0x01db A[LOOP:17: B:91:0x01a8->B:102:0x01db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x020a  */
    /* JADX WARN: Code duplicated, block: B:116:0x022b  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:145:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:146:0x02d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:149:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:152:0x0302  */
    /* JADX WARN: Code duplicated, block: B:204:0x0461  */
    /* JADX WARN: Code duplicated, block: B:225:0x0533  */
    /* JADX WARN: Code duplicated, block: B:227:0x0537  */
    /* JADX WARN: Code duplicated, block: B:229:0x053d A[LOOP:13: B:226:0x0535->B:229:0x053d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:234:0x0570 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x0572 A[ADDED_TO_REGION, LOOP:14: B:235:0x0572->B:237:0x0576, LOOP_START, PHI: r3 r13 r17
      0x0572: PHI (r3v8 int) = (r3v3 int), (r3v10 int) binds: [B:234:0x0570, B:237:0x0576] A[DONT_GENERATE, DONT_INLINE]
      0x0572: PHI (r13v24 int) = (r13v20 int), (r13v25 int) binds: [B:234:0x0570, B:237:0x0576] A[DONT_GENERATE, DONT_INLINE]
      0x0572: PHI (r17v11 int) = (r17v6 int), (r17v12 int) binds: [B:234:0x0570, B:237:0x0576] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:236:0x0574 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x0593  */
    /* JADX WARN: Code duplicated, block: B:244:0x059b  */
    /* JADX WARN: Code duplicated, block: B:245:0x059d  */
    /* JADX WARN: Code duplicated, block: B:248:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:250:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:253:0x05bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x05f0 A[DONT_INVERT, LOOP:15: B:259:0x05f0->B:263:0x05fa, LOOP_START, PHI: r17
      0x05f0: PHI (r17v8 int) = (r17v6 int), (r17v9 int) binds: [B:258:0x05ee, B:263:0x05fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:260:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:263:0x05fa A[LOOP:15: B:259:0x05f0->B:263:0x05fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:264:0x0600 A[EDGE_INSN: B:264:0x0600->B:265:0x0601 BREAK  A[LOOP:15: B:259:0x05f0->B:263:0x05fa]] */
    /* JADX WARN: Code duplicated, block: B:266:0x0603 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x0611  */
    /* JADX WARN: Code duplicated, block: B:275:0x063b  */
    /* JADX WARN: Code duplicated, block: B:276:0x063e  */
    /* JADX WARN: Code duplicated, block: B:281:0x065c  */
    /* JADX WARN: Code duplicated, block: B:288:0x0698  */
    /* JADX WARN: Code duplicated, block: B:290:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:315:0x075d  */
    /* JADX WARN: Code duplicated, block: B:318:0x0767  */
    /* JADX WARN: Code duplicated, block: B:320:0x076d  */
    /* JADX WARN: Code duplicated, block: B:323:0x0777 A[LOOP:5: B:321:0x0774->B:323:0x0777, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:325:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:326:0x07ac A[PHI: r5
      0x07ac: PHI (r5v7 int) = (r5v6 int), (r5v24 int) binds: [B:317:0x0765, B:325:0x07ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:328:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:329:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:333:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:335:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:338:0x0800  */
    /* JADX WARN: Code duplicated, block: B:342:0x080e  */
    /* JADX WARN: Code duplicated, block: B:345:0x0816  */
    /* JADX WARN: Code duplicated, block: B:350:0x0826  */
    /* JADX WARN: Code duplicated, block: B:354:0x0835  */
    /* JADX WARN: Code duplicated, block: B:356:0x083d A[LOOP:9: B:352:0x082c->B:356:0x083d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:359:0x0849  */
    /* JADX WARN: Code duplicated, block: B:360:0x084b  */
    /* JADX WARN: Code duplicated, block: B:362:0x0854  */
    /* JADX WARN: Code duplicated, block: B:366:0x086d  */
    /* JADX WARN: Code duplicated, block: B:367:0x086f  */
    /* JADX WARN: Code duplicated, block: B:370:0x0875  */
    /* JADX WARN: Code duplicated, block: B:371:0x0878  */
    /* JADX WARN: Code duplicated, block: B:373:0x087b  */
    /* JADX WARN: Code duplicated, block: B:374:0x087e  */
    /* JADX WARN: Code duplicated, block: B:376:0x0881  */
    /* JADX WARN: Code duplicated, block: B:378:0x0885  */
    /* JADX WARN: Code duplicated, block: B:379:0x0888  */
    /* JADX WARN: Code duplicated, block: B:383:0x0896  */
    /* JADX WARN: Code duplicated, block: B:385:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:388:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:390:0x08db  */
    /* JADX WARN: Code duplicated, block: B:393:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:400:0x0915  */
    /* JADX WARN: Code duplicated, block: B:411:0x0949 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x080c A[ADDED_TO_REGION, EDGE_INSN: B:425:0x080c->B:341:0x080c BREAK  A[LOOP:7: B:336:0x07fc->B:340:0x0806], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x0823 A[ADDED_TO_REGION, EDGE_INSN: B:427:0x0823->B:348:0x0823 BREAK  A[LOOP:8: B:343:0x0810->B:347:0x081e], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x0840 A[EDGE_INSN: B:429:0x0840->B:357:0x0840 BREAK  A[LOOP:9: B:352:0x082c->B:356:0x083d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x0840 A[EDGE_INSN: B:430:0x0840->B:357:0x0840 BREAK  A[LOOP:9: B:352:0x082c->B:356:0x083d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x08e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x0554 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x05c8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x054e A[EDGE_INSN: B:442:0x054e->B:230:0x054e BREAK  A[LOOP:13: B:226:0x0535->B:229:0x053d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x0600 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x05f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:451:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0140  */
    /* JADX WARN: Code duplicated, block: B:76:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x0151  */
    /* JADX WARN: Code duplicated, block: B:81:0x0158  */
    /* JADX WARN: Code duplicated, block: B:84:0x0192  */
    /* JADX WARN: Code duplicated, block: B:85:0x0195  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01be  */
    public static ArrayList g(io6 io6Var, l64 l64Var, long j, DrmInitData drmInitData, boolean z, boolean z2, q44 q44Var) {
        int i2;
        long jV;
        int i3;
        int i4;
        int i5;
        long j2;
        long j3;
        long j4;
        long jW;
        gl7 gl7Var;
        int iC;
        int i6;
        long jV2;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList;
        long jW2;
        char[] cArr;
        int i10;
        String str;
        jo6 jo6VarH;
        yu0 yu0VarF;
        long j5;
        long[] jArr;
        long[] jArr2;
        b bVar;
        b bVar2;
        oga ogaVar;
        ho6 ho6Var;
        uj6 uj6Var;
        uj6 uj6Var2;
        io6 io6VarG;
        Pair pairCreate;
        char c;
        long jY;
        long j6;
        nr0 t10Var;
        boolean z3;
        int iX;
        int iX2;
        int iX3;
        int iA;
        gl7 gl7Var2;
        long[] jArr3;
        int[] iArr;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        nr0 nr0Var;
        int i11;
        int i12;
        int iG;
        int i13;
        int iX4;
        int i14;
        gl7 gl7Var3;
        long j7;
        long j8;
        long j9;
        int i15;
        int iX5;
        int i16;
        int iG2;
        int i17;
        int i18;
        long[] jArr4;
        int[] iArr2;
        int i19;
        long j10;
        boolean z4;
        boolean z5;
        String str2;
        long[] jArr5;
        int[] iArr3;
        int i20;
        long j11;
        boolean zA;
        int i21;
        int nextSampleSize;
        int i22;
        int iX6;
        long[] jArr6;
        int[] iArr4;
        long j12;
        long j13;
        b bVar3;
        int i23;
        long[] jArr7;
        long[] jArr8;
        long jW3;
        long[] jArr9;
        b bVar4;
        int i24;
        int i25;
        int[] iArr5;
        boolean z6;
        int[] iArr6;
        int[] iArr7;
        int i26;
        int i27;
        boolean z7;
        int i28;
        int[] iArr8;
        int[] iArr9;
        boolean z8;
        boolean z9;
        long[] jArr10;
        int[] iArr10;
        int[] iArr11;
        long[] jArr11;
        int i29;
        boolean z10;
        int i30;
        long j14;
        int i31;
        eha ehaVar;
        long j15;
        boolean z11;
        int i32;
        int i33;
        long[] jArr12;
        long jW4;
        int[] iArr12;
        int[] iArr13;
        long j16;
        int[] iArr14;
        int i34;
        boolean z12;
        long j17;
        int i35;
        int i36;
        int i37;
        boolean z13;
        int i38;
        int i39;
        int i40;
        long j18;
        int i41;
        eha ehaVar2;
        long jW5;
        io6 io6Var2 = io6Var;
        ArrayList arrayList2 = io6Var2.e;
        ArrayList arrayList3 = new ArrayList();
        int i42 = 0;
        while (i42 < arrayList2.size()) {
            io6 io6Var3 = (io6) arrayList2.get(i42);
            if (io6Var3.b != 1953653099) {
                arrayList = arrayList2;
                arrayList3 = arrayList3;
                i42 = i42;
            } else {
                jo6 jo6VarH2 = io6Var2.h(1836476516);
                jo6VarH2.getClass();
                io6 io6VarG2 = io6Var3.g(1835297121);
                io6VarG2.getClass();
                jo6 jo6VarH3 = io6VarG2.h(1751411826);
                jo6VarH3.getClass();
                gl7 gl7Var4 = jo6VarH3.c;
                gl7Var4.F(16);
                int iG3 = gl7Var4.g();
                if (iG3 == 1936684398) {
                    i2 = 1;
                } else if (iG3 == 1986618469) {
                    i2 = 2;
                } else if (iG3 == 1952807028 || iG3 == 1935832172 || iG3 == 1937072756 || iG3 == 1668047728) {
                    i2 = 3;
                } else {
                    i2 = iG3 == 1835365473 ? 5 : -1;
                }
                if (i2 == -1) {
                    arrayList = arrayList2;
                    ogaVar = null;
                } else {
                    int i43 = 2;
                    jo6 jo6VarH4 = io6Var3.h(1953196132);
                    jo6VarH4.getClass();
                    gl7 gl7Var5 = jo6VarH4.c;
                    int i44 = 1;
                    gl7Var5.F(8);
                    int iC2 = c(gl7Var5.g());
                    gl7Var5.G(iC2 == 0 ? 8 : 16);
                    int iG4 = gl7Var5.g();
                    gl7Var5.G(4);
                    int i45 = gl7Var5.b;
                    int i46 = iC2 == 0 ? 4 : 8;
                    int i47 = 0;
                    while (true) {
                        if (i47 >= i46) {
                            gl7Var5.G(i46);
                        } else {
                            if (gl7Var5.a[i45 + i47] != -1) {
                                jV = iC2 == 0 ? gl7Var5.v() : gl7Var5.y();
                                if (jV != 0) {
                                    break;
                                }
                                break;
                            }
                            i47++;
                        }
                        jV = -9223372036854775807L;
                        break;
                    }
                    gl7Var5.G(10);
                    int iZ = gl7Var5.z();
                    gl7Var5.G(4);
                    int iG5 = gl7Var5.g();
                    int iG6 = gl7Var5.g();
                    gl7Var5.G(4);
                    int iG7 = gl7Var5.g();
                    int iG8 = gl7Var5.g();
                    if (iG5 == 0 && iG6 == 65536) {
                        i3 = -65536;
                        if (iG7 == -65536 && iG8 == 0) {
                            i5 = 90;
                        }
                        i4 = i5;
                        if (j == -9223372036854775807) {
                            j2 = jV;
                        } else {
                            j2 = j;
                        }
                        j3 = d(jo6VarH2.c).c;
                        if (j2 == -9223372036854775807) {
                            j4 = j3;
                            jW = -9223372036854775807L;
                        } else {
                            int i48 = jya.a;
                            j4 = j3;
                            jW = jya.W(j2, 1000000L, j4, RoundingMode.DOWN);
                        }
                        io6 io6VarG3 = io6VarG2.g(1835626086);
                        io6VarG3.getClass();
                        io6 io6VarG4 = io6VarG3.g(1937007212);
                        io6VarG4.getClass();
                        jo6 jo6VarH5 = io6VarG2.h(1835296868);
                        jo6VarH5.getClass();
                        gl7Var = jo6VarH5.c;
                        gl7Var.F(8);
                        iC = c(gl7Var.g());
                        if (iC == 0) {
                            i6 = 8;
                        } else {
                            i6 = 16;
                        }
                        gl7Var.G(i6);
                        jV2 = gl7Var.v();
                        i7 = gl7Var.b;
                        if (iC == 0) {
                            i8 = 4;
                        } else {
                            i8 = 8;
                        }
                        i9 = 0;
                        while (true) {
                            if (i9 < i8) {
                                arrayList = arrayList2;
                                if (gl7Var.a[i7 + i9] != -1) {
                                    if (iC == 0) {
                                        jY = gl7Var.v();
                                    } else {
                                        jY = gl7Var.y();
                                    }
                                    j6 = jY;
                                    if (j6 == 0) {
                                        int i49 = jya.a;
                                        jW2 = jya.W(j6, 1000000L, jV2, RoundingMode.DOWN);
                                        break;
                                    }
                                    break;
                                }
                                i9++;
                                arrayList2 = arrayList;
                            } else {
                                arrayList = arrayList2;
                                gl7Var.G(i8);
                            }
                            jW2 = C.TIME_UNSET;
                            break;
                        }
                        int iZ2 = gl7Var.z();
                        cArr = new char[]{(char) (((iZ2 >> 10) & 31) + 96), (char) (((iZ2 >> 5) & 31) + 96), (char) ((iZ2 & 31) + 96)};
                        i10 = 0;
                        while (true) {
                            if (i10 < 3) {
                                str = new String(cArr);
                                break;
                            }
                            c = cArr[i10];
                            if (c >= 'a' || c > 'z') {
                                str = null;
                                break;
                            }
                            i10++;
                        }
                        jo6VarH = io6VarG4.h(1937011556);
                        if (jo6VarH != null) {
                            throw ParserException.createForMalformedContainer("Malformed sample table (stbl) missing sample description (stsd)", null);
                        }
                        yu0VarF = f(jo6VarH.c, iG4, i4, str, drmInitData, z2);
                        if (!z || (io6VarG = io6Var3.g(1701082227)) == null) {
                            j5 = jW;
                        } else {
                            jo6 jo6VarH6 = io6VarG.h(1701606260);
                            if (jo6VarH6 == null) {
                                j5 = jW;
                                pairCreate = null;
                            } else {
                                gl7 gl7Var6 = jo6VarH6.c;
                                gl7Var6.F(8);
                                int iC3 = c(gl7Var6.g());
                                int iX7 = gl7Var6.x();
                                long[] jArr13 = new long[iX7];
                                long[] jArr14 = new long[iX7];
                                int i50 = 0;
                                while (i50 < iX7) {
                                    int i51 = i44;
                                    jArr13[i50] = iC3 == i51 ? gl7Var6.y() : gl7Var6.v();
                                    jArr14[i50] = iC3 == i51 ? gl7Var6.n() : gl7Var6.g();
                                    if (gl7Var6.q() != 1) {
                                        zg0.p("Unsupported media rate.");
                                        return null;
                                    }
                                    gl7Var6.G(i43);
                                    i50++;
                                    jW = jW;
                                    i43 = 2;
                                    i44 = 1;
                                }
                                j5 = jW;
                                pairCreate = Pair.create(jArr13, jArr14);
                            }
                            if (pairCreate != null) {
                                long[] jArr15 = (long[]) pairCreate.first;
                                jArr2 = (long[]) pairCreate.second;
                                jArr = jArr15;
                            }
                            bVar = (b) yu0VarF.d;
                            if (bVar == null) {
                                ogaVar = null;
                            } else {
                                if (iZ != 0) {
                                    ho6Var = new ho6(iZ);
                                    mx3 mx3VarA = bVar.a();
                                    uj6Var = ((b) yu0VarF.d).l;
                                    if (uj6Var != null) {
                                        uj6Var2 = uj6Var.a(ho6Var);
                                    } else {
                                        uj6Var2 = new uj6(ho6Var);
                                    }
                                    mx3VarA.k = uj6Var2;
                                    bVar2 = new b(mx3VarA);
                                } else {
                                    bVar2 = bVar;
                                }
                                ogaVar = new oga(iG4, i2, jV2, j4, j5, jW2, bVar2, yu0VarF.b, (qga[]) yu0VarF.c, yu0VarF.a, jArr, jArr2);
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        bVar = (b) yu0VarF.d;
                        if (bVar == null) {
                            ogaVar = null;
                        } else {
                            if (iZ != 0) {
                                ho6Var = new ho6(iZ);
                                mx3 mx3VarA2 = bVar.a();
                                uj6Var = ((b) yu0VarF.d).l;
                                if (uj6Var != null) {
                                    uj6Var2 = uj6Var.a(ho6Var);
                                } else {
                                    uj6Var2 = new uj6(ho6Var);
                                }
                                mx3VarA2.k = uj6Var2;
                                bVar2 = new b(mx3VarA2);
                            } else {
                                bVar2 = bVar;
                            }
                            ogaVar = new oga(iG4, i2, jV2, j4, j5, jW2, bVar2, yu0VarF.b, (qga[]) yu0VarF.c, yu0VarF.a, jArr, jArr2);
                        }
                    } else {
                        i3 = -65536;
                    }
                    if (iG5 == 0 && iG6 == i3) {
                        if (iG7 == 65536 && iG8 == 0) {
                            i5 = 270;
                        } else {
                            i3 = -65536;
                            if (iG5 != i3) {
                            }
                            i4 = 0;
                        }
                        i4 = i5;
                    } else if (iG5 != i3 && iG6 == 0 && iG7 == 0 && iG8 == i3) {
                        i5 = 180;
                        i4 = i5;
                    } else {
                        i4 = 0;
                    }
                    if (j == -9223372036854775807) {
                        j2 = jV;
                    } else {
                        j2 = j;
                    }
                    j3 = d(jo6VarH2.c).c;
                    if (j2 == -9223372036854775807) {
                        j4 = j3;
                        jW = -9223372036854775807L;
                    } else {
                        int i410 = jya.a;
                        j4 = j3;
                        jW = jya.W(j2, 1000000L, j4, RoundingMode.DOWN);
                    }
                    io6 io6VarG5 = io6VarG2.g(1835626086);
                    io6VarG5.getClass();
                    io6 io6VarG6 = io6VarG5.g(1937007212);
                    io6VarG6.getClass();
                    jo6 jo6VarH7 = io6VarG2.h(1835296868);
                    jo6VarH7.getClass();
                    gl7Var = jo6VarH7.c;
                    gl7Var.F(8);
                    iC = c(gl7Var.g());
                    if (iC == 0) {
                        i6 = 8;
                    } else {
                        i6 = 16;
                    }
                    gl7Var.G(i6);
                    jV2 = gl7Var.v();
                    i7 = gl7Var.b;
                    if (iC == 0) {
                        i8 = 4;
                    } else {
                        i8 = 8;
                    }
                    i9 = 0;
                    while (true) {
                        if (i9 < i8) {
                            arrayList = arrayList2;
                            if (gl7Var.a[i7 + i9] != -1) {
                                if (iC == 0) {
                                    jY = gl7Var.v();
                                } else {
                                    jY = gl7Var.y();
                                }
                                j6 = jY;
                                if (j6 == 0) {
                                    int i411 = jya.a;
                                    jW2 = jya.W(j6, 1000000L, jV2, RoundingMode.DOWN);
                                    break;
                                }
                                break;
                            }
                            i9++;
                            arrayList2 = arrayList;
                        } else {
                            arrayList = arrayList2;
                            gl7Var.G(i8);
                        }
                        jW2 = C.TIME_UNSET;
                        break;
                    }
                    int iZ3 = gl7Var.z();
                    cArr = new char[]{(char) (((iZ3 >> 10) & 31) + 96), (char) (((iZ3 >> 5) & 31) + 96), (char) ((iZ3 & 31) + 96)};
                    i10 = 0;
                    while (true) {
                        if (i10 < 3) {
                            c = cArr[i10];
                            if (c >= 'a') {
                            }
                            str = null;
                            break;
                        }
                        str = new String(cArr);
                        break;
                        i10++;
                    }
                    jo6VarH = io6VarG6.h(1937011556);
                    if (jo6VarH != null) {
                        throw ParserException.createForMalformedContainer("Malformed sample table (stbl) missing sample description (stsd)", null);
                    }
                    yu0VarF = f(jo6VarH.c, iG4, i4, str, drmInitData, z2);
                    if (z) {
                        j5 = jW;
                        jArr = null;
                        jArr2 = null;
                    } else {
                        j5 = jW;
                        jArr = null;
                        jArr2 = null;
                    }
                    bVar = (b) yu0VarF.d;
                    if (bVar == null) {
                        ogaVar = null;
                    } else {
                        if (iZ != 0) {
                            ho6Var = new ho6(iZ);
                            mx3 mx3VarA3 = bVar.a();
                            uj6Var = ((b) yu0VarF.d).l;
                            if (uj6Var != null) {
                                uj6Var2 = uj6Var.a(ho6Var);
                            } else {
                                uj6Var2 = new uj6(ho6Var);
                            }
                            mx3VarA3.k = uj6Var2;
                            bVar2 = new b(mx3VarA3);
                        } else {
                            bVar2 = bVar;
                        }
                        ogaVar = new oga(iG4, i2, jV2, j4, j5, jW2, bVar2, yu0VarF.b, (qga[]) yu0VarF.c, yu0VarF.a, jArr, jArr2);
                    }
                }
                oga ogaVarA = (oga) q44Var.apply(ogaVar);
                if (ogaVarA == null) {
                    arrayList3 = arrayList3;
                    i42 = i42;
                } else {
                    b bVar5 = ogaVarA.g;
                    io6 io6VarG7 = io6Var3.g(1835297121);
                    io6VarG7.getClass();
                    io6 io6VarG8 = io6VarG7.g(1835626086);
                    io6VarG8.getClass();
                    io6 io6VarG9 = io6VarG8.g(1937007212);
                    io6VarG9.getClass();
                    jo6 jo6VarH8 = io6VarG9.h(1937011578);
                    if (jo6VarH8 != null) {
                        t10Var = new ad7(jo6VarH8, bVar5);
                    } else {
                        jo6 jo6VarH9 = io6VarG9.h(1937013298);
                        if (jo6VarH9 == null) {
                            throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
                        }
                        t10Var = new t10(jo6VarH9);
                    }
                    int sampleCount = t10Var.getSampleCount();
                    if (sampleCount == 0) {
                        ehaVar = new eha(ogaVarA, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                        i42 = i42;
                    } else {
                        if (ogaVarA.b == 2) {
                            long j19 = ogaVarA.f;
                            if (j19 > 0) {
                                mx3 mx3VarA4 = bVar5.a();
                                mx3VarA4.v = sampleCount / (j19 / 1000000.0f);
                                ogaVarA = ogaVarA.a(new b(mx3VarA4));
                            }
                        }
                        b bVar6 = ogaVarA.g;
                        jo6 jo6VarH10 = io6VarG9.h(1937007471);
                        if (jo6VarH10 == null) {
                            jo6VarH10 = io6VarG9.h(1668232756);
                            jo6VarH10.getClass();
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        gl7 gl7Var7 = jo6VarH10.c;
                        jo6 jo6VarH11 = io6VarG9.h(1937011555);
                        jo6VarH11.getClass();
                        gl7 gl7Var8 = jo6VarH11.c;
                        jo6 jo6VarH12 = io6VarG9.h(1937011827);
                        jo6VarH12.getClass();
                        gl7 gl7Var9 = jo6VarH12.c;
                        jo6 jo6VarH13 = io6VarG9.h(1937011571);
                        gl7 gl7Var10 = jo6VarH13 != null ? jo6VarH13.c : null;
                        jo6 jo6VarH14 = io6VarG9.h(1668576371);
                        gl7 gl7Var11 = jo6VarH14 != null ? jo6VarH14.c : null;
                        q10 q10Var = new q10(gl7Var8, gl7Var7, z3);
                        gl7Var9.F(12);
                        int iX8 = gl7Var9.x() - 1;
                        int iX9 = gl7Var9.x();
                        int iX10 = gl7Var9.x();
                        if (gl7Var11 != null) {
                            gl7Var11.F(12);
                            iX = gl7Var11.x();
                        } else {
                            iX = 0;
                        }
                        if (gl7Var10 != null) {
                            gl7Var10.F(12);
                            iX2 = gl7Var10.x();
                            if (iX2 > 0) {
                                iX3 = gl7Var10.x() - 1;
                            } else {
                                gl7Var10 = null;
                            }
                            iA = t10Var.a();
                            gl7Var2 = gl7Var11;
                            String str3 = bVar6.n;
                            if (iA == -1 && ((MimeTypes.AUDIO_RAW.equals(str3) || MimeTypes.AUDIO_MLAW.equals(str3) || MimeTypes.AUDIO_ALAW.equals(str3)) && iX8 == 0 && iX == 0 && iX2 == 0)) {
                                int i52 = q10Var.b;
                                long[] jArr16 = new long[i52];
                                int[] iArr15 = new int[i52];
                                while (q10Var.a()) {
                                    int i53 = q10Var.c;
                                    jArr16[i53] = q10Var.e;
                                    iArr15[i53] = q10Var.d;
                                }
                                long j20 = iX10;
                                int i54 = 8192 / iA;
                                int iF = 0;
                                for (int i55 = 0; i55 < i52; i55++) {
                                    iF += jya.f(iArr15[i55], i54);
                                }
                                jArr4 = new long[iF];
                                iArr2 = new int[iF];
                                long[] jArr17 = new long[iF];
                                int[] iArr16 = new int[iF];
                                int i56 = 0;
                                int i57 = 0;
                                int i58 = 0;
                                int i59 = 0;
                                int i60 = 0;
                                while (i56 < i52) {
                                    int i61 = iArr15[i56];
                                    long j21 = jArr16[i56];
                                    int i62 = i60;
                                    int i63 = i52;
                                    int iMax = i59;
                                    int i64 = i62;
                                    int i65 = i56;
                                    int i66 = i61;
                                    while (i66 > 0) {
                                        int iMin = Math.min(i54, i66);
                                        jArr4[i64] = j21;
                                        int i67 = i66;
                                        int i68 = iA * iMin;
                                        iArr2[i64] = i68;
                                        i58 += i68;
                                        iMax = Math.max(iMax, i68);
                                        long j22 = j20;
                                        jArr17[i64] = ((long) i57) * j22;
                                        iArr16[i64] = 1;
                                        j21 += (long) iArr2[i64];
                                        i57 += iMin;
                                        i66 = i67 - iMin;
                                        i64++;
                                        j20 = j22;
                                    }
                                    long j23 = j20;
                                    i56 = i65 + 1;
                                    int i69 = i64;
                                    i59 = iMax;
                                    i52 = i63;
                                    i60 = i69;
                                    j20 = j23;
                                }
                                j10 = ((long) i57) * j20;
                                j11 = i58;
                                iArr3 = iArr16;
                                jArr5 = jArr17;
                                i20 = i59;
                            } else {
                                jArr3 = new long[sampleCount];
                                iArr = new int[sampleCount];
                                jArrCopyOf = new long[sampleCount];
                                iArrCopyOf = new int[sampleCount];
                                int i70 = iX;
                                nr0Var = t10Var;
                                i11 = iX9;
                                i12 = iX2;
                                iG = iX10;
                                i13 = iX8;
                                iX4 = iX3;
                                i14 = i70;
                                gl7Var3 = gl7Var10;
                                j7 = 0;
                                j8 = 0;
                                j9 = 0;
                                i15 = 0;
                                iX5 = 0;
                                i16 = 0;
                                iG2 = 0;
                                i17 = 0;
                                while (true) {
                                    if (i16 >= sampleCount) {
                                        i18 = i11;
                                        jArr4 = jArr3;
                                        iArr2 = iArr;
                                        sampleCount = sampleCount;
                                        break;
                                    }
                                    zA = true;
                                    while (i17 == 0) {
                                        zA = q10Var.a();
                                        if (!zA) {
                                            break;
                                        }
                                        j9 = q10Var.e;
                                        i17 = q10Var.d;
                                        sampleCount = sampleCount;
                                        i11 = i11;
                                    }
                                    i21 = sampleCount;
                                    i18 = i11;
                                    if (!zA) {
                                        te6.J0("Unexpected end of chunk data");
                                        long[] jArrCopyOf2 = Arrays.copyOf(jArr3, i16);
                                        int[] iArrCopyOf2 = Arrays.copyOf(iArr, i16);
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                                        iArr2 = iArrCopyOf2;
                                        sampleCount = i16;
                                        jArr4 = jArrCopyOf2;
                                        break;
                                    }
                                    if (gl7Var2 != null) {
                                        while (iX5 == 0 && i14 > 0) {
                                            iX5 = gl7Var2.x();
                                            iG2 = gl7Var2.g();
                                            i14--;
                                        }
                                        iX5--;
                                    }
                                    jArr3[i16] = j9;
                                    nextSampleSize = nr0Var.readNextSampleSize();
                                    iArr[i16] = nextSampleSize;
                                    int[] iArr17 = iArr;
                                    int i71 = iX5;
                                    j7 += (long) nextSampleSize;
                                    if (nextSampleSize > i15) {
                                        i15 = nextSampleSize;
                                    }
                                    jArrCopyOf[i16] = j8 + ((long) iG2);
                                    if (gl7Var3 == null) {
                                        i22 = 1;
                                    } else {
                                        i22 = 0;
                                    }
                                    iArrCopyOf[i16] = i22;
                                    if (i16 == iX4) {
                                        iArrCopyOf[i16] = 1;
                                        i12--;
                                        if (i12 > 0) {
                                            gl7Var3.getClass();
                                            iX4 = gl7Var3.x() - 1;
                                        }
                                    }
                                    j8 += (long) iG;
                                    iX6 = i18 - 1;
                                    if (iX6 != 0 && i13 > 0) {
                                        iX6 = gl7Var9.x();
                                        i13--;
                                        iG = gl7Var9.g();
                                    }
                                    j9 += (long) iArr17[i16];
                                    i17--;
                                    i16++;
                                    i11 = iX6;
                                    iArr = iArr17;
                                    jArr3 = jArr3;
                                    iX5 = i71;
                                    sampleCount = i21;
                                    i15 = i15;
                                }
                                i19 = i17;
                                j10 = j8 + ((long) iG2);
                                if (gl7Var2 == null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i14 <= 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (gl7Var2.x() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    gl7Var2.g();
                                    i14--;
                                }
                                if (i12 == 0 || i18 != 0 || i19 != 0 || i13 != 0 || iX5 != 0 || !z4) {
                                    StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                    z5 = z4;
                                    dv9.r(ogaVarA.a, i12, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb);
                                    dv9.r(i18, i19, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb);
                                    sb.append(i13);
                                    sb.append(", remainingSamplesAtTimestampOffset ");
                                    sb.append(iX5);
                                    if (z5) {
                                        str2 = "";
                                    } else {
                                        str2 = ", ctts invalid";
                                    }
                                    sb.append(str2);
                                    te6.J0(sb.toString());
                                }
                                jArr5 = jArrCopyOf;
                                iArr3 = iArrCopyOf;
                                i20 = i15;
                                j11 = j7;
                            }
                            jArr6 = jArr4;
                            iArr4 = iArr2;
                            j12 = ogaVarA.f;
                            if (j12 > 0) {
                                jW5 = jya.W(8 * j11, 1000000L, j12, RoundingMode.HALF_DOWN);
                                if (jW5 > 0 && jW5 < 2147483647L) {
                                    mx3 mx3VarA5 = bVar6.a();
                                    mx3VarA5.f3678h = (int) jW5;
                                    ogaVarA = ogaVarA.a(new b(mx3VarA5));
                                }
                            }
                            j13 = ogaVarA.c;
                            bVar3 = ogaVarA.g;
                            i23 = ogaVarA.b;
                            jArr7 = ogaVarA.j;
                            jArr8 = ogaVarA.f3810i;
                            RoundingMode roundingMode = RoundingMode.DOWN;
                            jW3 = jya.W(j10, 1000000L, j13, roundingMode);
                            if (jArr8 == null) {
                                jya.V(jArr5, j13);
                                ehaVar2 = new eha(ogaVarA, jArr6, iArr4, i20, jArr5, iArr3, jW3);
                            } else {
                                jArr9 = jArr5;
                                if (jArr8.length == 1 || i23 != 1 || jArr9.length < 2) {
                                    bVar4 = bVar3;
                                    i24 = sampleCount;
                                } else {
                                    jArr7.getClass();
                                    long j24 = jArr7[0];
                                    i24 = sampleCount;
                                    long jW6 = jya.W(jArr8[0], ogaVarA.c, ogaVarA.d, roundingMode) + j24;
                                    int length = jArr9.length - 1;
                                    int iH = jya.h(4, 0, length);
                                    int iH2 = jya.h(jArr9.length - 4, 0, length);
                                    long j25 = jArr9[0];
                                    if (j25 > j24 || j24 >= jArr9[iH] || jArr9[iH2] >= jW6 || jW6 > j10) {
                                        bVar4 = bVar3;
                                    } else {
                                        long j26 = j10 - jW6;
                                        long jW7 = jya.W(j24 - j25, bVar3.E, ogaVarA.c, roundingMode);
                                        bVar4 = bVar3;
                                        long jW8 = jya.W(j26, bVar3.E, ogaVarA.c, roundingMode);
                                        if ((jW7 != 0 || jW8 != 0) && jW7 <= 2147483647L && jW8 <= 2147483647L) {
                                            l64Var.a = (int) jW7;
                                            l64Var.b = (int) jW8;
                                            jya.V(jArr9, j13);
                                            ehaVar2 = new eha(ogaVarA, jArr6, iArr4, i20, jArr9, iArr3, jya.W(jArr8[0], 1000000L, ogaVarA.d, roundingMode));
                                        }
                                    }
                                    i25 = 1;
                                    if (jArr8.length != 1) {
                                        iArr5 = iArr3;
                                        if (i23 == i25) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        iArr6 = new int[jArr8.length];
                                        iArr7 = new int[jArr8.length];
                                        jArr7.getClass();
                                        i26 = 0;
                                        i27 = 0;
                                        z7 = false;
                                        i28 = 0;
                                        while (i27 < jArr8.length) {
                                            iArr12 = iArr6;
                                            iArr13 = iArr7;
                                            j16 = jArr7[i27];
                                            if (j16 != -1) {
                                                i34 = i27;
                                                boolean z14 = z7;
                                                long jW9 = jya.W(jArr8[i27], ogaVarA.c, ogaVarA.d, RoundingMode.DOWN);
                                                iArr14 = iArr12;
                                                iArr14[i34] = jya.e(jArr9, j16, true);
                                                j17 = j16 + jW9;
                                                iArr13[i34] = jya.a(jArr9, j17, z6);
                                                i35 = iArr14[i34];
                                                while (true) {
                                                    i36 = iArr14[i34];
                                                    if (i36 < 0 || (iArr5[i36] & 1) != 0) {
                                                        break;
                                                    }
                                                    iArr14[i34] = i36 - 1;
                                                }
                                                if (i36 < 0) {
                                                    iArr14[i34] = i35;
                                                    while (true) {
                                                        i40 = iArr14[i34];
                                                        if (i40 >= iArr13[i34] || (iArr5[i40] & 1) != 0) {
                                                            break;
                                                        }
                                                        iArr14[i34] = i40 + 1;
                                                    }
                                                }
                                                if (i23 == 2 && iArr14[i34] != iArr13[i34]) {
                                                    while (true) {
                                                        i38 = iArr13[i34];
                                                        if (i38 < jArr9.length - 1) {
                                                            break;
                                                        }
                                                        i39 = i38 + 1;
                                                        if (jArr9[i39] <= j17) {
                                                            break;
                                                        }
                                                        iArr13[i34] = i39;
                                                    }
                                                }
                                                int i72 = iArr13[i34];
                                                i37 = iArr14[i34];
                                                int i73 = (i72 - i37) + i28;
                                                if (i26 != i37) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                z12 = z14 | z13;
                                                i26 = i72;
                                                i28 = i73;
                                            } else {
                                                iArr14 = iArr12;
                                                i34 = i27;
                                                z12 = z7;
                                            }
                                            i27 = i34 + 1;
                                            iArr7 = iArr13;
                                            z7 = z12;
                                            iArr6 = iArr14;
                                        }
                                        iArr8 = iArr6;
                                        iArr9 = iArr7;
                                        boolean z15 = z7;
                                        if (i28 != i24) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        z9 = z15 | z8;
                                        if (z9) {
                                            jArr10 = new long[i28];
                                        } else {
                                            jArr10 = jArr6;
                                        }
                                        if (z9) {
                                            iArr10 = new int[i28];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z9) {
                                            i20 = 0;
                                        }
                                        if (z9) {
                                            iArr11 = new int[i28];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr11 = new long[i28];
                                        i29 = 0;
                                        z10 = false;
                                        i30 = 0;
                                        j14 = 0;
                                        i31 = i20;
                                        while (i29 < jArr8.length) {
                                            j15 = jArr7[i29];
                                            z11 = z9;
                                            i32 = iArr8[i29];
                                            long[] jArr18 = jArr8;
                                            i33 = iArr9[i29];
                                            jArr12 = jArr11;
                                            if (z11) {
                                                int i74 = i33 - i32;
                                                System.arraycopy(jArr6, i32, jArr10, i30, i74);
                                                System.arraycopy(iArr4, i32, iArr10, i30, i74);
                                                System.arraycopy(iArr5, i32, iArr11, i30, i74);
                                            }
                                            int i75 = i31;
                                            while (i32 < i33) {
                                                int i76 = i32;
                                                long[] jArr19 = jArr10;
                                                long j27 = ogaVarA.d;
                                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                long jW10 = jya.W(j14, 1000000L, j27, roundingMode2);
                                                jW4 = jya.W(jArr9[i76] - j15, 1000000L, ogaVarA.c, roundingMode2);
                                                if (jW4 < 0) {
                                                    z10 = true;
                                                }
                                                jArr12[i30] = jW10 + jW4;
                                                if (!z11 && iArr10[i30] > i75) {
                                                    i75 = iArr4[i76];
                                                }
                                                i30++;
                                                i32 = i76 + 1;
                                                jArr10 = jArr19;
                                            }
                                            j14 += jArr18[i29];
                                            i29++;
                                            i31 = i75;
                                            z9 = z11;
                                            jArr8 = jArr18;
                                            jArr10 = jArr10;
                                            jArr11 = jArr12;
                                        }
                                        long[] jArr20 = jArr10;
                                        long[] jArr21 = jArr11;
                                        long jW11 = jya.W(j14, 1000000L, ogaVarA.d, RoundingMode.DOWN);
                                        if (z10) {
                                            mx3 mx3VarA6 = bVar4.a();
                                            mx3VarA6.s = true;
                                            ogaVarA = ogaVarA.a(new b(mx3VarA6));
                                        }
                                        arrayList3 = arrayList3;
                                        ehaVar = new eha(ogaVarA, jArr20, iArr10, i31, jArr21, iArr11, jW11);
                                    } else if (jArr8[0] == 0) {
                                        jArr7.getClass();
                                        j18 = jArr7[0];
                                        for (i41 = 0; i41 < jArr9.length; i41++) {
                                            jArr9[i41] = jya.W(jArr9[i41] - j18, 1000000L, ogaVarA.c, RoundingMode.DOWN);
                                        }
                                        arrayList3 = arrayList3;
                                        ehaVar = new eha(ogaVarA, jArr6, iArr4, i20, jArr9, iArr3, jya.W(j10 - j18, 1000000L, ogaVarA.c, RoundingMode.DOWN));
                                    } else {
                                        i25 = 1;
                                        iArr5 = iArr3;
                                        if (i23 == i25) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        iArr6 = new int[jArr8.length];
                                        iArr7 = new int[jArr8.length];
                                        jArr7.getClass();
                                        i26 = 0;
                                        i27 = 0;
                                        z7 = false;
                                        i28 = 0;
                                        while (i27 < jArr8.length) {
                                            iArr12 = iArr6;
                                            iArr13 = iArr7;
                                            j16 = jArr7[i27];
                                            if (j16 != -1) {
                                                i34 = i27;
                                                boolean z16 = z7;
                                                long jW12 = jya.W(jArr8[i27], ogaVarA.c, ogaVarA.d, RoundingMode.DOWN);
                                                iArr14 = iArr12;
                                                iArr14[i34] = jya.e(jArr9, j16, true);
                                                j17 = j16 + jW12;
                                                iArr13[i34] = jya.a(jArr9, j17, z6);
                                                i35 = iArr14[i34];
                                                while (true) {
                                                    i36 = iArr14[i34];
                                                    if (i36 < 0) {
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr14[i34] = i36 - 1;
                                                }
                                                if (i36 < 0) {
                                                    iArr14[i34] = i35;
                                                    while (true) {
                                                        i40 = iArr14[i34];
                                                        if (i40 >= iArr13[i34]) {
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr14[i34] = i40 + 1;
                                                    }
                                                }
                                                if (i23 == 2) {
                                                    while (true) {
                                                        i38 = iArr13[i34];
                                                        if (i38 < jArr9.length - 1) {
                                                            break;
                                                            break;
                                                        }
                                                        i39 = i38 + 1;
                                                        if (jArr9[i39] <= j17) {
                                                            break;
                                                            break;
                                                        }
                                                        iArr13[i34] = i39;
                                                    }
                                                }
                                                int i77 = iArr13[i34];
                                                i37 = iArr14[i34];
                                                int i78 = (i77 - i37) + i28;
                                                if (i26 != i37) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                z12 = z16 | z13;
                                                i26 = i77;
                                                i28 = i78;
                                            } else {
                                                iArr14 = iArr12;
                                                i34 = i27;
                                                z12 = z7;
                                            }
                                            i27 = i34 + 1;
                                            iArr7 = iArr13;
                                            z7 = z12;
                                            iArr6 = iArr14;
                                        }
                                        iArr8 = iArr6;
                                        iArr9 = iArr7;
                                        boolean z17 = z7;
                                        if (i28 != i24) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        z9 = z17 | z8;
                                        if (z9) {
                                            jArr10 = new long[i28];
                                        } else {
                                            jArr10 = jArr6;
                                        }
                                        if (z9) {
                                            iArr10 = new int[i28];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z9) {
                                            i20 = 0;
                                        }
                                        if (z9) {
                                            iArr11 = new int[i28];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr11 = new long[i28];
                                        i29 = 0;
                                        z10 = false;
                                        i30 = 0;
                                        j14 = 0;
                                        i31 = i20;
                                        while (i29 < jArr8.length) {
                                            j15 = jArr7[i29];
                                            z11 = z9;
                                            i32 = iArr8[i29];
                                            long[] jArr110 = jArr8;
                                            i33 = iArr9[i29];
                                            jArr12 = jArr11;
                                            if (z11) {
                                                int i79 = i33 - i32;
                                                System.arraycopy(jArr6, i32, jArr10, i30, i79);
                                                System.arraycopy(iArr4, i32, iArr10, i30, i79);
                                                System.arraycopy(iArr5, i32, iArr11, i30, i79);
                                            }
                                            int i710 = i31;
                                            while (i32 < i33) {
                                                int i711 = i32;
                                                long[] jArr111 = jArr10;
                                                long j28 = ogaVarA.d;
                                                RoundingMode roundingMode3 = RoundingMode.DOWN;
                                                long jW13 = jya.W(j14, 1000000L, j28, roundingMode3);
                                                jW4 = jya.W(jArr9[i711] - j15, 1000000L, ogaVarA.c, roundingMode3);
                                                if (jW4 < 0) {
                                                    z10 = true;
                                                }
                                                jArr12[i30] = jW13 + jW4;
                                                if (!z11) {
                                                }
                                                i30++;
                                                i32 = i711 + 1;
                                                jArr10 = jArr111;
                                            }
                                            j14 += jArr110[i29];
                                            i29++;
                                            i31 = i710;
                                            z9 = z11;
                                            jArr8 = jArr110;
                                            jArr10 = jArr10;
                                            jArr11 = jArr12;
                                        }
                                        long[] jArr22 = jArr10;
                                        long[] jArr23 = jArr11;
                                        long jW14 = jya.W(j14, 1000000L, ogaVarA.d, RoundingMode.DOWN);
                                        if (z10) {
                                            mx3 mx3VarA7 = bVar4.a();
                                            mx3VarA7.s = true;
                                            ogaVarA = ogaVarA.a(new b(mx3VarA7));
                                        }
                                        arrayList3 = arrayList3;
                                        ehaVar = new eha(ogaVarA, jArr22, iArr10, i31, jArr23, iArr11, jW14);
                                    }
                                    arrayList3.add(ehaVar);
                                }
                                i25 = 1;
                                if (jArr8.length != 1) {
                                    iArr5 = iArr3;
                                    if (i23 == i25) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    iArr6 = new int[jArr8.length];
                                    iArr7 = new int[jArr8.length];
                                    jArr7.getClass();
                                    i26 = 0;
                                    i27 = 0;
                                    z7 = false;
                                    i28 = 0;
                                    while (i27 < jArr8.length) {
                                        iArr12 = iArr6;
                                        iArr13 = iArr7;
                                        j16 = jArr7[i27];
                                        if (j16 != -1) {
                                            i34 = i27;
                                            boolean z18 = z7;
                                            long jW15 = jya.W(jArr8[i27], ogaVarA.c, ogaVarA.d, RoundingMode.DOWN);
                                            iArr14 = iArr12;
                                            iArr14[i34] = jya.e(jArr9, j16, true);
                                            j17 = j16 + jW15;
                                            iArr13[i34] = jya.a(jArr9, j17, z6);
                                            i35 = iArr14[i34];
                                            while (true) {
                                                i36 = iArr14[i34];
                                                if (i36 < 0) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr14[i34] = i36 - 1;
                                            }
                                            if (i36 < 0) {
                                                iArr14[i34] = i35;
                                                while (true) {
                                                    i40 = iArr14[i34];
                                                    if (i40 >= iArr13[i34]) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr14[i34] = i40 + 1;
                                                }
                                            }
                                            if (i23 == 2) {
                                                while (true) {
                                                    i38 = iArr13[i34];
                                                    if (i38 < jArr9.length - 1) {
                                                        break;
                                                        break;
                                                    }
                                                    i39 = i38 + 1;
                                                    if (jArr9[i39] <= j17) {
                                                        break;
                                                        break;
                                                    }
                                                    iArr13[i34] = i39;
                                                }
                                            }
                                            int i712 = iArr13[i34];
                                            i37 = iArr14[i34];
                                            int i713 = (i712 - i37) + i28;
                                            if (i26 != i37) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            z12 = z18 | z13;
                                            i26 = i712;
                                            i28 = i713;
                                        } else {
                                            iArr14 = iArr12;
                                            i34 = i27;
                                            z12 = z7;
                                        }
                                        i27 = i34 + 1;
                                        iArr7 = iArr13;
                                        z7 = z12;
                                        iArr6 = iArr14;
                                    }
                                    iArr8 = iArr6;
                                    iArr9 = iArr7;
                                    boolean z19 = z7;
                                    if (i28 != i24) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z9 = z19 | z8;
                                    if (z9) {
                                        jArr10 = new long[i28];
                                    } else {
                                        jArr10 = jArr6;
                                    }
                                    if (z9) {
                                        iArr10 = new int[i28];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z9) {
                                        i20 = 0;
                                    }
                                    if (z9) {
                                        iArr11 = new int[i28];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr11 = new long[i28];
                                    i29 = 0;
                                    z10 = false;
                                    i30 = 0;
                                    j14 = 0;
                                    i31 = i20;
                                    while (i29 < jArr8.length) {
                                        j15 = jArr7[i29];
                                        z11 = z9;
                                        i32 = iArr8[i29];
                                        long[] jArr112 = jArr8;
                                        i33 = iArr9[i29];
                                        jArr12 = jArr11;
                                        if (z11) {
                                            int i714 = i33 - i32;
                                            System.arraycopy(jArr6, i32, jArr10, i30, i714);
                                            System.arraycopy(iArr4, i32, iArr10, i30, i714);
                                            System.arraycopy(iArr5, i32, iArr11, i30, i714);
                                        }
                                        int i715 = i31;
                                        while (i32 < i33) {
                                            int i716 = i32;
                                            long[] jArr113 = jArr10;
                                            long j29 = ogaVarA.d;
                                            RoundingMode roundingMode4 = RoundingMode.DOWN;
                                            long jW16 = jya.W(j14, 1000000L, j29, roundingMode4);
                                            jW4 = jya.W(jArr9[i716] - j15, 1000000L, ogaVarA.c, roundingMode4);
                                            if (jW4 < 0) {
                                                z10 = true;
                                            }
                                            jArr12[i30] = jW16 + jW4;
                                            if (!z11) {
                                            }
                                            i30++;
                                            i32 = i716 + 1;
                                            jArr10 = jArr113;
                                        }
                                        j14 += jArr112[i29];
                                        i29++;
                                        i31 = i715;
                                        z9 = z11;
                                        jArr8 = jArr112;
                                        jArr10 = jArr10;
                                        jArr11 = jArr12;
                                    }
                                    long[] jArr24 = jArr10;
                                    long[] jArr25 = jArr11;
                                    long jW17 = jya.W(j14, 1000000L, ogaVarA.d, RoundingMode.DOWN);
                                    if (z10) {
                                        mx3 mx3VarA8 = bVar4.a();
                                        mx3VarA8.s = true;
                                        ogaVarA = ogaVarA.a(new b(mx3VarA8));
                                    }
                                    arrayList3 = arrayList3;
                                    ehaVar = new eha(ogaVarA, jArr24, iArr10, i31, jArr25, iArr11, jW17);
                                } else if (jArr8[0] == 0) {
                                    jArr7.getClass();
                                    j18 = jArr7[0];
                                    while (i41 < jArr9.length) {
                                        jArr9[i41] = jya.W(jArr9[i41] - j18, 1000000L, ogaVarA.c, RoundingMode.DOWN);
                                    }
                                    arrayList3 = arrayList3;
                                    ehaVar = new eha(ogaVarA, jArr6, iArr4, i20, jArr9, iArr3, jya.W(j10 - j18, 1000000L, ogaVarA.c, RoundingMode.DOWN));
                                } else {
                                    i25 = 1;
                                    iArr5 = iArr3;
                                    if (i23 == i25) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    iArr6 = new int[jArr8.length];
                                    iArr7 = new int[jArr8.length];
                                    jArr7.getClass();
                                    i26 = 0;
                                    i27 = 0;
                                    z7 = false;
                                    i28 = 0;
                                    while (i27 < jArr8.length) {
                                        iArr12 = iArr6;
                                        iArr13 = iArr7;
                                        j16 = jArr7[i27];
                                        if (j16 != -1) {
                                            i34 = i27;
                                            boolean z110 = z7;
                                            long jW18 = jya.W(jArr8[i27], ogaVarA.c, ogaVarA.d, RoundingMode.DOWN);
                                            iArr14 = iArr12;
                                            iArr14[i34] = jya.e(jArr9, j16, true);
                                            j17 = j16 + jW18;
                                            iArr13[i34] = jya.a(jArr9, j17, z6);
                                            i35 = iArr14[i34];
                                            while (true) {
                                                i36 = iArr14[i34];
                                                if (i36 < 0) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr14[i34] = i36 - 1;
                                            }
                                            if (i36 < 0) {
                                                iArr14[i34] = i35;
                                                while (true) {
                                                    i40 = iArr14[i34];
                                                    if (i40 >= iArr13[i34]) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr14[i34] = i40 + 1;
                                                }
                                            }
                                            if (i23 == 2) {
                                                while (true) {
                                                    i38 = iArr13[i34];
                                                    if (i38 < jArr9.length - 1) {
                                                        break;
                                                        break;
                                                    }
                                                    i39 = i38 + 1;
                                                    if (jArr9[i39] <= j17) {
                                                        break;
                                                        break;
                                                    }
                                                    iArr13[i34] = i39;
                                                }
                                            }
                                            int i717 = iArr13[i34];
                                            i37 = iArr14[i34];
                                            int i718 = (i717 - i37) + i28;
                                            if (i26 != i37) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            z12 = z110 | z13;
                                            i26 = i717;
                                            i28 = i718;
                                        } else {
                                            iArr14 = iArr12;
                                            i34 = i27;
                                            z12 = z7;
                                        }
                                        i27 = i34 + 1;
                                        iArr7 = iArr13;
                                        z7 = z12;
                                        iArr6 = iArr14;
                                    }
                                    iArr8 = iArr6;
                                    iArr9 = iArr7;
                                    boolean z111 = z7;
                                    if (i28 != i24) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z9 = z111 | z8;
                                    if (z9) {
                                        jArr10 = new long[i28];
                                    } else {
                                        jArr10 = jArr6;
                                    }
                                    if (z9) {
                                        iArr10 = new int[i28];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z9) {
                                        i20 = 0;
                                    }
                                    if (z9) {
                                        iArr11 = new int[i28];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr11 = new long[i28];
                                    i29 = 0;
                                    z10 = false;
                                    i30 = 0;
                                    j14 = 0;
                                    i31 = i20;
                                    while (i29 < jArr8.length) {
                                        j15 = jArr7[i29];
                                        z11 = z9;
                                        i32 = iArr8[i29];
                                        long[] jArr114 = jArr8;
                                        i33 = iArr9[i29];
                                        jArr12 = jArr11;
                                        if (z11) {
                                            int i719 = i33 - i32;
                                            System.arraycopy(jArr6, i32, jArr10, i30, i719);
                                            System.arraycopy(iArr4, i32, iArr10, i30, i719);
                                            System.arraycopy(iArr5, i32, iArr11, i30, i719);
                                        }
                                        int i7110 = i31;
                                        while (i32 < i33) {
                                            int i7111 = i32;
                                            long[] jArr115 = jArr10;
                                            long j210 = ogaVarA.d;
                                            RoundingMode roundingMode5 = RoundingMode.DOWN;
                                            long jW19 = jya.W(j14, 1000000L, j210, roundingMode5);
                                            jW4 = jya.W(jArr9[i7111] - j15, 1000000L, ogaVarA.c, roundingMode5);
                                            if (jW4 < 0) {
                                                z10 = true;
                                            }
                                            jArr12[i30] = jW19 + jW4;
                                            if (!z11) {
                                            }
                                            i30++;
                                            i32 = i7111 + 1;
                                            jArr10 = jArr115;
                                        }
                                        j14 += jArr114[i29];
                                        i29++;
                                        i31 = i7110;
                                        z9 = z11;
                                        jArr8 = jArr114;
                                        jArr10 = jArr10;
                                        jArr11 = jArr12;
                                    }
                                    long[] jArr26 = jArr10;
                                    long[] jArr27 = jArr11;
                                    long jW110 = jya.W(j14, 1000000L, ogaVarA.d, RoundingMode.DOWN);
                                    if (z10) {
                                        mx3 mx3VarA9 = bVar4.a();
                                        mx3VarA9.s = true;
                                        ogaVarA = ogaVarA.a(new b(mx3VarA9));
                                    }
                                    arrayList3 = arrayList3;
                                    ehaVar = new eha(ogaVarA, jArr26, iArr10, i31, jArr27, iArr11, jW110);
                                }
                                arrayList3.add(ehaVar);
                            }
                            ehaVar = ehaVar2;
                        } else {
                            iX2 = 0;
                        }
                        iX3 = -1;
                        iA = t10Var.a();
                        gl7Var2 = gl7Var11;
                        String str4 = bVar6.n;
                        if (iA == -1) {
                            jArr3 = new long[sampleCount];
                            iArr = new int[sampleCount];
                            jArrCopyOf = new long[sampleCount];
                            iArrCopyOf = new int[sampleCount];
                            int i720 = iX;
                            nr0Var = t10Var;
                            i11 = iX9;
                            i12 = iX2;
                            iG = iX10;
                            i13 = iX8;
                            iX4 = iX3;
                            i14 = i720;
                            gl7Var3 = gl7Var10;
                            j7 = 0;
                            j8 = 0;
                            j9 = 0;
                            i15 = 0;
                            iX5 = 0;
                            i16 = 0;
                            iG2 = 0;
                            i17 = 0;
                            while (true) {
                                if (i16 >= sampleCount) {
                                    i18 = i11;
                                    jArr4 = jArr3;
                                    iArr2 = iArr;
                                    sampleCount = sampleCount;
                                    break;
                                }
                                zA = true;
                                while (i17 == 0) {
                                    zA = q10Var.a();
                                    if (!zA) {
                                        break;
                                        break;
                                    }
                                    j9 = q10Var.e;
                                    i17 = q10Var.d;
                                    sampleCount = sampleCount;
                                    i11 = i11;
                                }
                                i21 = sampleCount;
                                i18 = i11;
                                if (!zA) {
                                    te6.J0("Unexpected end of chunk data");
                                    long[] jArrCopyOf3 = Arrays.copyOf(jArr3, i16);
                                    int[] iArrCopyOf3 = Arrays.copyOf(iArr, i16);
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                                    iArr2 = iArrCopyOf3;
                                    sampleCount = i16;
                                    jArr4 = jArrCopyOf3;
                                    break;
                                }
                                if (gl7Var2 != null) {
                                    while (iX5 == 0) {
                                        iX5 = gl7Var2.x();
                                        iG2 = gl7Var2.g();
                                        i14--;
                                    }
                                    iX5--;
                                }
                                jArr3[i16] = j9;
                                nextSampleSize = nr0Var.readNextSampleSize();
                                iArr[i16] = nextSampleSize;
                                int[] iArr18 = iArr;
                                int i721 = iX5;
                                j7 += (long) nextSampleSize;
                                if (nextSampleSize > i15) {
                                    i15 = nextSampleSize;
                                }
                                jArrCopyOf[i16] = j8 + ((long) iG2);
                                if (gl7Var3 == null) {
                                    i22 = 1;
                                } else {
                                    i22 = 0;
                                }
                                iArrCopyOf[i16] = i22;
                                if (i16 == iX4) {
                                    iArrCopyOf[i16] = 1;
                                    i12--;
                                    if (i12 > 0) {
                                        gl7Var3.getClass();
                                        iX4 = gl7Var3.x() - 1;
                                    }
                                }
                                j8 += (long) iG;
                                iX6 = i18 - 1;
                                if (iX6 != 0) {
                                }
                                j9 += (long) iArr18[i16];
                                i17--;
                                i16++;
                                i11 = iX6;
                                iArr = iArr18;
                                jArr3 = jArr3;
                                iX5 = i721;
                                sampleCount = i21;
                                i15 = i15;
                            }
                            i19 = i17;
                            j10 = j8 + ((long) iG2);
                            if (gl7Var2 == null) {
                                z4 = true;
                                break;
                            }
                            while (true) {
                                if (i14 <= 0) {
                                    z4 = true;
                                    break;
                                }
                                if (gl7Var2.x() != 0) {
                                    z4 = false;
                                    break;
                                }
                                gl7Var2.g();
                                i14--;
                            }
                            if (i12 == 0) {
                                StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                z5 = z4;
                                dv9.r(ogaVarA.a, i12, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb2);
                                dv9.r(i18, i19, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb2);
                                sb2.append(i13);
                                sb2.append(", remainingSamplesAtTimestampOffset ");
                                sb2.append(iX5);
                                if (z5) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb2.append(str2);
                                te6.J0(sb2.toString());
                            } else {
                                StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                z5 = z4;
                                dv9.r(ogaVarA.a, i12, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb3);
                                dv9.r(i18, i19, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb3);
                                sb3.append(i13);
                                sb3.append(", remainingSamplesAtTimestampOffset ");
                                sb3.append(iX5);
                                if (z5) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb3.append(str2);
                                te6.J0(sb3.toString());
                            }
                            jArr5 = jArrCopyOf;
                            iArr3 = iArrCopyOf;
                            i20 = i15;
                            j11 = j7;
                        } else {
                            jArr3 = new long[sampleCount];
                            iArr = new int[sampleCount];
                            jArrCopyOf = new long[sampleCount];
                            iArrCopyOf = new int[sampleCount];
                            int i722 = iX;
                            nr0Var = t10Var;
                            i11 = iX9;
                            i12 = iX2;
                            iG = iX10;
                            i13 = iX8;
                            iX4 = iX3;
                            i14 = i722;
                            gl7Var3 = gl7Var10;
                            j7 = 0;
                            j8 = 0;
                            j9 = 0;
                            i15 = 0;
                            iX5 = 0;
                            i16 = 0;
                            iG2 = 0;
                            i17 = 0;
                            while (true) {
                                if (i16 >= sampleCount) {
                                    i18 = i11;
                                    jArr4 = jArr3;
                                    iArr2 = iArr;
                                    sampleCount = sampleCount;
                                    break;
                                }
                                zA = true;
                                while (i17 == 0) {
                                    zA = q10Var.a();
                                    if (!zA) {
                                        break;
                                        break;
                                    }
                                    j9 = q10Var.e;
                                    i17 = q10Var.d;
                                    sampleCount = sampleCount;
                                    i11 = i11;
                                }
                                i21 = sampleCount;
                                i18 = i11;
                                if (!zA) {
                                    te6.J0("Unexpected end of chunk data");
                                    long[] jArrCopyOf4 = Arrays.copyOf(jArr3, i16);
                                    int[] iArrCopyOf4 = Arrays.copyOf(iArr, i16);
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                                    iArr2 = iArrCopyOf4;
                                    sampleCount = i16;
                                    jArr4 = jArrCopyOf4;
                                    break;
                                }
                                if (gl7Var2 != null) {
                                    while (iX5 == 0) {
                                        iX5 = gl7Var2.x();
                                        iG2 = gl7Var2.g();
                                        i14--;
                                    }
                                    iX5--;
                                }
                                jArr3[i16] = j9;
                                nextSampleSize = nr0Var.readNextSampleSize();
                                iArr[i16] = nextSampleSize;
                                int[] iArr19 = iArr;
                                int i723 = iX5;
                                j7 += (long) nextSampleSize;
                                if (nextSampleSize > i15) {
                                    i15 = nextSampleSize;
                                }
                                jArrCopyOf[i16] = j8 + ((long) iG2);
                                if (gl7Var3 == null) {
                                    i22 = 1;
                                } else {
                                    i22 = 0;
                                }
                                iArrCopyOf[i16] = i22;
                                if (i16 == iX4) {
                                    iArrCopyOf[i16] = 1;
                                    i12--;
                                    if (i12 > 0) {
                                        gl7Var3.getClass();
                                        iX4 = gl7Var3.x() - 1;
                                    }
                                }
                                j8 += (long) iG;
                                iX6 = i18 - 1;
                                if (iX6 != 0) {
                                }
                                j9 += (long) iArr19[i16];
                                i17--;
                                i16++;
                                i11 = iX6;
                                iArr = iArr19;
                                jArr3 = jArr3;
                                iX5 = i723;
                                sampleCount = i21;
                                i15 = i15;
                            }
                            i19 = i17;
                            j10 = j8 + ((long) iG2);
                            if (gl7Var2 == null) {
                                z4 = true;
                                break;
                            }
                            while (true) {
                                if (i14 <= 0) {
                                    z4 = true;
                                    break;
                                }
                                if (gl7Var2.x() != 0) {
                                    z4 = false;
                                    break;
                                }
                                gl7Var2.g();
                                i14--;
                            }
                            if (i12 == 0) {
                                StringBuilder sb4 = new StringBuilder("Inconsistent stbl box for track ");
                                z5 = z4;
                                dv9.r(ogaVarA.a, i12, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb4);
                                dv9.r(i18, i19, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb4);
                                sb4.append(i13);
                                sb4.append(", remainingSamplesAtTimestampOffset ");
                                sb4.append(iX5);
                                if (z5) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb4.append(str2);
                                te6.J0(sb4.toString());
                            } else {
                                StringBuilder sb5 = new StringBuilder("Inconsistent stbl box for track ");
                                z5 = z4;
                                dv9.r(ogaVarA.a, i12, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb5);
                                dv9.r(i18, i19, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb5);
                                sb5.append(i13);
                                sb5.append(", remainingSamplesAtTimestampOffset ");
                                sb5.append(iX5);
                                if (z5) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb5.append(str2);
                                te6.J0(sb5.toString());
                            }
                            jArr5 = jArrCopyOf;
                            iArr3 = iArrCopyOf;
                            i20 = i15;
                            j11 = j7;
                        }
                        jArr6 = jArr4;
                        iArr4 = iArr2;
                        j12 = ogaVarA.f;
                        if (j12 > 0) {
                            jW5 = jya.W(8 * j11, 1000000L, j12, RoundingMode.HALF_DOWN);
                            if (jW5 > 0) {
                                mx3 mx3VarA10 = bVar6.a();
                                mx3VarA10.f3678h = (int) jW5;
                                ogaVarA = ogaVarA.a(new b(mx3VarA10));
                            }
                        }
                        j13 = ogaVarA.c;
                        bVar3 = ogaVarA.g;
                        i23 = ogaVarA.b;
                        jArr7 = ogaVarA.j;
                        jArr8 = ogaVarA.f3810i;
                        RoundingMode roundingMode6 = RoundingMode.DOWN;
                        jW3 = jya.W(j10, 1000000L, j13, roundingMode6);
                        if (jArr8 == null) {
                            jya.V(jArr5, j13);
                            ehaVar2 = new eha(ogaVarA, jArr6, iArr4, i20, jArr5, iArr3, jW3);
                        } else {
                            jArr9 = jArr5;
                            if (jArr8.length == 1) {
                                bVar4 = bVar3;
                                i24 = sampleCount;
                            } else {
                                bVar4 = bVar3;
                                i24 = sampleCount;
                            }
                            i25 = 1;
                            if (jArr8.length != 1) {
                                iArr5 = iArr3;
                                if (i23 == i25) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                iArr6 = new int[jArr8.length];
                                iArr7 = new int[jArr8.length];
                                jArr7.getClass();
                                i26 = 0;
                                i27 = 0;
                                z7 = false;
                                i28 = 0;
                                while (i27 < jArr8.length) {
                                    iArr12 = iArr6;
                                    iArr13 = iArr7;
                                    j16 = jArr7[i27];
                                    if (j16 != -1) {
                                        i34 = i27;
                                        boolean z112 = z7;
                                        long jW111 = jya.W(jArr8[i27], ogaVarA.c, ogaVarA.d, RoundingMode.DOWN);
                                        iArr14 = iArr12;
                                        iArr14[i34] = jya.e(jArr9, j16, true);
                                        j17 = j16 + jW111;
                                        iArr13[i34] = jya.a(jArr9, j17, z6);
                                        i35 = iArr14[i34];
                                        while (true) {
                                            i36 = iArr14[i34];
                                            if (i36 < 0) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr14[i34] = i36 - 1;
                                        }
                                        if (i36 < 0) {
                                            iArr14[i34] = i35;
                                            while (true) {
                                                i40 = iArr14[i34];
                                                if (i40 >= iArr13[i34]) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr14[i34] = i40 + 1;
                                            }
                                        }
                                        if (i23 == 2) {
                                            while (true) {
                                                i38 = iArr13[i34];
                                                if (i38 < jArr9.length - 1) {
                                                    break;
                                                    break;
                                                }
                                                i39 = i38 + 1;
                                                if (jArr9[i39] <= j17) {
                                                    break;
                                                    break;
                                                }
                                                iArr13[i34] = i39;
                                            }
                                        }
                                        int i7112 = iArr13[i34];
                                        i37 = iArr14[i34];
                                        int i7113 = (i7112 - i37) + i28;
                                        if (i26 != i37) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        z12 = z112 | z13;
                                        i26 = i7112;
                                        i28 = i7113;
                                    } else {
                                        iArr14 = iArr12;
                                        i34 = i27;
                                        z12 = z7;
                                    }
                                    i27 = i34 + 1;
                                    iArr7 = iArr13;
                                    z7 = z12;
                                    iArr6 = iArr14;
                                }
                                iArr8 = iArr6;
                                iArr9 = iArr7;
                                boolean z113 = z7;
                                if (i28 != i24) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                z9 = z113 | z8;
                                if (z9) {
                                    jArr10 = new long[i28];
                                } else {
                                    jArr10 = jArr6;
                                }
                                if (z9) {
                                    iArr10 = new int[i28];
                                } else {
                                    iArr10 = iArr4;
                                }
                                if (z9) {
                                    i20 = 0;
                                }
                                if (z9) {
                                    iArr11 = new int[i28];
                                } else {
                                    iArr11 = iArr5;
                                }
                                jArr11 = new long[i28];
                                i29 = 0;
                                z10 = false;
                                i30 = 0;
                                j14 = 0;
                                i31 = i20;
                                while (i29 < jArr8.length) {
                                    j15 = jArr7[i29];
                                    z11 = z9;
                                    i32 = iArr8[i29];
                                    long[] jArr116 = jArr8;
                                    i33 = iArr9[i29];
                                    jArr12 = jArr11;
                                    if (z11) {
                                        int i7114 = i33 - i32;
                                        System.arraycopy(jArr6, i32, jArr10, i30, i7114);
                                        System.arraycopy(iArr4, i32, iArr10, i30, i7114);
                                        System.arraycopy(iArr5, i32, iArr11, i30, i7114);
                                    }
                                    int i7115 = i31;
                                    while (i32 < i33) {
                                        int i7116 = i32;
                                        long[] jArr117 = jArr10;
                                        long j211 = ogaVarA.d;
                                        RoundingMode roundingMode7 = RoundingMode.DOWN;
                                        long jW112 = jya.W(j14, 1000000L, j211, roundingMode7);
                                        jW4 = jya.W(jArr9[i7116] - j15, 1000000L, ogaVarA.c, roundingMode7);
                                        if (jW4 < 0) {
                                            z10 = true;
                                        }
                                        jArr12[i30] = jW112 + jW4;
                                        if (!z11) {
                                        }
                                        i30++;
                                        i32 = i7116 + 1;
                                        jArr10 = jArr117;
                                    }
                                    j14 += jArr116[i29];
                                    i29++;
                                    i31 = i7115;
                                    z9 = z11;
                                    jArr8 = jArr116;
                                    jArr10 = jArr10;
                                    jArr11 = jArr12;
                                }
                                long[] jArr28 = jArr10;
                                long[] jArr29 = jArr11;
                                long jW113 = jya.W(j14, 1000000L, ogaVarA.d, RoundingMode.DOWN);
                                if (z10) {
                                    mx3 mx3VarA11 = bVar4.a();
                                    mx3VarA11.s = true;
                                    ogaVarA = ogaVarA.a(new b(mx3VarA11));
                                }
                                arrayList3 = arrayList3;
                                ehaVar = new eha(ogaVarA, jArr28, iArr10, i31, jArr29, iArr11, jW113);
                            } else if (jArr8[0] == 0) {
                                jArr7.getClass();
                                j18 = jArr7[0];
                                while (i41 < jArr9.length) {
                                    jArr9[i41] = jya.W(jArr9[i41] - j18, 1000000L, ogaVarA.c, RoundingMode.DOWN);
                                }
                                arrayList3 = arrayList3;
                                ehaVar = new eha(ogaVarA, jArr6, iArr4, i20, jArr9, iArr3, jya.W(j10 - j18, 1000000L, ogaVarA.c, RoundingMode.DOWN));
                            } else {
                                i25 = 1;
                                iArr5 = iArr3;
                                if (i23 == i25) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                iArr6 = new int[jArr8.length];
                                iArr7 = new int[jArr8.length];
                                jArr7.getClass();
                                i26 = 0;
                                i27 = 0;
                                z7 = false;
                                i28 = 0;
                                while (i27 < jArr8.length) {
                                    iArr12 = iArr6;
                                    iArr13 = iArr7;
                                    j16 = jArr7[i27];
                                    if (j16 != -1) {
                                        i34 = i27;
                                        boolean z114 = z7;
                                        long jW114 = jya.W(jArr8[i27], ogaVarA.c, ogaVarA.d, RoundingMode.DOWN);
                                        iArr14 = iArr12;
                                        iArr14[i34] = jya.e(jArr9, j16, true);
                                        j17 = j16 + jW114;
                                        iArr13[i34] = jya.a(jArr9, j17, z6);
                                        i35 = iArr14[i34];
                                        while (true) {
                                            i36 = iArr14[i34];
                                            if (i36 < 0) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr14[i34] = i36 - 1;
                                        }
                                        if (i36 < 0) {
                                            iArr14[i34] = i35;
                                            while (true) {
                                                i40 = iArr14[i34];
                                                if (i40 >= iArr13[i34]) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr14[i34] = i40 + 1;
                                            }
                                        }
                                        if (i23 == 2) {
                                            while (true) {
                                                i38 = iArr13[i34];
                                                if (i38 < jArr9.length - 1) {
                                                    break;
                                                    break;
                                                }
                                                i39 = i38 + 1;
                                                if (jArr9[i39] <= j17) {
                                                    break;
                                                    break;
                                                }
                                                iArr13[i34] = i39;
                                            }
                                        }
                                        int i7117 = iArr13[i34];
                                        i37 = iArr14[i34];
                                        int i7118 = (i7117 - i37) + i28;
                                        if (i26 != i37) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        z12 = z114 | z13;
                                        i26 = i7117;
                                        i28 = i7118;
                                    } else {
                                        iArr14 = iArr12;
                                        i34 = i27;
                                        z12 = z7;
                                    }
                                    i27 = i34 + 1;
                                    iArr7 = iArr13;
                                    z7 = z12;
                                    iArr6 = iArr14;
                                }
                                iArr8 = iArr6;
                                iArr9 = iArr7;
                                boolean z115 = z7;
                                if (i28 != i24) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                z9 = z115 | z8;
                                if (z9) {
                                    jArr10 = new long[i28];
                                } else {
                                    jArr10 = jArr6;
                                }
                                if (z9) {
                                    iArr10 = new int[i28];
                                } else {
                                    iArr10 = iArr4;
                                }
                                if (z9) {
                                    i20 = 0;
                                }
                                if (z9) {
                                    iArr11 = new int[i28];
                                } else {
                                    iArr11 = iArr5;
                                }
                                jArr11 = new long[i28];
                                i29 = 0;
                                z10 = false;
                                i30 = 0;
                                j14 = 0;
                                i31 = i20;
                                while (i29 < jArr8.length) {
                                    j15 = jArr7[i29];
                                    z11 = z9;
                                    i32 = iArr8[i29];
                                    long[] jArr118 = jArr8;
                                    i33 = iArr9[i29];
                                    jArr12 = jArr11;
                                    if (z11) {
                                        int i7119 = i33 - i32;
                                        System.arraycopy(jArr6, i32, jArr10, i30, i7119);
                                        System.arraycopy(iArr4, i32, iArr10, i30, i7119);
                                        System.arraycopy(iArr5, i32, iArr11, i30, i7119);
                                    }
                                    int i71110 = i31;
                                    while (i32 < i33) {
                                        int i71111 = i32;
                                        long[] jArr119 = jArr10;
                                        long j212 = ogaVarA.d;
                                        RoundingMode roundingMode8 = RoundingMode.DOWN;
                                        long jW115 = jya.W(j14, 1000000L, j212, roundingMode8);
                                        jW4 = jya.W(jArr9[i71111] - j15, 1000000L, ogaVarA.c, roundingMode8);
                                        if (jW4 < 0) {
                                            z10 = true;
                                        }
                                        jArr12[i30] = jW115 + jW4;
                                        if (!z11) {
                                        }
                                        i30++;
                                        i32 = i71111 + 1;
                                        jArr10 = jArr119;
                                    }
                                    j14 += jArr118[i29];
                                    i29++;
                                    i31 = i71110;
                                    z9 = z11;
                                    jArr8 = jArr118;
                                    jArr10 = jArr10;
                                    jArr11 = jArr12;
                                }
                                long[] jArr210 = jArr10;
                                long[] jArr211 = jArr11;
                                long jW116 = jya.W(j14, 1000000L, ogaVarA.d, RoundingMode.DOWN);
                                if (z10) {
                                    mx3 mx3VarA12 = bVar4.a();
                                    mx3VarA12.s = true;
                                    ogaVarA = ogaVarA.a(new b(mx3VarA12));
                                }
                                arrayList3 = arrayList3;
                                ehaVar = new eha(ogaVarA, jArr210, iArr10, i31, jArr211, iArr11, jW116);
                            }
                            arrayList3.add(ehaVar);
                        }
                        ehaVar = ehaVar2;
                    }
                    arrayList3.add(ehaVar);
                }
            }
            i42++;
            arrayList3 = arrayList3;
            arrayList2 = arrayList;
            io6Var2 = io6Var;
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:216:0x049d  */
    /* JADX WARN: Code duplicated, block: B:218:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:220:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:221:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:226:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:228:0x0500  */
    /* JADX WARN: Code duplicated, block: B:229:0x050f  */
    /* JADX WARN: Code duplicated, block: B:231:0x0515  */
    /* JADX WARN: Code duplicated, block: B:232:0x0524  */
    /* JADX WARN: Code duplicated, block: B:234:0x052a  */
    /* JADX WARN: Code duplicated, block: B:235:0x053a  */
    /* JADX WARN: Code duplicated, block: B:237:0x0543  */
    /* JADX WARN: Code duplicated, block: B:239:0x054e  */
    /* JADX WARN: Code duplicated, block: B:243:0x0575  */
    /* JADX WARN: Code duplicated, block: B:246:0x0581  */
    /* JADX WARN: Code duplicated, block: B:249:0x058b  */
    /* JADX WARN: Code duplicated, block: B:250:0x058e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0595  */
    /* JADX WARN: Code duplicated, block: B:257:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:260:0x05ae A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:264:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:267:0x05be  */
    /* JADX WARN: Code duplicated, block: B:270:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:272:0x05d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x05de  */
    /* JADX WARN: Code duplicated, block: B:279:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:280:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:282:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:349:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:425:0x0551 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:216:0x049d, please report this as an issue */
    public static void h(gl7 gl7Var, int i2, int i3, int i4, int i5, String str, int i6, DrmInitData drmInitData, yu0 yu0Var, int i7) throws ParserException {
        String str2;
        int i8;
        int i9;
        int i10;
        String str3;
        int i11;
        int i12;
        DrmInitData drmInitData2;
        String str4;
        ve9 ve9Var;
        int i13;
        int i14;
        List list;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean zH;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean zH2;
        int i25;
        int i26;
        boolean z;
        int i27;
        int iG;
        pd1 pd1Var;
        int i28;
        int i29;
        pd1 pd1Var2;
        int i30;
        String str5;
        h9c h9cVar;
        int i31;
        int i32 = i3;
        int i33 = i4;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        yu0 yu0Var2 = yu0Var;
        gl7Var.F(i32 + 16);
        gl7Var.G(16);
        int iZ = gl7Var.z();
        int iZ2 = gl7Var.z();
        gl7Var.G(50);
        int i34 = gl7Var.b;
        int iIntValue = i2;
        if (iIntValue == 1701733238) {
            Pair pairE = e(gl7Var, i32, i33);
            if (pairE != null) {
                iIntValue = ((Integer) pairE.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((qga) pairE.second).b);
                ((qga[]) yu0Var2.c)[i7] = (qga) pairE.second;
            }
            gl7Var.F(i34);
        }
        String str6 = MimeTypes.VIDEO_H263;
        if (iIntValue == 1831958048) {
            str2 = MimeTypes.VIDEO_MPEG;
        } else {
            str2 = iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        }
        float fX = 1.0f;
        List listOf = null;
        String str7 = null;
        byte[] bArrCopyOfRange = null;
        int i35 = -1;
        int i36 = -1;
        int i37 = -1;
        ByteBuffer byteBuffer = null;
        boolean z2 = false;
        int i38 = -1;
        int i39 = -1;
        int iG2 = -1;
        int i40 = 8;
        int i41 = 8;
        mr0 mr0Var = null;
        r10 r10Var = null;
        ve9 ve9Var2 = null;
        while (i34 - i32 < i33) {
            gl7Var.F(i34);
            int i42 = gl7Var.b;
            int iG3 = gl7Var.g();
            if (iG3 == 0 && gl7Var.b - i32 == i33) {
                break;
            }
            String str8 = "childAtomSize must be positive";
            te6.R("childAtomSize must be positive", iG3 > 0);
            int iG4 = gl7Var.g();
            if (iG4 == 1635148611) {
                te6.R(null, str2 == null);
                gl7Var.F(i42 + 8);
                ja0 ja0VarA = ja0.a(gl7Var);
                listOf = ja0VarA.a;
                yu0Var2.a = ja0VarA.b;
                if (!z2) {
                    fX = ja0VarA.k;
                }
                String str9 = ja0VarA.l;
                int i43 = ja0VarA.j;
                int i44 = ja0VarA.g;
                int i45 = ja0VarA.f3382h;
                str7 = str9;
                int i46 = ja0VarA.f3383i;
                int i47 = ja0VarA.e;
                i12 = ja0VarA.f;
                i11 = i47;
                drmInitData2 = drmInitDataCopyWithSchemeType;
                i10 = i34;
                i8 = i44;
                i14 = iIntValue;
                str3 = str6;
                i9 = i45;
                iG2 = i46;
                str4 = "video/avc";
                i36 = i43;
            } else {
                int i48 = i34;
                if (iG4 == 1752589123) {
                    te6.R(null, str2 == null);
                    gl7Var.F(i42 + 8);
                    ti4 ti4VarA = ti4.a(gl7Var, false, null);
                    listOf = ti4VarA.a;
                    yu0Var2.a = ti4VarA.b;
                    if (!z2) {
                        fX = ti4VarA.j;
                    }
                    int i49 = ti4VarA.k;
                    int i50 = ti4VarA.c;
                    String str10 = ti4VarA.l;
                    int i51 = ti4VarA.f4206i;
                    if (i51 != -1) {
                        i35 = i51;
                    }
                    int i52 = ti4VarA.f;
                    int i53 = ti4VarA.g;
                    int i54 = ti4VarA.f4205h;
                    int i55 = ti4VarA.d;
                    i12 = ti4VarA.e;
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    str4 = "video/hevc";
                    ve9Var2 = ti4VarA.m;
                    i14 = iIntValue;
                    str3 = str6;
                    i9 = i53;
                    i8 = i52;
                    iG2 = i54;
                    i10 = i48;
                    i37 = i50;
                    i36 = i49;
                    i11 = i55;
                    str7 = str10;
                } else {
                    String str11 = str6;
                    if (iG4 == 1818785347) {
                        te6.R("lhvC must follow hvcC atom", "video/hevc".equals(str2));
                        ve9 ve9Var3 = ve9Var2;
                        te6.R("must have at least two layers", ve9Var3 != null && ((ImmutableList) ve9Var3.b).size() >= 2);
                        gl7Var.F(i42 + 8);
                        ve9Var3.getClass();
                        ti4 ti4VarA2 = ti4.a(gl7Var, true, ve9Var3);
                        te6.R("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", yu0Var2.a == ti4VarA2.b);
                        int i56 = ti4VarA2.f;
                        int i57 = i38;
                        if (i56 != -1) {
                            te6.R("colorSpace must be the same for both views", i57 == i56);
                        }
                        int i58 = ti4VarA2.g;
                        int i59 = i39;
                        if (i58 != -1) {
                            te6.R("colorRange must be the same for both views", i59 == i58);
                        }
                        int i60 = ti4VarA2.f4205h;
                        if (i60 != -1) {
                            i31 = iG2;
                            te6.R("colorTransfer must be the same for both views", i31 == i60);
                        } else {
                            i31 = iG2;
                        }
                        int i61 = i40;
                        int i62 = i31;
                        te6.R("bitdepthLuma must be the same for both views", i61 == ti4VarA2.d);
                        int i63 = i41;
                        te6.R("bitdepthChroma must be the same for both views", i63 == ti4VarA2.e);
                        if (listOf != null) {
                            ev4 ev4VarBuilder = ImmutableList.builder();
                            ev4VarBuilder.f(listOf);
                            ev4VarBuilder.f(ti4VarA2.a);
                            listOf = ev4VarBuilder.b();
                        } else {
                            te6.R("initializationData must be already set from hvcC atom", false);
                        }
                        String str12 = ti4VarA2.l;
                        ve9Var2 = ve9Var3;
                        drmInitData2 = drmInitDataCopyWithSchemeType;
                        str4 = "video/mv-hevc";
                        i8 = i57;
                        i14 = iIntValue;
                        iG2 = i62;
                        i10 = i48;
                        str3 = str11;
                        i12 = i63;
                        str7 = str12;
                        i9 = i59;
                        i11 = i61;
                    } else {
                        i8 = i38;
                        i9 = i39;
                        iG2 = iG2;
                        ve9Var2 = ve9Var2;
                        i10 = i48;
                        str3 = str11;
                        i11 = i40;
                        i12 = i41;
                        if (iG4 == 1986361461) {
                            gl7Var.F(i42 + 8);
                            int i64 = gl7Var.b;
                            str4 = str2;
                            h9c h9cVar2 = null;
                            while (i64 - i42 < iG3) {
                                gl7Var.F(i64);
                                int iG5 = gl7Var.g();
                                int i65 = i64;
                                te6.R(str8, iG5 > 0);
                                if (gl7Var.g() == 1702454643) {
                                    gl7Var.F(i65 + 8);
                                    int i66 = gl7Var.b;
                                    while (true) {
                                        if (i66 - i65 >= iG5) {
                                            str5 = str8;
                                            h9cVar = null;
                                            break;
                                        }
                                        gl7Var.F(i66);
                                        int iG6 = gl7Var.g();
                                        te6.R(str8, iG6 > 0);
                                        str5 = str8;
                                        if (gl7Var.g() == 1937011305) {
                                            gl7Var.G(4);
                                            int iT = gl7Var.t();
                                            h9cVar = new h9c(new y20((iT & 1) == 1, (iT & 2) == 2, (iT & 8) == 8), 11);
                                            break;
                                        }
                                        i66 += iG6;
                                        str8 = str5;
                                    }
                                    h9cVar2 = h9cVar;
                                } else {
                                    str5 = str8;
                                    drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                                    iG5 = iG5;
                                }
                                i64 = i65 + iG5;
                                str8 = str5;
                                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                            }
                            drmInitData2 = drmInitDataCopyWithSchemeType;
                            ab6 ab6Var = h9cVar2 == null ? null : new ab6(h9cVar2, 10);
                            if (ab6Var != null) {
                                y20 y20Var = (y20) ((h9c) ab6Var.b).b;
                                if (ve9Var2 == null || ((ImmutableList) ve9Var2.b).size() < 2) {
                                    i30 = i35;
                                    if (i30 == -1) {
                                        i35 = y20Var.c ? 5 : 4;
                                    } else {
                                        i35 = i30;
                                    }
                                } else {
                                    te6.R("both eye views must be marked as available", y20Var.a && y20Var.b);
                                    te6.R("for MV-HEVC, eye_views_reversed must be set to false", !y20Var.c);
                                    i30 = i35;
                                    i35 = i30;
                                }
                            } else {
                                i30 = i35;
                                i35 = i30;
                            }
                        } else {
                            drmInitData2 = drmInitDataCopyWithSchemeType;
                            str4 = str2;
                            int i67 = i35;
                            if (iG4 == 1685480259 || iG4 == 1685485123) {
                                ve9Var = ve9Var2;
                                i13 = i67;
                                i14 = iIntValue;
                                list = listOf;
                                i15 = iG2;
                                tx2 tx2VarA = tx2.a(gl7Var);
                                if (tx2VarA != null) {
                                    str7 = tx2VarA.a;
                                    str4 = "video/dolby-vision";
                                }
                            } else {
                                int i68 = 7;
                                int i69 = 12;
                                if (iG4 == 1987076931) {
                                    te6.R(null, str4 == null);
                                    String str13 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                    gl7Var.F(i42 + 12);
                                    byte bT = (byte) gl7Var.t();
                                    byte bT2 = (byte) gl7Var.t();
                                    int iT2 = gl7Var.t();
                                    int i70 = iT2 >> 4;
                                    byte b = (byte) ((iT2 >> 1) & 7);
                                    if (str13.equals(MimeTypes.VIDEO_VP9)) {
                                        byte[] bArr = wb1.a;
                                        listOf = ImmutableList.of(new byte[]{1, 1, bT, 2, 1, bT2, 3, 1, (byte) i70, 4, 1, b});
                                    }
                                    boolean z3 = (iT2 & 1) != 0;
                                    int iT3 = gl7Var.t();
                                    int iT4 = gl7Var.t();
                                    int iF = pd1.f(iT3);
                                    int i71 = z3 ? 1 : 2;
                                    iG2 = pd1.g(iT4);
                                    str4 = str13;
                                    ve9Var2 = ve9Var2;
                                    i35 = i67;
                                    i11 = i70;
                                    i12 = i11;
                                    i8 = iF;
                                    i14 = iIntValue;
                                    i9 = i71;
                                } else {
                                    if (iG4 == 1635135811) {
                                        int i72 = iG3 - 8;
                                        byte[] bArr2 = new byte[i72];
                                        gl7Var.e(bArr2, 0, i72);
                                        ImmutableList immutableListOf = ImmutableList.of(bArr2);
                                        gl7Var.F(i42 + 8);
                                        byte[] bArr3 = gl7Var.a;
                                        b31 b31Var = new b31(bArr3, bArr3.length, 2, (byte) 0);
                                        b31Var.q(gl7Var.b * 8);
                                        b31Var.u(1);
                                        int i73 = b31Var.i(3);
                                        b31Var.t(6);
                                        boolean zH3 = b31Var.h();
                                        boolean zH4 = b31Var.h();
                                        int i74 = -1;
                                        if (i73 == 2 && zH3) {
                                            int i75 = zH4 ? 12 : 10;
                                            i19 = zH4 ? 12 : 10;
                                            i17 = i75;
                                        } else {
                                            if (i73 <= 2) {
                                                int i76 = zH3 ? 10 : 8;
                                                i19 = zH3 ? 10 : 8;
                                                i17 = i76;
                                            } else {
                                                i17 = -1;
                                                i18 = -1;
                                            }
                                            b31Var.t(13);
                                            b31Var.s();
                                            i20 = b31Var.i(4);
                                            if (i20 != 1) {
                                                te6.k0("BoxParsers", "Unsupported obu_type: " + i20);
                                                pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                            } else if (b31Var.h()) {
                                                te6.k0("BoxParsers", "Unsupported obu_extension_flag");
                                                pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                            } else {
                                                zH = b31Var.h();
                                                b31Var.s();
                                                if (zH || b31Var.i(8) <= 127) {
                                                    i21 = b31Var.i(3);
                                                    b31Var.s();
                                                    if (b31Var.h()) {
                                                        te6.k0("BoxParsers", "Unsupported reduced_still_picture_header");
                                                        pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                    } else if (b31Var.h()) {
                                                        te6.k0("BoxParsers", "Unsupported timing_info_present_flag");
                                                        pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                    } else {
                                                        if (b31Var.h()) {
                                                            te6.k0("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                            pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                        } else {
                                                            i22 = 5;
                                                            i23 = b31Var.i(5);
                                                            i24 = 0;
                                                            while (i24 <= i23) {
                                                                b31Var.t(i69);
                                                                if (b31Var.i(i22) > i68) {
                                                                    b31Var.s();
                                                                }
                                                                i24++;
                                                                i69 = 12;
                                                                i22 = 5;
                                                                i68 = 7;
                                                            }
                                                            int i77 = b31Var.i(4);
                                                            int i78 = b31Var.i(4);
                                                            b31Var.t(i77 + 1);
                                                            b31Var.t(i78 + 1);
                                                            if (b31Var.h()) {
                                                                b31Var.t(7);
                                                            }
                                                            b31Var.t(7);
                                                            zH2 = b31Var.h();
                                                            if (zH2) {
                                                                b31Var.t(2);
                                                            }
                                                            if (b31Var.h()) {
                                                                i25 = 1;
                                                                i26 = 2;
                                                            } else {
                                                                i25 = 1;
                                                                i26 = b31Var.i(1);
                                                            }
                                                            if (i26 > 0 && !b31Var.h()) {
                                                                b31Var.t(i25);
                                                            }
                                                            if (zH2) {
                                                                b31Var.t(3);
                                                            }
                                                            b31Var.t(3);
                                                            boolean zH5 = b31Var.h();
                                                            if (i21 == 2 && zH5) {
                                                                b31Var.s();
                                                            }
                                                            if (i21 == 1 && b31Var.h()) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            if (b31Var.h()) {
                                                                int i79 = b31Var.i(8);
                                                                int i80 = b31Var.i(8);
                                                                int i81 = b31Var.i(8);
                                                                if (z && i79 == 1 && i80 == 13 && i81 == 0) {
                                                                    i28 = 1;
                                                                } else {
                                                                    i28 = b31Var.i(1);
                                                                }
                                                                int iF2 = pd1.f(i79);
                                                                if (i28 == 1) {
                                                                    i29 = 1;
                                                                } else {
                                                                    i29 = 2;
                                                                }
                                                                i27 = iF2;
                                                                iG = pd1.g(i80);
                                                                i74 = i29;
                                                            } else {
                                                                i27 = -1;
                                                                iG = -1;
                                                            }
                                                            pd1Var = new pd1(i27, i74, iG, i17, i18, null);
                                                        }
                                                        int i82 = pd1Var.e;
                                                        int i83 = pd1Var.f;
                                                        int i84 = pd1Var.a;
                                                        int i85 = pd1Var.b;
                                                        listOf = immutableListOf;
                                                        ve9Var2 = ve9Var2;
                                                        i35 = i67;
                                                        iG2 = pd1Var.c;
                                                        str4 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                                        i11 = i82;
                                                        i12 = i83;
                                                        i14 = iIntValue;
                                                        i8 = i84;
                                                        i9 = i85;
                                                    }
                                                } else {
                                                    te6.k0("BoxParsers", "Excessive obu_size");
                                                    pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                }
                                            }
                                            pd1Var = pd1Var2;
                                            int i86 = pd1Var.e;
                                            int i87 = pd1Var.f;
                                            int i88 = pd1Var.a;
                                            int i89 = pd1Var.b;
                                            listOf = immutableListOf;
                                            ve9Var2 = ve9Var2;
                                            i35 = i67;
                                            iG2 = pd1Var.c;
                                            str4 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                            i11 = i86;
                                            i12 = i87;
                                            i14 = iIntValue;
                                            i8 = i88;
                                            i9 = i89;
                                        }
                                        i18 = i19;
                                        b31Var.t(13);
                                        b31Var.s();
                                        i20 = b31Var.i(4);
                                        if (i20 != 1) {
                                            te6.k0("BoxParsers", "Unsupported obu_type: " + i20);
                                            pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                        } else if (b31Var.h()) {
                                            te6.k0("BoxParsers", "Unsupported obu_extension_flag");
                                            pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                        } else {
                                            zH = b31Var.h();
                                            b31Var.s();
                                            if (zH) {
                                                i21 = b31Var.i(3);
                                                b31Var.s();
                                                if (b31Var.h()) {
                                                    te6.k0("BoxParsers", "Unsupported reduced_still_picture_header");
                                                    pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                } else if (b31Var.h()) {
                                                    te6.k0("BoxParsers", "Unsupported timing_info_present_flag");
                                                    pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                } else if (b31Var.h()) {
                                                    te6.k0("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                    pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                } else {
                                                    i22 = 5;
                                                    i23 = b31Var.i(5);
                                                    i24 = 0;
                                                    while (i24 <= i23) {
                                                        b31Var.t(i69);
                                                        if (b31Var.i(i22) > i68) {
                                                            b31Var.s();
                                                        }
                                                        i24++;
                                                        i69 = 12;
                                                        i22 = 5;
                                                        i68 = 7;
                                                    }
                                                    int i710 = b31Var.i(4);
                                                    int i711 = b31Var.i(4);
                                                    b31Var.t(i710 + 1);
                                                    b31Var.t(i711 + 1);
                                                    if (b31Var.h()) {
                                                        b31Var.t(7);
                                                    }
                                                    b31Var.t(7);
                                                    zH2 = b31Var.h();
                                                    if (zH2) {
                                                        b31Var.t(2);
                                                    }
                                                    if (b31Var.h()) {
                                                        i25 = 1;
                                                        i26 = 2;
                                                    } else {
                                                        i25 = 1;
                                                        i26 = b31Var.i(1);
                                                    }
                                                    if (i26 > 0) {
                                                        b31Var.t(i25);
                                                    }
                                                    if (zH2) {
                                                        b31Var.t(3);
                                                    }
                                                    b31Var.t(3);
                                                    boolean zH6 = b31Var.h();
                                                    if (i21 == 2) {
                                                        b31Var.s();
                                                    }
                                                    if (i21 == 1) {
                                                        z = false;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (b31Var.h()) {
                                                        int i712 = b31Var.i(8);
                                                        int i810 = b31Var.i(8);
                                                        int i811 = b31Var.i(8);
                                                        if (z) {
                                                            i28 = b31Var.i(1);
                                                        } else {
                                                            i28 = b31Var.i(1);
                                                        }
                                                        int iF3 = pd1.f(i712);
                                                        if (i28 == 1) {
                                                            i29 = 1;
                                                        } else {
                                                            i29 = 2;
                                                        }
                                                        i27 = iF3;
                                                        iG = pd1.g(i810);
                                                        i74 = i29;
                                                    } else {
                                                        i27 = -1;
                                                        iG = -1;
                                                    }
                                                    pd1Var = new pd1(i27, i74, iG, i17, i18, null);
                                                }
                                            } else {
                                                i21 = b31Var.i(3);
                                                b31Var.s();
                                                if (b31Var.h()) {
                                                    te6.k0("BoxParsers", "Unsupported reduced_still_picture_header");
                                                    pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                } else if (b31Var.h()) {
                                                    te6.k0("BoxParsers", "Unsupported timing_info_present_flag");
                                                    pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                } else if (b31Var.h()) {
                                                    te6.k0("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                    pd1Var2 = new pd1(-1, -1, -1, i17, i18, null);
                                                } else {
                                                    i22 = 5;
                                                    i23 = b31Var.i(5);
                                                    i24 = 0;
                                                    while (i24 <= i23) {
                                                        b31Var.t(i69);
                                                        if (b31Var.i(i22) > i68) {
                                                            b31Var.s();
                                                        }
                                                        i24++;
                                                        i69 = 12;
                                                        i22 = 5;
                                                        i68 = 7;
                                                    }
                                                    int i713 = b31Var.i(4);
                                                    int i714 = b31Var.i(4);
                                                    b31Var.t(i713 + 1);
                                                    b31Var.t(i714 + 1);
                                                    if (b31Var.h()) {
                                                        b31Var.t(7);
                                                    }
                                                    b31Var.t(7);
                                                    zH2 = b31Var.h();
                                                    if (zH2) {
                                                        b31Var.t(2);
                                                    }
                                                    if (b31Var.h()) {
                                                        i25 = 1;
                                                        i26 = 2;
                                                    } else {
                                                        i25 = 1;
                                                        i26 = b31Var.i(1);
                                                    }
                                                    if (i26 > 0) {
                                                        b31Var.t(i25);
                                                    }
                                                    if (zH2) {
                                                        b31Var.t(3);
                                                    }
                                                    b31Var.t(3);
                                                    boolean zH7 = b31Var.h();
                                                    if (i21 == 2) {
                                                        b31Var.s();
                                                    }
                                                    if (i21 == 1) {
                                                        z = false;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (b31Var.h()) {
                                                        int i715 = b31Var.i(8);
                                                        int i812 = b31Var.i(8);
                                                        int i813 = b31Var.i(8);
                                                        if (z) {
                                                            i28 = b31Var.i(1);
                                                        } else {
                                                            i28 = b31Var.i(1);
                                                        }
                                                        int iF4 = pd1.f(i715);
                                                        if (i28 == 1) {
                                                            i29 = 1;
                                                        } else {
                                                            i29 = 2;
                                                        }
                                                        i27 = iF4;
                                                        iG = pd1.g(i812);
                                                        i74 = i29;
                                                    } else {
                                                        i27 = -1;
                                                        iG = -1;
                                                    }
                                                    pd1Var = new pd1(i27, i74, iG, i17, i18, null);
                                                }
                                            }
                                            int i814 = pd1Var.e;
                                            int i815 = pd1Var.f;
                                            int i816 = pd1Var.a;
                                            int i817 = pd1Var.b;
                                            listOf = immutableListOf;
                                            ve9Var2 = ve9Var2;
                                            i35 = i67;
                                            iG2 = pd1Var.c;
                                            str4 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                            i11 = i814;
                                            i12 = i815;
                                            i14 = iIntValue;
                                            i8 = i816;
                                            i9 = i817;
                                        }
                                        pd1Var = pd1Var2;
                                        int i818 = pd1Var.e;
                                        int i819 = pd1Var.f;
                                        int i8110 = pd1Var.a;
                                        int i8111 = pd1Var.b;
                                        listOf = immutableListOf;
                                        ve9Var2 = ve9Var2;
                                        i35 = i67;
                                        iG2 = pd1Var.c;
                                        str4 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                        i11 = i818;
                                        i12 = i819;
                                        i14 = iIntValue;
                                        i8 = i8110;
                                        i9 = i8111;
                                    } else if (iG4 == 1668050025) {
                                        ByteBuffer byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                        byteBufferOrder.position(21);
                                        byteBufferOrder.putShort(gl7Var.q());
                                        byteBufferOrder.putShort(gl7Var.q());
                                        byteBuffer = byteBufferOrder;
                                        i35 = i67;
                                    } else {
                                        if (iG4 == 1835295606) {
                                            ByteBuffer byteBufferOrder2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                            short sQ = gl7Var.q();
                                            short sQ2 = gl7Var.q();
                                            short sQ3 = gl7Var.q();
                                            short sQ4 = gl7Var.q();
                                            short sQ5 = gl7Var.q();
                                            ve9Var = ve9Var2;
                                            short sQ6 = gl7Var.q();
                                            i14 = iIntValue;
                                            short sQ7 = gl7Var.q();
                                            list = listOf;
                                            short sQ8 = gl7Var.q();
                                            long jV = gl7Var.v();
                                            long jV2 = gl7Var.v();
                                            i13 = i67;
                                            byteBufferOrder2.position(1);
                                            byteBufferOrder2.putShort(sQ5);
                                            byteBufferOrder2.putShort(sQ6);
                                            byteBufferOrder2.putShort(sQ);
                                            byteBufferOrder2.putShort(sQ2);
                                            byteBufferOrder2.putShort(sQ3);
                                            byteBufferOrder2.putShort(sQ4);
                                            byteBufferOrder2.putShort(sQ7);
                                            byteBufferOrder2.putShort(sQ8);
                                            byteBufferOrder2.putShort((short) (jV / 10000));
                                            byteBufferOrder2.putShort((short) (jV2 / 10000));
                                            byteBuffer = byteBufferOrder2;
                                        } else {
                                            ve9Var = ve9Var2;
                                            i13 = i67;
                                            i14 = iIntValue;
                                            list = listOf;
                                            if (iG4 == 1681012275) {
                                                te6.R(null, str4 == null);
                                                ve9Var2 = ve9Var;
                                                str4 = str3;
                                                listOf = list;
                                                i35 = i13;
                                            } else if (iG4 == 1702061171) {
                                                te6.R(null, str4 == null);
                                                r10 r10VarA = a(i42, gl7Var);
                                                String str14 = r10VarA.a;
                                                byte[] bArr4 = r10VarA.b;
                                                listOf = bArr4 != null ? ImmutableList.of(bArr4) : list;
                                                r10Var = r10VarA;
                                                str4 = str14;
                                                ve9Var2 = ve9Var;
                                                i35 = i13;
                                            } else if (iG4 == 1651798644) {
                                                gl7Var.F(i42 + 8);
                                                gl7Var.G(4);
                                                mr0Var = new mr0(gl7Var.v(), gl7Var.v());
                                            } else if (iG4 == 1885434736) {
                                                gl7Var.F(i42 + 8);
                                                fX = gl7Var.x() / gl7Var.x();
                                                ve9Var2 = ve9Var;
                                                iG2 = iG2;
                                                listOf = list;
                                                i35 = i13;
                                                z2 = true;
                                            } else if (iG4 == 1937126244) {
                                                int i90 = i42 + 8;
                                                while (true) {
                                                    if (i90 - i42 >= iG3) {
                                                        bArrCopyOfRange = null;
                                                        break;
                                                    }
                                                    gl7Var.F(i90);
                                                    int iG7 = gl7Var.g();
                                                    if (gl7Var.g() == 1886547818) {
                                                        bArrCopyOfRange = Arrays.copyOfRange(gl7Var.a, i90, iG7 + i90);
                                                        break;
                                                    }
                                                    i90 += iG7;
                                                }
                                            } else if (iG4 == 1936995172) {
                                                int iT5 = gl7Var.t();
                                                gl7Var.G(3);
                                                if (iT5 != 0) {
                                                    i16 = i13;
                                                } else {
                                                    int iT6 = gl7Var.t();
                                                    if (iT6 == 0) {
                                                        i16 = 0;
                                                    } else if (iT6 == 1) {
                                                        i16 = 1;
                                                    } else if (iT6 == 2) {
                                                        i16 = 2;
                                                    } else if (iT6 != 3) {
                                                        i16 = i13;
                                                    } else {
                                                        i16 = 3;
                                                    }
                                                }
                                                ve9Var2 = ve9Var;
                                                i35 = i16;
                                                iG2 = iG2;
                                                listOf = list;
                                            } else if (iG4 == 1634760259) {
                                                int i91 = iG3 - 12;
                                                byte[] bArr5 = new byte[i91];
                                                gl7Var.F(i42 + 12);
                                                int i92 = 0;
                                                gl7Var.e(bArr5, 0, i91);
                                                ImmutableList immutableListOf2 = ImmutableList.of(bArr5);
                                                gl7 gl7Var2 = new gl7(bArr5);
                                                b31 b31Var2 = new b31(bArr5, i91, 2, (byte) 0);
                                                b31Var2.q(gl7Var2.b * 8);
                                                b31Var2.u(1);
                                                int i93 = b31Var2.i(8);
                                                int i94 = 0;
                                                int i95 = -1;
                                                int i96 = -1;
                                                int i97 = -1;
                                                int i98 = -1;
                                                int i99 = -1;
                                                while (i94 < i93) {
                                                    b31Var2.u(1);
                                                    int i100 = b31Var2.i(8);
                                                    int i101 = i98;
                                                    int iG8 = i97;
                                                    int i102 = i96;
                                                    int iF5 = i95;
                                                    int i103 = i92;
                                                    while (i103 < i100) {
                                                        b31Var2.t(6);
                                                        boolean zH8 = b31Var2.h();
                                                        b31Var2.s();
                                                        b31Var2.u(11);
                                                        b31Var2.t(4);
                                                        i99 = b31Var2.i(4) + 8;
                                                        b31Var2.u(1);
                                                        if (zH8) {
                                                            int i104 = b31Var2.i(8);
                                                            int i105 = b31Var2.i(8);
                                                            b31Var2.u(1);
                                                            boolean zH9 = b31Var2.h();
                                                            iF5 = pd1.f(i104);
                                                            int i106 = zH9 ? 1 : 2;
                                                            iG8 = pd1.g(i105);
                                                            i102 = i106;
                                                        }
                                                        i103++;
                                                        i101 = i99;
                                                    }
                                                    i94++;
                                                    i95 = iF5;
                                                    i96 = i102;
                                                    i97 = iG8;
                                                    i98 = i101;
                                                    i92 = 0;
                                                }
                                                listOf = immutableListOf2;
                                                i8 = i95;
                                                i9 = i96;
                                                iG2 = i97;
                                                ve9Var2 = ve9Var;
                                                i12 = i98;
                                                i11 = i99;
                                                i35 = i13;
                                                str4 = "video/apv";
                                            } else {
                                                if (iG4 == 1668246642) {
                                                    i15 = iG2;
                                                    if (i8 == -1 && i15 == -1) {
                                                        int iG9 = gl7Var.g();
                                                        if (iG9 == 1852009592 || iG9 == 1852009571) {
                                                            int iZ3 = gl7Var.z();
                                                            int iZ4 = gl7Var.z();
                                                            gl7Var.G(2);
                                                            boolean z4 = iG3 == 19 && (gl7Var.t() & 128) != 0;
                                                            int iF6 = pd1.f(iZ3);
                                                            int i107 = z4 ? 1 : 2;
                                                            iG2 = pd1.g(iZ4);
                                                            i9 = i107;
                                                            i8 = iF6;
                                                        } else {
                                                            te6.J0("Unsupported color type: ".concat(p10.d(iG9)));
                                                        }
                                                    }
                                                    ve9Var2 = ve9Var;
                                                    listOf = list;
                                                    i35 = i13;
                                                } else {
                                                    i15 = iG2;
                                                }
                                            }
                                        }
                                        ve9Var2 = ve9Var;
                                        listOf = list;
                                        i35 = i13;
                                    }
                                }
                            }
                            iG2 = i15;
                            ve9Var2 = ve9Var;
                            listOf = list;
                            i35 = i13;
                        }
                        i14 = iIntValue;
                        iG2 = iG2;
                    }
                }
            }
            int i108 = i10 + iG3;
            i33 = i4;
            yu0Var2 = yu0Var;
            i38 = i8;
            str6 = str3;
            str2 = str4;
            iIntValue = i14;
            drmInitDataCopyWithSchemeType = drmInitData2;
            i34 = i108;
            i40 = i11;
            i41 = i12;
            i39 = i9;
            i32 = i3;
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        List list2 = listOf;
        int i109 = i35;
        int i110 = i38;
        int i111 = i39;
        int i112 = iG2;
        int i113 = i40;
        int i114 = i41;
        String str15 = str2;
        if (str15 == null) {
            return;
        }
        mx3 mx3Var = new mx3();
        mx3Var.a = Integer.toString(i5);
        mx3Var.m = rk6.p(str15);
        mx3Var.j = str7;
        mx3Var.t = iZ;
        mx3Var.u = iZ2;
        mx3Var.x = fX;
        mx3Var.w = i6;
        mx3Var.y = bArrCopyOfRange;
        mx3Var.z = i109;
        mx3Var.p = list2;
        mx3Var.o = i36;
        mx3Var.B = i37;
        mx3Var.q = drmInitData3;
        mx3Var.d = str;
        mx3Var.A = new pd1(i110, i111, i112, i113, i114, byteBuffer != null ? byteBuffer.array() : null);
        mr0 mr0Var2 = mr0Var;
        if (mr0Var2 != null) {
            mx3Var.f3678h = a.e(mr0Var2.a);
            mx3Var.f3679i = a.e(mr0Var2.b);
        } else {
            r10 r10Var2 = r10Var;
            if (r10Var2 != null) {
                mx3Var.f3678h = a.e(r10Var2.c);
                mx3Var.f3679i = a.e(r10Var2.d);
            }
        }
        yu0Var.d = new b(mx3Var);
    }
}
