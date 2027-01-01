package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaca implements zzafk {
    private final zzabz zza;

    private zzaca(zzabz zzabzVar) {
        byte[] bArr = zzadb.zzb;
        this.zza = zzabzVar;
        zzabzVar.zza = this;
    }

    public static zzaca zza(zzabz zzabzVar) {
        Object obj = zzabzVar.zza;
        return obj != null ? (zzaca) obj : new zzaca(zzabzVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzA(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzadm)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzf(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzabzVar.zzn(i4);
            while (i3 < list.size()) {
                zzabzVar.zzq(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzadm zzadmVar = (zzadm) list;
        if (!z) {
            while (i3 < zzadmVar.size()) {
                this.zza.zzf(i2, zzadmVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzadmVar.size(); i7++) {
            zzadmVar.zzd(i7);
            i6 += 8;
        }
        zzabzVar2.zzn(i6);
        while (i3 < zzadmVar.size()) {
            zzabzVar2.zzq(zzadmVar.zzd(i3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzB(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzacl)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzd(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Float) list.get(i5)).getClass();
                i4 += 4;
            }
            zzabzVar.zzn(i4);
            while (i3 < list.size()) {
                zzabzVar.zzo(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        zzacl zzaclVar = (zzacl) list;
        if (!z) {
            while (i3 < zzaclVar.size()) {
                this.zza.zzd(i2, Float.floatToRawIntBits(zzaclVar.zze(i3)));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzaclVar.size(); i7++) {
            zzaclVar.zze(i7);
            i6 += 4;
        }
        zzabzVar2.zzn(i6);
        while (i3 < zzaclVar.size()) {
            zzabzVar2.zzo(Float.floatToRawIntBits(zzaclVar.zze(i3)));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzC(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzacb)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzf(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Double) list.get(i5)).getClass();
                i4 += 8;
            }
            zzabzVar.zzn(i4);
            while (i3 < list.size()) {
                zzabzVar.zzq(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        zzacb zzacbVar = (zzacb) list;
        if (!z) {
            while (i3 < zzacbVar.size()) {
                this.zza.zzf(i2, Double.doubleToRawLongBits(zzacbVar.zze(i3)));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzacbVar.size(); i7++) {
            zzacbVar.zze(i7);
            i6 += 8;
        }
        zzabzVar2.zzn(i6);
        while (i3 < zzacbVar.size()) {
            zzabzVar2.zzq(Double.doubleToRawLongBits(zzacbVar.zze(i3)));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzD(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzact)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzb(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int iZzw = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzw += zzabz.zzw(((Integer) list.get(i4)).intValue());
            }
            zzabzVar.zzn(iZzw);
            while (i3 < list.size()) {
                zzabzVar.zzm(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzact zzactVar = (zzact) list;
        if (!z) {
            while (i3 < zzactVar.size()) {
                this.zza.zzb(i2, zzactVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int iZzw2 = 0;
        for (int i5 = 0; i5 < zzactVar.size(); i5++) {
            iZzw2 += zzabz.zzw(zzactVar.zzf(i5));
        }
        zzabzVar2.zzn(iZzw2);
        while (i3 < zzactVar.size()) {
            zzabzVar2.zzm(zzactVar.zzf(i3));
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
    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzE(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzabl)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzg(i2, ((Boolean) list.get(i3)).booleanValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Boolean) list.get(i5)).getClass();
                i4++;
            }
            zzabzVar.zzn(i4);
            while (i3 < list.size()) {
                zzabzVar.zzl(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
                i3++;
            }
            return;
        }
        zzabl zzablVar = (zzabl) list;
        if (!z) {
            while (i3 < zzablVar.size()) {
                this.zza.zzg(i2, zzablVar.zze(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzablVar.size(); i7++) {
            zzablVar.zze(i7);
            i6++;
        }
        zzabzVar2.zzn(i6);
        while (i3 < zzablVar.size()) {
            zzabzVar2.zzl(zzablVar.zze(i3) ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzF(int i2, List list) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzadj)) {
            while (i3 < list.size()) {
                this.zza.zzh(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        zzadj zzadjVar = (zzadj) list;
        while (i3 < list.size()) {
            Object objZzb = zzadjVar.zzb();
            boolean z = objZzb instanceof String;
            zzabz zzabzVar = this.zza;
            if (z) {
                zzabzVar.zzh(i2, (String) objZzb);
            } else {
                zzabzVar.zzi(i2, (zzabt) objZzb);
            }
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzG(int i2, List list) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.zzi(i2, (zzabt) list.get(i3));
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzH(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzact)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzc(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int iZzv = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzv += zzabz.zzv(((Integer) list.get(i4)).intValue());
            }
            zzabzVar.zzn(iZzv);
            while (i3 < list.size()) {
                zzabzVar.zzn(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzact zzactVar = (zzact) list;
        if (!z) {
            while (i3 < zzactVar.size()) {
                this.zza.zzc(i2, zzactVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int iZzv2 = 0;
        for (int i5 = 0; i5 < zzactVar.size(); i5++) {
            iZzv2 += zzabz.zzv(zzactVar.zzf(i5));
        }
        zzabzVar2.zzn(iZzv2);
        while (i3 < zzactVar.size()) {
            zzabzVar2.zzn(zzactVar.zzf(i3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzI(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzact)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzd(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzabzVar.zzn(i4);
            while (i3 < list.size()) {
                zzabzVar.zzo(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzact zzactVar = (zzact) list;
        if (!z) {
            while (i3 < zzactVar.size()) {
                this.zza.zzd(i2, zzactVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzactVar.size(); i7++) {
            zzactVar.zzf(i7);
            i6 += 4;
        }
        zzabzVar2.zzn(i6);
        while (i3 < zzactVar.size()) {
            zzabzVar2.zzo(zzactVar.zzf(i3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzJ(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzadm)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzf(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzabzVar.zzn(i4);
            while (i3 < list.size()) {
                zzabzVar.zzq(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzadm zzadmVar = (zzadm) list;
        if (!z) {
            while (i3 < zzadmVar.size()) {
                this.zza.zzf(i2, zzadmVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzadmVar.size(); i7++) {
            zzadmVar.zzd(i7);
            i6 += 8;
        }
        zzabzVar2.zzn(i6);
        while (i3 < zzadmVar.size()) {
            zzabzVar2.zzq(zzadmVar.zzd(i3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzK(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzact)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzabz zzabzVar = this.zza;
                    int iIntValue = ((Integer) list.get(i3)).intValue();
                    zzabzVar.zzc(i2, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i3++;
                }
                return;
            }
            zzabz zzabzVar2 = this.zza;
            zzabzVar2.zza(i2, 2);
            int iZzv = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue2 = ((Integer) list.get(i4)).intValue();
                iZzv += zzabz.zzv((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzabzVar2.zzn(iZzv);
            while (i3 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i3)).intValue();
                zzabzVar2.zzn((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i3++;
            }
            return;
        }
        zzact zzactVar = (zzact) list;
        if (!z) {
            while (i3 < zzactVar.size()) {
                zzabz zzabzVar3 = this.zza;
                int iZzf = zzactVar.zzf(i3);
                zzabzVar3.zzc(i2, (iZzf >> 31) ^ (iZzf + iZzf));
                i3++;
            }
            return;
        }
        zzabz zzabzVar4 = this.zza;
        zzabzVar4.zza(i2, 2);
        int iZzv2 = 0;
        for (int i5 = 0; i5 < zzactVar.size(); i5++) {
            int iZzf2 = zzactVar.zzf(i5);
            iZzv2 += zzabz.zzv((iZzf2 >> 31) ^ (iZzf2 + iZzf2));
        }
        zzabzVar4.zzn(iZzv2);
        while (i3 < zzactVar.size()) {
            int iZzf3 = zzactVar.zzf(i3);
            zzabzVar4.zzn((iZzf3 >> 31) ^ (iZzf3 + iZzf3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzL(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzadm)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzabz zzabzVar = this.zza;
                    long jLongValue = ((Long) list.get(i3)).longValue();
                    zzabzVar.zze(i2, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i3++;
                }
                return;
            }
            zzabz zzabzVar2 = this.zza;
            zzabzVar2.zza(i2, 2);
            int iZzw = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long jLongValue2 = ((Long) list.get(i4)).longValue();
                iZzw += zzabz.zzw((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzabzVar2.zzn(iZzw);
            while (i3 < list.size()) {
                long jLongValue3 = ((Long) list.get(i3)).longValue();
                zzabzVar2.zzp((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i3++;
            }
            return;
        }
        zzadm zzadmVar = (zzadm) list;
        if (!z) {
            while (i3 < zzadmVar.size()) {
                zzabz zzabzVar3 = this.zza;
                long jZzd = zzadmVar.zzd(i3);
                zzabzVar3.zze(i2, (jZzd >> 63) ^ (jZzd + jZzd));
                i3++;
            }
            return;
        }
        zzabz zzabzVar4 = this.zza;
        zzabzVar4.zza(i2, 2);
        int iZzw2 = 0;
        for (int i5 = 0; i5 < zzadmVar.size(); i5++) {
            long jZzd2 = zzadmVar.zzd(i5);
            iZzw2 += zzabz.zzw((jZzd2 >> 63) ^ (jZzd2 + jZzd2));
        }
        zzabzVar4.zzn(iZzw2);
        while (i3 < zzadmVar.size()) {
            long jZzd3 = zzadmVar.zzd(i3);
            zzabzVar4.zzp((jZzd3 >> 63) ^ (jZzd3 + jZzd3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzb(int i2, int i3) throws IOException {
        this.zza.zzd(i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzc(int i2, long j) throws IOException {
        this.zza.zze(i2, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzd(int i2, long j) throws IOException {
        this.zza.zzf(i2, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zze(int i2, float f) throws IOException {
        this.zza.zzd(i2, Float.floatToRawIntBits(f));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzf(int i2, double d) throws IOException {
        this.zza.zzf(i2, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzg(int i2, int i3) throws IOException {
        this.zza.zzb(i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzh(int i2, long j) throws IOException {
        this.zza.zze(i2, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzi(int i2, int i3) throws IOException {
        this.zza.zzb(i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzj(int i2, long j) throws IOException {
        this.zza.zzf(i2, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzk(int i2, int i3) throws IOException {
        this.zza.zzd(i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzl(int i2, boolean z) throws IOException {
        this.zza.zzg(i2, z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzm(int i2, String str) throws IOException {
        this.zza.zzh(i2, str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzn(int i2, zzabt zzabtVar) throws IOException {
        this.zza.zzi(i2, zzabtVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzo(int i2, int i3) throws IOException {
        this.zza.zzc(i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzp(int i2, int i3) throws IOException {
        zzabz zzabzVar = this.zza;
        zzabzVar.zzc(i2, (i3 >> 31) ^ (i3 + i3));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzq(int i2, long j) throws IOException {
        zzabz zzabzVar = this.zza;
        zzabzVar.zze(i2, (j >> 63) ^ (j + j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzr(int i2, Object obj, zzaem zzaemVar) throws IOException {
        zzabz zzabzVar = this.zza;
        zzabg zzabgVar = (zzabg) obj;
        zzabzVar.zza(i2, 2);
        zzabzVar.zzn(zzabgVar.zzar(zzaemVar));
        zzaemVar.zzf(zzabgVar, this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzs(int i2, Object obj, zzaem zzaemVar) throws IOException {
        zzabz zzabzVar = this.zza;
        zzabzVar.zza(i2, 3);
        zzaemVar.zzf((zzabg) obj, this);
        zzabzVar.zza(i2, 4);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    @Deprecated
    public final void zzt(int i2) throws IOException {
        this.zza.zza(i2, 3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    @Deprecated
    public final void zzu(int i2) throws IOException {
        this.zza.zza(i2, 4);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzv(int i2, Object obj) throws IOException {
        boolean z = obj instanceof zzabt;
        zzabz zzabzVar = this.zza;
        if (z) {
            zzabzVar.zzk(i2, (zzabt) obj);
        } else {
            zzabzVar.zzj(i2, (zzadx) obj);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzw(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzact)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzb(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int iZzw = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzw += zzabz.zzw(((Integer) list.get(i4)).intValue());
            }
            zzabzVar.zzn(iZzw);
            while (i3 < list.size()) {
                zzabzVar.zzm(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzact zzactVar = (zzact) list;
        if (!z) {
            while (i3 < zzactVar.size()) {
                this.zza.zzb(i2, zzactVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int iZzw2 = 0;
        for (int i5 = 0; i5 < zzactVar.size(); i5++) {
            iZzw2 += zzabz.zzw(zzactVar.zzf(i5));
        }
        zzabzVar2.zzn(iZzw2);
        while (i3 < zzactVar.size()) {
            zzabzVar2.zzm(zzactVar.zzf(i3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzx(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzact)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzd(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzabzVar.zzn(i4);
            while (i3 < list.size()) {
                zzabzVar.zzo(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzact zzactVar = (zzact) list;
        if (!z) {
            while (i3 < zzactVar.size()) {
                this.zza.zzd(i2, zzactVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzactVar.size(); i7++) {
            zzactVar.zzf(i7);
            i6 += 4;
        }
        zzabzVar2.zzn(i6);
        while (i3 < zzactVar.size()) {
            zzabzVar2.zzo(zzactVar.zzf(i3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzy(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzadm)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zze(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int iZzw = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzw += zzabz.zzw(((Long) list.get(i4)).longValue());
            }
            zzabzVar.zzn(iZzw);
            while (i3 < list.size()) {
                zzabzVar.zzp(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzadm zzadmVar = (zzadm) list;
        if (!z) {
            while (i3 < zzadmVar.size()) {
                this.zza.zze(i2, zzadmVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int iZzw2 = 0;
        for (int i5 = 0; i5 < zzadmVar.size(); i5++) {
            iZzw2 += zzabz.zzw(zzadmVar.zzd(i5));
        }
        zzabzVar2.zzn(iZzw2);
        while (i3 < zzadmVar.size()) {
            zzabzVar2.zzp(zzadmVar.zzd(i3));
            i3++;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafk
    public final void zzz(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzadm)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zze(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzabz zzabzVar = this.zza;
            zzabzVar.zza(i2, 2);
            int iZzw = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzw += zzabz.zzw(((Long) list.get(i4)).longValue());
            }
            zzabzVar.zzn(iZzw);
            while (i3 < list.size()) {
                zzabzVar.zzp(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzadm zzadmVar = (zzadm) list;
        if (!z) {
            while (i3 < zzadmVar.size()) {
                this.zza.zze(i2, zzadmVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzabz zzabzVar2 = this.zza;
        zzabzVar2.zza(i2, 2);
        int iZzw2 = 0;
        for (int i5 = 0; i5 < zzadmVar.size(); i5++) {
            iZzw2 += zzabz.zzw(zzadmVar.zzd(i5));
        }
        zzabzVar2.zzn(iZzw2);
        while (i3 < zzadmVar.size()) {
            zzabzVar2.zzp(zzadmVar.zzd(i3));
            i3++;
        }
    }
}
