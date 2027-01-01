package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzefg {
    private final Context zza;
    private zzast zzb;

    public zzefg(Context context) {
        this.zza = context;
    }

    public final void zza() {
        this.zzb = zzass.zza(this.zza);
    }

    public final void zzb(zzasw zzaswVar) {
        this.zzb.zzb(zzaswVar);
    }

    public final void zzc() {
        this.zzb.zzc();
    }

    @Nullable
    public final zzasx zzd() {
        try {
            zzast zzastVar = this.zzb;
            if (zzastVar != null && zzastVar.zza()) {
                return zzastVar.zzd();
            }
        } catch (RemoteException unused) {
        }
        return null;
    }
}
