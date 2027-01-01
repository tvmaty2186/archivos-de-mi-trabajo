package defpackage;

import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v21 extends i31 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4339i;
    public final int j;
    public final int k;
    public List o;
    public List p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public byte u;
    public byte v;
    public boolean x;
    public long y;
    public static final int[] z = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 120, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 231, 247, 209, 241, 9632};
    public static final int[] D = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 234, 238, 244, 251};
    public static final int[] E = {193, 201, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, 218, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};
    public static final int[] F = {195, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 205, 204, 236, 210, 242, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 92, 94, 95, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 126, 196, 228, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gl7 f4338h = new gl7();
    public final ArrayList m = new ArrayList();
    public t21 n = new t21(0, 4);
    public int w = 0;
    public final long l = 16000000;

    public v21(String str, int i2) {
        this.f4339i = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i2 == 1) {
            this.k = 0;
            this.j = 0;
        } else if (i2 == 2) {
            this.k = 1;
            this.j = 0;
        } else if (i2 == 3) {
            this.k = 0;
            this.j = 1;
        } else if (i2 != 4) {
            te6.J0("Invalid channel. Defaulting to CC1.");
            this.k = 0;
            this.j = 0;
        } else {
            this.k = 1;
            this.j = 1;
        }
        i(0);
        h();
        this.x = true;
        this.y = C.TIME_UNSET;
    }

    @Override // defpackage.i31
    public final k31 c() {
        List list = this.o;
        this.p = list;
        list.getClass();
        return new k31(list);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x019a  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:134:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01da  */
    /* JADX WARN: Code duplicated, block: B:143:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:148:0x0207 A[LOOP:1: B:146:0x0201->B:148:0x0207, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x020b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:153:0x0218  */
    /* JADX WARN: Code duplicated, block: B:154:0x021f  */
    /* JADX WARN: Code duplicated, block: B:155:0x022a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0235  */
    /* JADX WARN: Code duplicated, block: B:157:0x0240  */
    /* JADX WARN: Code duplicated, block: B:158:0x0245  */
    /* JADX WARN: Code duplicated, block: B:159:0x024a  */
    /* JADX WARN: Code duplicated, block: B:161:0x025b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:93:0x012e  */
    @Override // defpackage.i31
    public final void d(e31 e31Var) {
        boolean z2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = e31Var.e;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        gl7 gl7Var = this.f4338h;
        gl7Var.D(bArrArray, iLimit);
        boolean z3 = false;
        while (true) {
            int iA = gl7Var.a();
            int i6 = this.f4339i;
            if (iA < i6) {
                break;
            }
            int iT = i6 == 2 ? -4 : gl7Var.t();
            int iT2 = gl7Var.t();
            int iT3 = gl7Var.t();
            if ((iT & 2) == 0 && (iT & 1) == this.j) {
                byte b = (byte) (iT2 & 127);
                byte b2 = (byte) (iT3 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z4 = this.s;
                    if ((iT & 4) == 4) {
                        boolean[] zArr = G;
                        if (zArr[iT2] && zArr[iT3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.s = z2;
                    if (!z2 || (b & 240) != 16) {
                        this.t = false;
                        if (!z2) {
                            if (1 > b && b <= 15) {
                                this.x = false;
                            } else if ((b & 246) == 20) {
                                if (b2 == 32 && b2 != 47) {
                                    switch (b2) {
                                        default:
                                            switch (b2) {
                                                case 42:
                                                case 43:
                                                    this.x = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.x = true;
                                            break;
                                    }
                                } else {
                                    this.x = true;
                                }
                            }
                            if (this.x) {
                                i2 = b & 224;
                                if (i2 == 0) {
                                    this.w = (b >> 3) & 1;
                                }
                                if (this.w != this.k) {
                                    if (i2 == 0) {
                                        i3 = b & 247;
                                        if (i3 == 17 || (b2 & 240) != 48) {
                                            i4 = b & 246;
                                            if (i4 != 18 && (b2 & 224) == 32) {
                                                this.n.b();
                                                this.n.a((char) ((b & 1) == 0 ? E[b2 & 31] : F[b2 & 31]));
                                            } else if (i3 != 17 && (b2 & 240) == 32) {
                                                this.n.a(' ');
                                                boolean z5 = (b2 & 1) == 1;
                                                t21 t21Var = this.n;
                                                t21Var.a.add(new r21((b2 >> 1) & 7, z5, t21Var.c.length()));
                                            } else if ((b & 240) != 16 && (b2 & 192) == 64) {
                                                int i7 = z[b & 7];
                                                if ((b2 & 32) != 0) {
                                                    i7++;
                                                }
                                                t21 t21Var2 = this.n;
                                                if (i7 != t21Var2.d) {
                                                    if (this.q != 1 && !t21Var2.e()) {
                                                        t21 t21Var3 = new t21(this.q, this.r);
                                                        this.n = t21Var3;
                                                        this.m.add(t21Var3);
                                                    }
                                                    this.n.d = i7;
                                                }
                                                boolean z6 = (b2 & 16) == 16;
                                                boolean z7 = (b2 & 1) == 1;
                                                int i8 = (b2 >> 1) & 7;
                                                t21 t21Var4 = this.n;
                                                t21Var4.a.add(new r21(z6 ? 8 : i8, z7, t21Var4.c.length()));
                                                if (z6) {
                                                    this.n.e = A[i8];
                                                }
                                            } else if (i3 != 23 && b2 >= 33 && b2 <= 35) {
                                                this.n.f = b2 - 32;
                                            } else if (i4 == 20 && (b2 & 240) == 32) {
                                                if (b2 == 32) {
                                                    i(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            i(1);
                                                            this.r = 2;
                                                            this.n.f4163h = 2;
                                                            break;
                                                        case 38:
                                                            i(1);
                                                            this.r = 3;
                                                            this.n.f4163h = 3;
                                                            break;
                                                        case 39:
                                                            i(1);
                                                            this.r = 4;
                                                            this.n.f4163h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.q;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.o = Collections.EMPTY_LIST;
                                                                            if (i5 != 1 || i5 == 3) {
                                                                                h();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1 && !this.n.e()) {
                                                                                t21 t21Var5 = this.n;
                                                                                arrayList = t21Var5.b;
                                                                                arrayList.add(t21Var5.d());
                                                                                t21Var5.c.setLength(0);
                                                                                t21Var5.a.clear();
                                                                                iMin = Math.min(t21Var5.f4163h, t21Var5.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            h();
                                                                            break;
                                                                        case 47:
                                                                            this.o = g();
                                                                            h();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    i(3);
                                                }
                                            }
                                        } else {
                                            this.n.a((char) D[b2 & 15]);
                                        }
                                    } else {
                                        t21 t21Var6 = this.n;
                                        iArr = C;
                                        t21Var6.a((char) iArr[(b & 127) - 32]);
                                        if ((b2 & 224) != 0) {
                                            this.n.a((char) iArr[(b2 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            h();
                            z3 = true;
                        }
                    } else if (this.t && this.u == b && this.v == b2) {
                        this.t = false;
                    } else {
                        this.t = true;
                        this.u = b;
                        this.v = b2;
                        if (!z2) {
                            if (1 > b) {
                                if ((b & 246) == 20) {
                                    if (b2 == 32) {
                                        this.x = true;
                                    } else {
                                        this.x = true;
                                    }
                                }
                            } else if ((b & 246) == 20) {
                                if (b2 == 32) {
                                    this.x = true;
                                } else {
                                    this.x = true;
                                }
                            }
                            if (this.x) {
                                i2 = b & 224;
                                if (i2 == 0) {
                                    this.w = (b >> 3) & 1;
                                }
                                if (this.w != this.k) {
                                    if (i2 == 0) {
                                        i3 = b & 247;
                                        if (i3 == 17) {
                                            i4 = b & 246;
                                            if (i4 != 18) {
                                                if (i3 != 17) {
                                                    if ((b & 240) != 16) {
                                                        if (i3 != 23) {
                                                            if (i4 == 20) {
                                                                if (b2 == 32) {
                                                                    i(2);
                                                                } else if (b2 != 41) {
                                                                    switch (b2) {
                                                                        case 37:
                                                                            i(1);
                                                                            this.r = 2;
                                                                            this.n.f4163h = 2;
                                                                            break;
                                                                        case 38:
                                                                            i(1);
                                                                            this.r = 3;
                                                                            this.n.f4163h = 3;
                                                                            break;
                                                                        case 39:
                                                                            i(1);
                                                                            this.r = 4;
                                                                            this.n.f4163h = 4;
                                                                            break;
                                                                        default:
                                                                            i5 = this.q;
                                                                            if (i5 != 0) {
                                                                                if (b2 != 33) {
                                                                                    switch (b2) {
                                                                                        case 44:
                                                                                            this.o = Collections.EMPTY_LIST;
                                                                                            if (i5 != 1) {
                                                                                                h();
                                                                                            } else {
                                                                                                h();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i5 == 1) {
                                                                                                t21 t21Var7 = this.n;
                                                                                                arrayList = t21Var7.b;
                                                                                                arrayList.add(t21Var7.d());
                                                                                                t21Var7.c.setLength(0);
                                                                                                t21Var7.a.clear();
                                                                                                iMin = Math.min(t21Var7.f4163h, t21Var7.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            h();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.o = g();
                                                                                            h();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    i(3);
                                                                }
                                                            }
                                                        } else if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                i(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        i(1);
                                                                        this.r = 2;
                                                                        this.n.f4163h = 2;
                                                                        break;
                                                                    case 38:
                                                                        i(1);
                                                                        this.r = 3;
                                                                        this.n.f4163h = 3;
                                                                        break;
                                                                    case 39:
                                                                        i(1);
                                                                        this.r = 4;
                                                                        this.n.f4163h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.q;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            h();
                                                                                        } else {
                                                                                            h();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            t21 t21Var8 = this.n;
                                                                                            arrayList = t21Var8.b;
                                                                                            arrayList.add(t21Var8.d());
                                                                                            t21Var8.c.setLength(0);
                                                                                            t21Var8.a.clear();
                                                                                            iMin = Math.min(t21Var8.f4163h, t21Var8.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        h();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = g();
                                                                                        h();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                i(3);
                                                            }
                                                        }
                                                    } else if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                i(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        i(1);
                                                                        this.r = 2;
                                                                        this.n.f4163h = 2;
                                                                        break;
                                                                    case 38:
                                                                        i(1);
                                                                        this.r = 3;
                                                                        this.n.f4163h = 3;
                                                                        break;
                                                                    case 39:
                                                                        i(1);
                                                                        this.r = 4;
                                                                        this.n.f4163h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.q;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            h();
                                                                                        } else {
                                                                                            h();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            t21 t21Var9 = this.n;
                                                                                            arrayList = t21Var9.b;
                                                                                            arrayList.add(t21Var9.d());
                                                                                            t21Var9.c.setLength(0);
                                                                                            t21Var9.a.clear();
                                                                                            iMin = Math.min(t21Var9.f4163h, t21Var9.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        h();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = g();
                                                                                        h();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                i(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var10 = this.n;
                                                                                        arrayList = t21Var10.b;
                                                                                        arrayList.add(t21Var10.d());
                                                                                        t21Var10.c.setLength(0);
                                                                                        t21Var10.a.clear();
                                                                                        iMin = Math.min(t21Var10.f4163h, t21Var10.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                i(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        i(1);
                                                                        this.r = 2;
                                                                        this.n.f4163h = 2;
                                                                        break;
                                                                    case 38:
                                                                        i(1);
                                                                        this.r = 3;
                                                                        this.n.f4163h = 3;
                                                                        break;
                                                                    case 39:
                                                                        i(1);
                                                                        this.r = 4;
                                                                        this.n.f4163h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.q;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            h();
                                                                                        } else {
                                                                                            h();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            t21 t21Var11 = this.n;
                                                                                            arrayList = t21Var11.b;
                                                                                            arrayList.add(t21Var11.d());
                                                                                            t21Var11.c.setLength(0);
                                                                                            t21Var11.a.clear();
                                                                                            iMin = Math.min(t21Var11.f4163h, t21Var11.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        h();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = g();
                                                                                        h();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                i(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var12 = this.n;
                                                                                        arrayList = t21Var12.b;
                                                                                        arrayList.add(t21Var12.d());
                                                                                        t21Var12.c.setLength(0);
                                                                                        t21Var12.a.clear();
                                                                                        iMin = Math.min(t21Var12.f4163h, t21Var12.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var13 = this.n;
                                                                                        arrayList = t21Var13.b;
                                                                                        arrayList.add(t21Var13.d());
                                                                                        t21Var13.c.setLength(0);
                                                                                        t21Var13.a.clear();
                                                                                        iMin = Math.min(t21Var13.f4163h, t21Var13.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        i(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                i(1);
                                                                this.r = 2;
                                                                this.n.f4163h = 2;
                                                                break;
                                                            case 38:
                                                                i(1);
                                                                this.r = 3;
                                                                this.n.f4163h = 3;
                                                                break;
                                                            case 39:
                                                                i(1);
                                                                this.r = 4;
                                                                this.n.f4163h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.q;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    h();
                                                                                } else {
                                                                                    h();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    t21 t21Var14 = this.n;
                                                                                    arrayList = t21Var14.b;
                                                                                    arrayList.add(t21Var14.d());
                                                                                    t21Var14.c.setLength(0);
                                                                                    t21Var14.a.clear();
                                                                                    iMin = Math.min(t21Var14.f4163h, t21Var14.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                h();
                                                                                break;
                                                                            case 47:
                                                                                this.o = g();
                                                                                h();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i(3);
                                                    }
                                                }
                                            } else if (i3 != 17) {
                                                if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                i(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        i(1);
                                                                        this.r = 2;
                                                                        this.n.f4163h = 2;
                                                                        break;
                                                                    case 38:
                                                                        i(1);
                                                                        this.r = 3;
                                                                        this.n.f4163h = 3;
                                                                        break;
                                                                    case 39:
                                                                        i(1);
                                                                        this.r = 4;
                                                                        this.n.f4163h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.q;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            h();
                                                                                        } else {
                                                                                            h();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            t21 t21Var15 = this.n;
                                                                                            arrayList = t21Var15.b;
                                                                                            arrayList.add(t21Var15.d());
                                                                                            t21Var15.c.setLength(0);
                                                                                            t21Var15.a.clear();
                                                                                            iMin = Math.min(t21Var15.f4163h, t21Var15.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        h();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = g();
                                                                                        h();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                i(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var16 = this.n;
                                                                                        arrayList = t21Var16.b;
                                                                                        arrayList.add(t21Var16.d());
                                                                                        t21Var16.c.setLength(0);
                                                                                        t21Var16.a.clear();
                                                                                        iMin = Math.min(t21Var16.f4163h, t21Var16.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var17 = this.n;
                                                                                        arrayList = t21Var17.b;
                                                                                        arrayList.add(t21Var17.d());
                                                                                        t21Var17.c.setLength(0);
                                                                                        t21Var17.a.clear();
                                                                                        iMin = Math.min(t21Var17.f4163h, t21Var17.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        i(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                i(1);
                                                                this.r = 2;
                                                                this.n.f4163h = 2;
                                                                break;
                                                            case 38:
                                                                i(1);
                                                                this.r = 3;
                                                                this.n.f4163h = 3;
                                                                break;
                                                            case 39:
                                                                i(1);
                                                                this.r = 4;
                                                                this.n.f4163h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.q;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    h();
                                                                                } else {
                                                                                    h();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    t21 t21Var18 = this.n;
                                                                                    arrayList = t21Var18.b;
                                                                                    arrayList.add(t21Var18.d());
                                                                                    t21Var18.c.setLength(0);
                                                                                    t21Var18.a.clear();
                                                                                    iMin = Math.min(t21Var18.f4163h, t21Var18.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                h();
                                                                                break;
                                                                            case 47:
                                                                                this.o = g();
                                                                                h();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i(3);
                                                    }
                                                }
                                            } else if ((b & 240) != 16) {
                                                if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var19 = this.n;
                                                                                        arrayList = t21Var19.b;
                                                                                        arrayList.add(t21Var19.d());
                                                                                        t21Var19.c.setLength(0);
                                                                                        t21Var19.a.clear();
                                                                                        iMin = Math.min(t21Var19.f4163h, t21Var19.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        i(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                i(1);
                                                                this.r = 2;
                                                                this.n.f4163h = 2;
                                                                break;
                                                            case 38:
                                                                i(1);
                                                                this.r = 3;
                                                                this.n.f4163h = 3;
                                                                break;
                                                            case 39:
                                                                i(1);
                                                                this.r = 4;
                                                                this.n.f4163h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.q;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    h();
                                                                                } else {
                                                                                    h();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    t21 t21Var110 = this.n;
                                                                                    arrayList = t21Var110.b;
                                                                                    arrayList.add(t21Var110.d());
                                                                                    t21Var110.c.setLength(0);
                                                                                    t21Var110.a.clear();
                                                                                    iMin = Math.min(t21Var110.f4163h, t21Var110.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                h();
                                                                                break;
                                                                            case 47:
                                                                                this.o = g();
                                                                                h();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i(3);
                                                    }
                                                }
                                            } else if (i3 != 23) {
                                                if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        i(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                i(1);
                                                                this.r = 2;
                                                                this.n.f4163h = 2;
                                                                break;
                                                            case 38:
                                                                i(1);
                                                                this.r = 3;
                                                                this.n.f4163h = 3;
                                                                break;
                                                            case 39:
                                                                i(1);
                                                                this.r = 4;
                                                                this.n.f4163h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.q;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    h();
                                                                                } else {
                                                                                    h();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    t21 t21Var111 = this.n;
                                                                                    arrayList = t21Var111.b;
                                                                                    arrayList.add(t21Var111.d());
                                                                                    t21Var111.c.setLength(0);
                                                                                    t21Var111.a.clear();
                                                                                    iMin = Math.min(t21Var111.f4163h, t21Var111.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                h();
                                                                                break;
                                                                            case 47:
                                                                                this.o = g();
                                                                                h();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i(3);
                                                    }
                                                }
                                            } else if (i4 == 20) {
                                                if (b2 == 32) {
                                                    i(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            i(1);
                                                            this.r = 2;
                                                            this.n.f4163h = 2;
                                                            break;
                                                        case 38:
                                                            i(1);
                                                            this.r = 3;
                                                            this.n.f4163h = 3;
                                                            break;
                                                        case 39:
                                                            i(1);
                                                            this.r = 4;
                                                            this.n.f4163h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.q;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.o = Collections.EMPTY_LIST;
                                                                            if (i5 != 1) {
                                                                                h();
                                                                            } else {
                                                                                h();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1) {
                                                                                t21 t21Var112 = this.n;
                                                                                arrayList = t21Var112.b;
                                                                                arrayList.add(t21Var112.d());
                                                                                t21Var112.c.setLength(0);
                                                                                t21Var112.a.clear();
                                                                                iMin = Math.min(t21Var112.f4163h, t21Var112.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            h();
                                                                            break;
                                                                        case 47:
                                                                            this.o = g();
                                                                            h();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    i(3);
                                                }
                                            }
                                        } else {
                                            i4 = b & 246;
                                            if (i4 != 18) {
                                                if (i3 != 17) {
                                                    if ((b & 240) != 16) {
                                                        if (i3 != 23) {
                                                            if (i4 == 20) {
                                                                if (b2 == 32) {
                                                                    i(2);
                                                                } else if (b2 != 41) {
                                                                    switch (b2) {
                                                                        case 37:
                                                                            i(1);
                                                                            this.r = 2;
                                                                            this.n.f4163h = 2;
                                                                            break;
                                                                        case 38:
                                                                            i(1);
                                                                            this.r = 3;
                                                                            this.n.f4163h = 3;
                                                                            break;
                                                                        case 39:
                                                                            i(1);
                                                                            this.r = 4;
                                                                            this.n.f4163h = 4;
                                                                            break;
                                                                        default:
                                                                            i5 = this.q;
                                                                            if (i5 != 0) {
                                                                                if (b2 != 33) {
                                                                                    switch (b2) {
                                                                                        case 44:
                                                                                            this.o = Collections.EMPTY_LIST;
                                                                                            if (i5 != 1) {
                                                                                                h();
                                                                                            } else {
                                                                                                h();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i5 == 1) {
                                                                                                t21 t21Var113 = this.n;
                                                                                                arrayList = t21Var113.b;
                                                                                                arrayList.add(t21Var113.d());
                                                                                                t21Var113.c.setLength(0);
                                                                                                t21Var113.a.clear();
                                                                                                iMin = Math.min(t21Var113.f4163h, t21Var113.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            h();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.o = g();
                                                                                            h();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    i(3);
                                                                }
                                                            }
                                                        } else if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                i(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        i(1);
                                                                        this.r = 2;
                                                                        this.n.f4163h = 2;
                                                                        break;
                                                                    case 38:
                                                                        i(1);
                                                                        this.r = 3;
                                                                        this.n.f4163h = 3;
                                                                        break;
                                                                    case 39:
                                                                        i(1);
                                                                        this.r = 4;
                                                                        this.n.f4163h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.q;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            h();
                                                                                        } else {
                                                                                            h();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            t21 t21Var114 = this.n;
                                                                                            arrayList = t21Var114.b;
                                                                                            arrayList.add(t21Var114.d());
                                                                                            t21Var114.c.setLength(0);
                                                                                            t21Var114.a.clear();
                                                                                            iMin = Math.min(t21Var114.f4163h, t21Var114.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        h();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = g();
                                                                                        h();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                i(3);
                                                            }
                                                        }
                                                    } else if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                i(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        i(1);
                                                                        this.r = 2;
                                                                        this.n.f4163h = 2;
                                                                        break;
                                                                    case 38:
                                                                        i(1);
                                                                        this.r = 3;
                                                                        this.n.f4163h = 3;
                                                                        break;
                                                                    case 39:
                                                                        i(1);
                                                                        this.r = 4;
                                                                        this.n.f4163h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.q;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            h();
                                                                                        } else {
                                                                                            h();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            t21 t21Var115 = this.n;
                                                                                            arrayList = t21Var115.b;
                                                                                            arrayList.add(t21Var115.d());
                                                                                            t21Var115.c.setLength(0);
                                                                                            t21Var115.a.clear();
                                                                                            iMin = Math.min(t21Var115.f4163h, t21Var115.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        h();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = g();
                                                                                        h();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                i(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var116 = this.n;
                                                                                        arrayList = t21Var116.b;
                                                                                        arrayList.add(t21Var116.d());
                                                                                        t21Var116.c.setLength(0);
                                                                                        t21Var116.a.clear();
                                                                                        iMin = Math.min(t21Var116.f4163h, t21Var116.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                i(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        i(1);
                                                                        this.r = 2;
                                                                        this.n.f4163h = 2;
                                                                        break;
                                                                    case 38:
                                                                        i(1);
                                                                        this.r = 3;
                                                                        this.n.f4163h = 3;
                                                                        break;
                                                                    case 39:
                                                                        i(1);
                                                                        this.r = 4;
                                                                        this.n.f4163h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.q;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            h();
                                                                                        } else {
                                                                                            h();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            t21 t21Var117 = this.n;
                                                                                            arrayList = t21Var117.b;
                                                                                            arrayList.add(t21Var117.d());
                                                                                            t21Var117.c.setLength(0);
                                                                                            t21Var117.a.clear();
                                                                                            iMin = Math.min(t21Var117.f4163h, t21Var117.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        h();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = g();
                                                                                        h();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                i(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var118 = this.n;
                                                                                        arrayList = t21Var118.b;
                                                                                        arrayList.add(t21Var118.d());
                                                                                        t21Var118.c.setLength(0);
                                                                                        t21Var118.a.clear();
                                                                                        iMin = Math.min(t21Var118.f4163h, t21Var118.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var119 = this.n;
                                                                                        arrayList = t21Var119.b;
                                                                                        arrayList.add(t21Var119.d());
                                                                                        t21Var119.c.setLength(0);
                                                                                        t21Var119.a.clear();
                                                                                        iMin = Math.min(t21Var119.f4163h, t21Var119.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        i(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                i(1);
                                                                this.r = 2;
                                                                this.n.f4163h = 2;
                                                                break;
                                                            case 38:
                                                                i(1);
                                                                this.r = 3;
                                                                this.n.f4163h = 3;
                                                                break;
                                                            case 39:
                                                                i(1);
                                                                this.r = 4;
                                                                this.n.f4163h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.q;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    h();
                                                                                } else {
                                                                                    h();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    t21 t21Var1110 = this.n;
                                                                                    arrayList = t21Var1110.b;
                                                                                    arrayList.add(t21Var1110.d());
                                                                                    t21Var1110.c.setLength(0);
                                                                                    t21Var1110.a.clear();
                                                                                    iMin = Math.min(t21Var1110.f4163h, t21Var1110.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                h();
                                                                                break;
                                                                            case 47:
                                                                                this.o = g();
                                                                                h();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i(3);
                                                    }
                                                }
                                            } else if (i3 != 17) {
                                                if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                i(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        i(1);
                                                                        this.r = 2;
                                                                        this.n.f4163h = 2;
                                                                        break;
                                                                    case 38:
                                                                        i(1);
                                                                        this.r = 3;
                                                                        this.n.f4163h = 3;
                                                                        break;
                                                                    case 39:
                                                                        i(1);
                                                                        this.r = 4;
                                                                        this.n.f4163h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.q;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            h();
                                                                                        } else {
                                                                                            h();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            t21 t21Var1111 = this.n;
                                                                                            arrayList = t21Var1111.b;
                                                                                            arrayList.add(t21Var1111.d());
                                                                                            t21Var1111.c.setLength(0);
                                                                                            t21Var1111.a.clear();
                                                                                            iMin = Math.min(t21Var1111.f4163h, t21Var1111.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        h();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = g();
                                                                                        h();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                i(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var1112 = this.n;
                                                                                        arrayList = t21Var1112.b;
                                                                                        arrayList.add(t21Var1112.d());
                                                                                        t21Var1112.c.setLength(0);
                                                                                        t21Var1112.a.clear();
                                                                                        iMin = Math.min(t21Var1112.f4163h, t21Var1112.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var1113 = this.n;
                                                                                        arrayList = t21Var1113.b;
                                                                                        arrayList.add(t21Var1113.d());
                                                                                        t21Var1113.c.setLength(0);
                                                                                        t21Var1113.a.clear();
                                                                                        iMin = Math.min(t21Var1113.f4163h, t21Var1113.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        i(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                i(1);
                                                                this.r = 2;
                                                                this.n.f4163h = 2;
                                                                break;
                                                            case 38:
                                                                i(1);
                                                                this.r = 3;
                                                                this.n.f4163h = 3;
                                                                break;
                                                            case 39:
                                                                i(1);
                                                                this.r = 4;
                                                                this.n.f4163h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.q;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    h();
                                                                                } else {
                                                                                    h();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    t21 t21Var1114 = this.n;
                                                                                    arrayList = t21Var1114.b;
                                                                                    arrayList.add(t21Var1114.d());
                                                                                    t21Var1114.c.setLength(0);
                                                                                    t21Var1114.a.clear();
                                                                                    iMin = Math.min(t21Var1114.f4163h, t21Var1114.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                h();
                                                                                break;
                                                                            case 47:
                                                                                this.o = g();
                                                                                h();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i(3);
                                                    }
                                                }
                                            } else if ((b & 240) != 16) {
                                                if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            i(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    i(1);
                                                                    this.r = 2;
                                                                    this.n.f4163h = 2;
                                                                    break;
                                                                case 38:
                                                                    i(1);
                                                                    this.r = 3;
                                                                    this.n.f4163h = 3;
                                                                    break;
                                                                case 39:
                                                                    i(1);
                                                                    this.r = 4;
                                                                    this.n.f4163h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.q;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        h();
                                                                                    } else {
                                                                                        h();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        t21 t21Var1115 = this.n;
                                                                                        arrayList = t21Var1115.b;
                                                                                        arrayList.add(t21Var1115.d());
                                                                                        t21Var1115.c.setLength(0);
                                                                                        t21Var1115.a.clear();
                                                                                        iMin = Math.min(t21Var1115.f4163h, t21Var1115.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    h();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = g();
                                                                                    h();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            i(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        i(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                i(1);
                                                                this.r = 2;
                                                                this.n.f4163h = 2;
                                                                break;
                                                            case 38:
                                                                i(1);
                                                                this.r = 3;
                                                                this.n.f4163h = 3;
                                                                break;
                                                            case 39:
                                                                i(1);
                                                                this.r = 4;
                                                                this.n.f4163h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.q;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    h();
                                                                                } else {
                                                                                    h();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    t21 t21Var1116 = this.n;
                                                                                    arrayList = t21Var1116.b;
                                                                                    arrayList.add(t21Var1116.d());
                                                                                    t21Var1116.c.setLength(0);
                                                                                    t21Var1116.a.clear();
                                                                                    iMin = Math.min(t21Var1116.f4163h, t21Var1116.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                h();
                                                                                break;
                                                                            case 47:
                                                                                this.o = g();
                                                                                h();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i(3);
                                                    }
                                                }
                                            } else if (i3 != 23) {
                                                if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        i(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                i(1);
                                                                this.r = 2;
                                                                this.n.f4163h = 2;
                                                                break;
                                                            case 38:
                                                                i(1);
                                                                this.r = 3;
                                                                this.n.f4163h = 3;
                                                                break;
                                                            case 39:
                                                                i(1);
                                                                this.r = 4;
                                                                this.n.f4163h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.q;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    h();
                                                                                } else {
                                                                                    h();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    t21 t21Var1117 = this.n;
                                                                                    arrayList = t21Var1117.b;
                                                                                    arrayList.add(t21Var1117.d());
                                                                                    t21Var1117.c.setLength(0);
                                                                                    t21Var1117.a.clear();
                                                                                    iMin = Math.min(t21Var1117.f4163h, t21Var1117.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                h();
                                                                                break;
                                                                            case 47:
                                                                                this.o = g();
                                                                                h();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        i(3);
                                                    }
                                                }
                                            } else if (i4 == 20) {
                                                if (b2 == 32) {
                                                    i(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            i(1);
                                                            this.r = 2;
                                                            this.n.f4163h = 2;
                                                            break;
                                                        case 38:
                                                            i(1);
                                                            this.r = 3;
                                                            this.n.f4163h = 3;
                                                            break;
                                                        case 39:
                                                            i(1);
                                                            this.r = 4;
                                                            this.n.f4163h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.q;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.o = Collections.EMPTY_LIST;
                                                                            if (i5 != 1) {
                                                                                h();
                                                                            } else {
                                                                                h();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1) {
                                                                                t21 t21Var1118 = this.n;
                                                                                arrayList = t21Var1118.b;
                                                                                arrayList.add(t21Var1118.d());
                                                                                t21Var1118.c.setLength(0);
                                                                                t21Var1118.a.clear();
                                                                                iMin = Math.min(t21Var1118.f4163h, t21Var1118.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            h();
                                                                            break;
                                                                        case 47:
                                                                            this.o = g();
                                                                            h();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    i(3);
                                                }
                                            }
                                        }
                                    } else {
                                        t21 t21Var20 = this.n;
                                        iArr = C;
                                        t21Var20.a((char) iArr[(b & 127) - 32]);
                                        if ((b2 & 224) != 0) {
                                            this.n.a((char) iArr[(b2 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            h();
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i9 = this.q;
            if (i9 == 1 || i9 == 3) {
                this.o = g();
                this.y = this.e;
            }
        }
    }

    @Override // defpackage.i31, defpackage.g42
    /* JADX INFO: renamed from: e */
    public final g31 dequeueOutputBuffer() {
        g31 g31Var;
        g31 g31VarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (g31VarDequeueOutputBuffer != null) {
            return g31VarDequeueOutputBuffer;
        }
        long j = this.l;
        if (j == C.TIME_UNSET) {
            return null;
        }
        long j2 = this.y;
        if (j2 == C.TIME_UNSET || this.e - j2 < j || (g31Var = (g31) this.b.pollFirst()) == null) {
            return null;
        }
        this.o = Collections.EMPTY_LIST;
        this.y = C.TIME_UNSET;
        k31 k31VarC = c();
        long j3 = this.e;
        g31Var.c = j3;
        g31Var.e = k31VarC;
        g31Var.f = j3;
        return g31Var;
    }

    @Override // defpackage.i31
    public final boolean f() {
        return this.o != this.p;
    }

    @Override // defpackage.i31, defpackage.g42
    public final void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        i(0);
        this.r = 4;
        this.n.f4163h = 4;
        h();
        this.s = false;
        this.t = false;
        this.u = (byte) 0;
        this.v = (byte) 0;
        this.w = 0;
        this.x = true;
        this.y = C.TIME_UNSET;
    }

    public final ArrayList g() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i2 = 0; i2 < size; i2++) {
            ax1 ax1VarC = ((t21) arrayList.get(i2)).c(Integer.MIN_VALUE);
            arrayList2.add(ax1VarC);
            if (ax1VarC != null) {
                iMin = Math.min(iMin, ax1VarC.f304i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            ax1 ax1VarC2 = (ax1) arrayList2.get(i3);
            if (ax1VarC2 != null) {
                if (ax1VarC2.f304i != iMin) {
                    ax1VarC2 = ((t21) arrayList.get(i3)).c(iMin);
                    ax1VarC2.getClass();
                }
                arrayList3.add(ax1VarC2);
            }
        }
        return arrayList3;
    }

    public final void h() {
        t21 t21Var = this.n;
        t21Var.g = this.q;
        t21Var.a.clear();
        t21Var.b.clear();
        t21Var.c.setLength(0);
        t21Var.d = 15;
        t21Var.e = 0;
        t21Var.f = 0;
        ArrayList arrayList = this.m;
        arrayList.clear();
        arrayList.add(this.n);
    }

    public final void i(int i2) {
        int i3 = this.q;
        if (i3 == i2) {
            return;
        }
        this.q = i2;
        if (i2 != 3) {
            h();
            if (i3 == 3 || i2 == 1 || i2 == 0) {
                this.o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((t21) arrayList.get(i4)).g = i2;
            i4++;
        }
    }

    @Override // defpackage.i31, defpackage.g42
    public final void release() {
    }
}
