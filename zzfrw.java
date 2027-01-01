package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfrw implements Runnable {
    public static Boolean zzb;
    private final Context zze;
    private final VersionInfoParcel zzf;
    private int zzi;
    private final zzdyk zzj;
    private final List zzk;
    private final zzcol zzl;
    private final zzccp zzn;
    public static final Object zza = new Object();
    private static final Object zzc = new Object();
    private static final Object zzd = new Object();
    private final zzfsa zzg = zzfsd.zzb();
    private String zzh = "";
    private boolean zzm = false;

    public zzfrw(Context context, VersionInfoParcel versionInfoParcel, zzdyk zzdykVar, zzejy zzejyVar, zzccp zzccpVar, zzcol zzcolVar) {
        this.zze = context;
        this.zzf = versionInfoParcel;
        this.zzj = zzdykVar;
        this.zzn = zzccpVar;
        this.zzl = zzcolVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkr)).booleanValue()) {
            this.zzk = com.google.android.gms.ads.internal.util.zzs.zzj();
        } else {
            this.zzk = zzgzb.zzi();
        }
    }

    public static boolean zza() {
        boolean zBooleanValue;
        synchronized (zza) {
            try {
                if (zzb == null) {
                    if (((Boolean) zzbll.zzb.zze()).booleanValue()) {
                        zzb = Boolean.valueOf(Math.random() < ((Double) zzbll.zza.zze()).doubleValue());
                    } else {
                        zzb = Boolean.FALSE;
                    }
                }
                zBooleanValue = zzb.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrZzaN;
        if (zza()) {
            Object obj = zzc;
            synchronized (obj) {
                try {
                    if (this.zzg.zza() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            zzfsa zzfsaVar = this.zzg;
                            bArrZzaN = ((zzfsd) zzfsaVar.zzbu()).zzaN();
                            zzfsaVar.zzc();
                        }
                        new zzejx(this.zze, this.zzf.afmaVersion, this.zzn, Binder.getCallingUid(), null).zza(new zzejv((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkl), 60000, new HashMap(), bArrZzaN, CommonGatewayClient.HEADER_PROTOBUF, false));
                    } catch (Exception e) {
                        if ((e instanceof zzefo) && ((zzefo) e).zza() == 3) {
                            return;
                        }
                        com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "CuiMonitor.sendCuiPing");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void zzb(@Nullable final zzfrm zzfrmVar) {
        zzcgv.zza.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfrv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzc(zzfrmVar);
            }
        });
    }

    public final /* synthetic */ void zzc(zzfrm zzfrmVar) {
        synchronized (zzd) {
            try {
                if (!this.zzm) {
                    this.zzm = true;
                    if (zza()) {
                        try {
                            com.google.android.gms.ads.internal.zzt.zzc();
                            this.zzh = com.google.android.gms.ads.internal.util.zzs.zzr(this.zze);
                        } catch (RemoteException | RuntimeException e) {
                            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CuiMonitor.gettingAppIdFromManifest");
                        }
                        this.zzi = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zze);
                        int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkm)).intValue();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznL)).booleanValue()) {
                            long j = iIntValue;
                            zzcgv.zzd.scheduleWithFixedDelay(this, j, j, TimeUnit.MILLISECONDS);
                        } else {
                            long j2 = iIntValue;
                            zzcgv.zzd.scheduleAtFixedRate(this, j2, j2, TimeUnit.MILLISECONDS);
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzks)).booleanValue()) {
                            this.zzl.zza();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zza() && zzfrmVar != null) {
            synchronized (zzc) {
                try {
                    zzfsa zzfsaVar = this.zzg;
                    if (zzfsaVar.zza() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkn)).intValue()) {
                        return;
                    }
                    zzfrx zzfrxVarZza = zzfrz.zza();
                    zzfrxVarZza.zzv(zzfrmVar.zzm());
                    zzfrxVarZza.zza(zzfrmVar.zzb());
                    zzfrxVarZza.zzb(zzfrmVar.zza());
                    zzfrxVarZza.zzw(3);
                    zzfrxVarZza.zzd(this.zzf.afmaVersion);
                    zzfrxVarZza.zze(this.zzh);
                    zzfrxVarZza.zzf(Build.VERSION.RELEASE);
                    zzfrxVarZza.zzg(Build.VERSION.SDK_INT);
                    zzfrxVarZza.zzx(zzfrmVar.zzo());
                    zzfrxVarZza.zzi(zzfrmVar.zzc());
                    zzfrxVarZza.zzj(this.zzi);
                    zzfrxVarZza.zzy(zzfrmVar.zzn());
                    zzfrxVarZza.zzk(zzfrmVar.zzd());
                    zzfrxVarZza.zzl(zzfrmVar.zze());
                    zzfrxVarZza.zzm(zzfrmVar.zzf());
                    zzfrxVarZza.zzn(this.zzj.zzd(zzfrmVar.zzf()));
                    zzfrxVarZza.zzo(zzfrmVar.zzg());
                    zzfrxVarZza.zzs(zzfrmVar.zzh());
                    zzfrxVarZza.zzr(zzfrmVar.zzk());
                    zzfrxVarZza.zzp(zzfrmVar.zzi());
                    zzfrxVarZza.zzq(zzfrmVar.zzj());
                    zzfrxVarZza.zzc(zzfrmVar.zzl());
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkr)).booleanValue()) {
                        zzfrxVarZza.zzh(this.zzk);
                    }
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzks)).booleanValue()) {
                        zzcol zzcolVar = this.zzl;
                        zzikj zzikjVarZzd = zzcolVar.zzd();
                        String strZzc = zzcolVar.zzc();
                        if (zzikjVarZzd != null) {
                            zzfrxVarZza.zzt(zzikjVarZzd);
                        }
                        if (strZzc != null) {
                            zzfrxVarZza.zzu(strZzc);
                        }
                    }
                    zzfsb zzfsbVarZza = zzfsc.zza();
                    zzfsbVarZza.zza(zzfrxVarZza);
                    zzfsaVar.zzb(zzfsbVarZza);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
