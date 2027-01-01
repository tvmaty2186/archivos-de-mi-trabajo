package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.player.PlaybackMeasurementCollector;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import defpackage.j2b;
import defpackage.vd6;
import defpackage.vu7;
import defpackage.zu5;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzdg implements PlaybackMeasurementCollector {
    private final vu7 zza;
    private final ConcurrentHashMap zzc = new ConcurrentHashMap();
    private zzpl zze = zzpl.zzf();
    private final zzdb zzb = new zzdb(this, null);
    private final long zzd = System.currentTimeMillis();

    public zzdg(vu7 vu7Var) {
        vu7Var.a();
        vu7Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final synchronized zzdf zzb(vd6 vd6Var) {
        return (zzdf) this.zzc.computeIfAbsent(vd6Var, new Function() { // from class: com.google.ads.interactivemedia.v3.impl.zzde
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                if (obj == null) {
                    return new zzdf(this.zza);
                }
                j2b.c();
                return null;
            }
        });
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.PlaybackMeasurementCollector
    public final void release() {
        throw null;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.PlaybackMeasurementCollector
    public final zu5 zza(vd6 vd6Var) {
        return zzb(vd6Var).zzd();
    }

    public final /* synthetic */ void zzc() {
        new HashSet();
        throw null;
    }

    public final /* synthetic */ vu7 zzd() {
        return null;
    }

    public final /* synthetic */ ConcurrentHashMap zze() {
        return this.zzc;
    }

    public final /* synthetic */ long zzf() {
        return this.zzd;
    }

    public final /* synthetic */ zzpl zzg() {
        return this.zze;
    }

    public final /* synthetic */ void zzh(zzpl zzplVar) {
        this.zze = zzplVar;
    }
}
