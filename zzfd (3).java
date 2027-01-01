package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfd implements zzit {
    private final zzfc zza;

    private zzfd(zzfc zzfcVar) {
        byte[] bArr = zzga.zzb;
        this.zza = zzfcVar;
        zzfcVar.zza = this;
    }

    public static zzfd zza(zzfc zzfcVar) {
        Object obj = zzfcVar.zza;
        return obj != null ? (zzfd) obj : new zzfd(zzfcVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzA(int i2, long j) throws IOException {
        this.zza.zzj(i2, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzB(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgp)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzfcVar.zzu(i4);
            while (i3 < list.size()) {
                zzfcVar.zzk(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzgp zzgpVar = (zzgp) list;
        if (!z) {
            while (i3 < zzgpVar.size()) {
                this.zza.zzj(i2, zzgpVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgpVar.size(); i7++) {
            zzgpVar.zze(i7);
            i6 += 8;
        }
        zzfcVar2.zzu(i6);
        while (i3 < zzgpVar.size()) {
            zzfcVar2.zzk(zzgpVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzC(int i2, int i3) throws IOException {
        zzfc zzfcVar = this.zza;
        zzfcVar.zzt(i2, (i3 >> 31) ^ (i3 + i3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzD(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzfv)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzfc zzfcVar = this.zza;
                    int iIntValue = ((Integer) list.get(i3)).intValue();
                    zzfcVar.zzt(i2, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i3++;
                }
                return;
            }
            zzfc zzfcVar2 = this.zza;
            zzfcVar2.zzs(i2, 2);
            int iZzy = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue2 = ((Integer) list.get(i4)).intValue();
                iZzy += zzfc.zzy((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzfcVar2.zzu(iZzy);
            while (i3 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i3)).intValue();
                zzfcVar2.zzu((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i3++;
            }
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        if (!z) {
            while (i3 < zzfvVar.size()) {
                zzfc zzfcVar3 = this.zza;
                int iZze = zzfvVar.zze(i3);
                zzfcVar3.zzt(i2, (iZze >> 31) ^ (iZze + iZze));
                i3++;
            }
            return;
        }
        zzfc zzfcVar4 = this.zza;
        zzfcVar4.zzs(i2, 2);
        int iZzy2 = 0;
        for (int i5 = 0; i5 < zzfvVar.size(); i5++) {
            int iZze2 = zzfvVar.zze(i5);
            iZzy2 += zzfc.zzy((iZze2 >> 31) ^ (iZze2 + iZze2));
        }
        zzfcVar4.zzu(iZzy2);
        while (i3 < zzfvVar.size()) {
            int iZze3 = zzfvVar.zze(i3);
            zzfcVar4.zzu((iZze3 >> 31) ^ (iZze3 + iZze3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzE(int i2, long j) throws IOException {
        zzfc zzfcVar = this.zza;
        zzfcVar.zzv(i2, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzF(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgp)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzfc zzfcVar = this.zza;
                    long jLongValue = ((Long) list.get(i3)).longValue();
                    zzfcVar.zzv(i2, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i3++;
                }
                return;
            }
            zzfc zzfcVar2 = this.zza;
            zzfcVar2.zzs(i2, 2);
            int iZzz = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long jLongValue2 = ((Long) list.get(i4)).longValue();
                iZzz += zzfc.zzz((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzfcVar2.zzu(iZzz);
            while (i3 < list.size()) {
                long jLongValue3 = ((Long) list.get(i3)).longValue();
                zzfcVar2.zzw((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i3++;
            }
            return;
        }
        zzgp zzgpVar = (zzgp) list;
        if (!z) {
            while (i3 < zzgpVar.size()) {
                zzfc zzfcVar3 = this.zza;
                long jZze = zzgpVar.zze(i3);
                zzfcVar3.zzv(i2, (jZze >> 63) ^ (jZze + jZze));
                i3++;
            }
            return;
        }
        zzfc zzfcVar4 = this.zza;
        zzfcVar4.zzs(i2, 2);
        int iZzz2 = 0;
        for (int i5 = 0; i5 < zzgpVar.size(); i5++) {
            long jZze2 = zzgpVar.zze(i5);
            iZzz2 += zzfc.zzz((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        zzfcVar4.zzu(iZzz2);
        while (i3 < zzgpVar.size()) {
            long jZze3 = zzgpVar.zze(i3);
            zzfcVar4.zzw((jZze3 >> 63) ^ (jZze3 + jZze3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    @Deprecated
    public final void zzG(int i2) throws IOException {
        this.zza.zzs(i2, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzH(int i2, String str) throws IOException {
        this.zza.zzq(i2, str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzI(int i2, List list) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgj)) {
            while (i3 < list.size()) {
                this.zza.zzq(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        zzgj zzgjVar = (zzgj) list;
        while (i3 < list.size()) {
            Object objZza = zzgjVar.zza();
            boolean z = objZza instanceof String;
            zzfc zzfcVar = this.zza;
            if (z) {
                zzfcVar.zzq(i2, (String) objZza);
            } else {
                zzfcVar.zzf(i2, (zzev) objZza);
            }
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzJ(int i2, int i3) throws IOException {
        this.zza.zzt(i2, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzK(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzfv)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzt(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int iZzy = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzy += zzfc.zzy(((Integer) list.get(i4)).intValue());
            }
            zzfcVar.zzu(iZzy);
            while (i3 < list.size()) {
                zzfcVar.zzu(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        if (!z) {
            while (i3 < zzfvVar.size()) {
                this.zza.zzt(i2, zzfvVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int iZzy2 = 0;
        for (int i5 = 0; i5 < zzfvVar.size(); i5++) {
            iZzy2 += zzfc.zzy(zzfvVar.zze(i5));
        }
        zzfcVar2.zzu(iZzy2);
        while (i3 < zzfvVar.size()) {
            zzfcVar2.zzu(zzfvVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzL(int i2, long j) throws IOException {
        this.zza.zzv(i2, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzM(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgp)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzv(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int iZzz = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzz += zzfc.zzz(((Long) list.get(i4)).longValue());
            }
            zzfcVar.zzu(iZzz);
            while (i3 < list.size()) {
                zzfcVar.zzw(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzgp zzgpVar = (zzgp) list;
        if (!z) {
            while (i3 < zzgpVar.size()) {
                this.zza.zzv(i2, zzgpVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int iZzz2 = 0;
        for (int i5 = 0; i5 < zzgpVar.size(); i5++) {
            iZzz2 += zzfc.zzz(zzgpVar.zze(i5));
        }
        zzfcVar2.zzu(iZzz2);
        while (i3 < zzgpVar.size()) {
            zzfcVar2.zzw(zzgpVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzb(int i2, boolean z) throws IOException {
        this.zza.zzd(i2, z);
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
    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzc(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzel)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzd(i2, ((Boolean) list.get(i3)).booleanValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Boolean) list.get(i5)).getClass();
                i4++;
            }
            zzfcVar.zzu(i4);
            while (i3 < list.size()) {
                zzfcVar.zzb(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
                i3++;
            }
            return;
        }
        zzel zzelVar = (zzel) list;
        if (!z) {
            while (i3 < zzelVar.size()) {
                this.zza.zzd(i2, zzelVar.zzf(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzelVar.size(); i7++) {
            zzelVar.zzf(i7);
            i6++;
        }
        zzfcVar2.zzu(i6);
        while (i3 < zzelVar.size()) {
            zzfcVar2.zzb(zzelVar.zzf(i3) ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzd(int i2, zzev zzevVar) throws IOException {
        this.zza.zzf(i2, zzevVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zze(int i2, List list) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.zzf(i2, (zzev) list.get(i3));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzf(int i2, double d) throws IOException {
        this.zza.zzj(i2, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzg(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzfe)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Double) list.get(i5)).getClass();
                i4 += 8;
            }
            zzfcVar.zzu(i4);
            while (i3 < list.size()) {
                zzfcVar.zzk(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        zzfe zzfeVar = (zzfe) list;
        if (!z) {
            while (i3 < zzfeVar.size()) {
                this.zza.zzj(i2, Double.doubleToRawLongBits(zzfeVar.zze(i3)));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzfeVar.size(); i7++) {
            zzfeVar.zze(i7);
            i6 += 8;
        }
        zzfcVar2.zzu(i6);
        while (i3 < zzfeVar.size()) {
            zzfcVar2.zzk(Double.doubleToRawLongBits(zzfeVar.zze(i3)));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    @Deprecated
    public final void zzh(int i2) throws IOException {
        this.zza.zzs(i2, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzi(int i2, int i3) throws IOException {
        this.zza.zzl(i2, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzj(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzfv)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzl(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int iZzz = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzz += zzfc.zzz(((Integer) list.get(i4)).intValue());
            }
            zzfcVar.zzu(iZzz);
            while (i3 < list.size()) {
                zzfcVar.zzm(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        if (!z) {
            while (i3 < zzfvVar.size()) {
                this.zza.zzl(i2, zzfvVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int iZzz2 = 0;
        for (int i5 = 0; i5 < zzfvVar.size(); i5++) {
            iZzz2 += zzfc.zzz(zzfvVar.zze(i5));
        }
        zzfcVar2.zzu(iZzz2);
        while (i3 < zzfvVar.size()) {
            zzfcVar2.zzm(zzfvVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzk(int i2, int i3) throws IOException {
        this.zza.zzh(i2, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzl(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzfv)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzh(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzfcVar.zzu(i4);
            while (i3 < list.size()) {
                zzfcVar.zzi(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        if (!z) {
            while (i3 < zzfvVar.size()) {
                this.zza.zzh(i2, zzfvVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzfvVar.size(); i7++) {
            zzfvVar.zze(i7);
            i6 += 4;
        }
        zzfcVar2.zzu(i6);
        while (i3 < zzfvVar.size()) {
            zzfcVar2.zzi(zzfvVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzm(int i2, long j) throws IOException {
        this.zza.zzj(i2, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzn(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgp)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzfcVar.zzu(i4);
            while (i3 < list.size()) {
                zzfcVar.zzk(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzgp zzgpVar = (zzgp) list;
        if (!z) {
            while (i3 < zzgpVar.size()) {
                this.zza.zzj(i2, zzgpVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgpVar.size(); i7++) {
            zzgpVar.zze(i7);
            i6 += 8;
        }
        zzfcVar2.zzu(i6);
        while (i3 < zzgpVar.size()) {
            zzfcVar2.zzk(zzgpVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzo(int i2, float f) throws IOException {
        this.zza.zzh(i2, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzp(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzfo)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzh(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Float) list.get(i5)).getClass();
                i4 += 4;
            }
            zzfcVar.zzu(i4);
            while (i3 < list.size()) {
                zzfcVar.zzi(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        zzfo zzfoVar = (zzfo) list;
        if (!z) {
            while (i3 < zzfoVar.size()) {
                this.zza.zzh(i2, Float.floatToRawIntBits(zzfoVar.zze(i3)));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzfoVar.size(); i7++) {
            zzfoVar.zze(i7);
            i6 += 4;
        }
        zzfcVar2.zzu(i6);
        while (i3 < zzfoVar.size()) {
            zzfcVar2.zzi(Float.floatToRawIntBits(zzfoVar.zze(i3)));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzq(int i2, Object obj, zzhl zzhlVar) throws IOException {
        zzfc zzfcVar = this.zza;
        zzfcVar.zzs(i2, 3);
        zzhlVar.zzi((zzeg) obj, this);
        zzfcVar.zzs(i2, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzr(int i2, int i3) throws IOException {
        this.zza.zzl(i2, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzs(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzfv)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzl(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int iZzz = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzz += zzfc.zzz(((Integer) list.get(i4)).intValue());
            }
            zzfcVar.zzu(iZzz);
            while (i3 < list.size()) {
                zzfcVar.zzm(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        if (!z) {
            while (i3 < zzfvVar.size()) {
                this.zza.zzl(i2, zzfvVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int iZzz2 = 0;
        for (int i5 = 0; i5 < zzfvVar.size(); i5++) {
            iZzz2 += zzfc.zzz(zzfvVar.zze(i5));
        }
        zzfcVar2.zzu(iZzz2);
        while (i3 < zzfvVar.size()) {
            zzfcVar2.zzm(zzfvVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzt(int i2, long j) throws IOException {
        this.zza.zzv(i2, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzu(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgp)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzv(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int iZzz = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzz += zzfc.zzz(((Long) list.get(i4)).longValue());
            }
            zzfcVar.zzu(iZzz);
            while (i3 < list.size()) {
                zzfcVar.zzw(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzgp zzgpVar = (zzgp) list;
        if (!z) {
            while (i3 < zzgpVar.size()) {
                this.zza.zzv(i2, zzgpVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int iZzz2 = 0;
        for (int i5 = 0; i5 < zzgpVar.size(); i5++) {
            iZzz2 += zzfc.zzz(zzgpVar.zze(i5));
        }
        zzfcVar2.zzu(iZzz2);
        while (i3 < zzgpVar.size()) {
            zzfcVar2.zzw(zzgpVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzv(int i2, zzgt zzgtVar, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            zzfcVar.zzu(zzgu.zzb(zzgtVar, entry.getKey(), entry.getValue()));
            zzgu.zze(zzfcVar, zzgtVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzw(int i2, Object obj, zzhl zzhlVar) throws IOException {
        zzfc zzfcVar = this.zza;
        zzeg zzegVar = (zzeg) obj;
        zzfcVar.zzs(i2, 2);
        zzfcVar.zzu(zzegVar.zzi(zzhlVar));
        zzhlVar.zzi(zzegVar, this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzx(int i2, Object obj) throws IOException {
        boolean z = obj instanceof zzev;
        zzfc zzfcVar = this.zza;
        if (z) {
            zzfcVar.zzp(i2, (zzev) obj);
        } else {
            zzfcVar.zzo(i2, (zzhb) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzy(int i2, int i3) throws IOException {
        this.zza.zzh(i2, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzit
    public final void zzz(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzfv)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzh(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzfc zzfcVar = this.zza;
            zzfcVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzfcVar.zzu(i4);
            while (i3 < list.size()) {
                zzfcVar.zzi(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        if (!z) {
            while (i3 < zzfvVar.size()) {
                this.zza.zzh(i2, zzfvVar.zze(i3));
                i3++;
            }
            return;
        }
        zzfc zzfcVar2 = this.zza;
        zzfcVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzfvVar.size(); i7++) {
            zzfvVar.zze(i7);
            i6 += 4;
        }
        zzfcVar2.zzu(i6);
        while (i3 < zzfvVar.size()) {
            zzfcVar2.zzi(zzfvVar.zze(i3));
            i3++;
        }
    }
}
