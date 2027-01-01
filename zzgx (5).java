package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import androidx.annotation.Nullable;
import defpackage.j2b;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgx implements zzgy {
    private final AtomicBoolean zza = new AtomicBoolean();

    @Nullable
    private HashMap<String, String> zzb = null;
    private final HashMap<String, Boolean> zzc = new HashMap<>(16, 1.0f);
    private final HashMap<String, Integer> zzd = new HashMap<>(16, 1.0f);
    private final HashMap<String, Long> zze = new HashMap<>(16, 1.0f);
    private final HashMap<String, Float> zzf = new HashMap<>(16, 1.0f);

    @Nullable
    private Object zzg = null;
    private boolean zzh = false;
    private String[] zzi = new String[0];
    private final zzhe zzj = new zzhc();

    @Override // com.google.android.gms.internal.measurement.zzgy
    @Nullable
    public final String zza(@Nullable ContentResolver contentResolver, String str, @Nullable String str2) {
        if (contentResolver == null) {
            j2b.h("ContentResolver needed with GservicesDelegateSupplier.init()");
            return null;
        }
        synchronized (this) {
            try {
                HashMap<String, String> map = this.zzb;
                AtomicBoolean atomicBoolean = this.zza;
                int i2 = 0;
                if (map == null) {
                    atomicBoolean.set(false);
                    this.zzb = new HashMap<>(16, 1.0f);
                    this.zzg = new Object();
                    contentResolver.registerContentObserver(zzgw.zza, true, new zzgz(this, null));
                } else if (atomicBoolean.getAndSet(false)) {
                    this.zzb.clear();
                    this.zzc.clear();
                    this.zzd.clear();
                    this.zze.clear();
                    this.zzf.clear();
                    this.zzg = new Object();
                    this.zzh = false;
                }
                Object obj = this.zzg;
                if (this.zzb.containsKey(str)) {
                    String str3 = this.zzb.get(str);
                    return str3 != null ? str3 : null;
                }
                String[] strArr = this.zzi;
                int length = strArr.length;
                while (true) {
                    if (i2 >= length) {
                        try {
                            String strZza = this.zzj.zza(contentResolver, str);
                            if (strZza != null && strZza.equals(null)) {
                                strZza = null;
                            }
                            synchronized (this) {
                                try {
                                    if (obj == this.zzg) {
                                        this.zzb.put(str, strZza);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (strZza != null) {
                                return strZza;
                            }
                            return null;
                        } catch (zzhd unused) {
                            return null;
                        }
                    }
                    if (str.startsWith(strArr[i2])) {
                        if (!this.zzh) {
                            try {
                                HashMap<String, String> map2 = (HashMap) this.zzj.zza(contentResolver, this.zzi, new zzhb() { // from class: com.google.android.gms.internal.measurement.zzha
                                    @Override // com.google.android.gms.internal.measurement.zzhb
                                    public final Map zza(int i3) {
                                        return new HashMap(i3, 1.0f);
                                    }
                                });
                                if (!map2.isEmpty()) {
                                    Set<String> setKeySet = map2.keySet();
                                    setKeySet.removeAll(this.zzc.keySet());
                                    setKeySet.removeAll(this.zzd.keySet());
                                    setKeySet.removeAll(this.zze.keySet());
                                    setKeySet.removeAll(this.zzf.keySet());
                                }
                                if (!map2.isEmpty()) {
                                    if (this.zzb.isEmpty()) {
                                        this.zzb = map2;
                                    } else {
                                        this.zzb.putAll(map2);
                                    }
                                }
                                this.zzh = true;
                            } catch (zzhd unused2) {
                            }
                            if (this.zzb.containsKey(str)) {
                                String str4 = this.zzb.get(str);
                                return str4 != null ? str4 : null;
                            }
                        }
                        return null;
                    }
                    i2++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
