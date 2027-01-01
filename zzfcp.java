package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.zu5;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfcp implements zzfdv {
    private final Context zza;
    private final zzher zzb;
    private final zzfmj zzc;
    private final VersionInfoParcel zzd;

    public zzfcp(Context context, zzher zzherVar, zzfmj zzfmjVar, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = zzherVar;
        this.zzc = zzfmjVar;
        this.zzd = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return this.zzb.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfco
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 53;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x0046 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0058 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00d3 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f1 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    public final /* synthetic */ zzfcq zzc() {
        zzgey zzgeyVar;
        boolean z;
        boolean zZze;
        zzgfd zzgfdVarZzh;
        zzgez zzgezVarZza;
        try {
            Context context = this.zza;
            boolean zZza = this.zzc.zza();
            zzgey zzgeyVar2 = new zzgey();
            zzgey zzgeyVar3 = new zzgey();
            boolean zZzc = true;
            if (zZza) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzem)).booleanValue()) {
                    return new zzfcq(true);
                }
            }
            if (!zZza) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzei)).booleanValue()) {
                    zzgeyVar2 = zzgfc.zzh(context).zzi(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzet)).longValue(), com.google.android.gms.ads.internal.zzt.zzh().zzp().zzx());
                } else if (zZza) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzek)).booleanValue()) {
                        zzgeyVar2 = zzgfc.zzh(context).zzi(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzet)).longValue(), com.google.android.gms.ads.internal.zzt.zzh().zzp().zzx());
                    }
                }
            } else if (zZza) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzek)).booleanValue()) {
                    zzgeyVar2 = zzgfc.zzh(context).zzi(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzet)).longValue(), com.google.android.gms.ads.internal.zzt.zzh().zzp().zzx());
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeq)).booleanValue()) {
                if (this.zzd.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzep)).intValue()) {
                    zzgfd.zzh(context).zzj();
                }
            }
            if (zZza) {
                if (zZza) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzel)).booleanValue()) {
                        zzgfdVarZzh = zzgfd.zzh(context);
                        zzgezVarZza = zzgez.zza(context);
                        if (this.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzep)).intValue()) {
                            zzgeyVar3 = zzgfdVarZzh.zzi(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeu)).longValue(), com.google.android.gms.ads.internal.zzt.zzh().zzp().zzx());
                            zZzc = zzgezVarZza.zzc();
                        }
                        zZze = zzgezVarZza.zze();
                        zzgeyVar = zzgeyVar3;
                        z = zZzc;
                    }
                }
                zzgeyVar = zzgeyVar3;
                z = true;
                zZze = true;
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzej)).booleanValue()) {
                    zzgfdVarZzh = zzgfd.zzh(context);
                    zzgezVarZza = zzgez.zza(context);
                    if (this.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzep)).intValue()) {
                        zzgeyVar3 = zzgfdVarZzh.zzi(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeu)).longValue(), com.google.android.gms.ads.internal.zzt.zzh().zzp().zzx());
                        zZzc = zzgezVarZza.zzc();
                    }
                    zZze = zzgezVarZza.zze();
                    zzgeyVar = zzgeyVar3;
                    z = zZzc;
                } else {
                    if (zZza) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzel)).booleanValue()) {
                            zzgfdVarZzh = zzgfd.zzh(context);
                            zzgezVarZza = zzgez.zza(context);
                            if (this.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzep)).intValue()) {
                                zzgeyVar3 = zzgfdVarZzh.zzi(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeu)).longValue(), com.google.android.gms.ads.internal.zzt.zzh().zzp().zzx());
                                zZzc = zzgezVarZza.zzc();
                            }
                            zZze = zzgezVarZza.zze();
                            zzgeyVar = zzgeyVar3;
                            z = zZzc;
                        }
                    }
                    zzgeyVar = zzgeyVar3;
                    z = true;
                    zZze = true;
                }
            }
            return new zzfcq(zzgeyVar2, zzgeyVar, z, zZze, zZza);
        } catch (IOException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "PerAppIdSignal");
            return new zzfcq(this.zzc.zza());
        }
    }
}
