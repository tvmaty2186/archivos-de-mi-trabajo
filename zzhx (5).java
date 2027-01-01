package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.Optional;
import com.google.common.base.e;
import defpackage.do3;
import defpackage.k2a;
import defpackage.q44;
import defpackage.xz8;
import defpackage.zg0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhx<T> {
    private static final Object zza = new Object();
    private static volatile zzie zzb = null;
    private static volatile boolean zzc = false;
    private static zzii zzd;
    private static final AtomicInteger zze;
    private final zzif zzf;
    private final String zzg;
    private Object zzh;
    private volatile int zzi;
    private volatile T zzj;
    private final boolean zzk;
    private volatile boolean zzl;

    static {
        new AtomicReference();
        zzd = new zzii(new zzil() { // from class: com.google.android.gms.internal.measurement.zzhy
            @Override // com.google.android.gms.internal.measurement.zzil
            public final boolean zza() {
                return zzhx.zzd();
            }
        });
        zze = new AtomicInteger();
    }

    private zzhx(zzif zzifVar, String str, T t, boolean z) {
        this.zzi = -1;
        String str2 = zzifVar.zza;
        if (str2 == null && zzifVar.zzb == null) {
            zg0.p("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        if (str2 != null && zzifVar.zzb != null) {
            zg0.p("Must pass one of SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.zzf = zzifVar;
        this.zzg = str;
        this.zzh = t;
        this.zzk = z;
        this.zzl = false;
    }

    private final T zzb(zzie zzieVar) {
        zzhl zzhlVarZza;
        Object objZza;
        if (this.zzf.zzb == null) {
            zzhlVarZza = zzig.zza(zzieVar.zza(), this.zzf.zza, new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhw
                @Override // java.lang.Runnable
                public final void run() {
                    zzhx.zzc();
                }
            });
        } else if (zzhv.zza(zzieVar.zza(), this.zzf.zzb)) {
            zzhlVarZza = this.zzf.zzg ? zzhi.zza(zzieVar.zza().getContentResolver(), zzhu.zza(zzhu.zza(zzieVar.zza(), this.zzf.zzb.getLastPathSegment())), new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhw
                @Override // java.lang.Runnable
                public final void run() {
                    zzhx.zzc();
                }
            }) : zzhi.zza(zzieVar.zza().getContentResolver(), this.zzf.zzb, new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhw
                @Override // java.lang.Runnable
                public final void run() {
                    zzhx.zzc();
                }
            });
        } else {
            zzhlVarZza = null;
        }
        if (zzhlVarZza == null || (objZza = zzhlVarZza.zza(zzb())) == null) {
            return null;
        }
        return zza(objZza);
    }

    public static void zzc() {
        zze.incrementAndGet();
    }

    public static /* synthetic */ boolean zzd() {
        return true;
    }

    private final T zze() {
        return (T) this.zzh;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007c A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:8:0x001c, B:10:0x0020, B:12:0x0029, B:14:0x0039, B:20:0x0055, B:22:0x0060, B:35:0x0080, B:38:0x0088, B:39:0x008d, B:40:0x0091, B:25:0x0067, B:34:0x007c, B:28:0x006e, B:31:0x0075, B:41:0x0095), top: B:47:0x001c }] */
    public final T zza() {
        T tZzb;
        if (!this.zzk) {
            xz8.s("Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.", zzd.zza(this.zzg));
        }
        int i2 = zze.get();
        if (this.zzi < i2) {
            synchronized (this) {
                try {
                    if (this.zzi < i2) {
                        zzie zzieVar = zzb;
                        Optional optionalAbsent = Optional.absent();
                        String strZza = null;
                        if (zzieVar != null) {
                            optionalAbsent = (Optional) zzieVar.zzb().get();
                            if (optionalAbsent.isPresent()) {
                                zzhr zzhrVar = (zzhr) optionalAbsent.get();
                                zzif zzifVar = this.zzf;
                                strZza = zzhrVar.zza(zzifVar.zzb, zzifVar.zza, zzifVar.zzd, this.zzg);
                            }
                        }
                        xz8.s("Must call PhenotypeFlagInitializer.maybeInit() first", zzieVar != null);
                        if (this.zzf.zzf) {
                            tZzb = zza(zzieVar);
                            if (tZzb == null && (tZzb = zzb(zzieVar)) == null) {
                                tZzb = zze();
                            }
                        } else {
                            tZzb = zzb(zzieVar);
                            if (tZzb == null && (tZzb = zza(zzieVar)) == null) {
                                tZzb = zze();
                            }
                        }
                        if (optionalAbsent.isPresent()) {
                            tZzb = strZza == null ? zze() : zza((Object) strZza);
                        }
                        this.zzj = tZzb;
                        this.zzi = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzj;
    }

    public abstract T zza(Object obj);

    public final String zzb() {
        return zza(this.zzf.zzd);
    }

    public static void zzb(final Context context) {
        if (zzb != null || context == null) {
            return;
        }
        Object obj = zza;
        synchronized (obj) {
            try {
                if (zzb == null) {
                    synchronized (obj) {
                        try {
                            zzie zzieVar = zzb;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (zzieVar == null || zzieVar.zza() != context) {
                                if (zzieVar != null) {
                                    zzhi.zzb();
                                    zzig.zza();
                                    zzhq.zza();
                                }
                                zzb = new zzhf(context, e.f(new k2a() { // from class: com.google.android.gms.internal.measurement.zzhz
                                    @Override // defpackage.k2a
                                    public final Object get() {
                                        return zzht.zza.zza(context);
                                    }
                                }));
                                zze.incrementAndGet();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ zzhx zza(zzif zzifVar, String str, Boolean bool, boolean z) {
        return new zzia(zzifVar, str, bool, true);
    }

    public static /* synthetic */ zzhx zza(zzif zzifVar, String str, Double d, boolean z) {
        return new zzid(zzifVar, str, d, true);
    }

    public static /* synthetic */ zzhx zza(zzif zzifVar, String str, Long l, boolean z) {
        return new zzib(zzifVar, str, l, true);
    }

    public static /* synthetic */ zzhx zza(zzif zzifVar, String str, String str2, boolean z) {
        return new zzic(zzifVar, str, str2, true);
    }

    private final T zza(zzie zzieVar) {
        q44 q44Var;
        zzif zzifVar = this.zzf;
        if (!zzifVar.zze && ((q44Var = zzifVar.zzh) == null || ((Boolean) q44Var.apply(zzieVar.zza())).booleanValue())) {
            zzhq zzhqVarZza = zzhq.zza(zzieVar.zza());
            zzif zzifVar2 = this.zzf;
            Object objZza = zzhqVarZza.zza(zzifVar2.zze ? null : zza(zzifVar2.zzc));
            if (objZza != null) {
                return zza(objZza);
            }
        }
        return null;
    }

    private final String zza(String str) {
        return (str == null || !str.isEmpty()) ? do3.i(str, this.zzg) : this.zzg;
    }
}
