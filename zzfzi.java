package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzfzi extends zzfzj {
    protected final HashSet zza;
    protected final JSONObject zzb;
    protected final long zzc;

    public zzfzi(zzfzb zzfzbVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfzbVar);
        this.zza = new HashSet(hashSet);
        this.zzb = jSONObject;
        this.zzc = j;
    }
}
