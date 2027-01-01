package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import defpackage.eh7;
import defpackage.fv0;
import defpackage.fw8;
import defpackage.ih7;
import defpackage.iw8;
import defpackage.mn0;
import defpackage.nn0;
import defpackage.q57;
import defpackage.qza;
import defpackage.uz2;
import defpackage.y02;
import defpackage.z3b;
import defpackage.zg0;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements iw8 {
    public static final eh7 d = new eh7("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new qza());
    public static final eh7 e = new eh7("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new fv0());
    public static final q57 f = new q57(17);
    public static final List g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));
    public final z3b a;
    public final mn0 b;
    public final q57 c = f;

    public b(mn0 mn0Var, z3b z3bVar) {
        this.b = mn0Var;
        this.a = z3bVar;
    }

    public static Bitmap c(MediaMetadataRetriever mediaMetadataRetriever, long j, int i2, int i3, int i4, uz2 uz2Var) {
        int i5;
        Bitmap bitmapCreateBitmap = null;
        if (Build.VERSION.SDK_INT >= 27 && i3 != Integer.MIN_VALUE && i4 != Integer.MIN_VALUE && uz2Var != uz2.f) {
            try {
                int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                int i7 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                int i8 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                if (i8 == 90 || i8 == 270) {
                    i7 = i6;
                    i6 = i7;
                }
                float fB = uz2Var.b(i6, i7, i3, i4);
                bitmapCreateBitmap = mediaMetadataRetriever.getScaledFrameAtTime(j, i2, Math.round(i6 * fB), Math.round(fB * i7));
            } catch (Throwable unused) {
            }
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = mediaMetadataRetriever.getFrameAtTime(j, i2);
        }
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            Iterator it = g.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Build.ID.startsWith((String) it.next())) {
                        break;
                    }
                }
            }
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
            i5 = Integer.parseInt(strExtractMetadata);
            int i9 = Integer.parseInt(strExtractMetadata2);
            if (i5 != 7) {
                Matrix matrix = new Matrix();
                matrix.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
            } else {
                Matrix matrix2 = new Matrix();
                matrix2.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
            }
        } else {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && i10 < 33) {
                try {
                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(36);
                    String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(35);
                    i5 = Integer.parseInt(strExtractMetadata3);
                    int i11 = Integer.parseInt(strExtractMetadata4);
                    if ((i5 != 7 || i5 == 6) && i11 == 6 && Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                        Matrix matrix3 = new Matrix();
                        matrix3.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix3, true);
                    }
                } catch (NumberFormatException unused2) {
                }
            }
        }
        if (bitmapCreateBitmap != null) {
            return bitmapCreateBitmap;
        }
        throw new RuntimeException() { // from class: com.bumptech.glide.load.resource.bitmap.VideoDecoder$VideoDecoderException
            private static final long serialVersionUID = -2556382523004027815L;
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.iw8
    public final fw8 a(Object obj, int i2, int i3, ih7 ih7Var) throws Exception {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        TimeUnit timeUnit = TimeUnit.DAYS;
        long jLongValue = ((Long) ih7Var.a(d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            zg0.p(y02.i(jLongValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
            return null;
        }
        Integer num = (Integer) ih7Var.a(e);
        if (num == null) {
            num = 2;
        }
        uz2 uz2Var = (uz2) ih7Var.a(uz2.f4327h);
        if (uz2Var == null) {
            uz2Var = uz2.g;
        }
        uz2 uz2Var2 = uz2Var;
        this.c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        boolean z = false;
        try {
            this.a.g(mediaMetadataRetriever, obj);
            Bitmap bitmapC = c(mediaMetadataRetriever, jLongValue, num.intValue(), i2, i3, uz2Var2);
            if (Build.VERSION.SDK_INT < 29) {
                mediaMetadataRetriever.release();
            } else if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
            } else if (mediaMetadataRetriever instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) mediaMetadataRetriever;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                    executorService.shutdown();
                    while (!zIsTerminated2) {
                        try {
                            zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                mediaMetadataRetriever.release();
            }
            return nn0.b(this.b, bitmapC);
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT < 29) {
                mediaMetadataRetriever.release();
                throw th;
            }
            if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
                throw th;
            }
            if (!(mediaMetadataRetriever instanceof ExecutorService)) {
                mediaMetadataRetriever.release();
                throw th;
            }
            ExecutorService executorService2 = (ExecutorService) mediaMetadataRetriever;
            if (executorService2 == ForkJoinPool.commonPool() || (zIsTerminated = executorService2.isTerminated())) {
                throw th;
            }
            executorService2.shutdown();
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService2.awaitTermination(1L, timeUnit);
                } catch (InterruptedException unused2) {
                    if (!z) {
                        executorService2.shutdownNow();
                        z = true;
                    }
                }
            }
            if (!z) {
                throw th;
            }
            Thread.currentThread().interrupt();
            throw th;
        }
    }

    @Override // defpackage.iw8
    public final boolean b(Object obj, ih7 ih7Var) {
        return true;
    }
}
