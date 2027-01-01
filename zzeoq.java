package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.xy1;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeoq implements zzend {
    private final Context zza;
    private final zzdor zzb;
    private final Executor zzc;
    private final zzflp zzd;
    private final zzeaw zze;

    public zzeoq(Context context, Executor executor, zzdor zzdorVar, zzflp zzflpVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzb = zzdorVar;
        this.zzc = executor;
        this.zzd = zzflpVar;
        this.zze = zzeawVar;
    }

    @Nullable
    private static String zze(zzflq zzflqVar) {
        try {
            return zzflqVar.zzv.getString("tab_url");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        Context context = this.zza;
        return (context instanceof Activity) && zzbks.zza(context) && !TextUtils.isEmpty(zze(zzflqVar));
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final zu5 zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpg)).booleanValue()) {
            zzeav zzeavVarZza = this.zze.zza();
            zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "cstm_tbs_rndr");
            zzeavVarZza.zzd();
        }
        String strZze = zze(zzflqVar);
        final Uri uri = strZze != null ? Uri.parse(strZze) : null;
        final zzflt zzfltVar = zzfmbVar.zzb.zzb;
        return zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeop
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc(uri, zzfmbVar, zzflqVar, zzfltVar, obj);
            }
        }, this.zzc);
    }

    public final /* synthetic */ zu5 zzc(Uri uri, zzfmb zzfmbVar, zzflq zzflqVar, zzflt zzfltVar, Object obj) {
        try {
            Intent intent = new xy1().a().a;
            intent.setData(uri);
            com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc(intent, null);
            zzcha zzchaVar = new zzcha();
            zzdnl zzdnlVarZzd = this.zzb.zzd(new zzczo(zzfmbVar, zzflqVar, null), new zzdno(new zzeoo(this, zzchaVar, zzflqVar), null));
            zzchaVar.zzc(new AdOverlayInfoParcel(zzcVar, null, zzdnlVarZzd.zzi(), null, new VersionInfoParcel(0, 0, false), null, null, zzfltVar.zzb));
            this.zzd.zzd();
            return zzheh.zza(zzdnlVarZzd.zzh());
        } catch (Throwable th) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error in CustomTabsAdRenderer", th);
            throw th;
        }
    }

    public final /* synthetic */ zzeaw zzd() {
        return this.zze;
    }
}
