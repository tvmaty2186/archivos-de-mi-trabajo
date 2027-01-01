package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcln extends zzchx {
    private final zzcis zzc;

    @Nullable
    private zzclo zzd;
    private Uri zze;
    private zzchw zzf;
    private boolean zzg;
    private int zzh;

    public zzcln(Context context, zzcis zzcisVar) {
        super(context);
        this.zzh = 1;
        this.zzg = false;
        this.zzc = zzcisVar;
        zzcisVar.zza(this);
    }

    private final boolean zzu() {
        int i2 = this.zzh;
        return (i2 == 1 || i2 == 2 || this.zzd == null) ? false : true;
    }

    private final void zzv(int i2) {
        if (i2 == 4) {
            this.zzc.zze();
            this.zzb.zzd();
        } else if (this.zzh == 4) {
            this.zzc.zzf();
            this.zzb.zze();
        }
        this.zzh = i2;
    }

    @Override // android.view.View
    public final String toString() {
        String name = zzcln.class.getName();
        String hexString = Integer.toHexString(hashCode());
        return ij6.q(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final String zza() {
        return "ImmersivePlayer";
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzb(zzchw zzchwVar) {
        this.zzf = zzchwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzc(@Nullable String str) {
        if (str != null) {
            Uri uri = Uri.parse(str);
            this.zze = uri;
            this.zzd = new zzclo(uri.toString());
            zzv(3);
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclm
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzr();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzd() {
        com.google.android.gms.ads.internal.util.zze.zza("AdImmersivePlayerView stop");
        zzclo zzcloVar = this.zzd;
        if (zzcloVar != null) {
            zzcloVar.zzd();
            this.zzd = null;
            zzv(1);
        }
        this.zzc.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zze() {
        com.google.android.gms.ads.internal.util.zze.zza("AdImmersivePlayerView play");
        if (zzu()) {
            this.zzd.zzb();
            zzv(4);
            this.zza.zza();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzs();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzf() {
        com.google.android.gms.ads.internal.util.zze.zza("AdImmersivePlayerView pause");
        if (zzu() && this.zzd.zza()) {
            this.zzd.zzc();
            zzv(5);
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcll
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzt();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzg() {
        return zzu() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzh() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzi(int i2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 27);
        sb.append("AdImmersivePlayerView seek ");
        sb.append(i2);
        com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzk() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzl() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzm() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzn() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzo() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzp() {
        return zzu() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzchx, com.google.android.gms.internal.ads.zzciu
    public final void zzq() {
        if (this.zzd != null) {
            this.zzb.zzc();
        }
    }

    public final /* synthetic */ void zzr() {
        zzchw zzchwVar = this.zzf;
        if (zzchwVar != null) {
            zzchwVar.zzb();
        }
    }

    public final /* synthetic */ void zzs() {
        zzchw zzchwVar = this.zzf;
        if (zzchwVar != null) {
            if (!this.zzg) {
                zzchwVar.zzk();
                this.zzg = true;
            }
            this.zzf.zzc();
        }
    }

    public final /* synthetic */ void zzt() {
        zzchw zzchwVar = this.zzf;
        if (zzchwVar != null) {
            zzchwVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzj(float f, float f2) {
    }
}
