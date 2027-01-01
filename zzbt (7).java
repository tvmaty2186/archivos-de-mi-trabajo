package com.google.android.gms.internal.measurement;

import com.google.android.gms.ads.AdError;
import defpackage.do3;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m53;
import defpackage.zg0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbt extends zzay {
    public zzbt() {
        this.zza.add(zzbv.ASSIGN);
        this.zza.add(zzbv.CONST);
        this.zza.add(zzbv.CREATE_ARRAY);
        this.zza.add(zzbv.CREATE_OBJECT);
        this.zza.add(zzbv.EXPRESSION_LIST);
        this.zza.add(zzbv.GET);
        this.zza.add(zzbv.GET_INDEX);
        this.zza.add(zzbv.GET_PROPERTY);
        this.zza.add(zzbv.NULL);
        this.zza.add(zzbv.SET_PROPERTY);
        this.zza.add(zzbv.TYPEOF);
        this.zza.add(zzbv.UNDEFINED);
        this.zza.add(zzbv.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.zzay
    public final zzaq zza(String str, zzh zzhVar, List<zzaq> list) {
        String str2;
        int i2 = 0;
        switch (zzbs.zza[zzg.zza(str).ordinal()]) {
            case 1:
                zzg.zza(zzbv.ASSIGN, 2, list);
                zzaq zzaqVarZza = zzhVar.zza(list.get(0));
                if (!(zzaqVarZza instanceof zzas)) {
                    zg0.p(jl5.h("Expected string for assign var. got ", zzaqVarZza.getClass().getCanonicalName()));
                    return null;
                }
                if (!zzhVar.zzb(zzaqVarZza.zzf())) {
                    zg0.p(jl5.h("Attempting to assign undefined value ", zzaqVarZza.zzf()));
                    return null;
                }
                zzaq zzaqVarZza2 = zzhVar.zza(list.get(1));
                zzhVar.zzc(zzaqVarZza.zzf(), zzaqVarZza2);
                return zzaqVarZza2;
            case 2:
                zzg.zzb(zzbv.CONST, 2, list);
                if (list.size() % 2 != 0) {
                    zg0.p(dv9.h("CONST requires an even number of arguments, found ", list.size()));
                    return null;
                }
                while (true) {
                    if (i2 >= list.size() - 1) {
                        return zzaq.zzc;
                    }
                    zzaq zzaqVarZza3 = zzhVar.zza(list.get(i2));
                    if (!(zzaqVarZza3 instanceof zzas)) {
                        zg0.p(jl5.h("Expected string for const name. got ", zzaqVarZza3.getClass().getCanonicalName()));
                        return null;
                    }
                    zzhVar.zzb(zzaqVarZza3.zzf(), zzhVar.zza(list.get(i2 + 1)));
                    i2 += 2;
                }
                break;
            case 3:
                if (list.isEmpty()) {
                    return new zzaf();
                }
                zzaf zzafVar = new zzaf();
                Iterator<zzaq> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        return zzafVar;
                    }
                    zzaq zzaqVarZza4 = zzhVar.zza(it.next());
                    if (zzaqVarZza4 instanceof zzaj) {
                        j2b.h("Failed to evaluate array element");
                        return null;
                    }
                    zzafVar.zzb(i2, zzaqVarZza4);
                    i2++;
                }
                break;
            case 4:
                if (list.isEmpty()) {
                    return new zzap();
                }
                if (list.size() % 2 != 0) {
                    zg0.p(dv9.h("CREATE_OBJECT requires an even number of arguments, found ", list.size()));
                    return null;
                }
                zzap zzapVar = new zzap();
                while (true) {
                    if (i2 >= list.size() - 1) {
                        return zzapVar;
                    }
                    zzaq zzaqVarZza5 = zzhVar.zza(list.get(i2));
                    zzaq zzaqVarZza6 = zzhVar.zza(list.get(i2 + 1));
                    if ((zzaqVarZza5 instanceof zzaj) || (zzaqVarZza6 instanceof zzaj)) {
                        j2b.h("Failed to evaluate map entry");
                        return null;
                    }
                    zzapVar.zza(zzaqVarZza5.zzf(), zzaqVarZza6);
                    i2 += 2;
                }
                break;
            case 5:
                zzg.zzb(zzbv.EXPRESSION_LIST, 1, list);
                zzaq zzaqVarZza7 = zzaq.zzc;
                while (true) {
                    if (i2 >= list.size()) {
                        return zzaqVarZza7;
                    }
                    zzaqVarZza7 = zzhVar.zza(list.get(i2));
                    if (zzaqVarZza7 instanceof zzaj) {
                        j2b.h("ControlValue cannot be in an expression list");
                        return null;
                    }
                    i2++;
                }
                break;
            case 6:
                zzg.zza(zzbv.GET, 1, list);
                zzaq zzaqVarZza8 = zzhVar.zza(list.get(0));
                if (zzaqVarZza8 instanceof zzas) {
                    return zzhVar.zza(zzaqVarZza8.zzf());
                }
                zg0.p(jl5.h("Expected string for get var. got ", zzaqVarZza8.getClass().getCanonicalName()));
                return null;
            case 7:
            case 8:
                zzg.zza(zzbv.GET_PROPERTY, 2, list);
                zzaq zzaqVarZza9 = zzhVar.zza(list.get(0));
                zzaq zzaqVarZza10 = zzhVar.zza(list.get(1));
                if ((zzaqVarZza9 instanceof zzaf) && zzg.zzb(zzaqVarZza10)) {
                    return ((zzaf) zzaqVarZza9).zza(zzaqVarZza10.zze().intValue());
                }
                if (zzaqVarZza9 instanceof zzak) {
                    return ((zzak) zzaqVarZza9).zza(zzaqVarZza10.zzf());
                }
                if (zzaqVarZza9 instanceof zzas) {
                    if ("length".equals(zzaqVarZza10.zzf())) {
                        return new zzai(Double.valueOf(zzaqVarZza9.zzf().length()));
                    }
                    if (zzg.zzb(zzaqVarZza10) && zzaqVarZza10.zze().doubleValue() < zzaqVarZza9.zzf().length()) {
                        return new zzas(String.valueOf(zzaqVarZza9.zzf().charAt(zzaqVarZza10.zze().intValue())));
                    }
                }
                return zzaq.zzc;
            case 9:
                zzg.zza(zzbv.NULL, 0, list);
                return zzaq.zzd;
            case 10:
                zzg.zza(zzbv.SET_PROPERTY, 3, list);
                zzaq zzaqVarZza11 = zzhVar.zza(list.get(0));
                zzaq zzaqVarZza12 = zzhVar.zza(list.get(1));
                zzaq zzaqVarZza13 = zzhVar.zza(list.get(2));
                if (zzaqVarZza11 == zzaq.zzc || zzaqVarZza11 == zzaq.zzd) {
                    j2b.h(do3.j("Can't set property ", zzaqVarZza12.zzf(), " of ", zzaqVarZza11.zzf()));
                    return null;
                }
                if ((zzaqVarZza11 instanceof zzaf) && (zzaqVarZza12 instanceof zzai)) {
                    ((zzaf) zzaqVarZza11).zzb(zzaqVarZza12.zze().intValue(), zzaqVarZza13);
                    return zzaqVarZza13;
                }
                if (zzaqVarZza11 instanceof zzak) {
                    ((zzak) zzaqVarZza11).zza(zzaqVarZza12.zzf(), zzaqVarZza13);
                }
                return zzaqVarZza13;
            case 11:
                zzg.zza(zzbv.TYPEOF, 1, list);
                zzaq zzaqVarZza14 = zzhVar.zza(list.get(0));
                if (zzaqVarZza14 instanceof zzax) {
                    str2 = AdError.UNDEFINED_DOMAIN;
                } else if (zzaqVarZza14 instanceof zzag) {
                    str2 = "boolean";
                } else if (zzaqVarZza14 instanceof zzai) {
                    str2 = "number";
                } else if (zzaqVarZza14 instanceof zzas) {
                    str2 = "string";
                } else if (zzaqVarZza14 instanceof zzar) {
                    str2 = "function";
                } else {
                    if ((zzaqVarZza14 instanceof zzat) || (zzaqVarZza14 instanceof zzaj)) {
                        m53.j("Unsupported value type %s in typeof", new Object[]{zzaqVarZza14});
                        return null;
                    }
                    str2 = "object";
                }
                return new zzas(str2);
            case 12:
                zzg.zza(zzbv.UNDEFINED, 0, list);
                return zzaq.zzc;
            case 13:
                zzg.zzb(zzbv.VAR, 1, list);
                Iterator<zzaq> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        return zzaq.zzc;
                    }
                    zzaq zzaqVarZza15 = zzhVar.zza(it2.next());
                    if (!(zzaqVarZza15 instanceof zzas)) {
                        zg0.p(jl5.h("Expected string for var name. got ", zzaqVarZza15.getClass().getCanonicalName()));
                        return null;
                    }
                    zzhVar.zza(zzaqVarZza15.zzf(), zzaq.zzc);
                }
                break;
            default:
                return zza(str);
        }
    }
}
