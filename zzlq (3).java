package com.google.android.gms.internal.measurement;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.dv9;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.kd4;
import defpackage.m53;
import defpackage.my5;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzlq<T> implements zzme<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmz.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlm zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlu zzn;
    private final zzkw zzo;
    private final zzmu<?, ?> zzp;
    private final zzjv<?> zzq;
    private final zzlj zzr;

    private zzlq(int[] iArr, Object[] objArr, int i2, int i3, zzlm zzlmVar, boolean z, int[] iArr2, int i4, int i5, zzlu zzluVar, zzkw zzkwVar, zzmu<?, ?> zzmuVar, zzjv<?> zzjvVar, zzlj zzljVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = zzlmVar instanceof zzkg;
        this.zzh = zzjvVar != null && zzjvVar.zza(zzlmVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i4;
        this.zzm = i5;
        this.zzn = zzluVar;
        this.zzo = zzkwVar;
        this.zzp = zzmuVar;
        this.zzq = zzjvVar;
        this.zzg = zzlmVar;
        this.zzr = zzljVar;
    }

    private final boolean zzc(T t, int i2) {
        int iZzb = zzb(i2);
        long j = iZzb & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzb >>> 20)) & zzmz.zzc(t, j)) != 0;
        }
        int iZzc = zzc(i2);
        long j2 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzmz.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmz.zzb(t, j2)) != 0;
            case 2:
                return zzmz.zzd(t, j2) != 0;
            case 3:
                return zzmz.zzd(t, j2) != 0;
            case 4:
                return zzmz.zzc(t, j2) != 0;
            case 5:
                return zzmz.zzd(t, j2) != 0;
            case 6:
                return zzmz.zzc(t, j2) != 0;
            case 7:
                return zzmz.zzh(t, j2);
            case 8:
                Object objZze = zzmz.zze(t, j2);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zziy) {
                    return !zziy.zza.equals(objZze);
                }
                gx8.c();
                return false;
            case 9:
                return zzmz.zze(t, j2) != null;
            case 10:
                return !zziy.zza.equals(zzmz.zze(t, j2));
            case 11:
                return zzmz.zzc(t, j2) != 0;
            case 12:
                return zzmz.zzc(t, j2) != 0;
            case 13:
                return zzmz.zzc(t, j2) != 0;
            case 14:
                return zzmz.zzd(t, j2) != 0;
            case 15:
                return zzmz.zzc(t, j2) != 0;
            case 16:
                return zzmz.zzd(t, j2) != 0;
            case 17:
                return zzmz.zze(t, j2) != null;
            default:
                gx8.c();
                return false;
        }
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        zg0.p("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzkg) {
            return ((zzkg) obj).zzcq();
        }
        return true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36281. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zza(T r30, byte[] r31, int r32, int r33, int r34, com.google.android.gms.internal.measurement.zzit r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlq.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzit):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zzb(T t) {
        int i2;
        int iZza;
        int i3;
        int iZzc;
        int length = this.zzc.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iZzc2 = zzc(i5);
            int i6 = this.zzc[i5];
            long j = 1048575 & iZzc2;
            int iHashCode = 37;
            switch ((iZzc2 & 267386880) >>> 20) {
                case 0:
                    i2 = i4 * 53;
                    iZza = zzkj.zza(Double.doubleToLongBits(zzmz.zza(t, j)));
                    i4 = iZza + i2;
                    break;
                case 1:
                    i2 = i4 * 53;
                    iZza = Float.floatToIntBits(zzmz.zzb(t, j));
                    i4 = iZza + i2;
                    break;
                case 2:
                    i2 = i4 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t, j));
                    i4 = iZza + i2;
                    break;
                case 3:
                    i2 = i4 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t, j));
                    i4 = iZza + i2;
                    break;
                case 4:
                    i3 = i4 * 53;
                    iZzc = zzmz.zzc(t, j);
                    i4 = i3 + iZzc;
                    break;
                case 5:
                    i2 = i4 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t, j));
                    i4 = iZza + i2;
                    break;
                case 6:
                    i3 = i4 * 53;
                    iZzc = zzmz.zzc(t, j);
                    i4 = i3 + iZzc;
                    break;
                case 7:
                    i2 = i4 * 53;
                    iZza = zzkj.zza(zzmz.zzh(t, j));
                    i4 = iZza + i2;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iZza = ((String) zzmz.zze(t, j)).hashCode();
                    i4 = iZza + i2;
                    break;
                case 9:
                    Object objZze = zzmz.zze(t, j);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iZza = zzmz.zze(t, j).hashCode();
                    i4 = iZza + i2;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iZzc = zzmz.zzc(t, j);
                    i4 = i3 + iZzc;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iZzc = zzmz.zzc(t, j);
                    i4 = i3 + iZzc;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iZzc = zzmz.zzc(t, j);
                    i4 = i3 + iZzc;
                    break;
                case 14:
                    i2 = i4 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t, j));
                    i4 = iZza + i2;
                    break;
                case 15:
                    i3 = i4 * 53;
                    iZzc = zzmz.zzc(t, j);
                    i4 = i3 + iZzc;
                    break;
                case 16:
                    i2 = i4 * 53;
                    iZza = zzkj.zza(zzmz.zzd(t, j));
                    i4 = iZza + i2;
                    break;
                case 17:
                    Object objZze2 = zzmz.zze(t, j);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i4 * 53;
                    iZza = zzmz.zze(t, j).hashCode();
                    i4 = iZza + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iZza = zzmz.zze(t, j).hashCode();
                    i4 = iZza + i2;
                    break;
                case 51:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzkj.zza(Double.doubleToLongBits(zza(t, j)));
                        i4 = iZza + i2;
                    }
                    break;
                case 52:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = Float.floatToIntBits(zzb(t, j));
                        i4 = iZza + i2;
                    }
                    break;
                case 53:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzkj.zza(zzd(t, j));
                        i4 = iZza + i2;
                    }
                    break;
                case 54:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzkj.zza(zzd(t, j));
                        i4 = iZza + i2;
                    }
                    break;
                case 55:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 56:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzkj.zza(zzd(t, j));
                        i4 = iZza + i2;
                    }
                    break;
                case 57:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 58:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzkj.zza(zze(t, j));
                        i4 = iZza + i2;
                    }
                    break;
                case 59:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = ((String) zzmz.zze(t, j)).hashCode();
                        i4 = iZza + i2;
                    }
                    break;
                case 60:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzmz.zze(t, j).hashCode();
                        i4 = iZza + i2;
                    }
                    break;
                case 61:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzmz.zze(t, j).hashCode();
                        i4 = iZza + i2;
                    }
                    break;
                case 62:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 63:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 64:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 65:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzkj.zza(zzd(t, j));
                        i4 = iZza + i2;
                    }
                    break;
                case 66:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 67:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzkj.zza(zzd(t, j));
                        i4 = iZza + i2;
                    }
                    break;
                case 68:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzmz.zze(t, j).hashCode();
                        i4 = iZza + i2;
                    }
                    break;
            }
        }
        int iHashCode2 = this.zzp.zzd(t).hashCode() + (i4 * 53);
        return this.zzh ? (iHashCode2 * 53) + this.zzq.zza(t).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zzd(T t) {
        if (zzg(t)) {
            if (t instanceof zzkg) {
                zzkg zzkgVar = (zzkg) t;
                zzkgVar.zzc(Integer.MAX_VALUE);
                zzkgVar.zza = 0;
                zzkgVar.zzcp();
            }
            int length = this.zzc.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iZzc = zzc(i2);
                long j = 1048575 & iZzc;
                int i3 = (iZzc & 267386880) >>> 20;
                if (i3 != 9) {
                    if (i3 != 60 && i3 != 68) {
                        switch (i3) {
                            case 17:
                                if (zzc((Object) t, i2)) {
                                    zze(i2).zzd(zzb.getObject(t, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.zzo.zzb(t, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t, j);
                                if (object != null) {
                                    unsafe.putObject(t, j, this.zzr.zzc(object));
                                }
                                break;
                        }
                    } else if (zzc(t, this.zzc[i2], i2)) {
                        zze(i2).zzd(zzb.getObject(t, j));
                    }
                } else if (zzc((Object) t, i2)) {
                    zze(i2).zzd(zzb.getObject(t, j));
                }
            }
            this.zzp.zzf(t);
            if (this.zzh) {
                this.zzq.zzc(t);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec A[LOOP:2: B:53:0x00db->B:58:0x00ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.measurement.zzme] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.measurement.zzme] */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final boolean zze(T t) {
        int i2;
        int i3;
        zzlq<T> zzlqVar;
        T t2;
        List list;
        ?? Zze;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < this.zzl) {
            int i8 = this.zzk[i6];
            int i9 = this.zzc[i8];
            int iZzc = this.zzc(i8);
            int i10 = this.zzc[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i7 = zzb.getInt(t, i11);
                }
                i3 = i7;
                i2 = i11;
            } else {
                i2 = i5;
                i3 = i7;
            }
            if ((268435456 & iZzc) != 0) {
                zzlqVar = this;
                t2 = t;
                if (!zzlqVar.zza(t2, i8, i2, i3, i12)) {
                    return false;
                }
            } else {
                zzlqVar = this;
                t2 = t;
            }
            int i13 = (267386880 & iZzc) >>> 20;
            if (i13 == 9 || i13 == 17) {
                if (zzlqVar.zza(t2, i8, i2, i3, i12) && !zza((Object) t2, iZzc, zzlqVar.zze(i8))) {
                    return false;
                }
            } else if (i13 == 27) {
                list = (List) zzmz.zze(t2, iZzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zze = zzlqVar.zze(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!Zze.zze(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (i13 == 60 || i13 == 68) {
                if (zzlqVar.zzc(t2, i9, i8) && !zza((Object) t2, iZzc, zzlqVar.zze(i8))) {
                    return false;
                }
            } else if (i13 == 49) {
                list = (List) zzmz.zze(t2, iZzc & 1048575);
                if (list.isEmpty()) {
                    Zze = zzlqVar.zze(i8);
                    while (i4 < list.size()) {
                        if (!Zze.zze(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i13 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzd = zzlqVar.zzr.zzd(zzmz.zze(t2, iZzc & 1048575));
                if (mapZzd.isEmpty()) {
                    continue;
                } else if (zzlqVar.zzr.zza(zzlqVar.zzf(i8)).zzc.zzb() == zznj.MESSAGE) {
                    ?? Zza = 0;
                    for (Object obj : mapZzd.values()) {
                        if (Zza == 0) {
                            Zza = Zza;
                            Zza = zzma.zza().zza((Class) obj.getClass());
                        }
                        Zza = Zza;
                        if (!Zza.zze(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i6++;
            this = zzlqVar;
            t = t2;
            i5 = i2;
            i7 = i3;
        }
        zzlq<T> zzlqVar2 = this;
        return !zzlqVar2.zzh || zzlqVar2.zzq.zza(t).zzg();
    }

    private static boolean zzg(int i2) {
        return (i2 & 536870912) != 0;
    }

    private final Object zzf(int i2) {
        return this.zzd[(i2 / 3) << 1];
    }

    private final zzkl zzd(int i2) {
        return (zzkl) this.zzd[((i2 / 3) << 1) + 1];
    }

    private static <T> long zzd(T t, long j) {
        return ((Long) zzmz.zze(t, j)).longValue();
    }

    private final int zzc(int i2) {
        return this.zzc[i2 + 1];
    }

    public static zzmx zzc(Object obj) {
        zzkg zzkgVar = (zzkg) obj;
        zzmx zzmxVar = zzkgVar.zzb;
        if (zzmxVar != zzmx.zzc()) {
            return zzmxVar;
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        zzkgVar.zzb = zzmxVarZzd;
        return zzmxVarZzd;
    }

    private final boolean zzc(T t, T t2, int i2) {
        return zzc((Object) t, i2) == zzc((Object) t2, i2);
    }

    private static <T> int zzc(T t, long j) {
        return ((Integer) zzmz.zze(t, j)).intValue();
    }

    private final boolean zzc(T t, int i2, int i3) {
        return zzmz.zzc(t, (long) (zzb(i3) & 1048575)) == i2;
    }

    private final zzme zze(int i2) {
        int i3 = (i2 / 3) << 1;
        zzme zzmeVar = (zzme) this.zzd[i3];
        if (zzmeVar != null) {
            return zzmeVar;
        }
        zzme<T> zzmeVarZza = zzma.zza().zza((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzmeVarZza;
        return zzmeVarZza;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzmz.zze(t, j)).booleanValue();
    }

    private static int zza(byte[] bArr, int i2, int i3, zzng zzngVar, Class<?> cls, zzit zzitVar) throws IOException {
        switch (zzlt.zza[zzngVar.ordinal()]) {
            case 1:
                int iZzd = zziu.zzd(bArr, i2, zzitVar);
                zzitVar.zzc = Boolean.valueOf(zzitVar.zzb != 0);
                return iZzd;
            case 2:
                return zziu.zza(bArr, i2, zzitVar);
            case 3:
                zzitVar.zzc = Double.valueOf(zziu.zza(bArr, i2));
                return i2 + 8;
            case 4:
            case 5:
                zzitVar.zzc = Integer.valueOf(zziu.zzc(bArr, i2));
                return i2 + 4;
            case 6:
            case 7:
                zzitVar.zzc = Long.valueOf(zziu.zzd(bArr, i2));
                return i2 + 8;
            case 8:
                zzitVar.zzc = Float.valueOf(zziu.zzb(bArr, i2));
                return i2 + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zziu.zzc(bArr, i2, zzitVar);
                zzitVar.zzc = Integer.valueOf(zzitVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zziu.zzd(bArr, i2, zzitVar);
                zzitVar.zzc = Long.valueOf(zzitVar.zzb);
                return iZzd2;
            case 14:
                return zziu.zza(zzma.zza().zza((Class) cls), bArr, i2, i3, zzitVar);
            case 15:
                int iZzc2 = zziu.zzc(bArr, i2, zzitVar);
                zzitVar.zzc = Integer.valueOf(zzjk.zze(zzitVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zziu.zzd(bArr, i2, zzitVar);
                zzitVar.zzc = Long.valueOf(zzjk.zza(zzitVar.zzb));
                return iZzd3;
            case 17:
                return zziu.zzb(bArr, i2, zzitVar);
            default:
                my5.h("unsupported field type.");
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:202:0x04da A[PHI: r0 r1
      0x04da: PHI (r0v6 com.google.android.gms.internal.measurement.zzlq<T>) = 
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v28 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v34 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
      (r0v1 com.google.android.gms.internal.measurement.zzlq<T>)
     binds: [B:18:0x0053, B:200:0x04d0, B:170:0x0434, B:156:0x03eb, B:148:0x03c4, B:142:0x039d, B:122:0x02bc, B:119:0x02a6, B:116:0x0290, B:113:0x027a, B:110:0x0264, B:107:0x024e, B:104:0x0238, B:101:0x0222, B:98:0x020d, B:95:0x01f8, B:92:0x01e3, B:89:0x01ce, B:86:0x01b9, B:82:0x019f, B:77:0x016b, B:74:0x015f, B:71:0x014f, B:68:0x013f, B:65:0x012f, B:62:0x0123, B:59:0x0117, B:56:0x010b, B:50:0x00ed, B:46:0x00d7, B:43:0x00c6, B:40:0x00b7, B:37:0x00a8, B:34:0x009d, B:31:0x0092, B:28:0x0083, B:25:0x0074, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x04da: PHI (r1v9 T) = 
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v10 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
     binds: [B:18:0x0053, B:200:0x04d0, B:170:0x0434, B:156:0x03eb, B:148:0x03c4, B:142:0x039d, B:122:0x02bc, B:119:0x02a6, B:116:0x0290, B:113:0x027a, B:110:0x0264, B:107:0x024e, B:104:0x0238, B:101:0x0222, B:98:0x020d, B:95:0x01f8, B:92:0x01e3, B:89:0x01ce, B:86:0x01b9, B:82:0x019f, B:77:0x016b, B:74:0x015f, B:71:0x014f, B:68:0x013f, B:65:0x012f, B:62:0x0123, B:59:0x0117, B:56:0x010b, B:50:0x00ed, B:46:0x00d7, B:43:0x00c6, B:40:0x00b7, B:37:0x00a8, B:34:0x009d, B:31:0x0092, B:28:0x0083, B:25:0x0074, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zza(T t) {
        zzmj<T, Object> zzmjVar;
        int i2;
        int iZza;
        int iZza2;
        int iZzb;
        int iZza3;
        int iZzd;
        int iZzf;
        int iZzg;
        zzlq<T> zzlqVar = this;
        T t2 = t;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (i5 < zzlqVar.zzc.length) {
            int iZzc = zzlqVar.zzc(i5);
            int i9 = (267386880 & iZzc) >>> 20;
            int[] iArr = zzlqVar.zzc;
            int i10 = iArr[i5];
            int i11 = iArr[i5 + 2];
            int i12 = i11 & i4;
            if (i9 <= 17) {
                if (i12 != i8) {
                    i6 = i12 == i4 ? 0 : unsafe.getInt(t2, i12);
                    i8 = i12;
                }
                i2 = 1 << (i11 >>> 20);
            } else {
                i2 = 0;
            }
            long j = iZzc & i4;
            if (i9 >= zzkb.zza.zza()) {
                zzkb.zzb.zza();
            }
            int i13 = i7;
            switch (i9) {
                case 0:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza = zzjn.zza(i10, 0.0d);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 1:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzjn.zza(i10, 0.0f);
                        i7 = iZza2 + i13;
                        zzlqVar = this;
                        t2 = t;
                    }
                    zzlqVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 2:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZzb = zzjn.zzb(i10, unsafe.getLong(t2, j));
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 3:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZzb = zzjn.zze(i10, unsafe.getLong(t2, j));
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 4:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZzb = zzjn.zzc(i10, unsafe.getInt(t2, j));
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 5:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzjn.zza(i10, 0L);
                        i7 = iZza2 + i13;
                        zzlqVar = this;
                        t2 = t;
                    }
                    zzlqVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 6:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzjn.zzb(i10, 0);
                        i7 = iZza2 + i13;
                        zzlqVar = this;
                        t2 = t;
                    }
                    zzlqVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 7:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzjn.zza(i10, true);
                        i7 = iZza2 + i13;
                        zzlqVar = this;
                        t2 = t;
                    }
                    zzlqVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 8:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        Object object = unsafe.getObject(t2, j);
                        if (object instanceof zziy) {
                            iZzb = zzjn.zza(i10, (zziy) object);
                        } else {
                            iZzb = zzjn.zza(i10, (String) object);
                        }
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 9:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza3 = zzmg.zza(i10, unsafe.getObject(t2, j), (zzme<?>) zzlqVar.zze(i5));
                        i7 = i13 + iZza3;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 10:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZzb = zzjn.zza(i10, (zziy) unsafe.getObject(t2, j));
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 11:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZzb = zzjn.zzf(i10, unsafe.getInt(t2, j));
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 12:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZzb = zzjn.zza(i10, unsafe.getInt(t2, j));
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 13:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzjn.zzd(i10, 0);
                        i7 = iZza2 + i13;
                        zzlqVar = this;
                        t2 = t;
                    }
                    zzlqVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 14:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzjn.zzc(i10, 0L);
                        i7 = iZza2 + i13;
                        zzlqVar = this;
                        t2 = t;
                    }
                    zzlqVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 15:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZzb = zzjn.zze(i10, unsafe.getInt(t2, j));
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 16:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZzb = zzjn.zzd(i10, unsafe.getLong(t2, j));
                        i7 = iZzb + i13;
                        zzlqVar = this;
                    }
                    zzlqVar = this;
                    i7 = i13;
                    break;
                case 17:
                    if (zzlqVar.zza(t2, i5, i8, i6, i2)) {
                        iZza = zzjn.zza(i10, (zzlm) unsafe.getObject(t2, j), zzlqVar.zze(i5));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 18:
                    iZza3 = zzmg.zzd(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 19:
                    iZza3 = zzmg.zzc(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 20:
                    iZza3 = zzmg.zzf(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 21:
                    iZza3 = zzmg.zzj(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 22:
                    iZza3 = zzmg.zze(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 23:
                    iZza3 = zzmg.zzd(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 24:
                    iZza3 = zzmg.zzc(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 25:
                    iZza3 = zzmg.zza(i10, (List<?>) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 26:
                    iZza3 = zzmg.zzb(i10, (List) unsafe.getObject(t2, j));
                    i7 = i13 + iZza3;
                    break;
                case 27:
                    iZza3 = zzmg.zzb(i10, (List<?>) unsafe.getObject(t2, j), (zzme<?>) zzlqVar.zze(i5));
                    i7 = i13 + iZza3;
                    break;
                case 28:
                    iZza3 = zzmg.zza(i10, (List<zziy>) unsafe.getObject(t2, j));
                    i7 = i13 + iZza3;
                    break;
                case 29:
                    iZza3 = zzmg.zzi(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 30:
                    iZza3 = zzmg.zzb(i10, (List<Integer>) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 31:
                    iZza3 = zzmg.zzc(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 32:
                    iZza3 = zzmg.zzd(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 33:
                    iZza3 = zzmg.zzg(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 34:
                    iZza3 = zzmg.zzh(i10, (List) unsafe.getObject(t2, j), false);
                    i7 = i13 + iZza3;
                    break;
                case 35:
                    iZzd = zzmg.zzd((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 36:
                    iZzd = zzmg.zzc((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 37:
                    iZzd = zzmg.zzf((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 38:
                    iZzd = zzmg.zzj((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 39:
                    iZzd = zzmg.zze((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 40:
                    iZzd = zzmg.zzd((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 41:
                    iZzd = zzmg.zzc((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 42:
                    iZzd = zzmg.zza((List<?>) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 43:
                    iZzd = zzmg.zzi((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 44:
                    iZzd = zzmg.zzb((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 45:
                    iZzd = zzmg.zzc((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 46:
                    iZzd = zzmg.zzd((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 47:
                    iZzd = zzmg.zzg((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 48:
                    iZzd = zzmg.zzh((List) unsafe.getObject(t2, j));
                    if (iZzd > 0) {
                        iZzf = zzjn.zzf(i10);
                        iZzg = zzjn.zzg(iZzd);
                        i7 = iZzg + iZzf + iZzd + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 49:
                    iZza3 = zzmg.zza(i10, (List<zzlm>) unsafe.getObject(t2, j), (zzme<?>) zzlqVar.zze(i5));
                    i7 = i13 + iZza3;
                    break;
                case 50:
                    iZza3 = zzlqVar.zzr.zza(i10, unsafe.getObject(t2, j), zzlqVar.zzf(i5));
                    i7 = i13 + iZza3;
                    break;
                case 51:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zza(i10, 0.0d);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 52:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zza(i10, 0.0f);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 53:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zzb(i10, zzd(t2, j));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 54:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zze(i10, zzd(t2, j));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 55:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zzc(i10, zzc(t2, j));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 56:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zza(i10, 0L);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 57:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zzb(i10, 0);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 58:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zza(i10, true);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 59:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        Object object2 = unsafe.getObject(t2, j);
                        if (object2 instanceof zziy) {
                            iZza = zzjn.zza(i10, (zziy) object2);
                        } else {
                            iZza = zzjn.zza(i10, (String) object2);
                        }
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 60:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza3 = zzmg.zza(i10, unsafe.getObject(t2, j), (zzme<?>) zzlqVar.zze(i5));
                        i7 = i13 + iZza3;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 61:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zza(i10, (zziy) unsafe.getObject(t2, j));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 62:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zzf(i10, zzc(t2, j));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 63:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zza(i10, zzc(t2, j));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 64:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zzd(i10, 0);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 65:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zzc(i10, 0L);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 66:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zze(i10, zzc(t2, j));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 67:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zzd(i10, zzd(t2, j));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 68:
                    if (zzlqVar.zzc(t2, i10, i5)) {
                        iZza = zzjn.zza(i10, (zzlm) unsafe.getObject(t2, j), zzlqVar.zze(i5));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                default:
                    i7 = i13;
                    break;
            }
            i5 += 3;
            i4 = 1048575;
        }
        zzmu<?, ?> zzmuVar = zzlqVar.zzp;
        int iZza4 = i7 + zzmuVar.zza(zzmuVar.zzd(t2));
        if (!zzlqVar.zzh) {
            return iZza4;
        }
        zzjw<T> zzjwVarZza = zzlqVar.zzq.zza(t2);
        int iZzb2 = zzjwVarZza.zza.zzb();
        int iZza5 = 0;
        while (true) {
            zzmjVar = zzjwVarZza.zza;
            if (i3 >= iZzb2) {
                break;
            }
            Map.Entry entryZza = zzmjVar.zza(i3);
            iZza5 += zzjw.zza((zzjy<?>) entryZza.getKey(), entryZza.getValue());
            i3++;
        }
        for (Map.Entry entry : zzmjVar.zzc()) {
            iZza5 += zzjw.zza((zzjy<?>) entry.getKey(), entry.getValue());
        }
        return iZza4 + iZza5;
    }

    private static <T> double zza(T t, long j) {
        return ((Double) zzmz.zze(t, j)).doubleValue();
    }

    private final int zza(int i2) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zza(i2, 0);
    }

    private final int zza(int i2, int i3) {
        int length = (this.zzc.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.zzc[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x026a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0271  */
    /* JADX WARN: Code duplicated, block: B:128:0x0287  */
    /* JADX WARN: Code duplicated, block: B:129:0x028a  */
    public static <T> zzlq<T> zza(Class<T> cls, zzlk zzlkVar, zzlu zzluVar, zzkw zzkwVar, zzmu<?, ?> zzmuVar, zzjv<?> zzjvVar, zzlj zzljVar) {
        int i2;
        int iCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        char cCharAt;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        char cCharAt8;
        int i17;
        zzmc zzmcVar;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int i21;
        int iObjectFieldOffset2;
        int iObjectFieldOffset3;
        Field fieldZza;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldZza2;
        int i26;
        Object obj2;
        Field fieldZza3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        if (zzlkVar instanceof zzmc) {
            zzmc zzmcVar2 = (zzmc) zzlkVar;
            String strZzd = zzmcVar2.zzd();
            int length = strZzd.length();
            char c = 55296;
            if (strZzd.charAt(0) >= 55296) {
                int i31 = 1;
                while (true) {
                    i2 = i31 + 1;
                    if (strZzd.charAt(i31) < 55296) {
                        break;
                    }
                    i31 = i2;
                }
            } else {
                i2 = 1;
            }
            int i32 = i2 + 1;
            int iCharAt2 = strZzd.charAt(i2);
            if (iCharAt2 >= 55296) {
                int i33 = iCharAt2 & 8191;
                int i34 = 13;
                while (true) {
                    i30 = i32 + 1;
                    cCharAt13 = strZzd.charAt(i32);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt13 & 8191) << i34;
                    i34 += 13;
                    i32 = i30;
                }
                iCharAt2 = i33 | (cCharAt13 << i34);
                i32 = i30;
            }
            if (iCharAt2 == 0) {
                i4 = 0;
                i6 = 0;
                iCharAt = 0;
                i3 = 0;
                i5 = 0;
                i8 = 0;
                iArr = zza;
                i7 = 0;
            } else {
                int i35 = i32 + 1;
                int iCharAt3 = strZzd.charAt(i32);
                if (iCharAt3 >= 55296) {
                    int i36 = iCharAt3 & 8191;
                    int i37 = 13;
                    while (true) {
                        i16 = i35 + 1;
                        cCharAt8 = strZzd.charAt(i35);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i36 |= (cCharAt8 & 8191) << i37;
                        i37 += 13;
                        i35 = i16;
                    }
                    iCharAt3 = i36 | (cCharAt8 << i37);
                    i35 = i16;
                }
                int i38 = i35 + 1;
                int iCharAt4 = strZzd.charAt(i35);
                if (iCharAt4 >= 55296) {
                    int i39 = iCharAt4 & 8191;
                    int i40 = 13;
                    while (true) {
                        i15 = i38 + 1;
                        cCharAt7 = strZzd.charAt(i38);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i39 |= (cCharAt7 & 8191) << i40;
                        i40 += 13;
                        i38 = i15;
                    }
                    iCharAt4 = i39 | (cCharAt7 << i40);
                    i38 = i15;
                }
                int i41 = i38 + 1;
                int iCharAt5 = strZzd.charAt(i38);
                if (iCharAt5 >= 55296) {
                    int i42 = iCharAt5 & 8191;
                    int i43 = 13;
                    while (true) {
                        i14 = i41 + 1;
                        cCharAt6 = strZzd.charAt(i41);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i42 |= (cCharAt6 & 8191) << i43;
                        i43 += 13;
                        i41 = i14;
                    }
                    iCharAt5 = i42 | (cCharAt6 << i43);
                    i41 = i14;
                }
                int i44 = i41 + 1;
                int iCharAt6 = strZzd.charAt(i41);
                if (iCharAt6 >= 55296) {
                    int i45 = iCharAt6 & 8191;
                    int i46 = 13;
                    while (true) {
                        i13 = i44 + 1;
                        cCharAt5 = strZzd.charAt(i44);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i45 |= (cCharAt5 & 8191) << i46;
                        i46 += 13;
                        i44 = i13;
                    }
                    iCharAt6 = i45 | (cCharAt5 << i46);
                    i44 = i13;
                }
                int i47 = i44 + 1;
                iCharAt = strZzd.charAt(i44);
                if (iCharAt >= 55296) {
                    int i48 = iCharAt & 8191;
                    int i49 = 13;
                    while (true) {
                        i12 = i47 + 1;
                        cCharAt4 = strZzd.charAt(i47);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i48 |= (cCharAt4 & 8191) << i49;
                        i49 += 13;
                        i47 = i12;
                    }
                    iCharAt = i48 | (cCharAt4 << i49);
                    i47 = i12;
                }
                int i50 = i47 + 1;
                int iCharAt7 = strZzd.charAt(i47);
                if (iCharAt7 >= 55296) {
                    int i51 = iCharAt7 & 8191;
                    int i52 = 13;
                    while (true) {
                        i11 = i50 + 1;
                        cCharAt3 = strZzd.charAt(i50);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i51 |= (cCharAt3 & 8191) << i52;
                        i52 += 13;
                        i50 = i11;
                    }
                    iCharAt7 = i51 | (cCharAt3 << i52);
                    i50 = i11;
                }
                int i53 = i50 + 1;
                int iCharAt8 = strZzd.charAt(i50);
                if (iCharAt8 >= 55296) {
                    int i54 = iCharAt8 & 8191;
                    int i55 = 13;
                    while (true) {
                        i10 = i53 + 1;
                        cCharAt2 = strZzd.charAt(i53);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i54 |= (cCharAt2 & 8191) << i55;
                        i55 += 13;
                        i53 = i10;
                    }
                    iCharAt8 = i54 | (cCharAt2 << i55);
                    i53 = i10;
                }
                int i56 = i53 + 1;
                int iCharAt9 = strZzd.charAt(i53);
                if (iCharAt9 >= 55296) {
                    int i57 = iCharAt9 & 8191;
                    int i58 = 13;
                    while (true) {
                        i9 = i56 + 1;
                        cCharAt = strZzd.charAt(i56);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i57 |= (cCharAt & 8191) << i58;
                        i58 += 13;
                        i56 = i9;
                    }
                    iCharAt9 = i57 | (cCharAt << i58);
                    i56 = i9;
                }
                int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
                int i59 = (iCharAt3 << 1) + iCharAt4;
                int i60 = iCharAt7;
                i3 = iCharAt5;
                i4 = i60;
                i5 = iCharAt6;
                i6 = i59;
                iArr = iArr2;
                i7 = iCharAt3;
                i8 = iCharAt9;
                i32 = i56;
            }
            Unsafe unsafe = zzb;
            Object[] objArrZze = zzmcVar2.zze();
            Class<?> cls2 = zzmcVar2.zza().getClass();
            int[] iArr3 = new int[iCharAt * 3];
            Object[] objArr = new Object[iCharAt << 1];
            int i61 = i8 + i4;
            int i62 = i8;
            int i63 = i61;
            int i64 = 0;
            int i65 = 0;
            while (i32 < length) {
                int i66 = i32 + 1;
                int iCharAt10 = strZzd.charAt(i32);
                if (iCharAt10 >= c) {
                    int i67 = iCharAt10 & 8191;
                    int i68 = i66;
                    int i69 = 13;
                    while (true) {
                        i29 = i68 + 1;
                        cCharAt12 = strZzd.charAt(i68);
                        if (cCharAt12 < c) {
                            break;
                        }
                        i67 |= (cCharAt12 & 8191) << i69;
                        i69 += 13;
                        i68 = i29;
                    }
                    iCharAt10 = i67 | (cCharAt12 << i69);
                    i17 = i29;
                } else {
                    i17 = i66;
                }
                int i70 = i17 + 1;
                int iCharAt11 = strZzd.charAt(i17);
                if (iCharAt11 >= c) {
                    int i71 = iCharAt11 & 8191;
                    int i72 = i70;
                    int i73 = 13;
                    while (true) {
                        i28 = i72 + 1;
                        cCharAt11 = strZzd.charAt(i72);
                        zzmcVar = zzmcVar2;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i71 |= (cCharAt11 & 8191) << i73;
                        i73 += 13;
                        i72 = i28;
                        zzmcVar2 = zzmcVar;
                    }
                    iCharAt11 = i71 | (cCharAt11 << i73);
                    i18 = i28;
                } else {
                    zzmcVar = zzmcVar2;
                    i18 = i70;
                }
                int i74 = iCharAt11 & 255;
                int i75 = length;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i65] = i64;
                    i65++;
                }
                int i76 = iCharAt10;
                if (i74 >= 51) {
                    i21 = i18 + 1;
                    int iCharAt12 = strZzd.charAt(i18);
                    char c2 = 55296;
                    if (iCharAt12 >= 55296) {
                        int i77 = iCharAt12 & 8191;
                        int i78 = 13;
                        while (true) {
                            i27 = i21 + 1;
                            cCharAt10 = strZzd.charAt(i21);
                            if (cCharAt10 < c2) {
                                break;
                            }
                            i77 |= (cCharAt10 & 8191) << i78;
                            i78 += 13;
                            i21 = i27;
                            c2 = 55296;
                        }
                        iCharAt12 = i77 | (cCharAt10 << i78);
                        i21 = i27;
                    }
                    int i79 = i74 - 51;
                    int i80 = iCharAt12;
                    if (i79 != 9 && i79 != 17) {
                        if (i79 == 12 && (zzmcVar.zzb().equals(zzmb.PROTO2) || (iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0)) {
                            i24 = i6 + 1;
                            objArr[((i64 / 3) << 1) + 1] = objArrZze[i6];
                        }
                        i25 = i80 << 1;
                        obj = objArrZze[i25];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZze[i25] = fieldZza2;
                        }
                        i19 = i7;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i26 = i25 + 1;
                        obj2 = objArrZze[i26];
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZze[i26] = fieldZza3;
                        }
                        iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza3);
                        strZzd = strZzd;
                        i20 = 0;
                    } else {
                        i24 = i6 + 1;
                        objArr[((i64 / 3) << 1) + 1] = objArrZze[i6];
                    }
                    i6 = i24;
                    i25 = i80 << 1;
                    obj = objArrZze[i25];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i25] = fieldZza2;
                    }
                    i19 = i7;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i26 = i25 + 1;
                    obj2 = objArrZze[i26];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i26] = fieldZza3;
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza3);
                    strZzd = strZzd;
                    i20 = 0;
                } else {
                    i19 = i7;
                    int i81 = i6 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZze[i6]);
                    if (i74 == 9 || i74 == 17) {
                        objArr[((i64 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i74 == 27 || i74 == 49) {
                            i23 = i6 + 2;
                            objArr[((i64 / 3) << 1) + 1] = objArrZze[i81];
                        } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                            if (zzmcVar.zzb() == zzmb.PROTO2 || (iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                                i23 = i6 + 2;
                                objArr[((i64 / 3) << 1) + 1] = objArrZze[i81];
                            }
                        } else if (i74 == 50) {
                            int i82 = i62 + 1;
                            iArr[i62] = i64;
                            int i83 = (i64 / 3) << 1;
                            int i84 = i6 + 2;
                            objArr[i83] = objArrZze[i81];
                            if ((iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                                i81 = i6 + 3;
                                objArr[i83 + 1] = objArrZze[i84];
                                i62 = i82;
                            } else {
                                i62 = i82;
                                i81 = i84;
                            }
                        }
                        i81 = i23;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) == 0 || i74 > 17) {
                        iObjectFieldOffset = 1048575;
                        i20 = 0;
                    } else {
                        int i85 = i18 + 1;
                        int iCharAt13 = strZzd.charAt(i18);
                        if (iCharAt13 >= 55296) {
                            int i86 = iCharAt13 & 8191;
                            int i87 = 13;
                            while (true) {
                                i22 = i85 + 1;
                                cCharAt9 = strZzd.charAt(i85);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i86 |= (cCharAt9 & 8191) << i87;
                                i87 += 13;
                                i85 = i22;
                            }
                            iCharAt13 = i86 | (cCharAt9 << i87);
                            i85 = i22;
                        }
                        int i88 = (iCharAt13 / 32) + (i19 << 1);
                        Object obj3 = objArrZze[i88];
                        if (obj3 instanceof Field) {
                            fieldZza = (Field) obj3;
                        } else {
                            fieldZza = zza(cls2, (String) obj3);
                            objArrZze[i88] = fieldZza;
                        }
                        i20 = iCharAt13 % 32;
                        int i89 = i85;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza);
                        i18 = i89;
                    }
                    if (i74 >= 18 && i74 <= 49) {
                        iArr[i63] = iObjectFieldOffset4;
                        i63++;
                    }
                    i6 = i81;
                    i21 = i18;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset3 = iObjectFieldOffset;
                }
                int i90 = i64 + 1;
                iArr3[i64] = i76;
                int i91 = i64 + 2;
                iArr3[i90] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | iObjectFieldOffset2;
                i64 += 3;
                iArr3[i91] = (i20 << 20) | iObjectFieldOffset3;
                i32 = i21;
                strZzd = strZzd;
                length = i75;
                zzmcVar2 = zzmcVar;
                i7 = i19;
                iArr3 = iArr3;
                c = 55296;
            }
            return new zzlq<>(iArr3, objArr, i3, i5, zzmcVar2.zza(), false, iArr, i8, i61, zzluVar, zzkwVar, zzmuVar, zzjvVar, zzljVar);
        }
        throw new NoSuchMethodError();
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzmz.zze(t, j)).floatValue();
    }

    private final int zzb(int i2) {
        return this.zzc[i2 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t, T t2, int i2) {
        int i3 = this.zzc[i2];
        if (zzc(t2, i3, i2)) {
            long jZzc = zzc(i2) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object != null) {
                zzme zzmeVarZze = zze(i2);
                if (!zzc(t, i3, i2)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t, jZzc, object);
                    } else {
                        Object objZza = zzmeVarZze.zza();
                        zzmeVarZze.zza(objZza, object);
                        unsafe.putObject(t, jZzc, objZza);
                    }
                    zzb(t, i3, i2);
                    return;
                }
                Object object2 = unsafe.getObject(t, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzmeVarZze.zza();
                    zzmeVarZze.zza(objZza2, object2);
                    unsafe.putObject(t, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzmeVarZze.zza(object2, object);
                return;
            }
            j2b.h(jl5.f(this.zzc[i2], "Source subfield ", " is present but null: ", String.valueOf(t2)));
        }
    }

    private final void zzb(T t, int i2) {
        int iZzb = zzb(i2);
        long j = 1048575 & iZzb;
        if (j == 1048575) {
            return;
        }
        zzmz.zza((Object) t, j, (1 << (iZzb >>> 20)) | zzmz.zzc(t, j));
    }

    private final void zzb(T t, int i2, int i3) {
        zzmz.zza((Object) t, zzb(i3) & 1048575, i2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final boolean zzb(T t, T t2) {
        int length = this.zzc.length;
        int i2 = 0;
        while (true) {
            boolean zZza = true;
            if (i2 < length) {
                int iZzc = zzc(i2);
                long j = iZzc & 1048575;
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i2) || Double.doubleToLongBits(zzmz.zza(t, j)) != Double.doubleToLongBits(zzmz.zza(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i2) || Float.floatToIntBits(zzmz.zzb(t, j)) != Float.floatToIntBits(zzmz.zzb(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i2) || zzmz.zzd(t, j) != zzmz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i2) || zzmz.zzd(t, j) != zzmz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i2) || zzmz.zzc(t, j) != zzmz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i2) || zzmz.zzd(t, j) != zzmz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i2) || zzmz.zzc(t, j) != zzmz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i2) || zzmz.zzh(t, j) != zzmz.zzh(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i2) || !zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i2) || !zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i2) || !zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i2) || zzmz.zzc(t, j) != zzmz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i2) || zzmz.zzc(t, j) != zzmz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i2) || zzmz.zzc(t, j) != zzmz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i2) || zzmz.zzd(t, j) != zzmz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i2) || zzmz.zzc(t, j) != zzmz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i2) || zzmz.zzd(t, j) != zzmz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i2) || !zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zZza = zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j));
                        break;
                    case 50:
                        zZza = zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long jZzb = zzb(i2) & 1048575;
                        if (zzmz.zzc(t, jZzb) != zzmz.zzc(t2, jZzb) || !zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                }
                if (!zZza) {
                    return false;
                }
                i2 += 3;
            } else {
                if (!this.zzp.zzd(t).equals(this.zzp.zzd(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(t).equals(this.zzq.zza(t2));
                }
                return true;
            }
        }
    }

    private final <UT, UB> UB zza(Object obj, int i2, UB ub, zzmu<UT, UB> zzmuVar, Object obj2) {
        zzkl zzklVarZzd;
        int i3 = this.zzc[i2];
        Object objZze = zzmz.zze(obj, zzc(i2) & 1048575);
        return (objZze == null || (zzklVarZzd = zzd(i2)) == null) ? ub : (UB) zza(i2, i3, this.zzr.zze(objZze), zzklVarZzd, ub, zzmuVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i2, int i3, Map<K, V> map, zzkl zzklVar, UB ub, zzmu<UT, UB> zzmuVar, Object obj) {
        zzlh<?, ?> zzlhVarZza = this.zzr.zza(zzf(i2));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzklVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmuVar.zzc(obj);
                }
                zzjd zzjdVarZzc = zziy.zzc(zzle.zza(zzlhVarZza, next.getKey(), next.getValue()));
                try {
                    zzle.zza(zzjdVarZzc.zzb(), zzlhVarZza, next.getKey(), next.getValue());
                    zzmuVar.zza(ub, i3, zzjdVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    kd4.k(e);
                    return null;
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i2) {
        zzme zzmeVarZze = zze(i2);
        long jZzc = zzc(i2) & 1048575;
        if (!zzc((Object) t, i2)) {
            return zzmeVarZze.zza();
        }
        Object object = zzb.getObject(t, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzmeVarZze.zza();
        if (object != null) {
            zzmeVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i2, int i3) {
        zzme zzmeVarZze = zze(i3);
        if (!zzc(t, i2, i3)) {
            return zzmeVarZze.zza();
        }
        Object object = zzb.getObject(t, zzc(i3) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzmeVarZze.zza();
        if (object != null) {
            zzmeVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            m53.k(dv9.o("Field ", str, " for ", cls.getName(), " not found. Known fields are "), Arrays.toString(declaredFields));
            return null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzc = zzc(i2);
            long j = 1048575 & iZzc;
            int i3 = this.zzc[i2];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza(t, j, zzmz.zza(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 1:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzb(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 2:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 3:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 4:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 5:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 6:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 7:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zzc(t, j, zzmz.zzh(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 8:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza(t, j, zzmz.zze(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 9:
                    zza(t, t2, i2);
                    break;
                case 10:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza(t, j, zzmz.zze(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 11:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 12:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 13:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 14:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 15:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 16:
                    if (zzc((Object) t2, i2)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((Object) t, i2);
                    }
                    break;
                case 17:
                    zza(t, t2, i2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzo.zza(t, t2, j);
                    break;
                case 50:
                    zzmg.zza(this.zzr, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzc(t2, i3, i2)) {
                        zzmz.zza(t, j, zzmz.zze(t2, j));
                        zzb(t, i3, i2);
                    }
                    break;
                case 60:
                    zzb(t, t2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc(t2, i3, i2)) {
                        zzmz.zza(t, j, zzmz.zze(t2, j));
                        zzb(t, i3, i2);
                    }
                    break;
                case 68:
                    zzb(t, t2, i2);
                    break;
            }
        }
        zzmg.zza(this.zzp, t, t2);
        if (this.zzh) {
            zzmg.zza(this.zzq, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x076a A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:23:0x0056, B:188:0x0765, B:190:0x076a, B:191:0x076f, B:82:0x0133, B:83:0x0145, B:84:0x015d, B:85:0x0175, B:86:0x018d, B:87:0x01a5, B:89:0x01b5, B:92:0x01bc, B:93:0x01c2, B:94:0x01d0, B:95:0x01e8, B:96:0x01fc, B:97:0x0214, B:98:0x0222, B:99:0x023a, B:100:0x0252, B:101:0x026a, B:102:0x0282, B:103:0x029a, B:104:0x02b2, B:105:0x02ca, B:106:0x02e2, B:109:0x02fa, B:113:0x0317, B:110:0x0302, B:112:0x0308, B:114:0x0328, B:115:0x0340, B:116:0x0354, B:117:0x0368, B:118:0x037c, B:119:0x0390, B:128:0x03c3, B:129:0x03d1, B:130:0x03e5, B:131:0x03f9, B:132:0x040d, B:133:0x0421, B:134:0x0435, B:135:0x0449, B:136:0x045d, B:137:0x0471, B:138:0x0485, B:139:0x0499, B:140:0x04ad, B:141:0x04c1, B:146:0x04e8, B:147:0x04f6, B:148:0x050a, B:149:0x0522, B:153:0x0533, B:154:0x053c, B:155:0x0548, B:156:0x055c, B:157:0x0570, B:158:0x0584, B:159:0x0598, B:160:0x05ac, B:161:0x05c0, B:162:0x05d4, B:163:0x05e8, B:164:0x0600, B:165:0x0615, B:166:0x0629, B:167:0x063d, B:168:0x0651, B:170:0x0660, B:173:0x0667, B:174:0x066d, B:175:0x0677, B:176:0x068b, B:177:0x069f, B:178:0x06b7, B:179:0x06c5, B:180:0x06d9, B:181:0x06ed, B:182:0x0701, B:183:0x0715, B:184:0x0729, B:185:0x073d, B:186:0x0751), top: B:213:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x077d A[LOOP:4: B:194:0x0779->B:196:0x077d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x0790  */
    /* JADX WARN: Code duplicated, block: B:201:0x0794  */
    /* JADX WARN: Code duplicated, block: B:207:0x07a2 A[LOOP:1: B:205:0x079e->B:207:0x07a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:237:0x0776 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.google.android.gms.internal.measurement.zzmf] */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, zzmf zzmfVar, zzjt zzjtVar) throws Throwable {
        T t2;
        int i2;
        Object objZza;
        T t3;
        zzjv<?> zzjvVar;
        zzjt zzjtVar2;
        zzmu zzmuVar;
        T t4;
        zzlq<T> zzlqVar;
        Object objZza2;
        T t5;
        zzmu zzmuVar2;
        zzmu zzmuVar3;
        int i3;
        Object objZza3;
        T t6;
        zzlq<T> zzlqVar2 = this;
        zzjt zzjtVar3 = zzjtVar;
        zzjtVar3.getClass();
        zzf(t);
        zzmu zzmuVar4 = zzlqVar2.zzp;
        zzjv<?> zzjvVar2 = zzlqVar2.zzq;
        Object objZza4 = null;
        zzjw zzjwVarZzb = null;
        while (true) {
            try {
                int iZzc = zzmfVar.zzc();
                int iZza = zzlqVar2.zza(iZzc);
                if (iZza < 0) {
                    if (iZzc == Integer.MAX_VALUE) {
                        int i4 = zzlqVar2.zzl;
                        Object objZza5 = objZza4;
                        while (i4 < zzlqVar2.zzm) {
                            objZza5 = zzlqVar2.zza(t, zzlqVar2.zzk[i4], objZza5, (zzmu<UT, Object>) zzmuVar4, t);
                            i4++;
                            zzlqVar2 = zzlqVar2;
                        }
                        if (objZza5 != null) {
                            zzmuVar4.zzb(t, objZza5);
                            return;
                        }
                        return;
                    }
                    zzlqVar = zzlqVar2;
                    t5 = t;
                    try {
                        Object objZza6 = !zzlqVar.zzh ? null : zzjvVar2.zza(zzjtVar3, zzlqVar.zzg, iZzc);
                        if (objZza6 != null) {
                            if (zzjwVarZzb == null) {
                                try {
                                    zzjwVarZzb = zzjvVar2.zzb(t5);
                                } catch (Throwable th) {
                                    th = th;
                                    t2 = t5;
                                }
                            }
                            zzjw zzjwVar = zzjwVarZzb;
                            zzmu zzmuVar5 = zzmuVar4;
                            try {
                                objZza4 = zzjvVar2.zza(t5, zzmfVar, objZza6, zzjtVar3, zzjwVar, objZza4, zzmuVar5);
                                zzjwVarZzb = zzjwVar;
                                zzmuVar4 = zzmuVar5;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                            } catch (Throwable th2) {
                                th = th2;
                                t2 = t5;
                                zzmuVar4 = zzmuVar5;
                            }
                        } else {
                            zzjvVar = zzjvVar2;
                            t2 = t5;
                            zzjtVar2 = zzjtVar3;
                            try {
                                zzmuVar4.zza((zzmf) zzmfVar);
                                if (objZza4 == null) {
                                    try {
                                        objZza4 = zzmuVar4.zzc(t2);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                if (!zzmuVar4.zza(objZza4, (zzmf) zzmfVar, 0)) {
                                    int i5 = zzlqVar.zzl;
                                    Object objZza7 = objZza4;
                                    while (i5 < zzlqVar.zzm) {
                                        zzlq<T> zzlqVar3 = zzlqVar;
                                        objZza7 = zzlqVar3.zza(t2, zzlqVar.zzk[i5], objZza7, (zzmu<UT, Object>) zzmuVar4, t);
                                        i5++;
                                        zzmuVar4 = zzmuVar4;
                                        zzlqVar = zzlqVar3;
                                    }
                                    zzmu zzmuVar6 = zzmuVar4;
                                    if (objZza7 != null) {
                                        zzmuVar6.zzb(t2, objZza7);
                                        return;
                                    }
                                    return;
                                }
                                zzlqVar2 = zzlqVar;
                                zzmuVar4 = zzmuVar4;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                            } catch (Throwable th4) {
                                th = th4;
                                zzlqVar2 = zzlqVar;
                                zzmuVar = zzmuVar4;
                                zzmuVar4 = zzmuVar;
                                i2 = zzlqVar2.zzl;
                                objZza = objZza4;
                                while (i2 < zzlqVar2.zzm) {
                                    objZza = zzlqVar2.zza(t2, zzlqVar2.zzk[i2], objZza, (zzmu<UT, Object>) zzmuVar4, t);
                                    i2++;
                                    zzlqVar2 = this;
                                }
                                t3 = t2;
                                if (objZza != null) {
                                    zzmuVar4.zzb(t3, objZza);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        zzmu zzmuVar7 = zzmuVar4;
                        t4 = t5;
                        zzlqVar2 = zzlqVar;
                        zzmuVar = zzmuVar7;
                        t2 = t4;
                        zzmuVar4 = zzmuVar;
                        i2 = zzlqVar2.zzl;
                        objZza = objZza4;
                        while (i2 < zzlqVar2.zzm) {
                            objZza = zzlqVar2.zza(t2, zzlqVar2.zzk[i2], objZza, (zzmu<UT, Object>) zzmuVar4, t);
                            i2++;
                            zzlqVar2 = this;
                        }
                        t3 = t2;
                        if (objZza != null) {
                            zzmuVar4.zzb(t3, objZza);
                        }
                        throw th;
                    }
                    zzlqVar2 = zzlqVar;
                } else {
                    zzjvVar = zzjvVar2;
                    zzjtVar2 = zzjtVar3;
                    zzmuVar = zzmuVar4;
                    t4 = t;
                    try {
                        int iZzc2 = zzlqVar2.zzc(iZza);
                        switch ((267386880 & iZzc2) >>> 20) {
                            case 0:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, zzmfVar.zza());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 1:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzb());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 2:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzl());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 3:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzo());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 4:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzg());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 5:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzk());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 6:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzf());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 7:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zzc(t4, iZzc2 & 1048575, zzmfVar.zzs());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 8:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzlqVar.zza((Object) t4, iZzc2, (zzmf) zzmfVar);
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 9:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzlm zzlmVar = (zzlm) zzlqVar.zza((Object) t4, iZza);
                                zzmfVar.zzb(zzlmVar, zzlqVar.zze(iZza), zzjtVar2);
                                zzlqVar.zza(t4, iZza, zzlmVar);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 10:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, zzmfVar.zzp());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 11:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzj());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 12:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                int iZze = zzmfVar.zze();
                                zzkl zzklVarZzd = zzlqVar.zzd(iZza);
                                if (zzklVarZzd != null && !zzklVarZzd.zza(iZze)) {
                                    objZza4 = zzmg.zza(t4, iZzc, iZze, objZza4, zzmuVar4);
                                    zzjwVarZzb = zzjwVarZzb;
                                } else {
                                    zzmz.zza((Object) t4, iZzc2 & 1048575, iZze);
                                    zzlqVar.zzb((Object) t4, iZza);
                                    zzjwVarZzb = zzjwVarZzb;
                                }
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 13:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzh());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 14:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzm());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 15:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzi());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 16:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza((Object) t4, iZzc2 & 1048575, zzmfVar.zzn());
                                zzlqVar.zzb((Object) t4, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 17:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzlm zzlmVar2 = (zzlm) zzlqVar.zza((Object) t4, iZza);
                                zzmfVar.zza(zzlmVar2, zzlqVar.zze(iZza), zzjtVar2);
                                zzlqVar.zza(t4, iZza, zzlmVar2);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 18:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzc(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 19:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzg(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 20:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzi(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 21:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzq(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 22:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzh(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 23:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzf(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 24:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zze(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 25:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zza(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 26:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                boolean zZzg = zzg(iZzc2);
                                zzkw zzkwVar = zzlqVar.zzo;
                                if (zZzg) {
                                    zzmfVar.zzo(zzkwVar.zza(t4, iZzc2 & 1048575));
                                    zzjwVarZzb = zzjwVarZzb;
                                } else {
                                    zzmfVar.zzn(zzkwVar.zza(t4, iZzc2 & 1048575));
                                    zzjwVarZzb = zzjwVarZzb;
                                }
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 27:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzb(zzlqVar.zzo.zza(t4, iZzc2 & 1048575), zzlqVar.zze(iZza), zzjtVar2);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 28:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzb(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 29:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzp(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 30:
                                zzlqVar = zzlqVar2;
                                List listZza = zzlqVar.zzo.zza(t4, iZzc2 & 1048575);
                                zzmfVar.zzd(listZza);
                                objZza2 = zzmg.zza(t4, iZzc, listZza, zzlqVar.zzd(iZza), objZza4, zzmuVar);
                                zzmuVar4 = zzmuVar;
                                objZza4 = objZza2;
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 31:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzj(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 32:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzk(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 33:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzl(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 34:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzm(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 35:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzc(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 36:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzg(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 37:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzi(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 38:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzq(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 39:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzh(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 40:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzf(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 41:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zze(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 42:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zza(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 43:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzp(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 44:
                                zzlqVar = zzlqVar2;
                                t5 = t4;
                                List listZza2 = zzlqVar.zzo.zza(t5, iZzc2 & 1048575);
                                zzmfVar.zzd(listZza2);
                                zzkl zzklVarZzd2 = zzlqVar.zzd(iZza);
                                Object obj = objZza4;
                                try {
                                    objZza2 = zzmg.zza(t5, iZzc, listZza2, zzklVarZzd2, obj, zzmuVar);
                                    zzmuVar4 = zzmuVar;
                                    objZza4 = objZza2;
                                    zzjwVarZzb = zzjwVarZzb;
                                } catch (zzko unused) {
                                    zzmuVar3 = zzmuVar;
                                    objZza4 = obj;
                                    zzmuVar4 = zzmuVar3;
                                    zzmuVar4.zza((zzmf) zzmfVar);
                                    if (objZza4 == null) {
                                        objZza4 = zzmuVar4.zzc(t5);
                                    }
                                    if (!zzmuVar4.zza(objZza4, (zzmf) zzmfVar, 0)) {
                                        i3 = zzlqVar.zzl;
                                        objZza3 = objZza4;
                                        while (i3 < zzlqVar.zzm) {
                                            T t7 = t5;
                                            objZza3 = zzlqVar.zza(t7, zzlqVar.zzk[i3], objZza3, (zzmu<UT, Object>) zzmuVar4, t);
                                            i3++;
                                            t5 = t7;
                                        }
                                        t6 = t5;
                                        if (objZza3 != null) {
                                            zzmuVar4.zzb(t6, objZza3);
                                            return;
                                        }
                                        return;
                                    }
                                    zzjwVarZzb = zzjwVarZzb;
                                } catch (Throwable th6) {
                                    th = th6;
                                    zzmuVar2 = zzmuVar;
                                    objZza4 = obj;
                                    zzmuVar4 = zzmuVar2;
                                    t2 = t5;
                                    zzlqVar2 = zzlqVar;
                                    i2 = zzlqVar2.zzl;
                                    objZza = objZza4;
                                    while (i2 < zzlqVar2.zzm) {
                                        objZza = zzlqVar2.zza(t2, zzlqVar2.zzk[i2], objZza, (zzmu<UT, Object>) zzmuVar4, t);
                                        i2++;
                                        zzlqVar2 = this;
                                    }
                                    t3 = t2;
                                    if (objZza != null) {
                                        zzmuVar4.zzb(t3, objZza);
                                    }
                                    throw th;
                                }
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 45:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzj(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 46:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzk(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 47:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzl(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 48:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zzm(zzlqVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 49:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmfVar.zza(zzlqVar.zzo.zza(t4, iZzc2 & 1048575), zzlqVar.zze(iZza), zzjtVar2);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 50:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                Object objZzf = zzlqVar.zzf(iZza);
                                long jZzc = zzlqVar.zzc(iZza) & 1048575;
                                Object objZze = zzmz.zze(t4, jZzc);
                                zzlj zzljVar = zzlqVar.zzr;
                                if (objZze == null) {
                                    objZze = zzljVar.zzb(objZzf);
                                    zzmz.zza(t4, jZzc, objZze);
                                } else if (zzljVar.zzf(objZze)) {
                                    Object objZzb = zzlqVar.zzr.zzb(objZzf);
                                    zzlqVar.zzr.zza(objZzb, objZze);
                                    zzmz.zza(t4, jZzc, objZzb);
                                    objZze = objZzb;
                                }
                                zzmfVar.zza(zzlqVar.zzr.zze(objZze), zzlqVar.zzr.zza(objZzf), zzjtVar2);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 51:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Double.valueOf(zzmfVar.zza()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 52:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Float.valueOf(zzmfVar.zzb()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 53:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Long.valueOf(zzmfVar.zzl()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 54:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Long.valueOf(zzmfVar.zzo()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 55:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Integer.valueOf(zzmfVar.zzg()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 56:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Long.valueOf(zzmfVar.zzk()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 57:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Integer.valueOf(zzmfVar.zzf()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 58:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Boolean.valueOf(zzmfVar.zzs()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 59:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzlqVar.zza((Object) t4, iZzc2, (zzmf) zzmfVar);
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 60:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzlm zzlmVar3 = (zzlm) zzlqVar.zza(t4, iZzc, iZza);
                                zzmfVar.zzb(zzlmVar3, zzlqVar.zze(iZza), zzjtVar2);
                                zzlqVar.zza(t4, iZzc, iZza, zzlmVar3);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 61:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, zzmfVar.zzp());
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 62:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Integer.valueOf(zzmfVar.zzj()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 63:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                int iZze2 = zzmfVar.zze();
                                zzkl zzklVarZzd3 = zzlqVar.zzd(iZza);
                                if (zzklVarZzd3 != null && !zzklVarZzd3.zza(iZze2)) {
                                    objZza4 = zzmg.zza(t4, iZzc, iZze2, objZza4, zzmuVar4);
                                    zzjwVarZzb = zzjwVarZzb;
                                } else {
                                    zzmz.zza(t4, iZzc2 & 1048575, Integer.valueOf(iZze2));
                                    zzlqVar.zzb(t4, iZzc, iZza);
                                    zzjwVarZzb = zzjwVarZzb;
                                }
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 64:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Integer.valueOf(zzmfVar.zzh()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 65:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Long.valueOf(zzmfVar.zzm()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 66:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Integer.valueOf(zzmfVar.zzi()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 67:
                                zzlqVar = zzlqVar2;
                                zzmuVar4 = zzmuVar;
                                zzmz.zza(t4, iZzc2 & 1048575, Long.valueOf(zzmfVar.zzn()));
                                zzlqVar.zzb(t4, iZzc, iZza);
                                zzjwVarZzb = zzjwVarZzb;
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            case 68:
                                zzlqVar = zzlqVar2;
                                t5 = t4;
                                zzmuVar4 = zzmuVar;
                                try {
                                    zzlm zzlmVar4 = (zzlm) zzlqVar.zza(t5, iZzc, iZza);
                                    zzmfVar.zza(zzlmVar4, zzlqVar.zze(iZza), zzjtVar2);
                                    zzlqVar.zza(t5, iZzc, iZza, zzlmVar4);
                                    zzjwVarZzb = zzjwVarZzb;
                                } catch (zzko unused2) {
                                    zzmuVar4.zza((zzmf) zzmfVar);
                                    if (objZza4 == null) {
                                        objZza4 = zzmuVar4.zzc(t5);
                                    }
                                    if (!zzmuVar4.zza(objZza4, (zzmf) zzmfVar, 0)) {
                                        i3 = zzlqVar.zzl;
                                        objZza3 = objZza4;
                                        while (i3 < zzlqVar.zzm) {
                                            T t8 = t5;
                                            objZza3 = zzlqVar.zza(t8, zzlqVar.zzk[i3], objZza3, (zzmu<UT, Object>) zzmuVar4, t);
                                            i3++;
                                            t5 = t8;
                                        }
                                        t6 = t5;
                                        if (objZza3 != null) {
                                            zzmuVar4.zzb(t6, objZza3);
                                            return;
                                        }
                                        return;
                                    }
                                    zzjwVarZzb = zzjwVarZzb;
                                }
                                zzlqVar2 = zzlqVar;
                                zzjtVar3 = zzjtVar2;
                                zzjvVar2 = zzjvVar;
                                zzjwVarZzb = zzjwVarZzb;
                                break;
                            default:
                                if (objZza4 == null) {
                                    try {
                                        objZza4 = zzmuVar.zzc(t4);
                                    } catch (zzko unused3) {
                                        zzmuVar3 = zzmuVar;
                                        zzlqVar = zzlqVar2;
                                        t5 = t4;
                                        zzmuVar4 = zzmuVar3;
                                        zzmuVar4.zza((zzmf) zzmfVar);
                                        if (objZza4 == null) {
                                            objZza4 = zzmuVar4.zzc(t5);
                                        }
                                        if (!zzmuVar4.zza(objZza4, (zzmf) zzmfVar, 0)) {
                                            i3 = zzlqVar.zzl;
                                            objZza3 = objZza4;
                                            while (i3 < zzlqVar.zzm) {
                                                T t9 = t5;
                                                objZza3 = zzlqVar.zza(t9, zzlqVar.zzk[i3], objZza3, (zzmu<UT, Object>) zzmuVar4, t);
                                                i3++;
                                                t5 = t9;
                                            }
                                            t6 = t5;
                                            if (objZza3 != null) {
                                                zzmuVar4.zzb(t6, objZza3);
                                                return;
                                            }
                                            return;
                                        }
                                        zzjwVarZzb = zzjwVarZzb;
                                    }
                                }
                                try {
                                    if (!zzmuVar.zza(objZza4, (zzmf) zzmfVar, 0)) {
                                        int i6 = zzlqVar2.zzl;
                                        Object objZza8 = objZza4;
                                        while (i6 < zzlqVar2.zzm) {
                                            T t10 = t4;
                                            zzmu zzmuVar8 = zzmuVar;
                                            objZza8 = zzlqVar2.zza(t10, zzlqVar2.zzk[i6], objZza8, (zzmu<UT, Object>) zzmuVar8, t);
                                            i6++;
                                            t4 = t10;
                                            zzlqVar2 = zzlqVar2;
                                            zzmuVar = zzmuVar8;
                                        }
                                        T t11 = t4;
                                        zzmu zzmuVar9 = zzmuVar;
                                        if (objZza8 != null) {
                                            zzmuVar9.zzb(t11, objZza8);
                                            return;
                                        }
                                        return;
                                    }
                                    zzlqVar = zzlqVar2;
                                    zzmuVar4 = zzmuVar;
                                    zzjwVarZzb = zzjwVarZzb;
                                    zzlqVar2 = zzlqVar;
                                    zzjtVar3 = zzjtVar2;
                                    zzjvVar2 = zzjvVar;
                                    zzjwVarZzb = zzjwVarZzb;
                                } catch (Throwable th7) {
                                    th = th7;
                                    zzmuVar2 = zzmuVar;
                                    zzlqVar = zzlqVar2;
                                    t5 = t4;
                                    zzmuVar4 = zzmuVar2;
                                    t2 = t5;
                                    zzlqVar2 = zzlqVar;
                                    i2 = zzlqVar2.zzl;
                                    objZza = objZza4;
                                    while (i2 < zzlqVar2.zzm) {
                                        objZza = zzlqVar2.zza(t2, zzlqVar2.zzk[i2], objZza, (zzmu<UT, Object>) zzmuVar4, t);
                                        i2++;
                                        zzlqVar2 = this;
                                    }
                                    t3 = t2;
                                    if (objZza != null) {
                                        zzmuVar4.zzb(t3, objZza);
                                    }
                                    throw th;
                                }
                                break;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        t2 = t4;
                        zzmuVar4 = zzmuVar;
                        i2 = zzlqVar2.zzl;
                        objZza = objZza4;
                        while (i2 < zzlqVar2.zzm) {
                            objZza = zzlqVar2.zza(t2, zzlqVar2.zzk[i2], objZza, (zzmu<UT, Object>) zzmuVar4, t);
                            i2++;
                            zzlqVar2 = this;
                        }
                        t3 = t2;
                        if (objZza != null) {
                            zzmuVar4.zzb(t3, objZza);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                t2 = t;
            }
            i2 = zzlqVar2.zzl;
            objZza = objZza4;
            while (i2 < zzlqVar2.zzm) {
                objZza = zzlqVar2.zza(t2, zzlqVar2.zzk[i2], objZza, (zzmu<UT, Object>) zzmuVar4, t);
                i2++;
                zzlqVar2 = this;
            }
            t3 = t2;
            if (objZza != null) {
                zzmuVar4.zzb(t3, objZza);
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, byte[] bArr, int i2, int i3, zzit zzitVar) throws IOException {
        zza(t, bArr, i2, i3, 0, zzitVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i2) {
        if (zzc((Object) t2, i2)) {
            long jZzc = zzc(i2) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object != null) {
                zzme zzmeVarZze = zze(i2);
                if (!zzc((Object) t, i2)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t, jZzc, object);
                    } else {
                        Object objZza = zzmeVarZze.zza();
                        zzmeVarZze.zza(objZza, object);
                        unsafe.putObject(t, jZzc, objZza);
                    }
                    zzb((Object) t, i2);
                    return;
                }
                Object object2 = unsafe.getObject(t, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzmeVarZze.zza();
                    zzmeVarZze.zza(objZza2, object2);
                    unsafe.putObject(t, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzmeVarZze.zza(object2, object);
                return;
            }
            j2b.h(jl5.f(this.zzc[i2], "Source subfield ", " is present but null: ", String.valueOf(t2)));
        }
    }

    private final void zza(Object obj, int i2, zzmf zzmfVar) throws IOException {
        if (zzg(i2)) {
            zzmz.zza(obj, i2 & 1048575, zzmfVar.zzr());
        } else if (this.zzi) {
            zzmz.zza(obj, i2 & 1048575, zzmfVar.zzq());
        } else {
            zzmz.zza(obj, i2 & 1048575, zzmfVar.zzp());
        }
    }

    private final void zza(T t, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb((Object) t, i2);
    }

    private final void zza(T t, int i2, int i3, Object obj) {
        zzb.putObject(t, zzc(i3) & 1048575, obj);
        zzb(t, i2, i3);
    }

    private final <K, V> void zza(zznl zznlVar, int i2, Object obj, int i3) throws IOException {
        if (obj != null) {
            zznlVar.zza(i2, this.zzr.zza(zzf(i3)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i2, Object obj, zznl zznlVar) throws IOException {
        if (obj instanceof String) {
            zznlVar.zza(i2, (String) obj);
        } else {
            zznlVar.zza(i2, (zziy) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x054b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, zznl zznlVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i2;
        int i3;
        int i4;
        Iterator itZzc;
        Map.Entry<?, ?> entry2;
        zzlq<T> zzlqVar = this;
        int i5 = 267386880;
        boolean z = true;
        int i6 = 1048575;
        if (zznlVar.zza() == 2) {
            zza(zzlqVar.zzp, t, zznlVar);
            if (zzlqVar.zzh) {
                zzjw<T> zzjwVarZza = zzlqVar.zzq.zza(t);
                if (zzjwVarZza.zza.isEmpty()) {
                    itZzc = null;
                    entry2 = null;
                } else {
                    itZzc = zzjwVarZza.zzc();
                    entry2 = (Map.Entry) itZzc.next();
                }
            } else {
                itZzc = null;
                entry2 = null;
            }
            for (int length = zzlqVar.zzc.length - 3; length >= 0; length -= 3) {
                int iZzc = zzlqVar.zzc(length);
                int i7 = zzlqVar.zzc[length];
                while (entry2 != null && zzlqVar.zzq.zza(entry2) > i7) {
                    zzlqVar.zzq.zza(zznlVar, entry2);
                    entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
                }
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zza(i7, zzmz.zza(t, iZzc & 1048575));
                        }
                        break;
                    case 1:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zza(i7, zzmz.zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 2:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zzb(i7, zzmz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 3:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zze(i7, zzmz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 4:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zzc(i7, zzmz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 5:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zza(i7, zzmz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 6:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zzb(i7, zzmz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 7:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zza(i7, zzmz.zzh(t, iZzc & 1048575));
                        }
                        break;
                    case 8:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zza(i7, zzmz.zze(t, iZzc & 1048575), zznlVar);
                        }
                        break;
                    case 9:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zzb(i7, zzmz.zze(t, iZzc & 1048575), zzlqVar.zze(length));
                        }
                        break;
                    case 10:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zza(i7, (zziy) zzmz.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 11:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zzf(i7, zzmz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 12:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zza(i7, zzmz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 13:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zzd(i7, zzmz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 14:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zzc(i7, zzmz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 15:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zze(i7, zzmz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 16:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zzd(i7, zzmz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 17:
                        if (zzlqVar.zzc((Object) t, length)) {
                            zznlVar.zza(i7, zzmz.zze(t, iZzc & 1048575), zzlqVar.zze(length));
                        }
                        break;
                    case 18:
                        zzmg.zzb(zzlqVar.zzc[length], (List<Double>) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 19:
                        zzmg.zzf(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 20:
                        zzmg.zzh(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 21:
                        zzmg.zzn(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 22:
                        zzmg.zzg(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 23:
                        zzmg.zze(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 24:
                        zzmg.zzd(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 25:
                        zzmg.zza(zzlqVar.zzc[length], (List<Boolean>) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 26:
                        zzmg.zzb(zzlqVar.zzc[length], (List<String>) zzmz.zze(t, iZzc & 1048575), zznlVar);
                        break;
                    case 27:
                        zzmg.zzb(zzlqVar.zzc[length], (List<?>) zzmz.zze(t, iZzc & 1048575), zznlVar, (zzme<?>) zzlqVar.zze(length));
                        break;
                    case 28:
                        zzmg.zza(zzlqVar.zzc[length], (List<zziy>) zzmz.zze(t, iZzc & 1048575), zznlVar);
                        break;
                    case 29:
                        zzmg.zzm(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 30:
                        zzmg.zzc(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 31:
                        zzmg.zzi(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 32:
                        zzmg.zzj(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 33:
                        zzmg.zzk(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 34:
                        zzmg.zzl(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, false);
                        break;
                    case 35:
                        zzmg.zzb(zzlqVar.zzc[length], (List<Double>) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 36:
                        zzmg.zzf(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 37:
                        zzmg.zzh(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 38:
                        zzmg.zzn(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 39:
                        zzmg.zzg(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 40:
                        zzmg.zze(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 41:
                        zzmg.zzd(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 42:
                        zzmg.zza(zzlqVar.zzc[length], (List<Boolean>) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 43:
                        zzmg.zzm(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 44:
                        zzmg.zzc(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 45:
                        zzmg.zzi(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 46:
                        zzmg.zzj(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 47:
                        zzmg.zzk(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 48:
                        zzmg.zzl(zzlqVar.zzc[length], (List) zzmz.zze(t, iZzc & 1048575), zznlVar, true);
                        break;
                    case 49:
                        zzmg.zza(zzlqVar.zzc[length], (List<?>) zzmz.zze(t, iZzc & 1048575), zznlVar, (zzme<?>) zzlqVar.zze(length));
                        break;
                    case 50:
                        zzlqVar.zza(zznlVar, i7, zzmz.zze(t, iZzc & 1048575), length);
                        break;
                    case 51:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zza(i7, zza(t, iZzc & 1048575));
                        }
                        break;
                    case 52:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zza(i7, zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 53:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zzb(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 54:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zze(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 55:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zzc(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 56:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zza(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 57:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zzb(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 58:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zza(i7, zze(t, iZzc & 1048575));
                        }
                        break;
                    case 59:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zza(i7, zzmz.zze(t, iZzc & 1048575), zznlVar);
                        }
                        break;
                    case 60:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zzb(i7, zzmz.zze(t, iZzc & 1048575), zzlqVar.zze(length));
                        }
                        break;
                    case 61:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zza(i7, (zziy) zzmz.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 62:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zzf(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 63:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zza(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 64:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zzd(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 65:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zzc(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 66:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zze(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 67:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zzd(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 68:
                        if (zzlqVar.zzc(t, i7, length)) {
                            zznlVar.zza(i7, zzmz.zze(t, iZzc & 1048575), zzlqVar.zze(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                zzlqVar.zzq.zza(zznlVar, entry2);
                entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
            }
            return;
        }
        if (zzlqVar.zzh) {
            zzjw<T> zzjwVarZza2 = zzlqVar.zzq.zza(t);
            if (zzjwVarZza2.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzd = zzjwVarZza2.zzd();
                entry = (Map.Entry) itZzd.next();
                it = itZzd;
            }
        } else {
            entry = null;
            it = null;
        }
        int length2 = zzlqVar.zzc.length;
        Unsafe unsafe = zzb;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (i8 < length2) {
            int iZzc2 = zzlqVar.zzc(i8);
            int i11 = i5;
            int[] iArr = zzlqVar.zzc;
            int i12 = iArr[i8];
            int i13 = (iZzc2 & i11) >>> 20;
            boolean z2 = z;
            if (i13 <= 17) {
                int i14 = iArr[i8 + 2];
                int i15 = i14 & i6;
                if (i15 != i10) {
                    i9 = i15 == i6 ? 0 : unsafe.getInt(t, i15);
                    i10 = i15;
                }
                i2 = i10;
                i3 = i9;
                i4 = (z2 ? 1 : 0) << (i14 >>> 20);
            } else {
                i2 = i10;
                i3 = i9;
                i4 = 0;
            }
            while (entry != null && zzlqVar.zzq.zza(entry) <= i12) {
                zzlqVar.zzq.zza(zznlVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            Iterator it2 = it;
            long j = iZzc2 & i6;
            switch (i13) {
                case 0:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zza(i12, zzmz.zza(t, j));
                    }
                    break;
                case 1:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zza(i12, zzmz.zzb(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 2:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zzb(i12, unsafe.getLong(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 3:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zze(i12, unsafe.getLong(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 4:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zzc(i12, unsafe.getInt(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 5:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zza(i12, unsafe.getLong(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 6:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zzb(i12, unsafe.getInt(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 7:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zza(i12, zzmz.zzh(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 8:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zza(i12, unsafe.getObject(t, j), zznlVar);
                    }
                    zzlqVar = this;
                    break;
                case 9:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zzb(i12, unsafe.getObject(t, j), zzlqVar.zze(i8));
                    }
                    break;
                case 10:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zza(i12, (zziy) unsafe.getObject(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 11:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zzf(i12, unsafe.getInt(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 12:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zza(i12, unsafe.getInt(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 13:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zzd(i12, unsafe.getInt(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 14:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zzc(i12, unsafe.getLong(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 15:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zze(i12, unsafe.getInt(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 16:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zzd(i12, unsafe.getLong(t, j));
                    }
                    zzlqVar = this;
                    break;
                case 17:
                    z = z2 ? 1 : 0;
                    if (zzlqVar.zza(t, i8, i2, i3, i4)) {
                        zznlVar.zza(i12, unsafe.getObject(t, j), zzlqVar.zze(i8));
                    }
                    break;
                case 18:
                    z = z2 ? 1 : 0;
                    zzmg.zzb(zzlqVar.zzc[i8], (List<Double>) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 19:
                    z = z2 ? 1 : 0;
                    zzmg.zzf(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 20:
                    z = z2 ? 1 : 0;
                    zzmg.zzh(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 21:
                    z = z2 ? 1 : 0;
                    zzmg.zzn(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 22:
                    z = z2 ? 1 : 0;
                    zzmg.zzg(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 23:
                    z = z2 ? 1 : 0;
                    zzmg.zze(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 24:
                    z = z2 ? 1 : 0;
                    zzmg.zzd(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 25:
                    z = z2 ? 1 : 0;
                    zzmg.zza(zzlqVar.zzc[i8], (List<Boolean>) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 26:
                    z = z2 ? 1 : 0;
                    zzmg.zzb(zzlqVar.zzc[i8], (List<String>) unsafe.getObject(t, j), zznlVar);
                    break;
                case 27:
                    z = z2 ? 1 : 0;
                    zzmg.zzb(zzlqVar.zzc[i8], (List<?>) unsafe.getObject(t, j), zznlVar, (zzme<?>) zzlqVar.zze(i8));
                    break;
                case 28:
                    z = z2 ? 1 : 0;
                    zzmg.zza(zzlqVar.zzc[i8], (List<zziy>) unsafe.getObject(t, j), zznlVar);
                    break;
                case 29:
                    z = z2 ? 1 : 0;
                    zzmg.zzm(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 30:
                    z = z2 ? 1 : 0;
                    zzmg.zzc(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 31:
                    z = z2 ? 1 : 0;
                    zzmg.zzi(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 32:
                    z = z2 ? 1 : 0;
                    zzmg.zzj(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 33:
                    z = z2 ? 1 : 0;
                    zzmg.zzk(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 34:
                    z = z2 ? 1 : 0;
                    zzmg.zzl(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, false);
                    break;
                case 35:
                    z = z2 ? 1 : 0;
                    zzmg.zzb(zzlqVar.zzc[i8], (List<Double>) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 36:
                    z = z2 ? 1 : 0;
                    zzmg.zzf(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 37:
                    z = z2 ? 1 : 0;
                    zzmg.zzh(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 38:
                    z = z2 ? 1 : 0;
                    zzmg.zzn(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 39:
                    z = z2 ? 1 : 0;
                    zzmg.zzg(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 40:
                    z = z2 ? 1 : 0;
                    zzmg.zze(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 41:
                    z = z2 ? 1 : 0;
                    zzmg.zzd(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 42:
                    z = z2 ? 1 : 0;
                    zzmg.zza(zzlqVar.zzc[i8], (List<Boolean>) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 43:
                    z = z2 ? 1 : 0;
                    zzmg.zzm(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 44:
                    z = z2 ? 1 : 0;
                    zzmg.zzc(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 45:
                    z = z2 ? 1 : 0;
                    zzmg.zzi(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 46:
                    z = z2 ? 1 : 0;
                    zzmg.zzj(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 47:
                    z = z2 ? 1 : 0;
                    zzmg.zzk(zzlqVar.zzc[i8], (List) unsafe.getObject(t, j), zznlVar, z);
                    break;
                case 48:
                    int i16 = zzlqVar.zzc[i8];
                    List list = (List) unsafe.getObject(t, j);
                    z = z2 ? 1 : 0;
                    zzmg.zzl(i16, list, zznlVar, z);
                    break;
                case 49:
                    zzmg.zza(zzlqVar.zzc[i8], (List<?>) unsafe.getObject(t, j), zznlVar, (zzme<?>) zzlqVar.zze(i8));
                    z = z2 ? 1 : 0;
                    break;
                case 50:
                    zzlqVar.zza(zznlVar, i12, unsafe.getObject(t, j), i8);
                    z = z2 ? 1 : 0;
                    break;
                case 51:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zza(i12, zza(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 52:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zza(i12, zzb(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 53:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zzb(i12, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 54:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zze(i12, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 55:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zzc(i12, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 56:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zza(i12, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 57:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zzb(i12, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 58:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zza(i12, zze(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 59:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zza(i12, unsafe.getObject(t, j), zznlVar);
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 60:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zzb(i12, unsafe.getObject(t, j), zzlqVar.zze(i8));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 61:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zza(i12, (zziy) unsafe.getObject(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 62:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zzf(i12, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 63:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zza(i12, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 64:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zzd(i12, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 65:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zzc(i12, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 66:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zze(i12, zzc(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 67:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zzd(i12, zzd(t, j));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 68:
                    if (zzlqVar.zzc(t, i12, i8)) {
                        zznlVar.zza(i12, unsafe.getObject(t, j), zzlqVar.zze(i8));
                    }
                    z = z2 ? 1 : 0;
                    break;
                default:
                    z = z2 ? 1 : 0;
                    break;
            }
            i8 += 3;
            i9 = i3;
            it = it2;
            i6 = 1048575;
            i10 = i2;
            entry = entry;
            i5 = i11;
        }
        Iterator it3 = it;
        while (entry != null) {
            zzlqVar.zzq.zza(zznlVar, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        zza(zzlqVar.zzp, t, zznlVar);
    }

    private static <UT, UB> void zza(zzmu<UT, UB> zzmuVar, T t, zznl zznlVar) throws IOException {
        zzmuVar.zzb(zzmuVar.zzd(t), zznlVar);
    }

    private final boolean zza(T t, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzc((Object) t, i2);
        }
        return (i4 & i5) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i2, zzme zzmeVar) {
        return zzmeVar.zze(zzmz.zze(obj, i2 & 1048575));
    }
}
