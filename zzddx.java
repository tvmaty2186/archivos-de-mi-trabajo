package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzddx {
    @Nullable
    public static final zzcer zza(Context context, VersionInfoParcel versionInfoParcel, zzflq zzflqVar, zzcen zzcenVar) {
        zzceo zzceoVar = zzflqVar.zzA;
        if (zzceoVar == null) {
            return null;
        }
        zzflv zzflvVar = zzflqVar.zzs;
        return new zzcem(context, versionInfoParcel, zzceoVar, zzflvVar != null ? zzflvVar.zzb : null, zzcenVar);
    }
}
