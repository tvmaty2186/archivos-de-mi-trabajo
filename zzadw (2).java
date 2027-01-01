package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzadw extends Surface {
    private static int zzb;
    private static boolean zzc;
    public final boolean zza;
    private final zzadv zzd;
    private boolean zze;

    public /* synthetic */ zzadw(zzadv zzadvVar, SurfaceTexture surfaceTexture, boolean z, byte[] bArr) {
        super(surfaceTexture);
        this.zzd = zzadvVar;
        this.zza = z;
    }

    public static synchronized boolean zza(Context context) {
        int i2;
        if (!zzc) {
            try {
                if (zzdy.zza(context)) {
                    i2 = zzdy.zzb() ? 1 : 2;
                } else {
                    i2 = 0;
                }
            } catch (zzdx e) {
                zzeh.zze("PlaceholderSurface", "Failed to determine secure mode due to GL error: ".concat(String.valueOf(e.getMessage())));
            }
            zzb = i2;
            zzc = true;
        }
        return zzb != 0;
    }

    public static zzadw zzb(Context context, boolean z) {
        boolean z2 = true;
        if (z && !zza(context)) {
            z2 = false;
        }
        zzgvz.zzh(z2);
        return new zzadv().zza(z ? zzb : 0);
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        zzadv zzadvVar = this.zzd;
        synchronized (zzadvVar) {
            try {
                if (!this.zze) {
                    zzadvVar.zzb();
                    this.zze = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
