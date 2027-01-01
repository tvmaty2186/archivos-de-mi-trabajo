package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfxp implements zzfxs {
    private static final zzfxp zza = new zzfxp(new zzfxt());
    private Date zzb;
    private boolean zzc;
    private final zzfxt zzd;
    private boolean zze;

    private zzfxp(zzfxt zzfxtVar) {
        this.zzd = zzfxtVar;
    }

    public static zzfxp zza() {
        return zza;
    }

    public final Date zzb() {
        Date date = this.zzb;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public final void zzc(@NonNull Context context) {
        if (this.zzc) {
            return;
        }
        zzfxt zzfxtVar = this.zzd;
        zzfxtVar.zzd(context);
        zzfxtVar.zzh(this);
        zzfxtVar.zze();
        this.zze = zzfxtVar.zza;
        this.zzc = true;
    }

    @Override // com.google.android.gms.internal.ads.zzfxs
    public final void zzd(boolean z) {
        if (!this.zze && z) {
            Date date = new Date();
            Date date2 = this.zzb;
            if (date2 == null || date.after(date2)) {
                this.zzb = date;
                if (this.zzc) {
                    Iterator it = zzfxr.zza().zzf().iterator();
                    while (it.hasNext()) {
                        ((zzfwk) it.next()).zzg().zzn(zzb());
                    }
                }
            }
        }
        this.zze = z;
    }
}
