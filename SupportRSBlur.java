package jp.wasabeef.glide.transformations.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.renderscript.Allocation;
import androidx.renderscript.Element;
import androidx.renderscript.RenderScript;
import androidx.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class SupportRSBlur {
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    @TargetApi(18)
    public static Bitmap blur(Context context, Bitmap bitmap, int i2) throws Throwable {
        ScriptIntrinsicBlur scriptIntrinsicBlur;
        Allocation allocationCreateFromBitmap;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreateTyped;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = null;
        try {
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate2 = RenderScript.create(context);
            try {
                scriptIntrinsicBlurCreate2.setMessageHandler(new RenderScript.RSMessageHandler());
                allocationCreateFromBitmap = Allocation.createFromBitmap(scriptIntrinsicBlurCreate2, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                try {
                    scriptIntrinsicBlurCreateTyped = Allocation.createTyped(scriptIntrinsicBlurCreate2, allocationCreateFromBitmap.getType());
                    try {
                        scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(scriptIntrinsicBlurCreate2, Element.U8_4(scriptIntrinsicBlurCreate2));
                        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                        scriptIntrinsicBlurCreate.setRadius(i2);
                        scriptIntrinsicBlurCreate.forEach(scriptIntrinsicBlurCreateTyped);
                        scriptIntrinsicBlurCreateTyped.copyTo(bitmap);
                        RenderScript.releaseAllContexts();
                        allocationCreateFromBitmap.destroy();
                        scriptIntrinsicBlurCreateTyped.destroy();
                        scriptIntrinsicBlurCreate.destroy();
                        return bitmap;
                    } catch (Throwable th) {
                        th = th;
                        ScriptIntrinsicBlur scriptIntrinsicBlur2 = scriptIntrinsicBlurCreate;
                        scriptIntrinsicBlurCreate = scriptIntrinsicBlurCreate2;
                        scriptIntrinsicBlur = scriptIntrinsicBlur2;
                        if (scriptIntrinsicBlurCreate != null) {
                            RenderScript.releaseAllContexts();
                        }
                        if (allocationCreateFromBitmap != null) {
                            allocationCreateFromBitmap.destroy();
                        }
                        if (scriptIntrinsicBlurCreateTyped != null) {
                            scriptIntrinsicBlurCreateTyped.destroy();
                        }
                        if (scriptIntrinsicBlur != null) {
                            scriptIntrinsicBlur.destroy();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    scriptIntrinsicBlurCreateTyped = null;
                    scriptIntrinsicBlurCreate = scriptIntrinsicBlurCreate2;
                    scriptIntrinsicBlur = scriptIntrinsicBlurCreateTyped;
                    if (scriptIntrinsicBlurCreate != null) {
                        RenderScript.releaseAllContexts();
                    }
                    if (allocationCreateFromBitmap != null) {
                        allocationCreateFromBitmap.destroy();
                    }
                    if (scriptIntrinsicBlurCreateTyped != null) {
                        scriptIntrinsicBlurCreateTyped.destroy();
                    }
                    if (scriptIntrinsicBlur != null) {
                        scriptIntrinsicBlur.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                allocationCreateFromBitmap = null;
                scriptIntrinsicBlurCreateTyped = null;
            }
        } catch (Throwable th4) {
            th = th4;
            scriptIntrinsicBlur = null;
            allocationCreateFromBitmap = null;
            scriptIntrinsicBlurCreateTyped = null;
        }
    }
}
