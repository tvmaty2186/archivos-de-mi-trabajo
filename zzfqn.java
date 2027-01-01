package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzfqn {
    private static final zu5 zza = zzheh.zza(null);
    private final zzher zzb;
    private final ScheduledExecutorService zzc;
    private final zzfqo zzd;

    public zzfqn(zzher zzherVar, ScheduledExecutorService scheduledExecutorService, zzfqo zzfqoVar) {
        this.zzb = zzherVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfqoVar;
    }

    public final zzfqm zza(Object obj, zu5 zu5Var) {
        return new zzfqm(this, obj, null, zu5Var, Collections.singletonList(zu5Var), zu5Var, null);
    }

    public final zzfqe zzb(Object obj, zu5... zu5VarArr) {
        return new zzfqe(this, obj, Arrays.asList(zu5VarArr), null);
    }

    public abstract String zzc(Object obj);

    public final /* synthetic */ zzher zze() {
        return this.zzb;
    }

    public final /* synthetic */ ScheduledExecutorService zzf() {
        return this.zzc;
    }

    public final /* synthetic */ zzfqo zzg() {
        return this.zzd;
    }
}
