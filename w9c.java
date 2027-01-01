package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfw;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class w9c {
    public final String a;
    public final int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;

    public w9c(String str, int i2) {
        this.a = str;
        this.b = i2;
    }

    public static Boolean b(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean c(String str, zzfw.zzf zzfVar, odc odcVar) {
        List<String> listZzf;
        Preconditions.checkNotNull(zzfVar);
        if (str != null && zzfVar.zzj() && zzfVar.zzb() != zzfw.zzf.zza.UNKNOWN_MATCH_TYPE) {
            zzfw.zzf.zza zzaVarZzb = zzfVar.zzb();
            zzfw.zzf.zza zzaVar = zzfw.zzf.zza.IN_LIST;
            if (zzaVarZzb != zzaVar ? zzfVar.zzi() : zzfVar.zza() != 0) {
                zzfw.zzf.zza zzaVarZzb2 = zzfVar.zzb();
                boolean zZzg = zzfVar.zzg();
                String strZze = (zZzg || zzaVarZzb2 == zzfw.zzf.zza.REGEXP || zzaVarZzb2 == zzaVar) ? zzfVar.zze() : zzfVar.zze().toUpperCase(Locale.ENGLISH);
                if (zzfVar.zza() == 0) {
                    listZzf = null;
                } else {
                    listZzf = zzfVar.zzf();
                    if (!zZzg) {
                        ArrayList arrayList = new ArrayList(listZzf.size());
                        Iterator<String> it = listZzf.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                        }
                        listZzf = Collections.unmodifiableList(arrayList);
                    }
                }
                zzfw.zzf.zza zzaVar2 = zzfw.zzf.zza.REGEXP;
                String str2 = zzaVarZzb2 == zzaVar2 ? strZze : null;
                if (zzaVarZzb2 != zzfw.zzf.zza.IN_LIST ? strZze != null : listZzf != null && !listZzf.isEmpty()) {
                    if (!zZzg && zzaVarZzb2 != zzaVar2) {
                        str = str.toUpperCase(Locale.ENGLISH);
                    }
                    switch (xhc.a[zzaVarZzb2.ordinal()]) {
                        case 1:
                            if (str2 != null) {
                                try {
                                    return Boolean.valueOf(Pattern.compile(str2, zZzg ? 0 : 66).matcher(str).matches());
                                } catch (PatternSyntaxException unused) {
                                    odcVar.j.b("Invalid regular expression in REGEXP audience filter. expression", str2);
                                }
                            }
                            break;
                        case 2:
                            return Boolean.valueOf(str.startsWith(strZze));
                        case 3:
                            return Boolean.valueOf(str.endsWith(strZze));
                        case 4:
                            return Boolean.valueOf(str.contains(strZze));
                        case 5:
                            return Boolean.valueOf(str.equals(strZze));
                        case 6:
                            if (listZzf != null) {
                                return Boolean.valueOf(listZzf.contains(str));
                            }
                            break;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    public static Boolean d(BigDecimal bigDecimal, zzfw.zzd zzdVar, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i2;
        boolean z;
        Preconditions.checkNotNull(zzdVar);
        if (zzdVar.zzh() && zzdVar.zza() != zzfw.zzd.zza.UNKNOWN_COMPARISON_TYPE) {
            zzfw.zzd.zza zzaVarZza = zzdVar.zza();
            zzfw.zzd.zza zzaVar = zzfw.zzd.zza.BETWEEN;
            if (zzaVarZza != zzaVar ? zzdVar.zzi() : zzdVar.zzl() && zzdVar.zzk()) {
                zzfw.zzd.zza zzaVarZza2 = zzdVar.zza();
                try {
                    if (zzdVar.zza() == zzaVar) {
                        if (ghc.s0(zzdVar.zzf()) && ghc.s0(zzdVar.zze())) {
                            BigDecimal bigDecimal5 = new BigDecimal(zzdVar.zzf());
                            bigDecimal4 = new BigDecimal(zzdVar.zze());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (zzaVarZza2 == zzaVar ? bigDecimal2 != null : bigDecimal3 != null) {
                                i2 = xhc.b[zzaVarZza2.ordinal()];
                                z = false;
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        if (i2 != 3) {
                                            if (i2 == 4 && bigDecimal3 != null) {
                                                if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                                                    z = true;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        } else if (bigDecimal2 != null) {
                                            if (d == 0.0d) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                            }
                                            if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                                }
                            }
                        }
                    } else if (ghc.s0(zzdVar.zzd())) {
                        bigDecimal2 = new BigDecimal(zzdVar.zzd());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (zzaVarZza2 == zzaVar) {
                            i2 = xhc.b[zzaVarZza2.ordinal()];
                            z = false;
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        if (i2 == 4) {
                                            if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d == 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        } else {
                            i2 = xhc.b[zzaVarZza2.ordinal()];
                            z = false;
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        if (i2 == 4) {
                                            if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d == 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public abstract int a();

    public abstract boolean e();

    public abstract boolean f();
}
