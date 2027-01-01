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
/* JADX INFO: loaded from: classes5.dex */
public final class w21 extends j31 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4438i;
    public final int j;
    public List n;
    public List o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public byte t;
    public byte u;
    public boolean w;
    public long x;
    public static final int[] y = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] z = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 120, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 231, 247, 209, 241, 9632};
    public static final int[] C = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 234, 238, 244, 251};
    public static final int[] D = {193, 201, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, 218, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};
    public static final int[] E = {195, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 205, 204, 236, 210, 242, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 92, 94, 95, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 126, 196, 228, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final hl7 g = new hl7();
    public final ArrayList l = new ArrayList();
    public u21 m = new u21(0, 4);
    public int v = 0;
    public final long k = 16000000;

    public w21(String str, int i2) {
        this.f4437h = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i2 == 1) {
            this.j = 0;
            this.f4438i = 0;
        } else if (i2 == 2) {
            this.j = 1;
            this.f4438i = 0;
        } else if (i2 == 3) {
            this.j = 0;
            this.f4438i = 1;
        } else if (i2 != 4) {
            hw6.u0();
            this.j = 0;
            this.f4438i = 0;
        } else {
            this.j = 1;
            this.f4438i = 1;
        }
        h(0);
        g();
        this.w = true;
        this.x = C.TIME_UNSET;
    }

    @Override // defpackage.j31
    public final l31 b() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new l31(list);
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
    @Override // defpackage.j31
    public final void c(f31 f31Var) {
        boolean z2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = f31Var.d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        hl7 hl7Var = this.g;
        hl7Var.y(bArrArray, iLimit);
        boolean z3 = false;
        while (true) {
            int iA = hl7Var.a();
            int i6 = this.f4437h;
            if (iA < i6) {
                break;
            }
            int iQ = i6 == 2 ? -4 : hl7Var.q();
            int iQ2 = hl7Var.q();
            int iQ3 = hl7Var.q();
            if ((iQ & 2) == 0 && (iQ & 1) == this.f4438i) {
                byte b = (byte) (iQ2 & 127);
                byte b2 = (byte) (iQ3 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z4 = this.r;
                    if ((iQ & 4) == 4) {
                        boolean[] zArr = F;
                        if (zArr[iQ2] && zArr[iQ3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.r = z2;
                    if (!z2 || (b & 240) != 16) {
                        this.s = false;
                        if (!z2) {
                            if (1 > b && b <= 15) {
                                this.w = false;
                            } else if ((b & 246) == 20) {
                                if (b2 == 32 && b2 != 47) {
                                    switch (b2) {
                                        default:
                                            switch (b2) {
                                                case 42:
                                                case 43:
                                                    this.w = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.w = true;
                                            break;
                                    }
                                } else {
                                    this.w = true;
                                }
                            }
                            if (this.w) {
                                i2 = b & 224;
                                if (i2 == 0) {
                                    this.v = (b >> 3) & 1;
                                }
                                if (this.v != this.j) {
                                    if (i2 == 0) {
                                        i3 = b & 247;
                                        if (i3 == 17 || (b2 & 240) != 48) {
                                            i4 = b & 246;
                                            if (i4 != 18 && (b2 & 224) == 32) {
                                                this.m.b();
                                                this.m.a((char) ((b & 1) == 0 ? D[b2 & 31] : E[b2 & 31]));
                                            } else if (i3 != 17 && (b2 & 240) == 32) {
                                                this.m.a(' ');
                                                boolean z5 = (b2 & 1) == 1;
                                                u21 u21Var = this.m;
                                                u21Var.a.add(new s21((b2 >> 1) & 7, z5, u21Var.c.length()));
                                            } else if ((b & 240) != 16 && (b2 & 192) == 64) {
                                                int i7 = y[b & 7];
                                                if ((b2 & 32) != 0) {
                                                    i7++;
                                                }
                                                u21 u21Var2 = this.m;
                                                if (i7 != u21Var2.d) {
                                                    if (this.p != 1 && !u21Var2.e()) {
                                                        u21 u21Var3 = new u21(this.p, this.q);
                                                        this.m = u21Var3;
                                                        this.l.add(u21Var3);
                                                    }
                                                    this.m.d = i7;
                                                }
                                                boolean z6 = (b2 & 16) == 16;
                                                boolean z7 = (b2 & 1) == 1;
                                                int i8 = (b2 >> 1) & 7;
                                                u21 u21Var4 = this.m;
                                                u21Var4.a.add(new s21(z6 ? 8 : i8, z7, u21Var4.c.length()));
                                                if (z6) {
                                                    this.m.e = z[i8];
                                                }
                                            } else if (i3 != 23 && b2 >= 33 && b2 <= 35) {
                                                this.m.f = b2 - 32;
                                            } else if (i4 == 20 && (b2 & 240) == 32) {
                                                if (b2 == 32) {
                                                    h(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            h(1);
                                                            this.q = 2;
                                                            this.m.f4252h = 2;
                                                            break;
                                                        case 38:
                                                            h(1);
                                                            this.q = 3;
                                                            this.m.f4252h = 3;
                                                            break;
                                                        case 39:
                                                            h(1);
                                                            this.q = 4;
                                                            this.m.f4252h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.p;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (i5 != 1 || i5 == 3) {
                                                                                g();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1 && !this.m.e()) {
                                                                                u21 u21Var5 = this.m;
                                                                                arrayList = u21Var5.b;
                                                                                arrayList.add(u21Var5.d());
                                                                                u21Var5.c.setLength(0);
                                                                                u21Var5.a.clear();
                                                                                iMin = Math.min(u21Var5.f4252h, u21Var5.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            g();
                                                                            break;
                                                                        case 47:
                                                                            this.n = f();
                                                                            g();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    h(3);
                                                }
                                            }
                                        } else {
                                            this.m.a((char) C[b2 & 15]);
                                        }
                                    } else {
                                        u21 u21Var6 = this.m;
                                        iArr = B;
                                        u21Var6.a((char) iArr[(b & 127) - 32]);
                                        if ((b2 & 224) != 0) {
                                            this.m.a((char) iArr[(b2 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            g();
                            z3 = true;
                        }
                    } else if (this.s && this.t == b && this.u == b2) {
                        this.s = false;
                    } else {
                        this.s = true;
                        this.t = b;
                        this.u = b2;
                        if (!z2) {
                            if (1 > b) {
                                if ((b & 246) == 20) {
                                    if (b2 == 32) {
                                        this.w = true;
                                    } else {
                                        this.w = true;
                                    }
                                }
                            } else if ((b & 246) == 20) {
                                if (b2 == 32) {
                                    this.w = true;
                                } else {
                                    this.w = true;
                                }
                            }
                            if (this.w) {
                                i2 = b & 224;
                                if (i2 == 0) {
                                    this.v = (b >> 3) & 1;
                                }
                                if (this.v != this.j) {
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
                                                                    h(2);
                                                                } else if (b2 != 41) {
                                                                    switch (b2) {
                                                                        case 37:
                                                                            h(1);
                                                                            this.q = 2;
                                                                            this.m.f4252h = 2;
                                                                            break;
                                                                        case 38:
                                                                            h(1);
                                                                            this.q = 3;
                                                                            this.m.f4252h = 3;
                                                                            break;
                                                                        case 39:
                                                                            h(1);
                                                                            this.q = 4;
                                                                            this.m.f4252h = 4;
                                                                            break;
                                                                        default:
                                                                            i5 = this.p;
                                                                            if (i5 != 0) {
                                                                                if (b2 != 33) {
                                                                                    switch (b2) {
                                                                                        case 44:
                                                                                            this.n = Collections.EMPTY_LIST;
                                                                                            if (i5 != 1) {
                                                                                                g();
                                                                                            } else {
                                                                                                g();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i5 == 1) {
                                                                                                u21 u21Var7 = this.m;
                                                                                                arrayList = u21Var7.b;
                                                                                                arrayList.add(u21Var7.d());
                                                                                                u21Var7.c.setLength(0);
                                                                                                u21Var7.a.clear();
                                                                                                iMin = Math.min(u21Var7.f4252h, u21Var7.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            g();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.n = f();
                                                                                            g();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.m.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    h(3);
                                                                }
                                                            }
                                                        } else if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                h(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        h(1);
                                                                        this.q = 2;
                                                                        this.m.f4252h = 2;
                                                                        break;
                                                                    case 38:
                                                                        h(1);
                                                                        this.q = 3;
                                                                        this.m.f4252h = 3;
                                                                        break;
                                                                    case 39:
                                                                        h(1);
                                                                        this.q = 4;
                                                                        this.m.f4252h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            g();
                                                                                        } else {
                                                                                            g();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            u21 u21Var8 = this.m;
                                                                                            arrayList = u21Var8.b;
                                                                                            arrayList.add(u21Var8.d());
                                                                                            u21Var8.c.setLength(0);
                                                                                            u21Var8.a.clear();
                                                                                            iMin = Math.min(u21Var8.f4252h, u21Var8.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        g();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = f();
                                                                                        g();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                h(3);
                                                            }
                                                        }
                                                    } else if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                h(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        h(1);
                                                                        this.q = 2;
                                                                        this.m.f4252h = 2;
                                                                        break;
                                                                    case 38:
                                                                        h(1);
                                                                        this.q = 3;
                                                                        this.m.f4252h = 3;
                                                                        break;
                                                                    case 39:
                                                                        h(1);
                                                                        this.q = 4;
                                                                        this.m.f4252h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            g();
                                                                                        } else {
                                                                                            g();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            u21 u21Var9 = this.m;
                                                                                            arrayList = u21Var9.b;
                                                                                            arrayList.add(u21Var9.d());
                                                                                            u21Var9.c.setLength(0);
                                                                                            u21Var9.a.clear();
                                                                                            iMin = Math.min(u21Var9.f4252h, u21Var9.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        g();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = f();
                                                                                        g();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                h(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var10 = this.m;
                                                                                        arrayList = u21Var10.b;
                                                                                        arrayList.add(u21Var10.d());
                                                                                        u21Var10.c.setLength(0);
                                                                                        u21Var10.a.clear();
                                                                                        iMin = Math.min(u21Var10.f4252h, u21Var10.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                h(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        h(1);
                                                                        this.q = 2;
                                                                        this.m.f4252h = 2;
                                                                        break;
                                                                    case 38:
                                                                        h(1);
                                                                        this.q = 3;
                                                                        this.m.f4252h = 3;
                                                                        break;
                                                                    case 39:
                                                                        h(1);
                                                                        this.q = 4;
                                                                        this.m.f4252h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            g();
                                                                                        } else {
                                                                                            g();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            u21 u21Var11 = this.m;
                                                                                            arrayList = u21Var11.b;
                                                                                            arrayList.add(u21Var11.d());
                                                                                            u21Var11.c.setLength(0);
                                                                                            u21Var11.a.clear();
                                                                                            iMin = Math.min(u21Var11.f4252h, u21Var11.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        g();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = f();
                                                                                        g();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                h(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var12 = this.m;
                                                                                        arrayList = u21Var12.b;
                                                                                        arrayList.add(u21Var12.d());
                                                                                        u21Var12.c.setLength(0);
                                                                                        u21Var12.a.clear();
                                                                                        iMin = Math.min(u21Var12.f4252h, u21Var12.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var13 = this.m;
                                                                                        arrayList = u21Var13.b;
                                                                                        arrayList.add(u21Var13.d());
                                                                                        u21Var13.c.setLength(0);
                                                                                        u21Var13.a.clear();
                                                                                        iMin = Math.min(u21Var13.f4252h, u21Var13.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        h(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                h(1);
                                                                this.q = 2;
                                                                this.m.f4252h = 2;
                                                                break;
                                                            case 38:
                                                                h(1);
                                                                this.q = 3;
                                                                this.m.f4252h = 3;
                                                                break;
                                                            case 39:
                                                                h(1);
                                                                this.q = 4;
                                                                this.m.f4252h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    g();
                                                                                } else {
                                                                                    g();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    u21 u21Var14 = this.m;
                                                                                    arrayList = u21Var14.b;
                                                                                    arrayList.add(u21Var14.d());
                                                                                    u21Var14.c.setLength(0);
                                                                                    u21Var14.a.clear();
                                                                                    iMin = Math.min(u21Var14.f4252h, u21Var14.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                g();
                                                                                break;
                                                                            case 47:
                                                                                this.n = f();
                                                                                g();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        h(3);
                                                    }
                                                }
                                            } else if (i3 != 17) {
                                                if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                h(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        h(1);
                                                                        this.q = 2;
                                                                        this.m.f4252h = 2;
                                                                        break;
                                                                    case 38:
                                                                        h(1);
                                                                        this.q = 3;
                                                                        this.m.f4252h = 3;
                                                                        break;
                                                                    case 39:
                                                                        h(1);
                                                                        this.q = 4;
                                                                        this.m.f4252h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            g();
                                                                                        } else {
                                                                                            g();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            u21 u21Var15 = this.m;
                                                                                            arrayList = u21Var15.b;
                                                                                            arrayList.add(u21Var15.d());
                                                                                            u21Var15.c.setLength(0);
                                                                                            u21Var15.a.clear();
                                                                                            iMin = Math.min(u21Var15.f4252h, u21Var15.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        g();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = f();
                                                                                        g();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                h(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var16 = this.m;
                                                                                        arrayList = u21Var16.b;
                                                                                        arrayList.add(u21Var16.d());
                                                                                        u21Var16.c.setLength(0);
                                                                                        u21Var16.a.clear();
                                                                                        iMin = Math.min(u21Var16.f4252h, u21Var16.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var17 = this.m;
                                                                                        arrayList = u21Var17.b;
                                                                                        arrayList.add(u21Var17.d());
                                                                                        u21Var17.c.setLength(0);
                                                                                        u21Var17.a.clear();
                                                                                        iMin = Math.min(u21Var17.f4252h, u21Var17.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        h(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                h(1);
                                                                this.q = 2;
                                                                this.m.f4252h = 2;
                                                                break;
                                                            case 38:
                                                                h(1);
                                                                this.q = 3;
                                                                this.m.f4252h = 3;
                                                                break;
                                                            case 39:
                                                                h(1);
                                                                this.q = 4;
                                                                this.m.f4252h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    g();
                                                                                } else {
                                                                                    g();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    u21 u21Var18 = this.m;
                                                                                    arrayList = u21Var18.b;
                                                                                    arrayList.add(u21Var18.d());
                                                                                    u21Var18.c.setLength(0);
                                                                                    u21Var18.a.clear();
                                                                                    iMin = Math.min(u21Var18.f4252h, u21Var18.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                g();
                                                                                break;
                                                                            case 47:
                                                                                this.n = f();
                                                                                g();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        h(3);
                                                    }
                                                }
                                            } else if ((b & 240) != 16) {
                                                if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var19 = this.m;
                                                                                        arrayList = u21Var19.b;
                                                                                        arrayList.add(u21Var19.d());
                                                                                        u21Var19.c.setLength(0);
                                                                                        u21Var19.a.clear();
                                                                                        iMin = Math.min(u21Var19.f4252h, u21Var19.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        h(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                h(1);
                                                                this.q = 2;
                                                                this.m.f4252h = 2;
                                                                break;
                                                            case 38:
                                                                h(1);
                                                                this.q = 3;
                                                                this.m.f4252h = 3;
                                                                break;
                                                            case 39:
                                                                h(1);
                                                                this.q = 4;
                                                                this.m.f4252h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    g();
                                                                                } else {
                                                                                    g();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    u21 u21Var110 = this.m;
                                                                                    arrayList = u21Var110.b;
                                                                                    arrayList.add(u21Var110.d());
                                                                                    u21Var110.c.setLength(0);
                                                                                    u21Var110.a.clear();
                                                                                    iMin = Math.min(u21Var110.f4252h, u21Var110.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                g();
                                                                                break;
                                                                            case 47:
                                                                                this.n = f();
                                                                                g();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        h(3);
                                                    }
                                                }
                                            } else if (i3 != 23) {
                                                if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        h(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                h(1);
                                                                this.q = 2;
                                                                this.m.f4252h = 2;
                                                                break;
                                                            case 38:
                                                                h(1);
                                                                this.q = 3;
                                                                this.m.f4252h = 3;
                                                                break;
                                                            case 39:
                                                                h(1);
                                                                this.q = 4;
                                                                this.m.f4252h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    g();
                                                                                } else {
                                                                                    g();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    u21 u21Var111 = this.m;
                                                                                    arrayList = u21Var111.b;
                                                                                    arrayList.add(u21Var111.d());
                                                                                    u21Var111.c.setLength(0);
                                                                                    u21Var111.a.clear();
                                                                                    iMin = Math.min(u21Var111.f4252h, u21Var111.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                g();
                                                                                break;
                                                                            case 47:
                                                                                this.n = f();
                                                                                g();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        h(3);
                                                    }
                                                }
                                            } else if (i4 == 20) {
                                                if (b2 == 32) {
                                                    h(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            h(1);
                                                            this.q = 2;
                                                            this.m.f4252h = 2;
                                                            break;
                                                        case 38:
                                                            h(1);
                                                            this.q = 3;
                                                            this.m.f4252h = 3;
                                                            break;
                                                        case 39:
                                                            h(1);
                                                            this.q = 4;
                                                            this.m.f4252h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.p;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (i5 != 1) {
                                                                                g();
                                                                            } else {
                                                                                g();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1) {
                                                                                u21 u21Var112 = this.m;
                                                                                arrayList = u21Var112.b;
                                                                                arrayList.add(u21Var112.d());
                                                                                u21Var112.c.setLength(0);
                                                                                u21Var112.a.clear();
                                                                                iMin = Math.min(u21Var112.f4252h, u21Var112.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            g();
                                                                            break;
                                                                        case 47:
                                                                            this.n = f();
                                                                            g();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    h(3);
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
                                                                    h(2);
                                                                } else if (b2 != 41) {
                                                                    switch (b2) {
                                                                        case 37:
                                                                            h(1);
                                                                            this.q = 2;
                                                                            this.m.f4252h = 2;
                                                                            break;
                                                                        case 38:
                                                                            h(1);
                                                                            this.q = 3;
                                                                            this.m.f4252h = 3;
                                                                            break;
                                                                        case 39:
                                                                            h(1);
                                                                            this.q = 4;
                                                                            this.m.f4252h = 4;
                                                                            break;
                                                                        default:
                                                                            i5 = this.p;
                                                                            if (i5 != 0) {
                                                                                if (b2 != 33) {
                                                                                    switch (b2) {
                                                                                        case 44:
                                                                                            this.n = Collections.EMPTY_LIST;
                                                                                            if (i5 != 1) {
                                                                                                g();
                                                                                            } else {
                                                                                                g();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i5 == 1) {
                                                                                                u21 u21Var113 = this.m;
                                                                                                arrayList = u21Var113.b;
                                                                                                arrayList.add(u21Var113.d());
                                                                                                u21Var113.c.setLength(0);
                                                                                                u21Var113.a.clear();
                                                                                                iMin = Math.min(u21Var113.f4252h, u21Var113.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            g();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.n = f();
                                                                                            g();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.m.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    h(3);
                                                                }
                                                            }
                                                        } else if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                h(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        h(1);
                                                                        this.q = 2;
                                                                        this.m.f4252h = 2;
                                                                        break;
                                                                    case 38:
                                                                        h(1);
                                                                        this.q = 3;
                                                                        this.m.f4252h = 3;
                                                                        break;
                                                                    case 39:
                                                                        h(1);
                                                                        this.q = 4;
                                                                        this.m.f4252h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            g();
                                                                                        } else {
                                                                                            g();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            u21 u21Var114 = this.m;
                                                                                            arrayList = u21Var114.b;
                                                                                            arrayList.add(u21Var114.d());
                                                                                            u21Var114.c.setLength(0);
                                                                                            u21Var114.a.clear();
                                                                                            iMin = Math.min(u21Var114.f4252h, u21Var114.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        g();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = f();
                                                                                        g();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                h(3);
                                                            }
                                                        }
                                                    } else if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                h(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        h(1);
                                                                        this.q = 2;
                                                                        this.m.f4252h = 2;
                                                                        break;
                                                                    case 38:
                                                                        h(1);
                                                                        this.q = 3;
                                                                        this.m.f4252h = 3;
                                                                        break;
                                                                    case 39:
                                                                        h(1);
                                                                        this.q = 4;
                                                                        this.m.f4252h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            g();
                                                                                        } else {
                                                                                            g();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            u21 u21Var115 = this.m;
                                                                                            arrayList = u21Var115.b;
                                                                                            arrayList.add(u21Var115.d());
                                                                                            u21Var115.c.setLength(0);
                                                                                            u21Var115.a.clear();
                                                                                            iMin = Math.min(u21Var115.f4252h, u21Var115.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        g();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = f();
                                                                                        g();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                h(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var116 = this.m;
                                                                                        arrayList = u21Var116.b;
                                                                                        arrayList.add(u21Var116.d());
                                                                                        u21Var116.c.setLength(0);
                                                                                        u21Var116.a.clear();
                                                                                        iMin = Math.min(u21Var116.f4252h, u21Var116.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                h(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        h(1);
                                                                        this.q = 2;
                                                                        this.m.f4252h = 2;
                                                                        break;
                                                                    case 38:
                                                                        h(1);
                                                                        this.q = 3;
                                                                        this.m.f4252h = 3;
                                                                        break;
                                                                    case 39:
                                                                        h(1);
                                                                        this.q = 4;
                                                                        this.m.f4252h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            g();
                                                                                        } else {
                                                                                            g();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            u21 u21Var117 = this.m;
                                                                                            arrayList = u21Var117.b;
                                                                                            arrayList.add(u21Var117.d());
                                                                                            u21Var117.c.setLength(0);
                                                                                            u21Var117.a.clear();
                                                                                            iMin = Math.min(u21Var117.f4252h, u21Var117.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        g();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = f();
                                                                                        g();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                h(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var118 = this.m;
                                                                                        arrayList = u21Var118.b;
                                                                                        arrayList.add(u21Var118.d());
                                                                                        u21Var118.c.setLength(0);
                                                                                        u21Var118.a.clear();
                                                                                        iMin = Math.min(u21Var118.f4252h, u21Var118.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var119 = this.m;
                                                                                        arrayList = u21Var119.b;
                                                                                        arrayList.add(u21Var119.d());
                                                                                        u21Var119.c.setLength(0);
                                                                                        u21Var119.a.clear();
                                                                                        iMin = Math.min(u21Var119.f4252h, u21Var119.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        h(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                h(1);
                                                                this.q = 2;
                                                                this.m.f4252h = 2;
                                                                break;
                                                            case 38:
                                                                h(1);
                                                                this.q = 3;
                                                                this.m.f4252h = 3;
                                                                break;
                                                            case 39:
                                                                h(1);
                                                                this.q = 4;
                                                                this.m.f4252h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    g();
                                                                                } else {
                                                                                    g();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    u21 u21Var1110 = this.m;
                                                                                    arrayList = u21Var1110.b;
                                                                                    arrayList.add(u21Var1110.d());
                                                                                    u21Var1110.c.setLength(0);
                                                                                    u21Var1110.a.clear();
                                                                                    iMin = Math.min(u21Var1110.f4252h, u21Var1110.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                g();
                                                                                break;
                                                                            case 47:
                                                                                this.n = f();
                                                                                g();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        h(3);
                                                    }
                                                }
                                            } else if (i3 != 17) {
                                                if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                h(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        h(1);
                                                                        this.q = 2;
                                                                        this.m.f4252h = 2;
                                                                        break;
                                                                    case 38:
                                                                        h(1);
                                                                        this.q = 3;
                                                                        this.m.f4252h = 3;
                                                                        break;
                                                                    case 39:
                                                                        h(1);
                                                                        this.q = 4;
                                                                        this.m.f4252h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            g();
                                                                                        } else {
                                                                                            g();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            u21 u21Var1111 = this.m;
                                                                                            arrayList = u21Var1111.b;
                                                                                            arrayList.add(u21Var1111.d());
                                                                                            u21Var1111.c.setLength(0);
                                                                                            u21Var1111.a.clear();
                                                                                            iMin = Math.min(u21Var1111.f4252h, u21Var1111.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        g();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = f();
                                                                                        g();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                h(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var1112 = this.m;
                                                                                        arrayList = u21Var1112.b;
                                                                                        arrayList.add(u21Var1112.d());
                                                                                        u21Var1112.c.setLength(0);
                                                                                        u21Var1112.a.clear();
                                                                                        iMin = Math.min(u21Var1112.f4252h, u21Var1112.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var1113 = this.m;
                                                                                        arrayList = u21Var1113.b;
                                                                                        arrayList.add(u21Var1113.d());
                                                                                        u21Var1113.c.setLength(0);
                                                                                        u21Var1113.a.clear();
                                                                                        iMin = Math.min(u21Var1113.f4252h, u21Var1113.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        h(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                h(1);
                                                                this.q = 2;
                                                                this.m.f4252h = 2;
                                                                break;
                                                            case 38:
                                                                h(1);
                                                                this.q = 3;
                                                                this.m.f4252h = 3;
                                                                break;
                                                            case 39:
                                                                h(1);
                                                                this.q = 4;
                                                                this.m.f4252h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    g();
                                                                                } else {
                                                                                    g();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    u21 u21Var1114 = this.m;
                                                                                    arrayList = u21Var1114.b;
                                                                                    arrayList.add(u21Var1114.d());
                                                                                    u21Var1114.c.setLength(0);
                                                                                    u21Var1114.a.clear();
                                                                                    iMin = Math.min(u21Var1114.f4252h, u21Var1114.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                g();
                                                                                break;
                                                                            case 47:
                                                                                this.n = f();
                                                                                g();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        h(3);
                                                    }
                                                }
                                            } else if ((b & 240) != 16) {
                                                if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            h(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    h(1);
                                                                    this.q = 2;
                                                                    this.m.f4252h = 2;
                                                                    break;
                                                                case 38:
                                                                    h(1);
                                                                    this.q = 3;
                                                                    this.m.f4252h = 3;
                                                                    break;
                                                                case 39:
                                                                    h(1);
                                                                    this.q = 4;
                                                                    this.m.f4252h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        g();
                                                                                    } else {
                                                                                        g();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        u21 u21Var1115 = this.m;
                                                                                        arrayList = u21Var1115.b;
                                                                                        arrayList.add(u21Var1115.d());
                                                                                        u21Var1115.c.setLength(0);
                                                                                        u21Var1115.a.clear();
                                                                                        iMin = Math.min(u21Var1115.f4252h, u21Var1115.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    g();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = f();
                                                                                    g();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            h(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        h(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                h(1);
                                                                this.q = 2;
                                                                this.m.f4252h = 2;
                                                                break;
                                                            case 38:
                                                                h(1);
                                                                this.q = 3;
                                                                this.m.f4252h = 3;
                                                                break;
                                                            case 39:
                                                                h(1);
                                                                this.q = 4;
                                                                this.m.f4252h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    g();
                                                                                } else {
                                                                                    g();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    u21 u21Var1116 = this.m;
                                                                                    arrayList = u21Var1116.b;
                                                                                    arrayList.add(u21Var1116.d());
                                                                                    u21Var1116.c.setLength(0);
                                                                                    u21Var1116.a.clear();
                                                                                    iMin = Math.min(u21Var1116.f4252h, u21Var1116.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                g();
                                                                                break;
                                                                            case 47:
                                                                                this.n = f();
                                                                                g();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        h(3);
                                                    }
                                                }
                                            } else if (i3 != 23) {
                                                if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        h(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                h(1);
                                                                this.q = 2;
                                                                this.m.f4252h = 2;
                                                                break;
                                                            case 38:
                                                                h(1);
                                                                this.q = 3;
                                                                this.m.f4252h = 3;
                                                                break;
                                                            case 39:
                                                                h(1);
                                                                this.q = 4;
                                                                this.m.f4252h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    g();
                                                                                } else {
                                                                                    g();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    u21 u21Var1117 = this.m;
                                                                                    arrayList = u21Var1117.b;
                                                                                    arrayList.add(u21Var1117.d());
                                                                                    u21Var1117.c.setLength(0);
                                                                                    u21Var1117.a.clear();
                                                                                    iMin = Math.min(u21Var1117.f4252h, u21Var1117.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                g();
                                                                                break;
                                                                            case 47:
                                                                                this.n = f();
                                                                                g();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        h(3);
                                                    }
                                                }
                                            } else if (i4 == 20) {
                                                if (b2 == 32) {
                                                    h(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            h(1);
                                                            this.q = 2;
                                                            this.m.f4252h = 2;
                                                            break;
                                                        case 38:
                                                            h(1);
                                                            this.q = 3;
                                                            this.m.f4252h = 3;
                                                            break;
                                                        case 39:
                                                            h(1);
                                                            this.q = 4;
                                                            this.m.f4252h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.p;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (i5 != 1) {
                                                                                g();
                                                                            } else {
                                                                                g();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1) {
                                                                                u21 u21Var1118 = this.m;
                                                                                arrayList = u21Var1118.b;
                                                                                arrayList.add(u21Var1118.d());
                                                                                u21Var1118.c.setLength(0);
                                                                                u21Var1118.a.clear();
                                                                                iMin = Math.min(u21Var1118.f4252h, u21Var1118.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            g();
                                                                            break;
                                                                        case 47:
                                                                            this.n = f();
                                                                            g();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    h(3);
                                                }
                                            }
                                        }
                                    } else {
                                        u21 u21Var20 = this.m;
                                        iArr = B;
                                        u21Var20.a((char) iArr[(b & 127) - 32]);
                                        if ((b2 & 224) != 0) {
                                            this.m.a((char) iArr[(b2 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            g();
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i9 = this.p;
            if (i9 == 1 || i9 == 3) {
                this.n = f();
                this.x = this.e;
            }
        }
    }

    @Override // defpackage.j31, defpackage.f42
    /* JADX INFO: renamed from: d */
    public final h31 dequeueOutputBuffer() {
        h31 h31Var;
        h31 h31VarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (h31VarDequeueOutputBuffer != null) {
            return h31VarDequeueOutputBuffer;
        }
        long j = this.k;
        if (j == C.TIME_UNSET) {
            return null;
        }
        long j2 = this.x;
        if (j2 == C.TIME_UNSET || this.e - j2 < j || (h31Var = (h31) this.b.pollFirst()) == null) {
            return null;
        }
        this.n = Collections.EMPTY_LIST;
        this.x = C.TIME_UNSET;
        h31Var.h(this.e, b(), Long.MAX_VALUE);
        return h31Var;
    }

    @Override // defpackage.j31
    public final boolean e() {
        return this.n != this.o;
    }

    public final ArrayList f() {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i2 = 0; i2 < size; i2++) {
            bx1 bx1VarC = ((u21) arrayList.get(i2)).c(Integer.MIN_VALUE);
            arrayList2.add(bx1VarC);
            if (bx1VarC != null) {
                iMin = Math.min(iMin, bx1VarC.f388i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            bx1 bx1VarC2 = (bx1) arrayList2.get(i3);
            if (bx1VarC2 != null) {
                if (bx1VarC2.f388i != iMin) {
                    bx1VarC2 = ((u21) arrayList.get(i3)).c(iMin);
                    bx1VarC2.getClass();
                }
                arrayList3.add(bx1VarC2);
            }
        }
        return arrayList3;
    }

    @Override // defpackage.j31, defpackage.f42
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        h(0);
        this.q = 4;
        this.m.f4252h = 4;
        g();
        this.r = false;
        this.s = false;
        this.t = (byte) 0;
        this.u = (byte) 0;
        this.v = 0;
        this.w = true;
        this.x = C.TIME_UNSET;
    }

    public final void g() {
        u21 u21Var = this.m;
        u21Var.g = this.p;
        u21Var.a.clear();
        u21Var.b.clear();
        u21Var.c.setLength(0);
        u21Var.d = 15;
        u21Var.e = 0;
        u21Var.f = 0;
        ArrayList arrayList = this.l;
        arrayList.clear();
        arrayList.add(this.m);
    }

    public final void h(int i2) {
        int i3 = this.p;
        if (i3 == i2) {
            return;
        }
        this.p = i2;
        if (i2 != 3) {
            g();
            if (i3 == 3 || i2 == 1 || i2 == 0) {
                this.n = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((u21) arrayList.get(i4)).g = i2;
            i4++;
        }
    }

    @Override // defpackage.j31, defpackage.f42
    public final void release() {
    }
}
