package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl;
import defpackage.ra6;
import defpackage.zu5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzemz {

    @Nullable
    private ra6 zza;
    private final Context zzb;

    public zzemz(Context context) {
        this.zzb = context;
    }

    public final zu5 zza() {
        try {
            MeasurementManagerFutures$Api33Ext5JavaImpl measurementManagerFutures$Api33Ext5JavaImplA = ra6.a(this.zzb);
            this.zza = measurementManagerFutures$Api33Ext5JavaImplA;
            return measurementManagerFutures$Api33Ext5JavaImplA == null ? zzheh.zzc(new IllegalStateException("MeasurementManagerFutures is null")) : measurementManagerFutures$Api33Ext5JavaImplA.b();
        } catch (Exception e) {
            return zzheh.zzc(e);
        }
    }

    public final zu5 zzb(Uri uri, InputEvent inputEvent) {
        try {
            ra6 ra6Var = this.zza;
            Objects.requireNonNull(ra6Var);
            return ra6Var.c(uri, inputEvent);
        } catch (Exception e) {
            return zzheh.zzc(e);
        }
    }
}
