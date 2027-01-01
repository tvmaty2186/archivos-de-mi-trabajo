package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import defpackage.zu5;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzesf implements zzend {
    private final zzenf zza;
    private final zzenj zzb;
    private final zzfqv zzc;
    private final zzher zzd;

    public zzesf(zzfqv zzfqvVar, zzher zzherVar, zzenf zzenfVar, zzenj zzenjVar) {
        this.zzc = zzfqvVar;
        this.zzd = zzherVar;
        this.zzb = zzenjVar;
        this.zza = zzenfVar;
    }

    public static final String zze(String str, int i2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(i2).length());
        sb.append("Error from: ");
        sb.append(str);
        sb.append(", code: ");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        return !zzflqVar.zzt.isEmpty();
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final zu5 zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        final zzeng zzengVarZza;
        Iterator it = zzflqVar.zzt.iterator();
        while (true) {
            if (!it.hasNext()) {
                zzengVarZza = null;
                break;
            }
            try {
                zzengVarZza = this.zza.zza((String) it.next(), zzflqVar.zzv);
                break;
            } catch (zzfmq unused) {
            }
        }
        if (zzengVarZza == null) {
            return zzheh.zzc(new zzepw("Unable to instantiate mediation adapter class."));
        }
        zzcha zzchaVar = new zzcha();
        zzengVarZza.zzc.zza(new zzesc(this, zzengVarZza, zzchaVar));
        if (zzflqVar.zzM) {
            Bundle bundle = zzfmbVar.zza.zza.zzd.zzm;
            Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
            }
            bundle2.putBoolean("render_test_ad_label", true);
        }
        zzfqv zzfqvVar = this.zzc;
        zzfqp zzfqpVar = zzfqp.ADAPTER_LOAD_AD_SYN;
        Objects.requireNonNull(zzfqvVar);
        return zzfqg.zzd(new zzfqb() { // from class: com.google.android.gms.internal.ads.zzese
            @Override // com.google.android.gms.internal.ads.zzfqb
            public final /* synthetic */ void zza() throws zzfmq {
                this.zza.zzc(zzfmbVar, zzflqVar, zzengVarZza);
            }
        }, this.zzd, zzfqpVar, zzfqvVar).zzj(zzfqp.ADAPTER_LOAD_AD_ACK).zze(zzchaVar).zzj(zzfqp.ADAPTER_WRAP_ADAPTER).zzb(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzesd
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final /* synthetic */ Object zza(Object obj) {
                return this.zza.zzd(zzfmbVar, zzflqVar, zzengVarZza, (Void) obj);
            }
        }).zzi();
    }

    public final /* synthetic */ void zzc(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        this.zzb.zza(zzfmbVar, zzflqVar, zzengVar);
    }

    public final /* synthetic */ Object zzd(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar, Void r4) {
        return this.zzb.zzb(zzfmbVar, zzflqVar, zzengVar);
    }
}
