package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbll;
import com.google.android.gms.internal.ads.zzcfn;
import com.google.android.gms.internal.ads.zzcfu;
import com.google.android.gms.internal.ads.zzfrj;
import com.google.android.gms.internal.ads.zzfrt;
import com.google.android.gms.internal.ads.zzhed;
import defpackage.zu5;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzy implements zzhed {
    final /* synthetic */ zu5 zza;
    final /* synthetic */ zzcfu zzb;
    final /* synthetic */ zzcfn zzc;
    final /* synthetic */ zzfrj zzd;
    final /* synthetic */ zzap zze;

    public zzy(zzap zzapVar, zu5 zu5Var, zzcfu zzcfuVar, zzcfn zzcfnVar, zzfrj zzfrjVar) {
        this.zza = zu5Var;
        this.zzb = zzcfuVar;
        this.zzc = zzcfnVar;
        this.zzd = zzfrjVar;
        Objects.requireNonNull(zzapVar);
        this.zze = zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        String message = th.getMessage();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziT)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "SignalGeneratorImpl.generateSignals");
        } else {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "SignalGeneratorImpl.generateSignals");
        }
        zzfrt zzfrtVarZzx = zzap.zzx(this.zza, this.zzb);
        if (((Boolean) zzbll.zze.zze()).booleanValue() && zzfrtVarZzx != null) {
            zzfrj zzfrjVar = this.zzd;
            zzfrjVar.zzj(th);
            zzfrjVar.zzd(false);
            zzfrtVarZzx.zza(zzfrjVar);
            zzfrtVarZzx.zzh();
        }
        zzcfn zzcfnVar = this.zzc;
        if (zzcfnVar == null) {
            return;
        }
        try {
            if (!"Unknown format is no longer supported.".equals(message)) {
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 16);
                sb.append("Internal error. ");
                sb.append(message);
                message = sb.toString();
            }
            zzcfnVar.zza(message);
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(@Nullable Object obj) {
        zu5 zu5Var = this.zza;
        AtomicBoolean atomicBooleanZzM = this.zze.zzM();
        zzbc zzbcVar = (zzbc) obj;
        zzfrt zzfrtVarZzx = zzap.zzx(zu5Var, this.zzb);
        atomicBooleanZzM.set(true);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziN)).booleanValue()) {
            try {
                zzcfn zzcfnVar = this.zzc;
                if (zzcfnVar != null) {
                    zzcfnVar.zza("QueryInfo generation has been disabled.");
                }
            } catch (RemoteException e) {
                String strConcat = "QueryInfo generation has been disabled.".concat(e.toString());
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf(strConcat);
            }
            if (!((Boolean) zzbll.zze.zze()).booleanValue() || zzfrtVarZzx == null) {
                return;
            }
            zzfrj zzfrjVar = this.zzd;
            zzfrjVar.zzk("QueryInfo generation has been disabled.");
            zzfrjVar.zzd(false);
            zzfrtVarZzx.zza(zzfrjVar);
            zzfrtVarZzx.zzh();
            return;
        }
        try {
            if (zzbcVar == null) {
                zzcfn zzcfnVar2 = this.zzc;
                if (zzcfnVar2 != null) {
                    zzcfnVar2.zzb(null, null, null);
                }
                zzfrj zzfrjVar2 = this.zzd;
                zzfrjVar2.zzd(true);
                if (!((Boolean) zzbll.zze.zze()).booleanValue() || zzfrtVarZzx == null) {
                    return;
                }
                zzfrtVarZzx.zza(zzfrjVar2);
                zzfrtVarZzx.zzh();
                return;
            }
            try {
                if (TextUtils.isEmpty(new JSONObject(zzbcVar.zzb).optString("request_id", ""))) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("The request ID is empty in request JSON.");
                    zzcfn zzcfnVar3 = this.zzc;
                    if (zzcfnVar3 != null) {
                        zzcfnVar3.zza("Internal error: request ID is empty in request JSON.");
                    }
                    zzfrj zzfrjVar3 = this.zzd;
                    zzfrjVar3.zzk("Request ID empty");
                    zzfrjVar3.zzd(false);
                    if (!((Boolean) zzbll.zze.zze()).booleanValue() || zzfrtVarZzx == null) {
                        return;
                    }
                    zzfrtVarZzx.zza(zzfrjVar3);
                    zzfrtVarZzx.zzh();
                    return;
                }
                Bundle bundle = zzbcVar.zzd;
                zzap zzapVar = this.zze;
                if (zzapVar.zzE() && bundle != null && bundle.getInt(zzapVar.zzG(), -1) == -1) {
                    bundle.putInt(zzapVar.zzG(), zzapVar.zzH().get());
                }
                if (zzapVar.zzD() && bundle != null && TextUtils.isEmpty(bundle.getString(zzapVar.zzF()))) {
                    if (TextUtils.isEmpty(zzapVar.zzJ())) {
                        zzapVar.zzK(com.google.android.gms.ads.internal.zzt.zzc().zze(zzapVar.zzy(), zzapVar.zzI().afmaVersion));
                    }
                    bundle.putString(zzapVar.zzF(), zzapVar.zzJ());
                }
                zzcfn zzcfnVar4 = this.zzc;
                if (zzcfnVar4 != null) {
                    zzcfnVar4.zzb(zzbcVar.zza, zzbcVar.zzb, bundle);
                }
                this.zzd.zzd(true);
                if (!((Boolean) zzbll.zze.zze()).booleanValue() || zzfrtVarZzx == null) {
                    return;
                }
                zzfrtVarZzx.zza(this.zzd);
                zzfrtVarZzx.zzh();
            } catch (JSONException e2) {
                int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to create JSON object from the request string.");
                zzcfn zzcfnVar5 = this.zzc;
                if (zzcfnVar5 != null) {
                    String string = e2.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 33);
                    sb.append("Internal error for request JSON: ");
                    sb.append(string);
                    zzcfnVar5.zza(sb.toString());
                }
                zzfrj zzfrjVar4 = this.zzd;
                zzfrjVar4.zzj(e2);
                zzfrjVar4.zzd(false);
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e2, "SignalGeneratorImpl.generateSignals.onSuccess");
                if (!((Boolean) zzbll.zze.zze()).booleanValue() || zzfrtVarZzx == null) {
                    return;
                }
                zzfrtVarZzx.zza(zzfrjVar4);
                zzfrtVarZzx.zzh();
            }
        } catch (RemoteException e3) {
            zzfrj zzfrjVar5 = this.zzd;
            zzfrjVar5.zzj(e3);
            zzfrjVar5.zzd(false);
            int i5 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e3);
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e3, "SignalGeneratorImpl.generateSignals.onSuccess");
        } finally {
            if (((Boolean) zzbll.zze.zze()).booleanValue() && zzfrtVarZzx != null) {
                zzfrtVarZzx.zza(this.zzd);
                zzfrtVarZzx.zzh();
            }
        }
    }
}
