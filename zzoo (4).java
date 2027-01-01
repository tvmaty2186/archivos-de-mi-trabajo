package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzoo {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzop zzc;
    private final zznf zzd;
    private final zzna zze;

    @Nullable
    private zzod zzf;
    private final Object zzg = new Object();

    public zzoo(@NonNull Context context, @NonNull zzop zzopVar, @NonNull zznf zznfVar, @NonNull zzna zznaVar, boolean z) {
        this.zzb = context;
        this.zzc = zzopVar;
        this.zzd = zznfVar;
        this.zze = zznaVar;
    }

    private final synchronized Class zzd(@NonNull zzoe zzoeVar) throws zzon {
        try {
            String strZza = zzoeVar.zza().zza();
            HashMap map = zza;
            Class cls = (Class) map.get(strZza);
            if (cls != null) {
                return cls;
            }
            try {
                if (!this.zze.zza(zzoeVar.zzb())) {
                    throw new zzon(2026, "VM did not pass signature verification");
                }
                try {
                    File fileZzc = zzoeVar.zzc();
                    if (!fileZzc.exists()) {
                        fileZzc.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(zzoeVar.zzb().getAbsolutePath(), fileZzc.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strZza, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e) {
                    e = e;
                    throw new zzon(2008, e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    throw new zzon(2008, e);
                } catch (SecurityException e3) {
                    e = e3;
                    throw new zzon(2008, e);
                }
            } catch (GeneralSecurityException e4) {
                throw new zzon(2026, e4);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean zza(@NonNull zzoe zzoeVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzod zzodVar = new zzod(zzd(zzoeVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzoeVar.zzd(), null, new Bundle(), 2), zzoeVar, this.zzc, this.zzd, false);
                if (!zzodVar.zzf()) {
                    throw new zzon(4000, "init failed");
                }
                int iZzh = zzodVar.zzh();
                if (iZzh != 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iZzh).length() + 4);
                    sb.append("ci: ");
                    sb.append(iZzh);
                    throw new zzon(4001, sb.toString());
                }
                synchronized (this.zzg) {
                    zzod zzodVar2 = this.zzf;
                    if (zzodVar2 != null) {
                        try {
                            zzodVar2.zzg();
                        } catch (zzon e) {
                            this.zzd.zzc(e.zza(), -1L, e);
                        }
                        this.zzf = zzodVar;
                    } else {
                        this.zzf = zzodVar;
                    }
                    throw th;
                }
                this.zzd.zzb(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                throw new zzon(2004, e2);
            }
        } catch (zzon e3) {
            this.zzd.zzc(e3.zza(), System.currentTimeMillis() - jCurrentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.zzd.zzc(4010, System.currentTimeMillis() - jCurrentTimeMillis, e4);
            return false;
        }
    }

    @Nullable
    public final zzni zzb() {
        zzod zzodVar;
        synchronized (this.zzg) {
            zzodVar = this.zzf;
        }
        return zzodVar;
    }

    @Nullable
    public final zzoe zzc() {
        synchronized (this.zzg) {
            try {
                zzod zzodVar = this.zzf;
                if (zzodVar == null) {
                    return null;
                }
                return zzodVar.zze();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
