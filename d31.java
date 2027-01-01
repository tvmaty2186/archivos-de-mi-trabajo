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
/* JADX INFO: loaded from: classes5.dex */
public final class d31 extends j31 {
    public final hl7 g = new hl7();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b31 f2588h = new b31(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2589i = -1;
    public final int j;
    public final a31[] k;
    public a31 l;
    public List m;
    public List n;
    public b31 o;
    public int p;

    public d31(int i2, List list) {
        this.j = i2 == -1 ? 1 : i2;
        if (list != null && list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
            byte b = ((byte[]) list.get(0))[0];
        }
        this.k = new a31[8];
        int i3 = 0;
        while (true) {
            a31[] a31VarArr = this.k;
            if (i3 >= 8) {
                this.l = a31VarArr[0];
                return;
            } else {
                a31VarArr[i3] = new a31();
                i3++;
            }
        }
    }

    @Override // defpackage.j31
    public final l31 b() {
        List list = this.m;
        this.n = list;
        list.getClass();
        return new l31(list);
    }

    @Override // defpackage.j31
    public final void c(f31 f31Var) {
        ByteBuffer byteBuffer = f31Var.d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        hl7 hl7Var = this.g;
        hl7Var.y(bArrArray, iLimit);
        while (hl7Var.a() >= 3) {
            int iQ = hl7Var.q();
            int i2 = iQ & 3;
            boolean z = (iQ & 4) == 4;
            byte bQ = (byte) hl7Var.q();
            byte bQ2 = (byte) hl7Var.q();
            if (i2 == 2 || i2 == 3) {
                if (z) {
                    if (i2 == 3) {
                        f();
                        int i3 = (bQ & 192) >> 6;
                        int i4 = this.f2589i;
                        if (i4 != -1 && i3 != (i4 + 1) % 4) {
                            h();
                            hw6.u0();
                        }
                        this.f2589i = i3;
                        int i5 = bQ & Utf8.REPLACEMENT_BYTE;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        b31 b31Var = new b31(i3, i5, 1);
                        this.o = b31Var;
                        byte[] bArr = b31Var.d;
                        b31Var.e = 1;
                        bArr[0] = bQ2;
                    } else {
                        jna.d(i2 == 2);
                        b31 b31Var2 = this.o;
                        if (b31Var2 == null) {
                            hw6.W("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = b31Var2.d;
                            int i6 = b31Var2.e;
                            int i7 = i6 + 1;
                            b31Var2.e = i7;
                            bArr2[i6] = bQ;
                            b31Var2.e = i6 + 2;
                            bArr2[i7] = bQ2;
                        }
                    }
                    b31 b31Var3 = this.o;
                    if (b31Var3.e == (b31Var3.c * 2) - 1) {
                        f();
                    }
                }
            }
        }
    }

    @Override // defpackage.j31
    public final boolean e() {
        return this.m != this.n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void f() {
        boolean z;
        char c;
        b31 b31Var = this.o;
        if (b31Var == null) {
            return;
        }
        int i2 = 2;
        boolean z2 = true;
        if (b31Var.e != (b31Var.c * 2) - 1) {
            int i3 = b31Var.b;
            hw6.V();
        }
        b31 b31Var2 = this.o;
        byte[] bArr = b31Var2.d;
        int i4 = b31Var2.e;
        b31 b31Var3 = this.f2588h;
        b31Var3.p(bArr, i4);
        boolean z3 = false;
        while (b31Var3.b() > 0) {
            int i5 = 3;
            int i6 = b31Var3.i(3);
            int i7 = b31Var3.i(5);
            int i8 = 7;
            if (i6 == 7) {
                b31Var3.t(i2);
                i6 = b31Var3.i(6);
                if (i6 < 7) {
                    hw6.u0();
                }
            }
            if (i7 == 0) {
                if (i6 == 0) {
                    break;
                }
                hw6.u0();
                break;
            }
            if (i6 != this.j) {
                b31Var3.u(i7);
            } else {
                int iG = (i7 * 8) + b31Var3.g();
                while (b31Var3.g() < iG) {
                    int i9 = b31Var3.i(8);
                    if (i9 != 16) {
                        if (i9 <= 31) {
                            if (i9 != 0) {
                                if (i9 == i5) {
                                    this.m = g();
                                } else if (i9 != 8) {
                                    switch (i9) {
                                        case 12:
                                            h();
                                            break;
                                        case 13:
                                            this.l.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (i9 >= 17 && i9 <= 23) {
                                                hw6.u0();
                                                b31Var3.t(8);
                                            } else if (i9 < 24 || i9 > 31) {
                                                hw6.u0();
                                            } else {
                                                hw6.u0();
                                                b31Var3.t(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.l.b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (i9 <= 127) {
                            a31 a31Var = this.l;
                            if (i9 == 127) {
                                a31Var.a((char) 9835);
                            } else {
                                a31Var.a((char) (i9 & 255));
                            }
                            z3 = true;
                        } else {
                            if (i9 <= 159) {
                                a31[] a31VarArr = this.k;
                                switch (i9) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case MRAID_JS_WRITE_FAILED_VALUE:
                                    case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                                    case OMSDK_JS_WRITE_FAILED_VALUE:
                                    case 134:
                                    case 135:
                                        iG = iG;
                                        z = true;
                                        int i10 = i9 - 128;
                                        if (this.p != i10) {
                                            this.p = i10;
                                            this.l = a31VarArr[i10];
                                        }
                                        break;
                                    case 136:
                                        iG = iG;
                                        z = true;
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (b31Var3.h()) {
                                                a31 a31Var2 = a31VarArr[8 - i11];
                                                a31Var2.a.clear();
                                                a31Var2.b.clear();
                                                a31Var2.p = -1;
                                                a31Var2.q = -1;
                                                a31Var2.r = -1;
                                                a31Var2.t = -1;
                                                a31Var2.v = 0;
                                            }
                                        }
                                        break;
                                    case TPAT_RETRY_FAILED_VALUE:
                                        iG = iG;
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (b31Var3.h()) {
                                                a31VarArr[8 - i12].d = true;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 138:
                                        iG = iG;
                                        for (int i13 = 1; i13 <= 8; i13++) {
                                            if (b31Var3.h()) {
                                                a31VarArr[8 - i13].d = false;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 139:
                                        iG = iG;
                                        for (int i14 = 1; i14 <= 8; i14++) {
                                            if (b31Var3.h()) {
                                                a31 a31Var3 = a31VarArr[8 - i14];
                                                a31Var3.d = !a31Var3.d;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 140:
                                        iG = iG;
                                        for (int i15 = 1; i15 <= 8; i15++) {
                                            if (b31Var3.h()) {
                                                a31VarArr[8 - i15].d();
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 141:
                                        iG = iG;
                                        b31Var3.t(8);
                                        z = true;
                                        break;
                                    case 142:
                                        iG = iG;
                                        z = true;
                                        break;
                                    case 143:
                                        iG = iG;
                                        h();
                                        z = true;
                                        break;
                                    case 144:
                                        int i16 = i2;
                                        iG = iG;
                                        if (this.l.c) {
                                            b31Var3.i(4);
                                            b31Var3.i(i16);
                                            b31Var3.i(i16);
                                            boolean zH = b31Var3.h();
                                            boolean zH2 = b31Var3.h();
                                            i5 = 3;
                                            b31Var3.i(3);
                                            b31Var3.i(3);
                                            this.l.e(zH, zH2);
                                            z = true;
                                        } else {
                                            b31Var3.t(16);
                                            z = true;
                                            i5 = 3;
                                        }
                                        break;
                                    case 145:
                                        iG = iG;
                                        if (this.l.c) {
                                            int iC = a31.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), b31Var3.i(2));
                                            int iC2 = a31.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), b31Var3.i(2));
                                            b31Var3.t(2);
                                            a31.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), 0);
                                            this.l.f(iC, iC2);
                                        } else {
                                            b31Var3.t(24);
                                        }
                                        z = true;
                                        i5 = 3;
                                        break;
                                    case 146:
                                        iG = iG;
                                        if (this.l.c) {
                                            b31Var3.t(4);
                                            int i17 = b31Var3.i(4);
                                            b31Var3.t(2);
                                            b31Var3.i(6);
                                            a31 a31Var4 = this.l;
                                            if (a31Var4.v != i17) {
                                                a31Var4.a('\n');
                                            }
                                            a31Var4.v = i17;
                                        } else {
                                            b31Var3.t(16);
                                        }
                                        z = true;
                                        i5 = 3;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    default:
                                        hw6.u0();
                                        iG = iG;
                                        z = true;
                                        break;
                                    case 151:
                                        iG = iG;
                                        if (this.l.c) {
                                            int iC3 = a31.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), b31Var3.i(2));
                                            b31Var3.i(2);
                                            a31.c(b31Var3.i(2), b31Var3.i(2), b31Var3.i(2), 0);
                                            b31Var3.h();
                                            b31Var3.h();
                                            b31Var3.i(2);
                                            b31Var3.i(2);
                                            int i18 = b31Var3.i(2);
                                            b31Var3.t(8);
                                            a31 a31Var5 = this.l;
                                            a31Var5.o = iC3;
                                            a31Var5.l = i18;
                                        } else {
                                            b31Var3.t(32);
                                        }
                                        z = true;
                                        i5 = 3;
                                        break;
                                    case 152:
                                    case AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA /* 153 */:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i19 = i9 - 152;
                                        a31 a31Var6 = a31VarArr[i19];
                                        b31Var3.t(i2);
                                        boolean zH3 = b31Var3.h();
                                        boolean zH4 = b31Var3.h();
                                        b31Var3.h();
                                        int i20 = b31Var3.i(i5);
                                        boolean zH5 = b31Var3.h();
                                        int i21 = b31Var3.i(i8);
                                        int i22 = b31Var3.i(8);
                                        int i23 = b31Var3.i(4);
                                        int i24 = b31Var3.i(4);
                                        b31Var3.t(i2);
                                        b31Var3.i(6);
                                        b31Var3.t(i2);
                                        int i25 = b31Var3.i(3);
                                        int i26 = b31Var3.i(3);
                                        ArrayList arrayList = a31Var6.a;
                                        iG = iG;
                                        a31Var6.c = true;
                                        a31Var6.d = zH3;
                                        a31Var6.k = zH4;
                                        a31Var6.e = i20;
                                        a31Var6.f = zH5;
                                        a31Var6.g = i21;
                                        a31Var6.f20h = i22;
                                        a31Var6.f21i = i23;
                                        int i27 = i24 + 1;
                                        if (a31Var6.j != i27) {
                                            a31Var6.j = i27;
                                            while (true) {
                                                if ((!zH4 || arrayList.size() < a31Var6.j) && arrayList.size() < 15) {
                                                    break;
                                                } else {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (i25 != 0 && a31Var6.m != i25) {
                                            a31Var6.m = i25;
                                            int i28 = i25 - 1;
                                            int i29 = a31.C[i28];
                                            boolean z4 = a31.B[i28];
                                            int i30 = a31.z[i28];
                                            int i31 = a31.A[i28];
                                            int i32 = a31.y[i28];
                                            a31Var6.o = i29;
                                            a31Var6.l = i32;
                                        }
                                        if (i26 != 0 && a31Var6.n != i26) {
                                            a31Var6.n = i26;
                                            int i33 = i26 - 1;
                                            int i34 = a31.E[i33];
                                            int i35 = a31.D[i33];
                                            a31Var6.e(false, false);
                                            a31Var6.f(a31.w, a31.F[i33]);
                                        }
                                        if (this.p != i19) {
                                            this.p = i19;
                                            this.l = a31VarArr[i19];
                                        }
                                        z = true;
                                        i5 = 3;
                                        break;
                                }
                            } else {
                                iG = iG;
                                z = true;
                                if (i9 <= 255) {
                                    this.l.a((char) (i9 & 255));
                                } else {
                                    hw6.u0();
                                }
                                i2 = 2;
                                i8 = 7;
                            }
                            z3 = z;
                            i2 = 2;
                            i8 = 7;
                        }
                        z = true;
                    } else {
                        iG = iG;
                        z = true;
                        int i36 = b31Var3.i(8);
                        if (i36 <= 31) {
                            i8 = 7;
                            if (i36 > 7) {
                                if (i36 <= 15) {
                                    b31Var3.t(8);
                                } else if (i36 <= 23) {
                                    b31Var3.t(16);
                                } else if (i36 <= 31) {
                                    b31Var3.t(24);
                                }
                            }
                        } else {
                            i8 = 7;
                            if (i36 <= 127) {
                                if (i36 == 32) {
                                    this.l.a(' ');
                                } else if (i36 == 33) {
                                    this.l.a((char) 160);
                                } else if (i36 == 37) {
                                    this.l.a((char) 8230);
                                } else if (i36 == 42) {
                                    this.l.a((char) 352);
                                } else if (i36 == 44) {
                                    this.l.a((char) 338);
                                } else if (i36 == 63) {
                                    this.l.a((char) 376);
                                } else if (i36 == 57) {
                                    this.l.a((char) 8482);
                                } else if (i36 == 58) {
                                    this.l.a((char) 353);
                                } else if (i36 == 60) {
                                    this.l.a((char) 339);
                                } else if (i36 != 61) {
                                    switch (i36) {
                                        case 48:
                                            this.l.a((char) 9608);
                                            break;
                                        case 49:
                                            this.l.a((char) 8216);
                                            break;
                                        case 50:
                                            this.l.a((char) 8217);
                                            break;
                                        case 51:
                                            this.l.a((char) 8220);
                                            break;
                                        case 52:
                                            this.l.a((char) 8221);
                                            break;
                                        case 53:
                                            this.l.a((char) 8226);
                                            break;
                                        default:
                                            switch (i36) {
                                                case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                                                    this.l.a((char) 8539);
                                                    break;
                                                case JSON_ENCODE_ERROR_VALUE:
                                                    this.l.a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.l.a((char) 8541);
                                                    break;
                                                case TPAT_ERROR_VALUE:
                                                    this.l.a((char) 8542);
                                                    break;
                                                case INVALID_ADS_ENDPOINT_VALUE:
                                                    this.l.a((char) 9474);
                                                    break;
                                                case INVALID_RI_ENDPOINT_VALUE:
                                                    this.l.a((char) 9488);
                                                    break;
                                                case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                                                    this.l.a((char) 9492);
                                                    break;
                                                case INVALID_METRICS_ENDPOINT_VALUE:
                                                    this.l.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.l.a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.l.a((char) 9484);
                                                    break;
                                                default:
                                                    hw6.u0();
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.l.a((char) 8480);
                                }
                                z3 = true;
                            } else {
                                if (i36 > 159) {
                                    i2 = 2;
                                    c = 6;
                                    if (i36 <= 255) {
                                        if (i36 == 160) {
                                            this.l.a((char) 13252);
                                        } else {
                                            hw6.u0();
                                            this.l.a('_');
                                        }
                                        z3 = true;
                                    } else {
                                        hw6.u0();
                                    }
                                } else if (i36 <= 135) {
                                    b31Var3.t(32);
                                } else if (i36 <= 143) {
                                    b31Var3.t(40);
                                } else if (i36 <= 159) {
                                    i2 = 2;
                                    b31Var3.t(2);
                                    c = 6;
                                    b31Var3.t(b31Var3.i(6) * 8);
                                }
                                int i37 = i2;
                                z2 = z;
                                i2 = i37;
                                iG = iG;
                            }
                        }
                        i2 = 2;
                    }
                    c = 6;
                    int i38 = i2;
                    z2 = z;
                    i2 = i38;
                    iG = iG;
                }
                z2 = z2;
                i2 = i2;
            }
        }
        if (z3) {
            this.m = g();
        }
        this.o = null;
    }

    @Override // defpackage.j31, defpackage.f42
    public final void flush() {
        super.flush();
        this.m = null;
        this.n = null;
        this.p = 0;
        this.l = this.k[0];
        h();
        this.o = null;
    }

    public final List g() {
        Layout.Alignment alignment;
        float f;
        float f2;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 8; i2++) {
            a31[] a31VarArr = this.k;
            a31 a31Var = a31VarArr[i2];
            if (a31Var.c && (!a31Var.a.isEmpty() || a31Var.b.length() != 0)) {
                a31 a31Var2 = a31VarArr[i2];
                if (a31Var2.d) {
                    ArrayList arrayList2 = a31Var2.a;
                    y21 y21Var = null;
                    if (a31Var2.c && (!arrayList2.isEmpty() || a31Var2.b.length() != 0)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i3));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) a31Var2.b());
                        int i4 = a31Var2.l;
                        if (i4 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i4 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i4 != 2) {
                            if (i4 != 3) {
                                ho3.f(a31Var2.l, "Unexpected justification value: ");
                                return null;
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        boolean z = a31Var2.f;
                        int i5 = a31Var2.f20h;
                        int i6 = a31Var2.g;
                        if (z) {
                            f = i5 / 99.0f;
                            f2 = i6 / 99.0f;
                        } else {
                            f = i5 / 209.0f;
                            f2 = i6 / 74.0f;
                        }
                        float f3 = (f * 0.9f) + 0.05f;
                        float f4 = (f2 * 0.9f) + 0.05f;
                        int i7 = a31Var2.f21i;
                        int i8 = i7 / 3;
                        int i9 = i8 == 0 ? 0 : i8 == 1 ? 1 : 2;
                        int i10 = i7 % 3;
                        int i11 = i10 == 0 ? 0 : i10 == 1 ? 1 : 2;
                        int i12 = a31Var2.o;
                        y21Var = new y21(spannableStringBuilder, alignment2, f4, i9, f3, i11, i12 != a31.x, i12, a31Var2.e);
                    }
                    if (y21Var != null) {
                        arrayList.add(y21Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, y21.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            arrayList3.add(((y21) arrayList.get(i13)).a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void h() {
        for (int i2 = 0; i2 < 8; i2++) {
            this.k[i2].d();
        }
    }
}
