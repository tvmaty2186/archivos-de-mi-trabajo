package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;
import defpackage.zg0;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzux {
    static final zzur zza = zzur.zza;
    static final int zzd = 1;
    static final int zze = 1;
    static final int zzf = 2;
    public static final /* synthetic */ int zzg = 0;
    final List zzb;
    final zzur zzc;
    private final ThreadLocal zzh;
    private final ConcurrentMap zzi;
    private final zzwn zzj;
    private final zzye zzk;

    public zzux(zzwp zzwpVar, int i2, Map map, boolean z, boolean z2, boolean z3, boolean z4, zzur zzurVar, zzvm zzvmVar, boolean z5, boolean z6, int i3, String str, int i4, int i5, List list, List list2, List list3, int i6, int i7, List list4) {
        this.zzh = new ThreadLocal();
        this.zzi = new ConcurrentHashMap();
        zzwn zzwnVar = new zzwn(map, true, list4);
        this.zzj = zzwnVar;
        this.zzc = zzurVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzaak.zzW);
        arrayList.add(zzyp.zza(i6));
        arrayList.add(zzwpVar);
        arrayList.addAll(list3);
        arrayList.add(zzaak.zzC);
        arrayList.add(zzaak.zzm);
        arrayList.add(zzaak.zzg);
        arrayList.add(zzaak.zzi);
        arrayList.add(zzaak.zzk);
        zzvp zzvpVar = zzaak.zzt;
        arrayList.add(zzaak.zzc(Long.TYPE, Long.class, zzvpVar));
        arrayList.add(zzaak.zzc(Double.TYPE, Double.class, z5 ? zzaak.zzv : new zzus(this)));
        arrayList.add(zzaak.zzc(Float.TYPE, Float.class, z5 ? zzaak.zzu : new zzut(this)));
        arrayList.add(zzyn.zza(i7));
        arrayList.add(zzaak.zzo);
        arrayList.add(zzaak.zzq);
        arrayList.add(zzaak.zzb(AtomicLong.class, new zzuu(zzvpVar).nullSafe()));
        arrayList.add(zzaak.zzb(AtomicLongArray.class, new zzuv(zzvpVar).nullSafe()));
        arrayList.add(zzaak.zzs);
        arrayList.add(zzaak.zzx);
        arrayList.add(zzaak.zzE);
        arrayList.add(zzaak.zzG);
        arrayList.add(zzaak.zzb(BigDecimal.class, zzaak.zzz));
        arrayList.add(zzaak.zzb(BigInteger.class, zzaak.zzA));
        arrayList.add(zzaak.zzb(zzww.class, zzaak.zzB));
        arrayList.add(zzaak.zzI);
        arrayList.add(zzaak.zzK);
        arrayList.add(zzaak.zzO);
        arrayList.add(zzaak.zzQ);
        arrayList.add(zzaak.zzU);
        arrayList.add(zzaak.zzM);
        arrayList.add(zzaak.zzd);
        arrayList.add(zzya.zza);
        arrayList.add(zzaak.zzS);
        if (zzaay.zza) {
            arrayList.add(zzaay.zzc);
            arrayList.add(zzaay.zzb);
            arrayList.add(zzaay.zzd);
        }
        arrayList.add(zzxu.zza);
        arrayList.add(zzaak.zzb);
        arrayList.add(new zzxw(zzwnVar));
        arrayList.add(new zzyl(zzwnVar, false));
        zzye zzyeVar = new zzye(zzwnVar);
        this.zzk = zzyeVar;
        arrayList.add(zzyeVar);
        arrayList.add(zzaak.zzX);
        arrayList.add(new zzyx(zzwnVar, i2, zzwpVar, zzyeVar, list4));
        this.zzb = Collections.unmodifiableList(arrayList);
    }

    public static void zza(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 144);
            sb.append(d);
            sb.append(" is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public final String toString() {
        zzwn zzwnVar = this.zzj;
        String strValueOf = String.valueOf(this.zzb);
        String string = zzwnVar.toString();
        StringBuilder sb = new StringBuilder(strValueOf.length() + 50 + string.length() + 1);
        dv9.x(sb, "{serializeNulls:false,factories:", strValueOf, ",instanceCreators:", string);
        sb.append("}");
        return sb.toString();
    }

    public final zzvp zzb(zzaaz zzaazVar) {
        boolean z;
        Objects.requireNonNull(zzaazVar, "type must not be null");
        zzvp zzvpVar = (zzvp) this.zzi.get(zzaazVar);
        if (zzvpVar != null) {
            return zzvpVar;
        }
        ThreadLocal threadLocal = this.zzh;
        Map map = (Map) threadLocal.get();
        boolean z2 = false;
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            zzvp zzvpVar2 = (zzvp) map.get(zzaazVar);
            if (zzvpVar2 != null) {
                return zzvpVar2;
            }
            z = false;
        }
        try {
            zzuw zzuwVar = new zzuw();
            map.put(zzaazVar, zzuwVar);
            Iterator it = this.zzb.iterator();
            zzvp zzvpVarZza = null;
            while (it.hasNext()) {
                zzvpVarZza = ((zzvq) it.next()).zza(this, zzaazVar);
                if (zzvpVarZza != null) {
                    zzuwVar.zza(zzvpVarZza);
                    map.put(zzaazVar, zzvpVarZza);
                    break;
                }
            }
            if (z) {
                this.zzh.remove();
                z2 = true;
            }
            if (zzvpVarZza == null) {
                zg0.p("GSON (2.13.2) cannot handle ".concat(String.valueOf(zzaazVar)));
                return null;
            }
            if (z2) {
                this.zzi.putAll(map);
            }
            return zzvpVarZza;
        } catch (Throwable th) {
            if (z) {
                this.zzh.remove();
            }
            throw th;
        }
    }

    public final zzvp zzc(zzvq zzvqVar, zzaaz zzaazVar) {
        Objects.requireNonNull(zzvqVar, "skipPast must not be null");
        Objects.requireNonNull(zzaazVar, "type must not be null");
        zzye zzyeVar = this.zzk;
        if (true == zzyeVar.zzc(zzaazVar, zzvqVar)) {
            zzvqVar = zzyeVar;
        }
        boolean z = false;
        for (zzvq zzvqVar2 : this.zzb) {
            if (z) {
                zzvp zzvpVarZza = zzvqVar2.zza(this, zzaazVar);
                if (zzvpVarZza != null) {
                    return zzvpVarZza;
                }
            } else if (zzvqVar2 == zzvqVar) {
                z = true;
            }
        }
        if (!z) {
            return zzb(zzaazVar);
        }
        zg0.p("GSON cannot serialize or deserialize ".concat(String.valueOf(zzaazVar)));
        return null;
    }

    public final String zzd(Object obj) {
        StringBuilder sb = new StringBuilder();
        Class<?> cls = obj.getClass();
        try {
            zzabd zzabdVar = new zzabd(zzxn.zzb(sb));
            zzabdVar.zzn(this.zzc);
            zzabdVar.zzr(true);
            zzabdVar.zzp(zzvm.LEGACY_STRICT);
            zzabdVar.zzt(false);
            zze(obj, cls, zzabdVar);
            return sb.toString();
        } catch (IOException e) {
            throw new zzvd(e);
        }
    }

    public final void zze(Object obj, Type type, zzabd zzabdVar) throws zzvd {
        zzvp zzvpVarZzb = zzb(zzaaz.zzc(type));
        zzvm zzvmVarZzq = zzabdVar.zzq();
        if (zzabdVar.zzq() == zzvm.LEGACY_STRICT) {
            zzabdVar.zzp(zzvm.LENIENT);
        }
        boolean zZzs = zzabdVar.zzs();
        boolean zZzu = zzabdVar.zzu();
        zzabdVar.zzr(true);
        zzabdVar.zzt(false);
        try {
            try {
                zzvpVarZzb.write(zzabdVar, obj);
                zzabdVar.zzp(zzvmVarZzq);
                zzabdVar.zzr(zZzs);
                zzabdVar.zzt(zZzu);
            } catch (IOException e) {
                throw new zzvd(e);
            } catch (AssertionError e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 30);
                sb.append("AssertionError (GSON 2.13.2): ");
                sb.append(message);
                throw new AssertionError(sb.toString(), e2);
            }
        } catch (Throwable th) {
            zzabdVar.zzp(zzvmVarZzq);
            zzabdVar.zzr(zZzs);
            zzabdVar.zzt(zZzu);
            throw th;
        }
    }

    public final Object zzf(String str, zzaaz zzaazVar) throws zzvk {
        if (str == null) {
            return null;
        }
        zzabb zzabbVar = new zzabb(new StringReader(str));
        zzabbVar.zzt(zzvm.LEGACY_STRICT);
        Object objZzg = zzg(zzabbVar, zzaazVar);
        if (objZzg != null) {
            try {
                if (zzabbVar.zzr() != 10) {
                    throw new zzvk("JSON document was not fully consumed.");
                }
            } catch (zzabe e) {
                throw new zzvk(e);
            } catch (IOException e2) {
                throw new zzvd(e2);
            }
        }
        return objZzg;
    }

    public final Object zzg(zzabb zzabbVar, zzaaz zzaazVar) throws zzvk, zzvd {
        boolean z;
        zzvm zzvmVarZzu = zzabbVar.zzu();
        if (zzabbVar.zzu() == zzvm.LEGACY_STRICT) {
            zzabbVar.zzt(zzvm.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        try {
                            zzabbVar.zzr();
                            z = false;
                            try {
                                zzvp zzvpVarZzb = zzb(zzaazVar);
                                Object obj = zzvpVarZzb.read(zzabbVar);
                                Class clsZza = zzaazVar.zza();
                                if (clsZza == Integer.TYPE) {
                                    clsZza = Integer.class;
                                } else if (clsZza == Float.TYPE) {
                                    clsZza = Float.class;
                                } else if (clsZza == Byte.TYPE) {
                                    clsZza = Byte.class;
                                } else if (clsZza == Double.TYPE) {
                                    clsZza = Double.class;
                                } else if (clsZza == Long.TYPE) {
                                    clsZza = Long.class;
                                } else if (clsZza == Character.TYPE) {
                                    clsZza = Character.class;
                                } else if (clsZza == Boolean.TYPE) {
                                    clsZza = Boolean.class;
                                } else if (clsZza == Short.TYPE) {
                                    clsZza = Short.class;
                                } else if (clsZza == Void.TYPE) {
                                    clsZza = Void.class;
                                }
                                if (obj != null && !clsZza.isInstance(obj)) {
                                    String string = zzvpVarZzb.toString();
                                    String strValueOf = String.valueOf(zzaazVar.zza());
                                    String strValueOf2 = String.valueOf(obj.getClass());
                                    StringBuilder sb = new StringBuilder(string.length() + 47 + strValueOf.length() + 21 + strValueOf2.length() + 61);
                                    sb.append("Type adapter '");
                                    sb.append(string);
                                    sb.append("' returned wrong type; requested ");
                                    sb.append(strValueOf);
                                    sb.append(" but got instance of ");
                                    sb.append(strValueOf2);
                                    sb.append("\nVerify that the adapter was registered for the correct type.");
                                    throw new ClassCastException(sb.toString());
                                }
                                zzabbVar.zzt(zzvmVarZzu);
                                return obj;
                            } catch (EOFException e) {
                                e = e;
                                if (!z) {
                                    throw new zzvk(e);
                                }
                                zzabbVar.zzt(zzvmVarZzu);
                                return null;
                            }
                        } catch (IOException e2) {
                            throw new zzvk(e2);
                        }
                    } catch (IllegalStateException e3) {
                        throw new zzvk(e3);
                    }
                } catch (AssertionError e4) {
                    String message = e4.getMessage();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 30);
                    sb2.append("AssertionError (GSON 2.13.2): ");
                    sb2.append(message);
                    throw new AssertionError(sb2.toString(), e4);
                }
            } catch (Throwable th) {
                zzabbVar.zzt(zzvmVarZzu);
                throw th;
            }
        } catch (EOFException e5) {
            e = e5;
            z = true;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzux() {
        zzwp zzwpVar = zzwp.zza;
        int i2 = zzd;
        Map map = Collections.EMPTY_MAP;
        zzur zzurVar = zza;
        List list = Collections.EMPTY_LIST;
        this(zzwpVar, i2, map, false, false, false, true, zzurVar, null, false, true, 1, null, 2, 2, list, list, list, zze, zzf, list);
    }
}
