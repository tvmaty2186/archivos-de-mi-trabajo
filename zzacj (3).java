package com.google.ads.interactivemedia.v3.internal;

import defpackage.k5c;
import defpackage.m53;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzacj {
    private static final zzacj zzd = new zzacj(true);
    final zzaet zza = new zzaep();
    boolean zzb;
    boolean zzc;

    private zzacj(boolean z) {
        zzb();
        zzb();
    }

    public static zzacj zza() {
        return zzd;
    }

    public static int zzg(zzaci zzaciVar, Object obj) {
        zzaciVar.zzb();
        int iZza = zzaciVar.zza();
        if (!zzaciVar.zzd()) {
            zzabz.zzv(iZza << 3);
            zzafi zzafiVar = zzafi.zza;
            zzafj zzafjVar = zzafj.INT;
            throw null;
        }
        List list = (List) obj;
        int size = list.size();
        if (zzaciVar.zze()) {
            if (!list.isEmpty()) {
                if (size <= 0) {
                    return zzabz.zzv(0) + zzabz.zzv(iZza << 3);
                }
                list.get(0);
                zzafi zzafiVar2 = zzafi.zza;
                zzafj zzafjVar2 = zzafj.INT;
                throw null;
            }
        } else if (size > 0) {
            list.get(0);
            zzabz.zzv(iZza << 3);
            zzafi zzafiVar3 = zzafi.zza;
            zzafj zzafjVar3 = zzafj.INT;
            throw null;
        }
        return 0;
    }

    private static boolean zzh(Map.Entry entry) {
        zzaci zzaciVar = (zzaci) entry.getKey();
        if (zzaciVar.zzc() != zzafj.MESSAGE) {
            return true;
        }
        if (!zzaciVar.zzd()) {
            return zzi(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!zzi(list.get(i2))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzi(Object obj) {
        if (obj instanceof zzady) {
            return ((zzady) obj).zzaP();
        }
        if (obj instanceof zzadh) {
            return true;
        }
        zg0.p("Wrong object type used with protocol message reflection.");
        return false;
    }

    private static final int zzj(Map.Entry entry) {
        int i2;
        int iZzv;
        int iA;
        zzaci zzaciVar = (zzaci) entry.getKey();
        Object value = entry.getValue();
        if (zzaciVar.zzc() != zzafj.MESSAGE || zzaciVar.zzd() || zzaciVar.zze()) {
            return zzg(zzaciVar, value);
        }
        if (value instanceof zzadh) {
            int iZza = ((zzaci) entry.getKey()).zza();
            int iZzv2 = zzabz.zzv(8);
            i2 = iZzv2 + iZzv2;
            iZzv = zzabz.zzv(iZza) + zzabz.zzv(16);
            int iZzv3 = zzabz.zzv(24);
            int iZzb = ((zzadh) value).zzb();
            iA = k5c.a(iZzb, iZzb, iZzv3);
        } else {
            int iZza2 = ((zzaci) entry.getKey()).zza();
            int iZzv4 = zzabz.zzv(8);
            i2 = iZzv4 + iZzv4;
            iZzv = zzabz.zzv(iZza2) + zzabz.zzv(16);
            int iZzv5 = zzabz.zzv(24);
            int iZzaB = ((zzadx) value).zzaB();
            iA = k5c.a(iZzaB, iZzaB, iZzv5);
        }
        return i2 + iZzv + iA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static final void zzk(zzaci zzaciVar, Object obj) {
        boolean z;
        zzaciVar.zzb();
        byte[] bArr = zzadb.zzb;
        obj.getClass();
        zzafi zzafiVar = zzafi.zza;
        zzafj zzafjVar = zzafj.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof zzabt) || (obj instanceof byte[])) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzafs)) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof zzadx) || (obj instanceof zzadh)) {
                }
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
            default:
                m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaciVar.zza()), zzaciVar.zzb().zza(), obj.getClass().getName()});
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzacj zzacjVar = new zzacj();
        zzaet zzaetVar = this.zza;
        int iZzc = zzaetVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            Map.Entry entryZzd = zzaetVar.zzd(i2);
            zzacjVar.zzd((zzaci) ((zzaeq) entryZzd).zza(), entryZzd.getValue());
        }
        for (Map.Entry entry : zzaetVar.zze()) {
            zzacjVar.zzd((zzaci) entry.getKey(), entry.getValue());
        }
        zzacjVar.zzc = this.zzc;
        return zzacjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzacj) {
            return this.zza.equals(((zzacj) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        zzaet zzaetVar = this.zza;
        int iZzc = zzaetVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            Object value = zzaetVar.zzd(i2).getValue();
            if (value instanceof zzacs) {
                ((zzacs) value).zzaw();
            }
        }
        Iterator it = zzaetVar.zze().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzacs) {
                ((zzacs) value2).zzaw();
            }
        }
        zzaetVar.zza();
        this.zzb = true;
    }

    public final Iterator zzc() {
        zzaet zzaetVar = this.zza;
        if (zzaetVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzc ? new zzadg(zzaetVar.entrySet().iterator()) : zzaetVar.entrySet().iterator();
    }

    public final void zzd(zzaci zzaciVar, Object obj) {
        if (!zzaciVar.zzd()) {
            zzk(zzaciVar, obj);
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
                zzk(zzaciVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzadh) {
            this.zzc = true;
        }
        this.zza.put(zzaciVar, obj);
    }

    public final boolean zze() {
        zzaet zzaetVar = this.zza;
        int iZzc = zzaetVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            if (!zzh(zzaetVar.zzd(i2))) {
                return false;
            }
        }
        Iterator it = zzaetVar.zze().iterator();
        while (it.hasNext()) {
            if (!zzh((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int zzf() {
        zzaet zzaetVar = this.zza;
        int iZzc = zzaetVar.zzc();
        int iZzj = 0;
        for (int i2 = 0; i2 < iZzc; i2++) {
            iZzj += zzj(zzaetVar.zzd(i2));
        }
        Iterator it = zzaetVar.zze().iterator();
        while (it.hasNext()) {
            iZzj += zzj((Map.Entry) it.next());
        }
        return iZzj;
    }

    private zzacj() {
    }
}
