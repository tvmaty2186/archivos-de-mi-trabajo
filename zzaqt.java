package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaqt {
    private final zzaia zza;
    private boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    public zzaqt(zzaia zzaiaVar) {
        this.zza = zzaiaVar;
    }

    public final void zza() {
        this.zzb = false;
        this.zzc = false;
        this.zzd = false;
        this.zze = -1;
    }

    public final void zzb(int i2, long j) {
        boolean z;
        this.zze = i2;
        this.zzd = false;
        if (i2 == 182) {
            z = true;
        } else if (i2 == 179) {
            i2 = 179;
            z = true;
        } else {
            z = false;
        }
        this.zzb = z;
        this.zzc = i2 == 182;
        this.zzf = 0;
        this.zzh = j;
    }

    public final void zzc(byte[] bArr, int i2, int i3) {
        if (this.zzc) {
            int i4 = this.zzf;
            int i5 = (i2 + 1) - i4;
            if (i5 >= i3) {
                this.zzf = (i3 - i2) + i4;
            } else {
                this.zzd = ((bArr[i5] & 192) >> 6) == 0;
                this.zzc = false;
            }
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
    public final void zzd(long j, int i2, boolean z) {
        zzgvz.zzh(this.zzh != C.TIME_UNSET);
        if (this.zze == 182 && z && this.zzb) {
            this.zza.zze(this.zzh, this.zzd ? 1 : 0, (int) (j - this.zzg), i2, null);
        }
        if (this.zze != 179) {
            this.zzg = j;
        }
    }
}
