package com.vungle.ads.internal.downloader;

import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.NoSpaceError;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.u;
import defpackage.fx8;
import defpackage.hn8;
import defpackage.in8;
import defpackage.jd7;
import defpackage.js1;
import defpackage.kx8;
import defpackage.lt0;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.sa2;
import defpackage.shb;
import defpackage.wc4;
import defpackage.y02;
import defpackage.zh4;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.RealResponseBody;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i implements n {
    public final com.vungle.ads.internal.executor.j a;
    public final PathProvider b;
    public final Lazy c;
    public final CopyOnWriteArrayList d;

    public i(com.vungle.ads.internal.executor.j jVar, PathProvider pathProvider) {
        jVar.getClass();
        pathProvider.getClass();
        this.a = jVar;
        this.b = pathProvider;
        this.c = kotlin.a.b(new h(this));
        this.d = new CopyOnWriteArrayList();
    }

    public static kx8 a(fx8 fx8Var) {
        kx8 kx8Var = fx8Var.g;
        zh4 zh4Var = fx8Var.f;
        String strC = zh4Var.c(HttpHeaders.CONTENT_ENCODING);
        if (strC == null) {
            strC = null;
        }
        if (!"gzip".equalsIgnoreCase(strC) || kx8Var == null) {
            return kx8Var;
        }
        wc4 wc4Var = new wc4(kx8Var.getSource());
        String strC2 = zh4Var.c("Content-Type");
        return new RealResponseBody(strC2 != null ? strC2 : null, -1L, new in8(wc4Var));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0276 A[Catch: all -> 0x031e, Exception -> 0x0323, TRY_LEAVE, TryCatch #19 {Exception -> 0x0323, blocks: (B:93:0x0256, B:95:0x025e, B:101:0x0270, B:103:0x0276, B:107:0x0296), top: B:238:0x0256 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x028b A[Catch: all -> 0x020b, Exception -> 0x024c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x024c, blocks: (B:88:0x0247, B:98:0x0265, B:105:0x028b), top: B:223:0x0247 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0296 A[Catch: all -> 0x031e, Exception -> 0x0323, TRY_ENTER, TRY_LEAVE, TryCatch #19 {Exception -> 0x0323, blocks: (B:93:0x0256, B:95:0x025e, B:101:0x0270, B:103:0x0276, B:107:0x0296), top: B:238:0x0256 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:123:0x02de A[Catch: all -> 0x02cb, Exception -> 0x02d0, TryCatch #23 {Exception -> 0x02d0, all -> 0x02cb, blocks: (B:109:0x029b, B:113:0x02a5, B:123:0x02de, B:125:0x02e7, B:127:0x02f5, B:129:0x0306, B:131:0x030c, B:137:0x0329, B:138:0x0355, B:139:0x0356, B:141:0x0360, B:143:0x0366), top: B:242:0x029b }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f5 A[Catch: all -> 0x02cb, Exception -> 0x02d0, TryCatch #23 {Exception -> 0x02d0, all -> 0x02cb, blocks: (B:109:0x029b, B:113:0x02a5, B:123:0x02de, B:125:0x02e7, B:127:0x02f5, B:129:0x0306, B:131:0x030c, B:137:0x0329, B:138:0x0355, B:139:0x0356, B:141:0x0360, B:143:0x0366), top: B:242:0x029b }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0306 A[Catch: all -> 0x02cb, Exception -> 0x02d0, TryCatch #23 {Exception -> 0x02d0, all -> 0x02cb, blocks: (B:109:0x029b, B:113:0x02a5, B:123:0x02de, B:125:0x02e7, B:127:0x02f5, B:129:0x0306, B:131:0x030c, B:137:0x0329, B:138:0x0355, B:139:0x0356, B:141:0x0360, B:143:0x0366), top: B:242:0x029b }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0360 A[Catch: all -> 0x02cb, Exception -> 0x02d0, TryCatch #23 {Exception -> 0x02d0, all -> 0x02cb, blocks: (B:109:0x029b, B:113:0x02a5, B:123:0x02de, B:125:0x02e7, B:127:0x02f5, B:129:0x0306, B:131:0x030c, B:137:0x0329, B:138:0x0355, B:139:0x0356, B:141:0x0360, B:143:0x0366), top: B:242:0x029b }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0366 A[Catch: all -> 0x02cb, Exception -> 0x02d0, TRY_LEAVE, TryCatch #23 {Exception -> 0x02d0, all -> 0x02cb, blocks: (B:109:0x029b, B:113:0x02a5, B:123:0x02de, B:125:0x02e7, B:127:0x02f5, B:129:0x0306, B:131:0x030c, B:137:0x0329, B:138:0x0355, B:139:0x0356, B:141:0x0360, B:143:0x0366), top: B:242:0x029b }] */
    /* JADX WARN: Code duplicated, block: B:146:0x036d  */
    /* JADX WARN: Code duplicated, block: B:164:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:181:0x0432  */
    /* JADX WARN: Code duplicated, block: B:182:0x0435  */
    /* JADX WARN: Code duplicated, block: B:184:0x0438  */
    /* JADX WARN: Code duplicated, block: B:188:0x0443  */
    /* JADX WARN: Code duplicated, block: B:193:0x0469 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x0470  */
    /* JADX WARN: Code duplicated, block: B:199:0x0483  */
    /* JADX WARN: Code duplicated, block: B:200:0x0487  */
    /* JADX WARN: Code duplicated, block: B:202:0x049a  */
    /* JADX WARN: Code duplicated, block: B:205:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:209:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:210:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:212:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:216:0x04de  */
    /* JADX WARN: Code duplicated, block: B:221:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0268 A[EDGE_INSN: B:249:0x0268->B:99:0x0268 BREAK  A[LOOP:0: B:85:0x023b->B:132:0x0310], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x030c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0196 A[Catch: all -> 0x01ad, Exception -> 0x03c3, TRY_LEAVE, TryCatch #11 {all -> 0x01ad, blocks: (B:40:0x018e, B:41:0x0190, B:43:0x0196, B:45:0x019a, B:53:0x01bd, B:54:0x01c3, B:58:0x01ce, B:60:0x01d9, B:165:0x03d4, B:166:0x03db), top: B:234:0x018e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x019a A[Catch: all -> 0x01ad, Exception -> 0x01b2, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x01ad, blocks: (B:40:0x018e, B:41:0x0190, B:43:0x0196, B:45:0x019a, B:53:0x01bd, B:54:0x01c3, B:58:0x01ce, B:60:0x01d9, B:165:0x03d4, B:166:0x03db), top: B:234:0x018e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ce A[Catch: all -> 0x01ad, Exception -> 0x01b2, TRY_ENTER, TryCatch #11 {all -> 0x01ad, blocks: (B:40:0x018e, B:41:0x0190, B:43:0x0196, B:45:0x019a, B:53:0x01bd, B:54:0x01c3, B:58:0x01ce, B:60:0x01d9, B:165:0x03d4, B:166:0x03db), top: B:234:0x018e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01d9 A[Catch: all -> 0x01ad, Exception -> 0x01b2, TRY_LEAVE, TryCatch #11 {all -> 0x01ad, blocks: (B:40:0x018e, B:41:0x0190, B:43:0x0196, B:45:0x019a, B:53:0x01bd, B:54:0x01c3, B:58:0x01ce, B:60:0x01d9, B:165:0x03d4, B:166:0x03db), top: B:234:0x018e }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01de  */
    /* JADX WARN: Code duplicated, block: B:76:0x0218  */
    /* JADX WARN: Code duplicated, block: B:79:0x022f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0237  */
    /* JADX WARN: Code duplicated, block: B:86:0x023d A[Catch: all -> 0x020b, Exception -> 0x0235, TRY_LEAVE, TryCatch #9 {Exception -> 0x0235, blocks: (B:80:0x0231, B:86:0x023d), top: B:231:0x0231 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x024e  */
    /* JADX WARN: Code duplicated, block: B:95:0x025e A[Catch: all -> 0x031e, Exception -> 0x0323, TRY_LEAVE, TryCatch #19 {Exception -> 0x0323, blocks: (B:93:0x0256, B:95:0x025e, B:101:0x0270, B:103:0x0276, B:107:0x0296), top: B:238:0x0256 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:197:0x0470, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:200:0x0487, please report this as an issue */
    public final c b(l lVar, e eVar) throws Throwable {
        hn8 hn8Var;
        lt0 lt0VarSource;
        fx8 fx8VarExecute;
        RealCall realCall;
        kx8 kx8Var;
        kx8 kx8Var2;
        c cVar;
        int iB;
        int iB2;
        kx8 kx8Var3;
        kx8 kx8Var4;
        kx8 kx8VarA;
        String strC;
        int i2;
        File file;
        long jContentLength;
        int i3;
        int i4;
        long j;
        long j2;
        kx8 kx8Var5;
        long j3;
        long j4;
        Long lF;
        long jG;
        hn8 hn8Var2;
        com.vungle.ads.internal.model.b bVarA = lVar.a();
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("launch request in thread: ");
        sbA.append(Thread.currentThread().getId());
        sbA.append(" request: ");
        sbA.append(bVarA.h());
        com.vungle.ads.internal.util.t.a("AssetDownloader", sbA.toString());
        if (lVar.e()) {
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Request ");
            sbA2.append(bVarA.h());
            sbA2.append(" is cancelled before starting");
            com.vungle.ads.internal.util.t.a("AssetDownloader", sbA2.toString());
            new d().b(3);
            return null;
        }
        d dVar = new d();
        dVar.c(System.currentTimeMillis());
        String strH = bVarA.h();
        String strC2 = bVarA.c();
        if (strH.length() == 0 || !com.vungle.ads.internal.util.n.a(strH)) {
            return new c(-1, new InvalidAssetUrlError(com.iab.omid.library.vungle.d.a("invalid url: ", strH)).setLogEntry$vungle_ads_release(lVar.c()).logError$vungle_ads_release(), 4);
        }
        if (strC2.length() == 0) {
            return new c(-1, new AssetWriteError(com.iab.omid.library.vungle.d.a("invalid path: ", strC2)).setLogEntry$vungle_ads_release(lVar.c()).logError$vungle_ads_release(), 3);
        }
        String absolutePath = this.b.c().getAbsolutePath();
        absolutePath.getClass();
        long jA = PathProvider.a(absolutePath);
        if (jA < ServiceProvider.HTTP_CACHE_DISK_SIZE) {
            new NoSpaceError(y02.i(jA, "Insufficient space ")).setLogEntry$vungle_ads_release(lVar.c()).logErrorNoReturnValue$vungle_ads_release();
            return new c(-1, new NoSpaceError(null, 1, null).setLogEntry$vungle_ads_release(lVar.c()).logError$vungle_ads_release(), 2);
        }
        File file2 = new File(strC2);
        if (file2.exists()) {
            StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("Deleting existing file before download: ");
            sbA3.append(file2.getAbsolutePath());
            com.vungle.ads.internal.util.t.a("AssetDownloader", sbA3.toString());
            if (!file2.delete()) {
                return new c(-1, new AssetWriteError("Cannot delete partial file for restart").setLogEntry$vungle_ads_release(lVar.c()).logError$vungle_ads_release(), 2);
            }
        }
        int i5 = -1;
        try {
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                try {
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    mu8 mu8Var = new mu8();
                    mu8Var.h(strH);
                    jd7 jd7Var = (jd7) this.c.getValue();
                    ou8 ou8VarB = mu8Var.b();
                    jd7Var.getClass();
                    realCall = new RealCall(jd7Var, ou8VarB, false);
                    try {
                        fx8VarExecute = realCall.execute();
                        try {
                            try {
                                i5 = fx8VarExecute.d;
                                try {
                                    if (!fx8VarExecute.s()) {
                                        if (fx8VarExecute.f2807i != null) {
                                            AnalyticsClient.INSTANCE.a(new k2(Sdk.SDKMetric.SDKMetricType.CACHED_ASSETS_USED), lVar.c(), strH);
                                            Unit unit = Unit.a;
                                        }
                                        kx8VarA = a(fx8VarExecute);
                                        try {
                                            strC = fx8VarExecute.f.c("Content-Type");
                                            if (strC == null) {
                                                strC = null;
                                            }
                                            if (strC != null) {
                                                lVar.a().a(strC);
                                                Unit unit2 = Unit.a;
                                            }
                                            if (kx8VarA != null) {
                                                lt0VarSource = kx8VarA.getSource();
                                            } else {
                                                lt0VarSource = null;
                                            }
                                            try {
                                                try {
                                                    com.vungle.ads.internal.util.t.a("AssetDownloader", "Start download from url: " + strH + " mimeType=" + strC);
                                                    try {
                                                        hn8Var = new hn8(sa2.R(file2));
                                                        i2 = i5;
                                                        file = file2;
                                                        if (kx8VarA != null) {
                                                            try {
                                                                try {
                                                                    jContentLength = kx8VarA.getContentLength();
                                                                } catch (Exception e) {
                                                                    e = e;
                                                                    lVar = lVar;
                                                                    file2 = file;
                                                                    bVarA = bVarA;
                                                                    i5 = i2;
                                                                    boolean z2 = u.a;
                                                                    com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                                                                    dVar.b(7);
                                                                    cVar = new c(i5, e, 1);
                                                                    if (fx8VarExecute != null) {
                                                                        kx8Var3 = fx8VarExecute.g;
                                                                    } else {
                                                                        kx8Var3 = null;
                                                                    }
                                                                    if (kx8Var3 != null) {
                                                                        kx8Var4.close();
                                                                        Unit unit3 = Unit.a;
                                                                    }
                                                                    if (realCall != null) {
                                                                        realCall.cancel();
                                                                        Unit unit4 = Unit.a;
                                                                    }
                                                                    com.vungle.ads.internal.util.n.a(hn8Var);
                                                                    com.vungle.ads.internal.util.n.a(lt0VarSource);
                                                                    com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.b());
                                                                    iB = dVar.b();
                                                                    if (iB == 7) {
                                                                        if (iB == 3) {
                                                                            com.vungle.ads.internal.util.t.a("AssetDownloader", "On cancel " + lVar);
                                                                            if (eVar != null) {
                                                                                eVar.a(dVar, lVar);
                                                                            }
                                                                        } else {
                                                                            com.vungle.ads.internal.util.t.a("AssetDownloader", "On success " + lVar);
                                                                            if (eVar != null) {
                                                                                eVar.a(file2, lVar);
                                                                            }
                                                                            iB2 = lVar.b();
                                                                            if (iB2 > 0) {
                                                                                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                                                                                Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS;
                                                                                com.vungle.ads.internal.util.s sVarC = lVar.c();
                                                                                StringBuilder sbM = js1.m(iB2, "retryCount=", " url=");
                                                                                sbM.append(lVar.a().h());
                                                                                analyticsClient.c(sDKMetricType, 1L, sVarC, sbM.toString());
                                                                            }
                                                                        }
                                                                        return null;
                                                                    }
                                                                    return cVar;
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                if (fx8VarExecute != null) {
                                                                    kx8Var = fx8VarExecute.g;
                                                                } else {
                                                                    kx8Var = null;
                                                                }
                                                                if (kx8Var != null && (kx8Var2 = fx8VarExecute.g) != null) {
                                                                    kx8Var2.close();
                                                                    Unit unit5 = Unit.a;
                                                                }
                                                                if (realCall != null) {
                                                                    realCall.cancel();
                                                                    Unit unit6 = Unit.a;
                                                                }
                                                                com.vungle.ads.internal.util.n.a(hn8Var);
                                                                com.vungle.ads.internal.util.n.a(lt0VarSource);
                                                                boolean z3 = u.a;
                                                                StringBuilder sbA4 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                                                sbA4.append(dVar.b());
                                                                com.vungle.ads.internal.util.t.a("AssetDownloader", sbA4.toString());
                                                                throw th;
                                                            }
                                                        } else {
                                                            jContentLength = 0;
                                                        }
                                                        try {
                                                            try {
                                                                dVar.b(0);
                                                                dVar.b(jContentLength);
                                                                dVar.a(0L);
                                                                i4 = 0;
                                                                dVar.a(0);
                                                                bVarA.a(jContentLength);
                                                                if (eVar != null) {
                                                                    lVar = lVar;
                                                                    try {
                                                                        eVar.a(dVar, lVar);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        file2 = file;
                                                                        bVarA = bVarA;
                                                                        i5 = i2;
                                                                        boolean z4 = u.a;
                                                                        com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                                                                        dVar.b(7);
                                                                        cVar = new c(i5, e, 1);
                                                                        if (fx8VarExecute != null) {
                                                                            kx8Var3 = fx8VarExecute.g;
                                                                        } else {
                                                                            kx8Var3 = null;
                                                                        }
                                                                        if (kx8Var3 != null) {
                                                                            kx8Var4.close();
                                                                            Unit unit7 = Unit.a;
                                                                        }
                                                                        if (realCall != null) {
                                                                            realCall.cancel();
                                                                            Unit unit8 = Unit.a;
                                                                        }
                                                                        com.vungle.ads.internal.util.n.a(hn8Var);
                                                                        com.vungle.ads.internal.util.n.a(lt0VarSource);
                                                                        com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.b());
                                                                        iB = dVar.b();
                                                                        if (iB == 7) {
                                                                            if (iB == 3) {
                                                                                com.vungle.ads.internal.util.t.a("AssetDownloader", "On cancel " + lVar);
                                                                                if (eVar != null) {
                                                                                    eVar.a(dVar, lVar);
                                                                                }
                                                                            } else {
                                                                                com.vungle.ads.internal.util.t.a("AssetDownloader", "On success " + lVar);
                                                                                if (eVar != null) {
                                                                                    eVar.a(file2, lVar);
                                                                                }
                                                                                iB2 = lVar.b();
                                                                                if (iB2 > 0) {
                                                                                    AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                                                                                    Sdk.SDKMetric.SDKMetricType sDKMetricType2 = Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS;
                                                                                    com.vungle.ads.internal.util.s sVarC2 = lVar.c();
                                                                                    StringBuilder sbM2 = js1.m(iB2, "retryCount=", " url=");
                                                                                    sbM2.append(lVar.a().h());
                                                                                    analyticsClient2.c(sDKMetricType2, 1L, sVarC2, sbM2.toString());
                                                                                }
                                                                            }
                                                                            return null;
                                                                        }
                                                                        return cVar;
                                                                    }
                                                                } else {
                                                                    lVar = lVar;
                                                                }
                                                                j = 0;
                                                                while (true) {
                                                                    if (lt0VarSource != null) {
                                                                        file2 = file;
                                                                        bVarA = bVarA;
                                                                        try {
                                                                            j2 = lt0VarSource.read(hn8Var.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                                                                        } catch (Exception e3) {
                                                                            e = e3;
                                                                            i5 = i2;
                                                                            boolean z5 = u.a;
                                                                            com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                                                                            dVar.b(7);
                                                                            cVar = new c(i5, e, 1);
                                                                            if (fx8VarExecute != null) {
                                                                                kx8Var3 = fx8VarExecute.g;
                                                                            } else {
                                                                                kx8Var3 = null;
                                                                            }
                                                                            if (kx8Var3 != null) {
                                                                                kx8Var4.close();
                                                                                Unit unit9 = Unit.a;
                                                                            }
                                                                            if (realCall != null) {
                                                                                realCall.cancel();
                                                                                Unit unit10 = Unit.a;
                                                                            }
                                                                            com.vungle.ads.internal.util.n.a(hn8Var);
                                                                            com.vungle.ads.internal.util.n.a(lt0VarSource);
                                                                            com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.b());
                                                                        }
                                                                    } else {
                                                                        file2 = file;
                                                                        bVarA = bVarA;
                                                                        j2 = -1;
                                                                    }
                                                                    try {
                                                                        Unit unit11 = Unit.a;
                                                                        if (j2 <= 0) {
                                                                            break;
                                                                        }
                                                                        if (lVar.e()) {
                                                                            dVar.b(3);
                                                                            break;
                                                                        }
                                                                        j3 = j2;
                                                                        if (file2.exists()) {
                                                                            new AssetWriteError("Asset save error " + strH).setLogEntry$vungle_ads_release(lVar.c()).logErrorNoReturnValue$vungle_ads_release();
                                                                            throw new m("File is not existing");
                                                                        }
                                                                        dVar.b(1);
                                                                        hn8Var.emit();
                                                                        hn8Var.flush();
                                                                        j4 = j + j3;
                                                                        dVar.a(j4);
                                                                        lF = bVarA.f();
                                                                        if (lF != null) {
                                                                            jG = lF.longValue();
                                                                        } else {
                                                                            jG = bVarA.g();
                                                                        }
                                                                        hn8Var2 = hn8Var;
                                                                        i3 = i2;
                                                                        long j5 = jG;
                                                                        try {
                                                                            if (!bVarA.p() && j4 >= j5) {
                                                                                boolean z6 = u.a;
                                                                                com.vungle.ads.internal.util.t.b("AssetDownloader", "Downloader totalRead=" + j4 + " requiredBytes=" + j5);
                                                                                bVarA.q();
                                                                            }
                                                                            if (jContentLength > 0) {
                                                                                i4 = (int) ((100 * j4) / jContentLength);
                                                                            } else {
                                                                                i4 = i4;
                                                                            }
                                                                            while (dVar.a() + 1 <= Math.min(i4, 100)) {
                                                                                dVar.b(1);
                                                                                dVar.a(dVar.a() + 1);
                                                                                if (dVar.a() >= 100) {
                                                                                    dVar.b(4);
                                                                                }
                                                                                if (eVar != null) {
                                                                                    eVar.a(dVar, lVar);
                                                                                }
                                                                            }
                                                                            jContentLength = jContentLength;
                                                                            hn8Var = hn8Var2;
                                                                            i2 = i3;
                                                                            j = j4;
                                                                            bVarA = bVarA;
                                                                            file = file2;
                                                                        } catch (Exception e4) {
                                                                            e = e4;
                                                                            hn8Var = hn8Var2;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            hn8Var = hn8Var2;
                                                                            if (fx8VarExecute != null) {
                                                                                kx8Var = fx8VarExecute.g;
                                                                            } else {
                                                                                kx8Var = null;
                                                                            }
                                                                            if (kx8Var != null) {
                                                                                kx8Var2.close();
                                                                                Unit unit12 = Unit.a;
                                                                            }
                                                                            if (realCall != null) {
                                                                                realCall.cancel();
                                                                                Unit unit13 = Unit.a;
                                                                            }
                                                                            com.vungle.ads.internal.util.n.a(hn8Var);
                                                                            com.vungle.ads.internal.util.n.a(lt0VarSource);
                                                                            boolean z7 = u.a;
                                                                            StringBuilder sbA5 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                                                            sbA5.append(dVar.b());
                                                                            com.vungle.ads.internal.util.t.a("AssetDownloader", sbA5.toString());
                                                                            throw th;
                                                                        }
                                                                        i5 = i3;
                                                                        boolean z8 = u.a;
                                                                        com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                                                                        dVar.b(7);
                                                                        cVar = new c(i5, e, 1);
                                                                        if (fx8VarExecute != null) {
                                                                            kx8Var3 = fx8VarExecute.g;
                                                                        } else {
                                                                            kx8Var3 = null;
                                                                        }
                                                                        if (kx8Var3 != null && (kx8Var4 = fx8VarExecute.g) != null) {
                                                                            kx8Var4.close();
                                                                            Unit unit14 = Unit.a;
                                                                        }
                                                                        if (realCall != null) {
                                                                            realCall.cancel();
                                                                            Unit unit15 = Unit.a;
                                                                        }
                                                                        com.vungle.ads.internal.util.n.a(hn8Var);
                                                                        com.vungle.ads.internal.util.n.a(lt0VarSource);
                                                                        com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.b());
                                                                    } catch (Exception e5) {
                                                                        e = e5;
                                                                        i3 = i2;
                                                                    }
                                                                }
                                                                hn8 hn8Var3 = hn8Var;
                                                                hn8Var3.flush();
                                                                if (dVar.b() == 1) {
                                                                    dVar.b(4);
                                                                    if (eVar != null) {
                                                                        eVar.a(dVar, lVar);
                                                                    }
                                                                }
                                                                kx8Var5 = fx8VarExecute.g;
                                                                if (kx8Var5 != null) {
                                                                    kx8Var5.close();
                                                                }
                                                                realCall.cancel();
                                                                com.vungle.ads.internal.util.n.a(hn8Var3);
                                                                com.vungle.ads.internal.util.n.a(lt0VarSource);
                                                                boolean z9 = u.a;
                                                                StringBuilder sbA6 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                                                sbA6.append(dVar.b());
                                                                com.vungle.ads.internal.util.t.a("AssetDownloader", sbA6.toString());
                                                                cVar = null;
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                lVar = lVar;
                                                                file2 = file;
                                                                bVarA = bVarA;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        i5 = i5;
                                                        hn8Var = null;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                hn8Var = null;
                                            }
                                        } catch (Exception e9) {
                                            e = e9;
                                            i5 = i5;
                                            hn8Var = null;
                                            lt0VarSource = null;
                                        }
                                    } else {
                                        try {
                                            throw new m(fx8VarExecute.c);
                                        } catch (Exception e10) {
                                            e = e10;
                                        }
                                    }
                                    i5 = i5;
                                } catch (Exception e11) {
                                    e = e11;
                                    file2 = file2;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                hn8Var = null;
                                lt0VarSource = null;
                            }
                        } catch (Exception e12) {
                            e = e12;
                        }
                        hn8Var = null;
                        lt0VarSource = null;
                    } catch (Exception e13) {
                        e = e13;
                        lVar = lVar;
                        bVarA = bVarA;
                        file2 = file2;
                        hn8Var = null;
                        lt0VarSource = null;
                        fx8VarExecute = null;
                    } catch (Throwable th6) {
                        th = th6;
                        hn8Var = null;
                        lt0VarSource = null;
                        fx8VarExecute = null;
                    }
                } catch (Exception e14) {
                    e = e14;
                    lVar = lVar;
                    bVarA = bVarA;
                    hn8Var = null;
                    lt0VarSource = null;
                    fx8VarExecute = null;
                    realCall = null;
                    file2 = file2;
                } catch (Throwable th7) {
                    th = th7;
                    hn8Var = null;
                    lt0VarSource = null;
                    fx8VarExecute = null;
                    realCall = null;
                    if (fx8VarExecute != null) {
                        kx8Var = fx8VarExecute.g;
                    } else {
                        kx8Var = null;
                    }
                    if (kx8Var != null) {
                        kx8Var2.close();
                        Unit unit16 = Unit.a;
                    }
                    if (realCall != null) {
                        realCall.cancel();
                        Unit unit17 = Unit.a;
                    }
                    com.vungle.ads.internal.util.n.a(hn8Var);
                    com.vungle.ads.internal.util.n.a(lt0VarSource);
                    boolean z10 = u.a;
                    StringBuilder sbA7 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                    sbA7.append(dVar.b());
                    com.vungle.ads.internal.util.t.a("AssetDownloader", sbA7.toString());
                    throw th;
                }
                boolean z11 = u.a;
                com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                dVar.b(7);
                cVar = new c(i5, e, 1);
                if (fx8VarExecute != null) {
                    kx8Var3 = fx8VarExecute.g;
                } else {
                    kx8Var3 = null;
                }
                if (kx8Var3 != null) {
                    kx8Var4.close();
                    Unit unit18 = Unit.a;
                }
                if (realCall != null) {
                    realCall.cancel();
                    Unit unit19 = Unit.a;
                }
                com.vungle.ads.internal.util.n.a(hn8Var);
                com.vungle.ads.internal.util.n.a(lt0VarSource);
                com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.b());
            } else {
                mu8 mu8Var2 = new mu8();
                mu8Var2.h(strH);
                jd7 jd7Var2 = (jd7) this.c.getValue();
                ou8 ou8VarB2 = mu8Var2.b();
                jd7Var2.getClass();
                realCall = new RealCall(jd7Var2, ou8VarB2, false);
                fx8VarExecute = realCall.execute();
                i5 = fx8VarExecute.d;
                if (!fx8VarExecute.s()) {
                    throw new m(fx8VarExecute.c);
                }
                if (fx8VarExecute.f2807i != null) {
                    AnalyticsClient.INSTANCE.a(new k2(Sdk.SDKMetric.SDKMetricType.CACHED_ASSETS_USED), lVar.c(), strH);
                    Unit unit20 = Unit.a;
                }
                kx8VarA = a(fx8VarExecute);
                strC = fx8VarExecute.f.c("Content-Type");
                if (strC == null) {
                    strC = null;
                }
                if (strC != null) {
                    lVar.a().a(strC);
                    Unit unit21 = Unit.a;
                }
                if (kx8VarA != null) {
                    lt0VarSource = kx8VarA.getSource();
                } else {
                    lt0VarSource = null;
                }
                com.vungle.ads.internal.util.t.a("AssetDownloader", "Start download from url: " + strH + " mimeType=" + strC);
                hn8Var = new hn8(sa2.R(file2));
                i2 = i5;
                file = file2;
                if (kx8VarA != null) {
                    jContentLength = kx8VarA.getContentLength();
                } else {
                    jContentLength = 0;
                }
                dVar.b(0);
                dVar.b(jContentLength);
                dVar.a(0L);
                i4 = 0;
                dVar.a(0);
                bVarA.a(jContentLength);
                if (eVar != null) {
                    lVar = lVar;
                    eVar.a(dVar, lVar);
                } else {
                    lVar = lVar;
                }
                j = 0;
                while (true) {
                    if (lt0VarSource != null) {
                        file2 = file;
                        bVarA = bVarA;
                        j2 = lt0VarSource.read(hn8Var.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                    } else {
                        file2 = file;
                        bVarA = bVarA;
                        j2 = -1;
                    }
                    Unit unit110 = Unit.a;
                    if (j2 <= 0) {
                        break;
                        break;
                    }
                    if (lVar.e()) {
                        dVar.b(3);
                        break;
                    }
                    j3 = j2;
                    if (file2.exists()) {
                        new AssetWriteError("Asset save error " + strH).setLogEntry$vungle_ads_release(lVar.c()).logErrorNoReturnValue$vungle_ads_release();
                        throw new m("File is not existing");
                    }
                    dVar.b(1);
                    hn8Var.emit();
                    hn8Var.flush();
                    j4 = j + j3;
                    dVar.a(j4);
                    lF = bVarA.f();
                    if (lF != null) {
                        jG = lF.longValue();
                    } else {
                        jG = bVarA.g();
                    }
                    hn8Var2 = hn8Var;
                    i3 = i2;
                    long j6 = jG;
                    if (!bVarA.p()) {
                    }
                    if (jContentLength > 0) {
                        i4 = (int) ((100 * j4) / jContentLength);
                    } else {
                        i4 = i4;
                    }
                    while (dVar.a() + 1 <= Math.min(i4, 100)) {
                        dVar.b(1);
                        dVar.a(dVar.a() + 1);
                        if (dVar.a() >= 100) {
                            dVar.b(4);
                        }
                        if (eVar != null) {
                            eVar.a(dVar, lVar);
                        }
                    }
                    jContentLength = jContentLength;
                    hn8Var = hn8Var2;
                    i2 = i3;
                    j = j4;
                    bVarA = bVarA;
                    file = file2;
                    i5 = i3;
                    boolean z12 = u.a;
                    com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                    dVar.b(7);
                    cVar = new c(i5, e, 1);
                    if (fx8VarExecute != null) {
                        kx8Var3 = fx8VarExecute.g;
                    } else {
                        kx8Var3 = null;
                    }
                    if (kx8Var3 != null) {
                        kx8Var4.close();
                        Unit unit111 = Unit.a;
                    }
                    if (realCall != null) {
                        realCall.cancel();
                        Unit unit112 = Unit.a;
                    }
                    com.vungle.ads.internal.util.n.a(hn8Var);
                    com.vungle.ads.internal.util.n.a(lt0VarSource);
                    com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.b());
                }
                hn8 hn8Var4 = hn8Var;
                hn8Var4.flush();
                if (dVar.b() == 1) {
                    dVar.b(4);
                    if (eVar != null) {
                        eVar.a(dVar, lVar);
                    }
                }
                kx8Var5 = fx8VarExecute.g;
                if (kx8Var5 != null) {
                    kx8Var5.close();
                }
                realCall.cancel();
                com.vungle.ads.internal.util.n.a(hn8Var4);
                com.vungle.ads.internal.util.n.a(lt0VarSource);
                boolean z13 = u.a;
                StringBuilder sbA8 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                sbA8.append(dVar.b());
                com.vungle.ads.internal.util.t.a("AssetDownloader", sbA8.toString());
                cVar = null;
                i5 = i5;
                hn8Var = null;
                lt0VarSource = null;
                boolean z14 = u.a;
                com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                dVar.b(7);
                cVar = new c(i5, e, 1);
                if (fx8VarExecute != null) {
                    kx8Var3 = fx8VarExecute.g;
                } else {
                    kx8Var3 = null;
                }
                if (kx8Var3 != null) {
                    kx8Var4.close();
                    Unit unit113 = Unit.a;
                }
                if (realCall != null) {
                    realCall.cancel();
                    Unit unit114 = Unit.a;
                }
                com.vungle.ads.internal.util.n.a(hn8Var);
                com.vungle.ads.internal.util.n.a(lt0VarSource);
                com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.b());
            }
        } catch (Exception e15) {
            e = e15;
            lVar = lVar;
            bVarA = bVarA;
            file2 = file2;
            hn8Var = null;
            lt0VarSource = null;
            fx8VarExecute = null;
            realCall = null;
        } catch (Throwable th8) {
            th = th8;
            hn8Var = null;
            lt0VarSource = null;
            fx8VarExecute = null;
            realCall = null;
        }
        iB = dVar.b();
        if (iB == 7 || iB == 0) {
            return cVar;
        }
        if (iB == 3) {
            com.vungle.ads.internal.util.t.a("AssetDownloader", "On cancel " + lVar);
            if (eVar != null) {
                eVar.a(dVar, lVar);
            }
        } else {
            com.vungle.ads.internal.util.t.a("AssetDownloader", "On success " + lVar);
            if (eVar != null) {
                eVar.a(file2, lVar);
            }
            iB2 = lVar.b();
            if (iB2 > 0) {
                AnalyticsClient analyticsClient3 = AnalyticsClient.INSTANCE;
                Sdk.SDKMetric.SDKMetricType sDKMetricType3 = Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS;
                com.vungle.ads.internal.util.s sVarC3 = lVar.c();
                StringBuilder sbM3 = js1.m(iB2, "retryCount=", " url=");
                sbM3.append(lVar.a().h());
                analyticsClient3.c(sDKMetricType3, 1L, sVarC3, sbM3.toString());
            }
        }
        return null;
    }

    public static final void a(i iVar, l lVar, e eVar) {
        iVar.getClass();
        iVar.d.remove(lVar);
        c cVar = new c(-1, new OutOfMemory("Failed to execute download request: " + lVar.a().h()), 4);
        if (eVar != null) {
            eVar.a(cVar, lVar);
        }
    }

    public final void a() {
        for (l lVar : this.d) {
            if (lVar != null && !lVar.e.get()) {
                lVar.e.set(true);
            }
        }
        this.d.clear();
    }

    public final void a(l lVar, e eVar) {
        this.d.add(lVar);
        this.a.a(new g(this, lVar, eVar), new shb(this, 21, lVar, eVar));
    }
}
