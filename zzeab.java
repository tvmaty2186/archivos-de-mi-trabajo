package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.MobileAds;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.oy1;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeab implements zzdje, com.google.android.gms.ads.internal.client.zza, zzdew, zzdeg, zzdgx {
    private final Context zzc;
    private final zzfnc zzd;
    private final zzeaw zze;
    private final zzfmb zzf;
    private final zzflq zzg;
    private final zzelr zzh;
    private final String zzi;

    @Nullable
    private Boolean zzk;
    private long zzj = -1;
    final AtomicBoolean zza = new AtomicBoolean(false);
    final AtomicBoolean zzb = new AtomicBoolean(false);
    private final boolean zzl = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhZ)).booleanValue();

    public zzeab(Context context, zzfnc zzfncVar, zzeaw zzeawVar, zzfmb zzfmbVar, zzflq zzflqVar, zzelr zzelrVar, String str) {
        this.zzc = context;
        this.zzd = zzfncVar;
        this.zze = zzeawVar;
        this.zzf = zzfmbVar;
        this.zzg = zzflqVar;
        this.zzh = zzelrVar;
        this.zzi = str;
    }

    private final boolean zzf() {
        String strZzr;
        if (this.zzk == null) {
            synchronized (this) {
                if (this.zzk == null) {
                    String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcm);
                    com.google.android.gms.ads.internal.zzt.zzc();
                    try {
                        strZzr = com.google.android.gms.ads.internal.util.zzs.zzr(this.zzc);
                    } catch (RemoteException unused) {
                        strZzr = null;
                    }
                    boolean zMatches = false;
                    if (str != null && strZzr != null) {
                        try {
                            zMatches = Pattern.matches(str, strZzr);
                        } catch (RuntimeException e) {
                            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CsiActionsListener.isPatternMatched");
                        }
                    }
                    this.zzk = Boolean.valueOf(zMatches);
                }
            }
        }
        return this.zzk.booleanValue();
    }

    private final zzeav zzg(String str) {
        zzfmb zzfmbVar = this.zzf;
        zzfma zzfmaVar = zzfmbVar.zzb;
        zzeav zzeavVarZza = this.zze.zza();
        zzeavVarZza.zza(zzfmaVar.zzb);
        zzflq zzflqVar = this.zzg;
        zzeavVarZza.zzb(zzflqVar);
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        zzeavVarZza.zzc("ad_format", this.zzi.toUpperCase(Locale.ROOT));
        List list = zzflqVar.zzt;
        if (!list.isEmpty()) {
            zzeavVarZza.zzc("ancn", (String) list.get(0));
        }
        if (zzflqVar.zzb()) {
            zzeavVarZza.zzc("device_connectivity", true != com.google.android.gms.ads.internal.zzt.zzh().zzt(this.zzc) ? "offline" : oy1.ONLINE_EXTRAS_KEY);
            zzeavVarZza.zzc("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis()));
            zzeavVarZza.zzc("offline_ad", "1");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzig)).booleanValue()) {
            boolean zZza = com.google.android.gms.ads.nonagon.signalgeneration.zzv.zza(zzfmbVar);
            zzeavVarZza.zzc("scar", String.valueOf(zZza));
            if (zZza) {
                com.google.android.gms.ads.internal.client.zzm zzmVar = zzfmbVar.zza.zza.zzd;
                zzeavVarZza.zzc("ragent", zzmVar.zzp);
                zzeavVarZza.zzc("rtype", com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(zzmVar)));
            }
        }
        return zzeavVarZza;
    }

    private final void zzi(zzeav zzeavVar) {
        if (!this.zzg.zzb()) {
            zzeavVar.zzd();
            return;
        }
        this.zzh.zze(new zzelt(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis(), this.zzf.zzb.zzb.zzb, zzeavVar.zzg(), 2));
    }

    private final boolean zzj() {
        int i2 = this.zzg.zzb;
        return i2 == 2 || i2 == 5 || i2 == 6 || i2 == 7;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        if (this.zzg.zzb()) {
            zzi(zzg("click"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdeg
    public final void zzc(com.google.android.gms.ads.internal.client.zze zzeVar) {
        com.google.android.gms.ads.internal.client.zze zzeVar2;
        if (this.zzl) {
            zzeav zzeavVarZzg = zzg("ifts");
            zzeavVarZzg.zzc("reason", "adapter");
            int i2 = zzeVar.zza;
            String str = zzeVar.zzb;
            if (zzeVar.zzc.equals(MobileAds.ERROR_DOMAIN) && (zzeVar2 = zzeVar.zzd) != null && !zzeVar2.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                com.google.android.gms.ads.internal.client.zze zzeVar3 = zzeVar.zzd;
                i2 = zzeVar3.zza;
                str = zzeVar3.zzb;
            }
            if (i2 >= 0) {
                zzeavVarZzg.zzc("arec", String.valueOf(i2));
            }
            String strZza = this.zzd.zza(str);
            if (strZza != null) {
                zzeavVarZzg.zzc("areec", strZza);
            }
            zzeavVarZzg.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdeg
    public final void zzd(zzdoy zzdoyVar) {
        if (this.zzl) {
            zzeav zzeavVarZzg = zzg("ifts");
            zzeavVarZzg.zzc("reason", "exception");
            if (!TextUtils.isEmpty(zzdoyVar.getMessage())) {
                zzeavVarZzg.zzc(NotificationCompat.CATEGORY_MESSAGE, zzdoyVar.getMessage());
            }
            zzeavVarZzg.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdI() {
        if (zzf()) {
            zzeav zzeavVarZzg = zzg("adapter_impression");
            zzeavVarZzg.zzc("imp_type", String.valueOf(this.zzg.zze));
            boolean z = this.zzb.get();
            String str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            if (z) {
                zzeavVarZzg.zzc("po", "1");
                zzeavVarZzg.zzc("pil", String.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - this.zzj));
            } else {
                zzeavVarZzg.zzc("po", MBridgeConstans.ENDCARD_URL_TYPE_PL);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpD)).booleanValue() && zzj()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                zzeavVarZzg.zzc("foreground", true != com.google.android.gms.ads.internal.util.zzs.zzJ(this.zzc) ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
                zzeavVarZzg.zzc("fg_show", true != this.zza.get() ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpE)).booleanValue() && zzj()) {
                if (true == com.google.android.gms.ads.internal.zzt.zzg().zzf()) {
                    str = "1";
                }
                zzeavVarZzg.zzc("fg_al", str);
            }
            zzeavVarZzg.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdJ() {
        if (zzf()) {
            zzg("adapter_shown").zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        if (zzf() || this.zzg.zzb()) {
            zzeav zzeavVarZzg = zzg("impression");
            zzeavVarZzg.zzc("imp_type", String.valueOf(this.zzg.zze));
            if (this.zzj > 0) {
                zzeavVarZzg.zzc("p_imp_l", String.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - this.zzj));
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpD)).booleanValue() && zzj()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                boolean zZzJ = com.google.android.gms.ads.internal.util.zzs.zzJ(this.zzc);
                String str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                zzeavVarZzg.zzc("foreground", true != zZzJ ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
                if (true == this.zza.get()) {
                    str = "1";
                }
                zzeavVarZzg.zzc("fg_show", str);
            }
            zzi(zzeavVarZzg);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdeg
    public final void zze() {
        if (this.zzl) {
            zzeav zzeavVarZzg = zzg("ifts");
            zzeavVarZzg.zzc("reason", "blocked");
            zzeavVarZzg.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdgx
    public final void zzk() {
        if (zzf()) {
            this.zzb.set(true);
            this.zzj = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            zzeav zzeavVarZzg = zzg("presentation");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpD)).booleanValue() && zzj()) {
                AtomicBoolean atomicBoolean = this.zza;
                com.google.android.gms.ads.internal.zzt.zzc();
                atomicBoolean.set(!com.google.android.gms.ads.internal.util.zzs.zzJ(this.zzc));
                zzeavVarZzg.zzc("foreground", true != atomicBoolean.get() ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpE)).booleanValue() && zzj()) {
                zzeavVarZzg.zzc("fg_al", true != com.google.android.gms.ads.internal.zzt.zzg().zzf() ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
            }
            zzeavVarZzg.zzd();
        }
    }
}
