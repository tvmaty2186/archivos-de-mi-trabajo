package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public static final i a = new i();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c cVar, float f, ContinuationImpl continuationImpl) {
        e.a aVar;
        Bitmap bitmap;
        Throwable th;
        if (continuationImpl instanceof e.a) {
            aVar = (e.a) continuationImpl;
            int i2 = aVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.d = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new e.a(this, continuationImpl);
            }
        } else {
            aVar = new e.a(this, continuationImpl);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.d;
        if (i3 == 0) {
            kotlin.b.b(obj);
            int width = cVar.getWidth();
            int height = cVar.getHeight();
            if (width <= 0 || height <= 0) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "WebViewRenderingChecker", "Skipping rendering check: WebView has zero size (" + width + 'x' + height + ')', null, false, 12, null);
                return Boxing.boxBoolean(false);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            try {
                cVar.draw(new Canvas(bitmapCreateBitmap));
                pa2 pa2Var = ow2.a;
                e.b bVar = new e.b(bitmapCreateBitmap, f, null);
                aVar.a = bitmapCreateBitmap;
                aVar.d = 1;
                Object objS = ki1.S(pa2Var, bVar, aVar);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bitmap = bitmapCreateBitmap;
                obj = objS;
            } catch (Throwable th2) {
                bitmap = bitmapCreateBitmap;
                th = th2;
                bitmap.recycle();
                throw th;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bitmap = (Bitmap) aVar.a;
            try {
                kotlin.b.b(obj);
            } catch (Throwable th3) {
                th = th3;
                bitmap.recycle();
                throw th;
            }
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        bitmap.recycle();
        return Boxing.boxBoolean(zBooleanValue);
    }
}
