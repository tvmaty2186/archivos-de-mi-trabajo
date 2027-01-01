package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdu extends zzbee {
    private List zzh;
    private final Context zzi;

    public zzbdu(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3, Context context) {
        super(zzbcrVar, "OMIkKkze+2oS5rKE0AgnXxEyEgkFs1kR2zAHokfUBSjbvOKi2WmToSQD7cE9iakR", "JlWZq3R71evFvCoApPRiHmYv3OARdN7jQdew17n0tIs=", zzayjVar, i2, 31);
        this.zzh = null;
        this.zzi = context;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzayj zzayjVar = this.zzd;
        zzayjVar.zzq(-1L);
        zzayjVar.zzr(-1L);
        Context contextZzb = this.zzi;
        if (contextZzb == null) {
            contextZzb = this.zza.zzb();
        }
        if (this.zzh == null) {
            this.zzh = (List) this.zze.invoke(null, contextZzb);
        }
        List list = this.zzh;
        if (list == null || list.size() != 2) {
            return;
        }
        synchronized (zzayjVar) {
            zzayjVar.zzq(((Long) this.zzh.get(0)).longValue());
            zzayjVar.zzr(((Long) this.zzh.get(1)).longValue());
        }
    }
}
