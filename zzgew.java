package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.gr3;
import defpackage.h22;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgew implements zzgdn {

    @NotNull
    private final ws1 zza;

    @NotNull
    private final zzgvb zzb;

    @NotNull
    private final Mutex zzc;

    @NotNull
    private final Mutex zzd;

    @NotNull
    private final Mutex zze;
    private boolean zzf;
    private zzgdl zzg;
    private boolean zzh;

    @NotNull
    private final h22 zzi;

    @NotNull
    private final zzdyh zzj;

    public zzgew(@NotNull h22 h22Var, @NotNull zzgdy zzgdyVar, @NotNull zzdyh zzdyhVar, @NotNull zzgdv zzgdvVar) {
        h22Var.getClass();
        zzgdyVar.getClass();
        zzdyhVar.getClass();
        zzgdvVar.getClass();
        this.zzj = zzdyhVar;
        this.zza = zzgdyVar.zza();
        this.zzb = new zzgvb();
        this.zzc = rv.a();
        this.zzd = rv.a();
        this.zze = rv.a();
        this.zzi = h22Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzA(Continuation continuation) throws Throwable {
        zzgee zzgeeVar;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof zzgee) {
            zzgeeVar = (zzgee) continuation;
            int i2 = zzgeeVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgeeVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzgeeVar = new zzgee(this, continuation);
            }
        } else {
            zzgeeVar = new zzgee(this, continuation);
        }
        Object obj = zzgeeVar.zzb;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgeeVar.zzd;
        try {
            if (i3 == 0) {
                b.b(obj);
                mutex = this.zze;
                zzgeeVar.zza = mutex;
                zzgeeVar.zzd = 1;
                if (mutex.a(zzgeeVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) zzgeeVar.zza;
                try {
                    b.b(obj);
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.b(null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) zzgeeVar.zza;
            b.b(obj);
            mutex = mutex3;
            h22 h22Var = this.zzi;
            zzgef zzgefVar = new zzgef(null);
            zzgeeVar.zza = mutex;
            zzgeeVar.zzd = 2;
            Object objA = h22Var.a(zzgefVar, zzgeeVar);
            if (objA != coroutine_suspended) {
                Mutex mutex4 = mutex;
                obj = objA;
                mutex2 = mutex4;
                mutex2.b(null);
                return Unit.a;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.b(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzB(long j, Continuation continuation) {
        zzged zzgedVar;
        Mutex mutex;
        if (continuation instanceof zzged) {
            zzgedVar = (zzged) continuation;
            int i2 = zzgedVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgedVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgedVar = new zzged(this, continuation);
            }
        } else {
            zzgedVar = new zzged(this, continuation);
        }
        Object obj = zzgedVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgedVar.zze;
        if (i3 == 0) {
            b.b(obj);
            Mutex mutex2 = this.zzc;
            zzgedVar.zzb = mutex2;
            zzgedVar.zza = j;
            zzgedVar.zze = 1;
            if (mutex2.a(zzgedVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = zzgedVar.zza;
            mutex = (Mutex) zzgedVar.zzb;
            b.b(obj);
        }
        try {
            zzgdl zzgdlVar = this.zzg;
            if (zzgdlVar == null) {
                Intrinsics.h("adQualityDataBuilder");
                throw null;
            }
            long jZzi = j - zzgdlVar.zzi();
            zzgdl zzgdlVar2 = this.zzg;
            if (zzgdlVar2 == null) {
                Intrinsics.h("adQualityDataBuilder");
                throw null;
            }
            zzgdlVar.zzb(jZzi - zzgdlVar2.zzg());
            mutex.b(null);
            return Unit.a;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzC(Continuation continuation) throws Throwable {
        zzgei zzgeiVar;
        Mutex mutex;
        Mutex mutex2;
        zzgdm zzgdmVar;
        Throwable th;
        Mutex mutex3;
        if (continuation instanceof zzgei) {
            zzgeiVar = (zzgei) continuation;
            int i2 = zzgeiVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgeiVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgeiVar = new zzgei(this, continuation);
            }
        } else {
            zzgeiVar = new zzgei(this, continuation);
        }
        Object objA = zzgeiVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgeiVar.zze;
        try {
            if (i3 == 0) {
                b.b(objA);
                mutex = this.zzc;
                zzgeiVar.zza = mutex;
                zzgeiVar.zze = 1;
                if (mutex.a(zzgeiVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex3 = (Mutex) zzgeiVar.zza;
                    try {
                        b.b(objA);
                        mutex3.b(null);
                        return Unit.a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex3.b(null);
                        throw th;
                    }
                }
                mutex2 = (Mutex) zzgeiVar.zzb;
                zzgdmVar = (zzgdm) zzgeiVar.zza;
                b.b(objA);
                try {
                    h22 h22Var = this.zzi;
                    zzgej zzgejVar = new zzgej(zzgdmVar, null);
                    zzgeiVar.zza = mutex2;
                    zzgeiVar.zzb = null;
                    zzgeiVar.zze = 3;
                    objA = h22Var.a(zzgejVar, zzgeiVar);
                    if (objA != coroutine_suspended) {
                        mutex3 = mutex2;
                        mutex3.b(null);
                        return Unit.a;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    mutex3 = mutex2;
                    mutex3.b(null);
                    throw th;
                }
            }
            mutex = (Mutex) zzgeiVar.zza;
            b.b(objA);
            zzgdl zzgdlVar = this.zzg;
            if (zzgdlVar == null) {
                Intrinsics.h("adQualityDataBuilder");
                throw null;
            }
            zzgdm zzgdmVar2 = (zzgdm) zzgdlVar.zzbu();
            mutex.b(null);
            zzgdmVar2.getClass();
            mutex2 = this.zze;
            zzgeiVar.zza = zzgdmVar2;
            zzgeiVar.zzb = mutex2;
            zzgeiVar.zze = 2;
            if (mutex2.a(zzgeiVar) != coroutine_suspended) {
                zzgdmVar = zzgdmVar2;
                h22 h22Var2 = this.zzi;
                zzgej zzgejVar2 = new zzgej(zzgdmVar, null);
                zzgeiVar.zza = mutex2;
                zzgeiVar.zzb = null;
                zzgeiVar.zze = 3;
                objA = h22Var2.a(zzgejVar2, zzgeiVar);
                if (objA != coroutine_suspended) {
                    mutex3 = mutex2;
                    mutex3.b(null);
                    return Unit.a;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            mutex.b(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    private static final boolean zzD(zzgdm zzgdmVar) {
        boolean z;
        List listZzk = zzgdmVar.zzk();
        Long l = listZzk != null ? (Long) CollectionsKt.W(listZzk) : null;
        boolean z2 = zzgdmVar.zzl() > zzgdmVar.zzm() && !zzgdmVar.zzd();
        if (l != null) {
            if (zzgdmVar.zzi() - l.longValue() > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z2 || z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.gms.internal.ads.zzgew] */
    public final Object zzs(Continuation continuation) throws Throwable {
        zzger zzgerVar;
        Mutex mutex;
        zzgdp zzgdpVar;
        if (continuation instanceof zzger) {
            zzgerVar = (zzger) continuation;
            int i2 = zzgerVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgerVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzgerVar = new zzger(this, continuation);
            }
        } else {
            zzgerVar = new zzger(this, continuation);
        }
        Object objL = zzgerVar.zzb;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r2 = zzgerVar.zzd;
        try {
            if (r2 == 0) {
                b.b(objL);
                Mutex mutex2 = this.zze;
                zzgerVar.zza = mutex2;
                zzgerVar.zzd = 1;
                if (mutex2.a(zzgerVar) != coroutine_suspended) {
                    mutex = mutex2;
                }
            }
            if (r2 == 1) {
                Mutex mutex3 = (Mutex) zzgerVar.zza;
                b.b(objL);
                mutex = mutex3;
            } else {
                if (r2 != 2) {
                    if (r2 == 3) {
                        b.b(objL);
                        return objL;
                    }
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Mutex mutex4 = (Mutex) zzgerVar.zza;
                b.b(objL);
                r2 = mutex4;
            }
            zzgdpVar = (zzgdp) objL;
            r2.b(null);
            if (zzgdpVar != null || zzgdpVar.zza() == 0) {
                return Unit.a;
            }
            for (Map.Entry entry : zzgdpVar.zzb().entrySet()) {
                zzigw zzigwVarZzcd = ((zzgdm) entry.getValue()).zzcd();
                zzigwVarZzcd.getClass();
                zzgdl zzgdlVar = (zzgdl) zzigwVarZzcd;
                Object value = entry.getValue();
                value.getClass();
                if (zzD((zzgdm) value)) {
                    zzgdlVar.zzf(true);
                }
                zzdyh zzdyhVar = this.zzj;
                zzihc zzihcVarZzbu = zzgdlVar.zzbu();
                zzihcVarZzbu.getClass();
                zzdyhVar.zza((zzgdm) zzihcVarZzbu);
            }
            zzgerVar.zza = null;
            zzgerVar.zzd = 3;
            Object objZzA = zzA(zzgerVar);
            return objZzA == coroutine_suspended ? coroutine_suspended : objZzA;
            gr3 data = this.zzi.getData();
            zzgerVar.zza = mutex;
            zzgerVar.zzd = 2;
            objL = e.l(data, zzgerVar);
            r2 = mutex;
            if (objL != coroutine_suspended) {
                zzgdpVar = (zzgdp) objL;
                r2.b(null);
                if (zzgdpVar != null) {
                }
                return Unit.a;
            }
        } catch (Throwable th) {
            r2.b(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzt(String str, Continuation continuation) {
        zzgel zzgelVar;
        String str2;
        Mutex mutex;
        long j;
        if (continuation instanceof zzgel) {
            zzgelVar = (zzgel) continuation;
            int i2 = zzgelVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgelVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgelVar = new zzgel(this, continuation);
            }
        } else {
            zzgelVar = new zzgel(this, continuation);
        }
        Object obj = zzgelVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgelVar.zze;
        if (i3 == 0) {
            b.b(obj);
            Mutex mutex2 = this.zzc;
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzgelVar.zzf = str;
            zzgelVar.zza = mutex2;
            zzgelVar.zzb = jCurrentTimeMillis;
            zzgelVar.zze = 1;
            if (mutex2.a(zzgelVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            mutex = mutex2;
            j = jCurrentTimeMillis;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = zzgelVar.zzb;
            mutex = (Mutex) zzgelVar.zza;
            str2 = zzgelVar.zzf;
            b.b(obj);
        }
        try {
            if (this.zzf) {
                return Unit.a;
            }
            this.zzf = true;
            zzigw zzigwVarZzcd = zzgdm.zzp().zzcd();
            zzigwVarZzcd.getClass();
            zzgdl zzgdlVar = (zzgdl) zzigwVarZzcd;
            this.zzg = zzgdlVar;
            zzgdlVar.zza(str2);
            zzgdlVar.zzj(j);
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #0 {all -> 0x00a3, blocks: (B:34:0x0084, B:36:0x0088, B:46:0x00a5, B:47:0x00aa), top: B:53:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[Catch: all -> 0x00a3, TRY_ENTER, TryCatch #0 {all -> 0x00a3, blocks: (B:34:0x0084, B:36:0x0088, B:46:0x00a5, B:47:0x00aa), top: B:53:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzu(Continuation continuation) throws Throwable {
        zzgeh zzgehVar;
        Mutex mutex;
        Mutex mutex2;
        long j;
        zzgdl zzgdlVar;
        Object objZzC;
        if (continuation instanceof zzgeh) {
            zzgehVar = (zzgeh) continuation;
            int i2 = zzgehVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgehVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgehVar = new zzgeh(this, continuation);
            }
        } else {
            zzgehVar = new zzgeh(this, continuation);
        }
        Object obj = zzgehVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgehVar.zze;
        try {
            if (i3 == 0) {
                b.b(obj);
                mutex = this.zzd;
                zzgehVar.zza = mutex;
                zzgehVar.zze = 1;
                if (mutex.a(zzgehVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                mutex = (Mutex) zzgehVar.zza;
                b.b(obj);
            } else {
                if (i3 == 2) {
                    j = zzgehVar.zzb;
                    mutex2 = (Mutex) zzgehVar.zza;
                    b.b(obj);
                    try {
                        zzgdlVar = this.zzg;
                        if (zzgdlVar != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdlVar.zzo(j);
                        mutex2.b(null);
                        zzgehVar.zza = null;
                        zzgehVar.zze = 3;
                        if (zzB(j, zzgehVar) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        mutex2.b(null);
                        throw th;
                    }
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        b.b(obj);
                        return obj;
                    }
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            zzgehVar.zze = 4;
            objZzC = zzC(zzgehVar);
            if (objZzC != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objZzC;
            if (this.zzh) {
                Unit unit = Unit.a;
                mutex.b(null);
                return unit;
            }
            this.zzh = true;
            Unit unit2 = Unit.a;
            mutex.b(null);
            mutex2 = this.zzc;
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzgehVar.zza = mutex2;
            zzgehVar.zzb = jCurrentTimeMillis;
            zzgehVar.zze = 2;
            if (mutex2.a(zzgehVar) != coroutine_suspended) {
                j = jCurrentTimeMillis;
                zzgdlVar = this.zzg;
                if (zzgdlVar != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdlVar.zzo(j);
                mutex2.b(null);
                zzgehVar.zza = null;
                zzgehVar.zze = 3;
                if (zzB(j, zzgehVar) != coroutine_suspended) {
                    zzgehVar.zze = 4;
                    objZzC = zzC(zzgehVar);
                    if (objZzC != coroutine_suspended) {
                        return objZzC;
                    }
                }
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            mutex.b(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x007f A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0089 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bb A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bf A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d1 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d5 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f8 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0104 A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x010d A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0115 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:30:0x0079, B:33:0x007f, B:35:0x0085, B:37:0x0089, B:39:0x00a3, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:47:0x00be, B:48:0x00bf, B:49:0x00c2, B:50:0x00c3, B:51:0x00c6, B:52:0x00c7, B:54:0x00cb, B:56:0x00d1, B:58:0x00d5, B:60:0x00ef, B:61:0x00f8, B:62:0x00fb, B:63:0x00fc, B:64:0x00ff, B:65:0x0100, B:67:0x0104, B:70:0x010d, B:71:0x0110, B:72:0x0111, B:73:0x0114, B:74:0x0115, B:75:0x0118), top: B:81:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzv(Continuation continuation) {
        zzgev zzgevVar;
        Mutex mutex;
        Mutex mutex2;
        long j;
        zzgdl zzgdlVar;
        zzgdl zzgdlVar2;
        zzgdl zzgdlVar3;
        zzgdl zzgdlVar4;
        long jLongValue;
        zzgdl zzgdlVar5;
        zzgdl zzgdlVar6;
        long jLongValue2;
        zzgdl zzgdlVar7;
        zzgdl zzgdlVar8;
        if (continuation instanceof zzgev) {
            zzgevVar = (zzgev) continuation;
            int i2 = zzgevVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgevVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgevVar = new zzgev(this, continuation);
            }
        } else {
            zzgevVar = new zzgev(this, continuation);
        }
        Object obj = zzgevVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgevVar.zze;
        try {
            if (i3 == 0) {
                b.b(obj);
                mutex = this.zzd;
                zzgevVar.zza = mutex;
                zzgevVar.zze = 1;
                if (mutex.a(zzgevVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                mutex = (Mutex) zzgevVar.zza;
                b.b(obj);
            } else {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = zzgevVar.zzb;
                mutex2 = (Mutex) zzgevVar.zza;
                b.b(obj);
            }
            try {
                zzgdlVar = this.zzg;
                if (zzgdlVar != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                if (zzgdlVar.zzr() > 0) {
                    zzgdlVar6 = this.zzg;
                    if (zzgdlVar6 != null) {
                        Intrinsics.h("adQualityDataBuilder");
                        throw null;
                    }
                    List listZzq = zzgdlVar6.zzq();
                    listZzq.getClass();
                    Object objV = CollectionsKt.V(listZzq);
                    objV.getClass();
                    jLongValue2 = j - ((Number) objV).longValue();
                    zzgdlVar7 = this.zzg;
                    if (zzgdlVar7 != null) {
                        Intrinsics.h("adQualityDataBuilder");
                        throw null;
                    }
                    zzgdlVar7.zzt();
                    if (jLongValue2 < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                        zzgdlVar8 = this.zzg;
                        if (zzgdlVar8 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdlVar8.zzd(zzgdlVar8.zzc() + 1);
                    }
                }
                zzgdlVar2 = this.zzg;
                if (zzgdlVar2 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                if (zzgdlVar2.zzn() > 0) {
                    zzgdlVar4 = this.zzg;
                    if (zzgdlVar4 != null) {
                        Intrinsics.h("adQualityDataBuilder");
                        throw null;
                    }
                    List listZzm = zzgdlVar4.zzm();
                    listZzm.getClass();
                    Object objV2 = CollectionsKt.V(listZzm);
                    objV2.getClass();
                    jLongValue = j - ((Number) objV2).longValue();
                    zzgdlVar5 = this.zzg;
                    if (zzgdlVar5 != null) {
                        Intrinsics.h("adQualityDataBuilder");
                        throw null;
                    }
                    zzgdlVar5.zzh(zzgdlVar5.zzg() + jLongValue);
                }
                zzgdlVar3 = this.zzg;
                if (zzgdlVar3 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdlVar3.zzp(j);
                mutex2.b(null);
                return Unit.a;
            } catch (Throwable th) {
                mutex2.b(null);
                throw th;
            }
            if (!this.zzh) {
                Unit unit = Unit.a;
                mutex.b(null);
                return unit;
            }
            this.zzh = false;
            Unit unit2 = Unit.a;
            mutex.b(null);
            Mutex mutex3 = this.zzc;
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzgevVar.zza = mutex3;
            zzgevVar.zzb = jCurrentTimeMillis;
            zzgevVar.zze = 2;
            if (mutex3.a(zzgevVar) != coroutine_suspended) {
                mutex2 = mutex3;
                j = jCurrentTimeMillis;
                zzgdlVar = this.zzg;
                if (zzgdlVar != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                if (zzgdlVar.zzr() > 0) {
                    zzgdlVar6 = this.zzg;
                    if (zzgdlVar6 != null) {
                        Intrinsics.h("adQualityDataBuilder");
                        throw null;
                    }
                    List listZzq2 = zzgdlVar6.zzq();
                    listZzq2.getClass();
                    Object objV3 = CollectionsKt.V(listZzq2);
                    objV3.getClass();
                    jLongValue2 = j - ((Number) objV3).longValue();
                    zzgdlVar7 = this.zzg;
                    if (zzgdlVar7 != null) {
                        Intrinsics.h("adQualityDataBuilder");
                        throw null;
                    }
                    zzgdlVar7.zzt();
                    if (jLongValue2 < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                        zzgdlVar8 = this.zzg;
                        if (zzgdlVar8 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdlVar8.zzd(zzgdlVar8.zzc() + 1);
                    }
                }
                zzgdlVar2 = this.zzg;
                if (zzgdlVar2 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                if (zzgdlVar2.zzn() > 0) {
                    zzgdlVar4 = this.zzg;
                    if (zzgdlVar4 != null) {
                        Intrinsics.h("adQualityDataBuilder");
                        throw null;
                    }
                    List listZzm2 = zzgdlVar4.zzm();
                    listZzm2.getClass();
                    Object objV4 = CollectionsKt.V(listZzm2);
                    objV4.getClass();
                    jLongValue = j - ((Number) objV4).longValue();
                    zzgdlVar5 = this.zzg;
                    if (zzgdlVar5 != null) {
                        Intrinsics.h("adQualityDataBuilder");
                        throw null;
                    }
                    zzgdlVar5.zzh(zzgdlVar5.zzg() + jLongValue);
                }
                zzgdlVar3 = this.zzg;
                if (zzgdlVar3 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdlVar3.zzp(j);
                mutex2.b(null);
                return Unit.a;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            mutex.b(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[Catch: all -> 0x00e3, TRY_ENTER, TryCatch #0 {all -> 0x00e3, blocks: (B:35:0x008b, B:38:0x0091, B:40:0x009b, B:42:0x00a7, B:44:0x00ae, B:58:0x00e5, B:59:0x00e8, B:60:0x00e9, B:61:0x00ec, B:62:0x00ed, B:63:0x00f0, B:64:0x00f1, B:65:0x00f4), top: B:71:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009b A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:35:0x008b, B:38:0x0091, B:40:0x009b, B:42:0x00a7, B:44:0x00ae, B:58:0x00e5, B:59:0x00e8, B:60:0x00e9, B:61:0x00ec, B:62:0x00ed, B:63:0x00f0, B:64:0x00f1, B:65:0x00f4), top: B:71:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7 A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:35:0x008b, B:38:0x0091, B:40:0x009b, B:42:0x00a7, B:44:0x00ae, B:58:0x00e5, B:59:0x00e8, B:60:0x00e9, B:61:0x00ec, B:62:0x00ed, B:63:0x00f0, B:64:0x00f1, B:65:0x00f4), top: B:71:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[Catch: all -> 0x00e3, TRY_LEAVE, TryCatch #0 {all -> 0x00e3, blocks: (B:35:0x008b, B:38:0x0091, B:40:0x009b, B:42:0x00a7, B:44:0x00ae, B:58:0x00e5, B:59:0x00e8, B:60:0x00e9, B:61:0x00ec, B:62:0x00ed, B:63:0x00f0, B:64:0x00f1, B:65:0x00f4), top: B:71:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e5 A[Catch: all -> 0x00e3, TRY_ENTER, TryCatch #0 {all -> 0x00e3, blocks: (B:35:0x008b, B:38:0x0091, B:40:0x009b, B:42:0x00a7, B:44:0x00ae, B:58:0x00e5, B:59:0x00e8, B:60:0x00e9, B:61:0x00ec, B:62:0x00ed, B:63:0x00f0, B:64:0x00f1, B:65:0x00f4), top: B:71:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e9 A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:35:0x008b, B:38:0x0091, B:40:0x009b, B:42:0x00a7, B:44:0x00ae, B:58:0x00e5, B:59:0x00e8, B:60:0x00e9, B:61:0x00ec, B:62:0x00ed, B:63:0x00f0, B:64:0x00f1, B:65:0x00f4), top: B:71:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ed A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:35:0x008b, B:38:0x0091, B:40:0x009b, B:42:0x00a7, B:44:0x00ae, B:58:0x00e5, B:59:0x00e8, B:60:0x00e9, B:61:0x00ec, B:62:0x00ed, B:63:0x00f0, B:64:0x00f1, B:65:0x00f4), top: B:71:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00f1 A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:35:0x008b, B:38:0x0091, B:40:0x009b, B:42:0x00a7, B:44:0x00ae, B:58:0x00e5, B:59:0x00e8, B:60:0x00e9, B:61:0x00ec, B:62:0x00ed, B:63:0x00f0, B:64:0x00f1, B:65:0x00f4), top: B:71:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzw(Continuation continuation) throws Throwable {
        zzgep zzgepVar;
        Mutex mutex;
        Mutex mutex2;
        long j;
        zzgdl zzgdlVar;
        long jZzi;
        zzgdl zzgdlVar2;
        zzgdl zzgdlVar3;
        zzgdl zzgdlVar4;
        zzgdm zzgdmVar;
        zzgdm zzgdmVar2;
        Object objZzz;
        if (continuation instanceof zzgep) {
            zzgepVar = (zzgep) continuation;
            int i2 = zzgepVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgepVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgepVar = new zzgep(this, continuation);
            }
        } else {
            zzgepVar = new zzgep(this, continuation);
        }
        Object obj = zzgepVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgepVar.zze;
        try {
            if (i3 == 0) {
                b.b(obj);
                mutex = this.zzc;
                zzgepVar.zza = mutex;
                zzgepVar.zze = 1;
                if (mutex.a(zzgepVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                mutex = (Mutex) zzgepVar.zza;
                b.b(obj);
            } else {
                if (i3 == 2) {
                    j = zzgepVar.zzb;
                    mutex2 = (Mutex) zzgepVar.zza;
                    b.b(obj);
                    try {
                        zzgdlVar = this.zzg;
                        if (zzgdlVar != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        jZzi = j - zzgdlVar.zzi();
                        zzgdlVar2 = this.zzg;
                        if (zzgdlVar2 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdlVar.zzb(jZzi - zzgdlVar2.zzg());
                        zzgdlVar3 = this.zzg;
                        if (zzgdlVar3 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdlVar3.zzl(j);
                        zzgdlVar4 = this.zzg;
                        if (zzgdlVar4 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdmVar = (zzgdm) zzgdlVar4.zzbu();
                        mutex2.b(null);
                        zzgdmVar.getClass();
                        zzgepVar.zza = zzgdmVar;
                        zzgepVar.zze = 3;
                        if (zzC(zzgepVar) != coroutine_suspended) {
                            zzgdmVar2 = zzgdmVar;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        mutex2.b(null);
                        throw th;
                    }
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        b.b(obj);
                        return obj;
                    }
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zzgdmVar2 = (zzgdm) zzgepVar.zza;
                b.b(obj);
            }
            if (this.zzj.zza(zzgdmVar2)) {
                return Unit.a;
            }
            String strZza = zzgdmVar2.zza();
            strZza.getClass();
            zzgepVar.zza = null;
            zzgepVar.zze = 4;
            objZzz = zzz(strZza, zzgepVar);
            if (objZzz != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objZzz;
            if (!this.zzf) {
                Unit unit = Unit.a;
                mutex.b(null);
                return unit;
            }
            this.zzf = false;
            Unit unit2 = Unit.a;
            mutex.b(null);
            mutex2 = this.zzc;
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzgepVar.zza = mutex2;
            zzgepVar.zzb = jCurrentTimeMillis;
            zzgepVar.zze = 2;
            if (mutex2.a(zzgepVar) != coroutine_suspended) {
                j = jCurrentTimeMillis;
                zzgdlVar = this.zzg;
                if (zzgdlVar != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                jZzi = j - zzgdlVar.zzi();
                zzgdlVar2 = this.zzg;
                if (zzgdlVar2 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdlVar.zzb(jZzi - zzgdlVar2.zzg());
                zzgdlVar3 = this.zzg;
                if (zzgdlVar3 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdlVar3.zzl(j);
                zzgdlVar4 = this.zzg;
                if (zzgdlVar4 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdmVar = (zzgdm) zzgdlVar4.zzbu();
                mutex2.b(null);
                zzgdmVar.getClass();
                zzgepVar.zza = zzgdmVar;
                zzgepVar.zze = 3;
                if (zzC(zzgepVar) != coroutine_suspended) {
                    zzgdmVar2 = zzgdmVar;
                    if (this.zzj.zza(zzgdmVar2)) {
                        return Unit.a;
                    }
                    String strZza2 = zzgdmVar2.zza();
                    strZza2.getClass();
                    zzgepVar.zza = null;
                    zzgepVar.zze = 4;
                    objZzz = zzz(strZza2, zzgepVar);
                    if (objZzz != coroutine_suspended) {
                        return objZzz;
                    }
                }
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            mutex.b(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[Catch: all -> 0x00e9, TRY_ENTER, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[Catch: all -> 0x00e9, TRY_LEAVE, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb A[Catch: all -> 0x00e9, TRY_ENTER, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f3 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:34:0x008a, B:37:0x0090, B:39:0x009a, B:41:0x00a6, B:43:0x00ad, B:45:0x00b4, B:59:0x00eb, B:60:0x00ee, B:61:0x00ef, B:62:0x00f2, B:63:0x00f3, B:64:0x00f6, B:65:0x00f7, B:66:0x00fa, B:67:0x00fb, B:68:0x00fe), top: B:74:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzx(Continuation continuation) throws Throwable {
        zzget zzgetVar;
        Mutex mutex;
        Mutex mutex2;
        long jCurrentTimeMillis;
        zzgdl zzgdlVar;
        long jZzi;
        zzgdl zzgdlVar2;
        zzgdl zzgdlVar3;
        zzgdl zzgdlVar4;
        zzgdl zzgdlVar5;
        zzgdm zzgdmVar;
        zzgdm zzgdmVar2;
        Object objZzz;
        if (continuation instanceof zzget) {
            zzgetVar = (zzget) continuation;
            int i2 = zzgetVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgetVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgetVar = new zzget(this, continuation);
            }
        } else {
            zzgetVar = new zzget(this, continuation);
        }
        Object obj = zzgetVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgetVar.zze;
        try {
            if (i3 == 0) {
                b.b(obj);
                mutex = this.zzc;
                zzgetVar.zza = mutex;
                zzgetVar.zze = 1;
                if (mutex.a(zzgetVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                mutex = (Mutex) zzgetVar.zza;
                b.b(obj);
            } else {
                if (i3 == 2) {
                    jCurrentTimeMillis = zzgetVar.zzb;
                    mutex2 = (Mutex) zzgetVar.zza;
                    b.b(obj);
                    try {
                        zzgdlVar = this.zzg;
                        if (zzgdlVar != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        jZzi = jCurrentTimeMillis - zzgdlVar.zzi();
                        zzgdlVar2 = this.zzg;
                        if (zzgdlVar2 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdlVar.zzb(jZzi - zzgdlVar2.zzg());
                        zzgdlVar3 = this.zzg;
                        if (zzgdlVar3 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdlVar3.zzk(jCurrentTimeMillis);
                        zzgdlVar4 = this.zzg;
                        if (zzgdlVar4 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdlVar4.zze(true);
                        zzgdlVar5 = this.zzg;
                        if (zzgdlVar5 != null) {
                            Intrinsics.h("adQualityDataBuilder");
                            throw null;
                        }
                        zzgdmVar = (zzgdm) zzgdlVar5.zzbu();
                        mutex2.b(null);
                        zzgdmVar.getClass();
                        zzgetVar.zza = zzgdmVar;
                        zzgetVar.zze = 3;
                        if (zzC(zzgetVar) != coroutine_suspended) {
                            zzgdmVar2 = zzgdmVar;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        mutex2.b(null);
                        throw th;
                    }
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        b.b(obj);
                        return obj;
                    }
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zzgdmVar2 = (zzgdm) zzgetVar.zza;
                b.b(obj);
            }
            if (this.zzj.zza(zzgdmVar2)) {
                return Unit.a;
            }
            String strZza = zzgdmVar2.zza();
            strZza.getClass();
            zzgetVar.zza = null;
            zzgetVar.zze = 4;
            objZzz = zzz(strZza, zzgetVar);
            if (objZzz != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objZzz;
            if (!this.zzf) {
                Unit unit = Unit.a;
                mutex.b(null);
                return unit;
            }
            this.zzf = false;
            Unit unit2 = Unit.a;
            mutex.b(null);
            mutex2 = this.zzc;
            jCurrentTimeMillis = System.currentTimeMillis();
            zzgetVar.zza = mutex2;
            zzgetVar.zzb = jCurrentTimeMillis;
            zzgetVar.zze = 2;
            if (mutex2.a(zzgetVar) != coroutine_suspended) {
                zzgdlVar = this.zzg;
                if (zzgdlVar != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                jZzi = jCurrentTimeMillis - zzgdlVar.zzi();
                zzgdlVar2 = this.zzg;
                if (zzgdlVar2 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdlVar.zzb(jZzi - zzgdlVar2.zzg());
                zzgdlVar3 = this.zzg;
                if (zzgdlVar3 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdlVar3.zzk(jCurrentTimeMillis);
                zzgdlVar4 = this.zzg;
                if (zzgdlVar4 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdlVar4.zze(true);
                zzgdlVar5 = this.zzg;
                if (zzgdlVar5 != null) {
                    Intrinsics.h("adQualityDataBuilder");
                    throw null;
                }
                zzgdmVar = (zzgdm) zzgdlVar5.zzbu();
                mutex2.b(null);
                zzgdmVar.getClass();
                zzgetVar.zza = zzgdmVar;
                zzgetVar.zze = 3;
                if (zzC(zzgetVar) != coroutine_suspended) {
                    zzgdmVar2 = zzgdmVar;
                    if (this.zzj.zza(zzgdmVar2)) {
                        return Unit.a;
                    }
                    String strZza2 = zzgdmVar2.zza();
                    strZza2.getClass();
                    zzgetVar.zza = null;
                    zzgetVar.zze = 4;
                    objZzz = zzz(strZza2, zzgetVar);
                    if (objZzz != coroutine_suspended) {
                        return objZzz;
                    }
                }
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            mutex.b(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzy(Continuation continuation) {
        zzgen zzgenVar;
        Mutex mutex;
        long j;
        if (continuation instanceof zzgen) {
            zzgenVar = (zzgen) continuation;
            int i2 = zzgenVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgenVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgenVar = new zzgen(this, continuation);
            }
        } else {
            zzgenVar = new zzgen(this, continuation);
        }
        Object obj = zzgenVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgenVar.zze;
        if (i3 == 0) {
            b.b(obj);
            Mutex mutex2 = this.zzc;
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzgenVar.zzb = mutex2;
            zzgenVar.zza = jCurrentTimeMillis;
            zzgenVar.zze = 1;
            if (mutex2.a(zzgenVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            j = jCurrentTimeMillis;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = zzgenVar.zza;
            mutex = (Mutex) zzgenVar.zzb;
            b.b(obj);
        }
        try {
            zzgdl zzgdlVar = this.zzg;
            if (zzgdlVar == null) {
                Intrinsics.h("adQualityDataBuilder");
                throw null;
            }
            zzgdlVar.zzs(j);
            mutex.b(null);
            return Unit.a;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzz(String str, Continuation continuation) throws Throwable {
        zzgeb zzgebVar;
        String str2;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof zzgeb) {
            zzgebVar = (zzgeb) continuation;
            int i2 = zzgebVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgebVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzgebVar = new zzgeb(this, continuation);
            }
        } else {
            zzgebVar = new zzgeb(this, continuation);
        }
        Object objA = zzgebVar.zzc;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = zzgebVar.zze;
        try {
            if (i3 == 0) {
                b.b(objA);
                Mutex mutex3 = this.zze;
                zzgebVar.zza = str;
                zzgebVar.zzb = mutex3;
                zzgebVar.zze = 1;
                if (mutex3.a(zzgebVar) != coroutine_suspended) {
                    str2 = str;
                    mutex = mutex3;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) zzgebVar.zza;
                try {
                    b.b(objA);
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.b(null);
                    throw th;
                }
            }
            mutex = (Mutex) zzgebVar.zzb;
            str2 = (String) zzgebVar.zza;
            b.b(objA);
            h22 h22Var = this.zzi;
            zzgec zzgecVar = new zzgec(str2, null);
            zzgebVar.zza = mutex;
            zzgebVar.zzb = null;
            zzgebVar.zze = 2;
            objA = h22Var.a(zzgecVar, zzgebVar);
            if (objA != coroutine_suspended) {
                mutex2 = mutex;
                mutex2.b(null);
                return Unit.a;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.b(null);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdn
    public final void zza() {
        ki1.C(this.zza, null, null, new zzgeq(this, null), 3);
    }

    @Override // com.google.android.gms.internal.ads.zzgdn
    public final void zzb(@NotNull String str) {
        str.getClass();
        zzgve.zza(this.zza, this.zzb, new zzgek(this, str, null));
    }

    @Override // com.google.android.gms.internal.ads.zzgdn
    public final void zzc() {
        zzgve.zza(this.zza, this.zzb, new zzgeg(this, null));
    }

    @Override // com.google.android.gms.internal.ads.zzgdn
    public final void zzd() {
        zzgve.zza(this.zza, this.zzb, new zzgeu(this, null));
    }

    @Override // com.google.android.gms.internal.ads.zzgdn
    public final void zze() {
        zzgve.zza(this.zza, this.zzb, new zzgeo(this, null));
    }

    @Override // com.google.android.gms.internal.ads.zzgdn
    public final void zzf() {
        zzgve.zza(this.zza, this.zzb, new zzges(this, null));
    }

    @Override // com.google.android.gms.internal.ads.zzgdn
    public final void zzg() {
        zzgve.zza(this.zza, this.zzb, new zzgem(this, null));
    }
}
