package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqr implements zzaqp {
    private static final double[] zzc = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zza;
    private zzaia zzb;

    @Nullable
    private final zzash zzd;
    private final String zze;

    @Nullable
    private final zzey zzf;

    @Nullable
    private final zzarg zzg;
    private final boolean[] zzh = new boolean[4];
    private final zzaqq zzi = new zzaqq(128);
    private long zzj;
    private boolean zzk;
    private boolean zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private boolean zzq;
    private boolean zzr;

    public zzaqr(@Nullable zzash zzashVar, String str) {
        zzey zzeyVar;
        this.zzd = zzashVar;
        this.zze = str;
        if (zzashVar != null) {
            this.zzg = new zzarg(178, 128);
            zzeyVar = new zzey();
        } else {
            zzeyVar = null;
            this.zzg = null;
        }
        this.zzf = zzeyVar;
        this.zzn = C.TIME_UNSET;
        this.zzp = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        zzgv.zzj(this.zzh);
        this.zzi.zza();
        zzarg zzargVar = this.zzg;
        if (zzargVar != null) {
            zzargVar.zza();
        }
        this.zzj = 0L;
        this.zzk = false;
        this.zzn = C.TIME_UNSET;
        this.zzp = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zza = zzasdVar.zzc();
        this.zzb = zzagrVar.zzt(zzasdVar.zzb(), 2);
        zzash zzashVar = this.zzd;
        if (zzashVar != null) {
            zzashVar.zza(zzagrVar, zzasdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        this.zzn = j;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0102  */
    /* JADX WARN: Code duplicated, block: B:41:0x0131  */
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
    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        long j;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        long j2;
        double d;
        int i6;
        int i7;
        this.zzb.getClass();
        int iZzg = zzeyVar.zzg();
        int iZze = zzeyVar.zze();
        byte[] bArrZzi = zzeyVar.zzi();
        this.zzj += (long) zzeyVar.zzd();
        this.zzb.zzc(zzeyVar, zzeyVar.zzd());
        while (true) {
            int iZzi = zzgv.zzi(bArrZzi, iZzg, iZze, this.zzh);
            if (iZzi == iZze) {
                break;
            }
            int i8 = iZzi + 3;
            int i9 = zzeyVar.zzi()[i8] & 255;
            int i10 = iZzi - iZzg;
            if (!this.zzl) {
                if (i10 > 0) {
                    this.zzi.zzc(bArrZzi, iZzg, iZzi);
                }
                int i11 = i10 < 0 ? -i10 : 0;
                zzaqq zzaqqVar = this.zzi;
                if (zzaqqVar.zzb(i9, i11)) {
                    String str = this.zza;
                    str.getClass();
                    String str2 = this.zze;
                    byte[] bArrCopyOf = Arrays.copyOf(zzaqqVar.zzc, zzaqqVar.zza);
                    int i12 = bArrCopyOf[4] & 255;
                    byte b = bArrCopyOf[5];
                    int i13 = bArrCopyOf[6] & 255;
                    int i14 = (i12 << 4) | ((b & 255) >> 4);
                    int i15 = (bArrCopyOf[7] & 240) >> 4;
                    int i16 = ((b & 15) << 8) | i13;
                    if (i15 == 2) {
                        i3 = i16 * 4;
                        i4 = i14 * 3;
                    } else if (i15 != 3) {
                        if (i15 != 4) {
                            f = 1.0f;
                        } else {
                            i3 = i16 * Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
                            i4 = i14 * 100;
                        }
                        zzt zztVar = new zzt();
                        zztVar.zza(str);
                        zztVar.zzn(str2);
                        zztVar.zzo(MimeTypes.VIDEO_MPEG2);
                        zztVar.zzv(i14);
                        zztVar.zzw(i16);
                        zztVar.zzC(f);
                        zztVar.zzr(Collections.singletonList(bArrCopyOf));
                        zzv zzvVarZzQ = zztVar.zzQ();
                        i5 = (bArrCopyOf[7] & 15) - 1;
                        j2 = 0;
                        if (i5 >= 0 && i5 < 8) {
                            d = zzc[i5];
                            byte b2 = bArrCopyOf[zzaqqVar.zzb + 9];
                            i6 = (b2 & 96) >> 5;
                            i7 = b2 & 31;
                            if (i6 != i7) {
                                d *= (((double) i6) + 1.0d) / ((double) (i7 + 1));
                            }
                            j2 = (long) (1000000.0d / d);
                        }
                        Pair pairCreate = Pair.create(zzvVarZzQ, Long.valueOf(j2));
                        this.zzb.zzD((zzv) pairCreate.first);
                        this.zzm = ((Long) pairCreate.second).longValue();
                        this.zzl = true;
                    } else {
                        i3 = i16 * 16;
                        i4 = i14 * 9;
                    }
                    f = i3 / i4;
                    zzt zztVar2 = new zzt();
                    zztVar2.zza(str);
                    zztVar2.zzn(str2);
                    zztVar2.zzo(MimeTypes.VIDEO_MPEG2);
                    zztVar2.zzv(i14);
                    zztVar2.zzw(i16);
                    zztVar2.zzC(f);
                    zztVar2.zzr(Collections.singletonList(bArrCopyOf));
                    zzv zzvVarZzQ2 = zztVar2.zzQ();
                    i5 = (bArrCopyOf[7] & 15) - 1;
                    j2 = 0;
                    if (i5 >= 0) {
                        d = zzc[i5];
                        byte b3 = bArrCopyOf[zzaqqVar.zzb + 9];
                        i6 = (b3 & 96) >> 5;
                        i7 = b3 & 31;
                        if (i6 != i7) {
                            d *= (((double) i6) + 1.0d) / ((double) (i7 + 1));
                        }
                        j2 = (long) (1000000.0d / d);
                    }
                    Pair pairCreate2 = Pair.create(zzvVarZzQ2, Long.valueOf(j2));
                    this.zzb.zzD((zzv) pairCreate2.first);
                    this.zzm = ((Long) pairCreate2.second).longValue();
                    this.zzl = true;
                }
            }
            zzarg zzargVar = this.zzg;
            if (zzargVar != null) {
                if (i10 > 0) {
                    zzargVar.zzd(bArrZzi, iZzg, iZzi);
                    i2 = 0;
                } else {
                    i2 = -i10;
                }
                if (zzargVar.zze(i2)) {
                    int iZza = zzgv.zza(zzargVar.zza, zzargVar.zzb);
                    zzey zzeyVar2 = this.zzf;
                    String str3 = zzfq.zza;
                    zzeyVar2.zzb(zzargVar.zza, iZza);
                    this.zzd.zzb(this.zzp, zzeyVar2);
                }
                if (i9 == 178) {
                    if (zzeyVar.zzi()[iZzi + 2] == 1) {
                        zzargVar.zzc(178);
                    }
                    i9 = 178;
                }
            }
            if (i9 == 0 || i9 == 179) {
                int i17 = iZze - iZzi;
                if (this.zzr && this.zzl) {
                    j = -9223372036854775807L;
                    long j3 = this.zzp;
                    if (j3 != C.TIME_UNSET) {
                        boolean z3 = this.zzq;
                        int i18 = ((int) (this.zzj - this.zzo)) - i17;
                        zzaia zzaiaVar = this.zzb;
                        j = C.TIME_UNSET;
                        zzaiaVar.zze(j3, z3 ? 1 : 0, i18, i17, null);
                    }
                } else {
                    j = -9223372036854775807L;
                }
                if (!this.zzk || this.zzr) {
                    this.zzo = this.zzj - ((long) i17);
                    long j4 = this.zzn;
                    if (j4 == j) {
                        long j5 = this.zzp;
                        j4 = j5 != j ? j5 + this.zzm : j;
                    }
                    this.zzp = j4;
                    z = false;
                    this.zzq = false;
                    this.zzn = j;
                    z2 = true;
                    this.zzk = true;
                } else {
                    z2 = true;
                    z = false;
                }
                this.zzr = i9 == 0 ? z2 : z;
            } else if (i9 == 184) {
                this.zzq = true;
            }
            iZzg = i8;
            iZze = iZze;
        }
        if (!this.zzl) {
            this.zzi.zzc(bArrZzi, iZzg, iZze);
        }
        zzarg zzargVar2 = this.zzg;
        if (zzargVar2 != null) {
            zzargVar2.zzd(bArrZzi, iZzg, iZze);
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
    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        zzaia zzaiaVar = this.zzb;
        zzaiaVar.getClass();
        long j = this.zzp;
        if (j != C.TIME_UNSET) {
            boolean z = this.zzq;
            zzaiaVar.zze(j, z ? 1 : 0, (int) (this.zzj - this.zzo), 0, null);
        }
    }
}
