package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgbr {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzgbs zzc;
    private final zzfzx zzd;
    private final zzfzs zze;
    private final boolean zzf;

    @Nullable
    private zzgbg zzg;
    private final Object zzh = new Object();

    public zzgbr(@NonNull Context context, @NonNull zzgbs zzgbsVar, @NonNull zzfzx zzfzxVar, @NonNull zzfzs zzfzsVar, boolean z) {
        this.zzb = context;
        this.zzc = zzgbsVar;
        this.zzd = zzfzxVar;
        this.zze = zzfzsVar;
        this.zzf = z;
    }

    private final synchronized Class zzd(@NonNull zzgbh zzgbhVar) throws zzgbq {
        try {
            if (zzgbhVar.zza() == null) {
                throw new zzgbq(4010, "mc");
            }
            String strZza = zzgbhVar.zza().zza();
            HashMap map = zza;
            Class cls = (Class) map.get(strZza);
            if (cls != null) {
                return cls;
            }
            try {
                if (!this.zze.zza(zzgbhVar.zzb())) {
                    throw new zzgbq(2026, "VM did not pass signature verification");
                }
                try {
                    File fileZzc = zzgbhVar.zzc();
                    if (!fileZzc.exists()) {
                        fileZzc.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(zzgbhVar.zzb().getAbsolutePath(), fileZzc.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strZza, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e) {
                    e = e;
                    throw new zzgbq(2008, e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    throw new zzgbq(2008, e);
                } catch (SecurityException e3) {
                    e = e3;
                    throw new zzgbq(2008, e);
                }
            } catch (GeneralSecurityException e4) {
                throw new zzgbq(2026, e4);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean zza(@NonNull zzgbh zzgbhVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzgbg zzgbgVar = new zzgbg(zzd(zzgbhVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzgbhVar.zzd(), null, new Bundle(), 2), zzgbhVar, this.zzc, this.zzd, this.zzf);
                if (!zzgbgVar.zzf()) {
                    throw new zzgbq(4000, "init failed");
                }
                int iZzh = zzgbgVar.zzh();
                if (iZzh != 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iZzh).length() + 4);
                    sb.append("ci: ");
                    sb.append(iZzh);
                    throw new zzgbq(4001, sb.toString());
                }
                synchronized (this.zzh) {
                    zzgbg zzgbgVar2 = this.zzg;
                    if (zzgbgVar2 != null) {
                        try {
                            zzgbgVar2.zzg();
                        } catch (zzgbq e) {
                            this.zzd.zzc(e.zza(), -1L, e);
                        }
                        this.zzg = zzgbgVar;
                    } else {
                        this.zzg = zzgbgVar;
                    }
                    throw th;
                }
                this.zzd.zzb(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                throw new zzgbq(2004, e2);
            }
        } catch (zzgbq e3) {
            this.zzd.zzc(e3.zza(), System.currentTimeMillis() - jCurrentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.zzd.zzc(4010, System.currentTimeMillis() - jCurrentTimeMillis, e4);
            return false;
        }
    }

    @Nullable
    public final zzgaa zzb() {
        zzgbg zzgbgVar;
        synchronized (this.zzh) {
            zzgbgVar = this.zzg;
        }
        return zzgbgVar;
    }

    @Nullable
    public final zzgbh zzc() {
        synchronized (this.zzh) {
            try {
                zzgbg zzgbgVar = this.zzg;
                if (zzgbgVar == null) {
                    return null;
                }
                return zzgbgVar.zze();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
