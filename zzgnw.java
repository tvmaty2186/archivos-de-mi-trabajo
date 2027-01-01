package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import defpackage.zu5;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgnw implements zzgbs {
    private final Context zza;
    private final zzgrp zzb;
    private final String zzc;
    private final long zzd;
    private final long zze;

    public zzgnw(Context context, zzgfx zzgfxVar, zzgrp zzgrpVar) {
        this.zza = context;
        this.zzc = zzgfxVar.zzd();
        this.zzd = zzgfxVar.zzl();
        this.zze = zzgfxVar.zzm();
        this.zzb = zzgrpVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd A[Catch: InterruptedException -> 0x00cd, ClassCastException | ExecutionException | TimeoutException -> 0x00d4, TRY_LEAVE, TryCatch #8 {ClassCastException | ExecutionException | TimeoutException -> 0x00d4, InterruptedException -> 0x00cd, blocks: (B:51:0x00b3, B:53:0x00bd), top: B:80:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void zza(Map map) {
        String strZzd;
        String strZzd2;
        Long lValueOf;
        zu5 zu5Var;
        String str;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        map.put("v", this.zzc);
        map.put("t", new Throwable());
        long jZzg = -1;
        String str2 = null;
        try {
            zu5 zu5Var2 = (zu5) map.get("gs");
            if (zu5Var2 == null || (Build.VERSION.SDK_INT >= 31 && !zu5Var2.isDone())) {
                strZzd = "E";
                strZzd2 = null;
                lValueOf = null;
            } else {
                zzazk zzazkVar = (zzazk) zu5Var2.get(this.zzd, timeUnit);
                if (zzazkVar != null) {
                    if (zzazkVar.zzi()) {
                        zzbaa zzbaaVarZzj = zzazkVar.zzj();
                        String strZzB = zzbaaVarZzj.zze() ? zzbaaVarZzj.zzg().zzB(StandardCharsets.ISO_8859_1) : null;
                        try {
                            lValueOf = zzbaaVarZzj.zza() ? Long.valueOf(zzbaaVarZzj.zzb()) : null;
                            try {
                                strZzd2 = zzbaaVarZzj.zzc() ? zzbaaVarZzj.zzd() : null;
                                str2 = strZzB;
                            } catch (ClassCastException | ExecutionException | TimeoutException unused) {
                                strZzd2 = null;
                                str2 = strZzB;
                                strZzd = "E";
                                if (strZzd.equals("E")) {
                                    try {
                                        zu5Var = (zu5) map.get("ai");
                                        if (zu5Var != null) {
                                            str = (String) zu5Var.get(this.zze, timeUnit);
                                            if (!zzgwq.zzc(str)) {
                                                strZzd = str;
                                            }
                                        }
                                    } catch (ClassCastException | ExecutionException | TimeoutException unused2) {
                                    } catch (InterruptedException unused3) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                                map.put("int", strZzd);
                                if (str2 != null) {
                                    map.put("att", str2);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strZzd2 != null) {
                                    map.put("attkid", strZzd2);
                                }
                                map.put("gv", Long.valueOf(jZzg));
                            } catch (InterruptedException unused4) {
                                strZzd2 = null;
                                str2 = strZzB;
                                strZzd = "E";
                                Thread.currentThread().interrupt();
                                if (strZzd.equals("E")) {
                                    zu5Var = (zu5) map.get("ai");
                                    if (zu5Var != null) {
                                        str = (String) zu5Var.get(this.zze, timeUnit);
                                        if (!zzgwq.zzc(str)) {
                                            strZzd = str;
                                        }
                                    }
                                }
                                map.put("int", strZzd);
                                if (str2 != null) {
                                    map.put("att", str2);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strZzd2 != null) {
                                    map.put("attkid", strZzd2);
                                }
                                map.put("gv", Long.valueOf(jZzg));
                            }
                        } catch (ClassCastException | ExecutionException | TimeoutException unused5) {
                            strZzd2 = null;
                            lValueOf = null;
                        } catch (InterruptedException unused6) {
                            strZzd2 = null;
                            lValueOf = null;
                        }
                    } else {
                        strZzd2 = null;
                        lValueOf = null;
                    }
                    try {
                        strZzd = zzazkVar.zzd().length() > 1 ? zzazkVar.zzd() : "E";
                        try {
                            if (zzazkVar.zze()) {
                                jZzg = zzazkVar.zzg();
                            }
                        } catch (ClassCastException | ExecutionException | TimeoutException unused7) {
                        } catch (InterruptedException unused8) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (ClassCastException | ExecutionException | TimeoutException unused9) {
                        strZzd = "E";
                    } catch (InterruptedException unused10) {
                        strZzd = "E";
                        Thread.currentThread().interrupt();
                        if (strZzd.equals("E")) {
                            zu5Var = (zu5) map.get("ai");
                            if (zu5Var != null) {
                                str = (String) zu5Var.get(this.zze, timeUnit);
                                if (!zzgwq.zzc(str)) {
                                    strZzd = str;
                                }
                            }
                        }
                        map.put("int", strZzd);
                        if (str2 != null) {
                            map.put("att", str2);
                        }
                        if (lValueOf != null) {
                            map.put("attts", lValueOf);
                        }
                        if (strZzd2 != null) {
                            map.put("attkid", strZzd2);
                        }
                        map.put("gv", Long.valueOf(jZzg));
                    }
                } else {
                    strZzd = "E";
                    strZzd2 = null;
                    lValueOf = null;
                }
            }
        } catch (ClassCastException | ExecutionException | TimeoutException unused11) {
        } catch (InterruptedException unused12) {
            strZzd = "E";
            strZzd2 = null;
            lValueOf = null;
        }
        if (strZzd.equals("E")) {
            zu5Var = (zu5) map.get("ai");
            if (zu5Var != null) {
                str = (String) zu5Var.get(this.zze, timeUnit);
                if (!zzgwq.zzc(str)) {
                    strZzd = str;
                }
            }
        }
        map.put("int", strZzd);
        if (str2 != null) {
            map.put("att", str2);
        }
        if (lValueOf != null) {
            map.put("attts", lValueOf);
        }
        if (strZzd2 != null) {
            map.put("attkid", strZzd2);
        }
        map.put("gv", Long.valueOf(jZzg));
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzb() {
        Map mapZzb = this.zzb.zzb();
        zza(mapZzb);
        return mapZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzc() {
        Map mapZzc = this.zzb.zzc(this.zza, null);
        zza(mapZzc);
        return mapZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzd() {
        Map mapZzd = this.zzb.zzd();
        zza(mapZzd);
        return mapZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zze() {
        HashMap map = new HashMap();
        map.put("t", new Throwable());
        return map;
    }
}
