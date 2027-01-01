package defpackage;

import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzoh;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bac extends w9c {
    public final zzfw.zze g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zhc f327h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bac(zhc zhcVar, String str, int i2, zzfw.zze zzeVar) {
        super(str, i2);
        this.f327h = zhcVar;
        this.g = zzeVar;
    }

    @Override // defpackage.w9c
    public final int a() {
        return this.g.zza();
    }

    @Override // defpackage.w9c
    public final boolean e() {
        return false;
    }

    @Override // defpackage.w9c
    public final boolean f() {
        return true;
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
    public final boolean g(Long l, Long l2, zzgf.zzp zzpVar, boolean z) {
        boolean z2;
        boolean z3;
        zhc zhcVar = this.f327h;
        oec oecVar = (oec) zhcVar.b;
        boolean z4 = zzoh.zza() && oecVar.g.R(this.a, vbc.x0);
        zzfw.zze zzeVar = this.g;
        boolean zZzf = zzeVar.zzf();
        boolean zZzg = zzeVar.zzg();
        boolean zZzh = zzeVar.zzh();
        boolean z5 = zZzf || zZzg || zZzh;
        Boolean boolB = null;
        boolD = null;
        Boolean boolD = null;
        Boolean boolD2 = null;
        boolB = null;
        boolB = null;
        boolB = null;
        Boolean boolD3 = null;
        boolB = null;
        if (z && !z5) {
            zhcVar.zzj().o.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null);
            return true;
        }
        zzfw.zzc zzcVarZzb = zzeVar.zzb();
        boolean zZzf2 = zzcVarZzb.zzf();
        if (!zzpVar.zzk()) {
            z2 = true;
            z3 = false;
            if (zzpVar.zzi()) {
                if (zzcVarZzb.zzh()) {
                    double dZza = zzpVar.zza();
                    try {
                        boolD = w9c.d(new BigDecimal(dZza), zzcVarZzb.zzc(), Math.ulp(dZza));
                    } catch (NumberFormatException unused) {
                    }
                    boolB = w9c.b(boolD, zZzf2);
                } else {
                    zhcVar.zzj().j.b("No number filter for double property. property", oecVar.m.g(zzpVar.zzg()));
                }
            } else if (!zzpVar.zzm()) {
                zhcVar.zzj().j.b("User property has no value, property", oecVar.m.g(zzpVar.zzg()));
            } else if (zzcVarZzb.zzj()) {
                boolB = w9c.b(w9c.c(zzpVar.zzh(), zzcVarZzb.zzd(), zhcVar.zzj()), zZzf2);
            } else if (!zzcVarZzb.zzh()) {
                zhcVar.zzj().j.b("No string or number filter defined. property", oecVar.m.g(zzpVar.zzg()));
            } else if (ghc.s0(zzpVar.zzh())) {
                String strZzh = zzpVar.zzh();
                zzfw.zzd zzdVarZzc = zzcVarZzb.zzc();
                if (ghc.s0(strZzh)) {
                    try {
                        boolD3 = w9c.d(new BigDecimal(strZzh), zzdVarZzc, 0.0d);
                    } catch (NumberFormatException unused2) {
                    }
                }
                boolB = w9c.b(boolD3, zZzf2);
            } else {
                zhcVar.zzj().j.c("Invalid user property value for Numeric number filter. property, value", oecVar.m.g(zzpVar.zzg()), zzpVar.zzh());
            }
        } else if (zzcVarZzb.zzh()) {
            z2 = true;
            z3 = false;
            try {
                boolD2 = w9c.d(new BigDecimal(zzpVar.zzc()), zzcVarZzb.zzc(), 0.0d);
            } catch (NumberFormatException unused3) {
            }
            boolB = w9c.b(boolD2, zZzf2);
        } else {
            zhcVar.zzj().j.b("No number filter for long property. property", oecVar.m.g(zzpVar.zzg()));
            z2 = true;
            z3 = false;
        }
        zhcVar.zzj().o.b("Property filter result", boolB == null ? "null" : boolB);
        if (boolB == null) {
            return z3;
        }
        this.c = Boolean.TRUE;
        if (!zZzh || boolB.booleanValue()) {
            if (!z || zzeVar.zzf()) {
                this.d = boolB;
            }
            if (boolB.booleanValue() && z5 && zzpVar.zzl()) {
                long jZzd = zzpVar.zzd();
                if (l != null) {
                    jZzd = l.longValue();
                }
                if (z4 && zzeVar.zzf() && !zzeVar.zzg() && l2 != null) {
                    jZzd = l2.longValue();
                }
                if (zzeVar.zzg()) {
                    this.f = Long.valueOf(jZzd);
                } else {
                    this.e = Long.valueOf(jZzd);
                }
            }
        }
        return z2;
    }
}
