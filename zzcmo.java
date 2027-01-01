package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.TrafficStats;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcmo {
    public static final zzcly zza(final Context context, final zzcoj zzcojVar, final String str, final boolean z, final boolean z2, @Nullable final zzbbo zzbboVar, @Nullable final zzbky zzbkyVar, final VersionInfoParcel versionInfoParcel, @Nullable zzbkg zzbkgVar, @Nullable final com.google.android.gms.ads.internal.zzn zznVar, @Nullable final com.google.android.gms.ads.internal.zza zzaVar, final zzbiq zzbiqVar, @Nullable final zzflq zzflqVar, @Nullable final zzflt zzfltVar, @Nullable final zzemc zzemcVar, @Nullable final zzfmn zzfmnVar, @Nullable final zzeaw zzeawVar) throws zzcmn {
        zzbjr.zza(context);
        try {
            final zzbkg zzbkgVar2 = null;
            zzgwr zzgwrVar = new zzgwr(context, zzcojVar, str, z, z2, zzbboVar, zzbkyVar, versionInfoParcel, zzbkgVar2, zznVar, zzaVar, zzbiqVar, zzflqVar, zzfltVar, zzfmnVar, zzeawVar, zzemcVar) { // from class: com.google.android.gms.internal.ads.zzcmk
                private final /* synthetic */ Context zza;
                private final /* synthetic */ zzcoj zzb;
                private final /* synthetic */ String zzc;
                private final /* synthetic */ boolean zzd;
                private final /* synthetic */ boolean zze;
                private final /* synthetic */ zzbbo zzf;
                private final /* synthetic */ zzbky zzg;
                private final /* synthetic */ VersionInfoParcel zzh;
                private final /* synthetic */ com.google.android.gms.ads.internal.zzn zzi;
                private final /* synthetic */ com.google.android.gms.ads.internal.zza zzj;
                private final /* synthetic */ zzbiq zzk;
                private final /* synthetic */ zzflq zzl;
                private final /* synthetic */ zzflt zzm;
                private final /* synthetic */ zzfmn zzn;
                private final /* synthetic */ zzeaw zzo;
                private final /* synthetic */ zzemc zzp;

                {
                    this.zzi = zznVar;
                    this.zzj = zzaVar;
                    this.zzk = zzbiqVar;
                    this.zzl = zzflqVar;
                    this.zzm = zzfltVar;
                    this.zzn = zzfmnVar;
                    this.zzo = zzeawVar;
                    this.zzp = zzemcVar;
                }

                @Override // com.google.android.gms.internal.ads.zzgwr
                public final /* synthetic */ Object zza() {
                    zzcoj zzcojVar2 = this.zzb;
                    String str2 = this.zzc;
                    boolean z3 = this.zzd;
                    boolean z4 = this.zze;
                    zzemc zzemcVar2 = this.zzp;
                    zzeaw zzeawVar2 = this.zzo;
                    com.google.android.gms.ads.internal.zzn zznVar2 = this.zzi;
                    com.google.android.gms.ads.internal.zza zzaVar2 = this.zzj;
                    zzbiq zzbiqVar2 = this.zzk;
                    zzflq zzflqVar2 = this.zzl;
                    zzflt zzfltVar2 = this.zzm;
                    zzfmn zzfmnVar2 = this.zzn;
                    zzbbo zzbboVar2 = this.zzf;
                    zzbky zzbkyVar2 = this.zzg;
                    VersionInfoParcel versionInfoParcel2 = this.zzh;
                    Context context2 = this.zza;
                    try {
                        TrafficStats.setThreadStatsTag(264);
                        int i2 = zzcnc.zza;
                        zzcmu zzcmuVar = new zzcmu(new zzcnc(new zzcob(context2), zzcojVar2, str2, z3, z4, zzbboVar2, zzbkyVar2, versionInfoParcel2, null, zznVar2, zzaVar2, zzbiqVar2, zzflqVar2, zzfltVar2, zzfmnVar2), zzeawVar2);
                        zzcmuVar.setWebViewClient(com.google.android.gms.ads.internal.zzt.zzf().zzb(zzcmuVar, zzbiqVar2, z4, zzemcVar2));
                        zzcmuVar.setWebChromeClient(new zzclx(zzcmuVar));
                        return zzcmuVar;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            };
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return (zzcly) zzgwrVar.zza();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th) {
            throw new zzcmn("Webview initialization failed.", th);
        }
    }

    public static final zu5 zzb(final Context context, final VersionInfoParcel versionInfoParcel, final String str, final zzbbo zzbboVar, final com.google.android.gms.ads.internal.zza zzaVar, final zzemc zzemcVar, final zzfmn zzfmnVar, final zzeaw zzeawVar) {
        return zzheh.zzf(new zzhdn() { // from class: com.google.android.gms.internal.ads.zzcmm
            @Override // com.google.android.gms.internal.ads.zzhdn
            public final /* synthetic */ zu5 zza() throws zzcmn {
                com.google.android.gms.ads.internal.zzt.zzd();
                Context context2 = context;
                zzcoj zzcojVarZzb = zzcoj.zzb();
                com.google.android.gms.ads.internal.zza zzaVar2 = zzaVar;
                zzbiq zzbiqVarZza = zzbiq.zza();
                zzemc zzemcVar2 = zzemcVar;
                zzfmn zzfmnVar2 = zzfmnVar;
                zzeaw zzeawVar2 = zzeawVar;
                zzcly zzclyVarZza = zzcmo.zza(context2, zzcojVarZzb, "", false, false, zzbboVar, null, versionInfoParcel, null, null, zzaVar2, zzbiqVarZza, null, null, zzemcVar2, zzfmnVar2, zzeawVar2);
                final zzcgz zzcgzVarZza = zzcgz.zza(zzclyVarZza);
                zzclyVarZza.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzcml
                    @Override // com.google.android.gms.internal.ads.zzcnv
                    public final /* synthetic */ void zza(boolean z, int i2, String str2, String str3) {
                        zzcgzVarZza.zzb();
                    }
                });
                zzclyVarZza.loadUrl(str);
                return zzcgzVarZza;
            }
        }, zzcgv.zzf);
    }
}
