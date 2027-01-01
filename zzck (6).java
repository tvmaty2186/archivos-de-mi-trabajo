package com.google.android.gms.internal.measurement;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzck implements zzci {
    @Override // com.google.android.gms.internal.measurement.zzci
    public final /* synthetic */ String zza(File file, String str, zzco zzcoVar) {
        return zza(new File(file, str).getPath(), zzcoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final /* synthetic */ String zzb(String str, zzco zzcoVar, zzcl zzclVar) {
        return zzch.zza(this, str, zzcoVar, zzclVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final /* synthetic */ String zza(String str) {
        return zza(str, zzco.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final /* synthetic */ String zza(File file, String str) {
        return zza(file, str, zzco.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final /* synthetic */ String zza(String str, zzco zzcoVar) {
        return zzb(str, zzcoVar, zzcl.RAW_FILE_IO_TYPE);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final String zza(String str, zzco zzcoVar, zzcl zzclVar) {
        return str;
    }
}
