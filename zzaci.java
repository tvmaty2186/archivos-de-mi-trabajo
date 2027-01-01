package com.google.android.gms.internal.pal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaci implements zzaga {
    private final zzach zza;

    private zzaci(zzach zzachVar) {
        zzadg.zzf(zzachVar, "output");
        this.zza = zzachVar;
        zzachVar.zza = this;
    }

    public static zzaci zza(zzach zzachVar) {
        zzaci zzaciVar = zzachVar.zza;
        return zzaciVar != null ? zzaciVar : new zzaci(zzachVar);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzA(int i2, int i3) throws IOException {
        this.zza.zzp(i2, (i3 >> 31) ^ (i3 + i3));
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzB(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                zzach zzachVar = this.zza;
                int iIntValue = ((Integer) list.get(i3)).intValue();
                zzachVar.zzp(i2, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int iZzA = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            iZzA += zzach.zzA((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.zza.zzq(iZzA);
        while (i3 < list.size()) {
            zzach zzachVar2 = this.zza;
            int iIntValue3 = ((Integer) list.get(i3)).intValue();
            zzachVar2.zzq((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzC(int i2, long j) throws IOException {
        this.zza.zzr(i2, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzD(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                zzach zzachVar = this.zza;
                long jLongValue = ((Long) list.get(i3)).longValue();
                zzachVar.zzr(i2, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int iZzB = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long jLongValue2 = ((Long) list.get(i4)).longValue();
            iZzB += zzach.zzB((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.zza.zzq(iZzB);
        while (i3 < list.size()) {
            zzach zzachVar2 = this.zza;
            long jLongValue3 = ((Long) list.get(i3)).longValue();
            zzachVar2.zzs((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    @Deprecated
    public final void zzE(int i2) throws IOException {
        this.zza.zzo(i2, 3);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzF(int i2, String str) throws IOException {
        this.zza.zzm(i2, str);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzG(int i2, List list) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzadn)) {
            while (i3 < list.size()) {
                this.zza.zzm(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        zzadn zzadnVar = (zzadn) list;
        while (i3 < list.size()) {
            Object objZzf = zzadnVar.zzf(i3);
            boolean z = objZzf instanceof String;
            zzach zzachVar = this.zza;
            if (z) {
                zzachVar.zzm(i2, (String) objZzf);
            } else {
                zzachVar.zze(i2, (zzaby) objZzf);
            }
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzH(int i2, int i3) throws IOException {
        this.zza.zzp(i2, i3);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzI(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzp(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int iZzA = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzA += zzach.zzA(((Integer) list.get(i4)).intValue());
        }
        this.zza.zzq(iZzA);
        while (i3 < list.size()) {
            this.zza.zzq(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzJ(int i2, long j) throws IOException {
        this.zza.zzr(i2, j);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzK(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzr(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int iZzB = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzB += zzach.zzB(((Long) list.get(i4)).longValue());
        }
        this.zza.zzq(iZzB);
        while (i3 < list.size()) {
            this.zza.zzs(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzb(int i2, boolean z) throws IOException {
        this.zza.zzd(i2, z);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzc(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzd(i2, ((Boolean) list.get(i3)).booleanValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Boolean) list.get(i5)).getClass();
            i4++;
        }
        this.zza.zzq(i4);
        while (i3 < list.size()) {
            this.zza.zzb(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzd(int i2, zzaby zzabyVar) throws IOException {
        this.zza.zze(i2, zzabyVar);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zze(int i2, List list) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.zze(i2, (zzaby) list.get(i3));
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzf(int i2, double d) throws IOException {
        this.zza.zzh(i2, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzg(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzh(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Double) list.get(i5)).getClass();
            i4 += 8;
        }
        this.zza.zzq(i4);
        while (i3 < list.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    @Deprecated
    public final void zzh(int i2) throws IOException {
        this.zza.zzo(i2, 4);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzi(int i2, int i3) throws IOException {
        this.zza.zzj(i2, i3);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzj(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzj(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int iZzv = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzv += zzach.zzv(((Integer) list.get(i4)).intValue());
        }
        this.zza.zzq(iZzv);
        while (i3 < list.size()) {
            this.zza.zzk(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzk(int i2, int i3) throws IOException {
        this.zza.zzf(i2, i3);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzl(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzf(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).getClass();
            i4 += 4;
        }
        this.zza.zzq(i4);
        while (i3 < list.size()) {
            this.zza.zzg(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzm(int i2, long j) throws IOException {
        this.zza.zzh(i2, j);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzn(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzh(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).getClass();
            i4 += 8;
        }
        this.zza.zzq(i4);
        while (i3 < list.size()) {
            this.zza.zzi(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzo(int i2, float f) throws IOException {
        this.zza.zzf(i2, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzp(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzf(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Float) list.get(i5)).getClass();
            i4 += 4;
        }
        this.zza.zzq(i4);
        while (i3 < list.size()) {
            this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzq(int i2, Object obj, zzaer zzaerVar) throws IOException {
        zzach zzachVar = this.zza;
        zzachVar.zzo(i2, 3);
        zzaerVar.zzj((zzaef) obj, zzachVar.zza);
        zzachVar.zzo(i2, 4);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzr(int i2, int i3) throws IOException {
        this.zza.zzj(i2, i3);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzs(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzj(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int iZzv = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzv += zzach.zzv(((Integer) list.get(i4)).intValue());
        }
        this.zza.zzq(iZzv);
        while (i3 < list.size()) {
            this.zza.zzk(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzt(int i2, long j) throws IOException {
        this.zza.zzr(i2, j);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzu(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzr(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int iZzB = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzB += zzach.zzB(((Long) list.get(i4)).longValue());
        }
        this.zza.zzq(iZzB);
        while (i3 < list.size()) {
            this.zza.zzs(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzv(int i2, Object obj, zzaer zzaerVar) throws IOException {
        Object obj2 = (zzaef) obj;
        zzace zzaceVar = (zzace) this.zza;
        zzaceVar.zzq((i2 << 3) | 2);
        zzabi zzabiVar = (zzabi) obj2;
        int iZzap = zzabiVar.zzap();
        if (iZzap == -1) {
            iZzap = zzaerVar.zza(zzabiVar);
            zzabiVar.zzar(iZzap);
        }
        zzaceVar.zzq(iZzap);
        zzaerVar.zzj(obj2, zzaceVar.zza);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzw(int i2, int i3) throws IOException {
        this.zza.zzf(i2, i3);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzx(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzf(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).getClass();
            i4 += 4;
        }
        this.zza.zzq(i4);
        while (i3 < list.size()) {
            this.zza.zzg(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzy(int i2, long j) throws IOException {
        this.zza.zzh(i2, j);
    }

    @Override // com.google.android.gms.internal.pal.zzaga
    public final void zzz(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                this.zza.zzh(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        this.zza.zzo(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).getClass();
            i4 += 8;
        }
        this.zza.zzq(i4);
        while (i3 < list.size()) {
            this.zza.zzi(((Long) list.get(i3)).longValue());
            i3++;
        }
    }
}
