package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t96 implements bi3 {
    public static final byte[] f0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] g0;
    public static final byte[] h0;
    public static final byte[] i0;
    public static final UUID j0;
    public static final Map k0;
    public long A;
    public boolean B;
    public long C;
    public long D;
    public long E;
    public g06 F;
    public g06 G;
    public boolean H;
    public boolean I;
    public int J;
    public long K;
    public long L;
    public int M;
    public int N;
    public int[] O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public long U;
    public int V;
    public int W;
    public int X;
    public boolean Y;
    public boolean Z;
    public final r72 a;
    public boolean a0;
    public final oza b;
    public int b0;
    public final SparseArray c;
    public byte c0;
    public final boolean d;
    public boolean d0;
    public final boolean e;
    public fi3 e0;
    public final x1a f;
    public final gl7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gl7 f4183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gl7 f4184i;
    public final gl7 j;
    public final gl7 k;
    public final gl7 l;
    public final gl7 m;
    public final gl7 n;
    public final gl7 o;
    public final gl7 p;
    public ByteBuffer q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public r96 x;
    public boolean y;
    public int z;

    static {
        int i2 = jya.a;
        g0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        h0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        i0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        j0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        k5c.z(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        k5c.z(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        k0 = Collections.unmodifiableMap(map);
    }

    public t96(x1a x1aVar, int i2) {
        r72 r72Var = new r72(0);
        this.s = -1L;
        this.t = C.TIME_UNSET;
        this.u = C.TIME_UNSET;
        this.v = C.TIME_UNSET;
        this.C = -1L;
        this.D = -1L;
        this.E = C.TIME_UNSET;
        this.a = r72Var;
        r72Var.g = new h9c(this, 28);
        this.f = x1aVar;
        this.d = (i2 & 1) == 0;
        this.e = (i2 & 2) == 0;
        this.b = new oza(0);
        this.c = new SparseArray();
        this.f4184i = new gl7(4);
        this.j = new gl7(ByteBuffer.allocate(4).putInt(-1).array());
        this.k = new gl7(4);
        this.g = new gl7(ofa.b);
        this.f4183h = new gl7(4);
        this.l = new gl7();
        this.m = new gl7();
        this.n = new gl7(8);
        this.o = new gl7();
        this.p = new gl7();
        this.O = new int[1];
    }

    public static byte[] h(long j, long j2, String str) {
        bxb.h(j != C.TIME_UNSET);
        int i2 = (int) (j / 3600000000L);
        long j3 = j - (((long) i2) * 3600000000L);
        int i3 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i3) * 60000000);
        int i4 = (int) (j4 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (((long) i4) * 1000000)) / j2)));
        int i5 = jya.a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    public final void a(int i2) {
        if (this.F == null || this.G == null) {
            throw ParserException.createForMalformedContainer("Element " + i2 + " must be in a Cues", null);
        }
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        if (this.e) {
            fi3Var = new h20(fi3Var, this.f);
        }
        this.e0 = fi3Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:235:0x038d  */
    /* JADX WARN: Code duplicated, block: B:532:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:537:0x0900  */
    /* JADX WARN: Code duplicated, block: B:538:0x0902  */
    /* JADX WARN: Code duplicated, block: B:541:0x0913  */
    /* JADX WARN: Code duplicated, block: B:542:0x0920  */
    /* JADX WARN: Code duplicated, block: B:544:0x0926  */
    /* JADX WARN: Code duplicated, block: B:546:0x092a  */
    /* JADX WARN: Code duplicated, block: B:548:0x092f  */
    /* JADX WARN: Code duplicated, block: B:551:0x0937  */
    /* JADX WARN: Code duplicated, block: B:553:0x093c  */
    /* JADX WARN: Code duplicated, block: B:556:0x0941  */
    /* JADX WARN: Code duplicated, block: B:559:0x094f  */
    /* JADX WARN: Code duplicated, block: B:562:0x0955  */
    /* JADX WARN: Code duplicated, block: B:564:0x095b  */
    /* JADX WARN: Code duplicated, block: B:584:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:586:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:589:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:592:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:595:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:614:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:616:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:618:0x0aba  */
    /* JADX WARN: Code duplicated, block: B:634:0x0ae6  */
    /* JADX WARN: Code duplicated, block: B:639:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:640:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v46, types: [java.lang.Object, r96] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.lang.Throwable] */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        di3 di3Var2;
        boolean z;
        int i2;
        boolean z2;
        String str;
        long j;
        int i3;
        int iA;
        t96 t96Var;
        boolean z3;
        byte b;
        t96 t96Var2;
        List listOf;
        int iA2;
        int i4;
        int i5;
        int i6;
        List list;
        Throwable th;
        Pair pair;
        String str2;
        List list2;
        String str3;
        List list3;
        List listOf2;
        t96 t96Var3;
        List list4;
        List list5;
        int i7;
        mx3 mx3Var;
        boolean zK;
        int i8;
        int i9;
        int i10;
        float f;
        pd1 pd1Var;
        String str4;
        int iIntValue;
        int i11;
        byte[] bArr;
        int i12;
        int i13;
        int i14;
        String str5;
        String str6;
        tx2 tx2VarA;
        m99 na0Var;
        int i15;
        int i16;
        long[] jArr;
        long[] jArrCopyOf;
        t96 t96Var4 = this;
        t96Var4.I = false;
        boolean z4 = true;
        while (true) {
            int i17 = -1;
            if (!z4 || t96Var4.I) {
                break;
            }
            r72 r72Var = t96Var4.a;
            oza ozaVar = (oza) r72Var.f;
            ArrayDeque arrayDeque = r72Var.b;
            bxb.n((h9c) r72Var.g);
            while (true) {
                p72 p72Var = (p72) arrayDeque.peek();
                if (p72Var == null || di3Var.getPosition() < p72Var.b) {
                    int i18 = 0;
                    if (r72Var.c == 0) {
                        di3Var2 = di3Var;
                        int i19 = 4;
                        long jC = ozaVar.c(di3Var2, true, false, 4);
                        if (jC == -2) {
                            byte[] bArr2 = r72Var.a;
                            di3Var2.resetPeekPosition();
                            while (true) {
                                di3Var2.peekFully(bArr2, i18, i19);
                                byte b2 = bArr2[i18];
                                int i20 = 0;
                                while (true) {
                                    long[] jArr2 = oza.d;
                                    if (i20 >= 8) {
                                        i3 = -1;
                                        break;
                                    }
                                    if ((jArr2[i20] & ((long) b2)) != 0) {
                                        i3 = i20 + 1;
                                        break;
                                    }
                                    i20++;
                                }
                                if (i3 != -1 && i3 <= 4) {
                                    iA = (int) oza.a(bArr2, i3, false);
                                    Object obj = ((h9c) r72Var.g).b;
                                    if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                        break;
                                    }
                                }
                                di3Var2.skipFully(1);
                                i18 = 0;
                                i19 = 4;
                            }
                            di3Var2.skipFully(i3);
                            j = iA;
                        } else {
                            j = jC;
                        }
                        z = true;
                        if (j == -1) {
                            z4 = false;
                            z2 = false;
                            break;
                        }
                        r72Var.d = (int) j;
                        r72Var.c = 1;
                    } else {
                        di3Var2 = di3Var;
                        z = true;
                    }
                    if (r72Var.c == z) {
                        r72Var.e = ozaVar.c(di3Var2, false, z, 8);
                        r72Var.c = 2;
                    }
                    h9c h9cVar = (h9c) r72Var.g;
                    int i21 = r72Var.d;
                    Object obj2 = h9cVar.b;
                    switch (i21) {
                        case MRAID_JS_WRITE_FAILED_VALUE:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 241:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            i2 = 2;
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            i2 = 3;
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            i2 = 1;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i2 = 4;
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            i2 = 5;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    if (i2 == 0) {
                        di3Var2.skipFully((int) r72Var.e);
                        r72Var.c = 0;
                        i17 = -1;
                    } else if (i2 == 1) {
                        long position = di3Var2.getPosition();
                        arrayDeque.push(new p72(r72Var.d, r72Var.e + position));
                        h9c h9cVar2 = (h9c) r72Var.g;
                        int i22 = r72Var.d;
                        long j2 = r72Var.e;
                        t96 t96Var5 = (t96) h9cVar2.b;
                        bxb.n(t96Var5.e0);
                        if (i22 != 160) {
                            if (i22 == 174) {
                                r96 r96Var = new r96();
                                r96Var.n = -1;
                                r96Var.o = -1;
                                r96Var.p = -1;
                                r96Var.q = -1;
                                r96Var.r = -1;
                                r96Var.s = 0;
                                r96Var.t = -1;
                                r96Var.u = 0.0f;
                                r96Var.v = 0.0f;
                                r96Var.w = 0.0f;
                                r96Var.x = null;
                                r96Var.y = -1;
                                r96Var.z = false;
                                r96Var.A = -1;
                                r96Var.B = -1;
                                r96Var.C = -1;
                                r96Var.D = 1000;
                                r96Var.E = 200;
                                r96Var.F = -1.0f;
                                r96Var.G = -1.0f;
                                r96Var.H = -1.0f;
                                r96Var.I = -1.0f;
                                r96Var.J = -1.0f;
                                r96Var.K = -1.0f;
                                r96Var.L = -1.0f;
                                r96Var.M = -1.0f;
                                r96Var.N = -1.0f;
                                r96Var.O = -1.0f;
                                r96Var.Q = 1;
                                r96Var.R = -1;
                                r96Var.S = 8000;
                                r96Var.T = 0L;
                                r96Var.U = 0L;
                                r96Var.X = true;
                                r96Var.Y = "eng";
                                t96Var5.x = r96Var;
                                r96Var.a = t96Var5.w;
                            } else if (i22 == 187) {
                                z2 = false;
                                t96Var5.H = false;
                            } else if (i22 == 19899) {
                                t96Var5.z = -1;
                                t96Var5.A = -1L;
                            } else if (i22 == 20533) {
                                t96Var5.f(i22);
                                t96Var5.x.f4023i = true;
                            } else if (i22 == 21968) {
                                t96Var5.f(i22);
                                t96Var5.x.z = true;
                            } else if (i22 == 408125543) {
                                long j3 = t96Var5.s;
                                if (j3 != -1 && j3 != position) {
                                    throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
                                }
                                t96Var5.s = position;
                                t96Var5.r = j2;
                            } else if (i22 == 475249515) {
                                t96Var5.F = new g06((byte) 0, 0);
                                t96Var5.G = new g06((byte) 0, 0);
                            } else if (i22 == 524531317 && !t96Var5.y) {
                                if (!t96Var5.d || t96Var5.C == -1) {
                                    t96Var5.e0.f(new na0(t96Var5.v));
                                    t96Var5.y = true;
                                } else {
                                    t96Var5.B = true;
                                }
                            }
                            z2 = false;
                        } else {
                            z2 = false;
                            t96Var5.T = false;
                            t96Var5.U = 0L;
                        }
                        r72Var.c = z2 ? 1 : 0;
                    } else if (i2 == 2) {
                        long j4 = r72Var.e;
                        if (j4 > 8) {
                            throw ParserException.createForMalformedContainer("Invalid integer size: " + r72Var.e, null);
                        }
                        h9cVar.z(i21, r72Var.a(di3Var2, (int) j4));
                        z2 = false;
                        r72Var.c = 0;
                    } else if (i2 == 3) {
                        long j5 = r72Var.e;
                        if (j5 > 2147483647L) {
                            throw ParserException.createForMalformedContainer("String element size: " + r72Var.e, null);
                        }
                        int i23 = (int) j5;
                        if (i23 == 0) {
                            str = "";
                        } else {
                            byte[] bArr3 = new byte[i23];
                            di3Var2.readFully(bArr3, 0, i23);
                            while (i23 > 0 && bArr3[i23 - 1] == 0) {
                                i23--;
                            }
                            str = new String(bArr3, 0, i23);
                        }
                        t96 t96Var6 = (t96) h9cVar.b;
                        if (i21 == 134) {
                            t96Var6.f(i21);
                            t96Var6.x.c = str;
                        } else if (i21 == 17026) {
                            if (!"webm".equals(str) && !"matroska".equals(str)) {
                                throw ParserException.createForMalformedContainer("DocType " + str + " not supported", null);
                            }
                            t96Var6.w = str.equals("webm");
                        } else if (i21 == 21358) {
                            t96Var6.f(i21);
                            t96Var6.x.b = str;
                        } else if (i21 == 2274716) {
                            t96Var6.f(i21);
                            t96Var6.x.Y = str;
                        }
                        z2 = false;
                        r72Var.c = 0;
                    } else if (i2 == 4) {
                        h9cVar.t(i21, (int) r72Var.e, di3Var2);
                        z2 = false;
                        r72Var.c = 0;
                    } else {
                        if (i2 != 5) {
                            throw ParserException.createForMalformedContainer("Invalid element type " + i2, null);
                        }
                        long j6 = r72Var.e;
                        if (j6 != 4 && j6 != 8) {
                            throw ParserException.createForMalformedContainer("Invalid float size: " + r72Var.e, null);
                        }
                        int i24 = (int) j6;
                        long jA = r72Var.a(di3Var2, i24);
                        double dIntBitsToFloat = i24 == 4 ? Float.intBitsToFloat((int) jA) : Double.longBitsToDouble(jA);
                        t96 t96Var7 = (t96) h9cVar.b;
                        if (i21 == 181) {
                            t96Var7.f(i21);
                            t96Var7.x.S = (int) dIntBitsToFloat;
                        } else if (i21 != 17545) {
                            switch (i21) {
                                case 21969:
                                    t96Var7.f(i21);
                                    t96Var7.x.F = (float) dIntBitsToFloat;
                                    break;
                                case 21970:
                                    t96Var7.f(i21);
                                    t96Var7.x.G = (float) dIntBitsToFloat;
                                    break;
                                case 21971:
                                    t96Var7.f(i21);
                                    t96Var7.x.H = (float) dIntBitsToFloat;
                                    break;
                                case 21972:
                                    t96Var7.f(i21);
                                    t96Var7.x.I = (float) dIntBitsToFloat;
                                    break;
                                case 21973:
                                    t96Var7.f(i21);
                                    t96Var7.x.J = (float) dIntBitsToFloat;
                                    break;
                                case 21974:
                                    t96Var7.f(i21);
                                    t96Var7.x.K = (float) dIntBitsToFloat;
                                    break;
                                case 21975:
                                    t96Var7.f(i21);
                                    t96Var7.x.L = (float) dIntBitsToFloat;
                                    break;
                                case 21976:
                                    t96Var7.f(i21);
                                    t96Var7.x.M = (float) dIntBitsToFloat;
                                    break;
                                case 21977:
                                    t96Var7.f(i21);
                                    t96Var7.x.N = (float) dIntBitsToFloat;
                                    break;
                                case 21978:
                                    t96Var7.f(i21);
                                    t96Var7.x.O = (float) dIntBitsToFloat;
                                    break;
                                default:
                                    switch (i21) {
                                        case 30323:
                                            t96Var7.f(i21);
                                            t96Var7.x.u = (float) dIntBitsToFloat;
                                            break;
                                        case 30324:
                                            t96Var7.f(i21);
                                            t96Var7.x.v = (float) dIntBitsToFloat;
                                            break;
                                        case 30325:
                                            t96Var7.f(i21);
                                            t96Var7.x.w = (float) dIntBitsToFloat;
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            t96Var7.u = (long) dIntBitsToFloat;
                        }
                        z2 = false;
                        r72Var.c = 0;
                    }
                } else {
                    h9c h9cVar3 = (h9c) r72Var.g;
                    int i25 = ((p72) arrayDeque.pop()).a;
                    t96 t96Var8 = (t96) h9cVar3.b;
                    SparseArray sparseArray = t96Var8.c;
                    bxb.n(t96Var8.e0);
                    if (i25 == 160) {
                        if (t96Var8.J == 2) {
                            r96 r96Var2 = (r96) sparseArray.get(t96Var8.P);
                            r96Var2.Z.getClass();
                            if (t96Var8.U > 0 && "A_OPUS".equals(r96Var2.c)) {
                                gl7 gl7Var = t96Var8.p;
                                byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(t96Var8.U).array();
                                gl7Var.getClass();
                                gl7Var.D(bArrArray, bArrArray.length);
                            }
                            int i26 = 0;
                            for (int i27 = 0; i27 < t96Var8.N; i27++) {
                                i26 += t96Var8.O[i27];
                            }
                            int i28 = 0;
                            while (i28 < t96Var8.N) {
                                long j7 = t96Var8.K + ((long) ((r96Var2.f * i28) / 1000));
                                int i29 = t96Var8.R;
                                if (i28 == 0 && !t96Var8.T) {
                                    i29 |= 1;
                                }
                                int i30 = t96Var8.O[i28];
                                int i31 = i26 - i30;
                                t96Var8.g(r96Var2, j7, i29, i30, i31);
                                i28++;
                                i26 = i31;
                            }
                            z3 = false;
                            t96Var8.J = 0;
                        }
                        di3Var2 = di3Var;
                        z2 = z3;
                    } else if (i25 == 174) {
                        ?? r3 = t96Var8.x;
                        bxb.n(r3);
                        String str7 = r3.c;
                        if (str7 == null) {
                            throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
                        }
                        switch (str7) {
                            case "V_MPEG4/ISO/AP":
                            case "V_MPEG4/ISO/SP":
                            case "A_MS/ACM":
                            case "A_TRUEHD":
                            case "A_VORBIS":
                            case "A_MPEG/L2":
                            case "A_MPEG/L3":
                            case "V_MS/VFW/FOURCC":
                            case "S_DVBSUB":
                            case "V_MPEG4/ISO/ASP":
                            case "V_MPEG4/ISO/AVC":
                            case "S_VOBSUB":
                            case "A_DTS/LOSSLESS":
                            case "A_AAC":
                            case "A_AC3":
                            case "A_DTS":
                            case "V_AV1":
                            case "V_VP8":
                            case "V_VP9":
                            case "S_HDMV/PGS":
                            case "V_THEORA":
                            case "A_DTS/EXPRESS":
                            case "A_PCM/FLOAT/IEEE":
                            case "A_PCM/INT/BIG":
                            case "A_PCM/INT/LIT":
                            case "S_TEXT/ASS":
                            case "V_MPEGH/ISO/HEVC":
                            case "S_TEXT/WEBVTT":
                            case "S_TEXT/UTF8":
                            case "V_MPEG2":
                            case "A_EAC3":
                            case "A_FLAC":
                            case "A_OPUS":
                                fi3 fi3Var = t96Var8.e0;
                                int i32 = r3.d;
                                switch (str7) {
                                    case "V_MPEG4/ISO/AP":
                                        b = 0;
                                        break;
                                    case "V_MPEG4/ISO/SP":
                                        b = 1;
                                        break;
                                    case "A_MS/ACM":
                                        b = 2;
                                        break;
                                    case "A_TRUEHD":
                                        b = 3;
                                        break;
                                    case "A_VORBIS":
                                        b = 4;
                                        break;
                                    case "A_MPEG/L2":
                                        b = 5;
                                        break;
                                    case "A_MPEG/L3":
                                        b = 6;
                                        break;
                                    case "V_MS/VFW/FOURCC":
                                        b = 7;
                                        break;
                                    case "S_DVBSUB":
                                        b = 8;
                                        break;
                                    case "V_MPEG4/ISO/ASP":
                                        b = 9;
                                        break;
                                    case "V_MPEG4/ISO/AVC":
                                        b = 10;
                                        break;
                                    case "S_VOBSUB":
                                        b = 11;
                                        break;
                                    case "A_DTS/LOSSLESS":
                                        b = 12;
                                        break;
                                    case "A_AAC":
                                        b = 13;
                                        break;
                                    case "A_AC3":
                                        b = 14;
                                        break;
                                    case "A_DTS":
                                        b = 15;
                                        break;
                                    case "V_AV1":
                                        b = 16;
                                        break;
                                    case "V_VP8":
                                        b = 17;
                                        break;
                                    case "V_VP9":
                                        b = 18;
                                        break;
                                    case "S_HDMV/PGS":
                                        b = 19;
                                        break;
                                    case "V_THEORA":
                                        b = 20;
                                        break;
                                    case "A_DTS/EXPRESS":
                                        b = 21;
                                        break;
                                    case "A_PCM/FLOAT/IEEE":
                                        b = 22;
                                        break;
                                    case "A_PCM/INT/BIG":
                                        b = 23;
                                        break;
                                    case "A_PCM/INT/LIT":
                                        b = 24;
                                        break;
                                    case "S_TEXT/ASS":
                                        b = 25;
                                        break;
                                    case "V_MPEGH/ISO/HEVC":
                                        b = 26;
                                        break;
                                    case "S_TEXT/WEBVTT":
                                        b = 27;
                                        break;
                                    case "S_TEXT/UTF8":
                                        b = 28;
                                        break;
                                    case "V_MPEG2":
                                        b = 29;
                                        break;
                                    case "A_EAC3":
                                        b = 30;
                                        break;
                                    case "A_FLAC":
                                        b = 31;
                                        break;
                                    case "A_OPUS":
                                        b = 32;
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                String str8 = MimeTypes.VIDEO_UNKNOWN;
                                switch (b) {
                                    case 0:
                                    case 1:
                                    case 9:
                                        t96Var2 = t96Var8;
                                        byte[] bArr4 = r3.l;
                                        List listSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                        str8 = MimeTypes.VIDEO_MP4V;
                                        listOf = listSingletonList;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = listOf;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null && (tx2VarA = tx2.a(new gl7(r3.P))) != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z5 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i33 = (z5 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9 || (i12 = r3.r) == i9) {
                                                f = -1.0f;
                                            } else {
                                                f = (r3.o * i10) / (r3.n * i12);
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f || r3.G == -1.0f || r3.H == -1.0f || r3.I == -1.0f || r3.J == -1.0f || r3.K == -1.0f || r3.L == -1.0f || r3.M == -1.0f || r3.N == -1.0f || r3.O == -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    byte[] bArr5 = new byte[25];
                                                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                                                    byteBufferOrder.put((byte) 0);
                                                    byteBufferOrder.putShort((short) ((r3.F * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.G * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.H * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.I * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.J * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.K * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.L * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.M * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) (r3.N + 0.5f));
                                                    byteBufferOrder.putShort((short) (r3.O + 0.5f));
                                                    byteBufferOrder.putShort((short) r3.D);
                                                    byteBufferOrder.putShort((short) r3.E);
                                                    bArr = bArr5;
                                                }
                                                int i34 = r3.A;
                                                int i35 = r3.C;
                                                int i36 = r3.B;
                                                int i37 = r3.p;
                                                pd1Var = new pd1(i34, i35, i36, i37, i37, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null && map.containsKey(str4)) {
                                                iIntValue = ((Integer) map.get(r3.b)).intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0 || Float.compare(r3.u, 0.0f) != 0 || Float.compare(r3.v, 0.0f) != 0) {
                                                i11 = iIntValue;
                                            } else if (Float.compare(r3.w, 0.0f) == 0) {
                                                i11 = 0;
                                            } else if (Float.compare(r3.w, 90.0f) == 0) {
                                                i11 = 90;
                                            } else if (Float.compare(r3.w, -180.0f) == 0 || Float.compare(r3.w, 180.0f) == 0) {
                                                i11 = 180;
                                            } else if (Float.compare(r3.w, -90.0f) == 0) {
                                                i11 = 270;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8) && !MimeTypes.TEXT_SSA.equals(str8) && !MimeTypes.TEXT_VTT.equals(str8) && !MimeTypes.APPLICATION_VOBSUB.equals(str8) && !MimeTypes.APPLICATION_PGS.equals(str8) && !MimeTypes.APPLICATION_DVBSUBS.equals(str8)) {
                                                throw ParserException.createForMalformedContainer("Unexpected MIME type.", null);
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null && !map.containsKey(str5)) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i33;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar = new b(mx3Var);
                                        cha chaVarTrack = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack;
                                        chaVarTrack.d(bVar);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 2:
                                        t96Var2 = t96Var8;
                                        gl7 gl7Var2 = new gl7(r3.a(r3.c));
                                        try {
                                            int iM = gl7Var2.m();
                                            if (iM != 1) {
                                                if (iM == 65534) {
                                                    gl7Var2.F(24);
                                                    long jN = gl7Var2.n();
                                                    UUID uuid = j0;
                                                    if (jN != uuid.getMostSignificantBits() || gl7Var2.n() != uuid.getLeastSignificantBits()) {
                                                    }
                                                    str8 = MimeTypes.AUDIO_UNKNOWN;
                                                    iA2 = -1;
                                                    i6 = -1;
                                                    list = null;
                                                    str2 = null;
                                                    list5 = list;
                                                    if (r3.P != null) {
                                                        str2 = tx2VarA.a;
                                                        str8 = "video/dolby-vision";
                                                    }
                                                    boolean z6 = r3.X;
                                                    if (r3.W) {
                                                        i7 = 2;
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int i38 = (z6 ? 1 : 0) | i7;
                                                    mx3Var = new mx3();
                                                    zK = rk6.k(str8);
                                                    Map map2 = k0;
                                                    if (zK) {
                                                        mx3Var.C = r3.Q;
                                                        mx3Var.D = r3.S;
                                                        mx3Var.E = iA2;
                                                        i8 = 1;
                                                    } else if (rk6.o(str8)) {
                                                        if (r3.s == 0) {
                                                            i13 = r3.q;
                                                            i9 = -1;
                                                            if (i13 == -1) {
                                                                i13 = r3.n;
                                                            }
                                                            r3.q = i13;
                                                            i14 = r3.r;
                                                            if (i14 == -1) {
                                                                i14 = r3.o;
                                                            }
                                                            r3.r = i14;
                                                        } else {
                                                            i9 = -1;
                                                        }
                                                        i10 = r3.q;
                                                        if (i10 != i9) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (r3.z) {
                                                            if (r3.F != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i39 = r3.A;
                                                            int i310 = r3.C;
                                                            int i311 = r3.B;
                                                            int i312 = r3.p;
                                                            pd1Var = new pd1(i39, i310, i311, i312, i312, bArr);
                                                        } else {
                                                            pd1Var = null;
                                                        }
                                                        str4 = r3.b;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r3.t == 0) {
                                                            i11 = iIntValue;
                                                        } else {
                                                            i11 = iIntValue;
                                                        }
                                                        mx3Var.t = r3.n;
                                                        mx3Var.u = r3.o;
                                                        mx3Var.x = f;
                                                        mx3Var.w = i11;
                                                        mx3Var.y = r3.x;
                                                        mx3Var.z = r3.y;
                                                        mx3Var.A = pd1Var;
                                                        i8 = 2;
                                                    } else {
                                                        if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                                        }
                                                        i8 = 3;
                                                    }
                                                    str5 = r3.b;
                                                    if (str5 != null) {
                                                        mx3Var.b = r3.b;
                                                    }
                                                    mx3Var.a = Integer.toString(i32);
                                                    if (r3.a) {
                                                        str6 = "video/webm";
                                                    } else {
                                                        str6 = "video/x-matroska";
                                                    }
                                                    mx3Var.l = rk6.p(str6);
                                                    mx3Var.m = rk6.p(str8);
                                                    mx3Var.n = i6;
                                                    mx3Var.d = r3.Y;
                                                    mx3Var.e = i38;
                                                    mx3Var.p = list5;
                                                    mx3Var.j = str2;
                                                    mx3Var.q = r3.m;
                                                    b bVar2 = new b(mx3Var);
                                                    cha chaVarTrack2 = fi3Var.track(r3.d, i8);
                                                    r3.Z = chaVarTrack2;
                                                    chaVarTrack2.d(bVar2);
                                                    sparseArray.put(r3.d, r3);
                                                    t96Var8 = t96Var2;
                                                }
                                                te6.J0("Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                str8 = MimeTypes.AUDIO_UNKNOWN;
                                                iA2 = -1;
                                                i6 = -1;
                                                list = null;
                                                str2 = null;
                                                list5 = list;
                                                if (r3.P != null) {
                                                    str2 = tx2VarA.a;
                                                    str8 = "video/dolby-vision";
                                                }
                                                boolean z7 = r3.X;
                                                if (r3.W) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i313 = (z7 ? 1 : 0) | i7;
                                                mx3Var = new mx3();
                                                zK = rk6.k(str8);
                                                Map map3 = k0;
                                                if (zK) {
                                                    mx3Var.C = r3.Q;
                                                    mx3Var.D = r3.S;
                                                    mx3Var.E = iA2;
                                                    i8 = 1;
                                                } else if (rk6.o(str8)) {
                                                    if (r3.s == 0) {
                                                        i13 = r3.q;
                                                        i9 = -1;
                                                        if (i13 == -1) {
                                                            i13 = r3.n;
                                                        }
                                                        r3.q = i13;
                                                        i14 = r3.r;
                                                        if (i14 == -1) {
                                                            i14 = r3.o;
                                                        }
                                                        r3.r = i14;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i10 = r3.q;
                                                    if (i10 != i9) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (r3.z) {
                                                        if (r3.F != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i314 = r3.A;
                                                        int i315 = r3.C;
                                                        int i316 = r3.B;
                                                        int i317 = r3.p;
                                                        pd1Var = new pd1(i314, i315, i316, i317, i317, bArr);
                                                    } else {
                                                        pd1Var = null;
                                                    }
                                                    str4 = r3.b;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.t == 0) {
                                                        i11 = iIntValue;
                                                    } else {
                                                        i11 = iIntValue;
                                                    }
                                                    mx3Var.t = r3.n;
                                                    mx3Var.u = r3.o;
                                                    mx3Var.x = f;
                                                    mx3Var.w = i11;
                                                    mx3Var.y = r3.x;
                                                    mx3Var.z = r3.y;
                                                    mx3Var.A = pd1Var;
                                                    i8 = 2;
                                                } else {
                                                    if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                                    }
                                                    i8 = 3;
                                                }
                                                str5 = r3.b;
                                                if (str5 != null) {
                                                    mx3Var.b = r3.b;
                                                }
                                                mx3Var.a = Integer.toString(i32);
                                                if (r3.a) {
                                                    str6 = "video/webm";
                                                } else {
                                                    str6 = "video/x-matroska";
                                                }
                                                mx3Var.l = rk6.p(str6);
                                                mx3Var.m = rk6.p(str8);
                                                mx3Var.n = i6;
                                                mx3Var.d = r3.Y;
                                                mx3Var.e = i313;
                                                mx3Var.p = list5;
                                                mx3Var.j = str2;
                                                mx3Var.q = r3.m;
                                                b bVar3 = new b(mx3Var);
                                                cha chaVarTrack3 = fi3Var.track(r3.d, i8);
                                                r3.Z = chaVarTrack3;
                                                chaVarTrack3.d(bVar3);
                                                sparseArray.put(r3.d, r3);
                                                t96Var8 = t96Var2;
                                                break;
                                            }
                                            iA2 = jya.A(r3.R);
                                            if (iA2 == 0) {
                                                te6.J0("Unsupported PCM bit depth: " + r3.R + ". Setting mimeType to audio/x-unknown");
                                                str8 = MimeTypes.AUDIO_UNKNOWN;
                                                iA2 = -1;
                                            } else {
                                                str8 = MimeTypes.AUDIO_RAW;
                                            }
                                            i6 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.P != null) {
                                                str2 = tx2VarA.a;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z8 = r3.X;
                                            if (r3.W) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i318 = (z8 ? 1 : 0) | i7;
                                            mx3Var = new mx3();
                                            zK = rk6.k(str8);
                                            Map map4 = k0;
                                            if (zK) {
                                                mx3Var.C = r3.Q;
                                                mx3Var.D = r3.S;
                                                mx3Var.E = iA2;
                                                i8 = 1;
                                            } else if (rk6.o(str8)) {
                                                if (r3.s == 0) {
                                                    i13 = r3.q;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.n;
                                                    }
                                                    r3.q = i13;
                                                    i14 = r3.r;
                                                    if (i14 == -1) {
                                                        i14 = r3.o;
                                                    }
                                                    r3.r = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.q;
                                                if (i10 != i9) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.z) {
                                                    if (r3.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i319 = r3.A;
                                                    int i3110 = r3.C;
                                                    int i3111 = r3.B;
                                                    int i3112 = r3.p;
                                                    pd1Var = new pd1(i319, i3110, i3111, i3112, i3112, bArr);
                                                } else {
                                                    pd1Var = null;
                                                }
                                                str4 = r3.b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.t == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                mx3Var.t = r3.n;
                                                mx3Var.u = r3.o;
                                                mx3Var.x = f;
                                                mx3Var.w = i11;
                                                mx3Var.y = r3.x;
                                                mx3Var.z = r3.y;
                                                mx3Var.A = pd1Var;
                                                i8 = 2;
                                            } else {
                                                if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.b;
                                            if (str5 != null) {
                                                mx3Var.b = r3.b;
                                            }
                                            mx3Var.a = Integer.toString(i32);
                                            if (r3.a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            mx3Var.l = rk6.p(str6);
                                            mx3Var.m = rk6.p(str8);
                                            mx3Var.n = i6;
                                            mx3Var.d = r3.Y;
                                            mx3Var.e = i318;
                                            mx3Var.p = list5;
                                            mx3Var.j = str2;
                                            mx3Var.q = r3.m;
                                            b bVar4 = new b(mx3Var);
                                            cha chaVarTrack4 = fi3Var.track(r3.d, i8);
                                            r3.Z = chaVarTrack4;
                                            chaVarTrack4.d(bVar4);
                                            sparseArray.put(r3.d, r3);
                                            t96Var8 = t96Var2;
                                        } catch (ArrayIndexOutOfBoundsException unused) {
                                            throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
                                        }
                                        break;
                                    case 3:
                                        t96Var2 = t96Var8;
                                        r3.V = new zka(0);
                                        str8 = MimeTypes.AUDIO_TRUEHD;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z9 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3113 = (z9 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map5 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i3114 = r3.A;
                                                int i3115 = r3.C;
                                                int i3116 = r3.B;
                                                int i3117 = r3.p;
                                                pd1Var = new pd1(i3114, i3115, i3116, i3117, i3117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i3113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar5 = new b(mx3Var);
                                        cha chaVarTrack5 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack5;
                                        chaVarTrack5.d(bVar5);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 4:
                                        byte[] bArrA = r3.a(str7);
                                        try {
                                            try {
                                                if (bArrA[0] != 2) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                int i40 = 0;
                                                int i41 = 1;
                                                while (true) {
                                                    i4 = bArrA[i41] & 255;
                                                    if (i4 != 255) {
                                                        break;
                                                    }
                                                    i40 += 255;
                                                    i41++;
                                                }
                                                int i42 = i41 + 1;
                                                int i43 = i40 + i4;
                                                t96Var2 = t96Var8;
                                                int i44 = 0;
                                                while (true) {
                                                    i5 = bArrA[i42] & 255;
                                                    if (i5 != 255) {
                                                        break;
                                                    }
                                                    i44 += 255;
                                                    i42++;
                                                }
                                                int i45 = i42 + 1;
                                                int i46 = i44 + i5;
                                                if (bArrA[i45] != 1) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                byte[] bArr6 = new byte[i43];
                                                System.arraycopy(bArrA, i45, bArr6, 0, i43);
                                                int i47 = i45 + i43;
                                                if (bArrA[i47] != 3) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                int i48 = i47 + i46;
                                                if (bArrA[i48] != 5) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                byte[] bArr7 = new byte[bArrA.length - i48];
                                                System.arraycopy(bArrA, i48, bArr7, 0, bArrA.length - i48);
                                                ArrayList arrayList = new ArrayList(2);
                                                arrayList.add(bArr6);
                                                arrayList.add(bArr7);
                                                str8 = MimeTypes.AUDIO_VORBIS;
                                                i6 = 8192;
                                                list = arrayList;
                                                iA2 = -1;
                                                str2 = null;
                                                list5 = list;
                                                if (r3.P != null) {
                                                    str2 = tx2VarA.a;
                                                    str8 = "video/dolby-vision";
                                                }
                                                boolean z10 = r3.X;
                                                if (r3.W) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i3118 = (z10 ? 1 : 0) | i7;
                                                mx3Var = new mx3();
                                                zK = rk6.k(str8);
                                                Map map6 = k0;
                                                if (zK) {
                                                    mx3Var.C = r3.Q;
                                                    mx3Var.D = r3.S;
                                                    mx3Var.E = iA2;
                                                    i8 = 1;
                                                } else if (rk6.o(str8)) {
                                                    if (r3.s == 0) {
                                                        i13 = r3.q;
                                                        i9 = -1;
                                                        if (i13 == -1) {
                                                            i13 = r3.n;
                                                        }
                                                        r3.q = i13;
                                                        i14 = r3.r;
                                                        if (i14 == -1) {
                                                            i14 = r3.o;
                                                        }
                                                        r3.r = i14;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i10 = r3.q;
                                                    if (i10 != i9) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (r3.z) {
                                                        if (r3.F != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i3119 = r3.A;
                                                        int i31110 = r3.C;
                                                        int i31111 = r3.B;
                                                        int i31112 = r3.p;
                                                        pd1Var = new pd1(i3119, i31110, i31111, i31112, i31112, bArr);
                                                    } else {
                                                        pd1Var = null;
                                                    }
                                                    str4 = r3.b;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.t == 0) {
                                                        i11 = iIntValue;
                                                    } else {
                                                        i11 = iIntValue;
                                                    }
                                                    mx3Var.t = r3.n;
                                                    mx3Var.u = r3.o;
                                                    mx3Var.x = f;
                                                    mx3Var.w = i11;
                                                    mx3Var.y = r3.x;
                                                    mx3Var.z = r3.y;
                                                    mx3Var.A = pd1Var;
                                                    i8 = 2;
                                                } else {
                                                    if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                                    }
                                                    i8 = 3;
                                                }
                                                str5 = r3.b;
                                                if (str5 != null) {
                                                    mx3Var.b = r3.b;
                                                }
                                                mx3Var.a = Integer.toString(i32);
                                                if (r3.a) {
                                                    str6 = "video/webm";
                                                } else {
                                                    str6 = "video/x-matroska";
                                                }
                                                mx3Var.l = rk6.p(str6);
                                                mx3Var.m = rk6.p(str8);
                                                mx3Var.n = i6;
                                                mx3Var.d = r3.Y;
                                                mx3Var.e = i3118;
                                                mx3Var.p = list5;
                                                mx3Var.j = str2;
                                                mx3Var.q = r3.m;
                                                b bVar6 = new b(mx3Var);
                                                cha chaVarTrack6 = fi3Var.track(r3.d, i8);
                                                r3.Z = chaVarTrack6;
                                                chaVarTrack6.d(bVar6);
                                                sparseArray.put(r3.d, r3);
                                                t96Var8 = t96Var2;
                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", r3);
                                            }
                                        } catch (ArrayIndexOutOfBoundsException unused3) {
                                            r3 = 0;
                                        }
                                        break;
                                    case 5:
                                        str8 = MimeTypes.AUDIO_MPEG_L2;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = 4096;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z11 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31113 = (z11 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map7 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31114 = r3.A;
                                                int i31115 = r3.C;
                                                int i31116 = r3.B;
                                                int i31117 = r3.p;
                                                pd1Var = new pd1(i31114, i31115, i31116, i31117, i31117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar7 = new b(mx3Var);
                                        cha chaVarTrack7 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack7;
                                        chaVarTrack7.d(bVar7);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 6:
                                        str8 = MimeTypes.AUDIO_MPEG;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = 4096;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z12 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31118 = (z12 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map8 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31119 = r3.A;
                                                int i311110 = r3.C;
                                                int i311111 = r3.B;
                                                int i311112 = r3.p;
                                                pd1Var = new pd1(i31119, i311110, i311111, i311112, i311112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar8 = new b(mx3Var);
                                        cha chaVarTrack8 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack8;
                                        chaVarTrack8.d(bVar8);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 7:
                                        gl7 gl7Var3 = new gl7(r3.a(r3.c));
                                        try {
                                            gl7Var3.G(16);
                                            long jK = gl7Var3.k();
                                            if (jK == 1482049860) {
                                                th = null;
                                                try {
                                                    pair = new Pair("video/divx", null);
                                                    str2 = null;
                                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                                }
                                            } else {
                                                if (jK == 859189832) {
                                                    pair = new Pair(MimeTypes.VIDEO_H263, null);
                                                } else {
                                                    if (jK == 826496599) {
                                                        int i49 = gl7Var3.b + 20;
                                                        byte[] bArr8 = gl7Var3.a;
                                                        while (true) {
                                                            if (i49 < bArr8.length - 4) {
                                                                if (bArr8[i49] == 0 && bArr8[i49 + 1] == 0 && bArr8[i49 + 2] == 1) {
                                                                    if (bArr8[i49 + 3] == 15) {
                                                                        pair = new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr8, i49, bArr8.length)));
                                                                        break;
                                                                    }
                                                                }
                                                                i49++;
                                                            } else {
                                                                try {
                                                                    throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
                                                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                                                    th = null;
                                                                }
                                                            }
                                                            throw ParserException.createForMalformedContainer("Error parsing FourCC private data", th);
                                                        }
                                                    }
                                                    te6.J0("Unknown FourCC. Setting mimeType to video/x-unknown");
                                                    str2 = null;
                                                    pair = new Pair(MimeTypes.VIDEO_UNKNOWN, null);
                                                }
                                                str2 = null;
                                            }
                                            str8 = (String) pair.first;
                                            t96Var2 = t96Var8;
                                            list2 = (List) pair.second;
                                            iA2 = -1;
                                            i6 = -1;
                                            list5 = list2;
                                            if (r3.P != null) {
                                                str2 = tx2VarA.a;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z13 = r3.X;
                                            if (r3.W) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i311113 = (z13 ? 1 : 0) | i7;
                                            mx3Var = new mx3();
                                            zK = rk6.k(str8);
                                            Map map9 = k0;
                                            if (zK) {
                                                mx3Var.C = r3.Q;
                                                mx3Var.D = r3.S;
                                                mx3Var.E = iA2;
                                                i8 = 1;
                                            } else if (rk6.o(str8)) {
                                                if (r3.s == 0) {
                                                    i13 = r3.q;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.n;
                                                    }
                                                    r3.q = i13;
                                                    i14 = r3.r;
                                                    if (i14 == -1) {
                                                        i14 = r3.o;
                                                    }
                                                    r3.r = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.q;
                                                if (i10 != i9) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.z) {
                                                    if (r3.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i311114 = r3.A;
                                                    int i311115 = r3.C;
                                                    int i311116 = r3.B;
                                                    int i311117 = r3.p;
                                                    pd1Var = new pd1(i311114, i311115, i311116, i311117, i311117, bArr);
                                                } else {
                                                    pd1Var = null;
                                                }
                                                str4 = r3.b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.t == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                mx3Var.t = r3.n;
                                                mx3Var.u = r3.o;
                                                mx3Var.x = f;
                                                mx3Var.w = i11;
                                                mx3Var.y = r3.x;
                                                mx3Var.z = r3.y;
                                                mx3Var.A = pd1Var;
                                                i8 = 2;
                                            } else {
                                                if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.b;
                                            if (str5 != null) {
                                                mx3Var.b = r3.b;
                                            }
                                            mx3Var.a = Integer.toString(i32);
                                            if (r3.a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            mx3Var.l = rk6.p(str6);
                                            mx3Var.m = rk6.p(str8);
                                            mx3Var.n = i6;
                                            mx3Var.d = r3.Y;
                                            mx3Var.e = i311113;
                                            mx3Var.p = list5;
                                            mx3Var.j = str2;
                                            mx3Var.q = r3.m;
                                            b bVar9 = new b(mx3Var);
                                            cha chaVarTrack9 = fi3Var.track(r3.d, i8);
                                            r3.Z = chaVarTrack9;
                                            chaVarTrack9.d(bVar9);
                                            sparseArray.put(r3.d, r3);
                                            t96Var8 = t96Var2;
                                        } catch (ArrayIndexOutOfBoundsException unused6) {
                                            th = null;
                                        }
                                        break;
                                    case 8:
                                        byte[] bArr9 = new byte[4];
                                        System.arraycopy(r3.a(str7), 0, bArr9, 0, 4);
                                        listOf = ImmutableList.of(bArr9);
                                        t96Var2 = t96Var8;
                                        str8 = MimeTypes.APPLICATION_DVBSUBS;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = listOf;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z14 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311118 = (z14 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map10 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i311119 = r3.A;
                                                int i3111110 = r3.C;
                                                int i3111111 = r3.B;
                                                int i3111112 = r3.p;
                                                pd1Var = new pd1(i311119, i3111110, i3111111, i3111112, i3111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i311118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar10 = new b(mx3Var);
                                        cha chaVarTrack10 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack10;
                                        chaVarTrack10.d(bVar10);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 10:
                                        ja0 ja0VarA = ja0.a(new gl7(r3.a(r3.c)));
                                        ArrayList arrayList2 = ja0VarA.a;
                                        r3.a0 = ja0VarA.b;
                                        str3 = ja0VarA.l;
                                        str8 = "video/avc";
                                        list4 = arrayList2;
                                        str2 = str3;
                                        t96Var2 = t96Var8;
                                        list2 = list4;
                                        iA2 = -1;
                                        i6 = -1;
                                        list5 = list2;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z15 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111113 = (z15 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map11 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i3111114 = r3.A;
                                                int i3111115 = r3.C;
                                                int i3111116 = r3.B;
                                                int i3111117 = r3.p;
                                                pd1Var = new pd1(i3111114, i3111115, i3111116, i3111117, i3111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i3111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar11 = new b(mx3Var);
                                        cha chaVarTrack11 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack11;
                                        chaVarTrack11.d(bVar11);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 11:
                                        listOf = ImmutableList.of(r3.a(str7));
                                        t96Var2 = t96Var8;
                                        str8 = MimeTypes.APPLICATION_VOBSUB;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = listOf;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z16 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111118 = (z16 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map12 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i3111119 = r3.A;
                                                int i31111110 = r3.C;
                                                int i31111111 = r3.B;
                                                int i31111112 = r3.p;
                                                pd1Var = new pd1(i3111119, i31111110, i31111111, i31111112, i31111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i3111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar12 = new b(mx3Var);
                                        cha chaVarTrack12 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack12;
                                        chaVarTrack12.d(bVar12);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 12:
                                        str8 = MimeTypes.AUDIO_DTS_HD;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z17 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111113 = (z17 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map13 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31111114 = r3.A;
                                                int i31111115 = r3.C;
                                                int i31111116 = r3.B;
                                                int i31111117 = r3.p;
                                                pd1Var = new pd1(i31111114, i31111115, i31111116, i31111117, i31111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar13 = new b(mx3Var);
                                        cha chaVarTrack13 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack13;
                                        chaVarTrack13.d(bVar13);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 13:
                                        List listSingletonList2 = Collections.singletonList(r3.a(str7));
                                        byte[] bArr10 = r3.l;
                                        x xVarE0 = hya.e0(new b31(bArr10, bArr10.length, 2, (byte) 0), false);
                                        r3.S = xVarE0.a;
                                        r3.Q = xVarE0.b;
                                        String str9 = xVarE0.c;
                                        str8 = MimeTypes.AUDIO_AAC;
                                        t96Var2 = t96Var8;
                                        str2 = str9;
                                        i6 = -1;
                                        list3 = listSingletonList2;
                                        iA2 = -1;
                                        list5 = list3;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z18 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111118 = (z18 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map14 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31111119 = r3.A;
                                                int i311111110 = r3.C;
                                                int i311111111 = r3.B;
                                                int i311111112 = r3.p;
                                                pd1Var = new pd1(i31111119, i311111110, i311111111, i311111112, i311111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar14 = new b(mx3Var);
                                        cha chaVarTrack14 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack14;
                                        chaVarTrack14.d(bVar14);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 14:
                                        str8 = MimeTypes.AUDIO_AC3;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z19 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311111113 = (z19 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map15 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i311111114 = r3.A;
                                                int i311111115 = r3.C;
                                                int i311111116 = r3.B;
                                                int i311111117 = r3.p;
                                                pd1Var = new pd1(i311111114, i311111115, i311111116, i311111117, i311111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i311111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar15 = new b(mx3Var);
                                        cha chaVarTrack15 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack15;
                                        chaVarTrack15.d(bVar15);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 15:
                                    case 21:
                                        str8 = MimeTypes.AUDIO_DTS;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z110 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311111118 = (z110 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map16 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i311111119 = r3.A;
                                                int i3111111110 = r3.C;
                                                int i3111111111 = r3.B;
                                                int i3111111112 = r3.p;
                                                pd1Var = new pd1(i311111119, i3111111110, i3111111111, i3111111112, i3111111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i311111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar16 = new b(mx3Var);
                                        cha chaVarTrack16 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack16;
                                        chaVarTrack16.d(bVar16);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 16:
                                        byte[] bArr11 = r3.l;
                                        listOf2 = bArr11 == null ? null : ImmutableList.of(bArr11);
                                        str8 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                        listOf = listOf2;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = listOf;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z111 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111111113 = (z111 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map17 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i3111111114 = r3.A;
                                                int i3111111115 = r3.C;
                                                int i3111111116 = r3.B;
                                                int i3111111117 = r3.p;
                                                pd1Var = new pd1(i3111111114, i3111111115, i3111111116, i3111111117, i3111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i3111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar17 = new b(mx3Var);
                                        cha chaVarTrack17 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack17;
                                        chaVarTrack17.d(bVar17);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 17:
                                        str8 = MimeTypes.VIDEO_VP8;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z112 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111111118 = (z112 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map18 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i3111111119 = r3.A;
                                                int i31111111110 = r3.C;
                                                int i31111111111 = r3.B;
                                                int i31111111112 = r3.p;
                                                pd1Var = new pd1(i3111111119, i31111111110, i31111111111, i31111111112, i31111111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i3111111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar18 = new b(mx3Var);
                                        cha chaVarTrack18 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack18;
                                        chaVarTrack18.d(bVar18);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 18:
                                        byte[] bArr12 = r3.l;
                                        listOf2 = bArr12 == null ? null : ImmutableList.of(bArr12);
                                        str8 = MimeTypes.VIDEO_VP9;
                                        listOf = listOf2;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = listOf;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z113 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111111113 = (z113 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map19 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31111111114 = r3.A;
                                                int i31111111115 = r3.C;
                                                int i31111111116 = r3.B;
                                                int i31111111117 = r3.p;
                                                pd1Var = new pd1(i31111111114, i31111111115, i31111111116, i31111111117, i31111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar19 = new b(mx3Var);
                                        cha chaVarTrack19 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack19;
                                        chaVarTrack19.d(bVar19);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 19:
                                        t96Var2 = t96Var8;
                                        str8 = MimeTypes.APPLICATION_PGS;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z114 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111111118 = (z114 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map110 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31111111119 = r3.A;
                                                int i311111111110 = r3.C;
                                                int i311111111111 = r3.B;
                                                int i311111111112 = r3.p;
                                                pd1Var = new pd1(i31111111119, i311111111110, i311111111111, i311111111112, i311111111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31111111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar110 = new b(mx3Var);
                                        cha chaVarTrack110 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack110;
                                        chaVarTrack110.d(bVar110);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 20:
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z115 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311111111113 = (z115 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map111 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i311111111114 = r3.A;
                                                int i311111111115 = r3.C;
                                                int i311111111116 = r3.B;
                                                int i311111111117 = r3.p;
                                                pd1Var = new pd1(i311111111114, i311111111115, i311111111116, i311111111117, i311111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i311111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar111 = new b(mx3Var);
                                        cha chaVarTrack111 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack111;
                                        chaVarTrack111.d(bVar111);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 22:
                                        t96Var3 = t96Var8;
                                        if (r3.R == 32) {
                                            t96Var2 = t96Var3;
                                            str8 = MimeTypes.AUDIO_RAW;
                                            iA2 = 4;
                                        } else {
                                            te6.J0("Unsupported floating point PCM bit depth: " + r3.R + ". Setting mimeType to audio/x-unknown");
                                            t96Var2 = t96Var3;
                                            str8 = MimeTypes.AUDIO_UNKNOWN;
                                            iA2 = -1;
                                        }
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z116 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311111111118 = (z116 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map112 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i311111111119 = r3.A;
                                                int i3111111111110 = r3.C;
                                                int i3111111111111 = r3.B;
                                                int i3111111111112 = r3.p;
                                                pd1Var = new pd1(i311111111119, i3111111111110, i3111111111111, i3111111111112, i3111111111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i311111111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar112 = new b(mx3Var);
                                        cha chaVarTrack112 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack112;
                                        chaVarTrack112.d(bVar112);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 23:
                                        t96Var3 = t96Var8;
                                        int i50 = r3.R;
                                        if (i50 == 8) {
                                            t96Var2 = t96Var3;
                                            str8 = MimeTypes.AUDIO_RAW;
                                            iA2 = 3;
                                        } else {
                                            if (i50 == 16) {
                                                iA2 = 268435456;
                                            } else if (i50 == 24) {
                                                iA2 = 1342177280;
                                            } else if (i50 == 32) {
                                                iA2 = 1610612736;
                                            } else {
                                                te6.J0("Unsupported big endian PCM bit depth: " + r3.R + ". Setting mimeType to audio/x-unknown");
                                                t96Var2 = t96Var3;
                                                str8 = MimeTypes.AUDIO_UNKNOWN;
                                                iA2 = -1;
                                            }
                                            t96Var2 = t96Var3;
                                            str8 = MimeTypes.AUDIO_RAW;
                                        }
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z117 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111111111113 = (z117 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map113 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i3111111111114 = r3.A;
                                                int i3111111111115 = r3.C;
                                                int i3111111111116 = r3.B;
                                                int i3111111111117 = r3.p;
                                                pd1Var = new pd1(i3111111111114, i3111111111115, i3111111111116, i3111111111117, i3111111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i3111111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar113 = new b(mx3Var);
                                        cha chaVarTrack113 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack113;
                                        chaVarTrack113.d(bVar113);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 24:
                                        t96Var3 = t96Var8;
                                        iA2 = jya.A(r3.R);
                                        if (iA2 == 0) {
                                            te6.J0("Unsupported little endian PCM bit depth: " + r3.R + ". Setting mimeType to audio/x-unknown");
                                            t96Var2 = t96Var3;
                                            str8 = MimeTypes.AUDIO_UNKNOWN;
                                            iA2 = -1;
                                            i6 = -1;
                                            list = null;
                                            str2 = null;
                                            list5 = list;
                                            if (r3.P != null) {
                                                str2 = tx2VarA.a;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z118 = r3.X;
                                            if (r3.W) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3111111111118 = (z118 ? 1 : 0) | i7;
                                            mx3Var = new mx3();
                                            zK = rk6.k(str8);
                                            Map map114 = k0;
                                            if (zK) {
                                                mx3Var.C = r3.Q;
                                                mx3Var.D = r3.S;
                                                mx3Var.E = iA2;
                                                i8 = 1;
                                            } else if (rk6.o(str8)) {
                                                if (r3.s == 0) {
                                                    i13 = r3.q;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.n;
                                                    }
                                                    r3.q = i13;
                                                    i14 = r3.r;
                                                    if (i14 == -1) {
                                                        i14 = r3.o;
                                                    }
                                                    r3.r = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.q;
                                                if (i10 != i9) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.z) {
                                                    if (r3.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i3111111111119 = r3.A;
                                                    int i31111111111110 = r3.C;
                                                    int i31111111111111 = r3.B;
                                                    int i31111111111112 = r3.p;
                                                    pd1Var = new pd1(i3111111111119, i31111111111110, i31111111111111, i31111111111112, i31111111111112, bArr);
                                                } else {
                                                    pd1Var = null;
                                                }
                                                str4 = r3.b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.t == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                mx3Var.t = r3.n;
                                                mx3Var.u = r3.o;
                                                mx3Var.x = f;
                                                mx3Var.w = i11;
                                                mx3Var.y = r3.x;
                                                mx3Var.z = r3.y;
                                                mx3Var.A = pd1Var;
                                                i8 = 2;
                                            } else {
                                                if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.b;
                                            if (str5 != null) {
                                                mx3Var.b = r3.b;
                                            }
                                            mx3Var.a = Integer.toString(i32);
                                            if (r3.a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            mx3Var.l = rk6.p(str6);
                                            mx3Var.m = rk6.p(str8);
                                            mx3Var.n = i6;
                                            mx3Var.d = r3.Y;
                                            mx3Var.e = i3111111111118;
                                            mx3Var.p = list5;
                                            mx3Var.j = str2;
                                            mx3Var.q = r3.m;
                                            b bVar114 = new b(mx3Var);
                                            cha chaVarTrack114 = fi3Var.track(r3.d, i8);
                                            r3.Z = chaVarTrack114;
                                            chaVarTrack114.d(bVar114);
                                            sparseArray.put(r3.d, r3);
                                            t96Var8 = t96Var2;
                                        }
                                        t96Var2 = t96Var3;
                                        str8 = MimeTypes.AUDIO_RAW;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z119 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111111111113 = (z119 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map115 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31111111111114 = r3.A;
                                                int i31111111111115 = r3.C;
                                                int i31111111111116 = r3.B;
                                                int i31111111111117 = r3.p;
                                                pd1Var = new pd1(i31111111111114, i31111111111115, i31111111111116, i31111111111117, i31111111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31111111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar115 = new b(mx3Var);
                                        cha chaVarTrack115 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack115;
                                        chaVarTrack115.d(bVar115);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 25:
                                        listOf = ImmutableList.of(g0, r3.a(str7));
                                        t96Var2 = t96Var8;
                                        str8 = MimeTypes.TEXT_SSA;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = listOf;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z1110 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111111111118 = (z1110 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map116 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31111111111119 = r3.A;
                                                int i311111111111110 = r3.C;
                                                int i311111111111111 = r3.B;
                                                int i311111111111112 = r3.p;
                                                pd1Var = new pd1(i31111111111119, i311111111111110, i311111111111111, i311111111111112, i311111111111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31111111111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar116 = new b(mx3Var);
                                        cha chaVarTrack116 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack116;
                                        chaVarTrack116.d(bVar116);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 26:
                                        ti4 ti4VarA = ti4.a(new gl7(r3.a(r3.c)), false, null);
                                        List list6 = ti4VarA.a;
                                        r3.a0 = ti4VarA.b;
                                        str3 = ti4VarA.l;
                                        str8 = "video/hevc";
                                        list4 = list6;
                                        str2 = str3;
                                        t96Var2 = t96Var8;
                                        list2 = list4;
                                        iA2 = -1;
                                        i6 = -1;
                                        list5 = list2;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z1111 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311111111111113 = (z1111 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map117 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i311111111111114 = r3.A;
                                                int i311111111111115 = r3.C;
                                                int i311111111111116 = r3.B;
                                                int i311111111111117 = r3.p;
                                                pd1Var = new pd1(i311111111111114, i311111111111115, i311111111111116, i311111111111117, i311111111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i311111111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar117 = new b(mx3Var);
                                        cha chaVarTrack117 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack117;
                                        chaVarTrack117.d(bVar117);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 27:
                                        t96Var2 = t96Var8;
                                        str8 = MimeTypes.TEXT_VTT;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z1112 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311111111111118 = (z1112 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map118 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i311111111111119 = r3.A;
                                                int i3111111111111110 = r3.C;
                                                int i3111111111111111 = r3.B;
                                                int i3111111111111112 = r3.p;
                                                pd1Var = new pd1(i311111111111119, i3111111111111110, i3111111111111111, i3111111111111112, i3111111111111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i311111111111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar118 = new b(mx3Var);
                                        cha chaVarTrack118 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack118;
                                        chaVarTrack118.d(bVar118);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 28:
                                        t96Var2 = t96Var8;
                                        str8 = MimeTypes.APPLICATION_SUBRIP;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z1113 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111111111111113 = (z1113 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map119 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i3111111111111114 = r3.A;
                                                int i3111111111111115 = r3.C;
                                                int i3111111111111116 = r3.B;
                                                int i3111111111111117 = r3.p;
                                                pd1Var = new pd1(i3111111111111114, i3111111111111115, i3111111111111116, i3111111111111117, i3111111111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i3111111111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar119 = new b(mx3Var);
                                        cha chaVarTrack119 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack119;
                                        chaVarTrack119.d(bVar119);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 29:
                                        str8 = MimeTypes.VIDEO_MPEG2;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z1114 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111111111111118 = (z1114 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map1110 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i3111111111111119 = r3.A;
                                                int i31111111111111110 = r3.C;
                                                int i31111111111111111 = r3.B;
                                                int i31111111111111112 = r3.p;
                                                pd1Var = new pd1(i3111111111111119, i31111111111111110, i31111111111111111, i31111111111111112, i31111111111111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i3111111111111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar1110 = new b(mx3Var);
                                        cha chaVarTrack1110 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack1110;
                                        chaVarTrack1110.d(bVar1110);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 30:
                                        str8 = MimeTypes.AUDIO_E_AC3;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = null;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z1115 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111111111111113 = (z1115 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map1111 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31111111111111114 = r3.A;
                                                int i31111111111111115 = r3.C;
                                                int i31111111111111116 = r3.B;
                                                int i31111111111111117 = r3.p;
                                                pd1Var = new pd1(i31111111111111114, i31111111111111115, i31111111111111116, i31111111111111117, i31111111111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31111111111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar1111 = new b(mx3Var);
                                        cha chaVarTrack1111 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack1111;
                                        chaVarTrack1111.d(bVar1111);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 31:
                                        listOf2 = Collections.singletonList(r3.a(str7));
                                        str8 = MimeTypes.AUDIO_FLAC;
                                        listOf = listOf2;
                                        t96Var2 = t96Var8;
                                        iA2 = -1;
                                        i6 = -1;
                                        list = listOf;
                                        str2 = null;
                                        list5 = list;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z1116 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111111111111118 = (z1116 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map1112 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i31111111111111119 = r3.A;
                                                int i311111111111111110 = r3.C;
                                                int i311111111111111111 = r3.B;
                                                int i311111111111111112 = r3.p;
                                                pd1Var = new pd1(i31111111111111119, i311111111111111110, i311111111111111111, i311111111111111112, i311111111111111112, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i31111111111111118;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar1112 = new b(mx3Var);
                                        cha chaVarTrack1112 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack1112;
                                        chaVarTrack1112.d(bVar1112);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    case 32:
                                        ArrayList arrayList3 = new ArrayList(3);
                                        arrayList3.add(r3.a(r3.c));
                                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                        arrayList3.add(byteBufferAllocate.order(byteOrder).putLong(r3.T).array());
                                        arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(r3.U).array());
                                        str8 = MimeTypes.AUDIO_OPUS;
                                        t96Var2 = t96Var8;
                                        str2 = null;
                                        i6 = 5760;
                                        list3 = arrayList3;
                                        iA2 = -1;
                                        list5 = list3;
                                        if (r3.P != null) {
                                            str2 = tx2VarA.a;
                                            str8 = "video/dolby-vision";
                                        }
                                        boolean z1117 = r3.X;
                                        if (r3.W) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311111111111111113 = (z1117 ? 1 : 0) | i7;
                                        mx3Var = new mx3();
                                        zK = rk6.k(str8);
                                        Map map1113 = k0;
                                        if (zK) {
                                            mx3Var.C = r3.Q;
                                            mx3Var.D = r3.S;
                                            mx3Var.E = iA2;
                                            i8 = 1;
                                        } else if (rk6.o(str8)) {
                                            if (r3.s == 0) {
                                                i13 = r3.q;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.n;
                                                }
                                                r3.q = i13;
                                                i14 = r3.r;
                                                if (i14 == -1) {
                                                    i14 = r3.o;
                                                }
                                                r3.r = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.q;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.z) {
                                                if (r3.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                int i311111111111111114 = r3.A;
                                                int i311111111111111115 = r3.C;
                                                int i311111111111111116 = r3.B;
                                                int i311111111111111117 = r3.p;
                                                pd1Var = new pd1(i311111111111111114, i311111111111111115, i311111111111111116, i311111111111111117, i311111111111111117, bArr);
                                            } else {
                                                pd1Var = null;
                                            }
                                            str4 = r3.b;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.t == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            mx3Var.t = r3.n;
                                            mx3Var.u = r3.o;
                                            mx3Var.x = f;
                                            mx3Var.w = i11;
                                            mx3Var.y = r3.x;
                                            mx3Var.z = r3.y;
                                            mx3Var.A = pd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str8)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.b;
                                        if (str5 != null) {
                                            mx3Var.b = r3.b;
                                        }
                                        mx3Var.a = Integer.toString(i32);
                                        if (r3.a) {
                                            str6 = "video/webm";
                                        } else {
                                            str6 = "video/x-matroska";
                                        }
                                        mx3Var.l = rk6.p(str6);
                                        mx3Var.m = rk6.p(str8);
                                        mx3Var.n = i6;
                                        mx3Var.d = r3.Y;
                                        mx3Var.e = i311111111111111113;
                                        mx3Var.p = list5;
                                        mx3Var.j = str2;
                                        mx3Var.q = r3.m;
                                        b bVar1113 = new b(mx3Var);
                                        cha chaVarTrack1113 = fi3Var.track(r3.d, i8);
                                        r3.Z = chaVarTrack1113;
                                        chaVarTrack1113.d(bVar1113);
                                        sparseArray.put(r3.d, r3);
                                        t96Var8 = t96Var2;
                                        break;
                                    default:
                                        throw ParserException.createForMalformedContainer("Unrecognized codec identifier.", null);
                                }
                            default:
                                t96Var8.x = null;
                                break;
                        }
                    } else {
                        if (i25 == 19899) {
                            int i51 = t96Var8.z;
                            if (i51 != i17) {
                                long j8 = t96Var8.A;
                                if (j8 != -1) {
                                    if (i51 == 475249515) {
                                        t96Var8.C = j8;
                                    }
                                }
                            }
                            throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
                        }
                        if (i25 == 25152) {
                            t96Var8.f(i25);
                            r96 r96Var3 = t96Var8.x;
                            if (r96Var3.f4023i) {
                                aha ahaVar = r96Var3.k;
                                if (ahaVar == null) {
                                    throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                                }
                                r96Var3.m = new DrmInitData(new DrmInitData.SchemeData(hw0.a, "video/webm", ahaVar.b));
                            }
                        } else if (i25 == 28032) {
                            t96Var8.f(i25);
                            r96 r96Var4 = t96Var8.x;
                            if (r96Var4.f4023i && r96Var4.j != null) {
                                throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
                            }
                        } else if (i25 == 357149030) {
                            if (t96Var8.t == C.TIME_UNSET) {
                                t96Var8.t = 1000000L;
                            }
                            long j9 = t96Var8.u;
                            if (j9 != C.TIME_UNSET) {
                                t96Var8.v = t96Var8.k(j9);
                            }
                        } else if (i25 == 374648427) {
                            if (sparseArray.size() == 0) {
                                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
                            }
                            t96Var8.e0.endTracks();
                        } else if (i25 == 475249515) {
                            if (!t96Var8.y) {
                                fi3 fi3Var2 = t96Var8.e0;
                                g06 g06Var = t96Var8.F;
                                g06 g06Var2 = t96Var8.G;
                                if (t96Var8.s == -1 || t96Var8.v == C.TIME_UNSET || g06Var == null || (i15 = g06Var.b) == 0 || g06Var2 == null || g06Var2.b != i15) {
                                    na0Var = new na0(t96Var8.v);
                                } else {
                                    int[] iArrCopyOf = new int[i15];
                                    long[] jArrCopyOf2 = new long[i15];
                                    long[] jArrCopyOf3 = new long[i15];
                                    long[] jArr3 = new long[i15];
                                    for (int i52 = 0; i52 < i15; i52++) {
                                        jArr3[i52] = g06Var.c(i52);
                                        jArrCopyOf2[i52] = g06Var2.c(i52) + t96Var8.s;
                                    }
                                    int i53 = 0;
                                    while (true) {
                                        i16 = i15 - 1;
                                        if (i53 >= i16) {
                                            break;
                                        }
                                        int i54 = i53 + 1;
                                        iArrCopyOf[i53] = (int) (jArrCopyOf2[i54] - jArrCopyOf2[i53]);
                                        jArrCopyOf3[i53] = jArr3[i54] - jArr3[i53];
                                        i53 = i54;
                                    }
                                    int i55 = i16;
                                    while (true) {
                                        if (i55 <= 0) {
                                            jArr = jArr3;
                                            break;
                                        }
                                        jArr = jArr3;
                                        if (jArr3[i55] <= t96Var8.v) {
                                            break;
                                        }
                                        i55--;
                                        jArr3 = jArr;
                                    }
                                    iArrCopyOf[i55] = (int) ((t96Var8.s + t96Var8.r) - jArrCopyOf2[i55]);
                                    jArrCopyOf3[i55] = t96Var8.v - jArr[i55];
                                    if (i55 < i16) {
                                        te6.J0("Discarding trailing cue points with timestamps greater than total duration");
                                        int i56 = i55 + 1;
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i56);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i56);
                                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i56);
                                        jArrCopyOf = Arrays.copyOf(jArr, i56);
                                    } else {
                                        jArrCopyOf = jArr;
                                    }
                                    na0Var = new t61(iArrCopyOf, jArrCopyOf2, jArrCopyOf3, jArrCopyOf);
                                }
                                fi3Var2.f(na0Var);
                                t96Var8.y = true;
                            }
                            t96Var8.F = null;
                            t96Var8.G = null;
                        }
                    }
                    z3 = false;
                    di3Var2 = di3Var;
                    z2 = z3;
                }
                z4 = true;
            }
            if (z4) {
                long position2 = di3Var2.getPosition();
                t96Var = this;
                if (t96Var.B) {
                    t96Var.D = position2;
                    sp3Var.b = t96Var.C;
                    t96Var.B = z2;
                    return 1;
                }
                if (t96Var.y) {
                    long j10 = t96Var.D;
                    if (j10 != -1) {
                        sp3Var.b = j10;
                        t96Var.D = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            } else {
                t96Var = this;
            }
            t96Var4 = t96Var;
        }
        t96 t96Var9 = t96Var4;
        if (z4) {
            return 0;
        }
        int i57 = 0;
        while (true) {
            SparseArray sparseArray2 = t96Var9.c;
            if (i57 >= sparseArray2.size()) {
                return -1;
            }
            r96 r96Var5 = (r96) sparseArray2.valueAt(i57);
            r96Var5.Z.getClass();
            zka zkaVar = r96Var5.V;
            if (zkaVar != null) {
                zkaVar.a(r96Var5.Z, r96Var5.k);
            }
            i57++;
        }
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        m10 m10Var = new m10(15);
        gl7 gl7Var = (gl7) m10Var.c;
        y72 y72Var = (y72) di3Var;
        long j = y72Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i2 = (int) j2;
        y72Var.peekFully(gl7Var.a, 0, 4, false);
        m10Var.b = 4;
        for (long jV = gl7Var.v(); jV != 440786851; jV = ((jV << 8) & (-256)) | ((long) (gl7Var.a[0] & 255))) {
            int i3 = m10Var.b + 1;
            m10Var.b = i3;
            if (i3 == i2) {
                return false;
            }
            y72Var.peekFully(gl7Var.a, 0, 1, false);
        }
        long jT = m10Var.t(y72Var);
        long j3 = m10Var.b;
        if (jT != Long.MIN_VALUE && (j == -1 || j3 + jT < j)) {
            while (true) {
                long j4 = m10Var.b;
                long j5 = j3 + jT;
                if (j4 < j5) {
                    if (m10Var.t(y72Var) == Long.MIN_VALUE) {
                        break;
                    }
                    long jT2 = m10Var.t(y72Var);
                    if (jT2 < 0 || jT2 > 2147483647L) {
                        break;
                    }
                    if (jT2 != 0) {
                        int i4 = (int) jT2;
                        y72Var.b(i4, false);
                        m10Var.b += i4;
                    }
                } else if (j4 == j5) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(int i2) {
        if (this.x != null) {
            return;
        }
        throw ParserException.createForMalformedContainer("Element " + i2 + " must be in a TrackEntry", null);
    }

    public final void g(r96 r96Var, long j, int i2, int i3, int i4) {
        byte[] bArrH;
        int i5;
        int i6;
        zka zkaVar = r96Var.V;
        if (zkaVar != null) {
            zkaVar.c(r96Var.Z, j, i2, i3, i4, r96Var.k);
        } else {
            if ("S_TEXT/UTF8".equals(r96Var.c) || "S_TEXT/ASS".equals(r96Var.c) || "S_TEXT/WEBVTT".equals(r96Var.c)) {
                if (this.N > 1) {
                    te6.J0("Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.L;
                    if (j2 == C.TIME_UNSET) {
                        te6.J0("Skipping subtitle sample with no duration.");
                    } else {
                        String str = r96Var.c;
                        gl7 gl7Var = this.m;
                        byte[] bArr = gl7Var.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                                bArrH = h(j2, 10000L, "%01d:%02d:%02d:%02d");
                                i5 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrH = h(j2, 1000L, "%02d:%02d:%02d.%03d");
                                i5 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrH = h(j2, 1000L, "%02d:%02d:%02d,%03d");
                                i5 = 19;
                                break;
                            default:
                                gx8.c();
                                return;
                        }
                        System.arraycopy(bArrH, 0, bArr, i5, bArrH.length);
                        for (int i7 = gl7Var.b; i7 < gl7Var.c; i7++) {
                            if (gl7Var.a[i7] == 0) {
                                gl7Var.E(i7);
                                break;
                            }
                        }
                        r96Var.Z.a(gl7Var, gl7Var.c, 0);
                        i6 = i3 + gl7Var.c;
                    }
                }
                i6 = i3;
            } else {
                i6 = i3;
            }
            if ((i2 & 268435456) != 0) {
                int i8 = this.N;
                gl7 gl7Var2 = this.p;
                if (i8 > 1) {
                    gl7Var2.C(0);
                } else {
                    int i9 = gl7Var2.c;
                    r96Var.Z.a(gl7Var2, i9, 2);
                    i6 += i9;
                }
            }
            r96Var.Z.c(j, i2, i6, i4, r96Var.k);
        }
        this.I = true;
    }

    public final void i(di3 di3Var, int i2) {
        gl7 gl7Var = this.f4184i;
        if (gl7Var.c >= i2) {
            return;
        }
        byte[] bArr = gl7Var.a;
        if (bArr.length < i2) {
            gl7Var.b(Math.max(bArr.length * 2, i2));
        }
        byte[] bArr2 = gl7Var.a;
        int i3 = gl7Var.c;
        di3Var.readFully(bArr2, i3, i2 - i3);
        gl7Var.E(i2);
    }

    public final void j() {
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = false;
        this.Z = false;
        this.a0 = false;
        this.b0 = 0;
        this.c0 = (byte) 0;
        this.d0 = false;
        this.l.C(0);
    }

    public final long k(long j) throws ParserException {
        long j2 = this.t;
        if (j2 == C.TIME_UNSET) {
            throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
        }
        int i2 = jya.a;
        return jya.W(j, j2, 1000L, RoundingMode.DOWN);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    public final int l(di3 di3Var, r96 r96Var, int i2, boolean z) {
        int iB;
        int iB2;
        int i3;
        boolean z2;
        int i4;
        if ("S_TEXT/UTF8".equals(r96Var.c)) {
            m(di3Var, f0, i2);
            int i5 = this.W;
            j();
            return i5;
        }
        if ("S_TEXT/ASS".equals(r96Var.c)) {
            m(di3Var, h0, i2);
            int i6 = this.W;
            j();
            return i6;
        }
        if ("S_TEXT/WEBVTT".equals(r96Var.c)) {
            m(di3Var, i0, i2);
            int i7 = this.W;
            j();
            return i7;
        }
        cha chaVar = r96Var.Z;
        boolean z3 = this.Y;
        gl7 gl7Var = this.l;
        int i8 = 2;
        if (!z3) {
            boolean z4 = r96Var.f4023i;
            gl7 gl7Var2 = this.f4184i;
            if (z4) {
                this.R &= -1073741825;
                if (!this.Z) {
                    di3Var.readFully(gl7Var2.a, 0, 1);
                    this.V++;
                    byte b = gl7Var2.a[0];
                    if ((b & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.c0 = b;
                    this.Z = true;
                }
                byte b2 = this.c0;
                if ((b2 & 1) != 1) {
                    i3 = 2;
                } else {
                    boolean z5 = (b2 & 2) == 2;
                    this.R |= 1073741824;
                    if (!this.d0) {
                        gl7 gl7Var3 = this.n;
                        di3Var.readFully(gl7Var3.a, 0, 8);
                        this.V += 8;
                        this.d0 = true;
                        gl7Var2.a[0] = (byte) ((z5 ? 128 : 0) | 8);
                        gl7Var2.F(0);
                        chaVar.a(gl7Var2, 1, 1);
                        this.W++;
                        gl7Var3.F(0);
                        chaVar.a(gl7Var3, 8, 1);
                        this.W += 8;
                    }
                    if (z5) {
                        if (!this.a0) {
                            di3Var.readFully(gl7Var2.a, 0, 1);
                            this.V++;
                            gl7Var2.F(0);
                            this.b0 = gl7Var2.t();
                            this.a0 = true;
                        }
                        int i9 = this.b0 * 4;
                        gl7Var2.C(i9);
                        di3Var.readFully(gl7Var2.a, 0, i9);
                        this.V += i9;
                        short s = (short) ((this.b0 / 2) + 1);
                        int i10 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.q;
                        if (byteBuffer == null || byteBuffer.capacity() < i10) {
                            this.q = ByteBuffer.allocate(i10);
                        }
                        this.q.position(0);
                        this.q.putShort(s);
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            i4 = this.b0;
                            if (i11 >= i4) {
                                break;
                            }
                            int iX = gl7Var2.x();
                            int i13 = i11 % 2;
                            int i14 = i8;
                            ByteBuffer byteBuffer2 = this.q;
                            if (i13 == 0) {
                                byteBuffer2.putShort((short) (iX - i12));
                            } else {
                                byteBuffer2.putInt(iX - i12);
                            }
                            i11++;
                            i12 = iX;
                            i8 = i14;
                        }
                        i3 = i8;
                        int i15 = (i2 - this.V) - i12;
                        int i16 = i4 % 2;
                        ByteBuffer byteBuffer3 = this.q;
                        if (i16 == 1) {
                            byteBuffer3.putInt(i15);
                        } else {
                            byteBuffer3.putShort((short) i15);
                            this.q.putInt(0);
                        }
                        byte[] bArrArray = this.q.array();
                        gl7 gl7Var4 = this.o;
                        gl7Var4.D(bArrArray, i10);
                        chaVar.a(gl7Var4, i10, 1);
                        this.W += i10;
                    } else {
                        i3 = 2;
                    }
                }
            } else {
                i3 = 2;
                byte[] bArr = r96Var.j;
                if (bArr != null) {
                    gl7Var.D(bArr, bArr.length);
                }
            }
            if ("A_OPUS".equals(r96Var.c)) {
                z2 = z;
            } else {
                z2 = r96Var.g > 0;
            }
            if (z2) {
                this.R |= 268435456;
                this.p.C(0);
                int i17 = (gl7Var.c + i2) - this.V;
                gl7Var2.C(4);
                byte[] bArr2 = gl7Var2.a;
                bArr2[0] = (byte) ((i17 >> 24) & 255);
                bArr2[1] = (byte) ((i17 >> 16) & 255);
                bArr2[i3] = (byte) ((i17 >> 8) & 255);
                bArr2[3] = (byte) (i17 & 255);
                chaVar.a(gl7Var2, 4, i3);
                this.W += 4;
            }
            this.Y = true;
        }
        int i18 = i2 + gl7Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(r96Var.c) && !"V_MPEGH/ISO/HEVC".equals(r96Var.c)) {
            if (r96Var.V != null) {
                bxb.m(gl7Var.c == 0);
                r96Var.V.e(di3Var);
            }
            while (true) {
                int i19 = this.V;
                if (i19 >= i18) {
                    break;
                }
                int i20 = i18 - i19;
                int iA = gl7Var.a();
                if (iA > 0) {
                    iB2 = Math.min(i20, iA);
                    chaVar.a(gl7Var, iB2, 0);
                } else {
                    iB2 = chaVar.b(di3Var, i20, false);
                }
                this.V += iB2;
                this.W += iB2;
            }
        } else {
            gl7 gl7Var5 = this.f4183h;
            byte[] bArr3 = gl7Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i21 = r96Var.a0;
            int i22 = 4 - i21;
            while (this.V < i18) {
                int i23 = this.X;
                if (i23 == 0) {
                    int iMin = Math.min(i21, gl7Var.a());
                    di3Var.readFully(bArr3, i22 + iMin, i21 - iMin);
                    if (iMin > 0) {
                        gl7Var.e(bArr3, i22, iMin);
                    }
                    this.V += i21;
                    gl7Var5.F(0);
                    this.X = gl7Var5.x();
                    gl7 gl7Var6 = this.g;
                    gl7Var6.F(0);
                    chaVar.a(gl7Var6, 4, 0);
                    this.W += 4;
                } else {
                    int iA2 = gl7Var.a();
                    if (iA2 > 0) {
                        iB = Math.min(i23, iA2);
                        chaVar.a(gl7Var, iB, 0);
                    } else {
                        iB = chaVar.b(di3Var, i23, false);
                    }
                    this.V += iB;
                    this.W += iB;
                    this.X -= iB;
                }
            }
        }
        if ("A_VORBIS".equals(r96Var.c)) {
            gl7 gl7Var7 = this.j;
            gl7Var7.F(0);
            chaVar.a(gl7Var7, 4, 0);
            this.W += 4;
        }
        int i24 = this.W;
        j();
        return i24;
    }

    public final void m(di3 di3Var, byte[] bArr, int i2) {
        int length = bArr.length + i2;
        gl7 gl7Var = this.m;
        byte[] bArr2 = gl7Var.a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i2);
            gl7Var.getClass();
            gl7Var.D(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        di3Var.readFully(gl7Var.a, bArr.length, i2);
        gl7Var.F(0);
        gl7Var.E(length);
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        this.E = C.TIME_UNSET;
        this.J = 0;
        r72 r72Var = this.a;
        r72Var.c = 0;
        r72Var.b.clear();
        oza ozaVar = (oza) r72Var.f;
        ozaVar.b = 0;
        ozaVar.c = 0;
        oza ozaVar2 = this.b;
        ozaVar2.b = 0;
        ozaVar2.c = 0;
        j();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i2 >= sparseArray.size()) {
                return;
            }
            zka zkaVar = ((r96) sparseArray.valueAt(i2)).V;
            if (zkaVar != null) {
                zkaVar.b = false;
                zkaVar.c = 0;
            }
            i2++;
        }
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
