package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzap;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzp;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ifc extends ibc {
    public final /* synthetic */ int e;
    public final /* synthetic */ bfc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ifc(bfc bfcVar, vec vecVar, int i2) {
        super(vecVar);
        this.e = i2;
        this.f = bfcVar;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0179  */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:60:0x017f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0189  */
    /* JADX WARN: Code duplicated, block: B:65:0x0191  */
    /* JADX WARN: Code duplicated, block: B:66:0x0194  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0263 A[Catch: IllegalArgumentException -> 0x026a, MalformedURLException -> 0x026c, TryCatch #5 {IllegalArgumentException -> 0x026a, MalformedURLException -> 0x026c, blocks: (B:80:0x0217, B:82:0x0263, B:87:0x026e, B:89:0x0274, B:91:0x027c, B:92:0x0282, B:93:0x0286), top: B:116:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0274 A[Catch: IllegalArgumentException -> 0x026a, MalformedURLException -> 0x026c, TryCatch #5 {IllegalArgumentException -> 0x026a, MalformedURLException -> 0x026c, blocks: (B:80:0x0217, B:82:0x0263, B:87:0x026e, B:89:0x0274, B:91:0x027c, B:92:0x0282, B:93:0x0286), top: B:116:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x027c A[Catch: IllegalArgumentException -> 0x026a, MalformedURLException -> 0x026c, TryCatch #5 {IllegalArgumentException -> 0x026a, MalformedURLException -> 0x026c, blocks: (B:80:0x0217, B:82:0x0263, B:87:0x026e, B:89:0x0274, B:91:0x027c, B:92:0x0282, B:93:0x0286), top: B:116:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x029e  */
    @Override // defpackage.ibc
    public final void c() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        zzap zzapVarW;
        Bundle bundle;
        mbc mbcVarB;
        String str;
        int i2;
        String str2;
        hhc hhcVar;
        String string;
        String strConcat;
        int i3 = this.e;
        bfc bfcVar = this.f;
        switch (i3) {
            case 0:
                bfc bfcVarJ = bfcVar.J();
                nec necVar = new nec(2);
                necVar.b = bfcVarJ;
                new Thread(necVar).start();
                break;
            case 1:
                bfcVar.i0();
                break;
            case 2:
                bfcVar.h0();
                break;
            default:
                oec oecVar = (oec) bfcVar.b;
                ydc ydcVar = oecVar.f3799h;
                odc odcVar = oecVar.f3800i;
                gec gecVar = oecVar.j;
                oec.e(gecVar);
                gecVar.I();
                pfc pfcVar = oecVar.r;
                oec.e(pfcVar);
                oec.e(pfcVar);
                String strP = oecVar.j().P();
                Boolean boolQ = oecVar.g.Q("google_analytics_adid_collection_enabled");
                boolean z = false;
                if (boolQ == null || boolQ.booleanValue()) {
                    oec.b(ydcVar);
                    oec oecVar2 = (oec) ydcVar.b;
                    ydcVar.I();
                    if (ydcVar.R().i(zzjj$zza.AD_STORAGE)) {
                        long jElapsedRealtime = oecVar2.n.elapsedRealtime();
                        if (ydcVar.j == null || jElapsedRealtime >= ydcVar.l) {
                            fac facVar = oecVar2.g;
                            facVar.getClass();
                            ydcVar.l = facVar.N(strP, vbc.b) + jElapsedRealtime;
                            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
                            try {
                                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(oecVar2.a);
                                ydcVar.j = "";
                                String id = advertisingIdInfo.getId();
                                if (id != null) {
                                    ydcVar.j = id;
                                }
                                ydcVar.k = advertisingIdInfo.isLimitAdTrackingEnabled();
                            } catch (Exception e) {
                                ydcVar.zzj().n.b("Unable to get advertising id", e);
                                ydcVar.j = "";
                            }
                            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
                            pair = new Pair(ydcVar.j, Boolean.valueOf(ydcVar.k));
                        } else {
                            pair = new Pair(ydcVar.j, Boolean.valueOf(ydcVar.k));
                        }
                    } else {
                        pair = new Pair("", Boolean.FALSE);
                    }
                    Pair pair2 = pair;
                    if (((Boolean) pair2.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair2.first)) {
                        oec.e(odcVar);
                        odcVar.o.a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                    } else {
                        oec.e(pfcVar);
                        pfcVar.J();
                        ConnectivityManager connectivityManager = (ConnectivityManager) ((oec) pfcVar.b).a.getSystemService("connectivity");
                        URL url = null;
                        if (connectivityManager != null) {
                            try {
                                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            } catch (SecurityException unused) {
                                activeNetworkInfo = null;
                            }
                        } else {
                            activeNetworkInfo = null;
                        }
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            oec.e(odcVar);
                            odcVar.j.a("Network is not available for Deferred Deep Link request. Skipping");
                        } else {
                            StringBuilder sb = new StringBuilder();
                            xfc xfcVarN = oecVar.n();
                            xfcVarN.I();
                            xfcVarN.N();
                            if (xfcVarN.X() && xfcVarN.H().N0() < 234200) {
                                hhcVar = oecVar.l;
                                oec.b(hhcVar);
                                oecVar.j();
                                String str3 = (String) pair2.first;
                                long jF = ydcVar.w.f() - 1;
                                string = sb.toString();
                                try {
                                    Preconditions.checkNotEmpty(str3);
                                    Preconditions.checkNotEmpty(strP);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v114010." + hhcVar.N0()) + "&rdid=" + str3 + "&bundleid=" + strP + "&retry=" + jF;
                                    if (strP.equals(((oec) hhcVar.b).g.K("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                } catch (IllegalArgumentException e2) {
                                    e = e2;
                                    hhcVar.zzj().g.b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
                                } catch (MalformedURLException e3) {
                                    e = e3;
                                    hhcVar.zzj().g.b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
                                }
                                if (url != null) {
                                    oec.e(pfcVar);
                                    iqb iqbVar = new iqb();
                                    iqbVar.b = oecVar;
                                    pfcVar.J();
                                    Preconditions.checkNotNull(url);
                                    Preconditions.checkNotNull(iqbVar);
                                    pfcVar.zzl().O(new tdc(pfcVar, strP, url, (byte[]) null, (HashMap) null, iqbVar));
                                }
                            } else {
                                bfc bfcVar2 = oecVar.p;
                                oec.c(bfcVar2);
                                bfcVar2.I();
                                xfc xfcVarN2 = ((oec) bfcVar2.b).n();
                                xfcVarN2.I();
                                xfcVarN2.N();
                                adc adcVar = xfcVarN2.e;
                                if (adcVar == null) {
                                    xfcVarN2.T();
                                    xfcVarN2.zzj().n.a("Failed to get consents; not connected to service yet.");
                                } else {
                                    zzp zzpVarA0 = xfcVarN2.a0(false);
                                    Preconditions.checkNotNull(zzpVarA0);
                                    try {
                                        zzapVarW = adcVar.w(zzpVarA0);
                                        xfcVarN2.Z();
                                    } catch (RemoteException e4) {
                                        xfcVarN2.zzj().g.b("Failed to get consents; remote exception", e4);
                                        zzapVarW = null;
                                    }
                                    if (zzapVarW != null) {
                                        bundle = zzapVarW.zza;
                                    } else {
                                        bundle = null;
                                    }
                                    if (bundle == null) {
                                        int i4 = oecVar.G;
                                        oecVar.G = i4 + 1;
                                        z = i4 < 10;
                                        oec.e(odcVar);
                                        pdc pdcVar = odcVar.n;
                                        if (z) {
                                            str2 = "Retrying.";
                                        } else {
                                            str2 = "Skipping.";
                                        }
                                        pdcVar.b(yz0.h("Failed to retrieve DMA consent from the service, ", str2, " retryCount"), Integer.valueOf(oecVar.G));
                                    } else {
                                        xec xecVarE = xec.e(100, bundle);
                                        sb.append("&gcs=");
                                        sb.append(xecVarE.k());
                                        mbcVarB = mbc.b(100, bundle);
                                        str = mbcVarB.d;
                                        sb.append("&dma=");
                                        if (mbcVarB.c == Boolean.FALSE) {
                                            i2 = 0;
                                        } else {
                                            i2 = 1;
                                        }
                                        sb.append(i2);
                                        if (!TextUtils.isEmpty(str)) {
                                            sb.append("&dma_cps=");
                                            sb.append(str);
                                        }
                                        int i5 = mbc.a(bundle) == Boolean.TRUE ? 0 : 1;
                                        sb.append("&npa=");
                                        sb.append(i5);
                                        oec.e(odcVar);
                                        odcVar.o.b("Consent query parameters to Bow", sb);
                                        hhcVar = oecVar.l;
                                        oec.b(hhcVar);
                                        oecVar.j();
                                        String str4 = (String) pair2.first;
                                        long jF2 = ydcVar.w.f() - 1;
                                        string = sb.toString();
                                        Preconditions.checkNotEmpty(str4);
                                        Preconditions.checkNotEmpty(strP);
                                        strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v114010." + hhcVar.N0()) + "&rdid=" + str4 + "&bundleid=" + strP + "&retry=" + jF2;
                                        if (strP.equals(((oec) hhcVar.b).g.K("debug.deferred.deeplink"))) {
                                            strConcat = strConcat.concat("&ddl_test=1");
                                        }
                                        if (!string.isEmpty()) {
                                            if (string.charAt(0) != '&') {
                                                strConcat = strConcat.concat("&");
                                            }
                                            strConcat = strConcat.concat(string);
                                        }
                                        url = new URL(strConcat);
                                        if (url != null) {
                                            oec.e(pfcVar);
                                            iqb iqbVar2 = new iqb();
                                            iqbVar2.b = oecVar;
                                            pfcVar.J();
                                            Preconditions.checkNotNull(url);
                                            Preconditions.checkNotNull(iqbVar2);
                                            pfcVar.zzl().O(new tdc(pfcVar, strP, url, (byte[]) null, (HashMap) null, iqbVar2));
                                        }
                                    }
                                }
                                zzapVarW = null;
                                if (zzapVarW != null) {
                                    bundle = zzapVarW.zza;
                                } else {
                                    bundle = null;
                                }
                                if (bundle == null) {
                                    int i6 = oecVar.G;
                                    oecVar.G = i6 + 1;
                                    if (i6 < 10) {
                                    }
                                    oec.e(odcVar);
                                    pdc pdcVar2 = odcVar.n;
                                    if (z) {
                                        str2 = "Retrying.";
                                    } else {
                                        str2 = "Skipping.";
                                    }
                                    pdcVar2.b(yz0.h("Failed to retrieve DMA consent from the service, ", str2, " retryCount"), Integer.valueOf(oecVar.G));
                                } else {
                                    xec xecVarE2 = xec.e(100, bundle);
                                    sb.append("&gcs=");
                                    sb.append(xecVarE2.k());
                                    mbcVarB = mbc.b(100, bundle);
                                    str = mbcVarB.d;
                                    sb.append("&dma=");
                                    if (mbcVarB.c == Boolean.FALSE) {
                                        i2 = 0;
                                    } else {
                                        i2 = 1;
                                    }
                                    sb.append(i2);
                                    if (!TextUtils.isEmpty(str)) {
                                        sb.append("&dma_cps=");
                                        sb.append(str);
                                    }
                                    if (mbc.a(bundle) == Boolean.TRUE) {
                                    }
                                    sb.append("&npa=");
                                    sb.append(i5);
                                    oec.e(odcVar);
                                    odcVar.o.b("Consent query parameters to Bow", sb);
                                    hhcVar = oecVar.l;
                                    oec.b(hhcVar);
                                    oecVar.j();
                                    String str5 = (String) pair2.first;
                                    long jF3 = ydcVar.w.f() - 1;
                                    string = sb.toString();
                                    Preconditions.checkNotEmpty(str5);
                                    Preconditions.checkNotEmpty(strP);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v114010." + hhcVar.N0()) + "&rdid=" + str5 + "&bundleid=" + strP + "&retry=" + jF3;
                                    if (strP.equals(((oec) hhcVar.b).g.K("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                    if (url != null) {
                                        oec.e(pfcVar);
                                        iqb iqbVar3 = new iqb();
                                        iqbVar3.b = oecVar;
                                        pfcVar.J();
                                        Preconditions.checkNotNull(url);
                                        Preconditions.checkNotNull(iqbVar3);
                                        pfcVar.zzl().O(new tdc(pfcVar, strP, url, (byte[]) null, (HashMap) null, iqbVar3));
                                    }
                                }
                            }
                        }
                    }
                } else {
                    oec.e(odcVar);
                    odcVar.o.a("ADID collection is disabled from Manifest. Skipping");
                }
                if (z) {
                    bfcVar.u.b(2000L);
                }
                break;
        }
    }
}
