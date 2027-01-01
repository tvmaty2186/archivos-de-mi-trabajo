package coil.decode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import coil.size.Scale;
import defpackage.ab9;
import defpackage.bu4;
import defpackage.bxb;
import defpackage.d42;
import defpackage.e42;
import defpackage.gv0;
import defpackage.h42;
import defpackage.i;
import defpackage.in8;
import defpackage.j2b;
import defpackage.je3;
import defpackage.jm9;
import defpackage.kh7;
import defpackage.l2c;
import defpackage.l8c;
import defpackage.m55;
import defpackage.m96;
import defpackage.oe3;
import defpackage.pe3;
import defpackage.qe3;
import defpackage.sw8;
import defpackage.vn2;
import defpackage.x20;
import defpackage.ys0;
import defpackage.zm0;
import java.util.Set;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements h42 {
    public final bu4 a;
    public final kh7 b;
    public final ab9 c;
    public final ExifOrientationPolicy d;

    public a(bu4 bu4Var, kh7 kh7Var, ab9 ab9Var, ExifOrientationPolicy exifOrientationPolicy) {
        this.a = bu4Var;
        this.b = kh7Var;
        this.c = ab9Var;
        this.d = exifOrientationPolicy;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    public static final d42 a(a aVar, BitmapFactory.Options options) throws Exception {
        vn2 vn2Var;
        boolean z;
        int i2;
        int iMin;
        double dMax;
        Bitmap bitmapCreateBitmap;
        je3 je3Var;
        int iC;
        boolean z2;
        int i3;
        kh7 kh7Var = aVar.b;
        bu4 bu4Var = aVar.a;
        zm0 zm0Var = new zm0(bu4Var.h());
        in8 in8Var = new in8(zm0Var);
        int i4 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(new ys0(in8Var.peek(), i4), null, options);
        Exception exc = (Exception) zm0Var.c;
        if (exc != null) {
            throw exc;
        }
        options.inJustDecodeBounds = false;
        Paint paint = oe3.a;
        String str = options.outMimeType;
        ExifOrientationPolicy exifOrientationPolicy = aVar.d;
        Set set = qe3.a;
        int i5 = pe3.$EnumSwitchMapping$0[exifOrientationPolicy.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    l2c.g();
                    return null;
                }
                je3Var = new je3(new gv0(new ys0(in8Var.peek(), i4)));
                iC = je3Var.c();
                if (iC != 2 || iC == 7 || iC == 4 || iC == 5) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                switch (je3Var.c()) {
                    case 3:
                    case 4:
                        i3 = 180;
                        break;
                    case 5:
                    case 8:
                        i3 = 270;
                        break;
                    case 6:
                    case 7:
                        i3 = 90;
                        break;
                    default:
                        i3 = 0;
                        break;
                }
                vn2Var = new vn2(z2, i3);
            } else {
                vn2Var = vn2.f4397i;
            }
        } else if (str == null || !qe3.a.contains(str)) {
            vn2Var = vn2.f4397i;
        } else {
            je3Var = new je3(new gv0(new ys0(in8Var.peek(), i4)));
            iC = je3Var.c();
            if (iC != 2) {
                z2 = true;
            } else {
                z2 = true;
            }
            switch (je3Var.c()) {
                case 3:
                case 4:
                    i3 = 180;
                    break;
                case 5:
                case 8:
                    i3 = 270;
                    break;
                case 6:
                case 7:
                    i3 = 90;
                    break;
                default:
                    i3 = 0;
                    break;
            }
            vn2Var = new vn2(z2, i3);
        }
        int i6 = vn2Var.b;
        boolean z3 = vn2Var.a;
        Exception exc2 = (Exception) zm0Var.c;
        if (exc2 != null) {
            throw exc2;
        }
        options.inMutable = false;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            kh7Var.getClass();
        }
        boolean z4 = kh7Var.g;
        Context context = kh7Var.a;
        jm9 jm9Var = kh7Var.c;
        options.inPremultiplied = z4;
        Bitmap.Config config = kh7Var.b;
        if ((z3 || i6 > 0) && (config == null || x20.B(config))) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (kh7Var.f && config == Bitmap.Config.ARGB_8888 && Intrinsics.b(options.outMimeType, "image/jpeg")) {
            config = Bitmap.Config.RGB_565;
        }
        if (i7 >= 26) {
            Bitmap.Config config2 = options.outConfig;
            Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
            if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                config = config3;
            }
        }
        options.inPreferredConfig = config;
        bxb bxbVarD = bu4Var.d();
        if ((bxbVarD instanceof sw8) && Intrinsics.b(jm9Var, jm9.c)) {
            options.inSampleSize = 1;
            options.inScaled = true;
            options.inDensity = ((sw8) bxbVarD).f4152i;
            options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
            i4 = 1;
            context = context;
            z = false;
        } else {
            int i8 = options.outWidth;
            if (i8 <= 0 || (i2 = options.outHeight) <= 0) {
                options.inSampleSize = 1;
                z = false;
                options.inScaled = false;
            } else {
                int i9 = (i6 == 90 || i6 == 270) ? i2 : i8;
                if (i6 != 90 && i6 != 270) {
                    i8 = i2;
                }
                Scale scale = kh7Var.d;
                jm9 jm9Var2 = jm9.c;
                int iE = Intrinsics.b(jm9Var, jm9Var2) ? i9 : i.e(jm9Var.a, scale);
                int iE2 = Intrinsics.b(jm9Var, jm9Var2) ? i8 : i.e(jm9Var.b, scale);
                int iHighestOneBit = Integer.highestOneBit(i9 / iE);
                int iHighestOneBit2 = Integer.highestOneBit(i8 / iE2);
                int[] iArr = e42.$EnumSwitchMapping$0;
                int i10 = iArr[scale.ordinal()];
                if (i10 == 1) {
                    iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                } else {
                    if (i10 != 2) {
                        l2c.g();
                        return null;
                    }
                    iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                }
                if (iMin < 1) {
                    iMin = 1;
                }
                options.inSampleSize = iMin;
                double d = i9;
                context = context;
                double d2 = iMin;
                double d3 = ((double) iE) / (d / d2);
                double d4 = ((double) iE2) / (((double) i8) / d2);
                int i11 = iArr[scale.ordinal()];
                if (i11 == 1) {
                    dMax = Math.max(d3, d4);
                } else {
                    if (i11 != 2) {
                        l2c.g();
                        return null;
                    }
                    dMax = Math.min(d3, d4);
                }
                if (kh7Var.e && dMax > 1.0d) {
                    dMax = 1.0d;
                }
                boolean z5 = dMax == 1.0d;
                options.inScaled = !z5;
                if (!z5) {
                    if (dMax > 1.0d) {
                        options.inDensity = m96.b(2.147483647E9d / dMax);
                        options.inTargetDensity = Integer.MAX_VALUE;
                    } else {
                        options.inDensity = Integer.MAX_VALUE;
                        options.inTargetDensity = m96.b(2.147483647E9d * dMax);
                    }
                }
                z = false;
                i4 = 1;
            }
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new ys0(in8Var, i4), null, options);
            in8Var.close();
            Exception exc3 = (Exception) zm0Var.c;
            if (exc3 != null) {
                throw exc3;
            }
            if (bitmapDecodeStream == null) {
                j2b.h("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                return null;
            }
            bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
            if (z3 || i6 > 0) {
                Matrix matrix = new Matrix();
                float width = bitmapDecodeStream.getWidth() / 2.0f;
                float height = bitmapDecodeStream.getHeight() / 2.0f;
                if (z3) {
                    matrix.postScale(-1.0f, 1.0f, width, height);
                }
                if (i6 > 0) {
                    matrix.postRotate(i6, width, height);
                }
                RectF rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                matrix.mapRect(rectF);
                float f = rectF.left;
                if (f != 0.0f || rectF.top != 0.0f) {
                    matrix.postTranslate(-f, -rectF.top);
                }
                if (i6 == 90 || i6 == 270) {
                    int height2 = bitmapDecodeStream.getHeight();
                    int width2 = bitmapDecodeStream.getWidth();
                    Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                    if (config4 == null) {
                        config4 = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                    bitmapCreateBitmap.getClass();
                } else {
                    int width3 = bitmapDecodeStream.getWidth();
                    int height3 = bitmapDecodeStream.getHeight();
                    Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                    if (config5 == null) {
                        config5 = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                    bitmapCreateBitmap.getClass();
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, oe3.a);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            }
            return new d42(new BitmapDrawable(context.getResources(), bitmapDecodeStream), (options.inSampleSize > 1 || options.inScaled) ? true : z);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(in8Var, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        BitmapFactoryDecoder$decode$1 bitmapFactoryDecoder$decode$1;
        ab9 ab9Var;
        Throwable th;
        ab9 ab9Var2;
        if (continuationImpl instanceof BitmapFactoryDecoder$decode$1) {
            bitmapFactoryDecoder$decode$1 = (BitmapFactoryDecoder$decode$1) continuationImpl;
            int i2 = bitmapFactoryDecoder$decode$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bitmapFactoryDecoder$decode$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, continuationImpl);
            }
        } else {
            bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, continuationImpl);
        }
        Object obj = bitmapFactoryDecoder$decode$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bitmapFactoryDecoder$decode$1.label;
        try {
            if (i3 == 0) {
                b.b(obj);
                bitmapFactoryDecoder$decode$1.L$0 = this;
                ab9Var = this.c;
                bitmapFactoryDecoder$decode$1.L$1 = ab9Var;
                bitmapFactoryDecoder$decode$1.label = 1;
                if (ab9Var.c(bitmapFactoryDecoder$decode$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ab9Var2 = (ab9) bitmapFactoryDecoder$decode$1.L$0;
                try {
                    b.b(obj);
                    d42 d42Var = (d42) obj;
                    ab9Var2.e();
                    return d42Var;
                } catch (Throwable th2) {
                    th = th2;
                    ab9Var2.e();
                    throw th;
                }
            }
            ab9 ab9Var3 = (ab9) bitmapFactoryDecoder$decode$1.L$1;
            a aVar = (a) bitmapFactoryDecoder$decode$1.L$0;
            b.b(obj);
            ab9Var = ab9Var3;
            this = aVar;
            Function0<d42> function0 = new Function0<d42>() { // from class: coil.decode.BitmapFactoryDecoder$decode$2$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final d42 invoke() {
                    return a.a(this.this$0, new BitmapFactory.Options());
                }
            };
            bitmapFactoryDecoder$decode$1.L$0 = ab9Var;
            bitmapFactoryDecoder$decode$1.L$1 = null;
            bitmapFactoryDecoder$decode$1.label = 2;
            Object objA = kotlinx.coroutines.b.a(function0, bitmapFactoryDecoder$decode$1);
            if (objA != coroutine_suspended) {
                ab9 ab9Var4 = ab9Var;
                obj = objA;
                ab9Var2 = ab9Var4;
                d42 d42Var2 = (d42) obj;
                ab9Var2.e();
                return d42Var2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            ab9 ab9Var5 = ab9Var;
            th = th3;
            ab9Var2 = ab9Var5;
            ab9Var2.e();
            throw th;
        }
    }
}
