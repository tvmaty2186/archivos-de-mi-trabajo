package com.google.android.gms.internal.play_billing;

import defpackage.k5c;
import defpackage.m53;
import defpackage.my5;
import defpackage.zg0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfm {
    private static final zzfm zzd = new zzfm(true);
    final zzht zza = new zzho();
    boolean zzb;
    boolean zzc;

    private zzfm(boolean z) {
        zzg();
        zzg();
    }

    public static int zza(zzir zzirVar, int i2, Object obj) {
        int iZzy = zzfc.zzy(i2 << 3);
        if (zzirVar == zzir.zzj) {
            iZzy += iZzy;
        }
        return iZzy + zzb(zzirVar, obj);
    }

    public static int zzb(zzir zzirVar, Object obj) {
        int iZzb;
        int iZzy;
        zzir zzirVar2 = zzir.zza;
        zzis zzisVar = zzis.INT;
        switch (zzirVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i2 = zzfc.zzb;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i3 = zzfc.zzb;
                return 4;
            case 2:
                return zzfc.zzz(((Long) obj).longValue());
            case 3:
                return zzfc.zzz(((Long) obj).longValue());
            case 4:
                return zzfc.zzz(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i4 = zzfc.zzb;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                int i5 = zzfc.zzb;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                int i6 = zzfc.zzb;
                return 1;
            case 8:
                if (!(obj instanceof zzev)) {
                    int i7 = zzfc.zzb;
                    iZzb = zzin.zzb((String) obj);
                    iZzy = zzfc.zzy(iZzb);
                } else {
                    int i8 = zzfc.zzb;
                    iZzb = ((zzev) obj).zze();
                    iZzy = zzfc.zzy(iZzb);
                }
                break;
            case 9:
                return ((zzhb) obj).zzn();
            case 10:
                if (!(obj instanceof zzgh)) {
                    return zzfc.zzx((zzhb) obj);
                }
                iZzb = ((zzgh) obj).zza();
                iZzy = zzfc.zzy(iZzb);
                break;
                break;
            case 11:
                if (!(obj instanceof zzev)) {
                    int i9 = zzfc.zzb;
                    iZzb = ((byte[]) obj).length;
                    iZzy = zzfc.zzy(iZzb);
                } else {
                    int i10 = zzfc.zzb;
                    iZzb = ((zzev) obj).zze();
                    iZzy = zzfc.zzy(iZzb);
                }
                break;
            case 12:
                return zzfc.zzy(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzfw ? zzfc.zzz(((zzfw) obj).zza()) : zzfc.zzz(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i11 = zzfc.zzb;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i12 = zzfc.zzb;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzfc.zzy((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzfc.zzz((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                my5.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return iZzy + iZzb;
    }

    public static int zzc(zzfl zzflVar, Object obj) {
        zzir zzirVarZzb = zzflVar.zzb();
        int iZza = zzflVar.zza();
        if (!zzflVar.zze()) {
            return zza(zzirVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i2 = 0;
        if (!zzflVar.zzd()) {
            int iZza2 = 0;
            while (i2 < size) {
                iZza2 += zza(zzirVarZzb, iZza, list.get(i2));
                i2++;
            }
            return iZza2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iZzb = 0;
        while (i2 < size) {
            iZzb += zzb(zzirVarZzb, list.get(i2));
            i2++;
        }
        return zzfc.zzy(iZzb) + zzfc.zzy(iZza << 3) + iZzb;
    }

    public static zzfm zze() {
        return zzd;
    }

    public static void zzi(zzfc zzfcVar, zzir zzirVar, int i2, Object obj) throws IOException {
        if (zzirVar == zzir.zzj) {
            zzfcVar.zzs(i2, 3);
            ((zzhb) obj).zzD(zzfcVar);
            zzfcVar.zzs(i2, 4);
            return;
        }
        zzfcVar.zzs(i2, zzirVar.zza());
        zzis zzisVar = zzis.INT;
        switch (zzirVar.ordinal()) {
            case 0:
                zzfcVar.zzk(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzfcVar.zzi(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzfcVar.zzw(((Long) obj).longValue());
                break;
            case 3:
                zzfcVar.zzw(((Long) obj).longValue());
                break;
            case 4:
                zzfcVar.zzm(((Integer) obj).intValue());
                break;
            case 5:
                zzfcVar.zzk(((Long) obj).longValue());
                break;
            case 6:
                zzfcVar.zzi(((Integer) obj).intValue());
                break;
            case 7:
                zzfcVar.zzb(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzev)) {
                    zzfcVar.zzr((String) obj);
                } else {
                    zzfcVar.zzg((zzev) obj);
                }
                break;
            case 9:
                ((zzhb) obj).zzD(zzfcVar);
                break;
            case 10:
                zzfcVar.zzn((zzhb) obj);
                break;
            case 11:
                if (!(obj instanceof zzev)) {
                    byte[] bArr = (byte[]) obj;
                    zzfcVar.zze(bArr, 0, bArr.length);
                } else {
                    zzfcVar.zzg((zzev) obj);
                }
                break;
            case 12:
                zzfcVar.zzu(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zzfw)) {
                    zzfcVar.zzm(((Integer) obj).intValue());
                } else {
                    zzfcVar.zzm(((zzfw) obj).zza());
                }
                break;
            case 14:
                zzfcVar.zzi(((Integer) obj).intValue());
                break;
            case 15:
                zzfcVar.zzk(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzfcVar.zzu((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzfcVar.zzw((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    private static boolean zzk(Map.Entry entry) {
        zzfl zzflVar = (zzfl) entry.getKey();
        if (zzflVar.zzc() != zzis.MESSAGE) {
            return true;
        }
        if (!zzflVar.zze()) {
            return zzl(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!zzl(list.get(i2))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzl(Object obj) {
        if (obj instanceof zzhc) {
            return ((zzhc) obj).zzo();
        }
        if (obj instanceof zzgh) {
            return true;
        }
        zg0.p("Wrong object type used with protocol message reflection.");
        return false;
    }

    private static final int zzm(Map.Entry entry) {
        int i2;
        int iZzy;
        int iZzx;
        zzfl zzflVar = (zzfl) entry.getKey();
        Object value = entry.getValue();
        if (zzflVar.zzc() != zzis.MESSAGE || zzflVar.zze() || zzflVar.zzd()) {
            return zzc(zzflVar, value);
        }
        if (value instanceof zzgh) {
            int iZza = ((zzfl) entry.getKey()).zza();
            int iZzy2 = zzfc.zzy(8);
            i2 = iZzy2 + iZzy2;
            iZzy = zzfc.zzy(iZza) + zzfc.zzy(16);
            int iZzy3 = zzfc.zzy(24);
            int iZza2 = ((zzgh) value).zza();
            iZzx = k5c.C(iZza2, iZza2, iZzy3);
        } else {
            int iZza3 = ((zzfl) entry.getKey()).zza();
            int iZzy4 = zzfc.zzy(8);
            i2 = iZzy4 + iZzy4;
            iZzy = zzfc.zzy(iZza3) + zzfc.zzy(16);
            iZzx = zzfc.zzx((zzhb) value) + zzfc.zzy(24);
        }
        return i2 + iZzy + iZzx;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static final void zzn(zzfl zzflVar, Object obj) {
        boolean z;
        zzflVar.zzb();
        byte[] bArr = zzga.zzb;
        obj.getClass();
        zzir zzirVar = zzir.zza;
        zzis zzisVar = zzis.INT;
        switch (r0.zzb()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof zzev) || (obj instanceof byte[])) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzfw)) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof zzhb) || (obj instanceof zzgh)) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
            default:
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzflVar.zza()), zzflVar.zzb().zzb(), obj.getClass().getName()});
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzfm zzfmVar = new zzfm();
        zzht zzhtVar = this.zza;
        int iZzc = zzhtVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            Map.Entry entryZzg = zzhtVar.zzg(i2);
            zzfmVar.zzh((zzfl) ((zzhp) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzhtVar.zzd()) {
            zzfmVar.zzh((zzfl) entry.getKey(), entry.getValue());
        }
        zzfmVar.zzc = this.zzc;
        return zzfmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzfm) {
            return this.zza.equals(((zzfm) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzht zzhtVar = this.zza;
        int iZzc = zzhtVar.zzc();
        int iZzm = 0;
        for (int i2 = 0; i2 < iZzc; i2++) {
            iZzm += zzm(zzhtVar.zzg(i2));
        }
        Iterator it = zzhtVar.zzd().iterator();
        while (it.hasNext()) {
            iZzm += zzm((Map.Entry) it.next());
        }
        return iZzm;
    }

    public final Iterator zzf() {
        zzht zzhtVar = this.zza;
        if (zzhtVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzc ? new zzgf(zzhtVar.entrySet().iterator()) : zzhtVar.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzb) {
            return;
        }
        zzht zzhtVar = this.zza;
        int iZzc = zzhtVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            Object value = zzhtVar.zzg(i2).getValue();
            if (value instanceof zzfu) {
                ((zzfu) value).zzz();
            }
        }
        Iterator it = zzhtVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzfu) {
                ((zzfu) value2).zzz();
            }
        }
        zzhtVar.zza();
        this.zzb = true;
    }

    public final void zzh(zzfl zzflVar, Object obj) {
        if (!zzflVar.zze()) {
            zzn(zzflVar, obj);
        } else {
            if (!(obj instanceof List)) {
                zg0.p("Wrong object type used with protocol message reflection.");
                return;
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                Object obj2 = list.get(i2);
                zzn(zzflVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzgh) {
            this.zzc = true;
        }
        this.zza.put(zzflVar, obj);
    }

    public final boolean zzj() {
        zzht zzhtVar = this.zza;
        int iZzc = zzhtVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            if (!zzk(zzhtVar.zzg(i2))) {
                return false;
            }
        }
        Iterator it = zzhtVar.zzd().iterator();
        while (it.hasNext()) {
            if (!zzk((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzfm() {
    }
}
