package com.google.ads.interactivemedia.v3.impl;

import android.net.Uri;
import android.os.SystemClock;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzte;
import com.google.ads.interactivemedia.v3.internal.zztk;
import com.google.ads.interactivemedia.v3.internal.zzts;
import com.newleaf.app.android.victor.config.ExtrasKt;
import defpackage.ra6;
import defpackage.zu5;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzas {

    @Nullable
    private final ra6 zza;
    private final Executor zzb;

    public zzas(@Nullable ra6 ra6Var, Executor executor) {
        this.zza = ra6Var;
        this.zzb = executor;
    }

    public final Uri zza(Uri uri, Uri uri2, final zzpl zzplVar) {
        String strValueOf = String.valueOf(SystemClock.elapsedRealtime());
        Uri.Builder builderBuildUpon = uri.buildUpon();
        if (uri2 == null) {
            return builderBuildUpon.build();
        }
        if (!Objects.equals(uri.getQueryParameter("ase"), ExtrasKt.KISS_TYPE_COMIC_STR)) {
            return builderBuildUpon.build();
        }
        if (!zzplVar.zza()) {
            builderBuildUpon.appendQueryParameter("nis", "11");
            return builderBuildUpon.build();
        }
        final ra6 ra6Var = this.zza;
        if (ra6Var == null) {
            builderBuildUpon.appendQueryParameter("nis", "10");
            return builderBuildUpon.build();
        }
        final Uri.Builder builderBuildUpon2 = uri2.buildUpon();
        builderBuildUpon.appendQueryParameter("uk", strValueOf);
        builderBuildUpon2.appendQueryParameter("uk", strValueOf);
        builderBuildUpon2.appendQueryParameter("nis", "12");
        builderBuildUpon2.appendQueryParameter("asr", "1");
        try {
            zztk zztkVarZzw = zztk.zzw(ra6Var.b());
            zzte zzteVar = new zzte() { // from class: com.google.ads.interactivemedia.v3.impl.zzar
                @Override // com.google.ads.interactivemedia.v3.internal.zzte
                public final /* synthetic */ zu5 zza(Object obj) {
                    Integer num = (Integer) obj;
                    boolean zEquals = num.equals(1);
                    ra6 ra6Var2 = ra6Var;
                    Uri.Builder builder = builderBuildUpon2;
                    if (zEquals) {
                        zzpl zzplVar2 = zzplVar;
                        if (zzplVar2.zza()) {
                            try {
                                return ra6Var2.c(builder.build(), (InputEvent) zzplVar2.zzb());
                            } catch (RuntimeException e) {
                                return zzts.zzc(e);
                            }
                        }
                    }
                    zzfc.zzb("RegisterSourceAsync api status: " + num);
                    return zzts.zza(null);
                }
            };
            Executor executor = this.zzb;
            zzts.zzi((zztk) zzts.zzf(zztkVarZzw, zzteVar, executor), new zzaq(this), executor);
            builderBuildUpon.appendQueryParameter("nis", "12");
            return builderBuildUpon.build();
        } catch (RuntimeException unused) {
            builderBuildUpon.appendQueryParameter("nis", "9");
            return builderBuildUpon.build();
        }
    }
}
