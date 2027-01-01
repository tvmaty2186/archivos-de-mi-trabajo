package com.google.android.gms.internal.ads;

import defpackage.m53;
import defpackage.my5;
import defpackage.yz0;
import defpackage.zg0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzigr {
    private static final zzigr zzd = new zzigr(true);
    final zzije zza = new zzije();
    boolean zzb;
    boolean zzc;

    private zzigr(boolean z) {
        zzb();
        zzb();
    }

    public static zzigr zza() {
        return zzd;
    }

    public static void zze(zzigh zzighVar, zzijx zzijxVar, int i2, Object obj) throws IOException {
        if (zzijxVar == zzijx.zzj) {
            zzighVar.zzb(i2, 3);
            ((zziii) obj).zzcY(zzighVar);
            zzighVar.zzb(i2, 4);
            return;
        }
        zzighVar.zzb(i2, zzijxVar.zzb());
        zzijy zzijyVar = zzijy.INT;
        switch (zzijxVar.ordinal()) {
            case 0:
                zzighVar.zzu(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzighVar.zzs(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzighVar.zzt(((Long) obj).longValue());
                break;
            case 3:
                zzighVar.zzt(((Long) obj).longValue());
                break;
            case 4:
                zzighVar.zzq(((Integer) obj).intValue());
                break;
            case 5:
                zzighVar.zzu(((Long) obj).longValue());
                break;
            case 6:
                zzighVar.zzs(((Integer) obj).intValue());
                break;
            case 7:
                zzighVar.zzp(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzifx)) {
                    zzighVar.zzw((String) obj);
                } else {
                    zzighVar.zzk((zzifx) obj);
                }
                break;
            case 9:
                ((zziii) obj).zzcY(zzighVar);
                break;
            case 10:
                zzighVar.zzo((zziii) obj);
                break;
            case 11:
                if (!(obj instanceof zzifx)) {
                    byte[] bArr = (byte[]) obj;
                    zzighVar.zzl(bArr, 0, bArr.length);
                } else {
                    zzighVar.zzk((zzifx) obj);
                }
                break;
            case 12:
                zzighVar.zzr(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zzihg)) {
                    zzighVar.zzq(((Integer) obj).intValue());
                } else {
                    zzighVar.zzq(((zzihg) obj).zza());
                }
                break;
            case 14:
                zzighVar.zzs(((Integer) obj).intValue());
                break;
            case 15:
                zzighVar.zzu(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzighVar.zzr((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzighVar.zzt((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static int zzf(zzijx zzijxVar, int i2, Object obj) {
        int iA = yz0.a(i2 << 3, 9, 352) >>> 6;
        if (zzijxVar == zzijx.zzj) {
            iA += iA;
        }
        return iA + zzg(zzijxVar, obj);
    }

    public static int zzg(zzijx zzijxVar, Object obj) {
        int iZzc;
        int iA;
        zzijx zzijxVar2 = zzijx.zza;
        zzijy zzijyVar = zzijy.INT;
        switch (zzijxVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return (640 - (Long.numberOfLeadingZeros(((Long) obj).longValue()) * 9)) >>> 6;
            case 3:
                return (640 - (Long.numberOfLeadingZeros(((Long) obj).longValue()) * 9)) >>> 6;
            case 4:
                return yz0.b(9, 640, ((Integer) obj).intValue()) >>> 6;
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                if (!(obj instanceof zzifx)) {
                    iZzc = zzijw.zzc((String) obj);
                    iA = yz0.a(iZzc, 9, 352);
                } else {
                    iZzc = ((zzifx) obj).zzb();
                    iA = yz0.a(iZzc, 9, 352);
                }
                break;
            case 9:
                return ((zziii) obj).zzbr();
            case 10:
                if (!(obj instanceof zzihs)) {
                    return zzigh.zzF((zziii) obj);
                }
                iZzc = ((zzihs) obj).zzb();
                iA = yz0.a(iZzc, 9, 352);
                break;
                break;
            case 11:
                if (!(obj instanceof zzifx)) {
                    iZzc = ((byte[]) obj).length;
                    iA = yz0.a(iZzc, 9, 352);
                } else {
                    iZzc = ((zzifx) obj).zzb();
                    iA = yz0.a(iZzc, 9, 352);
                }
                break;
            case 12:
                return (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
            case 13:
                return obj instanceof zzihg ? yz0.b(9, 640, ((zzihg) obj).zza()) >>> 6 : yz0.b(9, 640, ((Integer) obj).intValue()) >>> 6;
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return yz0.a((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352) >>> 6;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return yz0.b(9, 640, (jLongValue >> 63) ^ (jLongValue + jLongValue)) >>> 6;
            default:
                my5.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return (iA >>> 6) + iZzc;
    }

    public static int zzh(zzigq zzigqVar, Object obj) {
        zzijx zzijxVarZzb = zzigqVar.zzb();
        int iZza = zzigqVar.zza();
        if (!zzigqVar.zzd()) {
            return zzf(zzijxVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i2 = 0;
        if (!zzigqVar.zze()) {
            int iZzf = 0;
            while (i2 < size) {
                iZzf += zzf(zzijxVarZzb, iZza, list.get(i2));
                i2++;
            }
            return iZzf;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iZzg = 0;
        while (i2 < size) {
            iZzg += zzg(zzijxVarZzb, list.get(i2));
            i2++;
        }
        return (yz0.a(iZza << 3, 9, 352) >>> 6) + iZzg + (yz0.a(iZzg, 9, 352) >>> 6);
    }

    private static boolean zzi(Object obj) {
        if (obj instanceof zziij) {
            return ((zziij) obj).zzbi();
        }
        if (obj instanceof zzihs) {
            return true;
        }
        zg0.p("Wrong object type used with protocol message reflection.");
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static final void zzj(zzigq zzigqVar, Object obj) {
        boolean z;
        zzigqVar.zzb();
        obj.getClass();
        zzijx zzijxVar = zzijx.zza;
        zzijy zzijyVar = zzijy.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof zzifx) || (obj instanceof byte[])) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzihg)) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof zziii) || (obj instanceof zzihs)) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
            default:
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzigqVar.zza()), zzigqVar.zzb().zza(), obj.getClass().getName()});
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzigr zzigrVar = new zzigr();
        zzije zzijeVar = this.zza;
        int size = zzijeVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry entryZzb = zzijeVar.zzb(i2);
            zzigq zzigqVarZza = ((zzijb) entryZzb).zza();
            Object value = entryZzb.getValue();
            if (!zzigqVarZza.zzd()) {
                zzj(zzigqVarZza, value);
            } else {
                if (!(value instanceof List)) {
                    zg0.p("Wrong object type used with protocol message reflection.");
                    return null;
                }
                List list = (List) value;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i3 = 0; i3 < size2; i3++) {
                    Object obj = list.get(i3);
                    zzj(zzigqVarZza, obj);
                    arrayList.add(obj);
                }
                value = arrayList;
            }
            if (value instanceof zzihs) {
                zzigrVar.zzc = true;
            }
            zzigrVar.zza.zzc(zzigqVarZza, value);
        }
        zzigrVar.zzc = this.zzc;
        return zzigrVar;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzigr)) {
            return false;
        }
        zzije zzijeVar = this.zza;
        zzije zzijeVar2 = ((zzigr) obj).zza;
        if (zzijeVar.size() != zzijeVar2.size() || !zzijeVar.keySet().equals(zzijeVar2.keySet())) {
            return false;
        }
        for (Map.Entry entry : zzijeVar.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = zzijeVar2.get(key);
            if (value == obj2) {
                zEquals = true;
            } else if (value == null || obj2 == null) {
                zEquals = false;
            } else if (value instanceof zzihs) {
                zEquals = value.equals(obj2);
            } else {
                zEquals = obj2 instanceof zzihs ? obj2.equals(value) : value.equals(obj2);
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        zzije zzijeVar = this.zza;
        int size = zzijeVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object value = zzijeVar.zzb(i2).getValue();
            if (value instanceof zzihc) {
                ((zzihc) value).zzbm();
            }
        }
        zzijeVar.zza();
        this.zzb = true;
    }

    public final Iterator zzc() {
        zzije zzijeVar = this.zza;
        if (zzijeVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzc ? new zzihr(zzijeVar.entrySet().iterator()) : zzijeVar.entrySet().iterator();
    }

    public final boolean zzd() {
        zzije zzijeVar = this.zza;
        int size = zzijeVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry entryZzb = zzijeVar.zzb(i2);
            zzigq zzigqVarZza = ((zzijb) entryZzb).zza();
            if (zzigqVarZza.zzc() == zzijy.MESSAGE) {
                if (zzigqVarZza.zzd()) {
                    List list = (List) entryZzb.getValue();
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (!zzi(list.get(i3))) {
                            return false;
                        }
                    }
                } else if (!zzi(entryZzb.getValue())) {
                    return false;
                }
            }
        }
        return true;
    }

    private zzigr() {
    }
}
