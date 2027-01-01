package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzpw implements zztb {
    private final zzpv zza;

    private zzpw(zzpv zzpvVar) {
        byte[] bArr = zzqs.zzb;
        this.zza = zzpvVar;
        zzpvVar.zze = this;
    }

    public static zzpw zza(zzpv zzpvVar) {
        Object obj = zzpvVar.zze;
        return obj != null ? (zzpw) obj : new zzpw(zzpvVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzA(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzl(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzpvVar.zzw(i4);
            while (i3 < list.size()) {
                zzpvVar.zzm(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i3 < zzreVar.size()) {
                this.zza.zzl(i2, zzreVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzreVar.size(); i7++) {
            zzreVar.zze(i7);
            i6 += 8;
        }
        zzpvVar2.zzw(i6);
        while (i3 < zzreVar.size()) {
            zzpvVar2.zzm(zzreVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzB(int i2, int i3) throws IOException {
        zzpv zzpvVar = this.zza;
        zzpvVar.zzv(i2, (i3 >> 31) ^ (i3 + i3));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzC(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzpv zzpvVar = this.zza;
                    int iIntValue = ((Integer) list.get(i3)).intValue();
                    zzpvVar.zzv(i2, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i3++;
                }
                return;
            }
            zzpv zzpvVar2 = this.zza;
            zzpvVar2.zzu(i2, 2);
            int iZzC = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue2 = ((Integer) list.get(i4)).intValue();
                iZzC += zzpv.zzC((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzpvVar2.zzw(iZzC);
            while (i3 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i3)).intValue();
                zzpvVar2.zzw((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i3++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i3 < zzqnVar.size()) {
                zzpv zzpvVar3 = this.zza;
                int iZze = zzqnVar.zze(i3);
                zzpvVar3.zzv(i2, (iZze >> 31) ^ (iZze + iZze));
                i3++;
            }
            return;
        }
        zzpv zzpvVar4 = this.zza;
        zzpvVar4.zzu(i2, 2);
        int iZzC2 = 0;
        for (int i5 = 0; i5 < zzqnVar.size(); i5++) {
            int iZze2 = zzqnVar.zze(i5);
            iZzC2 += zzpv.zzC((iZze2 >> 31) ^ (iZze2 + iZze2));
        }
        zzpvVar4.zzw(iZzC2);
        while (i3 < zzqnVar.size()) {
            int iZze3 = zzqnVar.zze(i3);
            zzpvVar4.zzw((iZze3 >> 31) ^ (iZze3 + iZze3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzD(int i2, long j) throws IOException {
        zzpv zzpvVar = this.zza;
        zzpvVar.zzx(i2, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzE(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzpv zzpvVar = this.zza;
                    long jLongValue = ((Long) list.get(i3)).longValue();
                    zzpvVar.zzx(i2, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i3++;
                }
                return;
            }
            zzpv zzpvVar2 = this.zza;
            zzpvVar2.zzu(i2, 2);
            int iZzD = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long jLongValue2 = ((Long) list.get(i4)).longValue();
                iZzD += zzpv.zzD((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzpvVar2.zzw(iZzD);
            while (i3 < list.size()) {
                long jLongValue3 = ((Long) list.get(i3)).longValue();
                zzpvVar2.zzy((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i3++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i3 < zzreVar.size()) {
                zzpv zzpvVar3 = this.zza;
                long jZze = zzreVar.zze(i3);
                zzpvVar3.zzx(i2, (jZze >> 63) ^ (jZze + jZze));
                i3++;
            }
            return;
        }
        zzpv zzpvVar4 = this.zza;
        zzpvVar4.zzu(i2, 2);
        int iZzD2 = 0;
        for (int i5 = 0; i5 < zzreVar.size(); i5++) {
            long jZze2 = zzreVar.zze(i5);
            iZzD2 += zzpv.zzD((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        zzpvVar4.zzw(iZzD2);
        while (i3 < zzreVar.size()) {
            long jZze3 = zzreVar.zze(i3);
            zzpvVar4.zzy((jZze3 >> 63) ^ (jZze3 + jZze3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzF(int i2, String str) throws IOException {
        this.zza.zzs(i2, str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzG(int i2, List list) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzrb)) {
            while (i3 < list.size()) {
                this.zza.zzs(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        zzrb zzrbVar = (zzrb) list;
        while (i3 < list.size()) {
            Object objZza = zzrbVar.zza();
            boolean z = objZza instanceof String;
            zzpv zzpvVar = this.zza;
            if (z) {
                zzpvVar.zzs(i2, (String) objZza);
            } else {
                zzpvVar.zzh(i2, (zzpm) objZza);
            }
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzH(int i2, int i3) throws IOException {
        this.zza.zzv(i2, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzI(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzv(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int iZzC = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzC += zzpv.zzC(((Integer) list.get(i4)).intValue());
            }
            zzpvVar.zzw(iZzC);
            while (i3 < list.size()) {
                zzpvVar.zzw(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i3 < zzqnVar.size()) {
                this.zza.zzv(i2, zzqnVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int iZzC2 = 0;
        for (int i5 = 0; i5 < zzqnVar.size(); i5++) {
            iZzC2 += zzpv.zzC(zzqnVar.zze(i5));
        }
        zzpvVar2.zzw(iZzC2);
        while (i3 < zzqnVar.size()) {
            zzpvVar2.zzw(zzqnVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzJ(int i2, long j) throws IOException {
        this.zza.zzx(i2, j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzK(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzx(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int iZzD = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzD += zzpv.zzD(((Long) list.get(i4)).longValue());
            }
            zzpvVar.zzw(iZzD);
            while (i3 < list.size()) {
                zzpvVar.zzy(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i3 < zzreVar.size()) {
                this.zza.zzx(i2, zzreVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int iZzD2 = 0;
        for (int i5 = 0; i5 < zzreVar.size(); i5++) {
            iZzD2 += zzpv.zzD(zzreVar.zze(i5));
        }
        zzpvVar2.zzw(iZzD2);
        while (i3 < zzreVar.size()) {
            zzpvVar2.zzy(zzreVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzb(int i2, boolean z) throws IOException {
        this.zza.zzK(i2, z);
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
    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzc(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzpd)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzK(i2, ((Boolean) list.get(i3)).booleanValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Boolean) list.get(i5)).getClass();
                i4++;
            }
            zzpvVar.zzw(i4);
            while (i3 < list.size()) {
                zzpvVar.zzJ(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
                i3++;
            }
            return;
        }
        zzpd zzpdVar = (zzpd) list;
        if (!z) {
            while (i3 < zzpdVar.size()) {
                this.zza.zzK(i2, zzpdVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzpdVar.size(); i7++) {
            zzpdVar.zze(i7);
            i6++;
        }
        zzpvVar2.zzw(i6);
        while (i3 < zzpdVar.size()) {
            zzpvVar2.zzJ(zzpdVar.zze(i3) ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzd(int i2, zzpm zzpmVar) throws IOException {
        this.zza.zzh(i2, zzpmVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zze(int i2, List list) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.zzh(i2, (zzpm) list.get(i3));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzf(int i2, double d) throws IOException {
        this.zza.zzl(i2, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzg(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzpx)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzl(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Double) list.get(i5)).getClass();
                i4 += 8;
            }
            zzpvVar.zzw(i4);
            while (i3 < list.size()) {
                zzpvVar.zzm(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        zzpx zzpxVar = (zzpx) list;
        if (!z) {
            while (i3 < zzpxVar.size()) {
                this.zza.zzl(i2, Double.doubleToRawLongBits(zzpxVar.zze(i3)));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzpxVar.size(); i7++) {
            zzpxVar.zze(i7);
            i6 += 8;
        }
        zzpvVar2.zzw(i6);
        while (i3 < zzpxVar.size()) {
            zzpvVar2.zzm(Double.doubleToRawLongBits(zzpxVar.zze(i3)));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzh(int i2, int i3) throws IOException {
        this.zza.zzn(i2, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzi(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzn(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int iZzD = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzD += zzpv.zzD(((Integer) list.get(i4)).intValue());
            }
            zzpvVar.zzw(iZzD);
            while (i3 < list.size()) {
                zzpvVar.zzo(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i3 < zzqnVar.size()) {
                this.zza.zzn(i2, zzqnVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int iZzD2 = 0;
        for (int i5 = 0; i5 < zzqnVar.size(); i5++) {
            iZzD2 += zzpv.zzD(zzqnVar.zze(i5));
        }
        zzpvVar2.zzw(iZzD2);
        while (i3 < zzqnVar.size()) {
            zzpvVar2.zzo(zzqnVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzj(int i2, int i3) throws IOException {
        this.zza.zzj(i2, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzk(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzpvVar.zzw(i4);
            while (i3 < list.size()) {
                zzpvVar.zzk(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i3 < zzqnVar.size()) {
                this.zza.zzj(i2, zzqnVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzqnVar.size(); i7++) {
            zzqnVar.zze(i7);
            i6 += 4;
        }
        zzpvVar2.zzw(i6);
        while (i3 < zzqnVar.size()) {
            zzpvVar2.zzk(zzqnVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzl(int i2, long j) throws IOException {
        this.zza.zzl(i2, j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzm(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzl(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzpvVar.zzw(i4);
            while (i3 < list.size()) {
                zzpvVar.zzm(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i3 < zzreVar.size()) {
                this.zza.zzl(i2, zzreVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzreVar.size(); i7++) {
            zzreVar.zze(i7);
            i6 += 8;
        }
        zzpvVar2.zzw(i6);
        while (i3 < zzreVar.size()) {
            zzpvVar2.zzm(zzreVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzn(int i2, float f) throws IOException {
        this.zza.zzj(i2, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzo(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzqh)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Float) list.get(i5)).getClass();
                i4 += 4;
            }
            zzpvVar.zzw(i4);
            while (i3 < list.size()) {
                zzpvVar.zzk(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        zzqh zzqhVar = (zzqh) list;
        if (!z) {
            while (i3 < zzqhVar.size()) {
                this.zza.zzj(i2, Float.floatToRawIntBits(zzqhVar.zze(i3)));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzqhVar.size(); i7++) {
            zzqhVar.zze(i7);
            i6 += 4;
        }
        zzpvVar2.zzw(i6);
        while (i3 < zzqhVar.size()) {
            zzpvVar2.zzk(Float.floatToRawIntBits(zzqhVar.zze(i3)));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzp(int i2, Object obj, zzsa zzsaVar) throws IOException {
        zzpv zzpvVar = this.zza;
        zzpvVar.zzu(i2, 3);
        zzsaVar.zzf((zzpa) obj, this);
        zzpvVar.zzu(i2, 4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzq(int i2, int i3) throws IOException {
        this.zza.zzn(i2, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzr(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzn(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int iZzD = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzD += zzpv.zzD(((Integer) list.get(i4)).intValue());
            }
            zzpvVar.zzw(iZzD);
            while (i3 < list.size()) {
                zzpvVar.zzo(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i3 < zzqnVar.size()) {
                this.zza.zzn(i2, zzqnVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int iZzD2 = 0;
        for (int i5 = 0; i5 < zzqnVar.size(); i5++) {
            iZzD2 += zzpv.zzD(zzqnVar.zze(i5));
        }
        zzpvVar2.zzw(iZzD2);
        while (i3 < zzqnVar.size()) {
            zzpvVar2.zzo(zzqnVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzs(int i2, long j) throws IOException {
        this.zza.zzx(i2, j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzt(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzre)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzx(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int iZzD = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzD += zzpv.zzD(((Long) list.get(i4)).longValue());
            }
            zzpvVar.zzw(iZzD);
            while (i3 < list.size()) {
                zzpvVar.zzy(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzre zzreVar = (zzre) list;
        if (!z) {
            while (i3 < zzreVar.size()) {
                this.zza.zzx(i2, zzreVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int iZzD2 = 0;
        for (int i5 = 0; i5 < zzreVar.size(); i5++) {
            iZzD2 += zzpv.zzD(zzreVar.zze(i5));
        }
        zzpvVar2.zzw(iZzD2);
        while (i3 < zzreVar.size()) {
            zzpvVar2.zzy(zzreVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzu(int i2, zzri zzriVar, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            zzpvVar.zzw(zzrj.zzb(zzriVar, entry.getKey(), entry.getValue()));
            Object key = entry.getKey();
            Object value = entry.getValue();
            zzqf.zzi(zzpvVar, zzriVar.zza, 1, key);
            zzqf.zzi(zzpvVar, zzriVar.zzb, 2, value);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzv(int i2, Object obj, zzsa zzsaVar) throws IOException {
        zzpv zzpvVar = this.zza;
        zzpa zzpaVar = (zzpa) obj;
        zzpvVar.zzu(i2, 2);
        zzpvVar.zzw(zzpaVar.zzj(zzsaVar));
        zzsaVar.zzf(zzpaVar, this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzw(int i2, Object obj) throws IOException {
        boolean z = obj instanceof zzpm;
        zzpv zzpvVar = this.zza;
        if (z) {
            zzpvVar.zzr(i2, (zzpm) obj);
        } else {
            zzpvVar.zzq(i2, (zzrq) obj);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzx(int i2, int i3) throws IOException {
        this.zza.zzj(i2, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzy(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzqn)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzpv zzpvVar = this.zza;
            zzpvVar.zzu(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzpvVar.zzw(i4);
            while (i3 < list.size()) {
                zzpvVar.zzk(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzqn zzqnVar = (zzqn) list;
        if (!z) {
            while (i3 < zzqnVar.size()) {
                this.zza.zzj(i2, zzqnVar.zze(i3));
                i3++;
            }
            return;
        }
        zzpv zzpvVar2 = this.zza;
        zzpvVar2.zzu(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzqnVar.size(); i7++) {
            zzqnVar.zze(i7);
            i6 += 4;
        }
        zzpvVar2.zzw(i6);
        while (i3 < zzqnVar.size()) {
            zzpvVar2.zzk(zzqnVar.zze(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztb
    public final void zzz(int i2, long j) throws IOException {
        this.zza.zzl(i2, j);
    }
}
