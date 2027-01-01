package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbub implements zzbtt, zzbtr {

    @Nullable
    private zzcly zza;

    public zzbub(Context context, VersionInfoParcel versionInfoParcel, @Nullable zzbbo zzbboVar, com.google.android.gms.ads.internal.zza zzaVar) throws zzcmn {
        com.google.android.gms.ads.internal.zzt.zzd();
        zzcly zzclyVarZza = zzcmo.zza(context, zzcoj.zzb(), "", false, false, null, null, versionInfoParcel, null, null, null, zzbiq.zza(), null, null, null, null, null);
        this.zza = zzclyVarZza;
        zzclyVarZza.zzE().setWillNotDraw(true);
    }

    private static final void zzs(Runnable runnable) {
        com.google.android.gms.ads.internal.client.zzay.zza();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzB()) {
            com.google.android.gms.ads.internal.util.zze.zza("runOnUiThread > the UI thread is the main thread, the runnable will be run now");
            runnable.run();
        } else {
            com.google.android.gms.ads.internal.util.zze.zza("runOnUiThread > the UI thread is not the main thread, the runnable will be added to the message queue");
            if (com.google.android.gms.ads.internal.util.zzs.zza.post(runnable)) {
                return;
            }
            com.google.android.gms.ads.internal.util.client.zzo.zzi("runOnUiThread > the runnable could not be placed to the message queue");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zza(final String str) {
        com.google.android.gms.ads.internal.util.zze.zza("invokeJavascript on adWebView from js");
        zzs(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbua
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzo(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbtt
    public final void zzf(String str) {
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascript on adWebView from path: ".concat(String.valueOf(str)));
        final String str2 = "<!DOCTYPE html><html><head><script src=\"" + str + "\"></script></head><body></body></html>";
        zzs(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbtw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzp(str2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbtt
    public final void zzg(final String str) {
        com.google.android.gms.ads.internal.util.zze.zza("loadHtmlWrapper on adWebView from path: ".concat(String.valueOf(str)));
        zzs(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbty
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzr(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbtt
    public final void zzh(final String str) {
        com.google.android.gms.ads.internal.util.zze.zza("loadHtml on adWebView from html");
        zzs(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbtx
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzq(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbtt
    public final void zzi(final zzbts zzbtsVar) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzcnx zzcnxVarZzP = zzclyVar.zzP();
            Objects.requireNonNull(zzbtsVar);
            zzcnxVarZzP.zzH(new zzcnw() { // from class: com.google.android.gms.internal.ads.zzbtv
                @Override // com.google.android.gms.internal.ads.zzcnw
                public final /* synthetic */ void zza() {
                    zzbtsVar.zza();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbtt
    public final void zzj() {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.destroy();
            this.zza = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbtt
    public final boolean zzk() {
        zzcly zzclyVar = this.zza;
        return zzclyVar == null || zzclyVar.zzX();
    }

    @Override // com.google.android.gms.internal.ads.zzbtt
    public final zzbva zzl() {
        return new zzbva(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzm(String str, zzbqs zzbqsVar) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.zzab(str, new zzbtu(this, zzbqsVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzn(String str, final zzbqs zzbqsVar) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.zzad(str, new Predicate() { // from class: com.google.android.gms.internal.ads.zzbtz
                @Override // com.google.android.gms.common.util.Predicate
                public final /* synthetic */ boolean apply(Object obj) {
                    zzbqs zzbqsVar2 = (zzbqs) obj;
                    if (zzbqsVar2 instanceof zzbtu) {
                        return ((zzbtu) zzbqsVar2).zzb().equals(zzbqsVar);
                    }
                    return false;
                }
            });
        }
    }

    public final /* synthetic */ void zzo(String str) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.zza(str);
        }
    }

    public final /* synthetic */ void zzp(String str) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.loadData(str, "text/html", C.UTF8_NAME);
        }
    }

    public final /* synthetic */ void zzq(String str) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.loadData(str, "text/html", C.UTF8_NAME);
        }
    }

    public final /* synthetic */ void zzr(String str) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.loadUrl(str);
        }
    }
}
