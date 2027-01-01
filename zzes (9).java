package com.google.ads.interactivemedia.v3.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.ads.interactivemedia.v3.impl.data.ImageSize;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzes {
    private final zzub zza;
    private final float zzb;

    public zzes(ExecutorService executorService, float f) {
        this.zzb = f;
        this.zza = zzuh.zzb(executorService);
    }

    public final Task zza(final String str, final ImageSize imageSize) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Callable callable = new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zzer
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzb(str, imageSize);
            }
        };
        zzub zzubVar = this.zza;
        zzts.zzi(zzubVar.submit(callable), new zzeq(this, taskCompletionSource, str), zzubVar);
        return taskCompletionSource.getTask();
    }

    public final /* synthetic */ Bitmap zzb(String str, ImageSize imageSize) {
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str).openConnection().getInputStream());
        if (bitmapDecodeStream == null) {
            return null;
        }
        if (imageSize.width() == bitmapDecodeStream.getWidth() && imageSize.height() == bitmapDecodeStream.getHeight()) {
            float f = this.zzb;
            int i2 = zzsj.zza;
            double d = f;
            if (Math.copySign(1.0d - d, 1.0d) > 0.1d && d != 1.0d && (!Double.isNaN(1.0d) || !Double.isNaN(d))) {
                return Bitmap.createScaledBitmap(bitmapDecodeStream, (int) (f * bitmapDecodeStream.getWidth()), (int) (bitmapDecodeStream.getHeight() * f), true);
            }
        }
        return bitmapDecodeStream;
    }
}
