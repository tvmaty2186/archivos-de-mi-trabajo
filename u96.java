package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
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
public final class u96 implements ci3 {
    public static final byte[] c0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] d0;
    public static final byte[] e0;
    public static final byte[] f0;
    public static final UUID g0;
    public static final Map h0;
    public long A;
    public long B;
    public g06 C;
    public g06 D;
    public boolean E;
    public boolean F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public long R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public int Y;
    public byte Z;
    public final r72 a;
    public boolean a0;
    public final oza b;
    public gi3 b0;
    public final SparseArray c;
    public final boolean d;
    public final hl7 e;
    public final hl7 f;
    public final hl7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hl7 f4271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hl7 f4272i;
    public final hl7 j;
    public final hl7 k;
    public final hl7 l;
    public final hl7 m;
    public final hl7 n;
    public ByteBuffer o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public s96 u;
    public boolean v;
    public int w;
    public long x;
    public boolean y;
    public long z;

    static {
        int i2 = iya.a;
        d0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(w51.c);
        e0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        g0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        k5c.z(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        k5c.z(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        h0 = Collections.unmodifiableMap(map);
    }

    public u96() {
        r72 r72Var = new r72(1);
        this.q = -1L;
        this.r = C.TIME_UNSET;
        this.s = C.TIME_UNSET;
        this.t = C.TIME_UNSET;
        this.z = -1L;
        this.A = -1L;
        this.B = C.TIME_UNSET;
        this.a = r72Var;
        r72Var.g = new iy4(this);
        this.d = true;
        this.b = new oza(1);
        this.c = new SparseArray();
        this.g = new hl7(4);
        this.f4271h = new hl7(ByteBuffer.allocate(4).putInt(-1).array());
        this.f4272i = new hl7(4);
        this.e = new hl7(jna.b);
        this.f = new hl7(4);
        this.j = new hl7();
        this.k = new hl7();
        this.l = new hl7(8);
        this.m = new hl7();
        this.n = new hl7();
        this.L = new int[1];
    }

    public static byte[] g(long j, long j2, String str) {
        jna.d(j != C.TIME_UNSET);
        int i2 = (int) (j / 3600000000L);
        long j3 = j - (((long) i2) * 3600000000L);
        int i3 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i3) * 60000000);
        int i4 = (int) (j4 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (((long) i4) * 1000000)) / j2)));
        int i5 = iya.a;
        return str2.getBytes(w51.c);
    }

    public final void a(int i2) {
        if (this.C == null || this.D == null) {
            throw ParserException.createForMalformedContainer("Element " + i2 + " must be in a Cues", null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:228:0x037c  */
    /* JADX WARN: Code duplicated, block: B:510:0x0879  */
    /* JADX WARN: Code duplicated, block: B:515:0x088e  */
    /* JADX WARN: Code duplicated, block: B:516:0x0890  */
    /* JADX WARN: Code duplicated, block: B:519:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:520:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:522:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:524:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:526:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:529:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:531:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:534:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:537:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:540:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:542:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:562:0x099d  */
    /* JADX WARN: Code duplicated, block: B:564:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:567:0x09af  */
    /* JADX WARN: Code duplicated, block: B:570:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:573:0x09ca  */
    /* JADX WARN: Code duplicated, block: B:592:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:594:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:596:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:612:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v60, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r3v48, types: [java.lang.Object, s96] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v13, types: [z72] */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException, EOFException, InterruptedIOException {
        ei3 ei3Var2;
        boolean z;
        int i2;
        boolean z2;
        String str;
        ?? r6;
        int i3;
        int iB;
        boolean z3;
        boolean z4;
        byte b;
        List listOf;
        int iO;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList;
        Throwable th;
        String str2;
        Pair pair;
        List list;
        String str3;
        List list2;
        List list3;
        List list4;
        byte[] bArr;
        int i7;
        nx3 nx3Var;
        boolean zG;
        int i8;
        int i9;
        int i10;
        float f;
        qd1 qd1Var;
        String str4;
        int iIntValue;
        int i11;
        byte[] bArr2;
        int i12;
        int i13;
        int i14;
        String str5;
        q80 q80VarB;
        List list5;
        n99 oa0Var;
        int i15;
        int i16;
        u96 u96Var = this;
        u96Var.F = false;
        boolean z5 = true;
        boolean z6 = true;
        while (z6 && !u96Var.F) {
            r72 r72Var = u96Var.a;
            oza ozaVar = (oza) r72Var.f;
            ArrayDeque arrayDeque = r72Var.b;
            jna.i((iy4) r72Var.g);
            while (true) {
                q72 q72Var = (q72) arrayDeque.peek();
                if (q72Var == null || ((z72) ei3Var).d < q72Var.b) {
                    ?? r0 = 0;
                    if (r72Var.c == 0) {
                        ei3Var2 = ei3Var;
                        int i17 = 4;
                        long jD = ozaVar.d(ei3Var2, true, false, 4);
                        if (jD == -2) {
                            byte[] bArr3 = r72Var.a;
                            ((z72) ei3Var2).f = 0;
                            while (true) {
                                r6 = (z72) ei3Var2;
                                r6.peekFully(bArr3, r0, i17, r0);
                                byte b2 = bArr3[r0];
                                int i18 = 0;
                                while (true) {
                                    long[] jArr = oza.e;
                                    if (i18 >= 8) {
                                        i3 = -1;
                                        break;
                                    }
                                    if ((jArr[i18] & ((long) b2)) != 0) {
                                        i3 = i18 + 1;
                                        break;
                                    }
                                    i18++;
                                }
                                if (i3 != -1 && i3 <= 4) {
                                    iB = (int) oza.b(bArr3, i3, false);
                                    Object obj = ((iy4) r72Var.g).a;
                                    if (iB == 357149030 || iB == 524531317 || iB == 475249515 || iB == 374648427) {
                                        break;
                                    }
                                }
                                r6.skipFully(1);
                                r0 = 0;
                                i17 = 4;
                            }
                            r6.skipFully(i3);
                            jD = iB;
                        }
                        z = true;
                        if (jD == -1) {
                            z6 = false;
                            z2 = false;
                            break;
                        }
                        r72Var.d = (int) jD;
                        r72Var.c = 1;
                    } else {
                        ei3Var2 = ei3Var;
                        z = true;
                    }
                    if (r72Var.c == z) {
                        r72Var.e = ozaVar.d(ei3Var2, false, z, 8);
                        r72Var.c = 2;
                    }
                    iy4 iy4Var = (iy4) r72Var.g;
                    int i19 = r72Var.d;
                    Object obj2 = iy4Var.a;
                    switch (i19) {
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
                        ((z72) ei3Var2).skipFully((int) r72Var.e);
                        r72Var.c = 0;
                        z5 = true;
                    } else if (i2 == 1) {
                        long j = ((z72) ei3Var2).d;
                        arrayDeque.push(new q72(i19, r72Var.e + j));
                        iy4 iy4Var2 = (iy4) r72Var.g;
                        int i20 = r72Var.d;
                        long j2 = r72Var.e;
                        u96 u96Var2 = (u96) iy4Var2.a;
                        jna.i(u96Var2.b0);
                        if (i20 != 160) {
                            if (i20 == 174) {
                                s96 s96Var = new s96();
                                s96Var.m = -1;
                                s96Var.n = -1;
                                s96Var.o = -1;
                                s96Var.p = -1;
                                s96Var.q = 0;
                                s96Var.r = -1;
                                s96Var.s = 0.0f;
                                s96Var.t = 0.0f;
                                s96Var.u = 0.0f;
                                s96Var.v = null;
                                s96Var.w = -1;
                                s96Var.x = false;
                                s96Var.y = -1;
                                s96Var.z = -1;
                                s96Var.A = -1;
                                s96Var.B = 1000;
                                s96Var.C = 200;
                                s96Var.D = -1.0f;
                                s96Var.E = -1.0f;
                                s96Var.F = -1.0f;
                                s96Var.G = -1.0f;
                                s96Var.H = -1.0f;
                                s96Var.I = -1.0f;
                                s96Var.J = -1.0f;
                                s96Var.K = -1.0f;
                                s96Var.L = -1.0f;
                                s96Var.M = -1.0f;
                                s96Var.O = 1;
                                s96Var.P = -1;
                                s96Var.Q = 8000;
                                s96Var.R = 0L;
                                s96Var.S = 0L;
                                s96Var.V = true;
                                s96Var.W = "eng";
                                u96Var2.u = s96Var;
                            } else if (i20 == 187) {
                                z2 = false;
                                u96Var2.E = false;
                            } else if (i20 == 19899) {
                                u96Var2.w = -1;
                                u96Var2.x = -1L;
                            } else if (i20 == 20533) {
                                u96Var2.e(i20);
                                u96Var2.u.f4103h = true;
                            } else if (i20 == 21968) {
                                u96Var2.e(i20);
                                u96Var2.u.x = true;
                            } else if (i20 == 408125543) {
                                long j3 = u96Var2.q;
                                if (j3 != -1 && j3 != j) {
                                    throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
                                }
                                u96Var2.q = j;
                                u96Var2.p = j2;
                            } else if (i20 == 475249515) {
                                u96Var2.C = new g06((byte) 0, 1);
                                u96Var2.D = new g06((byte) 0, 1);
                            } else if (i20 == 524531317 && !u96Var2.v) {
                                if (!u96Var2.d || u96Var2.z == -1) {
                                    u96Var2.b0.h(new oa0(u96Var2.t));
                                    u96Var2.v = true;
                                } else {
                                    u96Var2.y = true;
                                }
                            }
                            z2 = false;
                        } else {
                            z2 = false;
                            u96Var2.Q = false;
                            u96Var2.R = 0L;
                        }
                        r72Var.c = z2 ? 1 : 0;
                    } else if (i2 == 2) {
                        long j4 = r72Var.e;
                        if (j4 > 8) {
                            throw ParserException.createForMalformedContainer("Invalid integer size: " + r72Var.e, null);
                        }
                        iy4Var.a0(i19, r72Var.b(ei3Var2, (int) j4));
                        z2 = false;
                        r72Var.c = 0;
                    } else if (i2 == 3) {
                        long j5 = r72Var.e;
                        if (j5 > 2147483647L) {
                            throw ParserException.createForMalformedContainer("String element size: " + r72Var.e, null);
                        }
                        int i21 = (int) j5;
                        if (i21 == 0) {
                            str = "";
                        } else {
                            byte[] bArr4 = new byte[i21];
                            ((z72) ei3Var2).readFully(bArr4, 0, i21, false);
                            while (i21 > 0 && bArr4[i21 - 1] == 0) {
                                i21--;
                            }
                            str = new String(bArr4, 0, i21);
                        }
                        u96 u96Var3 = (u96) iy4Var.a;
                        if (i19 == 134) {
                            u96Var3.e(i19);
                            u96Var3.u.b = str;
                        } else if (i19 != 17026) {
                            if (i19 == 21358) {
                                u96Var3.e(i19);
                                u96Var3.u.a = str;
                            } else if (i19 == 2274716) {
                                u96Var3.e(i19);
                                u96Var3.u.W = str;
                            }
                        } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                            throw ParserException.createForMalformedContainer("DocType " + str + " not supported", null);
                        }
                        z2 = false;
                        r72Var.c = 0;
                    } else if (i2 == 4) {
                        iy4Var.P(i19, (int) r72Var.e, ei3Var2);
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
                        int i22 = (int) j6;
                        long jB = r72Var.b(ei3Var2, i22);
                        double dIntBitsToFloat = i22 == 4 ? Float.intBitsToFloat((int) jB) : Double.longBitsToDouble(jB);
                        u96 u96Var4 = (u96) iy4Var.a;
                        if (i19 == 181) {
                            u96Var4.e(i19);
                            u96Var4.u.Q = (int) dIntBitsToFloat;
                        } else if (i19 != 17545) {
                            switch (i19) {
                                case 21969:
                                    u96Var4.e(i19);
                                    u96Var4.u.D = (float) dIntBitsToFloat;
                                    break;
                                case 21970:
                                    u96Var4.e(i19);
                                    u96Var4.u.E = (float) dIntBitsToFloat;
                                    break;
                                case 21971:
                                    u96Var4.e(i19);
                                    u96Var4.u.F = (float) dIntBitsToFloat;
                                    break;
                                case 21972:
                                    u96Var4.e(i19);
                                    u96Var4.u.G = (float) dIntBitsToFloat;
                                    break;
                                case 21973:
                                    u96Var4.e(i19);
                                    u96Var4.u.H = (float) dIntBitsToFloat;
                                    break;
                                case 21974:
                                    u96Var4.e(i19);
                                    u96Var4.u.I = (float) dIntBitsToFloat;
                                    break;
                                case 21975:
                                    u96Var4.e(i19);
                                    u96Var4.u.J = (float) dIntBitsToFloat;
                                    break;
                                case 21976:
                                    u96Var4.e(i19);
                                    u96Var4.u.K = (float) dIntBitsToFloat;
                                    break;
                                case 21977:
                                    u96Var4.e(i19);
                                    u96Var4.u.L = (float) dIntBitsToFloat;
                                    break;
                                case 21978:
                                    u96Var4.e(i19);
                                    u96Var4.u.M = (float) dIntBitsToFloat;
                                    break;
                                default:
                                    switch (i19) {
                                        case 30323:
                                            u96Var4.e(i19);
                                            u96Var4.u.s = (float) dIntBitsToFloat;
                                            break;
                                        case 30324:
                                            u96Var4.e(i19);
                                            u96Var4.u.t = (float) dIntBitsToFloat;
                                            break;
                                        case 30325:
                                            u96Var4.e(i19);
                                            u96Var4.u.u = (float) dIntBitsToFloat;
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            u96Var4.s = (long) dIntBitsToFloat;
                        }
                        z2 = false;
                        r72Var.c = 0;
                    }
                } else {
                    iy4 iy4Var3 = (iy4) r72Var.g;
                    int i23 = ((q72) arrayDeque.pop()).a;
                    u96 u96Var5 = (u96) iy4Var3.a;
                    SparseArray sparseArray = u96Var5.c;
                    jna.i(u96Var5.b0);
                    if (i23 == 160) {
                        if (u96Var5.G == 2) {
                            s96 s96Var2 = (s96) sparseArray.get(u96Var5.M);
                            s96Var2.X.getClass();
                            if (u96Var5.R > 0 && "A_OPUS".equals(s96Var2.b)) {
                                hl7 hl7Var = u96Var5.n;
                                byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(u96Var5.R).array();
                                hl7Var.getClass();
                                hl7Var.y(bArrArray, bArrArray.length);
                            }
                            int i24 = 0;
                            for (int i25 = 0; i25 < u96Var5.K; i25++) {
                                i24 += u96Var5.L[i25];
                            }
                            int i26 = 0;
                            while (i26 < u96Var5.K) {
                                long j7 = u96Var5.H + ((long) ((s96Var2.e * i26) / 1000));
                                int i27 = u96Var5.O;
                                if (i26 == 0 && !u96Var5.Q) {
                                    i27 |= 1;
                                }
                                int i28 = u96Var5.L[i26];
                                int i29 = i24 - i28;
                                u96Var5.f(s96Var2, j7, i27, i28, i29);
                                i26++;
                                i24 = i29;
                            }
                            z4 = false;
                            u96Var5.G = 0;
                        }
                        ei3Var2 = ei3Var;
                        z2 = z4;
                    } else if (i23 == 174) {
                        ?? r3 = u96Var5.u;
                        jna.i(r3);
                        String str6 = r3.b;
                        if (str6 == null) {
                            throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
                        }
                        switch (str6) {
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
                                gi3 gi3Var = u96Var5.b0;
                                int i30 = r3.c;
                                switch (str6) {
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
                                String str7 = MimeTypes.VIDEO_UNKNOWN;
                                switch (b) {
                                    case 0:
                                    case 1:
                                    case 9:
                                        byte[] bArr5 = r3.k;
                                        List listSingletonList = bArr5 == null ? null : Collections.singletonList(bArr5);
                                        str7 = MimeTypes.VIDEO_MP4V;
                                        listOf = listSingletonList;
                                        iO = -1;
                                        i6 = -1;
                                        list5 = listOf;
                                        str2 = null;
                                        list4 = list5;
                                        bArr = r3.N;
                                        if (bArr != null && (q80VarB = q80.b(new hl7(bArr))) != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z7 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31 = (z7 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9 || (i12 = r3.p) == i9) {
                                                f = -1.0f;
                                            } else {
                                                f = (r3.n * i10) / (r3.m * i12);
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f || r3.E == -1.0f || r3.F == -1.0f || r3.G == -1.0f || r3.H == -1.0f || r3.I == -1.0f || r3.J == -1.0f || r3.K == -1.0f || r3.L == -1.0f || r3.M == -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = new byte[25];
                                                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                                    byteBufferOrder.put((byte) 0);
                                                    byteBufferOrder.putShort((short) ((r3.D * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.E * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.F * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.G * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.H * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.I * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.J * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((r3.K * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) (r3.L + 0.5f));
                                                    byteBufferOrder.putShort((short) (r3.M + 0.5f));
                                                    byteBufferOrder.putShort((short) r3.B);
                                                    byteBufferOrder.putShort((short) r3.C);
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null && map.containsKey(str4)) {
                                                iIntValue = ((Integer) map.get(r3.a)).intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0 || Float.compare(r3.s, 0.0f) != 0 || Float.compare(r3.t, 0.0f) != 0) {
                                                i11 = iIntValue;
                                            } else if (Float.compare(r3.u, 0.0f) == 0) {
                                                i11 = 0;
                                            } else if (Float.compare(r3.t, 90.0f) == 0) {
                                                i11 = 90;
                                            } else if (Float.compare(r3.t, -180.0f) == 0 || Float.compare(r3.t, 180.0f) == 0) {
                                                i11 = 180;
                                            } else if (Float.compare(r3.t, -90.0f) == 0) {
                                                i11 = 270;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7) && !MimeTypes.TEXT_SSA.equals(str7) && !MimeTypes.TEXT_VTT.equals(str7) && !MimeTypes.APPLICATION_VOBSUB.equals(str7) && !MimeTypes.APPLICATION_PGS.equals(str7) && !MimeTypes.APPLICATION_DVBSUBS.equals(str7)) {
                                                throw ParserException.createForMalformedContainer("Unexpected MIME type.", null);
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null && !map.containsKey(str5)) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var = new ox3(nx3Var);
                                        dha dhaVarMo564track = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track;
                                        dhaVarMo564track.b(ox3Var);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 2:
                                        i30 = i30;
                                        u96Var5 = u96Var5;
                                        hl7 hl7Var2 = new hl7(r3.a(str6));
                                        try {
                                            int iJ = hl7Var2.j();
                                            if (iJ != 1) {
                                                if (iJ == 65534) {
                                                    hl7Var2.A(24);
                                                    long jK = hl7Var2.k();
                                                    UUID uuid = g0;
                                                    if (jK != uuid.getMostSignificantBits() || hl7Var2.k() != uuid.getLeastSignificantBits()) {
                                                    }
                                                    str7 = MimeTypes.AUDIO_UNKNOWN;
                                                    iO = -1;
                                                    i6 = -1;
                                                    str2 = null;
                                                    list4 = null;
                                                    bArr = r3.N;
                                                    if (bArr != null) {
                                                        str2 = q80VarB.a;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z8 = r3.V;
                                                    if (r3.U) {
                                                        i7 = 2;
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int i32 = (z8 ? 1 : 0) | i7;
                                                    nx3Var = new nx3();
                                                    zG = qk6.g(str7);
                                                    Map map2 = h0;
                                                    if (zG) {
                                                        nx3Var.x = r3.O;
                                                        nx3Var.y = r3.Q;
                                                        nx3Var.z = iO;
                                                        i8 = 1;
                                                    } else if (qk6.i(str7)) {
                                                        if (r3.q == 0) {
                                                            i13 = r3.o;
                                                            i9 = -1;
                                                            if (i13 == -1) {
                                                                i13 = r3.m;
                                                            }
                                                            r3.o = i13;
                                                            i14 = r3.p;
                                                            if (i14 == -1) {
                                                                i14 = r3.n;
                                                            }
                                                            r3.p = i14;
                                                        } else {
                                                            i9 = -1;
                                                        }
                                                        i10 = r3.o;
                                                        if (i10 != i9) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (r3.x) {
                                                            if (r3.D != -1.0f) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = null;
                                                            }
                                                            qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                                        } else {
                                                            qd1Var = null;
                                                        }
                                                        str4 = r3.a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r3.r == 0) {
                                                            i11 = iIntValue;
                                                        } else {
                                                            i11 = iIntValue;
                                                        }
                                                        nx3Var.p = r3.m;
                                                        nx3Var.q = r3.n;
                                                        nx3Var.t = f;
                                                        nx3Var.s = i11;
                                                        nx3Var.u = r3.v;
                                                        nx3Var.v = r3.w;
                                                        nx3Var.w = qd1Var;
                                                        i8 = 2;
                                                    } else {
                                                        if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                                        }
                                                        i8 = 3;
                                                    }
                                                    str5 = r3.a;
                                                    if (str5 != null) {
                                                        nx3Var.b = r3.a;
                                                    }
                                                    nx3Var.a = Integer.toString(i30);
                                                    nx3Var.k = str7;
                                                    nx3Var.l = i6;
                                                    nx3Var.c = r3.W;
                                                    nx3Var.d = i32;
                                                    nx3Var.m = list4;
                                                    nx3Var.f3762h = str2;
                                                    nx3Var.n = r3.l;
                                                    ox3 ox3Var2 = new ox3(nx3Var);
                                                    dha dhaVarMo564track2 = gi3Var.mo564track(r3.c, i8);
                                                    r3.X = dhaVarMo564track2;
                                                    dhaVarMo564track2.b(ox3Var2);
                                                    sparseArray.put(r3.c, r3);
                                                    u96Var5 = u96Var5;
                                                }
                                                hw6.u0();
                                                str7 = MimeTypes.AUDIO_UNKNOWN;
                                                iO = -1;
                                                i6 = -1;
                                                str2 = null;
                                                list4 = null;
                                                bArr = r3.N;
                                                if (bArr != null) {
                                                    str2 = q80VarB.a;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z9 = r3.V;
                                                if (r3.U) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i33 = (z9 ? 1 : 0) | i7;
                                                nx3Var = new nx3();
                                                zG = qk6.g(str7);
                                                Map map3 = h0;
                                                if (zG) {
                                                    nx3Var.x = r3.O;
                                                    nx3Var.y = r3.Q;
                                                    nx3Var.z = iO;
                                                    i8 = 1;
                                                } else if (qk6.i(str7)) {
                                                    if (r3.q == 0) {
                                                        i13 = r3.o;
                                                        i9 = -1;
                                                        if (i13 == -1) {
                                                            i13 = r3.m;
                                                        }
                                                        r3.o = i13;
                                                        i14 = r3.p;
                                                        if (i14 == -1) {
                                                            i14 = r3.n;
                                                        }
                                                        r3.p = i14;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i10 = r3.o;
                                                    if (i10 != i9) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (r3.x) {
                                                        if (r3.D != -1.0f) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = null;
                                                        }
                                                        qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                                    } else {
                                                        qd1Var = null;
                                                    }
                                                    str4 = r3.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.r == 0) {
                                                        i11 = iIntValue;
                                                    } else {
                                                        i11 = iIntValue;
                                                    }
                                                    nx3Var.p = r3.m;
                                                    nx3Var.q = r3.n;
                                                    nx3Var.t = f;
                                                    nx3Var.s = i11;
                                                    nx3Var.u = r3.v;
                                                    nx3Var.v = r3.w;
                                                    nx3Var.w = qd1Var;
                                                    i8 = 2;
                                                } else {
                                                    if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                                    }
                                                    i8 = 3;
                                                }
                                                str5 = r3.a;
                                                if (str5 != null) {
                                                    nx3Var.b = r3.a;
                                                }
                                                nx3Var.a = Integer.toString(i30);
                                                nx3Var.k = str7;
                                                nx3Var.l = i6;
                                                nx3Var.c = r3.W;
                                                nx3Var.d = i33;
                                                nx3Var.m = list4;
                                                nx3Var.f3762h = str2;
                                                nx3Var.n = r3.l;
                                                ox3 ox3Var3 = new ox3(nx3Var);
                                                dha dhaVarMo564track3 = gi3Var.mo564track(r3.c, i8);
                                                r3.X = dhaVarMo564track3;
                                                dhaVarMo564track3.b(ox3Var3);
                                                sparseArray.put(r3.c, r3);
                                                u96Var5 = u96Var5;
                                                break;
                                            }
                                            iO = iya.o(r3.P);
                                            if (iO == 0) {
                                                hw6.u0();
                                                str7 = MimeTypes.AUDIO_UNKNOWN;
                                                iO = -1;
                                            } else {
                                                str7 = MimeTypes.AUDIO_RAW;
                                            }
                                            i6 = -1;
                                            str2 = null;
                                            list4 = null;
                                            bArr = r3.N;
                                            if (bArr != null) {
                                                str2 = q80VarB.a;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z10 = r3.V;
                                            if (r3.U) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i34 = (z10 ? 1 : 0) | i7;
                                            nx3Var = new nx3();
                                            zG = qk6.g(str7);
                                            Map map4 = h0;
                                            if (zG) {
                                                nx3Var.x = r3.O;
                                                nx3Var.y = r3.Q;
                                                nx3Var.z = iO;
                                                i8 = 1;
                                            } else if (qk6.i(str7)) {
                                                if (r3.q == 0) {
                                                    i13 = r3.o;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.o = i13;
                                                    i14 = r3.p;
                                                    if (i14 == -1) {
                                                        i14 = r3.n;
                                                    }
                                                    r3.p = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.o;
                                                if (i10 != i9) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.x) {
                                                    if (r3.D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                                } else {
                                                    qd1Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.r == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                nx3Var.p = r3.m;
                                                nx3Var.q = r3.n;
                                                nx3Var.t = f;
                                                nx3Var.s = i11;
                                                nx3Var.u = r3.v;
                                                nx3Var.v = r3.w;
                                                nx3Var.w = qd1Var;
                                                i8 = 2;
                                            } else {
                                                if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                nx3Var.b = r3.a;
                                            }
                                            nx3Var.a = Integer.toString(i30);
                                            nx3Var.k = str7;
                                            nx3Var.l = i6;
                                            nx3Var.c = r3.W;
                                            nx3Var.d = i34;
                                            nx3Var.m = list4;
                                            nx3Var.f3762h = str2;
                                            nx3Var.n = r3.l;
                                            ox3 ox3Var4 = new ox3(nx3Var);
                                            dha dhaVarMo564track4 = gi3Var.mo564track(r3.c, i8);
                                            r3.X = dhaVarMo564track4;
                                            dhaVarMo564track4.b(ox3Var4);
                                            sparseArray.put(r3.c, r3);
                                            u96Var5 = u96Var5;
                                        } catch (ArrayIndexOutOfBoundsException unused) {
                                            throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
                                        }
                                        break;
                                    case 3:
                                        i30 = i30;
                                        u96Var5 = u96Var5;
                                        r3.T = new zka(1);
                                        str7 = MimeTypes.AUDIO_TRUEHD;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z11 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i35 = (z11 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map5 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i35;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var5 = new ox3(nx3Var);
                                        dha dhaVarMo564track5 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track5;
                                        dhaVarMo564track5.b(ox3Var5);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 4:
                                        byte[] bArrA = r3.a(str6);
                                        try {
                                            try {
                                                if (bArrA[0] != 2) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                int i36 = 0;
                                                int i37 = 1;
                                                while (true) {
                                                    i4 = bArrA[i37] & 255;
                                                    if (i4 != 255) {
                                                        break;
                                                    }
                                                    i36 += 255;
                                                    i37++;
                                                }
                                                int i38 = i36 + i4;
                                                int i39 = i37 + 1;
                                                int i40 = 0;
                                                while (true) {
                                                    i5 = bArrA[i39] & 255;
                                                    if (i5 != 255) {
                                                        break;
                                                    }
                                                    i40 += 255;
                                                    i39++;
                                                }
                                                int i41 = i39 + 1;
                                                int i42 = i40 + i5;
                                                if (bArrA[i41] != 1) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                byte[] bArr6 = new byte[i38];
                                                System.arraycopy(bArrA, i41, bArr6, 0, i38);
                                                int i43 = i41 + i38;
                                                if (bArrA[i43] != 3) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                int i44 = i43 + i42;
                                                if (bArrA[i44] != 5) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                byte[] bArr7 = new byte[bArrA.length - i44];
                                                System.arraycopy(bArrA, i44, bArr7, 0, bArrA.length - i44);
                                                ArrayList arrayList2 = new ArrayList(2);
                                                arrayList2.add(bArr6);
                                                arrayList2.add(bArr7);
                                                str7 = MimeTypes.AUDIO_VORBIS;
                                                i6 = 8192;
                                                arrayList = arrayList2;
                                                iO = -1;
                                                list5 = arrayList;
                                                str2 = null;
                                                list4 = list5;
                                                bArr = r3.N;
                                                if (bArr != null) {
                                                    str2 = q80VarB.a;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z12 = r3.V;
                                                if (r3.U) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i310 = (z12 ? 1 : 0) | i7;
                                                nx3Var = new nx3();
                                                zG = qk6.g(str7);
                                                Map map6 = h0;
                                                if (zG) {
                                                    nx3Var.x = r3.O;
                                                    nx3Var.y = r3.Q;
                                                    nx3Var.z = iO;
                                                    i8 = 1;
                                                } else if (qk6.i(str7)) {
                                                    if (r3.q == 0) {
                                                        i13 = r3.o;
                                                        i9 = -1;
                                                        if (i13 == -1) {
                                                            i13 = r3.m;
                                                        }
                                                        r3.o = i13;
                                                        i14 = r3.p;
                                                        if (i14 == -1) {
                                                            i14 = r3.n;
                                                        }
                                                        r3.p = i14;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i10 = r3.o;
                                                    if (i10 != i9) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (r3.x) {
                                                        if (r3.D != -1.0f) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = null;
                                                        }
                                                        qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                                    } else {
                                                        qd1Var = null;
                                                    }
                                                    str4 = r3.a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r3.r == 0) {
                                                        i11 = iIntValue;
                                                    } else {
                                                        i11 = iIntValue;
                                                    }
                                                    nx3Var.p = r3.m;
                                                    nx3Var.q = r3.n;
                                                    nx3Var.t = f;
                                                    nx3Var.s = i11;
                                                    nx3Var.u = r3.v;
                                                    nx3Var.v = r3.w;
                                                    nx3Var.w = qd1Var;
                                                    i8 = 2;
                                                } else {
                                                    if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                                    }
                                                    i8 = 3;
                                                }
                                                str5 = r3.a;
                                                if (str5 != null) {
                                                    nx3Var.b = r3.a;
                                                }
                                                nx3Var.a = Integer.toString(i30);
                                                nx3Var.k = str7;
                                                nx3Var.l = i6;
                                                nx3Var.c = r3.W;
                                                nx3Var.d = i310;
                                                nx3Var.m = list4;
                                                nx3Var.f3762h = str2;
                                                nx3Var.n = r3.l;
                                                ox3 ox3Var6 = new ox3(nx3Var);
                                                dha dhaVarMo564track6 = gi3Var.mo564track(r3.c, i8);
                                                r3.X = dhaVarMo564track6;
                                                dhaVarMo564track6.b(ox3Var6);
                                                sparseArray.put(r3.c, r3);
                                                u96Var5 = u96Var5;
                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", r3);
                                            }
                                        } catch (ArrayIndexOutOfBoundsException unused3) {
                                            r3 = 0;
                                        }
                                        break;
                                    case 5:
                                        str7 = MimeTypes.AUDIO_MPEG_L2;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = 4096;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z13 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311 = (z13 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map7 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i311;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var7 = new ox3(nx3Var);
                                        dha dhaVarMo564track7 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track7;
                                        dhaVarMo564track7.b(ox3Var7);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 6:
                                        str7 = MimeTypes.AUDIO_MPEG;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = 4096;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z14 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i312 = (z14 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map8 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i312;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var8 = new ox3(nx3Var);
                                        dha dhaVarMo564track8 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track8;
                                        dhaVarMo564track8.b(ox3Var8);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 7:
                                        i30 = i30;
                                        hl7 hl7Var3 = new hl7(r3.a(str6));
                                        try {
                                            hl7Var3.B(16);
                                            long jH = hl7Var3.h();
                                            if (jH != 1482049860) {
                                                if (jH != 859189832) {
                                                    if (jH == 826496599) {
                                                        int i45 = hl7Var3.b + 20;
                                                        byte[] bArr8 = hl7Var3.a;
                                                        while (true) {
                                                            if (i45 >= bArr8.length - 4) {
                                                                th = null;
                                                                throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
                                                            }
                                                            if (bArr8[i45] == 0 && bArr8[i45 + 1] == 0 && bArr8[i45 + 2] == 1) {
                                                                if (bArr8[i45 + 3] == 15) {
                                                                    pair = new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr8, i45, bArr8.length)));
                                                                    break;
                                                                }
                                                            }
                                                            i45++;
                                                        }
                                                    } else {
                                                        str2 = null;
                                                        hw6.u0();
                                                        pair = new Pair(MimeTypes.VIDEO_UNKNOWN, null);
                                                    }
                                                    str7 = (String) pair.first;
                                                    list = (List) pair.second;
                                                    iO = -1;
                                                    i6 = -1;
                                                    list4 = list;
                                                    bArr = r3.N;
                                                    if (bArr != null) {
                                                        str2 = q80VarB.a;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z15 = r3.V;
                                                    if (r3.U) {
                                                        i7 = 2;
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int i313 = (z15 ? 1 : 0) | i7;
                                                    nx3Var = new nx3();
                                                    zG = qk6.g(str7);
                                                    Map map9 = h0;
                                                    if (zG) {
                                                        nx3Var.x = r3.O;
                                                        nx3Var.y = r3.Q;
                                                        nx3Var.z = iO;
                                                        i8 = 1;
                                                    } else if (qk6.i(str7)) {
                                                        if (r3.q == 0) {
                                                            i13 = r3.o;
                                                            i9 = -1;
                                                            if (i13 == -1) {
                                                                i13 = r3.m;
                                                            }
                                                            r3.o = i13;
                                                            i14 = r3.p;
                                                            if (i14 == -1) {
                                                                i14 = r3.n;
                                                            }
                                                            r3.p = i14;
                                                        } else {
                                                            i9 = -1;
                                                        }
                                                        i10 = r3.o;
                                                        if (i10 != i9) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (r3.x) {
                                                            if (r3.D != -1.0f) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = null;
                                                            }
                                                            qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                                        } else {
                                                            qd1Var = null;
                                                        }
                                                        str4 = r3.a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r3.r == 0) {
                                                            i11 = iIntValue;
                                                        } else {
                                                            i11 = iIntValue;
                                                        }
                                                        nx3Var.p = r3.m;
                                                        nx3Var.q = r3.n;
                                                        nx3Var.t = f;
                                                        nx3Var.s = i11;
                                                        nx3Var.u = r3.v;
                                                        nx3Var.v = r3.w;
                                                        nx3Var.w = qd1Var;
                                                        i8 = 2;
                                                    } else {
                                                        if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                                        }
                                                        i8 = 3;
                                                    }
                                                    str5 = r3.a;
                                                    if (str5 != null) {
                                                        nx3Var.b = r3.a;
                                                    }
                                                    nx3Var.a = Integer.toString(i30);
                                                    nx3Var.k = str7;
                                                    nx3Var.l = i6;
                                                    nx3Var.c = r3.W;
                                                    nx3Var.d = i313;
                                                    nx3Var.m = list4;
                                                    nx3Var.f3762h = str2;
                                                    nx3Var.n = r3.l;
                                                    ox3 ox3Var9 = new ox3(nx3Var);
                                                    dha dhaVarMo564track9 = gi3Var.mo564track(r3.c, i8);
                                                    r3.X = dhaVarMo564track9;
                                                    dhaVarMo564track9.b(ox3Var9);
                                                    sparseArray.put(r3.c, r3);
                                                    u96Var5 = u96Var5;
                                                } else {
                                                    pair = new Pair(MimeTypes.VIDEO_H263, null);
                                                }
                                                break;
                                            } else {
                                                th = null;
                                                try {
                                                    pair = new Pair("video/divx", null);
                                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                                    throw ParserException.createForMalformedContainer("Error parsing FourCC private data", th);
                                                }
                                            }
                                            str2 = null;
                                            str7 = (String) pair.first;
                                            list = (List) pair.second;
                                            iO = -1;
                                            i6 = -1;
                                            list4 = list;
                                            bArr = r3.N;
                                            if (bArr != null) {
                                                str2 = q80VarB.a;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z16 = r3.V;
                                            if (r3.U) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i314 = (z16 ? 1 : 0) | i7;
                                            nx3Var = new nx3();
                                            zG = qk6.g(str7);
                                            Map map10 = h0;
                                            if (zG) {
                                                nx3Var.x = r3.O;
                                                nx3Var.y = r3.Q;
                                                nx3Var.z = iO;
                                                i8 = 1;
                                            } else if (qk6.i(str7)) {
                                                if (r3.q == 0) {
                                                    i13 = r3.o;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.o = i13;
                                                    i14 = r3.p;
                                                    if (i14 == -1) {
                                                        i14 = r3.n;
                                                    }
                                                    r3.p = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.o;
                                                if (i10 != i9) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.x) {
                                                    if (r3.D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                                } else {
                                                    qd1Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.r == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                nx3Var.p = r3.m;
                                                nx3Var.q = r3.n;
                                                nx3Var.t = f;
                                                nx3Var.s = i11;
                                                nx3Var.u = r3.v;
                                                nx3Var.v = r3.w;
                                                nx3Var.w = qd1Var;
                                                i8 = 2;
                                            } else {
                                                if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                nx3Var.b = r3.a;
                                            }
                                            nx3Var.a = Integer.toString(i30);
                                            nx3Var.k = str7;
                                            nx3Var.l = i6;
                                            nx3Var.c = r3.W;
                                            nx3Var.d = i314;
                                            nx3Var.m = list4;
                                            nx3Var.f3762h = str2;
                                            nx3Var.n = r3.l;
                                            ox3 ox3Var10 = new ox3(nx3Var);
                                            dha dhaVarMo564track10 = gi3Var.mo564track(r3.c, i8);
                                            r3.X = dhaVarMo564track10;
                                            dhaVarMo564track10.b(ox3Var10);
                                            sparseArray.put(r3.c, r3);
                                            u96Var5 = u96Var5;
                                        } catch (ArrayIndexOutOfBoundsException unused5) {
                                            th = null;
                                        }
                                        break;
                                    case 8:
                                        byte[] bArr9 = new byte[4];
                                        System.arraycopy(r3.a(str6), 0, bArr9, 0, 4);
                                        listOf = ImmutableList.of(bArr9);
                                        str7 = MimeTypes.APPLICATION_DVBSUBS;
                                        iO = -1;
                                        i6 = -1;
                                        list5 = listOf;
                                        str2 = null;
                                        list4 = list5;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z17 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i315 = (z17 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map11 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i315;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var11 = new ox3(nx3Var);
                                        dha dhaVarMo564track11 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track11;
                                        dhaVarMo564track11.b(ox3Var11);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 10:
                                        ka0 ka0VarA = ka0.a(new hl7(r3.a(str6)));
                                        ArrayList arrayList3 = ka0VarA.a;
                                        r3.Y = ka0VarA.b;
                                        str3 = ka0VarA.f;
                                        str7 = "video/avc";
                                        list3 = arrayList3;
                                        str2 = str3;
                                        list2 = list3;
                                        list = list2;
                                        iO = -1;
                                        i6 = -1;
                                        list4 = list;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z18 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i316 = (z18 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map12 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i316;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var12 = new ox3(nx3Var);
                                        dha dhaVarMo564track12 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track12;
                                        dhaVarMo564track12.b(ox3Var12);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 11:
                                        listOf = ImmutableList.of(r3.a(str6));
                                        str7 = MimeTypes.APPLICATION_VOBSUB;
                                        iO = -1;
                                        i6 = -1;
                                        list5 = listOf;
                                        str2 = null;
                                        list4 = list5;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z19 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i317 = (z19 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map13 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i317;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var13 = new ox3(nx3Var);
                                        dha dhaVarMo564track13 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track13;
                                        dhaVarMo564track13.b(ox3Var13);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 12:
                                        str7 = MimeTypes.AUDIO_DTS_HD;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z110 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i318 = (z110 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map14 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i318;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var14 = new ox3(nx3Var);
                                        dha dhaVarMo564track14 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track14;
                                        dhaVarMo564track14.b(ox3Var14);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 13:
                                        i30 = i30;
                                        List listSingletonList2 = Collections.singletonList(r3.a(str6));
                                        byte[] bArr10 = r3.k;
                                        x xVarO = tv.O(new b31(bArr10, bArr10.length, 3, (byte) 0), false);
                                        r3.Q = xVarO.a;
                                        r3.O = xVarO.b;
                                        String str8 = xVarO.c;
                                        str7 = MimeTypes.AUDIO_AAC;
                                        list2 = listSingletonList2;
                                        str2 = str8;
                                        list = list2;
                                        iO = -1;
                                        i6 = -1;
                                        list4 = list;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z111 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i319 = (z111 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map15 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i319;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var15 = new ox3(nx3Var);
                                        dha dhaVarMo564track15 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track15;
                                        dhaVarMo564track15.b(ox3Var15);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 14:
                                        str7 = MimeTypes.AUDIO_AC3;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z112 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3110 = (z112 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map16 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3110;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var16 = new ox3(nx3Var);
                                        dha dhaVarMo564track16 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track16;
                                        dhaVarMo564track16.b(ox3Var16);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 15:
                                    case 21:
                                        str7 = MimeTypes.AUDIO_DTS;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z113 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111 = (z113 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map17 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3111;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var17 = new ox3(nx3Var);
                                        dha dhaVarMo564track17 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track17;
                                        dhaVarMo564track17.b(ox3Var17);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 16:
                                        str7 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z114 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3112 = (z114 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map18 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3112;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var18 = new ox3(nx3Var);
                                        dha dhaVarMo564track18 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track18;
                                        dhaVarMo564track18.b(ox3Var18);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 17:
                                        str7 = MimeTypes.VIDEO_VP8;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z115 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3113 = (z115 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map19 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3113;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var19 = new ox3(nx3Var);
                                        dha dhaVarMo564track19 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track19;
                                        dhaVarMo564track19.b(ox3Var19);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 18:
                                        str7 = MimeTypes.VIDEO_VP9;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z116 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3114 = (z116 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map110 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3114;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var110 = new ox3(nx3Var);
                                        dha dhaVarMo564track110 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track110;
                                        dhaVarMo564track110.b(ox3Var110);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 19:
                                        i30 = i30;
                                        u96Var5 = u96Var5;
                                        str7 = MimeTypes.APPLICATION_PGS;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z117 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3115 = (z117 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map111 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3115;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var111 = new ox3(nx3Var);
                                        dha dhaVarMo564track111 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track111;
                                        dhaVarMo564track111.b(ox3Var111);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 20:
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z118 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3116 = (z118 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map112 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3116;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var112 = new ox3(nx3Var);
                                        dha dhaVarMo564track112 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track112;
                                        dhaVarMo564track112.b(ox3Var112);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 22:
                                        i30 = i30;
                                        if (r3.P == 32) {
                                            u96Var5 = u96Var5;
                                            str7 = MimeTypes.AUDIO_RAW;
                                            iO = 4;
                                        } else {
                                            hw6.u0();
                                            u96Var5 = u96Var5;
                                            str7 = MimeTypes.AUDIO_UNKNOWN;
                                            iO = -1;
                                        }
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z119 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3117 = (z119 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map113 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3117;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var113 = new ox3(nx3Var);
                                        dha dhaVarMo564track113 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track113;
                                        dhaVarMo564track113.b(ox3Var113);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 23:
                                        i30 = i30;
                                        int i46 = r3.P;
                                        if (i46 == 8) {
                                            u96Var5 = u96Var5;
                                            str7 = MimeTypes.AUDIO_RAW;
                                            iO = 3;
                                        } else if (i46 == 16) {
                                            iO = 268435456;
                                            u96Var5 = u96Var5;
                                            str7 = MimeTypes.AUDIO_RAW;
                                        } else {
                                            hw6.u0();
                                            u96Var5 = u96Var5;
                                            str7 = MimeTypes.AUDIO_UNKNOWN;
                                            iO = -1;
                                        }
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1110 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3118 = (z1110 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map114 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i3118;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var114 = new ox3(nx3Var);
                                        dha dhaVarMo564track114 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track114;
                                        dhaVarMo564track114.b(ox3Var114);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 24:
                                        i30 = i30;
                                        iO = iya.o(r3.P);
                                        if (iO == 0) {
                                            hw6.u0();
                                            u96Var5 = u96Var5;
                                            str7 = MimeTypes.AUDIO_UNKNOWN;
                                            iO = -1;
                                            i6 = -1;
                                            str2 = null;
                                            list4 = null;
                                            bArr = r3.N;
                                            if (bArr != null) {
                                                str2 = q80VarB.a;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1111 = r3.V;
                                            if (r3.U) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3119 = (z1111 ? 1 : 0) | i7;
                                            nx3Var = new nx3();
                                            zG = qk6.g(str7);
                                            Map map115 = h0;
                                            if (zG) {
                                                nx3Var.x = r3.O;
                                                nx3Var.y = r3.Q;
                                                nx3Var.z = iO;
                                                i8 = 1;
                                            } else if (qk6.i(str7)) {
                                                if (r3.q == 0) {
                                                    i13 = r3.o;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = r3.m;
                                                    }
                                                    r3.o = i13;
                                                    i14 = r3.p;
                                                    if (i14 == -1) {
                                                        i14 = r3.n;
                                                    }
                                                    r3.p = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = r3.o;
                                                if (i10 != i9) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (r3.x) {
                                                    if (r3.D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                                } else {
                                                    qd1Var = null;
                                                }
                                                str4 = r3.a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (r3.r == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                nx3Var.p = r3.m;
                                                nx3Var.q = r3.n;
                                                nx3Var.t = f;
                                                nx3Var.s = i11;
                                                nx3Var.u = r3.v;
                                                nx3Var.v = r3.w;
                                                nx3Var.w = qd1Var;
                                                i8 = 2;
                                            } else {
                                                if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = r3.a;
                                            if (str5 != null) {
                                                nx3Var.b = r3.a;
                                            }
                                            nx3Var.a = Integer.toString(i30);
                                            nx3Var.k = str7;
                                            nx3Var.l = i6;
                                            nx3Var.c = r3.W;
                                            nx3Var.d = i3119;
                                            nx3Var.m = list4;
                                            nx3Var.f3762h = str2;
                                            nx3Var.n = r3.l;
                                            ox3 ox3Var115 = new ox3(nx3Var);
                                            dha dhaVarMo564track115 = gi3Var.mo564track(r3.c, i8);
                                            r3.X = dhaVarMo564track115;
                                            dhaVarMo564track115.b(ox3Var115);
                                            sparseArray.put(r3.c, r3);
                                            u96Var5 = u96Var5;
                                        }
                                        u96Var5 = u96Var5;
                                        str7 = MimeTypes.AUDIO_RAW;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1112 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31110 = (z1112 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map116 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31110;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var116 = new ox3(nx3Var);
                                        dha dhaVarMo564track116 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track116;
                                        dhaVarMo564track116.b(ox3Var116);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 25:
                                        listOf = ImmutableList.of(d0, r3.a(str6));
                                        str7 = MimeTypes.TEXT_SSA;
                                        iO = -1;
                                        i6 = -1;
                                        list5 = listOf;
                                        str2 = null;
                                        list4 = list5;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1113 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111 = (z1113 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map117 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31111;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var117 = new ox3(nx3Var);
                                        dha dhaVarMo564track117 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track117;
                                        dhaVarMo564track117.b(ox3Var117);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 26:
                                        ui4 ui4VarA = ui4.a(new hl7(r3.a(str6)));
                                        List list6 = ui4VarA.a;
                                        r3.Y = ui4VarA.b;
                                        str3 = ui4VarA.d;
                                        str7 = "video/hevc";
                                        list3 = list6;
                                        str2 = str3;
                                        list2 = list3;
                                        list = list2;
                                        iO = -1;
                                        i6 = -1;
                                        list4 = list;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1114 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31112 = (z1114 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map118 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31112;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var118 = new ox3(nx3Var);
                                        dha dhaVarMo564track118 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track118;
                                        dhaVarMo564track118.b(ox3Var118);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 27:
                                        i30 = i30;
                                        u96Var5 = u96Var5;
                                        str7 = MimeTypes.TEXT_VTT;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1115 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31113 = (z1115 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map119 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31113;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var119 = new ox3(nx3Var);
                                        dha dhaVarMo564track119 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track119;
                                        dhaVarMo564track119.b(ox3Var119);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 28:
                                        str7 = MimeTypes.APPLICATION_SUBRIP;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1116 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31114 = (z1116 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map1110 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31114;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var1110 = new ox3(nx3Var);
                                        dha dhaVarMo564track1110 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track1110;
                                        dhaVarMo564track1110.b(ox3Var1110);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 29:
                                        str7 = MimeTypes.VIDEO_MPEG2;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1117 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31115 = (z1117 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map1111 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31115;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var1111 = new ox3(nx3Var);
                                        dha dhaVarMo564track1111 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track1111;
                                        dhaVarMo564track1111.b(ox3Var1111);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 30:
                                        str7 = MimeTypes.AUDIO_E_AC3;
                                        u96Var5 = u96Var5;
                                        iO = -1;
                                        i6 = -1;
                                        str2 = null;
                                        list4 = null;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1118 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31116 = (z1118 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map1112 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31116;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var1112 = new ox3(nx3Var);
                                        dha dhaVarMo564track1112 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track1112;
                                        dhaVarMo564track1112.b(ox3Var1112);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 31:
                                        List listSingletonList3 = Collections.singletonList(r3.a(str6));
                                        str7 = MimeTypes.AUDIO_FLAC;
                                        listOf = listSingletonList3;
                                        iO = -1;
                                        i6 = -1;
                                        list5 = listOf;
                                        str2 = null;
                                        list4 = list5;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1119 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31117 = (z1119 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map1113 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31117;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var1113 = new ox3(nx3Var);
                                        dha dhaVarMo564track1113 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track1113;
                                        dhaVarMo564track1113.b(ox3Var1113);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    case 32:
                                        ArrayList arrayList4 = new ArrayList(3);
                                        arrayList4.add(r3.a(r3.b));
                                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                        arrayList4.add(byteBufferAllocate.order(byteOrder).putLong(r3.R).array());
                                        arrayList4.add(ByteBuffer.allocate(8).order(byteOrder).putLong(r3.S).array());
                                        str7 = MimeTypes.AUDIO_OPUS;
                                        i6 = 5760;
                                        arrayList = arrayList4;
                                        iO = -1;
                                        list5 = arrayList;
                                        str2 = null;
                                        list4 = list5;
                                        bArr = r3.N;
                                        if (bArr != null) {
                                            str2 = q80VarB.a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z11110 = r3.V;
                                        if (r3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31118 = (z11110 ? 1 : 0) | i7;
                                        nx3Var = new nx3();
                                        zG = qk6.g(str7);
                                        Map map1114 = h0;
                                        if (zG) {
                                            nx3Var.x = r3.O;
                                            nx3Var.y = r3.Q;
                                            nx3Var.z = iO;
                                            i8 = 1;
                                        } else if (qk6.i(str7)) {
                                            if (r3.q == 0) {
                                                i13 = r3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = r3.m;
                                                }
                                                r3.o = i13;
                                                i14 = r3.p;
                                                if (i14 == -1) {
                                                    i14 = r3.n;
                                                }
                                                r3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = r3.o;
                                            if (i10 != i9) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (r3.x) {
                                                if (r3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                qd1Var = new qd1(r3.y, r3.A, r3.z, bArr2);
                                            } else {
                                                qd1Var = null;
                                            }
                                            str4 = r3.a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            nx3Var.p = r3.m;
                                            nx3Var.q = r3.n;
                                            nx3Var.t = f;
                                            nx3Var.s = i11;
                                            nx3Var.u = r3.v;
                                            nx3Var.v = r3.w;
                                            nx3Var.w = qd1Var;
                                            i8 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = r3.a;
                                        if (str5 != null) {
                                            nx3Var.b = r3.a;
                                        }
                                        nx3Var.a = Integer.toString(i30);
                                        nx3Var.k = str7;
                                        nx3Var.l = i6;
                                        nx3Var.c = r3.W;
                                        nx3Var.d = i31118;
                                        nx3Var.m = list4;
                                        nx3Var.f3762h = str2;
                                        nx3Var.n = r3.l;
                                        ox3 ox3Var1114 = new ox3(nx3Var);
                                        dha dhaVarMo564track1114 = gi3Var.mo564track(r3.c, i8);
                                        r3.X = dhaVarMo564track1114;
                                        dhaVarMo564track1114.b(ox3Var1114);
                                        sparseArray.put(r3.c, r3);
                                        u96Var5 = u96Var5;
                                        break;
                                    default:
                                        throw ParserException.createForMalformedContainer("Unrecognized codec identifier.", null);
                                }
                            default:
                                u96Var5.u = null;
                                break;
                        }
                    } else {
                        if (i23 == 19899) {
                            int i47 = u96Var5.w;
                            if (i47 != -1) {
                                long j8 = u96Var5.x;
                                if (j8 != -1) {
                                    if (i47 == 475249515) {
                                        u96Var5.z = j8;
                                    }
                                }
                            }
                            throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
                        }
                        if (i23 == 25152) {
                            u96Var5.e(i23);
                            s96 s96Var3 = u96Var5.u;
                            if (s96Var3.f4103h) {
                                bha bhaVar = s96Var3.j;
                                if (bhaVar == null) {
                                    throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                                }
                                s96Var3.l = new DrmInitData(new DrmInitData.SchemeData(gw0.a, "video/webm", bhaVar.b));
                            }
                        } else if (i23 == 28032) {
                            u96Var5.e(i23);
                            s96 s96Var4 = u96Var5.u;
                            if (s96Var4.f4103h && s96Var4.f4104i != null) {
                                throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
                            }
                        } else if (i23 == 357149030) {
                            if (u96Var5.r == C.TIME_UNSET) {
                                u96Var5.r = 1000000L;
                            }
                            long j9 = u96Var5.s;
                            if (j9 != C.TIME_UNSET) {
                                u96Var5.t = u96Var5.j(j9);
                            }
                        } else if (i23 == 374648427) {
                            if (sparseArray.size() == 0) {
                                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
                            }
                            u96Var5.b0.endTracks();
                        } else if (i23 == 475249515) {
                            if (!u96Var5.v) {
                                gi3 gi3Var2 = u96Var5.b0;
                                g06 g06Var = u96Var5.C;
                                g06 g06Var2 = u96Var5.D;
                                if (u96Var5.q == -1 || u96Var5.t == C.TIME_UNSET || g06Var == null || (i15 = g06Var.b) == 0 || g06Var2 == null || g06Var2.b != i15) {
                                    oa0Var = new oa0(u96Var5.t);
                                } else {
                                    int[] iArrCopyOf = new int[i15];
                                    long[] jArrCopyOf = new long[i15];
                                    long[] jArrCopyOf2 = new long[i15];
                                    long[] jArrCopyOf3 = new long[i15];
                                    for (int i48 = 0; i48 < i15; i48++) {
                                        jArrCopyOf3[i48] = g06Var.c(i48);
                                        jArrCopyOf[i48] = g06Var2.c(i48) + u96Var5.q;
                                    }
                                    int i49 = 0;
                                    while (true) {
                                        i16 = i15 - 1;
                                        if (i49 >= i16) {
                                            break;
                                        }
                                        int i50 = i49 + 1;
                                        iArrCopyOf[i49] = (int) (jArrCopyOf[i50] - jArrCopyOf[i49]);
                                        jArrCopyOf2[i49] = jArrCopyOf3[i50] - jArrCopyOf3[i49];
                                        i49 = i50;
                                    }
                                    iArrCopyOf[i16] = (int) ((u96Var5.p + u96Var5.q) - jArrCopyOf[i16]);
                                    long j10 = u96Var5.t - jArrCopyOf3[i16];
                                    jArrCopyOf2[i16] = j10;
                                    if (j10 <= 0) {
                                        hw6.u0();
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16);
                                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i16);
                                    }
                                    oa0Var = new u61(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                                }
                                gi3Var2.h(oa0Var);
                                u96Var5.v = z5;
                            }
                            u96Var5.C = null;
                            u96Var5.D = null;
                        }
                    }
                    z4 = false;
                    ei3Var2 = ei3Var;
                    z2 = z4;
                }
                z6 = true;
            }
            if (z6) {
                long j11 = ((z72) ei3Var2).d;
                u96Var = this;
                if (u96Var.y) {
                    u96Var.A = j11;
                    sp3Var.b = u96Var.z;
                    u96Var.y = z2;
                    return 1;
                }
                z3 = true;
                if (u96Var.v) {
                    long j12 = u96Var.A;
                    if (j12 != -1) {
                        sp3Var.b = j12;
                        u96Var.A = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            } else {
                z3 = true;
                u96Var = this;
            }
            z5 = z3;
        }
        if (z6) {
            return 0;
        }
        int i51 = 0;
        while (true) {
            SparseArray sparseArray2 = u96Var.c;
            if (i51 >= sparseArray2.size()) {
                return -1;
            }
            s96 s96Var5 = (s96) sparseArray2.valueAt(i51);
            s96Var5.X.getClass();
            zka zkaVar = s96Var5.T;
            if (zkaVar != null) {
                zkaVar.b(s96Var5.X, s96Var5.j);
            }
            i51++;
        }
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.b0 = gi3Var;
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        m10 m10Var = new m10(16);
        hl7 hl7Var = (hl7) m10Var.c;
        z72 z72Var = (z72) ei3Var;
        long j = z72Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i2 = (int) j2;
        z72Var.peekFully(hl7Var.a, 0, 4, false);
        m10Var.b = 4;
        for (long jR = hl7Var.r(); jR != 440786851; jR = ((jR << 8) & (-256)) | ((long) (hl7Var.a[0] & 255))) {
            int i3 = m10Var.b + 1;
            m10Var.b = i3;
            if (i3 == i2) {
                return false;
            }
            z72Var.peekFully(hl7Var.a, 0, 1, false);
        }
        long jU = m10Var.u(z72Var);
        long j3 = m10Var.b;
        if (jU != Long.MIN_VALUE && (j == -1 || j3 + jU < j)) {
            while (true) {
                long j4 = m10Var.b;
                long j5 = j3 + jU;
                if (j4 < j5) {
                    if (m10Var.u(z72Var) == Long.MIN_VALUE) {
                        break;
                    }
                    long jU2 = m10Var.u(z72Var);
                    if (jU2 < 0 || jU2 > 2147483647L) {
                        break;
                    }
                    if (jU2 != 0) {
                        int i4 = (int) jU2;
                        z72Var.c(i4, false);
                        m10Var.b += i4;
                    }
                } else if (j4 == j5) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e(int i2) {
        if (this.u != null) {
            return;
        }
        throw ParserException.createForMalformedContainer("Element " + i2 + " must be in a TrackEntry", null);
    }

    public final void f(s96 s96Var, long j, int i2, int i3, int i4) {
        byte[] bArrG;
        int i5;
        int i6;
        zka zkaVar = s96Var.T;
        if (zkaVar != null) {
            zkaVar.d(s96Var.X, j, i2, i3, i4, s96Var.j);
        } else {
            if ("S_TEXT/UTF8".equals(s96Var.b) || "S_TEXT/ASS".equals(s96Var.b) || "S_TEXT/WEBVTT".equals(s96Var.b)) {
                if (this.K > 1) {
                    hw6.u0();
                } else {
                    long j2 = this.I;
                    if (j2 == C.TIME_UNSET) {
                        hw6.u0();
                    } else {
                        String str = s96Var.b;
                        hl7 hl7Var = this.k;
                        byte[] bArr = hl7Var.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                                bArrG = g(j2, 10000L, "%01d:%02d:%02d:%02d");
                                i5 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrG = g(j2, 1000L, "%02d:%02d:%02d.%03d");
                                i5 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrG = g(j2, 1000L, "%02d:%02d:%02d,%03d");
                                i5 = 19;
                                break;
                            default:
                                gx8.c();
                                return;
                        }
                        System.arraycopy(bArrG, 0, bArr, i5, bArrG.length);
                        for (int i7 = hl7Var.b; i7 < hl7Var.c; i7++) {
                            if (hl7Var.a[i7] == 0) {
                                hl7Var.z(i7);
                                break;
                            }
                        }
                        s96Var.X.d(hl7Var.c, hl7Var);
                        i6 = i3 + hl7Var.c;
                    }
                }
                i6 = i3;
            } else {
                i6 = i3;
            }
            if ((i2 & 268435456) != 0) {
                int i8 = this.K;
                hl7 hl7Var2 = this.n;
                if (i8 > 1) {
                    hl7Var2.x(0);
                } else {
                    int i9 = hl7Var2.c;
                    s96Var.X.d(i9, hl7Var2);
                    i6 += i9;
                }
            }
            s96Var.X.c(j, i2, i6, i4, s96Var.j);
        }
        this.F = true;
    }

    public final void h(ei3 ei3Var, int i2) {
        hl7 hl7Var = this.g;
        if (hl7Var.c >= i2) {
            return;
        }
        byte[] bArr = hl7Var.a;
        if (bArr.length < i2) {
            hl7Var.b(Math.max(bArr.length * 2, i2));
        }
        byte[] bArr2 = hl7Var.a;
        int i3 = hl7Var.c;
        ei3Var.readFully(bArr2, i3, i2 - i3);
        hl7Var.z(i2);
    }

    public final void i() {
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = 0;
        this.Z = (byte) 0;
        this.a0 = false;
        this.j.x(0);
    }

    public final long j(long j) throws ParserException {
        long j2 = this.r;
        if (j2 != C.TIME_UNSET) {
            return iya.D(j, j2, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    public final int k(ei3 ei3Var, s96 s96Var, int i2, boolean z) {
        char c;
        int iA;
        int iA2;
        boolean z2;
        int i3;
        if ("S_TEXT/UTF8".equals(s96Var.b)) {
            l(ei3Var, c0, i2);
            int i4 = this.T;
            i();
            return i4;
        }
        if ("S_TEXT/ASS".equals(s96Var.b)) {
            l(ei3Var, e0, i2);
            int i5 = this.T;
            i();
            return i5;
        }
        if ("S_TEXT/WEBVTT".equals(s96Var.b)) {
            l(ei3Var, f0, i2);
            int i6 = this.T;
            i();
            return i6;
        }
        dha dhaVar = s96Var.X;
        boolean z3 = this.V;
        hl7 hl7Var = this.j;
        char c2 = 2;
        if (z3) {
            c = 2;
        } else {
            boolean z4 = s96Var.f4103h;
            hl7 hl7Var2 = this.g;
            if (z4) {
                this.O &= -1073741825;
                if (!this.W) {
                    ei3Var.readFully(hl7Var2.a, 0, 1);
                    this.S++;
                    byte b = hl7Var2.a[0];
                    if ((b & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.Z = b;
                    this.W = true;
                }
                byte b2 = this.Z;
                if ((b2 & 1) != 1) {
                    c = 2;
                } else {
                    boolean z5 = (b2 & 2) == 2;
                    this.O |= 1073741824;
                    if (!this.a0) {
                        hl7 hl7Var3 = this.l;
                        ei3Var.readFully(hl7Var3.a, 0, 8);
                        this.S += 8;
                        this.a0 = true;
                        hl7Var2.a[0] = (byte) ((z5 ? 128 : 0) | 8);
                        hl7Var2.A(0);
                        dhaVar.d(1, hl7Var2);
                        this.T++;
                        hl7Var3.A(0);
                        dhaVar.d(8, hl7Var3);
                        this.T += 8;
                    }
                    if (z5) {
                        if (!this.X) {
                            ei3Var.readFully(hl7Var2.a, 0, 1);
                            this.S++;
                            hl7Var2.A(0);
                            this.Y = hl7Var2.q();
                            this.X = true;
                        }
                        int i7 = this.Y * 4;
                        hl7Var2.x(i7);
                        ei3Var.readFully(hl7Var2.a, 0, i7);
                        this.S += i7;
                        short s = (short) ((this.Y / 2) + 1);
                        int i8 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.o;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.o = ByteBuffer.allocate(i8);
                        }
                        this.o.position(0);
                        this.o.putShort(s);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            i3 = this.Y;
                            if (i9 >= i3) {
                                break;
                            }
                            int iT = hl7Var2.t();
                            int i11 = i9 % 2;
                            char c3 = c2;
                            ByteBuffer byteBuffer2 = this.o;
                            if (i11 == 0) {
                                byteBuffer2.putShort((short) (iT - i10));
                            } else {
                                byteBuffer2.putInt(iT - i10);
                            }
                            i9++;
                            i10 = iT;
                            c2 = c3;
                        }
                        c = c2;
                        int i12 = (i2 - this.S) - i10;
                        int i13 = i3 % 2;
                        ByteBuffer byteBuffer3 = this.o;
                        if (i13 == 1) {
                            byteBuffer3.putInt(i12);
                        } else {
                            byteBuffer3.putShort((short) i12);
                            this.o.putInt(0);
                        }
                        byte[] bArrArray = this.o.array();
                        hl7 hl7Var4 = this.m;
                        hl7Var4.y(bArrArray, i8);
                        dhaVar.d(i8, hl7Var4);
                        this.T += i8;
                    } else {
                        c = 2;
                    }
                }
            } else {
                c = 2;
                byte[] bArr = s96Var.f4104i;
                if (bArr != null) {
                    hl7Var.y(bArr, bArr.length);
                }
            }
            if ("A_OPUS".equals(s96Var.b)) {
                z2 = z;
            } else {
                z2 = s96Var.f > 0;
            }
            if (z2) {
                this.O |= 268435456;
                this.n.x(0);
                int i14 = (hl7Var.c + i2) - this.S;
                hl7Var2.x(4);
                byte[] bArr2 = hl7Var2.a;
                bArr2[0] = (byte) ((i14 >> 24) & 255);
                bArr2[1] = (byte) ((i14 >> 16) & 255);
                bArr2[c] = (byte) ((i14 >> 8) & 255);
                bArr2[3] = (byte) (i14 & 255);
                dhaVar.d(4, hl7Var2);
                this.T += 4;
            }
            this.V = true;
        }
        int i15 = i2 + hl7Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(s96Var.b) && !"V_MPEGH/ISO/HEVC".equals(s96Var.b)) {
            if (s96Var.T != null) {
                jna.h(hl7Var.c == 0);
                s96Var.T.f(ei3Var);
            }
            while (true) {
                int i16 = this.S;
                if (i16 >= i15) {
                    break;
                }
                int i17 = i15 - i16;
                int iA3 = hl7Var.a();
                if (iA3 > 0) {
                    iA2 = Math.min(i17, iA3);
                    dhaVar.d(iA2, hl7Var);
                } else {
                    iA2 = dhaVar.a(ei3Var, i17, false);
                }
                this.S += iA2;
                this.T += iA2;
            }
        } else {
            hl7 hl7Var5 = this.f;
            byte[] bArr3 = hl7Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[c] = 0;
            int i18 = s96Var.Y;
            int i19 = 4 - i18;
            while (this.S < i15) {
                int i20 = this.U;
                if (i20 == 0) {
                    int iMin = Math.min(i18, hl7Var.a());
                    ei3Var.readFully(bArr3, i19 + iMin, i18 - iMin);
                    if (iMin > 0) {
                        hl7Var.c(bArr3, i19, iMin);
                    }
                    this.S += i18;
                    hl7Var5.A(0);
                    this.U = hl7Var5.t();
                    hl7 hl7Var6 = this.e;
                    hl7Var6.A(0);
                    dhaVar.d(4, hl7Var6);
                    this.T += 4;
                } else {
                    int iA4 = hl7Var.a();
                    if (iA4 > 0) {
                        iA = Math.min(i20, iA4);
                        dhaVar.d(iA, hl7Var);
                    } else {
                        iA = dhaVar.a(ei3Var, i20, false);
                    }
                    this.S += iA;
                    this.T += iA;
                    this.U -= iA;
                }
            }
        }
        if ("A_VORBIS".equals(s96Var.b)) {
            hl7 hl7Var7 = this.f4271h;
            hl7Var7.A(0);
            dhaVar.d(4, hl7Var7);
            this.T += 4;
        }
        int i21 = this.T;
        i();
        return i21;
    }

    public final void l(ei3 ei3Var, byte[] bArr, int i2) {
        int length = bArr.length + i2;
        hl7 hl7Var = this.k;
        byte[] bArr2 = hl7Var.a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i2);
            hl7Var.getClass();
            hl7Var.y(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        ei3Var.readFully(hl7Var.a, bArr.length, i2);
        hl7Var.A(0);
        hl7Var.z(length);
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        this.B = C.TIME_UNSET;
        this.G = 0;
        r72 r72Var = this.a;
        r72Var.c = 0;
        r72Var.b.clear();
        oza ozaVar = (oza) r72Var.f;
        ozaVar.b = 0;
        ozaVar.c = 0;
        oza ozaVar2 = this.b;
        ozaVar2.b = 0;
        ozaVar2.c = 0;
        i();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i2 >= sparseArray.size()) {
                return;
            }
            zka zkaVar = ((s96) sparseArray.valueAt(i2)).T;
            if (zkaVar != null) {
                zkaVar.b = false;
                zkaVar.c = 0;
            }
            i2++;
        }
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
