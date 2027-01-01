package com.google.android.gms.internal.ads;

import defpackage.zg0;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziey extends zziek {
    public static final zziey zza = new zziey();

    private zziey() {
    }

    public final void zza(zzifc zzifcVar, zziee zzieeVar) throws IOException {
        if (zzieeVar == null || (zzieeVar instanceof zzief)) {
            zzifcVar.zzj();
            return;
        }
        if (zzieeVar instanceof zziei) {
            zziei zzieiVarZzg = zzieeVar.zzg();
            if (zzieiVarZzg.zzc()) {
                zzifcVar.zzi(zzieiVarZzg.zzh());
                return;
            } else if (zzieiVarZzg.zza()) {
                zzifcVar.zzh(zzieiVarZzg.zzb());
                return;
            } else {
                zzifcVar.zzg(zzieiVarZzg.zzd());
                return;
            }
        }
        if (zzieeVar instanceof zzied) {
            zzifcVar.zzb();
            Iterator it = zzieeVar.zzf().iterator();
            while (it.hasNext()) {
                zza(zzifcVar, (zziee) it.next());
            }
            zzifcVar.zzc();
            return;
        }
        if (!(zzieeVar instanceof zzieg)) {
            zg0.p("Couldn't write ".concat(String.valueOf(zzieeVar.getClass())));
            return;
        }
        zzifcVar.zzd();
        for (Map.Entry entry : zzieeVar.zze().zzb()) {
            zzifcVar.zzf((String) entry.getKey());
            zza(zzifcVar, (zziee) entry.getValue());
        }
        zzifcVar.zze();
    }
}
