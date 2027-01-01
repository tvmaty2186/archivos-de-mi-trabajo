package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m33 extends vl9 {
    public final /* synthetic */ int m;
    public final Object n;

    public m33(List list) {
        this.m = 0;
        byte[] bArr = (byte[]) list.get(0);
        int length = bArr.length;
        int i2 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
        int i3 = (bArr[3] & 255) | ((bArr[2] & 255) << 8);
        kfa kfaVar = new kfa();
        Paint paint = new Paint();
        kfaVar.a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        kfaVar.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        kfaVar.c = new Canvas();
        kfaVar.d = new p33(719, 575, 0, 719, 0, 575);
        kfaVar.e = new o33(0, new int[]{0, -1, -16777216, -8421505}, kfa.g(), kfa.i());
        kfaVar.f = new z33(i2, i3, 1);
        this.n = kfaVar;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x033c  */
    /* JADX WARN: Code duplicated, block: B:128:0x039d  */
    /* JADX WARN: Code duplicated, block: B:130:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:135:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:137:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:140:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:144:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x0409  */
    /* JADX WARN: Code duplicated, block: B:151:0x0426  */
    /* JADX WARN: Code duplicated, block: B:153:0x042b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0433  */
    /* JADX WARN: Code duplicated, block: B:156:0x0436  */
    /* JADX WARN: Code duplicated, block: B:157:0x043d  */
    /* JADX WARN: Code duplicated, block: B:159:0x045c  */
    @Override // defpackage.vl9
    public final l1a b(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
        int i3;
        ArrayList arrayList;
        SparseArray sparseArray;
        int i4;
        List listUnmodifiableList;
        w33 w33Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        o33 o33Var;
        SparseArray sparseArray2;
        Canvas canvas;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        char c;
        int i16;
        char c2;
        int i17;
        int iKeyAt;
        y33 y33Var;
        int i18;
        r33 r33Var;
        r33 r33Var2;
        int i19;
        int i20;
        int i21;
        Paint paint;
        int i22;
        int[] iArr;
        w33 w33Var2;
        int i23;
        int i24;
        int i25;
        int i26;
        bx1 bx1VarA;
        int i27 = this.m;
        Object obj = this.n;
        int i28 = 8;
        switch (i27) {
            case 0:
                kfa kfaVar = (kfa) obj;
                if (z) {
                    z33 z33Var = (z33) kfaVar.f;
                    z33Var.c.clear();
                    z33Var.d.clear();
                    z33Var.e.clear();
                    z33Var.f.clear();
                    z33Var.g.clear();
                    z33Var.f4687h = null;
                    z33Var.f4688i = null;
                }
                Paint paint2 = (Paint) kfaVar.b;
                Canvas canvas2 = (Canvas) kfaVar.c;
                z33 z33Var2 = (z33) kfaVar.f;
                int i29 = 3;
                b31 b31Var = new b31(bArr, i2, 3, (byte) 0);
                while (b31Var.b() >= 48 && b31Var.i(i28) == 15) {
                    int i30 = b31Var.i(i28);
                    int i31 = 16;
                    int i32 = b31Var.i(16);
                    int i33 = b31Var.i(16);
                    int iF = b31Var.f() + i33;
                    if (i33 * 8 > b31Var.b()) {
                        hw6.u0();
                        b31Var.t(b31Var.b());
                    } else {
                        int i34 = 4;
                        switch (i30) {
                            case 16:
                                if (i32 == z33Var2.a) {
                                    s33 s33Var = (s33) z33Var2.f4688i;
                                    int i35 = 8;
                                    b31Var.i(8);
                                    int i36 = b31Var.i(4);
                                    int i37 = b31Var.i(2);
                                    b31Var.t(2);
                                    int i38 = i33 - 2;
                                    SparseArray sparseArray3 = new SparseArray();
                                    while (i38 > 0) {
                                        int i39 = b31Var.i(i35);
                                        b31Var.t(i35);
                                        i38 -= 6;
                                        sparseArray3.put(i39, new u33(b31Var.i(16), b31Var.i(16)));
                                        i35 = 8;
                                    }
                                    s33 s33Var2 = new s33(i36, i37, sparseArray3);
                                    if (i37 != 0) {
                                        z33Var2.f4688i = s33Var2;
                                        z33Var2.c.clear();
                                        z33Var2.d.clear();
                                        z33Var2.e.clear();
                                    } else if (s33Var != null && s33Var.a != i36) {
                                        z33Var2.f4688i = s33Var2;
                                    }
                                }
                                break;
                            case 17:
                                s33 s33Var3 = (s33) z33Var2.f4688i;
                                SparseArray sparseArray4 = z33Var2.c;
                                if (i32 == z33Var2.a && s33Var3 != null) {
                                    int i40 = b31Var.i(i28);
                                    b31Var.t(4);
                                    boolean zH = b31Var.h();
                                    b31Var.t(i29);
                                    int i41 = b31Var.i(16);
                                    int i42 = b31Var.i(16);
                                    b31Var.i(i29);
                                    int i43 = b31Var.i(i29);
                                    b31Var.t(2);
                                    int i44 = b31Var.i(i28);
                                    int i45 = b31Var.i(i28);
                                    int i46 = b31Var.i(4);
                                    int i47 = b31Var.i(2);
                                    b31Var.t(2);
                                    int i48 = i33 - 10;
                                    SparseArray sparseArray5 = new SparseArray();
                                    while (i48 > 0) {
                                        int i49 = b31Var.i(i31);
                                        int i50 = b31Var.i(2);
                                        b31Var.i(2);
                                        int i51 = b31Var.i(12);
                                        b31Var.t(i34);
                                        int i52 = b31Var.i(12);
                                        int i53 = i48 - 6;
                                        if (i50 == 1 || i50 == 2) {
                                            b31Var.i(8);
                                            b31Var.i(8);
                                            i48 -= 8;
                                        } else {
                                            i48 = i53;
                                        }
                                        sparseArray5.put(i49, new y33(i51, i52));
                                        i31 = 16;
                                        i34 = 4;
                                    }
                                    w33 w33Var3 = new w33(i40, zH, i41, i42, i43, i44, i45, i46, i47, sparseArray5);
                                    if (s33Var3.b == 0 && (w33Var2 = (w33) sparseArray4.get(i40)) != null) {
                                        SparseArray sparseArray6 = w33Var2.j;
                                        for (int i54 = 0; i54 < sparseArray6.size(); i54++) {
                                            w33Var3.j.put(sparseArray6.keyAt(i54), (y33) sparseArray6.valueAt(i54));
                                        }
                                    }
                                    sparseArray4.put(w33Var3.a, w33Var3);
                                }
                                break;
                            case 18:
                                if (i32 == z33Var2.a) {
                                    o33 o33VarR = kfa.r(b31Var, i33);
                                    z33Var2.d.put(o33VarR.a, o33VarR);
                                } else if (i32 == z33Var2.b) {
                                    o33 o33VarR2 = kfa.r(b31Var, i33);
                                    z33Var2.f.put(o33VarR2.a, o33VarR2);
                                }
                                break;
                            case 19:
                                if (i32 == z33Var2.a) {
                                    r33 r33VarT = kfa.t(b31Var);
                                    z33Var2.e.put(r33VarT.a, r33VarT);
                                } else if (i32 == z33Var2.b) {
                                    r33 r33VarT2 = kfa.t(b31Var);
                                    z33Var2.g.put(r33VarT2.a, r33VarT2);
                                }
                                break;
                            case 20:
                                if (i32 == z33Var2.a) {
                                    b31Var.t(4);
                                    boolean zH2 = b31Var.h();
                                    b31Var.t(i29);
                                    int i55 = b31Var.i(16);
                                    int i56 = b31Var.i(16);
                                    if (zH2) {
                                        int i57 = b31Var.i(16);
                                        int i58 = b31Var.i(16);
                                        int i59 = b31Var.i(16);
                                        i25 = i57;
                                        i24 = b31Var.i(16);
                                        i23 = i58;
                                        i26 = i59;
                                    } else {
                                        i23 = i55;
                                        i24 = i56;
                                        i25 = 0;
                                        i26 = 0;
                                    }
                                    z33Var2.f4687h = new p33(i55, i56, i25, i23, i26, i24);
                                }
                                break;
                        }
                        b31Var.u(iF - b31Var.f());
                    }
                    i28 = 8;
                    i29 = 3;
                }
                s33 s33Var4 = (s33) z33Var2.f4688i;
                if (s33Var4 == null) {
                    listUnmodifiableList = Collections.EMPTY_LIST;
                } else {
                    p33 p33Var = (p33) z33Var2.f4687h;
                    if (p33Var == null) {
                        p33Var = (p33) kfaVar.d;
                    }
                    Bitmap bitmap = (Bitmap) kfaVar.g;
                    if (bitmap != null) {
                        i3 = 1;
                        if (p33Var.a + 1 != bitmap.getWidth() || p33Var.b + 1 != ((Bitmap) kfaVar.g).getHeight()) {
                        }
                        arrayList = new ArrayList();
                        sparseArray = s33Var4.c;
                        i4 = 0;
                        while (i4 < sparseArray.size()) {
                            canvas2.save();
                            u33 u33Var = (u33) sparseArray.valueAt(i4);
                            w33Var = (w33) z33Var2.c.get(sparseArray.keyAt(i4));
                            i5 = u33Var.a + p33Var.c;
                            i6 = u33Var.b + p33Var.e;
                            i7 = w33Var.c;
                            int i60 = w33Var.f;
                            int i61 = w33Var.d;
                            i8 = i5 + i7;
                            SparseArray sparseArray7 = sparseArray;
                            int i62 = i4;
                            i9 = i6 + i61;
                            canvas2.clipRect(i5, i6, Math.min(i8, p33Var.d), Math.min(i9, p33Var.f));
                            o33Var = (o33) z33Var2.d.get(i60);
                            if (o33Var == null && (o33Var = (o33) z33Var2.f.get(i60)) == null) {
                                o33Var = (o33) kfaVar.e;
                            }
                            sparseArray2 = w33Var.j;
                            canvas = canvas2;
                            i10 = 0;
                            while (i10 < sparseArray2.size()) {
                                iKeyAt = sparseArray2.keyAt(i10);
                                SparseArray sparseArray8 = sparseArray2;
                                y33Var = (y33) sparseArray2.valueAt(i10);
                                i18 = i5;
                                r33Var = (r33) z33Var2.e.get(iKeyAt);
                                if (r33Var == null) {
                                    r33Var = (r33) z33Var2.g.get(iKeyAt);
                                }
                                r33Var2 = r33Var;
                                if (r33Var2 != null) {
                                    if (r33Var2.b) {
                                        paint = null;
                                    } else {
                                        paint = (Paint) kfaVar.a;
                                    }
                                    int i63 = i10;
                                    i22 = w33Var.e;
                                    int i64 = i18 + y33Var.a;
                                    int i65 = i6 + y33Var.b;
                                    if (i22 == 3) {
                                        iArr = o33Var.d;
                                    } else if (i22 == 2) {
                                        iArr = o33Var.c;
                                    } else {
                                        iArr = o33Var.b;
                                    }
                                    i20 = i63;
                                    i21 = i18;
                                    int i66 = i7;
                                    int[] iArr2 = iArr;
                                    i19 = i66;
                                    kfa.o(r33Var2.c, iArr2, i22, i64, i65, paint, canvas);
                                    kfa.o(r33Var2.d, iArr2, i22, i64, i65 + 1, paint, canvas);
                                } else {
                                    i19 = i7;
                                    i20 = i10;
                                    i21 = i18;
                                }
                                i10 = i20 + 1;
                                i5 = i21;
                                i7 = i19;
                                sparseArray2 = sparseArray8;
                                z33Var2 = z33Var2;
                            }
                            z33 z33Var3 = z33Var2;
                            i11 = i5;
                            i12 = i7;
                            if (w33Var.b) {
                                i16 = w33Var.e;
                                if (i16 == 3) {
                                    i17 = o33Var.d[w33Var.g];
                                    c2 = 2;
                                } else {
                                    c2 = 2;
                                    if (i16 == 2) {
                                        i17 = o33Var.c[w33Var.f4447h];
                                    } else {
                                        i17 = o33Var.b[w33Var.f4448i];
                                    }
                                }
                                paint2.setColor(i17);
                                float f = i9;
                                i14 = i12;
                                i13 = i6;
                                c = c2;
                                canvas2 = canvas;
                                i15 = 0;
                                canvas2.drawRect(i11, i6, i8, f, paint2);
                            } else {
                                i13 = i6;
                                i14 = i12;
                                canvas2 = canvas;
                                i15 = 0;
                                c = 2;
                            }
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) kfaVar.g, i11, i13, i14, i61);
                            float f2 = p33Var.a;
                            float f3 = i11 / f2;
                            float f4 = p33Var.b;
                            arrayList.add(new bx1(null, null, null, bitmapCreateBitmap, i13 / f4, 0, 0, f3, 0, Integer.MIN_VALUE, -3.4028235E38f, i14 / f2, i61 / f4, false, -16777216, Integer.MIN_VALUE, 0.0f));
                            canvas2.drawColor(i15, PorterDuff.Mode.CLEAR);
                            canvas2.restore();
                            i4 = i62 + 1;
                            sparseArray = sparseArray7;
                            z33Var2 = z33Var3;
                        }
                        listUnmodifiableList = Collections.unmodifiableList(arrayList);
                    } else {
                        i3 = 1;
                    }
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(p33Var.a + i3, p33Var.b + i3, Bitmap.Config.ARGB_8888);
                    kfaVar.g = bitmapCreateBitmap2;
                    canvas2.setBitmap(bitmapCreateBitmap2);
                    arrayList = new ArrayList();
                    sparseArray = s33Var4.c;
                    i4 = 0;
                    while (i4 < sparseArray.size()) {
                        canvas2.save();
                        u33 u33Var2 = (u33) sparseArray.valueAt(i4);
                        w33Var = (w33) z33Var2.c.get(sparseArray.keyAt(i4));
                        i5 = u33Var2.a + p33Var.c;
                        i6 = u33Var2.b + p33Var.e;
                        i7 = w33Var.c;
                        int i67 = w33Var.f;
                        int i68 = w33Var.d;
                        i8 = i5 + i7;
                        SparseArray sparseArray9 = sparseArray;
                        int i69 = i4;
                        i9 = i6 + i68;
                        canvas2.clipRect(i5, i6, Math.min(i8, p33Var.d), Math.min(i9, p33Var.f));
                        o33Var = (o33) z33Var2.d.get(i67);
                        if (o33Var == null) {
                            o33Var = (o33) kfaVar.e;
                        }
                        sparseArray2 = w33Var.j;
                        canvas = canvas2;
                        i10 = 0;
                        while (i10 < sparseArray2.size()) {
                            iKeyAt = sparseArray2.keyAt(i10);
                            SparseArray sparseArray10 = sparseArray2;
                            y33Var = (y33) sparseArray2.valueAt(i10);
                            i18 = i5;
                            r33Var = (r33) z33Var2.e.get(iKeyAt);
                            if (r33Var == null) {
                                r33Var = (r33) z33Var2.g.get(iKeyAt);
                            }
                            r33Var2 = r33Var;
                            if (r33Var2 != null) {
                                if (r33Var2.b) {
                                    paint = null;
                                } else {
                                    paint = (Paint) kfaVar.a;
                                }
                                int i610 = i10;
                                i22 = w33Var.e;
                                int i611 = i18 + y33Var.a;
                                int i612 = i6 + y33Var.b;
                                if (i22 == 3) {
                                    iArr = o33Var.d;
                                } else if (i22 == 2) {
                                    iArr = o33Var.c;
                                } else {
                                    iArr = o33Var.b;
                                }
                                i20 = i610;
                                i21 = i18;
                                int i613 = i7;
                                int[] iArr3 = iArr;
                                i19 = i613;
                                kfa.o(r33Var2.c, iArr3, i22, i611, i612, paint, canvas);
                                kfa.o(r33Var2.d, iArr3, i22, i611, i612 + 1, paint, canvas);
                            } else {
                                i19 = i7;
                                i20 = i10;
                                i21 = i18;
                            }
                            i10 = i20 + 1;
                            i5 = i21;
                            i7 = i19;
                            sparseArray2 = sparseArray10;
                            z33Var2 = z33Var2;
                        }
                        z33 z33Var4 = z33Var2;
                        i11 = i5;
                        i12 = i7;
                        if (w33Var.b) {
                            i16 = w33Var.e;
                            if (i16 == 3) {
                                i17 = o33Var.d[w33Var.g];
                                c2 = 2;
                            } else {
                                c2 = 2;
                                if (i16 == 2) {
                                    i17 = o33Var.c[w33Var.f4447h];
                                } else {
                                    i17 = o33Var.b[w33Var.f4448i];
                                }
                            }
                            paint2.setColor(i17);
                            float f5 = i9;
                            i14 = i12;
                            i13 = i6;
                            c = c2;
                            canvas2 = canvas;
                            i15 = 0;
                            canvas2.drawRect(i11, i6, i8, f5, paint2);
                        } else {
                            i13 = i6;
                            i14 = i12;
                            canvas2 = canvas;
                            i15 = 0;
                            c = 2;
                        }
                        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((Bitmap) kfaVar.g, i11, i13, i14, i68);
                        float f6 = p33Var.a;
                        float f7 = i11 / f6;
                        float f8 = p33Var.b;
                        arrayList.add(new bx1(null, null, null, bitmapCreateBitmap3, i13 / f8, 0, 0, f7, 0, Integer.MIN_VALUE, -3.4028235E38f, i14 / f6, i68 / f8, false, -16777216, Integer.MIN_VALUE, 0.0f));
                        canvas2.drawColor(i15, PorterDuff.Mode.CLEAR);
                        canvas2.restore();
                        i4 = i69 + 1;
                        sparseArray = sparseArray9;
                        z33Var2 = z33Var4;
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                }
                m80 m80Var = new m80();
                m80Var.a = listUnmodifiableList;
                return m80Var;
            default:
                hl7 hl7Var = (hl7) obj;
                hl7Var.y(bArr, i2);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    if (hl7Var.a() <= 0) {
                        return new k31(arrayList2);
                    }
                    if (hl7Var.a() < 8) {
                        throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
                    }
                    int iD = hl7Var.d();
                    if (hl7Var.d() == 1987343459) {
                        int i70 = iD - 8;
                        CharSequence charSequenceF = null;
                        zw1 zw1VarB = null;
                        while (i70 > 0) {
                            if (i70 < 8) {
                                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
                            }
                            int iD2 = hl7Var.d();
                            int iD3 = hl7Var.d();
                            int i71 = iD2 - 8;
                            byte[] bArr2 = hl7Var.a;
                            int i72 = hl7Var.b;
                            int i73 = iya.a;
                            String str = new String(bArr2, i72, i71, w51.c);
                            hl7Var.B(i71);
                            i70 = (i70 - 8) - i71;
                            if (iD3 == 1937011815) {
                                orb orbVar = new orb();
                                qrb.e(str, orbVar);
                                zw1VarB = orbVar.b();
                            } else if (iD3 == 1885436268) {
                                charSequenceF = qrb.f(null, str.trim(), Collections.EMPTY_LIST);
                            }
                        }
                        if (charSequenceF == null) {
                            charSequenceF = "";
                        }
                        if (zw1VarB != null) {
                            zw1VarB.a = charSequenceF;
                            bx1VarA = zw1VarB.a();
                        } else {
                            Pattern pattern = qrb.a;
                            orb orbVar2 = new orb();
                            orbVar2.c = charSequenceF;
                            bx1VarA = orbVar2.b().a();
                        }
                        arrayList2.add(bx1VarA);
                    } else {
                        hl7Var.B(iD - 8);
                    }
                }
                break;
        }
    }

    public m33() {
        this.m = 1;
        this.n = new hl7();
    }
}
