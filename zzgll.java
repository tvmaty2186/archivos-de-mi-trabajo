package com.google.android.gms.internal.ads;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgll extends zzglw {
    private final Map zza;

    public zzgll(zzayj zzayjVar, zzgko zzgkoVar, Map map, zzgsw zzgswVar) {
        super("GURqWW4QG4REAys/dgFhV2rABuJukglkUpCWgGo2gA8o+tUa4gm5w5mbLTr1WVBG", "PM6sqImGl2uv8ekyTTAKbgbICIvsUCCuiaNt0GnSUZg=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        List list = (List) this.zza.get(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST);
        if (list == null) {
            return;
        }
        Object objInvoke = method.invoke("", list);
        objInvoke.getClass();
        Long l = (Long) objInvoke;
        synchronized (zzayjVar) {
            try {
                zzayy zzayyVarZzb = zzayy.zzb(l.intValue());
                if (zzayyVarZzb == null) {
                    throw null;
                }
                zzayjVar.zzai(zzayyVarZzb);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
