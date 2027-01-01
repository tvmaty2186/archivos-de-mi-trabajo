package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.TextureView;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzchx extends TextureView implements zzciu {
    protected final zzcil zza;
    protected final zzciv zzb;

    public zzchx(Context context) {
        super(context);
        this.zza = new zzcil();
        this.zzb = new zzciv(context, this);
    }

    public abstract String zza();

    public abstract void zzb(zzchw zzchwVar);

    public abstract void zzc(@Nullable String str);

    public abstract void zzd();

    public abstract void zze();

    public abstract void zzf();

    public abstract int zzg();

    public abstract int zzh();

    public abstract void zzi(int i2);

    public abstract void zzj(float f, float f2);

    public abstract int zzk();

    public abstract int zzl();

    public abstract long zzm();

    public abstract long zzn();

    public abstract long zzo();

    public abstract int zzp();

    public abstract void zzq();

    @Nullable
    public Integer zzw() {
        return null;
    }

    public void zzx(@Nullable String str, @Nullable String[] strArr, @Nullable Integer num) {
        zzc(str);
    }

    public void zzA(int i2) {
    }

    public void zzB(int i2) {
    }

    public void zzC(int i2) {
    }

    public void zzy(int i2) {
    }

    public void zzz(int i2) {
    }
}
