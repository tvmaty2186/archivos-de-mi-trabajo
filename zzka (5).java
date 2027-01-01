package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzka {
    public static final /* synthetic */ int zzB = 0;
    zzjk zzA;
    final Context zza;
    zzdp zzb;
    zzgwr zzc;
    zzgwr zzd;
    zzgwr zze;
    zzgwr zzf;
    zzgwr zzg;
    zzgvq zzh;
    Looper zzi;
    int zzj;
    zzd zzk;
    int zzl;
    boolean zzm;
    zznq zzn;
    zznp zzo;
    long zzp;
    long zzq;
    int zzr;
    int zzs;
    int zzt;
    int zzu;
    boolean zzv;
    boolean zzw;
    String zzx;
    boolean zzy;
    boolean zzz;

    static {
        String str = zzfq.zza;
        String strZza = zzgvh.zza(Build.DEVICE);
        if (strZza.contains("emulator") || strZza.contains("emu64a") || strZza.contains("emu64x") || strZza.contains("generic")) {
            return;
        }
        strZza.contains("vsoc");
    }

    public zzka(final Context context, final zznn zznnVar) {
        zzgwr zzgwrVar = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjz
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i2 = zzka.zzB;
                return zznnVar;
            }
        };
        zzgwr zzgwrVar2 = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzju
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i2 = zzka.zzB;
                return new zzxf(context, new zzagk());
            }
        };
        zzgwr zzgwrVar3 = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjv
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i2 = zzka.zzB;
                return new zzabi(context);
            }
        };
        zzjt zzjtVar = zzjt.zza;
        zzgwr zzgwrVar4 = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjw
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i2 = zzka.zzB;
                return zzace.zzh(context);
            }
        };
        zzjs zzjsVar = zzjs.zza;
        context.getClass();
        this.zza = context;
        this.zzc = zzgwrVar;
        this.zzd = zzgwrVar2;
        this.zze = zzgwrVar3;
        this.zzf = zzjtVar;
        this.zzg = zzgwrVar4;
        this.zzh = zzjsVar;
        this.zzi = zzfq.zzf();
        this.zzk = zzd.zza;
        this.zzl = 1;
        this.zzm = true;
        this.zzn = zznq.zzc;
        this.zzo = zznp.zza;
        this.zzA = new zzjk(0.97f, 1.03f, 1000L, 1.0E-7f, zzfq.zzt(20L), zzfq.zzt(500L), 0.999f, null);
        this.zzb = zzdp.zza;
        this.zzp = 500L;
        this.zzq = 2000L;
        this.zzr = 600000;
        this.zzs = Integer.MAX_VALUE;
        this.zzt = Integer.MAX_VALUE;
        this.zzu = 600000;
        this.zzv = true;
        this.zzx = "";
        this.zzj = -1000;
        if (Build.VERSION.SDK_INT >= 35) {
            int i2 = zzjq.zza;
        }
        this.zzy = true;
        this.zzz = true;
    }
}
