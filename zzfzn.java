package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfzn extends zzfzi {
    public zzfzn(zzfzb zzfzbVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfzbVar, hashSet, jSONObject, j);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        zzfzb zzfzbVar = this.zzd;
        JSONObject jSONObject = this.zzb;
        if (zzfyt.zzg(jSONObject, zzfzbVar.zzd())) {
            return null;
        }
        zzfzbVar.zze(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfzj, android.os.AsyncTask
    /* JADX INFO: renamed from: zza */
    public final void onPostExecute(String str) {
        zzfxr zzfxrVarZza;
        if (!TextUtils.isEmpty(str) && (zzfxrVarZza = zzfxr.zza()) != null) {
            for (zzfwk zzfwkVar : zzfxrVarZza.zze()) {
                if (((zzfzi) this).zza.contains(zzfwkVar.zzh())) {
                    zzfwkVar.zzg().zzh(str, this.zzc);
                }
            }
        }
        super.onPostExecute(str);
    }
}
