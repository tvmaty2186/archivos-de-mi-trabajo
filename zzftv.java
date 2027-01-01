package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzftv implements zzhed {
    final /* synthetic */ zzfrj zza;
    final /* synthetic */ zzfrt zzb;
    final /* synthetic */ zzdgr zzc;
    final /* synthetic */ zzftx zzd;

    public zzftv(zzftx zzftxVar, zzfrj zzfrjVar, zzfrt zzfrtVar, zzdgr zzdgrVar) {
        this.zza = zzfrjVar;
        this.zzb = zzfrtVar;
        this.zzc = zzdgrVar;
        Objects.requireNonNull(zzftxVar);
        this.zzd = zzftxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(@NonNull Throwable th) {
        zzfrj zzfrjVar = this.zza;
        if (zzfrjVar == null) {
            return;
        }
        zzfrjVar.zzd(false);
        zzfrt zzfrtVar = this.zzb;
        if (zzfrtVar != null) {
            zzfrtVar.zza(zzfrjVar);
            zzfrtVar.zzh();
        } else {
            zzftx zzftxVar = this.zzd;
            zzftxVar.zze().zzb(zzfrjVar.zzm());
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb  */
    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        int i2;
        zzfrj zzfrjVar = this.zza;
        com.google.android.gms.ads.internal.util.client.zzt zztVar = (com.google.android.gms.ads.internal.util.client.zzt) obj;
        if (zzfrjVar != null) {
            zzfrjVar.zzd(zztVar == com.google.android.gms.ads.internal.util.client.zzt.SUCCESS);
            zzfrt zzfrtVar = this.zzb;
            if (zzfrtVar == null) {
                this.zzd.zze().zzb(zzfrjVar.zzm());
            } else {
                zzfrtVar.zza(zzfrjVar);
                zzfrtVar.zzh();
            }
        }
        zzdgr zzdgrVar = this.zzc;
        if (zzdgrVar != null) {
            String strZzb = this.zzd.zzd().zzb();
            if (TextUtils.isEmpty(strZzb)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strZzb);
                Parcelable.Creator<com.google.android.gms.ads.internal.client.zzt> creator = com.google.android.gms.ads.internal.client.zzt.CREATOR;
                String strOptString = jSONObject.optString("type");
                String strOptString2 = jSONObject.optString("precision");
                String strOptString3 = jSONObject.optString("currency");
                long jOptLong = jSONObject.optLong("value", 0L);
                int iHashCode = strOptString.hashCode();
                int i3 = 3;
                if (iHashCode != 66934) {
                    if (iHashCode != 66944) {
                        if (iHashCode == 1349395245 && strOptString.equals("ONE_PIXEL")) {
                            jOptLong /= 1000;
                            i2 = 3;
                        } else {
                            i2 = 0;
                        }
                    } else if (strOptString.equals("CPM")) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                } else if (strOptString.equals("CPC")) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
                int iHashCode2 = strOptString2.hashCode();
                if (iHashCode2 != -2131980260) {
                    if (iHashCode2 != 399232571) {
                        if (iHashCode2 == 1271254246 && strOptString2.equals("PUBLISHER_PROVIDED")) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                    } else if (!strOptString2.equals("PRECISE")) {
                        i3 = 0;
                    }
                } else if (strOptString2.equals("ESTIMATED")) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                zzdgrVar.zza(new com.google.android.gms.ads.internal.client.zzt(i2, i3, strOptString3, jOptLong));
            } catch (JSONException e) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "UrlPinger.pingUrl");
            }
        }
    }
}
