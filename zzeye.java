package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Strings;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeye implements zzfdv {

    @Nullable
    private final zzfip zza;

    public zzeye(@Nullable zzfip zzfipVar) {
        this.zza = zzfipVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zzfip zzfipVar = this.zza;
        if (zzfipVar == null) {
            return zzheh.zza(new zzeyd(null));
        }
        String strZza = zzfipVar.zza();
        return Strings.isEmptyOrWhitespace(strZza) ? zzheh.zza(new zzeyd(null)) : zzheh.zza(new zzeyd(strZza));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 15;
    }
}
