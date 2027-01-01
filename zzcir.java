package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzcir extends zzcnr, zzcnu, zzbtq {
    Context getContext();

    void setBackgroundColor(int i2);

    void zzA(int i2);

    void zzB(int i2);

    @Nullable
    zzcig zzdn();

    void zzdo(boolean z);

    @Nullable
    zzcnf zzh();

    @Nullable
    zzbkd zzi();

    @Nullable
    Activity zzj();

    @Nullable
    com.google.android.gms.ads.internal.zza zzk();

    void zzl();

    String zzm();

    @Nullable
    String zzn();

    void zzo(int i2);

    int zzp();

    zzbke zzq();

    @Nullable
    zzcke zzr(String str);

    VersionInfoParcel zzs();

    void zzt(String str, zzcke zzckeVar);

    void zzu(boolean z, long j);

    void zzv(int i2);

    void zzw(zzcnf zzcnfVar);

    int zzx();

    int zzy();

    void zzz();
}
