package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.applovin.shadow.okio.Utf8;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c31 extends i31 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gl7 f401h = new gl7();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b31 f402i = new b31(2);
    public int j = -1;
    public final int k;
    public final z21[] l;
    public z21 m;
    public List n;
    public List o;
    public b31 p;
    public int q;

    public c31(int i2, List list) {
        this.k = i2 == -1 ? 1 : i2;
        if (list != null) {
            byte[] bArr = wb1.a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b = ((byte[]) list.get(0))[0];
            }
        }
        this.l = new z21[8];
        int i3 = 0;
        while (true) {
            z21[] z21VarArr = this.l;
            if (i3 >= 8) {
                this.m = z21VarArr[0];
                return;
            } else {
                z21VarArr[i3] = new z21();
                i3++;
            }
        }
    }

    @Override // defpackage.i31
    public final k31 c() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new k31(list);
    }

    @Override // defpackage.i31
    public final void d(e31 e31Var) {
        ByteBuffer byteBuffer = e31Var.e;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        gl7 gl7Var = this.f401h;
        gl7Var.D(bArrArray, iLimit);
        while (gl7Var.a() >= 3) {
            int iT = gl7Var.t();
            int i2 = iT & 3;
            boolean z = (iT & 4) == 4;
            byte bT = (byte) gl7Var.t();
            byte bT2 = (byte) gl7Var.t();
            if (i2 == 2 || i2 == 3) {
                if (z) {
                    if (i2 == 3) {
                        g();
                        int i3 = (bT & 192) >> 6;
                        int i4 = this.j;
                        if (i4 != -1 && i3 != (i4 + 1) % 4) {
                            i();
                            te6.J0("Sequence number discontinuity. previous=" + this.j + " current=" + i3);
                        }
                        this.j = i3;
                        int i5 = bT & Utf8.REPLACEMENT_BYTE;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        b31 b31Var = new b31(i3, i5, 0);
                        this.p = b31Var;
                        byte[] bArr = b31Var.d;
                        b31Var.e = 1;
                        bArr[0] = bT2;
                    } else {
                        bxb.h(i2 == 2);
                        b31 b31Var2 = this.p;
                        if (b31Var2 == null) {
                            te6.b0("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = b31Var2.d;
                            int i6 = b31Var2.e;
                            int i7 = i6 + 1;
                            b31Var2.e = i7;
                            bArr2[i6] = bT;
                            b31Var2.e = i6 + 2;
                            bArr2[i7] = bT2;
                        }
                    }
                    b31 b31Var3 = this.p;
                    if (b31Var3.e == (b31Var3.c * 2) - 1) {
                        g();
                    }
                }
            }
        }
    }

    @Override // defpackage.i31
    public final boolean f() {
        return this.n != this.o;
    }

    @Override // defpackage.i31, defpackage.g42
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        i();
        this.p = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void g() {
        boolean z;
        char c;
        b31 b31Var = this.p;
        if (b31Var == null) {
            return;
        }
        int i2 = 2;
        boolean z2 = true;
        if (b31Var.e != (b31Var.c * 2) - 1) {
            te6.W("DtvCcPacket ended prematurely; size is " + ((this.p.c * 2) - 1) + ", but current index is " + this.p.e + " (sequence number " + this.p.b + ");");
        }
        b31 b31Var2 = this.p;
        byte[] bArr = b31Var2.d;
        int i3 = b31Var2.e;
        b31 b31Var3 = this.f402i;
        b31Var3.p(bArr, i3);
        boolean z3 = false;
        while (b31Var3.b() > 0) {
            int i4 = 3;
            int i5 = b31Var3.i(3);
            int i6 = b31Var3.i(5);
            int i7 = 7;
            if (i5 == 7) {
                b31Var3.t(i2);
                i5 = b31Var3.i(6);
                if (i5 < 7) {
                    ij6.t(i5, "Invalid extended service number: ");
                }
            }
            if (i6 == 0) {
                if (i5 == 0) {
                    break;
                }
                te6.J0("serviceNumber is non-zero (" + i5 + ") when blockSize is 0");
                break;
            }
            if (i5 != this.k) {
                b31Var3.u(i6);
            } else {
                int iG = (i6 * 8) + b31Var3.g();
                while (b31Var3.g() < iG) {
                    int i8 = b31Var3.i(8);
                    if (i8 != 16) {
                        if (i8 <= 31) {
                            if (i8 != 0) {
                                if (i8 == i4) {
                                    this.n = h();
                                } else if (i8 != 8) {
                                    switch (i8) {
                                        case 12:
                                            i();
                                            break;
                                        case 13:
                                            this.m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (i8 >= 17 && i8 <= 23) {
                                                te6.J0("Currently unsupported COMMAND_EXT1 Command: " + i8);
                                                b31Var3.t(8);
                                            } else if (i8 < 24 || i8 > 31) {
                                                ij6.t(i8, "Invalid C0 command: ");
                                            } else {
                                                te6.J0("Currently unsupported COMMAND_P16 Command: " + i8);
                                                b31Var3.t(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.m.b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (i8 <= 127) {
                            z21 z21Var = this.m;
                            if (i8 == 127) {
                                z21Var.a((char) 9835);
                            } else {
                                z21Var.a((char) (i8 & 255));
                            }
                            z3 = true;
                        } else {
                            if (i8 <= 159) {
                                z21[] z21VarArr = this.l;
                                switch (i8) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case MRAID_JS_WRITE_FAILED_VALUE:
                                    case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                                    case OMSDK_JS_WRITE_FAILED_VALUE:
                                    case 134:
                                    case 135:
                                        i4 = i4;
                                        z = true;
                                        int i9 = i8 - 128;
                                        if (this.q != i9) {
                                            this.q = i9;
                                            this.m = z21VarArr[i9];
                                        }
                                        break;
                                    case 136:
                                        i4 = i4;
                                        z = true;
                                        for (int i10 = 1; i10 <= 8; i10++) {
                                            if (b31Var3.h()) {
                                                z21 z21Var2 = z21VarArr[8 - i10];
                                                z21Var2.a.clear();
                                                z21Var2.b.clear();
                                                z21Var2.o = -1;
                                                z21Var2.p = -1;
                                                z21Var2.q = -1;
                                                z21Var2.s = -1;
                                                z21Var2.u = 0;
                                            }
                                        }
                                        break;
                                    case TPAT_RETRY_FAILED_VALUE:
                                        i4 = i4;
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (b31Var3.h()) {
                                                z21VarArr[8 - i11].d = true;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 138:
                                        i4 = i4;
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (b31Var3.h()) {
                                                z21VarArr[8 - i12].d = false;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 139:
                                        i4 = i4;
                                        for (int i13 = 1; i13 <= 8; i13++) {
                                            if (b31Var3.h()) {
                                                z21 z21Var3 = z21VarArr[8 - i13];
                                                z21Var3.d = !z21Var3.d;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 140:
                                        i4 = i4;
                                        for (int i14 = 1; i14 <= 8; i14++) {
                                            if (b31Var3.h()) {
                                                z21VarArr[8 - i14].d();
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 141:
                                        i4 = i4;
                                        b31Var3.t(8);
                                        z = true;
                                        break;
                                    case 142:
                                        i4 = i4;
                                        z = true;
                                        break;
                                    case 143:
                                        i4 = i4;
                                        i();
                                        z = true;
                                        break;
                                    case 144:
                                        int i15 = i2;
                                        if (this.m.c) {
                                            b31Var3.i(4);
                                            b31Var3.i(i15);
                                            b31Var3.i(i15);
                                            boolean zH = b31Var3.h();
                                            boolean zH2 = b31Var3.h();
                                            i4 = 3;
                                            b31Var3.i(3);
                                            b31Var3.i(3);
                                            this.m.e(zH, zH2);
                                        } else {
                                            b31Var3.t(16);
                                            i4 = 3;
                                        }
                                        z = true;
                                        break;
                                    case 145:
                                        if (this.m.c) {
                                            int iC = z21.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), b31Var3.i(2));
                                            int iC2 = z21.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), b31Var3.i(2));
                                            b31Var3.t(2);
                                            z21.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), 0);
                                            this.m.f(iC, iC2);
                                        } else {
                                            b31Var3.t(24);
                                        }
                                        i4 = 3;
                                        z = true;
                                        break;
                                    case 146:
                                        if (this.m.c) {
                                            b31Var3.t(4);
                                            int i16 = b31Var3.i(4);
                                            b31Var3.t(2);
                                            b31Var3.i(6);
                                            z21 z21Var4 = this.m;
                                            if (z21Var4.u != i16) {
                                                z21Var4.a('\n');
                                            }
                                            z21Var4.u = i16;
                                        } else {
                                            b31Var3.t(16);
                                        }
                                        i4 = 3;
                                        z = true;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    default:
                                        ij6.t(i8, "Invalid C1 command: ");
                                        i4 = i4;
                                        z = true;
                                        break;
                                    case 151:
                                        if (this.m.c) {
                                            int iC3 = z21.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), b31Var3.i(2));
                                            b31Var3.i(2);
                                            z21.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), 0);
                                            b31Var3.h();
                                            b31Var3.h();
                                            b31Var3.i(2);
                                            b31Var3.i(2);
                                            int i17 = b31Var3.i(2);
                                            b31Var3.t(8);
                                            z21 z21Var5 = this.m;
                                            z21Var5.n = iC3;
                                            z21Var5.k = i17;
                                        } else {
                                            b31Var3.t(32);
                                        }
                                        i4 = 3;
                                        z = true;
                                        break;
                                    case 152:
                                    case AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA /* 153 */:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i18 = i8 - 152;
                                        z21 z21Var6 = z21VarArr[i18];
                                        b31Var3.t(i2);
                                        boolean zH3 = b31Var3.h();
                                        b31Var3.t(i2);
                                        int i19 = b31Var3.i(i4);
                                        boolean zH4 = b31Var3.h();
                                        int i20 = b31Var3.i(i7);
                                        int i21 = b31Var3.i(8);
                                        int i22 = b31Var3.i(4);
                                        int i23 = b31Var3.i(4);
                                        b31Var3.t(i2);
                                        b31Var3.t(6);
                                        b31Var3.t(i2);
                                        int i24 = b31Var3.i(i4);
                                        int i25 = b31Var3.i(i4);
                                        ArrayList arrayList = z21Var6.a;
                                        z21Var6.c = true;
                                        z21Var6.d = zH3;
                                        z21Var6.e = i19;
                                        z21Var6.f = zH4;
                                        z21Var6.g = i20;
                                        z21Var6.f4683h = i21;
                                        z21Var6.f4684i = i22;
                                        int i26 = i23 + 1;
                                        if (z21Var6.j != i26) {
                                            z21Var6.j = i26;
                                            while (true) {
                                                if (arrayList.size() < z21Var6.j && arrayList.size() < 15) {
                                                    break;
                                                } else {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (i24 != 0 && z21Var6.l != i24) {
                                            z21Var6.l = i24;
                                            int i27 = i24 - 1;
                                            int i28 = z21.B[i27];
                                            boolean z4 = z21.A[i27];
                                            int i29 = z21.y[i27];
                                            int i30 = z21.z[i27];
                                            int i31 = z21.x[i27];
                                            z21Var6.n = i28;
                                            z21Var6.k = i31;
                                        }
                                        if (i25 != 0 && z21Var6.m != i25) {
                                            z21Var6.m = i25;
                                            int i32 = i25 - 1;
                                            int i33 = z21.D[i32];
                                            int i34 = z21.C[i32];
                                            z21Var6.e(false, false);
                                            z21Var6.f(z21.v, z21.E[i32]);
                                        }
                                        if (this.q != i18) {
                                            this.q = i18;
                                            this.m = z21VarArr[i18];
                                        }
                                        i4 = 3;
                                        z = true;
                                        break;
                                }
                            } else {
                                i4 = i4;
                                z = true;
                                if (i8 <= 255) {
                                    this.m.a((char) (i8 & 255));
                                } else {
                                    ij6.t(i8, "Invalid base command: ");
                                }
                                i2 = 2;
                                i7 = 7;
                            }
                            z3 = z;
                            i2 = 2;
                            i7 = 7;
                        }
                        z = true;
                    } else {
                        i4 = i4;
                        z = true;
                        int i35 = b31Var3.i(8);
                        if (i35 <= 31) {
                            i7 = 7;
                            if (i35 > 7) {
                                if (i35 <= 15) {
                                    b31Var3.t(8);
                                } else if (i35 <= 23) {
                                    b31Var3.t(16);
                                } else if (i35 <= 31) {
                                    b31Var3.t(24);
                                }
                            }
                        } else {
                            i7 = 7;
                            if (i35 <= 127) {
                                if (i35 == 32) {
                                    this.m.a(' ');
                                } else if (i35 == 33) {
                                    this.m.a((char) 160);
                                } else if (i35 == 37) {
                                    this.m.a((char) 8230);
                                } else if (i35 == 42) {
                                    this.m.a((char) 352);
                                } else if (i35 == 44) {
                                    this.m.a((char) 338);
                                } else if (i35 == 63) {
                                    this.m.a((char) 376);
                                } else if (i35 == 57) {
                                    this.m.a((char) 8482);
                                } else if (i35 == 58) {
                                    this.m.a((char) 353);
                                } else if (i35 == 60) {
                                    this.m.a((char) 339);
                                } else if (i35 != 61) {
                                    switch (i35) {
                                        case 48:
                                            this.m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.m.a((char) 8216);
                                            break;
                                        case 50:
                                            this.m.a((char) 8217);
                                            break;
                                        case 51:
                                            this.m.a((char) 8220);
                                            break;
                                        case 52:
                                            this.m.a((char) 8221);
                                            break;
                                        case 53:
                                            this.m.a((char) 8226);
                                            break;
                                        default:
                                            switch (i35) {
                                                case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                                                    this.m.a((char) 8539);
                                                    break;
                                                case JSON_ENCODE_ERROR_VALUE:
                                                    this.m.a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.m.a((char) 8541);
                                                    break;
                                                case TPAT_ERROR_VALUE:
                                                    this.m.a((char) 8542);
                                                    break;
                                                case INVALID_ADS_ENDPOINT_VALUE:
                                                    this.m.a((char) 9474);
                                                    break;
                                                case INVALID_RI_ENDPOINT_VALUE:
                                                    this.m.a((char) 9488);
                                                    break;
                                                case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                                                    this.m.a((char) 9492);
                                                    break;
                                                case INVALID_METRICS_ENDPOINT_VALUE:
                                                    this.m.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.m.a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.m.a((char) 9484);
                                                    break;
                                                default:
                                                    ij6.t(i35, "Invalid G2 character: ");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.m.a((char) 8480);
                                }
                                z3 = true;
                            } else {
                                if (i35 > 159) {
                                    i2 = 2;
                                    c = 6;
                                    if (i35 <= 255) {
                                        if (i35 == 160) {
                                            this.m.a((char) 13252);
                                        } else {
                                            ij6.t(i35, "Invalid G3 character: ");
                                            this.m.a('_');
                                        }
                                        z3 = true;
                                    } else {
                                        ij6.t(i35, "Invalid extended command: ");
                                    }
                                } else if (i35 <= 135) {
                                    b31Var3.t(32);
                                } else if (i35 <= 143) {
                                    b31Var3.t(40);
                                } else if (i35 <= 159) {
                                    i2 = 2;
                                    b31Var3.t(2);
                                    c = 6;
                                    b31Var3.t(b31Var3.i(6) * 8);
                                }
                                boolean z5 = z;
                                i4 = i4;
                                i2 = i2;
                                z2 = z5;
                                i7 = i7;
                            }
                        }
                        i2 = 2;
                    }
                    c = 6;
                    boolean z6 = z;
                    i4 = i4;
                    i2 = i2;
                    z2 = z6;
                    i7 = i7;
                }
            }
        }
        if (z3) {
            this.n = h();
        }
        this.p = null;
    }

    public final List h() {
        Layout.Alignment alignment;
        float f;
        float f2;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 8; i2++) {
            z21[] z21VarArr = this.l;
            z21 z21Var = z21VarArr[i2];
            if (z21Var.c && (!z21Var.a.isEmpty() || z21Var.b.length() != 0)) {
                z21 z21Var2 = z21VarArr[i2];
                if (z21Var2.d) {
                    ArrayList arrayList2 = z21Var2.a;
                    x21 x21Var = null;
                    if (z21Var2.c && (!arrayList2.isEmpty() || z21Var2.b.length() != 0)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i3));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) z21Var2.b());
                        int i4 = z21Var2.k;
                        if (i4 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i4 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i4 != 2) {
                            if (i4 != 3) {
                                ho3.f(z21Var2.k, "Unexpected justification value: ");
                                return null;
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        boolean z = z21Var2.f;
                        int i5 = z21Var2.f4683h;
                        int i6 = z21Var2.g;
                        if (z) {
                            f = i5 / 99.0f;
                            f2 = i6 / 99.0f;
                        } else {
                            f = i5 / 209.0f;
                            f2 = i6 / 74.0f;
                        }
                        float f3 = (f * 0.9f) + 0.05f;
                        float f4 = (f2 * 0.9f) + 0.05f;
                        int i7 = z21Var2.f4684i;
                        int i8 = i7 / 3;
                        int i9 = i8 == 0 ? 0 : i8 == 1 ? 1 : 2;
                        int i10 = i7 % 3;
                        int i11 = i10 == 0 ? 0 : i10 == 1 ? 1 : 2;
                        int i12 = z21Var2.n;
                        x21Var = new x21(spannableStringBuilder, alignment2, f4, i9, f3, i11, i12 != z21.w, i12, z21Var2.e);
                    }
                    if (x21Var != null) {
                        arrayList.add(x21Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, x21.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            arrayList3.add(((x21) arrayList.get(i13)).a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void i() {
        for (int i2 = 0; i2 < 8; i2++) {
            this.l[i2].d();
        }
    }
}
