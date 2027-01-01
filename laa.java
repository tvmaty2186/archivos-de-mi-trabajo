package defpackage;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class laa extends ue0 {
    public final StringBuilder D;
    public final RectF E;
    public final Matrix F;
    public final vm5 G;
    public final vm5 H;
    public final HashMap I;
    public final w06 J;
    public final ArrayList K;
    public final rd1 L;
    public final b M;
    public final v16 N;
    public final TextRangeUnits O;
    public final rd1 P;
    public hza Q;
    public final rd1 R;
    public hza S;
    public final pq3 T;
    public hza U;
    public final pq3 V;
    public hza W;
    public final rd1 X;
    public hza Y;
    public hza Z;
    public final rd1 a0;
    public final rd1 b0;
    public final rd1 c0;

    public laa(b bVar, co5 co5Var) {
        ve9 ve9Var;
        ve9 ve9Var2;
        wm wmVar;
        ve9 ve9Var3;
        wm wmVar2;
        ve9 ve9Var4;
        wm wmVar3;
        x72 x72Var;
        wm wmVar4;
        x72 x72Var2;
        xm xmVar;
        x72 x72Var3;
        xm xmVar2;
        x72 x72Var4;
        wm wmVar5;
        x72 x72Var5;
        wm wmVar6;
        super(bVar, co5Var);
        this.D = new StringBuilder(2);
        this.E = new RectF();
        this.F = new Matrix();
        vm5 vm5Var = new vm5(1, 1);
        vm5Var.setStyle(Paint.Style.FILL);
        this.G = vm5Var;
        vm5 vm5Var2 = new vm5(1, 2);
        vm5Var2.setStyle(Paint.Style.STROKE);
        this.H = vm5Var2;
        this.I = new HashMap();
        this.J = new w06();
        this.K = new ArrayList();
        this.O = TextRangeUnits.INDEX;
        this.M = bVar;
        this.N = co5Var.b;
        rd1 rd1Var = new rd1((List) co5Var.q.b, 2);
        this.L = rd1Var;
        rd1Var.a(this);
        d(rd1Var);
        j8c j8cVar = co5Var.r;
        if (j8cVar != null && (x72Var5 = (x72) j8cVar.a) != null && (wmVar6 = (wm) x72Var5.b) != null) {
            re0 re0VarC = wmVar6.c();
            this.P = (rd1) re0VarC;
            re0VarC.a(this);
            d(re0VarC);
        }
        if (j8cVar != null && (x72Var4 = (x72) j8cVar.a) != null && (wmVar5 = (wm) x72Var4.c) != null) {
            re0 re0VarC2 = wmVar5.c();
            this.R = (rd1) re0VarC2;
            re0VarC2.a(this);
            d(re0VarC2);
        }
        if (j8cVar != null && (x72Var3 = (x72) j8cVar.a) != null && (xmVar2 = (xm) x72Var3.d) != null) {
            pq3 pq3VarC = xmVar2.c();
            this.T = pq3VarC;
            pq3VarC.a(this);
            d(pq3VarC);
        }
        if (j8cVar != null && (x72Var2 = (x72) j8cVar.a) != null && (xmVar = (xm) x72Var2.e) != null) {
            pq3 pq3VarC2 = xmVar.c();
            this.V = pq3VarC2;
            pq3VarC2.a(this);
            d(pq3VarC2);
        }
        if (j8cVar != null && (x72Var = (x72) j8cVar.a) != null && (wmVar4 = (wm) x72Var.f) != null) {
            re0 re0VarC3 = wmVar4.c();
            this.X = (rd1) re0VarC3;
            re0VarC3.a(this);
            d(re0VarC3);
        }
        if (j8cVar != null && (ve9Var4 = (ve9) j8cVar.b) != null && (wmVar3 = (wm) ve9Var4.b) != null) {
            re0 re0VarC4 = wmVar3.c();
            this.a0 = (rd1) re0VarC4;
            re0VarC4.a(this);
            d(re0VarC4);
        }
        if (j8cVar != null && (ve9Var3 = (ve9) j8cVar.b) != null && (wmVar2 = (wm) ve9Var3.c) != null) {
            re0 re0VarC5 = wmVar2.c();
            this.b0 = (rd1) re0VarC5;
            re0VarC5.a(this);
            d(re0VarC5);
        }
        if (j8cVar != null && (ve9Var2 = (ve9) j8cVar.b) != null && (wmVar = (wm) ve9Var2.d) != null) {
            re0 re0VarC6 = wmVar.c();
            this.c0 = (rd1) re0VarC6;
            re0VarC6.a(this);
            d(re0VarC6);
        }
        if (j8cVar == null || (ve9Var = (ve9) j8cVar.b) == null) {
            return;
        }
        this.O = (TextRangeUnits) ve9Var.e;
    }

    public static void s(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void t(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // defpackage.ue0, defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        super.b(rectF, matrix, z);
        v16 v16Var = this.N;
        rectF.set(0.0f, 0.0f, v16Var.k.width(), v16Var.k.height());
    }

    @Override // defpackage.ue0, defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        super.c(j72Var, obj);
        PointF pointF = q26.a;
        if (obj == 1) {
            hza hzaVar = this.Q;
            if (hzaVar != null) {
                n(hzaVar);
            }
            hza hzaVar2 = new hza(j72Var, null);
            this.Q = hzaVar2;
            hzaVar2.a(this);
            d(this.Q);
            return;
        }
        if (obj == 2) {
            hza hzaVar3 = this.S;
            if (hzaVar3 != null) {
                n(hzaVar3);
            }
            hza hzaVar4 = new hza(j72Var, null);
            this.S = hzaVar4;
            hzaVar4.a(this);
            d(this.S);
            return;
        }
        if (obj == q26.n) {
            hza hzaVar5 = this.U;
            if (hzaVar5 != null) {
                n(hzaVar5);
            }
            hza hzaVar6 = new hza(j72Var, null);
            this.U = hzaVar6;
            hzaVar6.a(this);
            d(this.U);
            return;
        }
        if (obj == q26.o) {
            hza hzaVar7 = this.W;
            if (hzaVar7 != null) {
                n(hzaVar7);
            }
            hza hzaVar8 = new hza(j72Var, null);
            this.W = hzaVar8;
            hzaVar8.a(this);
            d(this.W);
            return;
        }
        if (obj == q26.A) {
            hza hzaVar9 = this.Y;
            if (hzaVar9 != null) {
                n(hzaVar9);
            }
            hza hzaVar10 = new hza(j72Var, null);
            this.Y = hzaVar10;
            hzaVar10.a(this);
            d(this.Y);
            return;
        }
        if (obj != q26.H) {
            if (obj == q26.J) {
                rd1 rd1Var = this.L;
                rd1Var.getClass();
                rd1Var.k(new iaa(new l26(), j72Var, new rx2()));
                return;
            }
            return;
        }
        hza hzaVar11 = this.Z;
        if (hzaVar11 != null) {
            n(hzaVar11);
        }
        hza hzaVar12 = new hza(j72Var, null);
        this.Z = hzaVar12;
        hzaVar12.a(this);
        d(this.Z);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0356  */
    /* JADX WARN: Code duplicated, block: B:102:0x0359  */
    /* JADX WARN: Code duplicated, block: B:105:0x0362  */
    /* JADX WARN: Code duplicated, block: B:106:0x0365  */
    /* JADX WARN: Code duplicated, block: B:109:0x0370  */
    /* JADX WARN: Code duplicated, block: B:112:0x037b A[PHI: r26
      0x037b: PHI (r26v6 java.lang.String) = (r26v5 java.lang.String), (r26v7 java.lang.String) binds: [B:110:0x0378, B:107:0x036d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x037e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0388 A[PHI: r26
      0x0388: PHI (r26v13 java.lang.String) = 
      (r26v4 java.lang.String)
      (r26v5 java.lang.String)
      (r26v7 java.lang.String)
      (r26v8 java.lang.String)
      (r26v9 java.lang.String)
      (r26v10 java.lang.String)
      (r26v11 java.lang.String)
      (r26v14 java.lang.String)
     binds: [B:114:0x0386, B:110:0x0378, B:107:0x036d, B:103:0x035f, B:100:0x0354, B:96:0x0346, B:92:0x0338, B:90:0x032d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x038a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0392  */
    /* JADX WARN: Code duplicated, block: B:120:0x039e  */
    /* JADX WARN: Code duplicated, block: B:122:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:125:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:126:0x03cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:133:0x0402 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0404  */
    /* JADX WARN: Code duplicated, block: B:135:0x0407 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0409  */
    /* JADX WARN: Code duplicated, block: B:137:0x040c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0414  */
    /* JADX WARN: Code duplicated, block: B:143:0x041d  */
    /* JADX WARN: Code duplicated, block: B:170:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:172:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:173:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:177:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:179:0x050f  */
    /* JADX WARN: Code duplicated, block: B:182:0x051c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0534  */
    /* JADX WARN: Code duplicated, block: B:201:0x0582  */
    /* JADX WARN: Code duplicated, block: B:202:0x058d  */
    /* JADX WARN: Code duplicated, block: B:204:0x059b A[LOOP:9: B:203:0x0599->B:204:0x059b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x05be  */
    /* JADX WARN: Code duplicated, block: B:209:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:212:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:232:0x0577 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:31:0x0105  */
    /* JADX WARN: Code duplicated, block: B:33:0x011c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0128  */
    /* JADX WARN: Code duplicated, block: B:38:0x013c  */
    /* JADX WARN: Code duplicated, block: B:39:0x014c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0157  */
    /* JADX WARN: Code duplicated, block: B:42:0x0168  */
    /* JADX WARN: Code duplicated, block: B:44:0x017f A[LOOP:4: B:43:0x017d->B:44:0x017f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x01de  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:57:0x0232  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x0306  */
    /* JADX WARN: Code duplicated, block: B:86:0x0313  */
    /* JADX WARN: Code duplicated, block: B:88:0x031b  */
    /* JADX WARN: Code duplicated, block: B:90:0x032d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0330  */
    /* JADX WARN: Code duplicated, block: B:94:0x033b  */
    /* JADX WARN: Code duplicated, block: B:95:0x033e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0349  */
    /* JADX WARN: Code duplicated, block: B:99:0x034c  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x03d1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ue0
    public final void j(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        p52 p52VarI;
        String str;
        String str2;
        int i3;
        Typeface typeface;
        aa1 aa1Var;
        HashMap map;
        Typeface typeface2;
        HashMap map2;
        Typeface typeface3;
        qu3 qu3Var;
        Typeface typefaceCreateFromAsset;
        Typeface typeface4;
        int i4;
        iy4 iy4Var;
        iy4 iy4Var2;
        boolean zContains;
        boolean zContains2;
        int i5;
        Typeface typeface5;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i6;
        int i7;
        int length;
        PointF pointF;
        float f;
        vm5 vm5Var;
        List listX;
        int i8;
        kaa kaaVar;
        String str3;
        int length2;
        int iCodePointAt;
        int i9;
        int iCharCount;
        float f2;
        long j;
        w06 w06Var;
        StringBuilder sb;
        int iCharCount2;
        String string;
        int iCodePointAt2;
        Canvas canvas2;
        float fFloatValue2;
        float f3;
        int i10;
        int i11;
        PointF pointF2;
        float f4;
        float f5;
        List listX2;
        int i12;
        kaa kaaVar2;
        int i13;
        String str4;
        int i14;
        ru3 ru3Var;
        HashMap map3;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i15;
        List list;
        int i16;
        vm5 vm5Var2;
        vm5 vm5Var3;
        Path path;
        vm5 vm5Var4;
        vm5 vm5Var5;
        rx2 rx2Var = (rx2) this.L.f();
        v16 v16Var = this.N;
        pu3 pu3Var = (pu3) v16Var.f.get(rx2Var.b);
        if (pu3Var == null) {
            return;
        }
        String str5 = pu3Var.b;
        String str6 = pu3Var.c;
        String str7 = pu3Var.a;
        canvas.save();
        canvas.concat(matrix);
        r(rx2Var, i2, 0);
        b bVar = this.M;
        Map map4 = bVar.k;
        String str8 = "\n";
        String str9 = "\u0003";
        int i17 = 0;
        pq3 pq3Var = this.V;
        vm5 vm5Var6 = this.G;
        vm5 vm5Var7 = this.H;
        if (map4 == null && bVar.n == null && bVar.a.f4333h.e() > 0) {
            hza hzaVar = this.Y;
            float fFloatValue3 = hzaVar != null ? ((Float) hzaVar.f()).floatValue() : rx2Var.c;
            float[] fArr = (float[]) tya.e.get();
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f6 = tya.f;
            fArr[2] = f6;
            fArr[3] = f6;
            matrix.mapPoints(fArr);
            b bVar2 = bVar;
            float f7 = fFloatValue3 / 100.0f;
            Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
            List listAsList2 = Arrays.asList(rx2Var.a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
            int size3 = listAsList2.size();
            float f8 = rx2Var.e / 10.0f;
            hza hzaVar2 = this.W;
            if (hzaVar2 != null) {
                fFloatValue2 = ((Float) hzaVar2.f()).floatValue();
            } else {
                if (pq3Var != null) {
                    fFloatValue2 = ((Float) pq3Var.f()).floatValue();
                }
                f3 = f8;
                i10 = 0;
                i11 = -1;
                while (i10 < size3) {
                    String str10 = (String) listAsList2.get(i10);
                    pointF2 = rx2Var.m;
                    if (pointF2 == null) {
                        f4 = 0.0f;
                    } else {
                        f4 = pointF2.x;
                    }
                    f5 = f7;
                    listX2 = x(str10, f4, pu3Var, f5, f3, true);
                    i12 = i17;
                    while (i12 < listX2.size()) {
                        kaaVar2 = (kaa) listX2.get(i12);
                        List list2 = listX2;
                        i13 = i11 + 1;
                        canvas.save();
                        int i18 = i12;
                        if (w(canvas, rx2Var, i13, kaaVar2.b)) {
                            str4 = kaaVar2.a;
                            i14 = i17;
                            while (i14 < str4.length()) {
                                String str11 = str4;
                                ru3Var = (ru3) v16Var.f4333h.c(ru3.a(str4.charAt(i14), str7, str6));
                                if (ru3Var == null) {
                                    f3 = f3;
                                    i14 = i14;
                                    listAsList2 = listAsList2;
                                    size3 = size3;
                                    vm5Var2 = vm5Var6;
                                    vm5Var3 = vm5Var7;
                                    bVar2 = bVar2;
                                } else {
                                    r(rx2Var, i2, i14);
                                    map3 = this.I;
                                    if (map3.containsKey(ru3Var)) {
                                        list = (List) map3.get(ru3Var);
                                    } else {
                                        arrayList = ru3Var.a;
                                        size2 = arrayList.size();
                                        arrayList2 = new ArrayList(size2);
                                        i15 = i17;
                                        while (i15 < size2) {
                                            arrayList2.add(new lp1(bVar2, this, (ih9) arrayList.get(i15), v16Var));
                                            size2 = size2;
                                            i15++;
                                            arrayList = arrayList;
                                        }
                                        map3.put(ru3Var, arrayList2);
                                        list = arrayList2;
                                    }
                                    i16 = i17;
                                    while (i16 < list.size()) {
                                        path = ((lp1) list.get(i16)).getPath();
                                        List list3 = list;
                                        path.computeBounds(this.E, i17);
                                        Matrix matrix2 = this.F;
                                        matrix2.reset();
                                        int i19 = i16;
                                        matrix2.preTranslate(0.0f, (-rx2Var.g) * tya.c());
                                        matrix2.preScale(f5, f5);
                                        path.transform(matrix2);
                                        if (rx2Var.k) {
                                            vm5Var4 = vm5Var6;
                                            t(path, vm5Var4, canvas);
                                            vm5Var5 = vm5Var7;
                                            t(path, vm5Var5, canvas);
                                        } else {
                                            vm5Var4 = vm5Var6;
                                            vm5Var5 = vm5Var7;
                                            t(path, vm5Var5, canvas);
                                            t(path, vm5Var4, canvas);
                                        }
                                        i16 = i19 + 1;
                                        vm5Var7 = vm5Var5;
                                        vm5Var6 = vm5Var4;
                                        list = list3;
                                        i17 = 0;
                                    }
                                    vm5Var2 = vm5Var6;
                                    vm5Var3 = vm5Var7;
                                    canvas.translate((tya.c() * ((float) ru3Var.c) * f5) + f3, 0.0f);
                                }
                                i14++;
                                vm5Var7 = vm5Var3;
                                vm5Var6 = vm5Var2;
                                bVar2 = bVar2;
                                str4 = str11;
                                f3 = f3;
                                listAsList2 = listAsList2;
                                size3 = size3;
                                i17 = 0;
                            }
                        }
                        float f9 = f3;
                        List list4 = listAsList2;
                        int i20 = size3;
                        vm5 vm5Var8 = vm5Var6;
                        vm5 vm5Var9 = vm5Var7;
                        b bVar3 = bVar2;
                        canvas.restore();
                        vm5Var7 = vm5Var9;
                        vm5Var6 = vm5Var8;
                        bVar2 = bVar3;
                        i11 = i13;
                        f3 = f9;
                        listAsList2 = list4;
                        size3 = i20;
                        i17 = 0;
                        i12 = i18 + 1;
                        listX2 = list2;
                    }
                    i10++;
                    listAsList2 = listAsList2;
                    size3 = size3;
                    i17 = 0;
                    f7 = f5;
                }
                canvas2 = canvas;
            }
            f8 += fFloatValue2;
            f3 = f8;
            i10 = 0;
            i11 = -1;
            while (i10 < size3) {
                String str12 = (String) listAsList2.get(i10);
                pointF2 = rx2Var.m;
                if (pointF2 == null) {
                    f4 = 0.0f;
                } else {
                    f4 = pointF2.x;
                }
                f5 = f7;
                listX2 = x(str12, f4, pu3Var, f5, f3, true);
                i12 = i17;
                while (i12 < listX2.size()) {
                    kaaVar2 = (kaa) listX2.get(i12);
                    List list5 = listX2;
                    i13 = i11 + 1;
                    canvas.save();
                    int i110 = i12;
                    if (w(canvas, rx2Var, i13, kaaVar2.b)) {
                        str4 = kaaVar2.a;
                        i14 = i17;
                        while (i14 < str4.length()) {
                            String str13 = str4;
                            ru3Var = (ru3) v16Var.f4333h.c(ru3.a(str4.charAt(i14), str7, str6));
                            if (ru3Var == null) {
                                f3 = f3;
                                i14 = i14;
                                listAsList2 = listAsList2;
                                size3 = size3;
                                vm5Var2 = vm5Var6;
                                vm5Var3 = vm5Var7;
                                bVar2 = bVar2;
                            } else {
                                r(rx2Var, i2, i14);
                                map3 = this.I;
                                if (map3.containsKey(ru3Var)) {
                                    list = (List) map3.get(ru3Var);
                                } else {
                                    arrayList = ru3Var.a;
                                    size2 = arrayList.size();
                                    arrayList2 = new ArrayList(size2);
                                    i15 = i17;
                                    while (i15 < size2) {
                                        arrayList2.add(new lp1(bVar2, this, (ih9) arrayList.get(i15), v16Var));
                                        size2 = size2;
                                        i15++;
                                        arrayList = arrayList;
                                    }
                                    map3.put(ru3Var, arrayList2);
                                    list = arrayList2;
                                }
                                i16 = i17;
                                while (i16 < list.size()) {
                                    path = ((lp1) list.get(i16)).getPath();
                                    List list6 = list;
                                    path.computeBounds(this.E, i17);
                                    Matrix matrix3 = this.F;
                                    matrix3.reset();
                                    int i111 = i16;
                                    matrix3.preTranslate(0.0f, (-rx2Var.g) * tya.c());
                                    matrix3.preScale(f5, f5);
                                    path.transform(matrix3);
                                    if (rx2Var.k) {
                                        vm5Var4 = vm5Var6;
                                        t(path, vm5Var4, canvas);
                                        vm5Var5 = vm5Var7;
                                        t(path, vm5Var5, canvas);
                                    } else {
                                        vm5Var4 = vm5Var6;
                                        vm5Var5 = vm5Var7;
                                        t(path, vm5Var5, canvas);
                                        t(path, vm5Var4, canvas);
                                    }
                                    i16 = i111 + 1;
                                    vm5Var7 = vm5Var5;
                                    vm5Var6 = vm5Var4;
                                    list = list6;
                                    i17 = 0;
                                }
                                vm5Var2 = vm5Var6;
                                vm5Var3 = vm5Var7;
                                canvas.translate((tya.c() * ((float) ru3Var.c) * f5) + f3, 0.0f);
                            }
                            i14++;
                            vm5Var7 = vm5Var3;
                            vm5Var6 = vm5Var2;
                            bVar2 = bVar2;
                            str4 = str13;
                            f3 = f3;
                            listAsList2 = listAsList2;
                            size3 = size3;
                            i17 = 0;
                        }
                    }
                    float f10 = f3;
                    List list7 = listAsList2;
                    int i21 = size3;
                    vm5 vm5Var10 = vm5Var6;
                    vm5 vm5Var11 = vm5Var7;
                    b bVar4 = bVar2;
                    canvas.restore();
                    vm5Var7 = vm5Var11;
                    vm5Var6 = vm5Var10;
                    bVar2 = bVar4;
                    i11 = i13;
                    f3 = f10;
                    listAsList2 = list7;
                    size3 = i21;
                    i17 = 0;
                    i12 = i110 + 1;
                    listX2 = list5;
                }
                i10++;
                listAsList2 = listAsList2;
                size3 = size3;
                i17 = 0;
                f7 = f5;
            }
            canvas2 = canvas;
        } else {
            vm5 vm5Var12 = vm5Var6;
            vm5 vm5Var13 = vm5Var7;
            hza hzaVar3 = this.Z;
            if (hzaVar3 == null || (typeface = (Typeface) hzaVar3.f()) == null) {
                Map map5 = bVar.k;
                if (map5 == null) {
                    p52VarI = bVar.i();
                    if (p52VarI != null) {
                        aa1Var = (aa1) p52VarI.c;
                        aa1Var.b = str7;
                        aa1Var.c = str6;
                        map = (HashMap) p52VarI.a;
                        typeface2 = (Typeface) map.get(aa1Var);
                        if (typeface2 != null) {
                            vm5Var13 = vm5Var13;
                            str = "\r";
                            vm5Var12 = vm5Var12;
                            str2 = "\r\n";
                            typeface = typeface2;
                            i3 = -1;
                        } else {
                            map2 = (HashMap) p52VarI.b;
                            typeface3 = (Typeface) map2.get(str7);
                            if (typeface3 != null) {
                                vm5Var13 = vm5Var13;
                                vm5Var12 = vm5Var12;
                                str2 = "\r\n";
                                typefaceCreateFromAsset = typeface3;
                                i3 = -1;
                                str = "\r";
                            } else {
                                str = "\r";
                                qu3Var = (qu3) p52VarI.e;
                                if (qu3Var != null) {
                                    t16 t16Var = (t16) qu3Var;
                                    str7.getClass();
                                    str6.getClass();
                                    str5.getClass();
                                    switch (str6.hashCode()) {
                                        case -1994163307:
                                            str2 = "\r\n";
                                            if (str6.equals("Medium")) {
                                                i4 = -1;
                                            } else {
                                                i4 = 500;
                                            }
                                            break;
                                        case -1955878649:
                                            str2 = "\r\n";
                                            if (str6.equals(ReactProgressBarViewManager.DEFAULT_STYLE)) {
                                                i4 = -1;
                                            } else {
                                                i4 = 400;
                                            }
                                            break;
                                        case -1543850116:
                                            str2 = "\r\n";
                                            if (str6.equals("Regular")) {
                                                i4 = -1;
                                            } else {
                                                i4 = 400;
                                            }
                                            break;
                                        case 2076325:
                                            str2 = "\r\n";
                                            if (str6.equals("Bold")) {
                                                i4 = -1;
                                            } else {
                                                i4 = Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                            }
                                            break;
                                        case 2605753:
                                            str2 = "\r\n";
                                            if (str6.equals("Thin")) {
                                                i4 = -1;
                                            } else {
                                                i4 = 100;
                                            }
                                            break;
                                        case 64266207:
                                            str2 = "\r\n";
                                            if (str6.equals("Black")) {
                                                i4 = -1;
                                            } else {
                                                i4 = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
                                            }
                                            break;
                                        case 73417974:
                                            str2 = "\r\n";
                                            if (str6.equals("Light")) {
                                                i4 = -1;
                                            } else {
                                                i4 = 200;
                                            }
                                            break;
                                        default:
                                            str2 = "\r\n";
                                            i4 = -1;
                                            break;
                                    }
                                    iy4Var = iy4.b;
                                    if (iy4Var == null) {
                                        iy4Var2 = new iy4(ci8.e);
                                        iy4.b = iy4Var2;
                                    } else {
                                        iy4Var2 = iy4Var;
                                    }
                                    AssetManager assets = t16Var.a.getContext().getAssets();
                                    assets.getClass();
                                    ci8 ci8Var = (ci8) iy4Var2.a;
                                    ci8Var.getClass();
                                    i3 = -1;
                                    typefaceCreateFromAsset = ci8Var.a(str5, new bi8(-1, i4), assets);
                                } else {
                                    vm5Var12 = vm5Var12;
                                    str2 = "\r\n";
                                    i3 = -1;
                                    typefaceCreateFromAsset = null;
                                }
                                typeface4 = pu3Var.d;
                                if (typeface4 != null) {
                                    typefaceCreateFromAsset = typeface4;
                                } else {
                                    if (typefaceCreateFromAsset == null) {
                                        typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) p52VarI.d, "fonts/" + str7 + ((String) p52VarI.f));
                                    }
                                    map2.put(str7, typefaceCreateFromAsset);
                                }
                            }
                            zContains = str6.contains("Italic");
                            zContains2 = str6.contains("Bold");
                            if (!zContains && zContains2) {
                                i5 = 3;
                            } else if (zContains) {
                                i5 = 2;
                            } else if (zContains2) {
                                i5 = 1;
                            } else {
                                i5 = 0;
                            }
                            if (typefaceCreateFromAsset.getStyle() != i5) {
                                typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i5);
                            }
                            map.put(aa1Var, typefaceCreateFromAsset);
                            typeface = typefaceCreateFromAsset;
                        }
                    } else {
                        vm5Var13 = vm5Var13;
                        str = "\r";
                        vm5Var12 = vm5Var12;
                        str2 = "\r\n";
                        i3 = -1;
                        typeface = null;
                    }
                } else {
                    if (map5.containsKey(str7)) {
                        typeface5 = (Typeface) map5.get(str7);
                    } else if (map5.containsKey(str5)) {
                        typeface5 = (Typeface) map5.get(str5);
                    } else {
                        String strI = js1.i(str7, "-", str6);
                        if (map5.containsKey(strI)) {
                            typeface5 = (Typeface) map5.get(strI);
                        } else {
                            p52VarI = bVar.i();
                            if (p52VarI != null) {
                                aa1Var = (aa1) p52VarI.c;
                                aa1Var.b = str7;
                                aa1Var.c = str6;
                                map = (HashMap) p52VarI.a;
                                typeface2 = (Typeface) map.get(aa1Var);
                                if (typeface2 != null) {
                                    vm5Var13 = vm5Var13;
                                    str = "\r";
                                    vm5Var12 = vm5Var12;
                                    str2 = "\r\n";
                                    typeface = typeface2;
                                    i3 = -1;
                                } else {
                                    map2 = (HashMap) p52VarI.b;
                                    typeface3 = (Typeface) map2.get(str7);
                                    if (typeface3 != null) {
                                        vm5Var13 = vm5Var13;
                                        vm5Var12 = vm5Var12;
                                        str2 = "\r\n";
                                        typefaceCreateFromAsset = typeface3;
                                        i3 = -1;
                                        str = "\r";
                                    } else {
                                        str = "\r";
                                        qu3Var = (qu3) p52VarI.e;
                                        if (qu3Var != null) {
                                            t16 t16Var2 = (t16) qu3Var;
                                            str7.getClass();
                                            str6.getClass();
                                            str5.getClass();
                                            switch (str6.hashCode()) {
                                                case -1994163307:
                                                    str2 = "\r\n";
                                                    if (str6.equals("Medium")) {
                                                        i4 = 500;
                                                    } else {
                                                        i4 = -1;
                                                    }
                                                    break;
                                                case -1955878649:
                                                    str2 = "\r\n";
                                                    if (str6.equals(ReactProgressBarViewManager.DEFAULT_STYLE)) {
                                                        i4 = 400;
                                                    } else {
                                                        i4 = -1;
                                                    }
                                                    break;
                                                case -1543850116:
                                                    str2 = "\r\n";
                                                    if (str6.equals("Regular")) {
                                                        i4 = 400;
                                                    } else {
                                                        i4 = -1;
                                                    }
                                                    break;
                                                case 2076325:
                                                    str2 = "\r\n";
                                                    if (str6.equals("Bold")) {
                                                        i4 = Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                    } else {
                                                        i4 = -1;
                                                    }
                                                    break;
                                                case 2605753:
                                                    str2 = "\r\n";
                                                    if (str6.equals("Thin")) {
                                                        i4 = -1;
                                                    } else {
                                                        i4 = 100;
                                                    }
                                                    break;
                                                case 64266207:
                                                    str2 = "\r\n";
                                                    if (str6.equals("Black")) {
                                                        i4 = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
                                                    } else {
                                                        i4 = -1;
                                                    }
                                                    break;
                                                case 73417974:
                                                    str2 = "\r\n";
                                                    if (str6.equals("Light")) {
                                                        i4 = 200;
                                                    } else {
                                                        i4 = -1;
                                                    }
                                                    break;
                                                default:
                                                    str2 = "\r\n";
                                                    i4 = -1;
                                                    break;
                                            }
                                            iy4Var = iy4.b;
                                            if (iy4Var == null) {
                                                iy4Var2 = new iy4(ci8.e);
                                                iy4.b = iy4Var2;
                                            } else {
                                                iy4Var2 = iy4Var;
                                            }
                                            AssetManager assets2 = t16Var2.a.getContext().getAssets();
                                            assets2.getClass();
                                            ci8 ci8Var2 = (ci8) iy4Var2.a;
                                            ci8Var2.getClass();
                                            i3 = -1;
                                            typefaceCreateFromAsset = ci8Var2.a(str5, new bi8(-1, i4), assets2);
                                        } else {
                                            vm5Var12 = vm5Var12;
                                            str2 = "\r\n";
                                            i3 = -1;
                                            typefaceCreateFromAsset = null;
                                        }
                                        typeface4 = pu3Var.d;
                                        if (typeface4 != null) {
                                            typefaceCreateFromAsset = typeface4;
                                        } else {
                                            if (typefaceCreateFromAsset == null) {
                                                typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) p52VarI.d, "fonts/" + str7 + ((String) p52VarI.f));
                                            }
                                            map2.put(str7, typefaceCreateFromAsset);
                                        }
                                    }
                                    zContains = str6.contains("Italic");
                                    zContains2 = str6.contains("Bold");
                                    if (!zContains) {
                                        if (zContains) {
                                            i5 = 2;
                                        } else if (zContains2) {
                                            i5 = 1;
                                        } else {
                                            i5 = 0;
                                        }
                                    } else if (zContains) {
                                        i5 = 2;
                                    } else if (zContains2) {
                                        i5 = 1;
                                    } else {
                                        i5 = 0;
                                    }
                                    if (typefaceCreateFromAsset.getStyle() != i5) {
                                        typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i5);
                                    }
                                    map.put(aa1Var, typefaceCreateFromAsset);
                                    typeface = typefaceCreateFromAsset;
                                }
                            } else {
                                vm5Var13 = vm5Var13;
                                str = "\r";
                                vm5Var12 = vm5Var12;
                                str2 = "\r\n";
                                i3 = -1;
                                typeface = null;
                            }
                        }
                    }
                    typeface = typeface5;
                    vm5Var13 = vm5Var13;
                    str = "\r";
                    vm5Var12 = vm5Var12;
                    str2 = "\r\n";
                    i3 = -1;
                }
                if (typeface == null) {
                    typeface = pu3Var.d;
                }
            } else {
                vm5Var13 = vm5Var13;
                str8 = "\n";
                str9 = "\u0003";
                str = "\r";
                vm5Var12 = vm5Var12;
                str2 = "\r\n";
                i3 = -1;
            }
            if (typeface != null) {
                String str14 = rx2Var.a;
                k9a k9aVar = bVar.n;
                if (k9aVar != null) {
                    String str15 = this.p.c;
                    HashMap map6 = k9aVar.a;
                    boolean z = k9aVar.c;
                    if (z && map6.containsKey(str14)) {
                        str14 = (String) map6.get(str14);
                    } else if (z) {
                        map6.put(str14, str14);
                    }
                }
                vm5 vm5Var14 = vm5Var12;
                vm5Var14.setTypeface(typeface);
                hza hzaVar4 = this.Y;
                float fFloatValue4 = hzaVar4 != null ? ((Float) hzaVar4.f()).floatValue() : rx2Var.c;
                vm5Var14.setTextSize(tya.c() * fFloatValue4);
                vm5 vm5Var15 = vm5Var13;
                vm5Var15.setTypeface(vm5Var14.getTypeface());
                vm5Var15.setTextSize(vm5Var14.getTextSize());
                float f11 = rx2Var.e / 10.0f;
                hza hzaVar5 = this.W;
                if (hzaVar5 != null) {
                    fFloatValue = ((Float) hzaVar5.f()).floatValue();
                } else {
                    if (pq3Var != null) {
                        fFloatValue = ((Float) pq3Var.f()).floatValue();
                    }
                    fC = ((tya.c() * f11) * fFloatValue4) / 100.0f;
                    String str16 = str;
                    listAsList = Arrays.asList(str14.replaceAll(str2, str16).replaceAll(str9, str16).replaceAll(str8, str16).split(str16));
                    size = listAsList.size();
                    i6 = i3;
                    i7 = 0;
                    length = 0;
                    while (i7 < size) {
                        String str17 = (String) listAsList.get(i7);
                        pointF = rx2Var.m;
                        if (pointF == null) {
                            f = 0.0f;
                        } else {
                            f = pointF.x;
                        }
                        vm5Var = vm5Var15;
                        listX = x(str17, f, pu3Var, 0.0f, fC, false);
                        i8 = 0;
                        while (i8 < listX.size()) {
                            kaaVar = (kaa) listX.get(i8);
                            i6++;
                            canvas.save();
                            if (w(canvas, rx2Var, i6, kaaVar.b)) {
                                str3 = kaaVar.a;
                                length2 = 0;
                                while (length2 < str3.length()) {
                                    iCodePointAt = str3.codePointAt(length2);
                                    i9 = length2;
                                    iCharCount = Character.charCount(iCodePointAt) + length2;
                                    pu3 pu3Var2 = pu3Var;
                                    while (true) {
                                        if (iCharCount < str3.length()) {
                                            f2 = fC;
                                            break;
                                        }
                                        iCodePointAt2 = str3.codePointAt(iCharCount);
                                        f2 = fC;
                                        if (Character.getType(iCodePointAt2) == 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                            break;
                                        }
                                        iCharCount += Character.charCount(iCodePointAt2);
                                        iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                        fC = f2;
                                    }
                                    j = iCodePointAt;
                                    w06Var = this.J;
                                    if (w06Var.c(j) >= 0) {
                                        string = (String) w06Var.b(j);
                                    } else {
                                        sb = this.D;
                                        sb.setLength(0);
                                        iCharCount2 = i9;
                                        while (iCharCount2 < iCharCount) {
                                            int i22 = iCharCount;
                                            int iCodePointAt3 = str3.codePointAt(iCharCount2);
                                            sb.appendCodePoint(iCodePointAt3);
                                            iCharCount2 += Character.charCount(iCodePointAt3);
                                            iCharCount = i22;
                                        }
                                        string = sb.toString();
                                        w06Var.e(j, string);
                                    }
                                    r(rx2Var, i2, length + i9);
                                    if (rx2Var.k) {
                                        s(string, vm5Var14, canvas);
                                        s(string, vm5Var, canvas);
                                    } else {
                                        s(string, vm5Var, canvas);
                                        s(string, vm5Var14, canvas);
                                    }
                                    canvas.translate(vm5Var14.measureText(string) + f2, 0.0f);
                                    length2 = string.length() + i9;
                                    pu3Var = pu3Var2;
                                    listAsList = listAsList;
                                    fC = f2;
                                    size = size;
                                }
                            }
                            pu3 pu3Var3 = pu3Var;
                            float f12 = fC;
                            List list8 = listAsList;
                            int i23 = size;
                            length += kaaVar.a.length();
                            canvas.restore();
                            i8++;
                            listX = listX;
                            pu3Var = pu3Var3;
                            listAsList = list8;
                            fC = f12;
                            size = i23;
                        }
                        i7++;
                        vm5Var15 = vm5Var;
                        fC = fC;
                        size = size;
                    }
                }
                f11 += fFloatValue;
                fC = ((tya.c() * f11) * fFloatValue4) / 100.0f;
                String str18 = str;
                listAsList = Arrays.asList(str14.replaceAll(str2, str18).replaceAll(str9, str18).replaceAll(str8, str18).split(str18));
                size = listAsList.size();
                i6 = i3;
                i7 = 0;
                length = 0;
                while (i7 < size) {
                    String str19 = (String) listAsList.get(i7);
                    pointF = rx2Var.m;
                    if (pointF == null) {
                        f = 0.0f;
                    } else {
                        f = pointF.x;
                    }
                    vm5Var = vm5Var15;
                    listX = x(str19, f, pu3Var, 0.0f, fC, false);
                    i8 = 0;
                    while (i8 < listX.size()) {
                        kaaVar = (kaa) listX.get(i8);
                        i6++;
                        canvas.save();
                        if (w(canvas, rx2Var, i6, kaaVar.b)) {
                            str3 = kaaVar.a;
                            length2 = 0;
                            while (length2 < str3.length()) {
                                iCodePointAt = str3.codePointAt(length2);
                                i9 = length2;
                                iCharCount = Character.charCount(iCodePointAt) + length2;
                                pu3 pu3Var4 = pu3Var;
                                while (true) {
                                    if (iCharCount < str3.length()) {
                                        f2 = fC;
                                        break;
                                    }
                                    iCodePointAt2 = str3.codePointAt(iCharCount);
                                    f2 = fC;
                                    if (Character.getType(iCodePointAt2) == 16) {
                                    }
                                    iCharCount += Character.charCount(iCodePointAt2);
                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                    fC = f2;
                                }
                                j = iCodePointAt;
                                w06Var = this.J;
                                if (w06Var.c(j) >= 0) {
                                    string = (String) w06Var.b(j);
                                } else {
                                    sb = this.D;
                                    sb.setLength(0);
                                    iCharCount2 = i9;
                                    while (iCharCount2 < iCharCount) {
                                        int i24 = iCharCount;
                                        int iCodePointAt4 = str3.codePointAt(iCharCount2);
                                        sb.appendCodePoint(iCodePointAt4);
                                        iCharCount2 += Character.charCount(iCodePointAt4);
                                        iCharCount = i24;
                                    }
                                    string = sb.toString();
                                    w06Var.e(j, string);
                                }
                                r(rx2Var, i2, length + i9);
                                if (rx2Var.k) {
                                    s(string, vm5Var14, canvas);
                                    s(string, vm5Var, canvas);
                                } else {
                                    s(string, vm5Var, canvas);
                                    s(string, vm5Var14, canvas);
                                }
                                canvas.translate(vm5Var14.measureText(string) + f2, 0.0f);
                                length2 = string.length() + i9;
                                pu3Var = pu3Var4;
                                listAsList = listAsList;
                                fC = f2;
                                size = size;
                            }
                        }
                        pu3 pu3Var5 = pu3Var;
                        float f13 = fC;
                        List list9 = listAsList;
                        int i25 = size;
                        length += kaaVar.a.length();
                        canvas.restore();
                        i8++;
                        listX = listX;
                        pu3Var = pu3Var5;
                        listAsList = list9;
                        fC = f13;
                        size = i25;
                    }
                    i7++;
                    vm5Var15 = vm5Var;
                    fC = fC;
                    size = size;
                }
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public final void r(rx2 rx2Var, int i2, int i3) {
        hza hzaVar = this.Q;
        vm5 vm5Var = this.G;
        if (hzaVar != null) {
            vm5Var.setColor(((Integer) hzaVar.f()).intValue());
        } else {
            rd1 rd1Var = this.P;
            if (rd1Var == null || !v(i3)) {
                vm5Var.setColor(rx2Var.f4080h);
            } else {
                vm5Var.setColor(((Integer) rd1Var.f()).intValue());
            }
        }
        hza hzaVar2 = this.S;
        vm5 vm5Var2 = this.H;
        if (hzaVar2 != null) {
            vm5Var2.setColor(((Integer) hzaVar2.f()).intValue());
        } else {
            rd1 rd1Var2 = this.R;
            if (rd1Var2 == null || !v(i3)) {
                vm5Var2.setColor(rx2Var.f4081i);
            } else {
                vm5Var2.setColor(((Integer) rd1Var2.f()).intValue());
            }
        }
        re0 re0Var = this.w.j;
        int iIntValue = 100;
        int iIntValue2 = re0Var == null ? 100 : ((Integer) re0Var.f()).intValue();
        rd1 rd1Var3 = this.X;
        if (rd1Var3 != null && v(i3)) {
            iIntValue = ((Integer) rd1Var3.f()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i2) / 255.0f);
        vm5Var.setAlpha(iRound);
        vm5Var2.setAlpha(iRound);
        hza hzaVar3 = this.U;
        if (hzaVar3 != null) {
            vm5Var2.setStrokeWidth(((Float) hzaVar3.f()).floatValue());
            return;
        }
        pq3 pq3Var = this.T;
        if (pq3Var == null || !v(i3)) {
            vm5Var2.setStrokeWidth(tya.c() * rx2Var.j);
        } else {
            vm5Var2.setStrokeWidth(((Float) pq3Var.f()).floatValue());
        }
    }

    public final kaa u(int i2) {
        ArrayList arrayList = this.K;
        for (int size = arrayList.size(); size < i2; size++) {
            kaa kaaVar = new kaa();
            kaaVar.a = "";
            kaaVar.b = 0.0f;
            arrayList.add(kaaVar);
        }
        return (kaa) arrayList.get(i2 - 1);
    }

    public final boolean v(int i2) {
        rd1 rd1Var;
        int length = ((rx2) this.L.f()).a.length();
        rd1 rd1Var2 = this.a0;
        if (rd1Var2 == null || (rd1Var = this.b0) == null) {
            return true;
        }
        int iMin = Math.min(((Integer) rd1Var2.f()).intValue(), ((Integer) rd1Var.f()).intValue());
        int iMax = Math.max(((Integer) rd1Var2.f()).intValue(), ((Integer) rd1Var.f()).intValue());
        rd1 rd1Var3 = this.c0;
        if (rd1Var3 != null) {
            int iIntValue = ((Integer) rd1Var3.f()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.O == TextRangeUnits.INDEX) {
            return i2 >= iMin && i2 < iMax;
        }
        float f = (i2 / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    public final boolean w(Canvas canvas, rx2 rx2Var, int i2, float f) {
        PointF pointF = rx2Var.l;
        PointF pointF2 = rx2Var.m;
        float fC = tya.c();
        float f2 = (i2 * rx2Var.f * fC) + (pointF == null ? 0.0f : (rx2Var.f * fC) + pointF.y);
        if (this.M.x && pointF2 != null && pointF != null && f2 >= pointF.y + pointF2.y + rx2Var.c) {
            return false;
        }
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i3 = jaa.a[rx2Var.d.ordinal()];
        if (i3 == 1) {
            canvas.translate(f3, f2);
            return true;
        }
        if (i3 == 2) {
            canvas.translate((f3 + f4) - f, f2);
            return true;
        }
        if (i3 != 3) {
            return true;
        }
        canvas.translate(((f4 / 2.0f) + f3) - (f / 2.0f), f2);
        return true;
    }

    public final List x(String str, float f, pu3 pu3Var, float f2, float f3, boolean z) {
        float fMeasureText;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (z) {
                ru3 ru3Var = (ru3) this.N.f4333h.c(ru3.a(cCharAt, pu3Var.a, pu3Var.c));
                if (ru3Var != null) {
                    fMeasureText = (tya.c() * ((float) ru3Var.c) * f2) + f3;
                }
            } else {
                fMeasureText = this.G.measureText(str.substring(i5, i5 + 1)) + f3;
            }
            if (cCharAt == ' ') {
                z2 = true;
                f6 = fMeasureText;
            } else if (z2) {
                z2 = false;
                i4 = i5;
                f5 = fMeasureText;
            } else {
                f5 += fMeasureText;
            }
            f4 += fMeasureText;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i2++;
                kaa kaaVarU = u(i2);
                if (i4 == i3) {
                    String strSubstring = str.substring(i3, i5);
                    String strTrim = strSubstring.trim();
                    float length = (f4 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f6);
                    kaaVarU.a = strTrim;
                    kaaVarU.b = length;
                    i3 = i5;
                    i4 = i3;
                    f4 = fMeasureText;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i3, i4 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6;
                    kaaVarU.a = strTrim2;
                    kaaVarU.b = length2;
                    f4 = f5;
                    i3 = i4;
                }
            }
        }
        if (f4 > 0.0f) {
            i2++;
            kaa kaaVarU2 = u(i2);
            kaaVarU2.a = str.substring(i3);
            kaaVarU2.b = f4;
        }
        return this.K.subList(0, i2);
    }
}
