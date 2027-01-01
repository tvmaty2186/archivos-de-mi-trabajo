package com.google.android.gms.internal.measurement;

import defpackage.jl5;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbc extends zzay {
    public zzbc() {
        this.zza.add(zzbv.APPLY);
        this.zza.add(zzbv.BLOCK);
        this.zza.add(zzbv.BREAK);
        this.zza.add(zzbv.CASE);
        this.zza.add(zzbv.DEFAULT);
        this.zza.add(zzbv.CONTINUE);
        this.zza.add(zzbv.DEFINE_FUNCTION);
        this.zza.add(zzbv.FN);
        this.zza.add(zzbv.IF);
        this.zza.add(zzbv.QUOTE);
        this.zza.add(zzbv.RETURN);
        this.zza.add(zzbv.SWITCH);
        this.zza.add(zzbv.TERNARY);
    }

    @Override // com.google.android.gms.internal.measurement.zzay
    public final zzaq zza(String str, zzh zzhVar, List<zzaq> list) {
        zzaq zzaqVarZza;
        int i2 = 0;
        switch (zzbf.zza[zzg.zza(str).ordinal()]) {
            case 1:
                zzg.zza(zzbv.APPLY, 3, list);
                zzaq zzaqVarZza2 = zzhVar.zza(list.get(0));
                String strZzf = zzhVar.zza(list.get(1)).zzf();
                zzaq zzaqVarZza3 = zzhVar.zza(list.get(2));
                if (!(zzaqVarZza3 instanceof zzaf)) {
                    zg0.p(jl5.h("Function arguments for Apply are not a list found ", zzaqVarZza3.getClass().getCanonicalName()));
                    return null;
                }
                if (!strZzf.isEmpty()) {
                    return zzaqVarZza2.zza(strZzf, zzhVar, ((zzaf) zzaqVarZza3).zzi());
                }
                zg0.p("Function name for apply is undefined");
                return null;
            case 2:
                return zzhVar.zza().zza(new zzaf(list));
            case 3:
                zzg.zza(zzbv.BREAK, 0, list);
                return zzaq.zzf;
            case 4:
            case 5:
                if (!list.isEmpty()) {
                    zzaq zzaqVarZza4 = zzhVar.zza(list.get(0));
                    if (zzaqVarZza4 instanceof zzaf) {
                        return zzhVar.zza((zzaf) zzaqVarZza4);
                    }
                }
                return zzaq.zzc;
            case 6:
                zzg.zza(zzbv.BREAK, 0, list);
                return zzaq.zze;
            case 7:
                zzg.zzb(zzbv.DEFINE_FUNCTION, 2, list);
                zzar zzarVar = (zzar) zza(zzhVar, list);
                if (zzarVar.zza() == null) {
                    zzhVar.zzc("", zzarVar);
                    return zzarVar;
                }
                zzhVar.zzc(zzarVar.zza(), zzarVar);
                return zzarVar;
            case 8:
                return zza(zzhVar, list);
            case 9:
                zzg.zzb(zzbv.IF, 2, list);
                zzaq zzaqVarZza5 = zzhVar.zza(list.get(0));
                zzaq zzaqVarZza6 = zzhVar.zza(list.get(1));
                zzaq zzaqVarZza7 = list.size() > 2 ? zzhVar.zza(list.get(2)) : null;
                zzaq zzaqVar = zzaq.zzc;
                if (zzaqVarZza5.zzd().booleanValue()) {
                    zzaqVarZza = zzhVar.zza((zzaf) zzaqVarZza6);
                } else {
                    zzaqVarZza = zzaqVarZza7 != null ? zzhVar.zza((zzaf) zzaqVarZza7) : zzaqVar;
                }
                return zzaqVarZza instanceof zzaj ? zzaqVarZza : zzaqVar;
            case 10:
                return new zzaf(list);
            case 11:
                if (list.isEmpty()) {
                    return zzaq.zzg;
                }
                zzg.zza(zzbv.RETURN, 1, list);
                return new zzaj("return", zzhVar.zza(list.get(0)));
            case 12:
                zzg.zza(zzbv.SWITCH, 3, list);
                zzaq zzaqVarZza8 = zzhVar.zza(list.get(0));
                zzaq zzaqVarZza9 = zzhVar.zza(list.get(1));
                zzaq zzaqVarZza10 = zzhVar.zza(list.get(2));
                if (!(zzaqVarZza9 instanceof zzaf)) {
                    zg0.p("Malformed SWITCH statement, cases are not a list");
                    return null;
                }
                if (!(zzaqVarZza10 instanceof zzaf)) {
                    zg0.p("Malformed SWITCH statement, case statements are not a list");
                    return null;
                }
                zzaf zzafVar = (zzaf) zzaqVarZza9;
                zzaf zzafVar2 = (zzaf) zzaqVarZza10;
                boolean z = false;
                while (true) {
                    if (i2 >= zzafVar.zzb()) {
                        if (zzafVar.zzb() + 1 != zzafVar2.zzb()) {
                            break;
                        }
                        zzaq zzaqVarZza11 = zzhVar.zza(zzafVar2.zza(zzafVar.zzb()));
                        if (!(zzaqVarZza11 instanceof zzaj)) {
                            break;
                        }
                        String strZzb = ((zzaj) zzaqVarZza11).zzb();
                        if (!strZzb.equals("return") && !strZzb.equals("continue")) {
                            break;
                        }
                        return zzaqVarZza11;
                    }
                    if (z || zzaqVarZza8.equals(zzhVar.zza(zzafVar.zza(i2)))) {
                        zzaq zzaqVarZza12 = zzhVar.zza(zzafVar2.zza(i2));
                        if (zzaqVarZza12 instanceof zzaj) {
                            if (((zzaj) zzaqVarZza12).zzb().equals("break")) {
                                break;
                            }
                            return zzaqVarZza12;
                        }
                        z = true;
                    }
                    i2++;
                }
                return zzaq.zzc;
            case 13:
                zzg.zza(zzbv.TERNARY, 3, list);
                return zzhVar.zza(list.get(0)).zzd().booleanValue() ? zzhVar.zza(list.get(1)) : zzhVar.zza(list.get(2));
            default:
                return zza(str);
        }
    }

    private static zzaq zza(zzh zzhVar, List<zzaq> list) {
        zzg.zzb(zzbv.FN, 2, list);
        zzaq zzaqVarZza = zzhVar.zza(list.get(0));
        zzaq zzaqVarZza2 = zzhVar.zza(list.get(1));
        if (zzaqVarZza2 instanceof zzaf) {
            List<zzaq> listZzi = ((zzaf) zzaqVarZza2).zzi();
            List<zzaq> arrayList = new ArrayList<>();
            if (list.size() > 2) {
                arrayList = list.subList(2, list.size());
            }
            return new zzar(zzaqVarZza.zzf(), listZzi, arrayList, zzhVar);
        }
        zg0.p(jl5.h("FN requires an ArrayValue of parameter names found ", zzaqVarZza2.getClass().getCanonicalName()));
        return null;
    }
}
