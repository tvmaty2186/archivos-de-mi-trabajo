package com.google.android.gms.internal.ads;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzglx extends zzglw {
    private final Map zza;
    private final zzggx zzb;

    public zzglx(zzayj zzayjVar, zzgko zzgkoVar, zzggx zzggxVar, Map map, zzgsw zzgswVar) {
        super("0HpQ0gpbJST4ZNYwXPhTXeMjfSkRocBP5HfYRD8d4QYBJUIV4KBwbcsOrHSK7j7P", "LecovlaXlBWjYI3Nn3ZnbdZIgTmw6ukRhkZgN4vrXK0=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE));
        this.zza = map;
        this.zzb = zzggxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Long[] lArr = new Long[9];
        Arrays.fill((Object[]) lArr, (Object) (-1L));
        Map map = this.zza;
        lArr[0] = (Long) zzgvw.zza((Long) map.get("tcq"), -1L);
        lArr[1] = (Long) zzgvw.zza((Long) map.get("tpq"), -1L);
        lArr[2] = (Long) zzgvw.zza((Long) map.get("tcv"), -1L);
        lArr[3] = (Long) zzgvw.zza((Long) map.get("tpv"), -1L);
        lArr[4] = (Long) zzgvw.zza((Long) map.get("tchv"), -1L);
        lArr[5] = (Long) zzgvw.zza((Long) map.get("tphv"), -1L);
        lArr[6] = (Long) zzgvw.zza((Long) map.get("tcc"), -1L);
        lArr[7] = (Long) zzgvw.zza((Long) map.get("tpc"), -1L);
        lArr[8] = (Long) zzgvw.zza((Long) map.get("tst"), -1L);
        for (int i2 = 0; i2 < 9; i2++) {
            if (lArr[i2] == null) {
                lArr[i2] = -1L;
            }
        }
        Long[] lArr2 = (Long[]) method.invoke("", lArr, Integer.valueOf(this.zzb.ordinal()));
        lArr2.getClass();
        synchronized (zzayjVar) {
            zzayjVar.zzaj(lArr2[0].longValue());
            zzayjVar.zzs(lArr2[1].longValue());
            zzayjVar.zzn(lArr2[2].longValue());
            zzayjVar.zzk(lArr2[3].longValue());
            zzayjVar.zzad(lArr2[4].longValue());
            zzayjVar.zzae(lArr2[5].longValue());
            zzayjVar.zzH(lArr2[6].longValue());
            zzayjVar.zzI(lArr2[7].longValue());
        }
    }
}
