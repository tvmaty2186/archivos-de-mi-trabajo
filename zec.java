package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdz;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zec {
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final Boolean e;
    public final long f;
    public final zzdz g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f4727i;
    public final String j;

    public zec(Context context, zzdz zzdzVar, Long l) {
        this.f4726h = true;
        Preconditions.checkNotNull(context);
        Context applicationContext = context.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.a = applicationContext;
        this.f4727i = l;
        if (zzdzVar != null) {
            this.g = zzdzVar;
            this.b = zzdzVar.zzf;
            this.c = zzdzVar.zze;
            this.d = zzdzVar.zzd;
            this.f4726h = zzdzVar.zzc;
            this.f = zzdzVar.zzb;
            this.j = zzdzVar.zzh;
            Bundle bundle = zzdzVar.zzg;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
