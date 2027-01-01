package com.google.android.gms.internal.ads;

import defpackage.yz0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzigi {
    private final zzigh zza;

    private zzigi(zzigh zzighVar) {
        zzighVar.getClass();
        this.zza = zzighVar;
        zzighVar.zza = this;
    }

    public static zzigi zza(zzigh zzighVar) {
        Object obj = zzighVar.zza;
        return obj != null ? (zzigi) obj : new zzigi(zzighVar);
    }

    public final void zzA(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzg(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzighVar.zzr(i4);
            while (i3 < list.size()) {
                zzighVar.zzu(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i3 < zziiaVar.size()) {
                this.zza.zzg(i2, zziiaVar.zzc(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zziiaVar.size(); i7++) {
            zziiaVar.zzc(i7);
            i6 += 8;
        }
        zzighVar2.zzr(i6);
        while (i3 < zziiaVar.size()) {
            zzighVar2.zzu(zziiaVar.zzc(i3));
            i3++;
        }
    }

    public final void zzB(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzigt)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zze(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Float) list.get(i5)).getClass();
                i4 += 4;
            }
            zzighVar.zzr(i4);
            while (i3 < list.size()) {
                zzighVar.zzs(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        zzigt zzigtVar = (zzigt) list;
        if (!z) {
            while (i3 < zzigtVar.size()) {
                this.zza.zze(i2, Float.floatToRawIntBits(zzigtVar.zzf(i3)));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzigtVar.size(); i7++) {
            zzigtVar.zzf(i7);
            i6 += 4;
        }
        zzighVar2.zzr(i6);
        while (i3 < zzigtVar.size()) {
            zzighVar2.zzs(Float.floatToRawIntBits(zzigtVar.zzf(i3)));
            i3++;
        }
    }

    public final void zzC(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzigj)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzg(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Double) list.get(i5)).getClass();
                i4 += 8;
            }
            zzighVar.zzr(i4);
            while (i3 < list.size()) {
                zzighVar.zzu(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        zzigj zzigjVar = (zzigj) list;
        if (!z) {
            while (i3 < zzigjVar.size()) {
                this.zza.zzg(i2, Double.doubleToRawLongBits(zzigjVar.zzf(i3)));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzigjVar.size(); i7++) {
            zzigjVar.zzf(i7);
            i6 += 8;
        }
        zzighVar2.zzr(i6);
        while (i3 < zzigjVar.size()) {
            zzighVar2.zzu(Double.doubleToRawLongBits(zzigjVar.zzf(i3)));
            i3++;
        }
    }

    public final void zzD(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzc(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int iB = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iB += yz0.b(9, 640, ((Integer) list.get(i4)).intValue()) >>> 6;
            }
            zzighVar.zzr(iB);
            while (i3 < list.size()) {
                zzighVar.zzq(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i3 < zzihdVar.size()) {
                this.zza.zzc(i2, zzihdVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int iB2 = 0;
        for (int i5 = 0; i5 < zzihdVar.size(); i5++) {
            iB2 += yz0.b(9, 640, zzihdVar.zzf(i5)) >>> 6;
        }
        zzighVar2.zzr(iB2);
        while (i3 < zzihdVar.size()) {
            zzighVar2.zzq(zzihdVar.zzf(i3));
            i3++;
        }
    }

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
    public final void zzE(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzifn)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzh(i2, ((Boolean) list.get(i3)).booleanValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Boolean) list.get(i5)).getClass();
                i4++;
            }
            zzighVar.zzr(i4);
            while (i3 < list.size()) {
                zzighVar.zzp(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
                i3++;
            }
            return;
        }
        zzifn zzifnVar = (zzifn) list;
        if (!z) {
            while (i3 < zzifnVar.size()) {
                this.zza.zzh(i2, zzifnVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzifnVar.size(); i7++) {
            zzifnVar.zzf(i7);
            i6++;
        }
        zzighVar2.zzr(i6);
        while (i3 < zzifnVar.size()) {
            zzighVar2.zzp(zzifnVar.zzf(i3) ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    public final void zzF(int i2, List list) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzihx)) {
            while (i3 < list.size()) {
                this.zza.zzi(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        zzihx zzihxVar = (zzihx) list;
        while (i3 < list.size()) {
            Object objZzc = zzihxVar.zzc();
            boolean z = objZzc instanceof String;
            zzigh zzighVar = this.zza;
            if (z) {
                zzighVar.zzi(i2, (String) objZzc);
            } else {
                zzighVar.zzj(i2, (zzifx) objZzc);
            }
            i3++;
        }
    }

    public final void zzG(int i2, List list) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.zzj(i2, (zzifx) list.get(i3));
        }
    }

    public final void zzH(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzd(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i4)).intValue()) * 9)) >>> 6;
            }
            zzighVar.zzr(iNumberOfLeadingZeros);
            while (i3 < list.size()) {
                zzighVar.zzr(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i3 < zzihdVar.size()) {
                this.zza.zzd(i2, zzihdVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int iA = 0;
        for (int i5 = 0; i5 < zzihdVar.size(); i5++) {
            iA += yz0.a(zzihdVar.zzf(i5), 9, 352) >>> 6;
        }
        zzighVar2.zzr(iA);
        while (i3 < zzihdVar.size()) {
            zzighVar2.zzr(zzihdVar.zzf(i3));
            i3++;
        }
    }

    public final void zzI(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zze(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzighVar.zzr(i4);
            while (i3 < list.size()) {
                zzighVar.zzs(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i3 < zzihdVar.size()) {
                this.zza.zze(i2, zzihdVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzihdVar.size(); i7++) {
            zzihdVar.zzf(i7);
            i6 += 4;
        }
        zzighVar2.zzr(i6);
        while (i3 < zzihdVar.size()) {
            zzighVar2.zzs(zzihdVar.zzf(i3));
            i3++;
        }
    }

    public final void zzJ(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzg(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzighVar.zzr(i4);
            while (i3 < list.size()) {
                zzighVar.zzu(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i3 < zziiaVar.size()) {
                this.zza.zzg(i2, zziiaVar.zzc(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zziiaVar.size(); i7++) {
            zziiaVar.zzc(i7);
            i6 += 8;
        }
        zzighVar2.zzr(i6);
        while (i3 < zziiaVar.size()) {
            zzighVar2.zzu(zziiaVar.zzc(i3));
            i3++;
        }
    }

    public final void zzK(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzigh zzighVar = this.zza;
                    int iIntValue = ((Integer) list.get(i3)).intValue();
                    zzighVar.zzd(i2, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i3++;
                }
                return;
            }
            zzigh zzighVar2 = this.zza;
            zzighVar2.zzb(i2, 2);
            int iA = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue2 = ((Integer) list.get(i4)).intValue();
                iA += yz0.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2), 9, 352) >>> 6;
            }
            zzighVar2.zzr(iA);
            while (i3 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i3)).intValue();
                zzighVar2.zzr((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i3++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i3 < zzihdVar.size()) {
                zzigh zzighVar3 = this.zza;
                int iZzf = zzihdVar.zzf(i3);
                zzighVar3.zzd(i2, (iZzf >> 31) ^ (iZzf + iZzf));
                i3++;
            }
            return;
        }
        zzigh zzighVar4 = this.zza;
        zzighVar4.zzb(i2, 2);
        int iA2 = 0;
        for (int i5 = 0; i5 < zzihdVar.size(); i5++) {
            int iZzf2 = zzihdVar.zzf(i5);
            iA2 += yz0.a((iZzf2 >> 31) ^ (iZzf2 + iZzf2), 9, 352) >>> 6;
        }
        zzighVar4.zzr(iA2);
        while (i3 < zzihdVar.size()) {
            int iZzf3 = zzihdVar.zzf(i3);
            zzighVar4.zzr((iZzf3 >> 31) ^ (iZzf3 + iZzf3));
            i3++;
        }
    }

    public final void zzL(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzigh zzighVar = this.zza;
                    long jLongValue = ((Long) list.get(i3)).longValue();
                    zzighVar.zzf(i2, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i3++;
                }
                return;
            }
            zzigh zzighVar2 = this.zza;
            zzighVar2.zzb(i2, 2);
            int iB = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long jLongValue2 = ((Long) list.get(i4)).longValue();
                iB += yz0.b(9, 640, (jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2)) >>> 6;
            }
            zzighVar2.zzr(iB);
            while (i3 < list.size()) {
                long jLongValue3 = ((Long) list.get(i3)).longValue();
                zzighVar2.zzt((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i3++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i3 < zziiaVar.size()) {
                zzigh zzighVar3 = this.zza;
                long jZzc = zziiaVar.zzc(i3);
                zzighVar3.zzf(i2, (jZzc >> 63) ^ (jZzc + jZzc));
                i3++;
            }
            return;
        }
        zzigh zzighVar4 = this.zza;
        zzighVar4.zzb(i2, 2);
        int iB2 = 0;
        for (int i5 = 0; i5 < zziiaVar.size(); i5++) {
            long jZzc2 = zziiaVar.zzc(i5);
            iB2 += yz0.b(9, 640, (jZzc2 >> 63) ^ (jZzc2 + jZzc2)) >>> 6;
        }
        zzighVar4.zzr(iB2);
        while (i3 < zziiaVar.size()) {
            long jZzc3 = zziiaVar.zzc(i3);
            zzighVar4.zzt((jZzc3 >> 63) ^ (jZzc3 + jZzc3));
            i3++;
        }
    }

    public final void zzM(int i2, zziib zziibVar, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            zzighVar.zzr(zziic.zzc(zziibVar, entry.getKey(), entry.getValue()));
            zziic.zzb(zzighVar, zziibVar, entry.getKey(), entry.getValue());
        }
    }

    public final void zzb(int i2, int i3) throws IOException {
        this.zza.zze(i2, i3);
    }

    public final void zzc(int i2, long j) throws IOException {
        this.zza.zzf(i2, j);
    }

    public final void zzd(int i2, long j) throws IOException {
        this.zza.zzg(i2, j);
    }

    public final void zze(int i2, float f) throws IOException {
        this.zza.zze(i2, Float.floatToRawIntBits(f));
    }

    public final void zzf(int i2, double d) throws IOException {
        this.zza.zzg(i2, Double.doubleToRawLongBits(d));
    }

    public final void zzg(int i2, int i3) throws IOException {
        this.zza.zzc(i2, i3);
    }

    public final void zzh(int i2, long j) throws IOException {
        this.zza.zzf(i2, j);
    }

    public final void zzi(int i2, int i3) throws IOException {
        this.zza.zzc(i2, i3);
    }

    public final void zzj(int i2, long j) throws IOException {
        this.zza.zzg(i2, j);
    }

    public final void zzk(int i2, int i3) throws IOException {
        this.zza.zze(i2, i3);
    }

    public final void zzl(int i2, boolean z) throws IOException {
        this.zza.zzh(i2, z);
    }

    public final void zzm(int i2, String str) throws IOException {
        this.zza.zzi(i2, str);
    }

    public final void zzn(int i2, zzifx zzifxVar) throws IOException {
        this.zza.zzj(i2, zzifxVar);
    }

    public final void zzo(int i2, int i3) throws IOException {
        this.zza.zzd(i2, i3);
    }

    public final void zzp(int i2, int i3) throws IOException {
        zzigh zzighVar = this.zza;
        zzighVar.zzd(i2, (i3 >> 31) ^ (i3 + i3));
    }

    public final void zzq(int i2, long j) throws IOException {
        zzigh zzighVar = this.zza;
        zzighVar.zzf(i2, (j >> 63) ^ (j + j));
    }

    public final void zzr(int i2, Object obj, zziiz zziizVar) throws IOException {
        zzigh zzighVar = this.zza;
        zzifg zzifgVar = (zzifg) obj;
        zzighVar.zzb(i2, 2);
        zzighVar.zzr(zzifgVar.zzaT(zziizVar));
        zziizVar.zzf(zzifgVar, this);
    }

    public final void zzs(int i2, Object obj, zziiz zziizVar) throws IOException {
        zzigh zzighVar = this.zza;
        zzighVar.zzb(i2, 3);
        zziizVar.zzf((zzifg) obj, this);
        zzighVar.zzb(i2, 4);
    }

    @Deprecated
    public final void zzt(int i2) throws IOException {
        this.zza.zzb(i2, 3);
    }

    @Deprecated
    public final void zzu(int i2) throws IOException {
        this.zza.zzb(i2, 4);
    }

    public final void zzv(int i2, Object obj) throws IOException {
        boolean z = obj instanceof zzifx;
        zzigh zzighVar = this.zza;
        if (z) {
            zzighVar.zzn(i2, (zzifx) obj);
        } else {
            zzighVar.zzm(i2, (zziii) obj);
        }
    }

    public final void zzw(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzc(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int iB = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iB += yz0.b(9, 640, ((Integer) list.get(i4)).intValue()) >>> 6;
            }
            zzighVar.zzr(iB);
            while (i3 < list.size()) {
                zzighVar.zzq(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i3 < zzihdVar.size()) {
                this.zza.zzc(i2, zzihdVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int iB2 = 0;
        for (int i5 = 0; i5 < zzihdVar.size(); i5++) {
            iB2 += yz0.b(9, 640, zzihdVar.zzf(i5)) >>> 6;
        }
        zzighVar2.zzr(iB2);
        while (i3 < zzihdVar.size()) {
            zzighVar2.zzq(zzihdVar.zzf(i3));
            i3++;
        }
    }

    public final void zzx(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zze(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzighVar.zzr(i4);
            while (i3 < list.size()) {
                zzighVar.zzs(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i3 < zzihdVar.size()) {
                this.zza.zze(i2, zzihdVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzihdVar.size(); i7++) {
            zzihdVar.zzf(i7);
            i6 += 4;
        }
        zzighVar2.zzr(i6);
        while (i3 < zzihdVar.size()) {
            zzighVar2.zzs(zzihdVar.zzf(i3));
            i3++;
        }
    }

    public final void zzy(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzf(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i4)).longValue()) * 9)) >>> 6;
            }
            zzighVar.zzr(iNumberOfLeadingZeros);
            while (i3 < list.size()) {
                zzighVar.zzt(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i3 < zziiaVar.size()) {
                this.zza.zzf(i2, zziiaVar.zzc(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int iB = 0;
        for (int i5 = 0; i5 < zziiaVar.size(); i5++) {
            iB += yz0.b(9, 640, zziiaVar.zzc(i5)) >>> 6;
        }
        zzighVar2.zzr(iB);
        while (i3 < zziiaVar.size()) {
            zzighVar2.zzt(zziiaVar.zzc(i3));
            i3++;
        }
    }

    public final void zzz(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzf(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i2, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i4)).longValue()) * 9)) >>> 6;
            }
            zzighVar.zzr(iNumberOfLeadingZeros);
            while (i3 < list.size()) {
                zzighVar.zzt(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i3 < zziiaVar.size()) {
                this.zza.zzf(i2, zziiaVar.zzc(i3));
                i3++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i2, 2);
        int iB = 0;
        for (int i5 = 0; i5 < zziiaVar.size(); i5++) {
            iB += yz0.b(9, 640, zziiaVar.zzc(i5)) >>> 6;
        }
        zzighVar2.zzr(iB);
        while (i3 < zziiaVar.size()) {
            zzighVar2.zzt(zziiaVar.zzc(i3));
            i3++;
        }
    }
}
