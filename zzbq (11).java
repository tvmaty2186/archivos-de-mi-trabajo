package com.google.ads.interactivemedia.v3.impl;

import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.internal.zzet;
import defpackage.ij6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbq {
    private final List zza;

    @Nullable
    private final zzet zzb;

    public zzbq() {
        this.zza = Collections.synchronizedList(new ArrayList(1));
        this.zzb = null;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        return ij6.q(new StringBuilder(strValueOf.length() + 38), "ErrorListenerSupport [errorListeners=", strValueOf, "]");
    }

    public final void zza(AdErrorEvent.AdErrorListener adErrorListener) {
        this.zza.add(adErrorListener);
    }

    public final void zzb(AdErrorEvent.AdErrorListener adErrorListener) {
        this.zza.remove(adErrorListener);
    }

    public final void zzc() {
        this.zza.clear();
    }

    public final void zzd(AdErrorEvent adErrorEvent) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((AdErrorEvent.AdErrorListener) it.next()).onAdError(adErrorEvent);
        }
        zzet zzetVar = this.zzb;
        if (zzetVar != null) {
            zzetVar.zzg(adErrorEvent);
        }
    }

    public zzbq(zzet zzetVar) {
        this.zza = Collections.synchronizedList(new ArrayList(1));
        this.zzb = zzetVar;
    }
}
