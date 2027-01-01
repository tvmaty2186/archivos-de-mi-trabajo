package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.internal.ads.zzati;
import com.google.android.gms.internal.ads.zzaud;
import com.google.android.gms.internal.ads.zzavf;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzcha;
import defpackage.zu5;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbl {
    private static zzaud zza;
    private static final Object zzb = new Object();

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x0010, B:9:0x0014, B:11:0x001d, B:13:0x002f, B:17:0x003b, B:16:0x0036, B:18:0x003d), top: B:22:0x0010 }] */
    public zzbl(Context context) {
        zzaud zzaudVarZza;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (zzb) {
            try {
                if (zza == null) {
                    zzbjr.zza(context);
                    if (ClientLibraryUtils.isPackageSide()) {
                        zzaudVarZza = zzavf.zza(context, null);
                    } else {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfF)).booleanValue()) {
                            zzaudVarZza = zzay.zzb(context);
                        } else {
                            zzaudVarZza = zzavf.zza(context, null);
                        }
                    }
                    zza = zzaudVarZza;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zu5 zza(String str) {
        zzcha zzchaVar = new zzcha();
        zza.zzb(new zzbk(str, null, zzchaVar));
        return zzchaVar;
    }

    public final zu5 zzb(int i2, String str, @Nullable Map map, @Nullable byte[] bArr) {
        zzbi zzbiVar = new zzbi(null);
        zzbg zzbgVar = new zzbg(this, str, zzbiVar);
        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
        zzbh zzbhVar = new zzbh(this, i2, str, zzbiVar, zzbgVar, bArr, map, zzlVar);
        if (com.google.android.gms.ads.internal.util.client.zzl.zzj()) {
            try {
                zzlVar.zzb(str, "GET", zzbhVar.zzm(), zzbhVar.zzn());
            } catch (zzati e) {
                String message = e.getMessage();
                int i3 = zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi(message);
            }
        }
        zza.zzb(zzbhVar);
        return zzbiVar;
    }
}
