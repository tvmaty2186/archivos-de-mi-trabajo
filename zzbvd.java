package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbvd {
    private final Object zza = new Object();
    private final Object zzb = new Object();

    @Nullable
    private zzbvm zzc;
    private zzbvm zzd;

    private static final Context zzd(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    private static final boolean zze(Context context) {
        if (((Boolean) zzbly.zzc.zze()).booleanValue()) {
            return false;
        }
        return com.google.android.gms.ads.internal.util.zzs.zzk(zzd(context)).zza().toLowerCase(Locale.ROOT).equals("ru");
    }

    public final zzbvm zza(Context context, VersionInfoParcel versionInfoParcel, zzfrw zzfrwVar) {
        zzbvm zzbvmVar;
        String str;
        synchronized (this.zzb) {
            try {
                if (this.zzd == null) {
                    Context contextZzd = zzd(context);
                    if (zze(context)) {
                        str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzc);
                    } else {
                        str = (String) zzbmc.zza.zze();
                    }
                    this.zzd = new zzbvm(contextZzd, versionInfoParcel, str, zzfrwVar);
                }
                zzbvmVar = this.zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbvmVar;
    }

    public final zzbvm zzb(Context context, VersionInfoParcel versionInfoParcel, @Nullable zzfrw zzfrwVar) {
        zzbvm zzbvmVar;
        String str;
        synchronized (this.zza) {
            try {
                if (this.zzc == null) {
                    if (zze(context)) {
                        str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzc);
                    } else if (((Boolean) zzbly.zzh.zze()).booleanValue()) {
                        str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zza);
                    } else {
                        str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzb);
                    }
                    this.zzc = new zzbvm(zzd(context), versionInfoParcel, str, zzfrwVar);
                }
                zzbvmVar = this.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbvmVar;
    }

    public final void zzc() {
        synchronized (this.zza) {
            try {
                zzbvm zzbvmVar = this.zzc;
                if (zzbvmVar != null) {
                    zzbvmVar.zzc();
                    this.zzc = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
