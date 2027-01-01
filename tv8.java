package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.opensource.svgaplayer.d;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class tv8 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f4236i;
    public final Object j;

    public tv8(d dVar, tv8 tv8Var) {
        dVar.getClass();
        this.c = dVar;
        b39 b39Var = new b39();
        b39Var.d = 1.0f;
        b39Var.e = 1.0f;
        this.a = b39Var;
        this.b = new m38(Math.max(1, dVar.f.size()));
        this.j = tv8Var;
        kfa kfaVar = new kfa();
        kfaVar.a = new Paint();
        kfaVar.b = new Path();
        kfaVar.c = new Path();
        kfaVar.d = new Matrix();
        kfaVar.e = new Matrix();
        kfaVar.f = new Paint();
        this.d = kfaVar;
        this.e = new HashMap();
        this.f = new ad7(8);
        this.f4236i = new float[16];
    }

    /* JADX WARN: Code duplicated, block: B:238:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:241:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:243:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:244:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:246:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:247:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:249:0x0601  */
    /* JADX WARN: Code duplicated, block: B:252:0x060a  */
    /* JADX WARN: Code duplicated, block: B:254:0x0614  */
    /* JADX WARN: Code duplicated, block: B:255:0x061a  */
    /* JADX WARN: Code duplicated, block: B:257:0x0620  */
    /* JADX WARN: Code duplicated, block: B:258:0x0626  */
    /* JADX WARN: Code duplicated, block: B:260:0x062e  */
    /* JADX WARN: Code duplicated, block: B:263:0x0637  */
    /* JADX WARN: Code duplicated, block: B:266:0x0642  */
    /* JADX WARN: Code duplicated, block: B:268:0x0648  */
    /* JADX WARN: Code duplicated, block: B:274:0x0660  */
    /* JADX WARN: Code duplicated, block: B:276:0x066a  */
    /* JADX WARN: Code duplicated, block: B:279:0x0677  */
    /* JADX WARN: Code duplicated, block: B:281:0x068d  */
    /* JADX WARN: Code duplicated, block: B:284:0x069d  */
    /* JADX WARN: Code duplicated, block: B:287:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:290:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:291:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:306:0x06cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0029  */
    public void a(f29 f29Var, Canvas canvas, int i2) {
        double d;
        int i3;
        kfa kfaVar;
        d dVar;
        int i4;
        char c;
        float fAbs;
        e39 e39Var;
        e39 e39Var2;
        e39 e39Var3;
        e39 e39Var4;
        e39 e39Var5;
        ee6 ee6Var;
        float[] fArr;
        float f;
        float f2;
        String str;
        String str2;
        int i5;
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        int i6;
        TextPaint textPaint;
        kfa kfaVar2 = (kfa) this.d;
        d dVar2 = (d) this.c;
        tv8 tv8Var = (tv8) this.j;
        String str3 = f29Var.b;
        if (str3 == null || Intrinsics.b((Boolean) ((HashMap) tv8Var.a).get(str3), Boolean.TRUE)) {
            d = 255.0d;
            i3 = 2;
        } else {
            String strD = kotlin.text.d.o(str3, ".matte", false) ? jl5.d(6, 0, str3) : str3;
            Bitmap bitmap2 = (Bitmap) ((HashMap) tv8Var.b).get(strD);
            if (bitmap2 == null) {
                bitmap2 = (Bitmap) dVar2.f2433i.get(strD);
            }
            if (bitmap2 != null) {
                Matrix matrixB = b(f29Var.a().c);
                d = 255.0d;
                Paint paint = (Paint) kfaVar2.a;
                Path path = (Path) kfaVar2.b;
                paint.reset();
                paint.setAntiAlias(dVar2.a);
                paint.setFilterBitmap(dVar2.a);
                paint.setAlpha((int) (f29Var.a().a * 255.0d));
                if (f29Var.a().d != null) {
                    ee6 ee6Var2 = f29Var.a().d;
                    if (ee6Var2 != null) {
                        canvas.save();
                        path.reset();
                        ee6Var2.n(path);
                        path.transform(matrixB);
                        canvas.clipPath(path);
                        i3 = 2;
                        matrixB.preScale((float) (f29Var.a().b.a / ((double) bitmap2.getWidth())), (float) (f29Var.a().b.b / ((double) bitmap2.getHeight())));
                        if (!bitmap2.isRecycled()) {
                            canvas.drawBitmap(bitmap2, matrixB, paint);
                        }
                        canvas.restore();
                    }
                } else {
                    i3 = 2;
                    matrixB.preScale((float) (f29Var.a().b.a / ((double) bitmap2.getWidth())), (float) (f29Var.a().b.b / ((double) bitmap2.getHeight())));
                    if (!bitmap2.isRecycled()) {
                        canvas.drawBitmap(bitmap2, matrixB, paint);
                    }
                }
                if (((HashMap) tv8Var.f4236i).get(str3) != null) {
                    j2b.c();
                    return;
                }
                HashMap map = (HashMap) this.e;
                String str4 = f29Var.b;
                if (str4 != null) {
                    String str5 = (String) ((HashMap) tv8Var.c).get(str4);
                    if (str5 == null || (textPaint = (TextPaint) ((HashMap) tv8Var.d).get(str4)) == null) {
                        bitmap = bitmap2;
                        bitmapCreateBitmap = null;
                    } else {
                        bitmapCreateBitmap = (Bitmap) map.get(str4);
                        if (bitmapCreateBitmap != null) {
                            bitmap = bitmap2;
                        } else {
                            bitmap = bitmap2;
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmap2.getWidth(), bitmap2.getHeight(), Bitmap.Config.ARGB_8888);
                            Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                            textPaint.setAntiAlias(true);
                            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                            canvas2.drawText(str5, rect.centerX(), (rect.centerY() - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f), textPaint);
                            if (bitmapCreateBitmap == null) {
                                throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                            }
                        }
                    }
                    BoringLayout boringLayout = (BoringLayout) ((HashMap) tv8Var.f).get(str4);
                    if (boringLayout != null) {
                        Bitmap bitmapCreateBitmap2 = (Bitmap) map.get(str4);
                        if (bitmapCreateBitmap2 == null) {
                            TextPaint paint2 = boringLayout.getPaint();
                            paint2.getClass();
                            paint2.setAntiAlias(true);
                            bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas3 = new Canvas(bitmapCreateBitmap2);
                            canvas3.translate(0.0f, (bitmap.getHeight() - boringLayout.getHeight()) / 2);
                            boringLayout.draw(canvas3);
                            if (bitmapCreateBitmap2 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                            }
                        }
                        bitmapCreateBitmap = bitmapCreateBitmap2;
                    }
                    StaticLayout staticLayout = (StaticLayout) ((HashMap) tv8Var.e).get(str4);
                    if (staticLayout != null) {
                        Bitmap bitmapCreateBitmap3 = (Bitmap) map.get(str4);
                        if (bitmapCreateBitmap3 == null) {
                            TextPaint paint3 = staticLayout.getPaint();
                            paint3.getClass();
                            paint3.setAntiAlias(true);
                            try {
                                Field declaredField = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                                declaredField.getClass();
                                declaredField.setAccessible(true);
                                i6 = declaredField.getInt(staticLayout);
                            } catch (Exception unused) {
                                i6 = Integer.MAX_VALUE;
                            }
                            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(staticLayout.getText(), 0, staticLayout.getText().length(), staticLayout.getPaint(), bitmap.getWidth()).setAlignment(staticLayout.getAlignment()).setMaxLines(i6).setEllipsize(TextUtils.TruncateAt.END).build();
                            bitmapCreateBitmap3 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas4 = new Canvas(bitmapCreateBitmap3);
                            int height = bitmap.getHeight();
                            staticLayoutBuild.getClass();
                            canvas4.translate(0.0f, (height - staticLayoutBuild.getHeight()) / 2);
                            staticLayoutBuild.draw(canvas4);
                            if (bitmapCreateBitmap3 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                            }
                        }
                        bitmapCreateBitmap = bitmapCreateBitmap3;
                    }
                    if (bitmapCreateBitmap != null) {
                        Paint paint4 = (Paint) kfaVar2.a;
                        paint4.reset();
                        paint4.setAntiAlias(dVar2.a);
                        paint4.setAlpha((int) (f29Var.a().a * 255.0d));
                        if (f29Var.a().d != null) {
                            ee6 ee6Var3 = f29Var.a().d;
                            if (ee6Var3 != null) {
                                canvas.save();
                                canvas.concat(matrixB);
                                canvas.clipRect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                                paint4.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
                                path.reset();
                                ee6Var3.n(path);
                                canvas.drawPath(path, paint4);
                                canvas.restore();
                            }
                        } else {
                            paint4.setFilterBitmap(dVar2.a);
                            canvas.drawBitmap(bitmapCreateBitmap, matrixB, paint4);
                        }
                    }
                }
            } else {
                d = 255.0d;
            }
            i3 = 2;
        }
        Matrix matrixB2 = b(f29Var.a().c);
        for (g39 g39Var : f29Var.a().e) {
            if (g39Var.e == null) {
                Path path2 = h39.a;
                path2.reset();
                SVGAVideoShapeEntity$Type sVGAVideoShapeEntity$Type = g39Var.a;
                if (sVGAVideoShapeEntity$Type == SVGAVideoShapeEntity$Type.shape) {
                    HashMap map2 = g39Var.b;
                    Object obj = map2 != null ? map2.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D) : null;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str6 = (String) obj;
                    if (str6 != null) {
                        new ee6(str6).n(path2);
                    }
                } else if (sVGAVideoShapeEntity$Type == SVGAVideoShapeEntity$Type.ellipse) {
                    HashMap map3 = g39Var.b;
                    Object obj2 = map3 != null ? map3.get("x") : null;
                    if (!(obj2 instanceof Number)) {
                        obj2 = null;
                    }
                    Number number = (Number) obj2;
                    if (number != null) {
                        HashMap map4 = g39Var.b;
                        Object obj3 = map4 != null ? map4.get("y") : null;
                        if (!(obj3 instanceof Number)) {
                            obj3 = null;
                        }
                        Number number2 = (Number) obj3;
                        if (number2 != null) {
                            HashMap map5 = g39Var.b;
                            Object obj4 = map5 != null ? map5.get("radiusX") : null;
                            if (!(obj4 instanceof Number)) {
                                obj4 = null;
                            }
                            Number number3 = (Number) obj4;
                            if (number3 != null) {
                                HashMap map6 = g39Var.b;
                                Object obj5 = map6 != null ? map6.get("radiusY") : null;
                                if (!(obj5 instanceof Number)) {
                                    obj5 = null;
                                }
                                Number number4 = (Number) obj5;
                                if (number4 != null) {
                                    float fFloatValue = number.floatValue();
                                    float fFloatValue2 = number2.floatValue();
                                    float fFloatValue3 = number3.floatValue();
                                    float fFloatValue4 = number4.floatValue();
                                    path2.addOval(new RectF(fFloatValue - fFloatValue3, fFloatValue2 - fFloatValue4, fFloatValue + fFloatValue3, fFloatValue2 + fFloatValue4), Path.Direction.CW);
                                }
                            }
                        }
                    }
                } else if (sVGAVideoShapeEntity$Type == SVGAVideoShapeEntity$Type.rect) {
                    HashMap map7 = g39Var.b;
                    Object obj6 = map7 != null ? map7.get("x") : null;
                    if (!(obj6 instanceof Number)) {
                        obj6 = null;
                    }
                    Number number5 = (Number) obj6;
                    if (number5 != null) {
                        HashMap map8 = g39Var.b;
                        Object obj7 = map8 != null ? map8.get("y") : null;
                        if (!(obj7 instanceof Number)) {
                            obj7 = null;
                        }
                        Number number6 = (Number) obj7;
                        if (number6 != null) {
                            HashMap map9 = g39Var.b;
                            Object obj8 = map9 != null ? map9.get(TJAdUnitConstants.String.WIDTH) : null;
                            if (!(obj8 instanceof Number)) {
                                obj8 = null;
                            }
                            Number number7 = (Number) obj8;
                            if (number7 != null) {
                                HashMap map10 = g39Var.b;
                                Object obj9 = map10 != null ? map10.get(TJAdUnitConstants.String.HEIGHT) : null;
                                if (!(obj9 instanceof Number)) {
                                    obj9 = null;
                                }
                                Number number8 = (Number) obj9;
                                if (number8 != null) {
                                    HashMap map11 = g39Var.b;
                                    Object obj10 = map11 != null ? map11.get("cornerRadius") : null;
                                    if (!(obj10 instanceof Number)) {
                                        obj10 = null;
                                    }
                                    Number number9 = (Number) obj10;
                                    if (number9 != null) {
                                        float fFloatValue5 = number5.floatValue();
                                        float fFloatValue6 = number6.floatValue();
                                        float fFloatValue7 = number7.floatValue();
                                        float fFloatValue8 = number8.floatValue();
                                        float fFloatValue9 = number9.floatValue();
                                        path2.addRoundRect(new RectF(fFloatValue5, fFloatValue6, fFloatValue7 + fFloatValue5, fFloatValue8 + fFloatValue6), fFloatValue9, fFloatValue9, Path.Direction.CW);
                                    }
                                }
                            }
                        }
                    }
                }
                Path path3 = new Path();
                g39Var.e = path3;
                path3.set(path2);
            }
            if (g39Var.e != null) {
                Paint paint5 = (Paint) kfaVar2.a;
                Path path4 = (Path) kfaVar2.c;
                paint5.reset();
                paint5.reset();
                paint5.setAntiAlias(dVar2.a);
                paint5.setAlpha((int) (f29Var.a().a * d));
                Path path5 = (Path) kfaVar2.b;
                path5.reset();
                path5.reset();
                ad7 ad7Var = (ad7) this.f;
                ad7Var.getClass();
                HashMap map12 = (HashMap) ad7Var.d;
                if (!map12.containsKey(g39Var)) {
                    Path path6 = new Path();
                    path6.set(g39Var.e);
                    map12.put(g39Var, path6);
                }
                Object obj11 = map12.get(g39Var);
                if (obj11 == null) {
                    Intrinsics.f();
                }
                path5.addPath((Path) obj11);
                Matrix matrix = (Matrix) kfaVar2.e;
                matrix.reset();
                matrix.reset();
                Matrix matrix2 = g39Var.d;
                if (matrix2 != null) {
                    matrix.postConcat(matrix2);
                }
                matrix.postConcat(matrixB2);
                path5.transform(matrix);
                e39 e39Var6 = g39Var.c;
                if (e39Var6 != null && (i5 = e39Var6.a) != 0) {
                    paint5.setStyle(Paint.Style.FILL);
                    paint5.setColor(i5);
                    int iMin = Math.min(255, Math.max(0, (int) (f29Var.a().a * d)));
                    if (iMin != 255) {
                        paint5.setAlpha(iMin);
                    }
                    if (f29Var.a().d != null) {
                        canvas.save();
                    }
                    ee6 ee6Var4 = f29Var.a().d;
                    if (ee6Var4 != null) {
                        path4.reset();
                        ee6Var4.n(path4);
                        path4.transform(matrixB2);
                        canvas.clipPath(path4);
                    }
                    canvas.drawPath(path5, paint5);
                    if (f29Var.a().d != null) {
                        canvas.restore();
                    }
                }
                e39 e39Var7 = g39Var.c;
                if (e39Var7 == null || e39Var7.c <= 0.0f) {
                    kfaVar = kfaVar2;
                    dVar = dVar2;
                    i4 = i3;
                } else {
                    paint5.setAlpha((int) (f29Var.a().a * d));
                    paint5.setStyle(Paint.Style.STROKE);
                    e39 e39Var8 = g39Var.c;
                    if (e39Var8 != null) {
                        paint5.setColor(e39Var8.b);
                        c = 0;
                        int iMin2 = Math.min(255, Math.max(0, (int) (f29Var.a().a * d)));
                        if (iMin2 != 255) {
                            paint5.setAlpha(iMin2);
                        }
                    } else {
                        c = 0;
                    }
                    float[] fArr2 = (float[]) this.f4236i;
                    matrixB2.getValues(fArr2);
                    float f3 = fArr2[c];
                    if (f3 == 0.0f) {
                        kfaVar = kfaVar2;
                        dVar = dVar2;
                    } else {
                        double d2 = f3;
                        double d3 = fArr2[3];
                        kfaVar = kfaVar2;
                        dVar = dVar2;
                        double d4 = fArr2[1];
                        double d5 = fArr2[4];
                        if (d2 * d5 != d3 * d4) {
                            double dSqrt = Math.sqrt((d3 * d3) + (d2 * d2));
                            double d6 = d2 / dSqrt;
                            double d7 = d3 / dSqrt;
                            double d8 = (d7 * d5) + (d6 * d4);
                            double d9 = d4 - (d6 * d8);
                            double d10 = d5 - (d8 * d7);
                            double dSqrt2 = Math.sqrt((d10 * d10) + (d9 * d9));
                            if ((d10 / dSqrt2) * d6 < d7 * (d9 / dSqrt2)) {
                                dSqrt = -dSqrt;
                            }
                            fAbs = Math.abs(((b39) this.a).a ? (float) dSqrt : (float) dSqrt2);
                        }
                        e39Var = g39Var.c;
                        if (e39Var != null) {
                            paint5.setStrokeWidth(e39Var.c * fAbs);
                        }
                        e39Var2 = g39Var.c;
                        if (e39Var2 != null) {
                            str2 = e39Var2.d;
                            if (str2.equalsIgnoreCase("butt")) {
                                paint5.setStrokeCap(Paint.Cap.BUTT);
                            } else if (str2.equalsIgnoreCase("round")) {
                                paint5.setStrokeCap(Paint.Cap.ROUND);
                            } else if (str2.equalsIgnoreCase("square")) {
                                paint5.setStrokeCap(Paint.Cap.SQUARE);
                            }
                        }
                        e39Var3 = g39Var.c;
                        if (e39Var3 != null) {
                            str = e39Var3.e;
                            if (str.equalsIgnoreCase("miter")) {
                                paint5.setStrokeJoin(Paint.Join.MITER);
                            } else if (str.equalsIgnoreCase("round")) {
                                paint5.setStrokeJoin(Paint.Join.ROUND);
                            } else if (str.equalsIgnoreCase("bevel")) {
                                paint5.setStrokeJoin(Paint.Join.BEVEL);
                            }
                        }
                        e39Var4 = g39Var.c;
                        if (e39Var4 != null) {
                            paint5.setStrokeMiter(e39Var4.f * fAbs);
                        }
                        e39Var5 = g39Var.c;
                        if (e39Var5 != null) {
                            fArr = e39Var5.g;
                            if (fArr.length == 3) {
                                i4 = i3;
                            } else if (fArr[0] <= 0.0f || fArr[1] > 0.0f) {
                                f = fArr[0];
                                if (f < 1.0f) {
                                    f = 1.0f;
                                }
                                float f4 = f * fAbs;
                                f2 = fArr[1];
                                if (f2 < 0.1f) {
                                    f2 = 0.1f;
                                }
                                i4 = i3;
                                float[] fArr3 = new float[i4];
                                fArr3[0] = f4;
                                fArr3[1] = f2 * fAbs;
                                paint5.setPathEffect(new DashPathEffect(fArr3, fArr[i4] * fAbs));
                            } else {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        if (f29Var.a().d != null) {
                            canvas.save();
                        }
                        ee6Var = f29Var.a().d;
                        if (ee6Var != null) {
                            path4.reset();
                            ee6Var.n(path4);
                            path4.transform(matrixB2);
                            canvas.clipPath(path4);
                        }
                        canvas.drawPath(path5, paint5);
                        if (f29Var.a().d != null) {
                            canvas.restore();
                        }
                    }
                    fAbs = 0.0f;
                    e39Var = g39Var.c;
                    if (e39Var != null) {
                        paint5.setStrokeWidth(e39Var.c * fAbs);
                    }
                    e39Var2 = g39Var.c;
                    if (e39Var2 != null) {
                        str2 = e39Var2.d;
                        if (str2.equalsIgnoreCase("butt")) {
                            paint5.setStrokeCap(Paint.Cap.BUTT);
                        } else if (str2.equalsIgnoreCase("round")) {
                            paint5.setStrokeCap(Paint.Cap.ROUND);
                        } else if (str2.equalsIgnoreCase("square")) {
                            paint5.setStrokeCap(Paint.Cap.SQUARE);
                        }
                    }
                    e39Var3 = g39Var.c;
                    if (e39Var3 != null) {
                        str = e39Var3.e;
                        if (str.equalsIgnoreCase("miter")) {
                            paint5.setStrokeJoin(Paint.Join.MITER);
                        } else if (str.equalsIgnoreCase("round")) {
                            paint5.setStrokeJoin(Paint.Join.ROUND);
                        } else if (str.equalsIgnoreCase("bevel")) {
                            paint5.setStrokeJoin(Paint.Join.BEVEL);
                        }
                    }
                    e39Var4 = g39Var.c;
                    if (e39Var4 != null) {
                        paint5.setStrokeMiter(e39Var4.f * fAbs);
                    }
                    e39Var5 = g39Var.c;
                    if (e39Var5 != null) {
                        fArr = e39Var5.g;
                        if (fArr.length == 3) {
                            i4 = i3;
                        } else if (fArr[0] <= 0.0f) {
                            f = fArr[0];
                            if (f < 1.0f) {
                                f = 1.0f;
                            }
                            float f5 = f * fAbs;
                            f2 = fArr[1];
                            if (f2 < 0.1f) {
                                f2 = 0.1f;
                            }
                            i4 = i3;
                            float[] fArr4 = new float[i4];
                            fArr4[0] = f5;
                            fArr4[1] = f2 * fAbs;
                            paint5.setPathEffect(new DashPathEffect(fArr4, fArr[i4] * fAbs));
                        } else {
                            f = fArr[0];
                            if (f < 1.0f) {
                                f = 1.0f;
                            }
                            float f6 = f * fAbs;
                            f2 = fArr[1];
                            if (f2 < 0.1f) {
                                f2 = 0.1f;
                            }
                            i4 = i3;
                            float[] fArr5 = new float[i4];
                            fArr5[0] = f6;
                            fArr5[1] = f2 * fAbs;
                            paint5.setPathEffect(new DashPathEffect(fArr5, fArr[i4] * fAbs));
                        }
                    } else {
                        i4 = i3;
                    }
                    if (f29Var.a().d != null) {
                        canvas.save();
                    }
                    ee6Var = f29Var.a().d;
                    if (ee6Var != null) {
                        path4.reset();
                        ee6Var.n(path4);
                        path4.transform(matrixB2);
                        canvas.clipPath(path4);
                    }
                    canvas.drawPath(path5, paint5);
                    if (f29Var.a().d != null) {
                        canvas.restore();
                    }
                }
            } else {
                kfaVar = kfaVar2;
                dVar = dVar2;
                i4 = i3;
            }
            i3 = i4;
            kfaVar2 = kfaVar;
            dVar2 = dVar;
        }
        String str7 = f29Var.b;
        if (str7 != null) {
            Function2 function2 = (Function2) ((HashMap) tv8Var.g).get(str7);
            if (function2 != null) {
                Matrix matrixB3 = b(f29Var.a().c);
                canvas.save();
                canvas.concat(matrixB3);
                function2.invoke(canvas, Integer.valueOf(i2));
                canvas.restore();
            }
            w44 w44Var = (w44) ((HashMap) tv8Var.j).get(str7);
            if (w44Var != null) {
                Matrix matrixB4 = b(f29Var.a().c);
                canvas.save();
                canvas.concat(matrixB4);
                w44Var.invoke(canvas, Integer.valueOf(i2), Integer.valueOf((int) f29Var.a().b.a), Integer.valueOf((int) f29Var.a().b.b));
                canvas.restore();
            }
        }
    }

    public Matrix b(Matrix matrix) {
        Matrix matrix2 = (Matrix) ((kfa) this.d).d;
        matrix2.reset();
        b39 b39Var = (b39) this.a;
        matrix2.postScale(b39Var.d, b39Var.e);
        matrix2.postTranslate(b39Var.b, b39Var.c);
        matrix2.preConcat(matrix);
        return matrix2;
    }

    public tv8() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
        this.f4235h = new HashMap();
        this.f4236i = new HashMap();
        this.j = new HashMap();
    }

    public tv8(hv2 hv2Var, ei0 ei0Var) {
        wt9 wt9Var = new wt9(new Handler(Looper.getMainLooper()));
        this.a = new AtomicInteger();
        this.b = new HashSet();
        this.c = new PriorityBlockingQueue();
        this.d = new PriorityBlockingQueue();
        this.j = new ArrayList();
        this.e = hv2Var;
        this.f = ei0Var;
        this.f4235h = new lz6[4];
        this.g = wt9Var;
    }
}
