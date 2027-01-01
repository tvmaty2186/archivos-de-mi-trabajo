package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzz extends zzal {
    private final zzl zzk;
    private final Map<String, zzal> zzl;

    public zzz(zzl zzlVar) {
        super("require");
        this.zzl = new HashMap();
        this.zzk = zzlVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzaq zza(zzh zzhVar, List<zzaq> list) {
        zzg.zza("require", 1, list);
        String strZzf = zzhVar.zza(list.get(0)).zzf();
        if (this.zzl.containsKey(strZzf)) {
            return this.zzl.get(strZzf);
        }
        zzaq zzaqVarZza = this.zzk.zza(strZzf);
        if (zzaqVarZza instanceof zzal) {
            this.zzl.put(strZzf, (zzal) zzaqVarZza);
        }
        return zzaqVarZza;
    }
}
