package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.Trace;
import android.util.SparseArray;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kfa implements z1a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f3484h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f3485i = {0, 119, -120, -1};
    public static final byte[] j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public static final byte[] k = {0, 7, 8, 15};
    public static final byte[] l = {0, 119, -120, -1};
    public static final byte[] m = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b = new ArrayList();
    public Object c = new ArrayList();
    public Object d = new ArrayList();
    public Object e = new ArrayList();
    public Object f = new hr6();
    public Object g = new hr6();

    public kfa(Set set) {
        this.a = set;
    }

    public static byte[] b(int i2, int i3, b31 b31Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) b31Var.i(i3);
        }
        return bArr;
    }

    public static byte[] c(int i2, int i3, b31 b31Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) b31Var.i(i3);
        }
        return bArr;
    }

    public static int[] f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = k(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = k(255, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] g() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = l(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = l(255, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] h() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = k(63, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & 136;
                if (i3 == 0) {
                    iArr[i2] = k(255, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = k(127, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = k(255, ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = k(255, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int[] i() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = l(63, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & 136;
                if (i3 == 0) {
                    iArr[i2] = l(255, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = l(127, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = l(255, ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = l(255, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int k(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    public static int l(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0191  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x019d  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01af  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f7 A[LOOP:3: B:90:0x0165->B:122:0x01f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x0140 A[EDGE_INSN: B:135:0x0140->B:76:0x0140 BREAK  A[LOOP:2: B:41:0x00b2->B:77:0x0145], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01f3 A[EDGE_INSN: B:136:0x01f3->B:121:0x01f3 BREAK  A[LOOP:3: B:90:0x0165->B:122:0x01f7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x011d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x0139  */
    /* JADX WARN: Code duplicated, block: B:77:0x0145 A[LOOP:2: B:41:0x00b2->B:77:0x0145, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x016b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172  */
    /* JADX WARN: Code duplicated, block: B:96:0x0178  */
    /* JADX WARN: Code duplicated, block: B:98:0x0184  */
    public static void n(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        boolean z;
        int i5;
        int i6;
        char c;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 0;
        b31 b31Var = new b31(bArr, bArr.length, 2, (byte) 0);
        int i18 = i3;
        int i19 = i4;
        byte[] bArrB = null;
        byte[] bArrB2 = null;
        byte[] bArrB3 = null;
        while (b31Var.b() != 0) {
            int i20 = b31Var.i(8);
            if (i20 != 240) {
                int i21 = 1;
                int i22 = 3;
                int i23 = 4;
                switch (i20) {
                    case 16:
                        if (i2 != 3) {
                            if (i2 == 2) {
                                bArr3 = bArrB3 == null ? f3484h : bArrB3;
                            } else {
                                bArr2 = null;
                            }
                            z = false;
                            while (true) {
                                i5 = b31Var.i(2);
                                if (i5 != 0) {
                                    i8 = 1;
                                    i7 = i5;
                                } else {
                                    if (b31Var.h()) {
                                        i9 = b31Var.i(3) + 3;
                                        i7 = b31Var.i(2);
                                    } else {
                                        if (b31Var.h()) {
                                            i8 = 1;
                                            c = 4;
                                        } else {
                                            i6 = b31Var.i(2);
                                            if (i6 != 0) {
                                                if (i6 != 1) {
                                                    c = 4;
                                                    i8 = 2;
                                                } else if (i6 != 2) {
                                                    c = 4;
                                                    z = z;
                                                    i8 = b31Var.i(4) + 12;
                                                    i7 = b31Var.i(2);
                                                } else if (i6 != 3) {
                                                    z = z;
                                                    c = 4;
                                                } else {
                                                    i9 = b31Var.i(8) + 29;
                                                    i7 = b31Var.i(2);
                                                }
                                                if (i8 == 0 && paint != null) {
                                                    if (bArr2 != 0) {
                                                        i7 = bArr2[i7];
                                                    }
                                                    paint.setColor(iArr[i7]);
                                                    canvas.drawRect(i18, i19, i18 + i8, i19 + 1, paint);
                                                }
                                                i18 += i8;
                                                if (z) {
                                                    break;
                                                }
                                                paint = paint;
                                                z = z;
                                            } else {
                                                c = 4;
                                                z = true;
                                            }
                                            i7 = 0;
                                            i8 = 0;
                                            if (i8 == 0) {
                                            }
                                            i18 += i8;
                                            if (z) {
                                                break;
                                                break;
                                            } else {
                                                paint = paint;
                                                z = z;
                                            }
                                        }
                                        i7 = 0;
                                        if (i8 == 0) {
                                        }
                                        i18 += i8;
                                        if (z) {
                                            break;
                                            break;
                                        } else {
                                            paint = paint;
                                            z = z;
                                        }
                                    }
                                    i8 = i9;
                                }
                                z = z;
                                c = 4;
                                if (i8 == 0) {
                                }
                                i18 += i8;
                                if (z) {
                                    break;
                                    break;
                                } else {
                                    paint = paint;
                                    z = z;
                                }
                            }
                            b31Var.c();
                        } else {
                            bArr3 = bArrB == null ? f3485i : bArrB;
                        }
                        bArr2 = bArr3;
                        z = false;
                        while (true) {
                            i5 = b31Var.i(2);
                            if (i5 != 0) {
                                i8 = 1;
                                i7 = i5;
                            } else {
                                if (b31Var.h()) {
                                    i9 = b31Var.i(3) + 3;
                                    i7 = b31Var.i(2);
                                } else {
                                    if (b31Var.h()) {
                                        i8 = 1;
                                        c = 4;
                                    } else {
                                        i6 = b31Var.i(2);
                                        if (i6 != 0) {
                                            if (i6 != 1) {
                                                c = 4;
                                                i8 = 2;
                                            } else if (i6 != 2) {
                                                c = 4;
                                                z = z;
                                                i8 = b31Var.i(4) + 12;
                                                i7 = b31Var.i(2);
                                            } else if (i6 != 3) {
                                                z = z;
                                                c = 4;
                                            } else {
                                                i9 = b31Var.i(8) + 29;
                                                i7 = b31Var.i(2);
                                            }
                                            if (i8 == 0) {
                                            }
                                            i18 += i8;
                                            if (z) {
                                                break;
                                                break;
                                            } else {
                                                paint = paint;
                                                z = z;
                                            }
                                        } else {
                                            c = 4;
                                            z = true;
                                        }
                                        i7 = 0;
                                        i8 = 0;
                                        if (i8 == 0) {
                                        }
                                        i18 += i8;
                                        if (z) {
                                            break;
                                            break;
                                        } else {
                                            paint = paint;
                                            z = z;
                                        }
                                    }
                                    i7 = 0;
                                    if (i8 == 0) {
                                    }
                                    i18 += i8;
                                    if (z) {
                                        break;
                                        break;
                                    } else {
                                        paint = paint;
                                        z = z;
                                    }
                                }
                                i8 = i9;
                            }
                            z = z;
                            c = 4;
                            if (i8 == 0) {
                            }
                            i18 += i8;
                            if (z) {
                                break;
                                break;
                            } else {
                                paint = paint;
                                z = z;
                            }
                        }
                        b31Var.c();
                        break;
                    case 17:
                        byte[] bArr4 = i2 == 3 ? bArrB2 == null ? j : bArrB2 : null;
                        int i24 = i17;
                        while (true) {
                            int i25 = b31Var.i(i23);
                            if (i25 != 0) {
                                i10 = 1;
                            } else if (b31Var.h()) {
                                if (b31Var.h()) {
                                    int i26 = b31Var.i(2);
                                    if (i26 == 0) {
                                        i10 = 1;
                                    } else if (i26 == 1) {
                                        i10 = 2;
                                    } else if (i26 == 2) {
                                        i11 = b31Var.i(i23) + 9;
                                        i12 = b31Var.i(i23);
                                    } else if (i26 != i22) {
                                        i24 = i24;
                                        i25 = i17;
                                        i10 = i25 == true ? 1 : 0;
                                        if (i10 != 0) {
                                            i13 = i22;
                                        } else {
                                            i13 = i22;
                                        }
                                        i18 += i10;
                                        if (i24 != 0) {
                                            break;
                                            break;
                                        }
                                        i22 = i13;
                                        i24 = i24;
                                        i23 = 4;
                                        i17 = 0;
                                    } else {
                                        i11 = b31Var.i(8) + 25;
                                        i12 = b31Var.i(i23);
                                    }
                                    i25 = i17;
                                    if (i10 != 0) {
                                        i13 = i22;
                                    } else {
                                        i13 = i22;
                                    }
                                    i18 += i10;
                                    if (i24 != 0) {
                                        break;
                                        break;
                                    }
                                    i22 = i13;
                                    i24 = i24;
                                    i23 = 4;
                                    i17 = 0;
                                } else {
                                    i11 = b31Var.i(2) + i23;
                                    i12 = b31Var.i(i23);
                                }
                                int i27 = i12;
                                i10 = i11;
                                i25 = i27;
                            } else {
                                int i28 = b31Var.i(i22);
                                if (i28 != 0) {
                                    i10 = i28 + 2;
                                    i25 = i17;
                                    if (i10 != 0 || paint == null) {
                                        i13 = i22;
                                    } else {
                                        if (bArr4 != null) {
                                            i25 = bArr4[i25];
                                        }
                                        paint.setColor(iArr[i25]);
                                        i13 = 3;
                                        canvas.drawRect(i18, i19, i18 + i10, i19 + 1, paint);
                                    }
                                    i18 += i10;
                                    if (i24 != 0) {
                                        break;
                                    }
                                    i22 = i13;
                                    i24 = i24;
                                    i23 = 4;
                                    i17 = 0;
                                } else {
                                    i24 = 1;
                                    i25 = i17;
                                    i10 = i25 == true ? 1 : 0;
                                    if (i10 != 0) {
                                        i13 = i22;
                                    } else {
                                        i13 = i22;
                                    }
                                    i18 += i10;
                                    if (i24 != 0) {
                                        break;
                                        break;
                                    }
                                    i22 = i13;
                                    i24 = i24;
                                    i23 = 4;
                                    i17 = 0;
                                }
                            }
                            i24 = i24;
                            if (i10 != 0) {
                                i13 = i22;
                            } else {
                                i13 = i22;
                            }
                            i18 += i10;
                            if (i24 != 0) {
                                break;
                                break;
                            }
                            i22 = i13;
                            i24 = i24;
                            i23 = 4;
                            i17 = 0;
                        }
                        b31Var.c();
                        break;
                    case 18:
                        int i29 = i17;
                        while (true) {
                            int i30 = b31Var.i(8);
                            if (i30 != 0) {
                                i14 = i29;
                                i15 = i21;
                            } else if (b31Var.h()) {
                                i14 = i29;
                                i15 = b31Var.i(7);
                                i30 = b31Var.i(8);
                            } else {
                                int i31 = b31Var.i(7);
                                if (i31 != 0) {
                                    i14 = i29;
                                    i15 = i31;
                                    i30 = i17;
                                } else {
                                    i14 = i21;
                                    i30 = i17;
                                    i15 = i30;
                                }
                            }
                            if (i15 == 0 || paint == null) {
                                i16 = i21;
                            } else {
                                paint.setColor(iArr[i30]);
                                i16 = i21;
                                canvas.drawRect(i18, i19, i18 + i15, i19 + 1, paint);
                            }
                            i18 += i15;
                            if (i14 != 0) {
                                break;
                            }
                            i21 = i16;
                            i29 = i14;
                        }
                        break;
                    default:
                        switch (i20) {
                            case 32:
                                bArrB3 = b(4, 4, b31Var);
                                break;
                            case 33:
                                bArrB = b(4, 8, b31Var);
                                break;
                            case 34:
                                bArrB2 = b(16, 8, b31Var);
                                break;
                        }
                        break;
                }
            } else {
                i19 += 2;
                i18 = i3;
            }
            i17 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0191  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x019d  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01af  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f7 A[LOOP:3: B:90:0x0165->B:122:0x01f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x0140 A[EDGE_INSN: B:135:0x0140->B:76:0x0140 BREAK  A[LOOP:2: B:41:0x00b2->B:77:0x0145], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01f3 A[EDGE_INSN: B:136:0x01f3->B:121:0x01f3 BREAK  A[LOOP:3: B:90:0x0165->B:122:0x01f7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x011d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x0139  */
    /* JADX WARN: Code duplicated, block: B:77:0x0145 A[LOOP:2: B:41:0x00b2->B:77:0x0145, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x016b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172  */
    /* JADX WARN: Code duplicated, block: B:96:0x0178  */
    /* JADX WARN: Code duplicated, block: B:98:0x0184  */
    public static void o(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        boolean z;
        int i5;
        int i6;
        char c;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 0;
        b31 b31Var = new b31(bArr, bArr.length, 3, (byte) 0);
        int i18 = i3;
        int i19 = i4;
        byte[] bArrC = null;
        byte[] bArrC2 = null;
        byte[] bArrC3 = null;
        while (b31Var.b() != 0) {
            int i20 = b31Var.i(8);
            if (i20 != 240) {
                int i21 = 1;
                int i22 = 2;
                int i23 = 4;
                switch (i20) {
                    case 16:
                        if (i2 != 3) {
                            if (i2 == 2) {
                                bArr3 = bArrC3 == null ? k : bArrC3;
                            } else {
                                bArr2 = null;
                            }
                            z = false;
                            while (true) {
                                i5 = b31Var.i(2);
                                if (i5 != 0) {
                                    i8 = 1;
                                    i7 = i5;
                                } else {
                                    if (b31Var.h()) {
                                        i9 = b31Var.i(3) + 3;
                                        i7 = b31Var.i(2);
                                    } else {
                                        if (b31Var.h()) {
                                            i8 = 1;
                                            c = 4;
                                        } else {
                                            i6 = b31Var.i(2);
                                            if (i6 != 0) {
                                                if (i6 != 1) {
                                                    c = 4;
                                                    i8 = 2;
                                                } else if (i6 != 2) {
                                                    c = 4;
                                                    z = z;
                                                    i8 = b31Var.i(4) + 12;
                                                    i7 = b31Var.i(2);
                                                } else if (i6 != 3) {
                                                    z = z;
                                                    c = 4;
                                                } else {
                                                    i9 = b31Var.i(8) + 29;
                                                    i7 = b31Var.i(2);
                                                }
                                                if (i8 == 0 && paint != null) {
                                                    if (bArr2 != 0) {
                                                        i7 = bArr2[i7];
                                                    }
                                                    paint.setColor(iArr[i7]);
                                                    canvas.drawRect(i18, i19, i18 + i8, i19 + 1, paint);
                                                }
                                                i18 += i8;
                                                if (z) {
                                                    break;
                                                }
                                                paint = paint;
                                                z = z;
                                            } else {
                                                c = 4;
                                                z = true;
                                            }
                                            i7 = 0;
                                            i8 = 0;
                                            if (i8 == 0) {
                                            }
                                            i18 += i8;
                                            if (z) {
                                                break;
                                                break;
                                            } else {
                                                paint = paint;
                                                z = z;
                                            }
                                        }
                                        i7 = 0;
                                        if (i8 == 0) {
                                        }
                                        i18 += i8;
                                        if (z) {
                                            break;
                                            break;
                                        } else {
                                            paint = paint;
                                            z = z;
                                        }
                                    }
                                    i8 = i9;
                                }
                                z = z;
                                c = 4;
                                if (i8 == 0) {
                                }
                                i18 += i8;
                                if (z) {
                                    break;
                                    break;
                                } else {
                                    paint = paint;
                                    z = z;
                                }
                            }
                            b31Var.c();
                        } else {
                            bArr3 = bArrC == null ? l : bArrC;
                        }
                        bArr2 = bArr3;
                        z = false;
                        while (true) {
                            i5 = b31Var.i(2);
                            if (i5 != 0) {
                                i8 = 1;
                                i7 = i5;
                            } else {
                                if (b31Var.h()) {
                                    i9 = b31Var.i(3) + 3;
                                    i7 = b31Var.i(2);
                                } else {
                                    if (b31Var.h()) {
                                        i8 = 1;
                                        c = 4;
                                    } else {
                                        i6 = b31Var.i(2);
                                        if (i6 != 0) {
                                            if (i6 != 1) {
                                                c = 4;
                                                i8 = 2;
                                            } else if (i6 != 2) {
                                                c = 4;
                                                z = z;
                                                i8 = b31Var.i(4) + 12;
                                                i7 = b31Var.i(2);
                                            } else if (i6 != 3) {
                                                z = z;
                                                c = 4;
                                            } else {
                                                i9 = b31Var.i(8) + 29;
                                                i7 = b31Var.i(2);
                                            }
                                            if (i8 == 0) {
                                            }
                                            i18 += i8;
                                            if (z) {
                                                break;
                                                break;
                                            } else {
                                                paint = paint;
                                                z = z;
                                            }
                                        } else {
                                            c = 4;
                                            z = true;
                                        }
                                        i7 = 0;
                                        i8 = 0;
                                        if (i8 == 0) {
                                        }
                                        i18 += i8;
                                        if (z) {
                                            break;
                                            break;
                                        } else {
                                            paint = paint;
                                            z = z;
                                        }
                                    }
                                    i7 = 0;
                                    if (i8 == 0) {
                                    }
                                    i18 += i8;
                                    if (z) {
                                        break;
                                        break;
                                    } else {
                                        paint = paint;
                                        z = z;
                                    }
                                }
                                i8 = i9;
                            }
                            z = z;
                            c = 4;
                            if (i8 == 0) {
                            }
                            i18 += i8;
                            if (z) {
                                break;
                                break;
                            } else {
                                paint = paint;
                                z = z;
                            }
                        }
                        b31Var.c();
                        break;
                    case 17:
                        byte[] bArr4 = i2 == 3 ? bArrC2 == null ? m : bArrC2 : null;
                        int i24 = i17;
                        while (true) {
                            int i25 = b31Var.i(i23);
                            if (i25 != 0) {
                                i10 = 1;
                            } else if (b31Var.h()) {
                                if (b31Var.h()) {
                                    int i26 = b31Var.i(i22);
                                    if (i26 == 0) {
                                        i10 = 1;
                                    } else if (i26 == 1) {
                                        i10 = i22;
                                    } else if (i26 == i22) {
                                        i11 = b31Var.i(i23) + 9;
                                        i12 = b31Var.i(i23);
                                    } else if (i26 != 3) {
                                        i24 = i24;
                                        i25 = i17;
                                        i10 = i25 == true ? 1 : 0;
                                        if (i10 != 0) {
                                            i13 = i22;
                                        } else {
                                            i13 = i22;
                                        }
                                        i18 += i10;
                                        if (i24 != 0) {
                                            break;
                                            break;
                                        }
                                        i22 = i13;
                                        i24 = i24;
                                        i23 = 4;
                                        i17 = 0;
                                    } else {
                                        i11 = b31Var.i(8) + 25;
                                        i12 = b31Var.i(i23);
                                    }
                                    i25 = i17;
                                    if (i10 != 0) {
                                        i13 = i22;
                                    } else {
                                        i13 = i22;
                                    }
                                    i18 += i10;
                                    if (i24 != 0) {
                                        break;
                                        break;
                                    }
                                    i22 = i13;
                                    i24 = i24;
                                    i23 = 4;
                                    i17 = 0;
                                } else {
                                    i11 = b31Var.i(i22) + i23;
                                    i12 = b31Var.i(i23);
                                }
                                int i27 = i12;
                                i10 = i11;
                                i25 = i27;
                            } else {
                                int i28 = b31Var.i(3);
                                if (i28 != 0) {
                                    i10 = i28 + 2;
                                    i25 = i17;
                                    if (i10 != 0 || paint == null) {
                                        i13 = i22;
                                    } else {
                                        if (bArr4 != null) {
                                            i25 = bArr4[i25];
                                        }
                                        paint.setColor(iArr[i25]);
                                        i13 = 2;
                                        canvas.drawRect(i18, i19, i18 + i10, i19 + 1, paint);
                                    }
                                    i18 += i10;
                                    if (i24 != 0) {
                                        break;
                                    }
                                    i22 = i13;
                                    i24 = i24;
                                    i23 = 4;
                                    i17 = 0;
                                } else {
                                    i24 = 1;
                                    i25 = i17;
                                    i10 = i25 == true ? 1 : 0;
                                    if (i10 != 0) {
                                        i13 = i22;
                                    } else {
                                        i13 = i22;
                                    }
                                    i18 += i10;
                                    if (i24 != 0) {
                                        break;
                                        break;
                                    }
                                    i22 = i13;
                                    i24 = i24;
                                    i23 = 4;
                                    i17 = 0;
                                }
                            }
                            i24 = i24;
                            if (i10 != 0) {
                                i13 = i22;
                            } else {
                                i13 = i22;
                            }
                            i18 += i10;
                            if (i24 != 0) {
                                break;
                                break;
                            }
                            i22 = i13;
                            i24 = i24;
                            i23 = 4;
                            i17 = 0;
                        }
                        b31Var.c();
                        break;
                    case 18:
                        int i29 = i17;
                        while (true) {
                            int i30 = b31Var.i(8);
                            if (i30 != 0) {
                                i14 = i29;
                                i15 = i21;
                            } else if (b31Var.h()) {
                                i14 = i29;
                                i15 = b31Var.i(7);
                                i30 = b31Var.i(8);
                            } else {
                                int i31 = b31Var.i(7);
                                if (i31 != 0) {
                                    i14 = i29;
                                    i15 = i31;
                                    i30 = i17;
                                } else {
                                    i14 = i21;
                                    i30 = i17;
                                    i15 = i30;
                                }
                            }
                            if (i15 == 0 || paint == null) {
                                i16 = i21;
                            } else {
                                paint.setColor(iArr[i30]);
                                i16 = i21;
                                canvas.drawRect(i18, i19, i18 + i15, i19 + 1, paint);
                            }
                            i18 += i15;
                            if (i14 != 0) {
                                break;
                            }
                            i21 = i16;
                            i29 = i14;
                        }
                        break;
                    default:
                        switch (i20) {
                            case 32:
                                bArrC3 = c(4, 4, b31Var);
                                break;
                            case 33:
                                bArrC = c(4, 8, b31Var);
                                break;
                            case 34:
                                bArrC2 = c(16, 8, b31Var);
                                break;
                        }
                        break;
                }
            } else {
                i19 += 2;
                i18 = i3;
            }
            i17 = 0;
        }
    }

    public static n33 p(b31 b31Var, int i2) {
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 8;
        int i9 = b31Var.i(8);
        b31Var.t(8);
        int i10 = 2;
        int i11 = i2 - 2;
        int i12 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrF = f();
        int[] iArrH = h();
        while (i11 > 0) {
            int i13 = b31Var.i(i8);
            int i14 = b31Var.i(i8);
            if ((i14 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (i14 & 64) != 0 ? iArrF : iArrH;
            }
            if ((i14 & 1) != 0) {
                i6 = b31Var.i(i8);
                i7 = b31Var.i(i8);
                i3 = b31Var.i(i8);
                i5 = b31Var.i(i8);
                i4 = i11 - 6;
            } else {
                int i15 = b31Var.i(6) << i10;
                int i16 = b31Var.i(4) << 4;
                i3 = b31Var.i(4) << 4;
                i4 = i11 - 4;
                i5 = b31Var.i(i10) << 6;
                i6 = i15;
                i7 = i16;
            }
            if (i6 == 0) {
                i7 = i12;
                i3 = i7;
                i5 = 255;
            }
            double d = i6;
            double d2 = i7 - 128;
            double d3 = i3 - 128;
            iArr[i13] = k((byte) (255 - (i5 & 255)), jya.h((int) ((1.402d * d2) + d), 0, 255), jya.h((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), jya.h((int) ((d3 * 1.772d) + d), 0, 255));
            i11 = i4;
            i12 = 0;
            i9 = i9;
            iArrH = iArrH;
            i8 = 8;
            i10 = 2;
        }
        return new n33(i9, iArr2, iArrF, iArrH);
    }

    public static o33 r(b31 b31Var, int i2) {
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 8;
        int i9 = b31Var.i(8);
        b31Var.t(8);
        int i10 = 2;
        int i11 = i2 - 2;
        int i12 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrG = g();
        int[] iArrI = i();
        while (i11 > 0) {
            int i13 = b31Var.i(i8);
            int i14 = b31Var.i(i8);
            if ((i14 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (i14 & 64) != 0 ? iArrG : iArrI;
            }
            if ((i14 & 1) != 0) {
                i6 = b31Var.i(i8);
                i7 = b31Var.i(i8);
                i3 = b31Var.i(i8);
                i5 = b31Var.i(i8);
                i4 = i11 - 6;
            } else {
                int i15 = b31Var.i(6) << i10;
                int i16 = b31Var.i(4) << 4;
                i3 = b31Var.i(4) << 4;
                i4 = i11 - 4;
                i5 = b31Var.i(i10) << 6;
                i6 = i15;
                i7 = i16;
            }
            if (i6 == 0) {
                i7 = i12;
                i3 = i7;
                i5 = 255;
            }
            double d = i6;
            double d2 = i7 - 128;
            double d3 = i3 - 128;
            iArr[i13] = l((byte) (255 - (i5 & 255)), iya.h((int) ((1.402d * d2) + d), 0, 255), iya.h((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), iya.h((int) ((d3 * 1.772d) + d), 0, 255));
            i11 = i4;
            i12 = 0;
            i9 = i9;
            iArrI = iArrI;
            i8 = 8;
            i10 = 2;
        }
        return new o33(i9, iArr2, iArrG, iArrI);
    }

    public static q33 s(b31 b31Var) {
        byte[] bArr;
        int i2 = b31Var.i(16);
        b31Var.t(4);
        int i3 = b31Var.i(2);
        boolean zH = b31Var.h();
        b31Var.t(1);
        byte[] bArr2 = jya.c;
        if (i3 != 1) {
            if (i3 == 0) {
                int i4 = b31Var.i(16);
                int i5 = b31Var.i(16);
                if (i4 > 0) {
                    bArr2 = new byte[i4];
                    b31Var.l(i4, bArr2);
                }
                if (i5 > 0) {
                    bArr = new byte[i5];
                    b31Var.l(i5, bArr);
                }
            }
            return new q33(i2, zH, bArr2, bArr);
        }
        b31Var.t(b31Var.i(8) * 16);
        bArr = bArr2;
        return new q33(i2, zH, bArr2, bArr);
    }

    public static r33 t(b31 b31Var) {
        byte[] bArr;
        int i2 = b31Var.i(16);
        b31Var.t(4);
        int i3 = b31Var.i(2);
        boolean zH = b31Var.h();
        b31Var.t(1);
        byte[] bArr2 = iya.f;
        if (i3 != 1) {
            if (i3 == 0) {
                int i4 = b31Var.i(16);
                int i5 = b31Var.i(16);
                if (i4 > 0) {
                    bArr2 = new byte[i4];
                    b31Var.l(i4, bArr2);
                }
                if (i5 > 0) {
                    bArr = new byte[i5];
                    b31Var.l(i5, bArr);
                }
            }
            return new r33(i2, zH, bArr2, bArr);
        }
        b31Var.t(b31Var.i(8) * 16);
        bArr = bArr2;
        return new r33(i2, zH, bArr2, bArr);
    }

    public void A(long j2) {
        this.b = Long.valueOf(j2);
    }

    public void B(int i2) {
        this.d = Integer.valueOf(i2);
    }

    public void C(String str) {
        this.e = str;
    }

    public i90 a() {
        String strConcat = ((Long) this.a) == null ? " requestTimeMs" : "";
        if (((Long) this.b) == null) {
            strConcat = strConcat.concat(" requestUptimeMs");
        }
        if (strConcat.isEmpty()) {
            return new i90(((Long) this.a).longValue(), ((Long) this.b).longValue(), (x60) this.c, (Integer) this.d, (String) this.e, (ArrayList) this.f, (QosTier) this.g);
        }
        j2b.h("Missing required properties:".concat(strConcat));
        return null;
    }

    public void d() {
        Set set = (Set) this.a;
        if (set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                sr8 sr8Var = (sr8) it.next();
                it.remove();
                sr8Var.c();
            }
            Unit unit = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    public void e() {
        ArrayList arrayList = (ArrayList) this.b;
        Set set = (Set) this.a;
        u(Integer.MIN_VALUE);
        ArrayList arrayList2 = (ArrayList) this.c;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onForgotten");
            try {
                for (int size = arrayList2.size() - 1; -1 < size; size--) {
                    Object obj = arrayList2.get(size);
                    if (obj instanceof sr8) {
                        set.remove(obj);
                        ((sr8) obj).d();
                    }
                }
                Unit unit = Unit.a;
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                sr8 sr8Var = (sr8) arrayList.get(i2);
                set.remove(sr8Var);
                sr8Var.a();
            }
            Unit unit2 = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:102:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:104:0x0303  */
    /* JADX WARN: Code duplicated, block: B:107:0x0318  */
    /* JADX WARN: Code duplicated, block: B:109:0x031d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0320  */
    /* JADX WARN: Code duplicated, block: B:112:0x0323  */
    /* JADX WARN: Code duplicated, block: B:114:0x0344  */
    /* JADX WARN: Code duplicated, block: B:118:0x0368  */
    /* JADX WARN: Code duplicated, block: B:120:0x036d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0375  */
    /* JADX WARN: Code duplicated, block: B:123:0x0378  */
    /* JADX WARN: Code duplicated, block: B:124:0x037f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0399  */
    /* JADX WARN: Code duplicated, block: B:87:0x0275  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ee  */
    @Override // defpackage.z1a
    public void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        int i4;
        ArrayList arrayList;
        SparseArray sparseArray;
        int i5;
        gx1 gx1Var;
        v33 v33Var;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        n33 n33Var;
        SparseArray sparseArray2;
        Canvas canvas;
        int i12;
        int i13;
        int i14;
        int i15;
        char c;
        char c2;
        int i16;
        int i17;
        int iKeyAt;
        x33 x33Var;
        int i18;
        q33 q33Var;
        q33 q33Var2;
        int i19;
        int i20;
        Paint paint;
        int i21;
        int[] iArr;
        v33 v33Var2;
        int i22;
        int i23;
        int i24;
        int i25;
        b31 b31Var = new b31(bArr, i2 + i3, 2, (byte) 0);
        b31Var.q(i2);
        Paint paint2 = (Paint) this.b;
        Canvas canvas2 = (Canvas) this.c;
        z33 z33Var = (z33) this.f;
        while (b31Var.b() >= 48 && b31Var.i(8) == 15) {
            int i26 = b31Var.i(8);
            int i27 = 16;
            int i28 = b31Var.i(16);
            int i29 = b31Var.i(16);
            int iF = b31Var.f() + i29;
            if (i29 * 8 > b31Var.b()) {
                te6.J0("Data field length exceeds limit");
                b31Var.t(b31Var.b());
            } else {
                int i30 = 4;
                switch (i26) {
                    case 16:
                        if (i28 == z33Var.a) {
                            s33 s33Var = (s33) z33Var.f4688i;
                            int i31 = 8;
                            b31Var.i(8);
                            int i32 = b31Var.i(4);
                            int i33 = b31Var.i(2);
                            b31Var.t(2);
                            int i34 = i29 - 2;
                            SparseArray sparseArray3 = new SparseArray();
                            while (i34 > 0) {
                                int i35 = b31Var.i(i31);
                                b31Var.t(i31);
                                i34 -= 6;
                                sparseArray3.put(i35, new t33(b31Var.i(16), b31Var.i(16)));
                                i31 = 8;
                            }
                            s33 s33Var2 = new s33(i32, i33, sparseArray3);
                            if (i33 != 0) {
                                z33Var.f4688i = s33Var2;
                                z33Var.c.clear();
                                z33Var.d.clear();
                                z33Var.e.clear();
                            } else if (s33Var != null && s33Var.a != i32) {
                                z33Var.f4688i = s33Var2;
                            }
                        }
                        break;
                    case 17:
                        s33 s33Var3 = (s33) z33Var.f4688i;
                        SparseArray sparseArray4 = z33Var.c;
                        if (i28 == z33Var.a && s33Var3 != null) {
                            int i36 = b31Var.i(8);
                            b31Var.t(4);
                            boolean zH = b31Var.h();
                            b31Var.t(3);
                            int i37 = b31Var.i(16);
                            int i38 = b31Var.i(16);
                            b31Var.i(3);
                            int i39 = b31Var.i(3);
                            b31Var.t(2);
                            int i40 = b31Var.i(8);
                            int i41 = b31Var.i(8);
                            int i42 = b31Var.i(4);
                            int i43 = b31Var.i(2);
                            b31Var.t(2);
                            int i44 = i29 - 10;
                            SparseArray sparseArray5 = new SparseArray();
                            while (i44 > 0) {
                                int i45 = b31Var.i(i27);
                                int i46 = b31Var.i(2);
                                b31Var.i(2);
                                int i47 = b31Var.i(12);
                                b31Var.t(i30);
                                int i48 = b31Var.i(12);
                                int i49 = i44 - 6;
                                if (i46 == 1 || i46 == 2) {
                                    b31Var.i(8);
                                    b31Var.i(8);
                                    i44 -= 8;
                                } else {
                                    i44 = i49;
                                }
                                sparseArray5.put(i45, new x33(i47, i48));
                                i30 = 4;
                                i27 = 16;
                            }
                            v33 v33Var3 = new v33(i36, zH, i37, i38, i39, i40, i41, i42, i43, sparseArray5);
                            if (s33Var3.b == 0 && (v33Var2 = (v33) sparseArray4.get(i36)) != null) {
                                SparseArray sparseArray6 = v33Var2.j;
                                for (int i50 = 0; i50 < sparseArray6.size(); i50++) {
                                    v33Var3.j.put(sparseArray6.keyAt(i50), (x33) sparseArray6.valueAt(i50));
                                }
                            }
                            sparseArray4.put(v33Var3.a, v33Var3);
                        }
                        break;
                    case 18:
                        if (i28 == z33Var.a) {
                            n33 n33VarP = p(b31Var, i29);
                            z33Var.d.put(n33VarP.a, n33VarP);
                        } else if (i28 == z33Var.b) {
                            n33 n33VarP2 = p(b31Var, i29);
                            z33Var.f.put(n33VarP2.a, n33VarP2);
                        }
                        break;
                    case 19:
                        if (i28 == z33Var.a) {
                            q33 q33VarS = s(b31Var);
                            z33Var.e.put(q33VarS.a, q33VarS);
                        } else if (i28 == z33Var.b) {
                            q33 q33VarS2 = s(b31Var);
                            z33Var.g.put(q33VarS2.a, q33VarS2);
                        }
                        break;
                    case 20:
                        if (i28 == z33Var.a) {
                            b31Var.t(4);
                            boolean zH2 = b31Var.h();
                            b31Var.t(3);
                            int i51 = b31Var.i(16);
                            int i52 = b31Var.i(16);
                            if (zH2) {
                                i24 = b31Var.i(16);
                                i22 = b31Var.i(16);
                                i25 = b31Var.i(16);
                                i23 = b31Var.i(16);
                            } else {
                                i22 = i51;
                                i23 = i52;
                                i24 = 0;
                                i25 = 0;
                            }
                            z33Var.f4687h = new p33(i51, i52, i24, i22, i25, i23);
                        }
                        break;
                }
                b31Var.u(iF - b31Var.f());
            }
        }
        s33 s33Var4 = (s33) z33Var.f4688i;
        if (s33Var4 == null) {
            gx1Var = new gx1(ImmutableList.of(), C.TIME_UNSET, C.TIME_UNSET);
        } else {
            p33 p33Var = (p33) z33Var.f4687h;
            if (p33Var == null) {
                p33Var = (p33) this.d;
            }
            Bitmap bitmap = (Bitmap) this.g;
            if (bitmap != null) {
                i4 = 1;
                if (p33Var.a + 1 != bitmap.getWidth() || p33Var.b + 1 != ((Bitmap) this.g).getHeight()) {
                }
                arrayList = new ArrayList();
                sparseArray = s33Var4.c;
                i5 = 0;
                while (i5 < sparseArray.size()) {
                    canvas2.save();
                    t33 t33Var = (t33) sparseArray.valueAt(i5);
                    v33Var = (v33) z33Var.c.get(sparseArray.keyAt(i5));
                    i6 = t33Var.a + p33Var.c;
                    i7 = t33Var.b + p33Var.e;
                    i8 = v33Var.c;
                    int i53 = v33Var.f;
                    i9 = v33Var.d;
                    i10 = i6 + i8;
                    SparseArray sparseArray7 = sparseArray;
                    i11 = i7 + i9;
                    int i54 = i5;
                    canvas2.clipRect(i6, i7, Math.min(i10, p33Var.d), Math.min(i11, p33Var.f));
                    n33Var = (n33) z33Var.d.get(i53);
                    if (n33Var == null && (n33Var = (n33) z33Var.f.get(i53)) == null) {
                        n33Var = (n33) this.e;
                    }
                    sparseArray2 = v33Var.j;
                    canvas = canvas2;
                    i12 = 0;
                    while (i12 < sparseArray2.size()) {
                        iKeyAt = sparseArray2.keyAt(i12);
                        SparseArray sparseArray8 = sparseArray2;
                        x33Var = (x33) sparseArray2.valueAt(i12);
                        i18 = i6;
                        q33Var = (q33) z33Var.e.get(iKeyAt);
                        if (q33Var == null) {
                            q33Var = (q33) z33Var.g.get(iKeyAt);
                        }
                        q33Var2 = q33Var;
                        if (q33Var2 != null) {
                            if (q33Var2.b) {
                                paint = null;
                            } else {
                                paint = (Paint) this.a;
                            }
                            Paint paint3 = paint;
                            int i55 = i12;
                            i21 = v33Var.e;
                            int i56 = i18 + x33Var.a;
                            int i57 = x33Var.b + i7;
                            if (i21 == 3) {
                                iArr = n33Var.d;
                            } else if (i21 == 2) {
                                iArr = n33Var.c;
                            } else {
                                iArr = n33Var.b;
                            }
                            i20 = i55;
                            int i58 = i8;
                            int[] iArr2 = iArr;
                            i19 = i58;
                            n(q33Var2.c, iArr2, i21, i56, i57, paint3, canvas);
                            n(q33Var2.d, iArr2, i21, i56, i57 + 1, paint3, canvas);
                        } else {
                            i19 = i8;
                            i20 = i12;
                        }
                        i12 = i20 + 1;
                        i6 = i18;
                        i9 = i9;
                        i8 = i19;
                        sparseArray2 = sparseArray8;
                        z33Var = z33Var;
                        arrayList = arrayList;
                    }
                    z33 z33Var2 = z33Var;
                    ArrayList arrayList2 = arrayList;
                    i13 = i6;
                    i14 = i8;
                    int i59 = i9;
                    if (v33Var.b) {
                        i16 = v33Var.e;
                        c = 3;
                        if (i16 == 3) {
                            i17 = n33Var.d[v33Var.g];
                            c2 = 2;
                        } else {
                            c2 = 2;
                            if (i16 == 2) {
                                i17 = n33Var.c[v33Var.f4344h];
                            } else {
                                i17 = n33Var.b[v33Var.f4345i];
                            }
                        }
                        paint2.setColor(i17);
                        i15 = i14;
                        canvas2 = canvas;
                        canvas2.drawRect(i13, i7, i10, i11, paint2);
                    } else {
                        i15 = i14;
                        canvas2 = canvas;
                        c = 3;
                        c2 = 2;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) this.g, i13, i7, i15, i59);
                    float f = p33Var.a;
                    float f2 = p33Var.b;
                    arrayList2.add(new ax1(null, null, null, bitmapCreateBitmap, i7 / f2, 0, 0, i13 / f, 0, Integer.MIN_VALUE, -3.4028235E38f, i15 / f, i59 / f2, false, -16777216, Integer.MIN_VALUE, 0.0f));
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    canvas2.restore();
                    i5 = i54 + 1;
                    arrayList = arrayList2;
                    sparseArray = sparseArray7;
                    z33Var = z33Var2;
                }
                gx1Var = new gx1(arrayList, C.TIME_UNSET, C.TIME_UNSET);
            } else {
                i4 = 1;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(p33Var.a + i4, p33Var.b + i4, Bitmap.Config.ARGB_8888);
            this.g = bitmapCreateBitmap2;
            canvas2.setBitmap(bitmapCreateBitmap2);
            arrayList = new ArrayList();
            sparseArray = s33Var4.c;
            i5 = 0;
            while (i5 < sparseArray.size()) {
                canvas2.save();
                t33 t33Var2 = (t33) sparseArray.valueAt(i5);
                v33Var = (v33) z33Var.c.get(sparseArray.keyAt(i5));
                i6 = t33Var2.a + p33Var.c;
                i7 = t33Var2.b + p33Var.e;
                i8 = v33Var.c;
                int i510 = v33Var.f;
                i9 = v33Var.d;
                i10 = i6 + i8;
                SparseArray sparseArray9 = sparseArray;
                i11 = i7 + i9;
                int i511 = i5;
                canvas2.clipRect(i6, i7, Math.min(i10, p33Var.d), Math.min(i11, p33Var.f));
                n33Var = (n33) z33Var.d.get(i510);
                if (n33Var == null) {
                    n33Var = (n33) this.e;
                }
                sparseArray2 = v33Var.j;
                canvas = canvas2;
                i12 = 0;
                while (i12 < sparseArray2.size()) {
                    iKeyAt = sparseArray2.keyAt(i12);
                    SparseArray sparseArray10 = sparseArray2;
                    x33Var = (x33) sparseArray2.valueAt(i12);
                    i18 = i6;
                    q33Var = (q33) z33Var.e.get(iKeyAt);
                    if (q33Var == null) {
                        q33Var = (q33) z33Var.g.get(iKeyAt);
                    }
                    q33Var2 = q33Var;
                    if (q33Var2 != null) {
                        if (q33Var2.b) {
                            paint = null;
                        } else {
                            paint = (Paint) this.a;
                        }
                        Paint paint4 = paint;
                        int i512 = i12;
                        i21 = v33Var.e;
                        int i513 = i18 + x33Var.a;
                        int i514 = x33Var.b + i7;
                        if (i21 == 3) {
                            iArr = n33Var.d;
                        } else if (i21 == 2) {
                            iArr = n33Var.c;
                        } else {
                            iArr = n33Var.b;
                        }
                        i20 = i512;
                        int i515 = i8;
                        int[] iArr3 = iArr;
                        i19 = i515;
                        n(q33Var2.c, iArr3, i21, i513, i514, paint4, canvas);
                        n(q33Var2.d, iArr3, i21, i513, i514 + 1, paint4, canvas);
                    } else {
                        i19 = i8;
                        i20 = i12;
                    }
                    i12 = i20 + 1;
                    i6 = i18;
                    i9 = i9;
                    i8 = i19;
                    sparseArray2 = sparseArray10;
                    z33Var = z33Var;
                    arrayList = arrayList;
                }
                z33 z33Var3 = z33Var;
                ArrayList arrayList3 = arrayList;
                i13 = i6;
                i14 = i8;
                int i516 = i9;
                if (v33Var.b) {
                    i16 = v33Var.e;
                    c = 3;
                    if (i16 == 3) {
                        i17 = n33Var.d[v33Var.g];
                        c2 = 2;
                    } else {
                        c2 = 2;
                        if (i16 == 2) {
                            i17 = n33Var.c[v33Var.f4344h];
                        } else {
                            i17 = n33Var.b[v33Var.f4345i];
                        }
                    }
                    paint2.setColor(i17);
                    i15 = i14;
                    canvas2 = canvas;
                    canvas2.drawRect(i13, i7, i10, i11, paint2);
                } else {
                    i15 = i14;
                    canvas2 = canvas;
                    c = 3;
                    c2 = 2;
                }
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((Bitmap) this.g, i13, i7, i15, i516);
                float f3 = p33Var.a;
                float f4 = p33Var.b;
                arrayList3.add(new ax1(null, null, null, bitmapCreateBitmap3, i7 / f4, 0, 0, i13 / f3, 0, Integer.MIN_VALUE, -3.4028235E38f, i15 / f3, i516 / f4, false, -16777216, Integer.MIN_VALUE, 0.0f));
                canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas2.restore();
                i5 = i511 + 1;
                arrayList = arrayList3;
                sparseArray = sparseArray9;
                z33Var = z33Var3;
            }
            gx1Var = new gx1(arrayList, C.TIME_UNSET, C.TIME_UNSET);
        }
        xo1Var.accept(gx1Var);
    }

    @Override // defpackage.z1a
    public int q() {
        return 2;
    }

    @Override // defpackage.z1a
    public void reset() {
        z33 z33Var = (z33) this.f;
        z33Var.c.clear();
        z33Var.d.clear();
        z33Var.e.clear();
        z33Var.f.clear();
        z33Var.g.clear();
        z33Var.f4687h = null;
        z33Var.f4688i = null;
    }

    public void u(int i2) {
        int i3;
        int i4;
        hr6 hr6Var = (hr6) this.g;
        ArrayList arrayList = (ArrayList) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        int i5 = 0;
        ArrayList arrayListK = null;
        int i6 = 0;
        hr6 hr6Var2 = null;
        hr6 hr6Var3 = null;
        while (i6 < hr6Var.b) {
            if (i2 <= hr6Var.b(i6)) {
                Object objRemove = arrayList.remove(i6);
                int iC = hr6Var.c(i6);
                int iC2 = ((hr6) this.f).c(i6);
                if (arrayListK == null) {
                    arrayListK = cd1.k(objRemove);
                    hr6Var3 = new hr6();
                    hr6Var3.a(iC);
                    hr6Var2 = new hr6();
                    hr6Var2.a(iC2);
                } else {
                    hr6Var2.getClass();
                    hr6Var3.getClass();
                    arrayListK.add(objRemove);
                    hr6Var3.a(iC);
                    hr6Var2.a(iC2);
                }
            } else {
                i6++;
            }
        }
        if (arrayListK != null) {
            hr6Var2.getClass();
            hr6Var3.getClass();
            int size = arrayListK.size() - 1;
            while (i5 < size) {
                int i7 = i5 + 1;
                int size2 = arrayListK.size();
                for (int i8 = i7; i8 < size2; i8++) {
                    int iB = hr6Var3.b(i5);
                    int iB2 = hr6Var3.b(i8);
                    if (iB < iB2 || (iB2 == iB && hr6Var2.b(i5) < hr6Var2.b(i8))) {
                        Object obj = arrayListK.get(i5);
                        arrayListK.set(i5, arrayListK.get(i8));
                        arrayListK.set(i8, obj);
                        int iB3 = hr6Var2.b(i5);
                        int iB4 = hr6Var2.b(i8);
                        if (i5 < 0 || i5 >= (i3 = hr6Var2.b)) {
                            l2c.i("Index must be between 0 and size");
                            return;
                        }
                        int[] iArr = hr6Var2.a;
                        int i9 = iArr[i5];
                        iArr[i5] = iB4;
                        if (i8 < 0 || i8 >= i3) {
                            l2c.i("Index must be between 0 and size");
                            return;
                        }
                        int i10 = iArr[i8];
                        iArr[i8] = iB3;
                        int iB5 = hr6Var3.b(i5);
                        int iB6 = hr6Var3.b(i8);
                        if (i5 < 0 || i5 >= (i4 = hr6Var3.b)) {
                            l2c.i("Index must be between 0 and size");
                            return;
                        }
                        int[] iArr2 = hr6Var3.a;
                        int i11 = iArr2[i5];
                        iArr2[i5] = iB6;
                        if (i8 < 0 || i8 >= i4) {
                            l2c.i("Index must be between 0 and size");
                            return;
                        } else {
                            int i12 = iArr2[i8];
                            iArr2[i8] = iB5;
                        }
                    }
                }
                i5 = i7;
            }
            ((ArrayList) this.c).addAll(arrayListK);
        }
    }

    public void v(sr8 sr8Var, int i2, int i3, int i4) {
        u(i2);
        if (i4 < 0 || i4 >= i2) {
            ((ArrayList) this.c).add(sr8Var);
            return;
        }
        ((ArrayList) this.e).add(sr8Var);
        ((hr6) this.f).a(i3);
        ((hr6) this.g).a(i4);
    }

    public void w(x60 x60Var) {
        this.c = x60Var;
    }

    public void x(ArrayList arrayList) {
        this.f = arrayList;
    }

    public void y(QosTier qosTier) {
        this.g = qosTier;
    }

    public void z(long j2) {
        this.a = Long.valueOf(j2);
    }
}
