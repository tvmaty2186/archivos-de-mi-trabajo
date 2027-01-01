package defpackage;

import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzoh;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class z9c extends w9c {
    public final zzfw.zzb g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zhc f4712h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9c(zhc zhcVar, String str, int i2, zzfw.zzb zzbVar) {
        super(str, i2);
        this.f4712h = zhcVar;
        this.g = zzbVar;
    }

    @Override // defpackage.w9c
    public final int a() {
        return this.g.zzb();
    }

    @Override // defpackage.w9c
    public final boolean e() {
        return this.g.zzk();
    }

    @Override // defpackage.w9c
    public final boolean f() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0263  */
    /* JADX WARN: Code duplicated, block: B:108:0x0281  */
    /* JADX WARN: Code duplicated, block: B:110:0x028b  */
    /* JADX WARN: Code duplicated, block: B:113:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:134:0x0310  */
    /* JADX WARN: Code duplicated, block: B:137:0x031a  */
    /* JADX WARN: Code duplicated, block: B:139:0x031e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0324  */
    /* JADX WARN: Code duplicated, block: B:142:0x0333  */
    /* JADX WARN: Code duplicated, block: B:144:0x0339  */
    /* JADX WARN: Code duplicated, block: B:146:0x0341  */
    /* JADX WARN: Code duplicated, block: B:148:0x034b  */
    /* JADX WARN: Code duplicated, block: B:152:0x035a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0397  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:199:0x034d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0360 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x03ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x02db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0176  */
    /* JADX WARN: Code duplicated, block: B:69:0x0189  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab A[LOOP:1: B:67:0x0183->B:72:0x01ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x0204  */
    /* JADX WARN: Code duplicated, block: B:90:0x020d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0218  */
    /* JADX WARN: Code duplicated, block: B:99:0x024f  */
    public final boolean g(Long l, Long l2, zzgf.zzf zzfVar, long j, qbc qbcVar, boolean z) {
        HashSet hashSet;
        Iterator<zzfw.zzc> it;
        uy uyVar;
        Iterator<zzgf.zzh> it2;
        Iterator<zzfw.zzc> it3;
        boolean z2;
        Boolean bool;
        zzfw.zzc next;
        boolean z3;
        String strZze;
        Object obj;
        String str;
        zzfw.zzd zzdVarZzc;
        Boolean boolD;
        Boolean boolD2;
        Boolean boolD3;
        zzgf.zzh next2;
        Long lValueOf;
        Double dValueOf;
        zzfw.zzc next3;
        Boolean boolD4;
        zhc zhcVar = this.f4712h;
        oec oecVar = (oec) zhcVar.b;
        boolean zZza = zzoh.zza();
        String str2 = this.a;
        boolean z4 = false;
        boolean z5 = zZza && oecVar.g.R(str2, vbc.z0);
        zzfw.zzb zzbVar = this.g;
        long j2 = zzbVar.zzj() ? qbcVar.e : j;
        boolean zQ = zhcVar.zzj().Q(2);
        int i2 = this.b;
        if (zQ) {
            zhcVar.zzj().o.d("Evaluating filter. audience, filter, event", Integer.valueOf(i2), zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null, oecVar.m.c(zzbVar.zzf()));
            pdc pdcVar = zhcVar.zzj().o;
            ghc ghcVarJ = zhcVar.J();
            StringBuilder sbN = js1.n("\nevent_filter {\n");
            if (zzbVar.zzl()) {
                ghc.m0(sbN, 0, "filter_id", Integer.valueOf(zzbVar.zzb()));
            }
            ghc.m0(sbN, 0, "event_name", ((oec) ghcVarJ.b).m.c(zzbVar.zzf()));
            String strA0 = ghc.a0(zzbVar.zzh(), zzbVar.zzi(), zzbVar.zzj());
            if (!strA0.isEmpty()) {
                ghc.m0(sbN, 0, "filter_type", strA0);
            }
            if (zzbVar.zzk()) {
                ghc.l0(sbN, 1, "event_count_filter", zzbVar.zze());
            }
            if (zzbVar.zza() > 0) {
                sbN.append("  filters {\n");
                Iterator<zzfw.zzc> it4 = zzbVar.zzg().iterator();
                while (it4.hasNext()) {
                    ghcVarJ.k0(sbN, 2, it4.next());
                }
            }
            ghc.j0(sbN, 1);
            sbN.append("}\n}\n");
            pdcVar.b("Filter definition", sbN.toString());
        }
        if (!zzbVar.zzl() || zzbVar.zzb() > 256) {
            zhcVar.zzj().j.c("Invalid event filter ID. appId, id", odc.O(str2), String.valueOf(zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null));
            return false;
        }
        boolean z6 = zzbVar.zzh() || zzbVar.zzi() || zzbVar.zzj();
        if (z && !z6) {
            zhcVar.zzj().o.c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(i2), zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null);
            return true;
        }
        String strZzg = zzfVar.zzg();
        if (zzbVar.zzk()) {
            try {
                boolD4 = w9c.d(new BigDecimal(j2), zzbVar.zze(), 0.0d);
            } catch (NumberFormatException unused) {
                boolD4 = null;
            }
            if (boolD4 == null) {
                z2 = z4;
                bool = null;
            } else if (boolD4.booleanValue()) {
                hashSet = new HashSet();
                it = zzbVar.zzg().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (next3.zze().isEmpty()) {
                            zhcVar.zzj().j.b("null or empty param name in filter. event", oecVar.m.c(strZzg));
                        } else {
                            hashSet.add(next3.zze());
                        }
                    } else {
                        uyVar = new uy(0);
                        it2 = zzfVar.zzh().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (!hashSet.contains(next2.zzg())) {
                                    if (next2.zzl()) {
                                        String strZzg2 = next2.zzg();
                                        if (next2.zzl()) {
                                            lValueOf = Long.valueOf(next2.zzd());
                                        } else {
                                            lValueOf = null;
                                        }
                                        uyVar.put(strZzg2, lValueOf);
                                    } else if (next2.zzj()) {
                                        String strZzg3 = next2.zzg();
                                        if (next2.zzj()) {
                                            dValueOf = Double.valueOf(next2.zza());
                                        } else {
                                            dValueOf = null;
                                        }
                                        uyVar.put(strZzg3, dValueOf);
                                    } else if (next2.zzn()) {
                                        uyVar.put(next2.zzg(), next2.zzh());
                                    } else {
                                        zhcVar.zzj().j.c("Unknown value for param. event, param", oecVar.m.c(strZzg), oecVar.m.f(next2.zzg()));
                                    }
                                }
                            } else {
                                it3 = zzbVar.zzg().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        if (next.zzg() || !next.zzf()) {
                                            z3 = z4;
                                        } else {
                                            z3 = true;
                                        }
                                        strZze = next.zze();
                                        if (strZze.isEmpty()) {
                                            zhcVar.zzj().j.b("Event has empty param name. event", oecVar.m.c(strZzg));
                                        } else {
                                            obj = uyVar.get(strZze);
                                            z2 = z4;
                                            if (obj instanceof Long) {
                                                if (next.zzh()) {
                                                    try {
                                                        boolD3 = w9c.d(new BigDecimal(((Long) obj).longValue()), next.zzc(), 0.0d);
                                                    } catch (NumberFormatException unused2) {
                                                        boolD3 = null;
                                                    }
                                                    if (boolD3 == null) {
                                                        if (boolD3.booleanValue() == z3) {
                                                            bool = Boolean.FALSE;
                                                        } else {
                                                            z4 = z2;
                                                        }
                                                    }
                                                } else {
                                                    zhcVar.zzj().j.c("No number filter for long param. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                                }
                                                bool = null;
                                            } else if (obj instanceof Double) {
                                                if (next.zzh()) {
                                                    double dDoubleValue = ((Double) obj).doubleValue();
                                                    try {
                                                        boolD2 = w9c.d(new BigDecimal(dDoubleValue), next.zzc(), Math.ulp(dDoubleValue));
                                                    } catch (NumberFormatException unused3) {
                                                        boolD2 = null;
                                                    }
                                                    if (boolD2 == null) {
                                                        if (boolD2.booleanValue() == z3) {
                                                            bool = Boolean.FALSE;
                                                        } else {
                                                            z4 = z2;
                                                        }
                                                    }
                                                } else {
                                                    zhcVar.zzj().j.c("No number filter for double param. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                                }
                                                bool = null;
                                            } else if (obj instanceof String) {
                                                if (next.zzj()) {
                                                    boolD = w9c.c((String) obj, next.zzd(), zhcVar.zzj());
                                                } else {
                                                    if (next.zzh()) {
                                                        str = (String) obj;
                                                        if (ghc.s0(str)) {
                                                            zzdVarZzc = next.zzc();
                                                            if (ghc.s0(str)) {
                                                                try {
                                                                    boolD = w9c.d(new BigDecimal(str), zzdVarZzc, 0.0d);
                                                                } catch (NumberFormatException unused4) {
                                                                    boolD = null;
                                                                }
                                                            } else {
                                                                boolD = null;
                                                            }
                                                        } else {
                                                            zhcVar.zzj().j.c("Invalid param value for number filter. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                                        }
                                                    } else {
                                                        zhcVar.zzj().j.c("No filter for String param. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                                    }
                                                    bool = null;
                                                }
                                                if (boolD == null) {
                                                    bool = null;
                                                } else if (boolD.booleanValue() == z3) {
                                                    bool = Boolean.FALSE;
                                                } else {
                                                    z4 = z2;
                                                }
                                            } else if (obj == null) {
                                                zhcVar.zzj().o.c("Missing param for filter. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                                bool = Boolean.FALSE;
                                            } else {
                                                zhcVar.zzj().j.c("Unknown param type. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                                bool = null;
                                            }
                                        }
                                    } else {
                                        z2 = z4;
                                        bool = Boolean.TRUE;
                                    }
                                }
                            }
                        }
                    }
                    z2 = z4;
                    bool = null;
                }
            } else {
                bool = Boolean.FALSE;
                z2 = false;
            }
        } else {
            hashSet = new HashSet();
            it = zzbVar.zzg().iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    if (next3.zze().isEmpty()) {
                        zhcVar.zzj().j.b("null or empty param name in filter. event", oecVar.m.c(strZzg));
                    } else {
                        hashSet.add(next3.zze());
                    }
                } else {
                    uyVar = new uy(0);
                    it2 = zzfVar.zzh().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (!hashSet.contains(next2.zzg())) {
                                if (next2.zzl()) {
                                    String strZzg4 = next2.zzg();
                                    if (next2.zzl()) {
                                        lValueOf = Long.valueOf(next2.zzd());
                                    } else {
                                        lValueOf = null;
                                    }
                                    uyVar.put(strZzg4, lValueOf);
                                } else if (next2.zzj()) {
                                    String strZzg5 = next2.zzg();
                                    if (next2.zzj()) {
                                        dValueOf = Double.valueOf(next2.zza());
                                    } else {
                                        dValueOf = null;
                                    }
                                    uyVar.put(strZzg5, dValueOf);
                                } else if (next2.zzn()) {
                                    uyVar.put(next2.zzg(), next2.zzh());
                                } else {
                                    zhcVar.zzj().j.c("Unknown value for param. event, param", oecVar.m.c(strZzg), oecVar.m.f(next2.zzg()));
                                }
                            }
                        } else {
                            it3 = zzbVar.zzg().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (next.zzg()) {
                                        z3 = z4;
                                    } else {
                                        z3 = z4;
                                    }
                                    strZze = next.zze();
                                    if (strZze.isEmpty()) {
                                        zhcVar.zzj().j.b("Event has empty param name. event", oecVar.m.c(strZzg));
                                    } else {
                                        obj = uyVar.get(strZze);
                                        z2 = z4;
                                        if (obj instanceof Long) {
                                            if (next.zzh()) {
                                                zhcVar.zzj().j.c("No number filter for long param. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                            } else {
                                                boolD3 = w9c.d(new BigDecimal(((Long) obj).longValue()), next.zzc(), 0.0d);
                                                if (boolD3 == null) {
                                                    if (boolD3.booleanValue() == z3) {
                                                        bool = Boolean.FALSE;
                                                    } else {
                                                        z4 = z2;
                                                    }
                                                }
                                            }
                                            bool = null;
                                        } else if (obj instanceof Double) {
                                            if (next.zzh()) {
                                                zhcVar.zzj().j.c("No number filter for double param. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                            } else {
                                                double dDoubleValue2 = ((Double) obj).doubleValue();
                                                boolD2 = w9c.d(new BigDecimal(dDoubleValue2), next.zzc(), Math.ulp(dDoubleValue2));
                                                if (boolD2 == null) {
                                                    if (boolD2.booleanValue() == z3) {
                                                        bool = Boolean.FALSE;
                                                    } else {
                                                        z4 = z2;
                                                    }
                                                }
                                            }
                                            bool = null;
                                        } else if (obj instanceof String) {
                                            if (next.zzj()) {
                                                boolD = w9c.c((String) obj, next.zzd(), zhcVar.zzj());
                                            } else {
                                                if (next.zzh()) {
                                                    str = (String) obj;
                                                    if (ghc.s0(str)) {
                                                        zzdVarZzc = next.zzc();
                                                        if (ghc.s0(str)) {
                                                            boolD = null;
                                                        } else {
                                                            boolD = w9c.d(new BigDecimal(str), zzdVarZzc, 0.0d);
                                                        }
                                                    } else {
                                                        zhcVar.zzj().j.c("Invalid param value for number filter. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                                    }
                                                } else {
                                                    zhcVar.zzj().j.c("No filter for String param. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                                }
                                                bool = null;
                                            }
                                            if (boolD == null) {
                                                bool = null;
                                            } else if (boolD.booleanValue() == z3) {
                                                bool = Boolean.FALSE;
                                            } else {
                                                z4 = z2;
                                            }
                                        } else if (obj == null) {
                                            zhcVar.zzj().o.c("Missing param for filter. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                            bool = Boolean.FALSE;
                                        } else {
                                            zhcVar.zzj().j.c("Unknown param type. event, param", oecVar.m.c(strZzg), oecVar.m.f(strZze));
                                            bool = null;
                                        }
                                    }
                                } else {
                                    z2 = z4;
                                    bool = Boolean.TRUE;
                                }
                            }
                        }
                    }
                }
                z2 = z4;
                bool = null;
            }
        }
        zhcVar.zzj().o.b("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return z2;
        }
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.d = bool2;
        if (!z6 || !zzfVar.zzk()) {
            return true;
        }
        Long lValueOf2 = Long.valueOf(zzfVar.zzd());
        if (zzbVar.zzi()) {
            if (z5 && zzbVar.zzk()) {
                lValueOf2 = l;
            }
            this.f = lValueOf2;
            return true;
        }
        if (z5 && zzbVar.zzk()) {
            lValueOf2 = l2;
        }
        this.e = lValueOf2;
        return true;
    }
}
