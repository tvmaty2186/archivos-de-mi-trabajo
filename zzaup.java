package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.x7c;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzaup implements zzatt {
    protected final zzaur zza;
    private final zzauo zzb;

    public zzaup(zzauo zzauoVar) {
        zzaur zzaurVar = new zzaur(4096);
        this.zzb = zzauoVar;
        this.zza = zzaurVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:122:0x0223  */
    /* JADX WARN: Code duplicated, block: B:153:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x026d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzatt
    public zzatw zza(zzaua zzauaVar) throws Throwable {
        zzatw zzatwVar;
        zzauy zzauyVarZza;
        byte[] bArr;
        int iZza;
        zzauj zzatvVar;
        String str;
        zzatw zzatwVar2;
        int iZzo;
        Map map;
        byte[] byteArray;
        byte[] bArrZza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            try {
                zzatj zzatjVarZzk = zzauaVar.zzk();
                if (zzatjVarZzk == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    String str2 = zzatjVarZzk.zzb;
                    if (str2 != null) {
                        map2.put("If-None-Match", str2);
                    }
                    long j = zzatjVarZzk.zzd;
                    if (j > 0) {
                        map2.put("If-Modified-Since", zzaux.zzc(j));
                    }
                    map = map2;
                }
                zzauyVarZza = this.zzb.zza(zzauaVar, map);
                try {
                    int iZza2 = zzauyVarZza.zza();
                    List listZzb = zzauyVarZza.zzb();
                    if (iZza2 == 304) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        zzatj zzatjVarZzk2 = zzauaVar.zzk();
                        if (zzatjVarZzk2 == null) {
                            return new zzatw(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, (byte[]) null, true, jElapsedRealtime2, listZzb);
                        }
                        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                        if (!listZzb.isEmpty()) {
                            Iterator it = listZzb.iterator();
                            while (it.hasNext()) {
                                treeSet.add(((zzats) it.next()).zza());
                            }
                        }
                        ArrayList arrayList = new ArrayList(listZzb);
                        List list = zzatjVarZzk2.zzh;
                        if (list != null) {
                            if (!list.isEmpty()) {
                                for (zzats zzatsVar : zzatjVarZzk2.zzh) {
                                    if (!treeSet.contains(zzatsVar.zza())) {
                                        arrayList.add(zzatsVar);
                                    }
                                }
                            }
                        } else if (!zzatjVarZzk2.zzg.isEmpty()) {
                            for (Map.Entry entry : zzatjVarZzk2.zzg.entrySet()) {
                                if (!treeSet.contains(entry.getKey())) {
                                    arrayList.add(new zzats((String) entry.getKey(), (String) entry.getValue()));
                                }
                            }
                        }
                        return new zzatw(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, zzatjVarZzk2.zza, true, jElapsedRealtime2, (List) arrayList);
                    }
                    InputStream inputStreamZzd = zzauyVarZza.zzd();
                    if (inputStreamZzd != null) {
                        int iZzc = zzauyVarZza.zzc();
                        zzaur zzaurVar = this.zza;
                        zzavc zzavcVar = new zzavc(zzaurVar, iZzc);
                        try {
                            bArrZza = zzaurVar.zza(1024);
                            while (true) {
                                try {
                                    int i2 = inputStreamZzd.read(bArrZza);
                                    zzatwVar = null;
                                    if (i2 == -1) {
                                        break;
                                    }
                                    try {
                                        zzavcVar.write(bArrZza, 0, i2);
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            inputStreamZzd.close();
                                        } catch (IOException unused) {
                                            zzaum.zza("Error occurred when closing InputStream", new Object[0]);
                                        }
                                        zzaurVar.zzb(bArrZza);
                                        zzavcVar.close();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    zzatwVar = null;
                                }
                            }
                            byteArray = zzavcVar.toByteArray();
                            try {
                                inputStreamZzd.close();
                            } catch (IOException unused2) {
                                zzaum.zza("Error occurred when closing InputStream", new Object[0]);
                            }
                            try {
                                zzaurVar.zzb(bArrZza);
                                zzavcVar.close();
                            } catch (IOException e) {
                                e = e;
                                bArr = zzatwVar;
                                if (e instanceof SocketTimeoutException) {
                                    zzatvVar = new zzaui();
                                    str = "socket";
                                } else {
                                    if (!(e instanceof MalformedURLException)) {
                                        x7c.o("Bad URL ".concat(String.valueOf(zzauaVar.zzh())), e);
                                        return zzatwVar;
                                    }
                                    if (zzauyVarZza != null) {
                                        throw new zzatx(e);
                                    }
                                    iZza = zzauyVarZza.zza();
                                    zzaum.zzc("Unexpected response code %d for %s", Integer.valueOf(iZza), zzauaVar.zzh());
                                    if (bArr != 0) {
                                        zzatwVar2 = new zzatw(iZza, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzauyVarZza.zzb());
                                        if (iZza == 401) {
                                        }
                                        zzatvVar = new zzati(zzatwVar2);
                                        str = "auth";
                                    } else {
                                        zzatvVar = new zzatv();
                                        str = "network";
                                    }
                                }
                                zzato zzatoVarZzy = zzauaVar.zzy();
                                iZzo = zzauaVar.zzo();
                                try {
                                    zzatoVarZzy.zzc(zzatvVar);
                                    zzauaVar.zzc(str + "-retry [timeout=" + iZzo + "]");
                                } catch (zzauj e2) {
                                    zzauaVar.zzc(str + "-timeout-giveup [timeout=" + iZzo + "]");
                                    throw e2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            zzatwVar = null;
                            bArrZza = null;
                        }
                    } else {
                        zzatwVar = null;
                        byteArray = new byte[0];
                    }
                    byte[] bArr2 = byteArray;
                    try {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (zzaum.zzb || jElapsedRealtime3 > 3000) {
                            zzaum.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", zzauaVar, Long.valueOf(jElapsedRealtime3), bArr2 != null ? Integer.valueOf(bArr2.length) : "null", Integer.valueOf(iZza2), Integer.valueOf(zzauaVar.zzy().zzb()));
                        }
                        if (iZza2 < 200 || iZza2 > 299) {
                            throw new IOException();
                        }
                        return new zzatw(iZza2, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzb);
                    } catch (IOException e3) {
                        e = e3;
                        bArr = bArr2;
                        if (e instanceof SocketTimeoutException) {
                            zzatvVar = new zzaui();
                            str = "socket";
                        } else {
                            if (!(e instanceof MalformedURLException)) {
                                x7c.o("Bad URL ".concat(String.valueOf(zzauaVar.zzh())), e);
                                return zzatwVar;
                            }
                            if (zzauyVarZza != null) {
                                throw new zzatx(e);
                            }
                            iZza = zzauyVarZza.zza();
                            zzaum.zzc("Unexpected response code %d for %s", Integer.valueOf(iZza), zzauaVar.zzh());
                            if (bArr != 0) {
                                zzatwVar2 = new zzatw(iZza, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzauyVarZza.zzb());
                                if (iZza == 401 && iZza != 403) {
                                    if (iZza < 400 || iZza > 499) {
                                        throw new zzauh(zzatwVar2);
                                    }
                                    throw new zzatn(zzatwVar2);
                                }
                                zzatvVar = new zzati(zzatwVar2);
                                str = "auth";
                            } else {
                                zzatvVar = new zzatv();
                                str = "network";
                            }
                        }
                        zzato zzatoVarZzy2 = zzauaVar.zzy();
                        iZzo = zzauaVar.zzo();
                        zzatoVarZzy2.zzc(zzatvVar);
                        zzauaVar.zzc(str + "-retry [timeout=" + iZzo + "]");
                    }
                } catch (IOException e4) {
                    e = e4;
                    zzatwVar = null;
                }
            } catch (IOException e5) {
                e = e5;
                zzatwVar = null;
                zzauyVarZza = null;
                bArr = 0;
            }
            zzauaVar.zzc(str + "-retry [timeout=" + iZzo + "]");
        }
    }
}
