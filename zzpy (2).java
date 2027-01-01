package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.gha;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzpy {
    private final zzbd zza;
    private zzgzb zzb = zzgzb.zzi();
    private zzgze zzc = zzgze.zza();

    @Nullable
    private zzxt zzd;
    private zzxt zze;
    private zzxt zzf;

    public zzpy(zzbd zzbdVar) {
        this.zza = zzbdVar;
    }

    private final void zzj(zzbf zzbfVar) {
        zzgzb zzgzbVar;
        zzgzd zzgzdVar = new zzgzd();
        if (this.zzb.isEmpty()) {
            zzk(zzgzdVar, this.zze, zzbfVar);
            if (!Objects.equals(this.zzf, this.zze)) {
                zzk(zzgzdVar, this.zzf, zzbfVar);
            }
            if (!Objects.equals(this.zzd, this.zze) && !Objects.equals(this.zzd, this.zzf)) {
                zzk(zzgzdVar, this.zzd, zzbfVar);
            }
        } else {
            int i2 = 0;
            while (true) {
                int size = this.zzb.size();
                zzgzbVar = this.zzb;
                if (i2 >= size) {
                    break;
                }
                zzk(zzgzdVar, (zzxt) zzgzbVar.get(i2), zzbfVar);
                i2++;
            }
            if (!zzgzbVar.contains(this.zzd)) {
                zzk(zzgzdVar, this.zzd, zzbfVar);
            }
        }
        this.zzc = zzgzdVar.zzc();
    }

    private final void zzk(zzgzd zzgzdVar, @Nullable zzxt zzxtVar, zzbf zzbfVar) {
        if (zzxtVar == null) {
            return;
        }
        if (zzbfVar.zze(zzxtVar.zza) != -1) {
            zzgzdVar.zza(zzxtVar, zzbfVar);
            return;
        }
        zzbf zzbfVar2 = (zzbf) this.zzc.get(zzxtVar);
        if (zzbfVar2 != null) {
            zzgzdVar.zza(zzxtVar, zzbfVar2);
        }
    }

    @Nullable
    private static zzxt zzl(zzbb zzbbVar, zzgzb zzgzbVar, @Nullable zzxt zzxtVar, zzbd zzbdVar) {
        zzbf zzbfVarZzq = zzbbVar.zzq();
        int iZzr = zzbbVar.zzr();
        Object objZzf = zzbfVarZzq.zzg() ? null : zzbfVarZzq.zzf(iZzr);
        int iZzf = -1;
        if (!zzbbVar.zzx() && !zzbfVarZzq.zzg()) {
            iZzf = zzbfVarZzq.zzd(iZzr, zzbdVar, false).zzf(zzfq.zzt(zzbbVar.zzu()));
        }
        int i2 = iZzf;
        for (int i3 = 0; i3 < zzgzbVar.size(); i3++) {
            zzxt zzxtVar2 = (zzxt) zzgzbVar.get(i3);
            if (zzm(zzxtVar2, objZzf, zzbbVar.zzx(), zzbbVar.zzy(), zzbbVar.zzz(), i2)) {
                return zzxtVar2;
            }
        }
        if (zzgzbVar.isEmpty() && zzxtVar != null && zzm(zzxtVar, objZzf, zzbbVar.zzx(), zzbbVar.zzy(), zzbbVar.zzz(), i2)) {
            return zzxtVar;
        }
        return null;
    }

    private static boolean zzm(zzxt zzxtVar, @Nullable Object obj, boolean z, int i2, int i3, int i4) {
        if (!zzxtVar.zza.equals(obj)) {
            return false;
        }
        int i5 = zzxtVar.zzb;
        if (z) {
            return i5 == i2 && zzxtVar.zzc == i3;
        }
        return i5 == -1 && zzxtVar.zze == i4;
    }

    @Nullable
    public final zzxt zza() {
        return this.zzd;
    }

    @Nullable
    public final zzxt zzb() {
        return this.zze;
    }

    @Nullable
    public final zzxt zzc() {
        return this.zzf;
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
    @Nullable
    public final zzxt zzd() {
        Object next;
        Object objLast;
        if (this.zzb.isEmpty()) {
            return null;
        }
        List list = this.zzb;
        if (list != null) {
            if (list.isEmpty()) {
                gha.e();
                return null;
            }
            objLast = list.get(list.size() - 1);
        } else if (list instanceof SortedSet) {
            objLast = ((SortedSet) list).last();
        } else {
            Iterator it = list.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            objLast = next;
        }
        return (zzxt) objLast;
    }

    @Nullable
    public final zzbf zze(zzxt zzxtVar) {
        return (zzbf) this.zzc.get(zzxtVar);
    }

    public final void zzf(zzbb zzbbVar) {
        this.zzd = zzl(zzbbVar, this.zzb, this.zze, this.zza);
    }

    public final void zzg(zzbb zzbbVar) {
        this.zzd = zzl(zzbbVar, this.zzb, this.zze, this.zza);
        zzj(zzbbVar.zzq());
    }

    public final void zzh(List list, @Nullable zzxt zzxtVar, zzbb zzbbVar) {
        this.zzb = zzgzb.zzp(list);
        if (!list.isEmpty()) {
            this.zze = (zzxt) list.get(0);
            zzxtVar.getClass();
            this.zzf = zzxtVar;
        }
        if (this.zzd == null) {
            this.zzd = zzl(zzbbVar, this.zzb, this.zze, this.zza);
        }
        zzj(zzbbVar.zzq());
    }

    public final /* synthetic */ zzgzb zzi() {
        return this.zzb;
    }
}
