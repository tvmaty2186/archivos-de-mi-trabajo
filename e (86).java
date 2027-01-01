package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.a0;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import defpackage.ki1;
import defpackage.l8c;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e {
    public final Context a;

    public e(Context context, int i2) {
        switch (i2) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            default:
                this.a = context;
                break;
        }
    }

    public n0 a() {
        try {
            File externalCacheDir = this.a.getExternalCacheDir();
            if (externalCacheDir != null) {
                File file = new File(externalCacheDir, "com.moloco.sdk.xenoss.sdkdevkit.android.cache");
                file.mkdir();
                if (file.exists()) {
                    return new m0(file);
                }
            }
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", null, false, 12, null);
            return new l0(new a0("Failed to create cache directory in external storage", 102));
        } catch (IOException e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e, false, 8, null);
            return new l0(new a0("Failed to create cache directory in external storage", 101));
        } catch (SecurityException e2) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e2, false, 8, null);
            return new l0(new a0("Failed to create cache directory in external storage", 100));
        } catch (Exception e3) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e3, false, 8, null);
            return new l0(new a0("Failed to create cache directory in external storage", 200));
        }
    }

    public String b(String str) {
        InputStream inputStreamOpen = this.a.getAssets().open(str);
        inputStreamOpen.getClass();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
        try {
            String strG = ki1.G(bufferedReader);
            bufferedReader.close();
            return strG;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(bufferedReader, th);
                throw th2;
            }
        }
    }

    public n0 c() {
        Context context = this.a;
        try {
            if (context.getCacheDir() != null) {
                File file = new File(context.getCacheDir(), "com.moloco.sdk.xenoss.sdkdevkit.android.cache");
                file.mkdir();
                if (file.exists()) {
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Able to write to internal storage cache directory", false, 4, null);
                    return new m0(file);
                }
            }
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in internal storage", null, false, 12, null);
            return new l0(new a0("Failed to create cache directory in internal storage", 102));
        } catch (IOException e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e, false, 8, null);
            return new l0(new a0("Failed to create cache directory in internal storage", 101));
        } catch (SecurityException e2) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e2, false, 8, null);
            return new l0(new a0("Failed to create cache directory in internal storage", 100));
        } catch (Exception e3) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e3, false, 8, null);
            return new l0(new a0("Failed to create cache directory in internal storage", 200));
        }
    }
}
