package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.impl.data.InstrumentationData;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzeg implements zzej {
    private final com.google.ads.interactivemedia.v3.impl.zzbv zza;
    private final Context zzb;
    private final ExecutorService zzc;
    private final zzef zze;
    private final zzet zzf;

    @Nullable
    private Future zzd = null;

    @Nullable
    private SharedPreferences.OnSharedPreferenceChangeListener zzg = null;

    public zzeg(com.google.ads.interactivemedia.v3.impl.zzbv zzbvVar, Context context, ExecutorService executorService, zzef zzefVar, zzet zzetVar) {
        this.zza = zzbvVar;
        this.zzb = context;
        this.zzc = executorService;
        this.zze = zzefVar;
        this.zzf = zzetVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final Future zzd() {
        if (!this.zze.zzb()) {
            return zzts.zza(Boolean.FALSE);
        }
        return zzts.zzg(this.zza.zze(zzc()), zzee.zza, this.zzc);
    }

    public final void zza() {
        this.zzd = zzd();
        Context applicationContext = this.zzb.getApplicationContext();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(applicationContext.getPackageName() + "_preferences", 0);
        zzec zzecVar = new zzec(this);
        this.zzg = zzecVar;
        sharedPreferences.registerOnSharedPreferenceChangeListener(zzecVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzej
    public final Future zzb() {
        if (this.zzd == null) {
            this.zzf.zzh(InstrumentationData.Component.IDENTITY_MANAGER, InstrumentationData.Method.GET_IDLESS_STATE, new IllegalStateException("idLessState must be defined"));
            zza();
        }
        return this.zzd;
    }

    public final Map zzc() {
        HashMap map = new HashMap();
        Context context = this.zzb;
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        if (sharedPreferences != null) {
            zzsa it = this.zze.zzc().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (sharedPreferences.contains(str)) {
                    try {
                        int iHashCode = str2.hashCode();
                        if (iHashCode != -1950496919) {
                            if (iHashCode != -1808118735) {
                                if (iHashCode == 1729365000 && str2.equals("Boolean")) {
                                    map.put(str, String.valueOf(sharedPreferences.getBoolean(str, false)));
                                }
                            } else if (str2.equals("String")) {
                                map.put(str, sharedPreferences.getString(str, ""));
                            }
                        } else if (str2.equals("Number")) {
                            map.put(str, String.valueOf(sharedPreferences.getInt(str, -1)));
                        }
                    } catch (ClassCastException e) {
                        this.zzf.zzh(InstrumentationData.Component.IDENTITY_MANAGER, InstrumentationData.Method.GET_CONSENT_SETTINGS, e);
                    }
                }
            }
        }
        return map;
    }

    public final /* synthetic */ void zze(Future future) {
        this.zzd = future;
    }
}
