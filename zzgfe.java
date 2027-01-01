package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgfe {
    private static zzgfe zzb;
    final zzgfa zza;

    private zzgfe(Context context) {
        this.zza = zzgfa.zza(context);
        zzgez.zza(context);
    }

    public static final zzgfe zza(Context context) {
        zzgfe zzgfeVar;
        synchronized (zzgfe.class) {
            try {
                if (zzb == null) {
                    zzb = new zzgfe(context);
                }
                zzgfeVar = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgfeVar;
    }

    public final void zzb(@Nullable zzgey zzgeyVar) throws IOException {
        synchronized (zzgfe.class) {
            zzgfa zzgfaVar = this.zza;
            zzgfaVar.zzf("vendor_scoped_gpid_v2_id");
            zzgfaVar.zzf("vendor_scoped_gpid_v2_creation_time");
        }
    }
}
