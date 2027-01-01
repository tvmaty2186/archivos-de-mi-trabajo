package com.google.android.gms.ads.internal.client.hsdp;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.client.zzp;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzcbc;
import com.google.android.gms.internal.ads.zzcbe;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import defpackage.do5;
import defpackage.eac;
import defpackage.fl4;
import defpackage.ky0;
import defpackage.lcc;
import defpackage.lp4;
import defpackage.ohc;
import defpackage.vb7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@KeepForSdk
public class HsdpDeepLinkServiceWrapper extends IHsdpDeepLinkServiceWrapper.Stub {
    private zzcbe zza;
    private zzcbe zzb;

    @Nullable
    private fl4 zzc;

    private final void zza(@Nullable Context context, Throwable th, String str) {
        if (context == null) {
            zzo.zzg("Context is null, unable to report exception for method: ".concat(str), th);
            return;
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzoS)).booleanValue()) {
            if (this.zzb == null) {
                this.zzb = zzcbc.zzc(context);
            }
            this.zzb.zzh(th, "HsdpDeepLinkServiceWrapperUnsampled.".concat(str));
        } else {
            if (this.zza == null) {
                this.zza = zzcbc.zza(context);
            }
            this.zza.zzh(th, "HsdpDeepLinkServiceWrapper.".concat(str));
        }
    }

    private final fl4 zzb(Context context) {
        if (this.zzc == null) {
            this.zzc = HsdpDeepLinkServiceFactory.create(context);
        }
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
    public void endSession(@NonNull lp4 lp4Var, @Nullable String str) {
        Throwable th;
        Context context;
        try {
            context = (Context) vb7.G(lp4Var);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    ((do5) zzb(context)).c(str);
                } catch (Throwable th2) {
                    th = th2;
                    zza(context, th, "endSession");
                }
            }
        } catch (Throwable th3) {
            th = th3;
            context = null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
    public void open(@NonNull lp4 lp4Var, @Nullable String str, @Nullable String str2, @Nullable Bundle bundle, boolean z, @Nullable IHsdpServiceCallback iHsdpServiceCallback) {
        Throwable th;
        Context context;
        try {
            context = (Context) vb7.G(lp4Var);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    fl4 fl4VarZzb = zzb(context);
                    Map mapZzb = zzp.zzb(bundle);
                    if (str2 == null) {
                        str2 = "";
                    }
                    ((do5) fl4VarZzb).e(str, str2, new zzb(this, iHsdpServiceCallback), mapZzb, z);
                } catch (Throwable th2) {
                    th = th2;
                    zza(context, th, "open");
                }
            }
        } catch (Throwable th3) {
            th = th3;
            context = null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper
    public void prewarm(@NonNull lp4 lp4Var, @NonNull List<Bundle> list, @Nullable IHsdpPrewarmServiceCallback iHsdpPrewarmServiceCallback) {
        Throwable th;
        Context context = null;
        try {
            Context context2 = (Context) vb7.G(lp4Var);
            if (context2 == null) {
                return;
            }
            try {
                fl4 fl4VarZzb = zzb(context2);
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (Bundle bundle : list) {
                        String string = bundle.getString("targetPackage");
                        if (!TextUtils.isEmpty(string)) {
                            IBinder binder = bundle.getBinder("window_token");
                            String string2 = bundle.getString("referrer");
                            Map mapZzb = zzp.zzb(bundle.getBundle("extra_query_params"));
                            if (Collections.EMPTY_MAP == null) {
                                throw new NullPointerException("Null extraQueryParams");
                            }
                            if (string == null) {
                                throw new NullPointerException("Null targetAppPackageName");
                            }
                            if (mapZzb == null) {
                                throw new NullPointerException("Null extraQueryParams");
                            }
                            if (string2 == null) {
                                string2 = null;
                            }
                            if (binder == null) {
                                binder = null;
                            }
                            if (string2 == null) {
                                StringBuilder sb = new StringBuilder();
                                if (string2 == null) {
                                    sb.append(" referrer");
                                }
                                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                            }
                            arrayList.add(new lcc(string, string2, mapZzb, binder));
                        }
                    }
                }
                zza zzaVar = new zza(this, iHsdpPrewarmServiceCallback);
                eac eacVar = (eac) ((ohc) ((zzg) ((do5) fl4VarZzb).f).zza());
                eacVar.getClass();
                eacVar.b.a(new ky0(eacVar, 29, arrayList, zzaVar));
            } catch (Throwable th2) {
                th = th2;
                context = context2;
                zza(context, th, "prewarm");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
