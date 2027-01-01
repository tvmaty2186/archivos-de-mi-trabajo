package defpackage;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.internal.measurement.zzdz;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.internal.playcore_hsdp.zzc;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzjm;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzq;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.iab.omid.library.appodeal.adsession.AdSessionConfiguration;
import com.iab.omid.library.appodeal.adsession.AdSessionContext;
import com.iab.omid.library.appodeal.adsession.CreativeType;
import com.iab.omid.library.appodeal.adsession.ImpressionType;
import com.iab.omid.library.appodeal.adsession.Owner;
import com.iab.omid.library.appodeal.adsession.Partner;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.internal.q;
import io.bidmachine.internal.r;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class y7a implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public /* synthetic */ Object c;

    public y7a(aec aecVar, zzbz zzbzVar, aec aecVar2) {
        this.a = 13;
        this.b = zzbzVar;
        this.c = aecVar;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x030b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0321  */
    /* JADX WARN: Code duplicated, block: B:116:0x0322 A[Catch: NotFoundException -> 0x0327, TRY_LEAVE, TryCatch #1 {NotFoundException -> 0x0327, blocks: (B:113:0x030d, B:116:0x0322), top: B:366:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0336  */
    /* JADX WARN: Code duplicated, block: B:123:0x033c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0348  */
    /* JADX WARN: Code duplicated, block: B:127:0x0352  */
    /* JADX WARN: Code duplicated, block: B:130:0x0365  */
    /* JADX WARN: Code duplicated, block: B:132:0x0369  */
    /* JADX WARN: Code duplicated, block: B:133:0x0370  */
    /* JADX WARN: Code duplicated, block: B:136:0x038d  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:140:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:141:0x03df  */
    /* JADX WARN: Code duplicated, block: B:144:0x0405  */
    /* JADX WARN: Code duplicated, block: B:150:0x0445  */
    /* JADX WARN: Code duplicated, block: B:158:0x0466 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0468  */
    /* JADX WARN: Code duplicated, block: B:161:0x0485  */
    /* JADX WARN: Code duplicated, block: B:164:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:170:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:172:0x0502  */
    /* JADX WARN: Code duplicated, block: B:173:0x051a A[PHI: r34
      0x051a: PHI (r34v2 hhc) = (r34v0 hhc), (r34v3 hhc) binds: [B:171:0x0500, B:169:0x04eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:175:0x0528 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x053b  */
    /* JADX WARN: Code duplicated, block: B:189:0x055a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x0593  */
    /* JADX WARN: Code duplicated, block: B:202:0x0596  */
    /* JADX WARN: Code duplicated, block: B:203:0x059f  */
    /* JADX WARN: Code duplicated, block: B:206:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:209:0x05da  */
    /* JADX WARN: Code duplicated, block: B:212:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:213:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:215:0x060b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x0621  */
    /* JADX WARN: Code duplicated, block: B:221:0x062f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x0653  */
    /* JADX WARN: Code duplicated, block: B:234:0x0672 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:245:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:247:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:249:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:253:0x0701  */
    /* JADX WARN: Code duplicated, block: B:256:0x071d  */
    /* JADX WARN: Code duplicated, block: B:261:0x0736  */
    /* JADX WARN: Code duplicated, block: B:263:0x073c  */
    /* JADX WARN: Code duplicated, block: B:265:0x0749  */
    /* JADX WARN: Code duplicated, block: B:268:0x075b  */
    /* JADX WARN: Code duplicated, block: B:271:0x076f  */
    /* JADX WARN: Code duplicated, block: B:275:0x077b  */
    /* JADX WARN: Code duplicated, block: B:279:0x0790 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:280:0x0791 A[Catch: NameNotFoundException -> 0x07a4, TryCatch #2 {NameNotFoundException -> 0x07a4, blocks: (B:277:0x078a, B:280:0x0791, B:282:0x079f), top: B:368:0x078a }] */
    /* JADX WARN: Code duplicated, block: B:288:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:289:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:291:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:294:0x07df  */
    /* JADX WARN: Code duplicated, block: B:295:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:297:0x081a  */
    /* JADX WARN: Code duplicated, block: B:299:0x0836  */
    /* JADX WARN: Code duplicated, block: B:300:0x0844  */
    /* JADX WARN: Code duplicated, block: B:303:0x0855  */
    /* JADX WARN: Code duplicated, block: B:305:0x0887  */
    /* JADX WARN: Code duplicated, block: B:309:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:318:0x0913  */
    /* JADX WARN: Code duplicated, block: B:320:0x0922  */
    /* JADX WARN: Code duplicated, block: B:322:0x092a  */
    /* JADX WARN: Code duplicated, block: B:323:0x092d  */
    /* JADX WARN: Code duplicated, block: B:325:0x0935  */
    /* JADX WARN: Code duplicated, block: B:32:0x0162 A[Catch: NameNotFoundException -> 0x018a, TryCatch #0 {NameNotFoundException -> 0x018a, blocks: (B:30:0x0157, B:32:0x0162, B:34:0x016e), top: B:364:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x094b  */
    /* JADX WARN: Code duplicated, block: B:336:0x098d  */
    /* JADX WARN: Code duplicated, block: B:340:0x09a4  */
    /* JADX WARN: Code duplicated, block: B:342:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:344:0x09de  */
    /* JADX WARN: Code duplicated, block: B:347:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:349:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:34:0x016e A[Catch: NameNotFoundException -> 0x018a, TRY_LEAVE, TryCatch #0 {NameNotFoundException -> 0x018a, blocks: (B:30:0x0157, B:32:0x0162, B:34:0x016e), top: B:364:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:352:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:366:0x030d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0173  */
    /* JADX WARN: Code duplicated, block: B:385:0x065d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:? A[LOOP:0: B:227:0x064d->B:386:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0181  */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x03df, please report this as an issue */
    private final void a() {
        String str;
        String string;
        String str2;
        String str3;
        PackageInfo packageInfo;
        CharSequence applicationLabel;
        String str4;
        Integer numValueOf;
        String[] stringArray;
        List listAsList;
        qfc qfcVar;
        pdc pdcVar;
        String strP;
        zzdz zzdzVar;
        Context context;
        long j;
        bfc bfcVar;
        zcc zccVar;
        boolean z;
        h20 h20Var;
        zt9 zt9Var;
        xec xecVarR;
        zzjm zzjmVarO;
        zzjm zzjmVarO2;
        zzjm zzjmVar;
        hhc hhcVar;
        xec xecVar;
        xec xecVar2;
        oec oecVar;
        zzjm zzjmVarO3;
        zzjm zzjmVarO4;
        Boolean boolA;
        boolean z2;
        bfc bfcVar2;
        mbc mbcVarB;
        Iterator it;
        Boolean boolQ;
        boolean zBooleanValue;
        cfc cfcVar;
        hhc hhcVar2;
        String strQ;
        String string2;
        String str5;
        h20 h20Var2;
        oec oecVar2;
        Boolean boolValueOf;
        boolean zF;
        SharedPreferences sharedPreferences;
        boolean zContains;
        Boolean boolQ2;
        idc idcVarJ;
        idc idcVarJ2;
        zcc zccVar2;
        long jMax;
        PackageManager packageManager;
        ServiceInfo serviceInfo;
        oec oecVar3;
        IntentFilter intentFilter;
        Iterator it2;
        String string3;
        String string4;
        oec oecVar4 = (oec) this.c;
        fac facVar = oecVar4.g;
        odc odcVar = oecVar4.f3800i;
        ydc ydcVar = oecVar4.f3799h;
        zec zecVar = (zec) this.b;
        gec gecVar = oecVar4.j;
        AtomicInteger atomicInteger = oecVar4.H;
        oec.e(gecVar);
        gecVar.I();
        obc obcVar = new obc(oecVar4);
        obcVar.K();
        oecVar4.v = obcVar;
        long j2 = zecVar.f;
        idc idcVar = new idc(oecVar4);
        idcVar.q = 0L;
        idcVar.r = null;
        idcVar.j = j2;
        idcVar.O();
        oecVar4.w = idcVar;
        kdc kdcVar = new kdc(oecVar4);
        kdcVar.O();
        oecVar4.t = kdcVar;
        xfc xfcVar = new xfc(oecVar4);
        xfcVar.O();
        oecVar4.u = xfcVar;
        hhc hhcVar3 = oecVar4.l;
        if (hhcVar3.c) {
            j2b.h("Can't initialize twice");
            return;
        }
        hhcVar3.I();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                hhcVar3.zzj().j.a("Utils falling back to Random for random id");
            }
        }
        hhcVar3.e.set(jNextLong);
        ((oec) hhcVar3.b).H.incrementAndGet();
        hhcVar3.c = true;
        if (ydcVar.c) {
            j2b.h("Can't initialize twice");
            return;
        }
        SharedPreferences sharedPreferences2 = ((oec) ydcVar.b).a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        ydcVar.d = sharedPreferences2;
        boolean z3 = sharedPreferences2.getBoolean("has_been_opened", false);
        ydcVar.t = z3;
        if (!z3) {
            SharedPreferences.Editor editorEdit = ydcVar.d.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        ydcVar.g = new eu7(ydcVar, Math.max(0L, ((Long) vbc.d.a(null)).longValue()));
        ((oec) ydcVar.b).H.incrementAndGet();
        ydcVar.c = true;
        idc idcVar2 = oecVar4.w;
        if (idcVar2.c) {
            j2b.h("Can't initialize twice");
            return;
        }
        oec oecVar5 = (oec) idcVar2.b;
        Context context2 = oecVar5.a;
        String str6 = oecVar5.s;
        String str7 = oecVar5.b;
        String packageName = context2.getPackageName();
        Context context3 = oecVar5.a;
        PackageManager packageManager2 = context3.getPackageManager();
        String str8 = "";
        String installerPackageName = "unknown";
        String str9 = "Unknown";
        int i2 = Integer.MIN_VALUE;
        if (packageManager2 == null) {
            idcVar2.zzj().g.b("PackageManager is null, app identity information might be inaccurate. appId", odc.O(packageName));
            packageManager2 = packageManager2;
            str2 = "unknown";
            str3 = "Unknown";
            string = str3;
        } else {
            try {
                installerPackageName = packageManager2.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                idcVar2.zzj().g.b("Error retrieving app installer package name. appId", odc.O(packageName));
            }
            String str10 = installerPackageName;
            try {
                if (str10 == null) {
                    str10 = "manual_install";
                } else {
                    if ("com.android.vending".equals(str10)) {
                        str = "";
                    }
                    packageInfo = packageManager2.getPackageInfo(context3.getPackageName(), 0);
                    if (packageInfo != null) {
                        applicationLabel = packageManager2.getApplicationLabel(packageInfo.applicationInfo);
                        if (TextUtils.isEmpty(applicationLabel)) {
                            string = "Unknown";
                        } else {
                            string = applicationLabel.toString();
                        }
                        try {
                            str4 = packageInfo.versionName;
                            try {
                                i2 = packageInfo.versionCode;
                                str9 = str4;
                            } catch (PackageManager.NameNotFoundException unused2) {
                                str9 = str4;
                                idcVar2.zzj().g.c("Error retrieving package info. appId, appName", odc.O(packageName), string);
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                        }
                    } else {
                        string = "Unknown";
                    }
                    str2 = str;
                    str3 = str9;
                }
                packageInfo = packageManager2.getPackageInfo(context3.getPackageName(), 0);
                if (packageInfo != null) {
                    applicationLabel = packageManager2.getApplicationLabel(packageInfo.applicationInfo);
                    if (TextUtils.isEmpty(applicationLabel)) {
                        string = applicationLabel.toString();
                    } else {
                        string = "Unknown";
                    }
                    str4 = packageInfo.versionName;
                    i2 = packageInfo.versionCode;
                    str9 = str4;
                } else {
                    string = "Unknown";
                }
            } catch (PackageManager.NameNotFoundException unused4) {
                string = "Unknown";
            }
            str = str10;
            str2 = str;
            str3 = str9;
        }
        int i3 = i2;
        idcVar2.d = packageName;
        idcVar2.g = str2;
        idcVar2.e = str3;
        idcVar2.f = i3;
        idcVar2.f3016h = string;
        idcVar2.f3017i = 0L;
        boolean z4 = !TextUtils.isEmpty(str7) && "am".equals(oecVar5.c);
        int iH = oecVar5.h();
        switch (iH) {
            case 0:
                idcVar2.zzj().o.a("App measurement collection enabled");
                break;
            case 1:
                idcVar2.zzj().m.a("App measurement deactivated via the manifest");
                break;
            case 2:
                idcVar2.zzj().o.a("App measurement deactivated via the init parameters");
                break;
            case 3:
                idcVar2.zzj().m.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                idcVar2.zzj().m.a("App measurement disabled via the manifest");
                break;
            case 5:
                idcVar2.zzj().o.a("App measurement disabled via the init parameters");
                break;
            case 6:
                idcVar2.zzj().l.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                idcVar2.zzj().m.a("App measurement disabled via the global data collection setting");
                break;
            case 8:
                idcVar2.zzj().m.a("App measurement disabled due to denied storage consent");
                break;
            default:
                idcVar2.zzj().m.a("App measurement disabled");
                idcVar2.zzj().f3792h.a("Invalid scion state in identity");
                break;
        }
        boolean z5 = iH == 0;
        idcVar2.n = "";
        idcVar2.o = "";
        if (z4) {
            idcVar2.o = str7;
        }
        try {
            Preconditions.checkNotNull(context3);
            Resources resources = context3.getResources();
            int identifier = resources.getIdentifier(AndroidGoogleAppIdDataSource.GOOGLE_APP_ID_RESOURCE_NAME, "string", !TextUtils.isEmpty(str6) ? str6 : hec.a(context3));
            if (identifier == 0) {
                string3 = null;
            } else {
                try {
                    string3 = resources.getString(identifier);
                } catch (Resources.NotFoundException unused5) {
                    string3 = null;
                }
            }
            if (!TextUtils.isEmpty(string3)) {
                str8 = string3;
            }
            idcVar2.n = str8;
            if (!TextUtils.isEmpty(string3)) {
                Preconditions.checkNotNull(context3);
                Resources resources2 = context3.getResources();
                int identifier2 = resources2.getIdentifier("admob_app_id", "string", !TextUtils.isEmpty(str6) ? str6 : hec.a(context3));
                if (identifier2 == 0) {
                    string4 = null;
                } else {
                    try {
                        string4 = resources2.getString(identifier2);
                    } catch (Resources.NotFoundException unused6) {
                        string4 = null;
                    }
                }
                idcVar2.o = string4;
            }
            if (z5) {
                idcVar2.zzj().o.c("App measurement enabled for app package, google app id", idcVar2.d, TextUtils.isEmpty(idcVar2.n) ? idcVar2.o : idcVar2.n);
            }
        } catch (IllegalStateException e) {
            idcVar2.zzj().g.c("Fetching Google App Id failed with exception. appId", odc.O(packageName), e);
        }
        idcVar2.k = null;
        fac facVar2 = oecVar5.g;
        facVar2.getClass();
        Preconditions.checkNotEmpty("analytics.safelisted_events");
        Bundle bundleL = facVar2.L();
        if (bundleL != null) {
            if (bundleL.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleL.getInt("analytics.safelisted_events"));
            }
            if (numValueOf == null) {
                listAsList = null;
            } else {
                try {
                    stringArray = ((oec) facVar2.b).a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = null;
                    } else {
                        listAsList = Arrays.asList(stringArray);
                    }
                } catch (Resources.NotFoundException e2) {
                    facVar2.zzj().g.b("Failed to load string array from metadata: resource not found", e2);
                }
            }
            if (listAsList == null) {
                idcVar2.k = listAsList;
            } else if (listAsList.isEmpty()) {
                idcVar2.zzj().l.a("Safelisted event list is empty. Ignoring");
            } else {
                it2 = listAsList.iterator();
                do {
                    if (it2.hasNext()) {
                        idcVar2.k = listAsList;
                    }
                } while (idcVar2.H().E0("safelisted event", (String) it2.next()));
            }
            if (packageManager2 != null) {
                idcVar2.m = InstantApps.isInstantApp(context3) ? 1 : 0;
            } else {
                idcVar2.m = 0;
            }
            ((oec) idcVar2.b).H.incrementAndGet();
            idcVar2.c = true;
            qfcVar = new qfc(oecVar4);
            qfcVar.O();
            oecVar4.x = qfcVar;
            if (!qfcVar.c) {
                j2b.h("Can't initialize twice");
                return;
            }
            qfcVar.d = (JobScheduler) ((oec) qfcVar.b).a.getSystemService("jobscheduler");
            ((oec) qfcVar.b).H.incrementAndGet();
            qfcVar.c = true;
            oec.e(odcVar);
            pdcVar = odcVar.m;
            pdcVar.b("App measurement initialized, version", 114010L);
            oec.e(odcVar);
            pdcVar.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
            strP = idcVar.P();
            if (TextUtils.isEmpty(oecVar4.b)) {
                if (hhcVar3.K0(strP, facVar.d)) {
                    oec.e(odcVar);
                    pdcVar.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                } else {
                    oec.e(odcVar);
                    pdcVar.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strP);
                }
            }
            oec.e(odcVar);
            odcVar.n.a("Debug-level message logging enabled");
            if (oecVar4.F != atomicInteger.get()) {
                oec.e(odcVar);
                odcVar.g.c("Not all components initialized", Integer.valueOf(oecVar4.F), Integer.valueOf(atomicInteger.get()));
            }
            oecVar4.y = true;
            zzdzVar = zecVar.g;
            context = oecVar4.a;
            j = oecVar4.I;
            bfcVar = oecVar4.p;
            oec.e(gecVar);
            gecVar.I();
            zccVar = vbc.L0;
            if (facVar.R(null, zccVar) || oecVar4.m().Q() != zzgf.zzo.zza.CLIENT_UPLOAD_ELIGIBLE) {
                z = false;
            } else {
                z = true;
            }
            if (!zzoy.zza() && facVar.R(null, vbc.Q0)) {
                oec.b(hhcVar3);
                hhcVar3.I();
                if (hhcVar3.Q0() == 1) {
                    oec.b(hhcVar3);
                    oecVar3 = (oec) hhcVar3.b;
                    hhcVar3.I();
                    intentFilter = new IntentFilter();
                    intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    if (oecVar3.g.R(null, zccVar)) {
                        intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    }
                    pq1.registerReceiver(oecVar3.a, new zzq(oecVar3), intentFilter, 2);
                    hhcVar3.zzj().n.a("Registered app receiver");
                } else if (z) {
                    oec.b(hhcVar3);
                    oecVar3 = (oec) hhcVar3.b;
                    hhcVar3.I();
                    intentFilter = new IntentFilter();
                    intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    if (oecVar3.g.R(null, zccVar)) {
                        intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    }
                    pq1.registerReceiver(oecVar3.a, new zzq(oecVar3), intentFilter, 2);
                    hhcVar3.zzj().n.a("Registered app receiver");
                }
            } else if (z) {
                oec.b(hhcVar3);
                oecVar3 = (oec) hhcVar3.b;
                hhcVar3.I();
                intentFilter = new IntentFilter();
                intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                if (oecVar3.g.R(null, zccVar)) {
                    intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                }
                pq1.registerReceiver(oecVar3.a, new zzq(oecVar3), intentFilter, 2);
                hhcVar3.zzj().n.a("Registered app receiver");
            }
            if (z) {
                oecVar4.m().P(((Long) vbc.y.a(null)).longValue());
            }
            oec.b(ydcVar);
            h20 h20Var3 = ydcVar.x;
            h20Var = ydcVar.f4623i;
            zt9Var = ydcVar.f4622h;
            xecVarR = ydcVar.R();
            int i4 = xecVarR.b;
            zzjmVarO = facVar.O("google_analytics_default_allow_ad_storage", false);
            zzjmVarO2 = facVar.O("google_analytics_default_allow_analytics_storage", false);
            zzjmVar = zzjm.UNINITIALIZED;
            if (zzjmVarO == zzjmVar || zzjmVarO2 != zzjmVar) {
                hhcVar = hhcVar3;
                if (xec.h(-10, ydcVar.P().getInt("consent_source", 100))) {
                    EnumMap enumMap = new EnumMap(zzjj$zza.class);
                    enumMap.put(zzjj$zza.AD_STORAGE, zzjmVarO);
                    enumMap.put(zzjj$zza.ANALYTICS_STORAGE, zzjmVarO2);
                    xecVar = new xec(enumMap, -10);
                }
                if (xecVar != null) {
                    oec.c(bfcVar);
                    bfcVar.a0(xecVar, true);
                    xecVar2 = xecVar;
                } else {
                    xecVar2 = xecVarR;
                }
                oec.c(bfcVar);
                oecVar = (oec) bfcVar.b;
                bfcVar.Z(xecVar2);
                ydcVar.I();
                int i5 = mbc.c(ydcVar.P().getString("dma_consent_settings", null)).a;
                zzjmVarO3 = facVar.O("google_analytics_default_allow_ad_personalization_signals", true);
                if (zzjmVarO3 != zzjmVar) {
                    oec.e(odcVar);
                    odcVar.o.b("Default ad personalization consent from Manifest", zzjmVarO3);
                }
                zzjmVarO4 = facVar.O("google_analytics_default_allow_ad_user_data", true);
                if (zzjmVarO4 == zzjmVar && xec.h(-10, i5)) {
                    oec.c(bfcVar);
                    EnumMap enumMap2 = new EnumMap(zzjj$zza.class);
                    enumMap2.put(zzjj$zza.AD_USER_DATA, zzjmVarO4);
                    bfcVar.Y(new mbc(enumMap2, -10, (Boolean) null, (String) null), true);
                } else {
                    if (!TextUtils.isEmpty(oecVar4.j().Q()) || (i5 != 0 && i5 != 30)) {
                        if (TextUtils.isEmpty(oecVar4.j().Q()) && zzdzVar != null && zzdzVar.zzg != null && xec.h(30, i5)) {
                            mbcVarB = mbc.b(30, zzdzVar.zzg);
                            it = mbcVarB.e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                                    oec.c(bfcVar);
                                    bfcVar.Y(mbcVarB, true);
                                    break;
                                }
                            }
                        }
                        if (TextUtils.isEmpty(oecVar4.j().Q()) && zzdzVar != null && zzdzVar.zzg != null && ydcVar.o.j() == null && (boolA = mbc.a(zzdzVar.zzg)) != null) {
                            oec.c(bfcVar);
                            z2 = false;
                            bfcVar.X(zzdzVar.zze, "allow_personalized_ads", boolA.toString(), false, oecVar.n.currentTimeMillis());
                            bfcVar2 = bfcVar;
                        }
                        boolQ = facVar.Q("google_analytics_tcf_data_enabled");
                        if (boolQ == null) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = boolQ.booleanValue();
                        }
                        if (zBooleanValue) {
                            oec.e(odcVar);
                            odcVar.n.a("TCF client enabled.");
                            oec.c(bfcVar2);
                            bfcVar2.I();
                            bfcVar2.zzj().n.a("Register tcfPrefChangeListener.");
                            if (bfcVar2.v == null) {
                                bfcVar2.w = new ifc(bfcVar2, oecVar, 2);
                                r6c r6cVar = new r6c();
                                r6cVar.b = bfcVar2;
                                bfcVar2.v = r6cVar;
                            }
                            bfcVar2.G().O().registerOnSharedPreferenceChangeListener(bfcVar2.v);
                            oec.c(bfcVar2);
                            bfcVar2.h0();
                        }
                        if (zt9Var.f() == 0) {
                            oec.e(odcVar);
                            odcVar.o.b("Persisting first open", Long.valueOf(j));
                            zt9Var.g(j);
                        }
                        oec.c(bfcVar2);
                        cfcVar = bfcVar2.s;
                        if (cfcVar.c() && cfcVar.d()) {
                            ydc ydcVar2 = cfcVar.a.f3799h;
                            oec.b(ydcVar2);
                            ydcVar2.y.k(null);
                        }
                        if (oecVar4.g()) {
                            hhcVar2 = hhcVar;
                            if (TextUtils.isEmpty(oecVar4.j().Q())) {
                                idcVarJ2 = oecVar4.j();
                                idcVarJ2.N();
                                if (TextUtils.isEmpty(idcVarJ2.o)) {
                                    h20Var2 = h20Var;
                                    oecVar2 = oecVar4;
                                } else {
                                    oecVar4.o();
                                    strQ = oecVar4.j().Q();
                                    ydcVar.I();
                                    string2 = ydcVar.P().getString("gmp_app_id", null);
                                    idc idcVarJ3 = oecVar4.j();
                                    idcVarJ3.N();
                                    str5 = idcVarJ3.o;
                                    ydcVar.I();
                                    if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                                        oec.e(odcVar);
                                        odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                                        ydcVar.I();
                                        ydcVar.I();
                                        if (ydcVar.P().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit2 = ydcVar.P().edit();
                                        editorEdit2.clear();
                                        editorEdit2.apply();
                                        if (boolValueOf != null) {
                                            ydcVar.I();
                                            SharedPreferences.Editor editorEdit3 = ydcVar.P().edit();
                                            editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit3.apply();
                                        }
                                        oecVar4.k().R();
                                        oecVar2 = oecVar4;
                                        oecVar2.u.U();
                                        oecVar2.u.T();
                                        zt9Var.g(j);
                                        h20Var2 = h20Var;
                                        h20Var2.k(null);
                                    } else {
                                        h20Var2 = h20Var;
                                        oecVar2 = oecVar4;
                                    }
                                    String strQ2 = oecVar2.j().Q();
                                    ydcVar.I();
                                    SharedPreferences.Editor editorEdit4 = ydcVar.P().edit();
                                    editorEdit4.putString("gmp_app_id", strQ2);
                                    editorEdit4.apply();
                                    idc idcVarJ4 = oecVar2.j();
                                    idcVarJ4.N();
                                    String str11 = idcVarJ4.o;
                                    ydcVar.I();
                                    SharedPreferences.Editor editorEdit5 = ydcVar.P().edit();
                                    editorEdit5.putString("admob_app_id", str11);
                                    editorEdit5.apply();
                                }
                            } else {
                                oecVar4.o();
                                strQ = oecVar4.j().Q();
                                ydcVar.I();
                                string2 = ydcVar.P().getString("gmp_app_id", null);
                                idc idcVarJ5 = oecVar4.j();
                                idcVarJ5.N();
                                str5 = idcVarJ5.o;
                                ydcVar.I();
                                if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                                    oec.e(odcVar);
                                    odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                                    ydcVar.I();
                                    ydcVar.I();
                                    if (ydcVar.P().contains("measurement_enabled")) {
                                        boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    SharedPreferences.Editor editorEdit6 = ydcVar.P().edit();
                                    editorEdit6.clear();
                                    editorEdit6.apply();
                                    if (boolValueOf != null) {
                                        ydcVar.I();
                                        SharedPreferences.Editor editorEdit7 = ydcVar.P().edit();
                                        editorEdit7.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                        editorEdit7.apply();
                                    }
                                    oecVar4.k().R();
                                    oecVar2 = oecVar4;
                                    oecVar2.u.U();
                                    oecVar2.u.T();
                                    zt9Var.g(j);
                                    h20Var2 = h20Var;
                                    h20Var2.k(null);
                                } else {
                                    h20Var2 = h20Var;
                                    oecVar2 = oecVar4;
                                }
                                String strQ3 = oecVar2.j().Q();
                                ydcVar.I();
                                SharedPreferences.Editor editorEdit8 = ydcVar.P().edit();
                                editorEdit8.putString("gmp_app_id", strQ3);
                                editorEdit8.apply();
                                idc idcVarJ6 = oecVar2.j();
                                idcVarJ6.N();
                                String str12 = idcVarJ6.o;
                                ydcVar.I();
                                SharedPreferences.Editor editorEdit9 = ydcVar.P().edit();
                                editorEdit9.putString("admob_app_id", str12);
                                editorEdit9.apply();
                            }
                            if (!ydcVar.R().i(zzjj$zza.ANALYTICS_STORAGE)) {
                                h20Var2.k(null);
                            }
                            oec.c(bfcVar2);
                            bfcVar2.k0(h20Var2.j());
                            oec.b(hhcVar2);
                            try {
                                ((oec) hhcVar2.b).a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                            } catch (ClassNotFoundException unused7) {
                                if (!TextUtils.isEmpty(h20Var3.j())) {
                                    oec.e(odcVar);
                                    odcVar.j.a("Remote config removed with active feature rollouts");
                                    h20Var3.k(null);
                                }
                            }
                            if (TextUtils.isEmpty(oecVar2.j().Q())) {
                                idcVarJ = oecVar2.j();
                                idcVarJ.N();
                                if (!TextUtils.isEmpty(idcVarJ.o)) {
                                    zF = oecVar2.f();
                                    sharedPreferences = ydcVar.d;
                                    if (sharedPreferences == null) {
                                        zContains = z2;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains && ((boolQ2 = facVar.Q("firebase_analytics_collection_deactivated")) == null || !boolQ2.booleanValue())) {
                                        ydcVar.N(!zF);
                                    }
                                    if (zF) {
                                        oec.c(bfcVar2);
                                        bfcVar2.e0();
                                    }
                                    ngc ngcVar = oecVar2.k;
                                    oec.c(ngcVar);
                                    ngcVar.f.b();
                                    oecVar2.n().Q(new AtomicReference());
                                    xfc xfcVarN = oecVar2.n();
                                    Bundle bundleB = ydcVar.A.b();
                                    xfcVarN.I();
                                    xfcVarN.N();
                                    xfcVarN.S(new ky0(xfcVarN, xfcVarN.a0(false), bundleB, false, 27));
                                }
                            } else {
                                zF = oecVar2.f();
                                sharedPreferences = ydcVar.d;
                                if (sharedPreferences == null) {
                                    zContains = z2;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    ydcVar.N(!zF);
                                }
                                if (zF) {
                                    oec.c(bfcVar2);
                                    bfcVar2.e0();
                                }
                                ngc ngcVar2 = oecVar2.k;
                                oec.c(ngcVar2);
                                ngcVar2.f.b();
                                oecVar2.n().Q(new AtomicReference());
                                xfc xfcVarN2 = oecVar2.n();
                                Bundle bundleB2 = ydcVar.A.b();
                                xfcVarN2.I();
                                xfcVarN2.N();
                                xfcVarN2.S(new ky0(xfcVarN2, xfcVarN2.a0(false), bundleB2, false, 27));
                            }
                        } else {
                            if (oecVar4.f()) {
                                oec.b(hhcVar);
                                hhcVar2 = hhcVar;
                                if (!hhcVar2.L0("android.permission.INTERNET")) {
                                    oec.e(odcVar);
                                    odcVar.g.a("App is missing INTERNET permission");
                                }
                                if (!hhcVar2.L0("android.permission.ACCESS_NETWORK_STATE")) {
                                    oec.e(odcVar);
                                    odcVar.g.a("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                if (!Wrappers.packageManager(context).isCallerInstantApp() && !facVar.U()) {
                                    if (!hhc.p0(context)) {
                                        oec.e(odcVar);
                                        odcVar.g.a("AppMeasurementReceiver not registered/enabled");
                                    }
                                    Preconditions.checkNotNull(context);
                                    try {
                                        packageManager = context.getPackageManager();
                                        if (packageManager != null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) {
                                            oec.e(odcVar);
                                            odcVar.g.a("AppMeasurementService not registered/enabled");
                                        }
                                    } catch (PackageManager.NameNotFoundException unused8) {
                                    }
                                }
                                oec.e(odcVar);
                                odcVar.g.a("Uploading is not possible. App measurement disabled");
                            } else {
                                hhcVar2 = hhcVar;
                            }
                            oecVar2 = oecVar4;
                        }
                        if (zzoy.zza() && facVar.R(null, vbc.Q0)) {
                            oec.b(hhcVar2);
                            hhcVar2.I();
                            if (hhcVar2.Q0() == 1) {
                                zccVar2 = vbc.r0;
                                if (((Integer) zccVar2.a(null)).intValue() > 0) {
                                    jMax = Math.max(500L, ((((long) ((Integer) zccVar2.a(null)).intValue()) * 1000) + ((long) new Random().nextInt(5000))) - oecVar2.n.elapsedRealtime());
                                    if (jMax > 500) {
                                        oec.e(odcVar);
                                        odcVar.o.b("Waiting to fetch trigger URIs until some time after boot. Delay in millis", Long.valueOf(jMax));
                                    }
                                    oec.c(bfcVar2);
                                    bfcVar2.I();
                                    if (bfcVar2.m == null) {
                                        bfcVar2.m = new ifc(bfcVar2, oecVar, 0);
                                    }
                                    bfcVar2.m.b(jMax);
                                } else {
                                    oec.c(bfcVar2);
                                    nec necVar = new nec(0);
                                    necVar.b = bfcVar2;
                                    new Thread(necVar).start();
                                }
                            }
                        }
                        ydcVar.q.a(true);
                    }
                    oec.c(bfcVar);
                    bfcVar.Y(new mbc(-10, (String) null, (Boolean) null, (Boolean) null), true);
                }
                bfcVar2 = bfcVar;
                z2 = false;
                boolQ = facVar.Q("google_analytics_tcf_data_enabled");
                if (boolQ == null) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = boolQ.booleanValue();
                }
                if (zBooleanValue) {
                    oec.e(odcVar);
                    odcVar.n.a("TCF client enabled.");
                    oec.c(bfcVar2);
                    bfcVar2.I();
                    bfcVar2.zzj().n.a("Register tcfPrefChangeListener.");
                    if (bfcVar2.v == null) {
                        bfcVar2.w = new ifc(bfcVar2, oecVar, 2);
                        r6c r6cVar2 = new r6c();
                        r6cVar2.b = bfcVar2;
                        bfcVar2.v = r6cVar2;
                    }
                    bfcVar2.G().O().registerOnSharedPreferenceChangeListener(bfcVar2.v);
                    oec.c(bfcVar2);
                    bfcVar2.h0();
                }
                if (zt9Var.f() == 0) {
                    oec.e(odcVar);
                    odcVar.o.b("Persisting first open", Long.valueOf(j));
                    zt9Var.g(j);
                }
                oec.c(bfcVar2);
                cfcVar = bfcVar2.s;
                if (cfcVar.c()) {
                    ydc ydcVar3 = cfcVar.a.f3799h;
                    oec.b(ydcVar3);
                    ydcVar3.y.k(null);
                }
                if (oecVar4.g()) {
                    if (oecVar4.f()) {
                        oec.b(hhcVar);
                        hhcVar2 = hhcVar;
                        if (!hhcVar2.L0("android.permission.INTERNET")) {
                            oec.e(odcVar);
                            odcVar.g.a("App is missing INTERNET permission");
                        }
                        if (!hhcVar2.L0("android.permission.ACCESS_NETWORK_STATE")) {
                            oec.e(odcVar);
                            odcVar.g.a("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        if (!Wrappers.packageManager(context).isCallerInstantApp()) {
                            if (!hhc.p0(context)) {
                                oec.e(odcVar);
                                odcVar.g.a("AppMeasurementReceiver not registered/enabled");
                            }
                            Preconditions.checkNotNull(context);
                            packageManager = context.getPackageManager();
                            if (packageManager != null) {
                            }
                            oec.e(odcVar);
                            odcVar.g.a("AppMeasurementService not registered/enabled");
                        }
                        oec.e(odcVar);
                        odcVar.g.a("Uploading is not possible. App measurement disabled");
                    } else {
                        hhcVar2 = hhcVar;
                    }
                    oecVar2 = oecVar4;
                } else {
                    hhcVar2 = hhcVar;
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        idcVarJ2 = oecVar4.j();
                        idcVarJ2.N();
                        if (TextUtils.isEmpty(idcVarJ2.o)) {
                            oecVar4.o();
                            strQ = oecVar4.j().Q();
                            ydcVar.I();
                            string2 = ydcVar.P().getString("gmp_app_id", null);
                            idc idcVarJ7 = oecVar4.j();
                            idcVarJ7.N();
                            str5 = idcVarJ7.o;
                            ydcVar.I();
                            if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                                oec.e(odcVar);
                                odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                                ydcVar.I();
                                ydcVar.I();
                                if (ydcVar.P().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit10 = ydcVar.P().edit();
                                editorEdit10.clear();
                                editorEdit10.apply();
                                if (boolValueOf != null) {
                                    ydcVar.I();
                                    SharedPreferences.Editor editorEdit11 = ydcVar.P().edit();
                                    editorEdit11.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit11.apply();
                                }
                                oecVar4.k().R();
                                oecVar2 = oecVar4;
                                oecVar2.u.U();
                                oecVar2.u.T();
                                zt9Var.g(j);
                                h20Var2 = h20Var;
                                h20Var2.k(null);
                            } else {
                                h20Var2 = h20Var;
                                oecVar2 = oecVar4;
                            }
                            String strQ4 = oecVar2.j().Q();
                            ydcVar.I();
                            SharedPreferences.Editor editorEdit12 = ydcVar.P().edit();
                            editorEdit12.putString("gmp_app_id", strQ4);
                            editorEdit12.apply();
                            idc idcVarJ8 = oecVar2.j();
                            idcVarJ8.N();
                            String str13 = idcVarJ8.o;
                            ydcVar.I();
                            SharedPreferences.Editor editorEdit13 = ydcVar.P().edit();
                            editorEdit13.putString("admob_app_id", str13);
                            editorEdit13.apply();
                        } else {
                            h20Var2 = h20Var;
                            oecVar2 = oecVar4;
                        }
                    } else {
                        oecVar4.o();
                        strQ = oecVar4.j().Q();
                        ydcVar.I();
                        string2 = ydcVar.P().getString("gmp_app_id", null);
                        idc idcVarJ9 = oecVar4.j();
                        idcVarJ9.N();
                        str5 = idcVarJ9.o;
                        ydcVar.I();
                        if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                            oec.e(odcVar);
                            odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                            ydcVar.I();
                            ydcVar.I();
                            if (ydcVar.P().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit14 = ydcVar.P().edit();
                            editorEdit14.clear();
                            editorEdit14.apply();
                            if (boolValueOf != null) {
                                ydcVar.I();
                                SharedPreferences.Editor editorEdit15 = ydcVar.P().edit();
                                editorEdit15.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit15.apply();
                            }
                            oecVar4.k().R();
                            oecVar2 = oecVar4;
                            oecVar2.u.U();
                            oecVar2.u.T();
                            zt9Var.g(j);
                            h20Var2 = h20Var;
                            h20Var2.k(null);
                        } else {
                            h20Var2 = h20Var;
                            oecVar2 = oecVar4;
                        }
                        String strQ5 = oecVar2.j().Q();
                        ydcVar.I();
                        SharedPreferences.Editor editorEdit16 = ydcVar.P().edit();
                        editorEdit16.putString("gmp_app_id", strQ5);
                        editorEdit16.apply();
                        idc idcVarJ10 = oecVar2.j();
                        idcVarJ10.N();
                        String str14 = idcVarJ10.o;
                        ydcVar.I();
                        SharedPreferences.Editor editorEdit17 = ydcVar.P().edit();
                        editorEdit17.putString("admob_app_id", str14);
                        editorEdit17.apply();
                    }
                    if (!ydcVar.R().i(zzjj$zza.ANALYTICS_STORAGE)) {
                        h20Var2.k(null);
                    }
                    oec.c(bfcVar2);
                    bfcVar2.k0(h20Var2.j());
                    oec.b(hhcVar2);
                    ((oec) hhcVar2.b).a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    if (TextUtils.isEmpty(oecVar2.j().Q())) {
                        idcVarJ = oecVar2.j();
                        idcVarJ.N();
                        if (!TextUtils.isEmpty(idcVarJ.o)) {
                            zF = oecVar2.f();
                            sharedPreferences = ydcVar.d;
                            if (sharedPreferences == null) {
                                zContains = z2;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                ydcVar.N(!zF);
                            }
                            if (zF) {
                                oec.c(bfcVar2);
                                bfcVar2.e0();
                            }
                            ngc ngcVar3 = oecVar2.k;
                            oec.c(ngcVar3);
                            ngcVar3.f.b();
                            oecVar2.n().Q(new AtomicReference());
                            xfc xfcVarN3 = oecVar2.n();
                            Bundle bundleB3 = ydcVar.A.b();
                            xfcVarN3.I();
                            xfcVarN3.N();
                            xfcVarN3.S(new ky0(xfcVarN3, xfcVarN3.a0(false), bundleB3, false, 27));
                        }
                    } else {
                        zF = oecVar2.f();
                        sharedPreferences = ydcVar.d;
                        if (sharedPreferences == null) {
                            zContains = z2;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            ydcVar.N(!zF);
                        }
                        if (zF) {
                            oec.c(bfcVar2);
                            bfcVar2.e0();
                        }
                        ngc ngcVar4 = oecVar2.k;
                        oec.c(ngcVar4);
                        ngcVar4.f.b();
                        oecVar2.n().Q(new AtomicReference());
                        xfc xfcVarN4 = oecVar2.n();
                        Bundle bundleB4 = ydcVar.A.b();
                        xfcVarN4.I();
                        xfcVarN4.N();
                        xfcVarN4.S(new ky0(xfcVarN4, xfcVarN4.a0(false), bundleB4, false, 27));
                    }
                }
                if (zzoy.zza()) {
                    oec.b(hhcVar2);
                    hhcVar2.I();
                    if (hhcVar2.Q0() == 1) {
                        zccVar2 = vbc.r0;
                        if (((Integer) zccVar2.a(null)).intValue() > 0) {
                            jMax = Math.max(500L, ((((long) ((Integer) zccVar2.a(null)).intValue()) * 1000) + ((long) new Random().nextInt(5000))) - oecVar2.n.elapsedRealtime());
                            if (jMax > 500) {
                                oec.e(odcVar);
                                odcVar.o.b("Waiting to fetch trigger URIs until some time after boot. Delay in millis", Long.valueOf(jMax));
                            }
                            oec.c(bfcVar2);
                            bfcVar2.I();
                            if (bfcVar2.m == null) {
                                bfcVar2.m = new ifc(bfcVar2, oecVar, 0);
                            }
                            bfcVar2.m.b(jMax);
                        } else {
                            oec.c(bfcVar2);
                            nec necVar2 = new nec(0);
                            necVar2.b = bfcVar2;
                            new Thread(necVar2).start();
                        }
                    }
                }
                ydcVar.q.a(true);
            }
            hhcVar = hhcVar3;
            if (!TextUtils.isEmpty(oecVar4.j().Q()) || (i4 != 0 && i4 != 30 && i4 != 10 && i4 != 30 && i4 != 30 && i4 != 40)) {
                if (TextUtils.isEmpty(oecVar4.j().Q()) && zzdzVar != null && zzdzVar.zzg != null && xec.h(30, ydcVar.P().getInt("consent_source", 100))) {
                    xecVar = xec.e(30, zzdzVar.zzg);
                    Iterator it3 = xecVar.a.values().iterator();
                    do {
                        if (it3.hasNext()) {
                        }
                    } while (((zzjm) it3.next()) == zzjm.UNINITIALIZED);
                }
                if (xecVar != null) {
                    oec.c(bfcVar);
                    bfcVar.a0(xecVar, true);
                    xecVar2 = xecVar;
                } else {
                    xecVar2 = xecVarR;
                }
                oec.c(bfcVar);
                oecVar = (oec) bfcVar.b;
                bfcVar.Z(xecVar2);
                ydcVar.I();
                int i6 = mbc.c(ydcVar.P().getString("dma_consent_settings", null)).a;
                zzjmVarO3 = facVar.O("google_analytics_default_allow_ad_personalization_signals", true);
                if (zzjmVarO3 != zzjmVar) {
                    oec.e(odcVar);
                    odcVar.o.b("Default ad personalization consent from Manifest", zzjmVarO3);
                }
                zzjmVarO4 = facVar.O("google_analytics_default_allow_ad_user_data", true);
                if (zzjmVarO4 == zzjmVar) {
                    if (!TextUtils.isEmpty(oecVar4.j().Q())) {
                        if (TextUtils.isEmpty(oecVar4.j().Q())) {
                            mbcVarB = mbc.b(30, zzdzVar.zzg);
                            it = mbcVarB.e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                                    oec.c(bfcVar);
                                    bfcVar.Y(mbcVarB, true);
                                    break;
                                }
                            }
                        }
                        if (TextUtils.isEmpty(oecVar4.j().Q())) {
                            bfcVar2 = bfcVar;
                            z2 = false;
                        } else {
                            bfcVar2 = bfcVar;
                            z2 = false;
                        }
                    } else {
                        if (TextUtils.isEmpty(oecVar4.j().Q())) {
                            mbcVarB = mbc.b(30, zzdzVar.zzg);
                            it = mbcVarB.e.values().iterator();
                            while (it.hasNext()) {
                                if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                                    oec.c(bfcVar);
                                    bfcVar.Y(mbcVarB, true);
                                    break;
                                }
                            }
                        }
                        if (TextUtils.isEmpty(oecVar4.j().Q())) {
                            bfcVar2 = bfcVar;
                            z2 = false;
                        } else {
                            bfcVar2 = bfcVar;
                            z2 = false;
                        }
                    }
                } else if (!TextUtils.isEmpty(oecVar4.j().Q())) {
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        mbcVarB = mbc.b(30, zzdzVar.zzg);
                        it = mbcVarB.e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                                oec.c(bfcVar);
                                bfcVar.Y(mbcVarB, true);
                                break;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        bfcVar2 = bfcVar;
                        z2 = false;
                    } else {
                        bfcVar2 = bfcVar;
                        z2 = false;
                    }
                } else {
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        mbcVarB = mbc.b(30, zzdzVar.zzg);
                        it = mbcVarB.e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                                oec.c(bfcVar);
                                bfcVar.Y(mbcVarB, true);
                                break;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        bfcVar2 = bfcVar;
                        z2 = false;
                    } else {
                        bfcVar2 = bfcVar;
                        z2 = false;
                    }
                }
                boolQ = facVar.Q("google_analytics_tcf_data_enabled");
                if (boolQ == null) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = boolQ.booleanValue();
                }
                if (zBooleanValue) {
                    oec.e(odcVar);
                    odcVar.n.a("TCF client enabled.");
                    oec.c(bfcVar2);
                    bfcVar2.I();
                    bfcVar2.zzj().n.a("Register tcfPrefChangeListener.");
                    if (bfcVar2.v == null) {
                        bfcVar2.w = new ifc(bfcVar2, oecVar, 2);
                        r6c r6cVar3 = new r6c();
                        r6cVar3.b = bfcVar2;
                        bfcVar2.v = r6cVar3;
                    }
                    bfcVar2.G().O().registerOnSharedPreferenceChangeListener(bfcVar2.v);
                    oec.c(bfcVar2);
                    bfcVar2.h0();
                }
                if (zt9Var.f() == 0) {
                    oec.e(odcVar);
                    odcVar.o.b("Persisting first open", Long.valueOf(j));
                    zt9Var.g(j);
                }
                oec.c(bfcVar2);
                cfcVar = bfcVar2.s;
                if (cfcVar.c()) {
                    ydc ydcVar4 = cfcVar.a.f3799h;
                    oec.b(ydcVar4);
                    ydcVar4.y.k(null);
                }
                if (oecVar4.g()) {
                    if (oecVar4.f()) {
                        oec.b(hhcVar);
                        hhcVar2 = hhcVar;
                        if (!hhcVar2.L0("android.permission.INTERNET")) {
                            oec.e(odcVar);
                            odcVar.g.a("App is missing INTERNET permission");
                        }
                        if (!hhcVar2.L0("android.permission.ACCESS_NETWORK_STATE")) {
                            oec.e(odcVar);
                            odcVar.g.a("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        if (!Wrappers.packageManager(context).isCallerInstantApp()) {
                            if (!hhc.p0(context)) {
                                oec.e(odcVar);
                                odcVar.g.a("AppMeasurementReceiver not registered/enabled");
                            }
                            Preconditions.checkNotNull(context);
                            packageManager = context.getPackageManager();
                            if (packageManager != null) {
                            }
                            oec.e(odcVar);
                            odcVar.g.a("AppMeasurementService not registered/enabled");
                        }
                        oec.e(odcVar);
                        odcVar.g.a("Uploading is not possible. App measurement disabled");
                    } else {
                        hhcVar2 = hhcVar;
                    }
                    oecVar2 = oecVar4;
                } else {
                    hhcVar2 = hhcVar;
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        idcVarJ2 = oecVar4.j();
                        idcVarJ2.N();
                        if (TextUtils.isEmpty(idcVarJ2.o)) {
                            oecVar4.o();
                            strQ = oecVar4.j().Q();
                            ydcVar.I();
                            string2 = ydcVar.P().getString("gmp_app_id", null);
                            idc idcVarJ11 = oecVar4.j();
                            idcVarJ11.N();
                            str5 = idcVarJ11.o;
                            ydcVar.I();
                            if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                                oec.e(odcVar);
                                odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                                ydcVar.I();
                                ydcVar.I();
                                if (ydcVar.P().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit18 = ydcVar.P().edit();
                                editorEdit18.clear();
                                editorEdit18.apply();
                                if (boolValueOf != null) {
                                    ydcVar.I();
                                    SharedPreferences.Editor editorEdit19 = ydcVar.P().edit();
                                    editorEdit19.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit19.apply();
                                }
                                oecVar4.k().R();
                                oecVar2 = oecVar4;
                                oecVar2.u.U();
                                oecVar2.u.T();
                                zt9Var.g(j);
                                h20Var2 = h20Var;
                                h20Var2.k(null);
                            } else {
                                h20Var2 = h20Var;
                                oecVar2 = oecVar4;
                            }
                            String strQ6 = oecVar2.j().Q();
                            ydcVar.I();
                            SharedPreferences.Editor editorEdit110 = ydcVar.P().edit();
                            editorEdit110.putString("gmp_app_id", strQ6);
                            editorEdit110.apply();
                            idc idcVarJ12 = oecVar2.j();
                            idcVarJ12.N();
                            String str15 = idcVarJ12.o;
                            ydcVar.I();
                            SharedPreferences.Editor editorEdit111 = ydcVar.P().edit();
                            editorEdit111.putString("admob_app_id", str15);
                            editorEdit111.apply();
                        } else {
                            h20Var2 = h20Var;
                            oecVar2 = oecVar4;
                        }
                    } else {
                        oecVar4.o();
                        strQ = oecVar4.j().Q();
                        ydcVar.I();
                        string2 = ydcVar.P().getString("gmp_app_id", null);
                        idc idcVarJ13 = oecVar4.j();
                        idcVarJ13.N();
                        str5 = idcVarJ13.o;
                        ydcVar.I();
                        if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                            oec.e(odcVar);
                            odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                            ydcVar.I();
                            ydcVar.I();
                            if (ydcVar.P().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit112 = ydcVar.P().edit();
                            editorEdit112.clear();
                            editorEdit112.apply();
                            if (boolValueOf != null) {
                                ydcVar.I();
                                SharedPreferences.Editor editorEdit113 = ydcVar.P().edit();
                                editorEdit113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit113.apply();
                            }
                            oecVar4.k().R();
                            oecVar2 = oecVar4;
                            oecVar2.u.U();
                            oecVar2.u.T();
                            zt9Var.g(j);
                            h20Var2 = h20Var;
                            h20Var2.k(null);
                        } else {
                            h20Var2 = h20Var;
                            oecVar2 = oecVar4;
                        }
                        String strQ7 = oecVar2.j().Q();
                        ydcVar.I();
                        SharedPreferences.Editor editorEdit114 = ydcVar.P().edit();
                        editorEdit114.putString("gmp_app_id", strQ7);
                        editorEdit114.apply();
                        idc idcVarJ14 = oecVar2.j();
                        idcVarJ14.N();
                        String str16 = idcVarJ14.o;
                        ydcVar.I();
                        SharedPreferences.Editor editorEdit115 = ydcVar.P().edit();
                        editorEdit115.putString("admob_app_id", str16);
                        editorEdit115.apply();
                    }
                    if (!ydcVar.R().i(zzjj$zza.ANALYTICS_STORAGE)) {
                        h20Var2.k(null);
                    }
                    oec.c(bfcVar2);
                    bfcVar2.k0(h20Var2.j());
                    oec.b(hhcVar2);
                    ((oec) hhcVar2.b).a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    if (TextUtils.isEmpty(oecVar2.j().Q())) {
                        idcVarJ = oecVar2.j();
                        idcVarJ.N();
                        if (!TextUtils.isEmpty(idcVarJ.o)) {
                            zF = oecVar2.f();
                            sharedPreferences = ydcVar.d;
                            if (sharedPreferences == null) {
                                zContains = z2;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                ydcVar.N(!zF);
                            }
                            if (zF) {
                                oec.c(bfcVar2);
                                bfcVar2.e0();
                            }
                            ngc ngcVar5 = oecVar2.k;
                            oec.c(ngcVar5);
                            ngcVar5.f.b();
                            oecVar2.n().Q(new AtomicReference());
                            xfc xfcVarN5 = oecVar2.n();
                            Bundle bundleB5 = ydcVar.A.b();
                            xfcVarN5.I();
                            xfcVarN5.N();
                            xfcVarN5.S(new ky0(xfcVarN5, xfcVarN5.a0(false), bundleB5, false, 27));
                        }
                    } else {
                        zF = oecVar2.f();
                        sharedPreferences = ydcVar.d;
                        if (sharedPreferences == null) {
                            zContains = z2;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            ydcVar.N(!zF);
                        }
                        if (zF) {
                            oec.c(bfcVar2);
                            bfcVar2.e0();
                        }
                        ngc ngcVar6 = oecVar2.k;
                        oec.c(ngcVar6);
                        ngcVar6.f.b();
                        oecVar2.n().Q(new AtomicReference());
                        xfc xfcVarN6 = oecVar2.n();
                        Bundle bundleB6 = ydcVar.A.b();
                        xfcVarN6.I();
                        xfcVarN6.N();
                        xfcVarN6.S(new ky0(xfcVarN6, xfcVarN6.a0(false), bundleB6, false, 27));
                    }
                }
                if (zzoy.zza()) {
                    oec.b(hhcVar2);
                    hhcVar2.I();
                    if (hhcVar2.Q0() == 1) {
                        zccVar2 = vbc.r0;
                        if (((Integer) zccVar2.a(null)).intValue() > 0) {
                            jMax = Math.max(500L, ((((long) ((Integer) zccVar2.a(null)).intValue()) * 1000) + ((long) new Random().nextInt(5000))) - oecVar2.n.elapsedRealtime());
                            if (jMax > 500) {
                                oec.e(odcVar);
                                odcVar.o.b("Waiting to fetch trigger URIs until some time after boot. Delay in millis", Long.valueOf(jMax));
                            }
                            oec.c(bfcVar2);
                            bfcVar2.I();
                            if (bfcVar2.m == null) {
                                bfcVar2.m = new ifc(bfcVar2, oecVar, 0);
                            }
                            bfcVar2.m.b(jMax);
                        } else {
                            oec.c(bfcVar2);
                            nec necVar3 = new nec(0);
                            necVar3.b = bfcVar2;
                            new Thread(necVar3).start();
                        }
                    }
                }
                ydcVar.q.a(true);
            }
            oec.c(bfcVar);
            bfcVar.a0(new xec(-10), false);
            xecVar = null;
            if (xecVar != null) {
                oec.c(bfcVar);
                bfcVar.a0(xecVar, true);
                xecVar2 = xecVar;
            } else {
                xecVar2 = xecVarR;
            }
            oec.c(bfcVar);
            oecVar = (oec) bfcVar.b;
            bfcVar.Z(xecVar2);
            ydcVar.I();
            int i7 = mbc.c(ydcVar.P().getString("dma_consent_settings", null)).a;
            zzjmVarO3 = facVar.O("google_analytics_default_allow_ad_personalization_signals", true);
            if (zzjmVarO3 != zzjmVar) {
                oec.e(odcVar);
                odcVar.o.b("Default ad personalization consent from Manifest", zzjmVarO3);
            }
            zzjmVarO4 = facVar.O("google_analytics_default_allow_ad_user_data", true);
            if (zzjmVarO4 == zzjmVar) {
                if (!TextUtils.isEmpty(oecVar4.j().Q())) {
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        mbcVarB = mbc.b(30, zzdzVar.zzg);
                        it = mbcVarB.e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                                oec.c(bfcVar);
                                bfcVar.Y(mbcVarB, true);
                                break;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        bfcVar2 = bfcVar;
                        z2 = false;
                    } else {
                        bfcVar2 = bfcVar;
                        z2 = false;
                    }
                } else {
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        mbcVarB = mbc.b(30, zzdzVar.zzg);
                        it = mbcVarB.e.values().iterator();
                        while (it.hasNext()) {
                            if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                                oec.c(bfcVar);
                                bfcVar.Y(mbcVarB, true);
                                break;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(oecVar4.j().Q())) {
                        bfcVar2 = bfcVar;
                        z2 = false;
                    } else {
                        bfcVar2 = bfcVar;
                        z2 = false;
                    }
                }
            } else if (!TextUtils.isEmpty(oecVar4.j().Q())) {
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    mbcVarB = mbc.b(30, zzdzVar.zzg);
                    it = mbcVarB.e.values().iterator();
                    while (it.hasNext()) {
                        if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                            oec.c(bfcVar);
                            bfcVar.Y(mbcVarB, true);
                            break;
                        }
                    }
                }
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    bfcVar2 = bfcVar;
                    z2 = false;
                } else {
                    bfcVar2 = bfcVar;
                    z2 = false;
                }
            } else {
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    mbcVarB = mbc.b(30, zzdzVar.zzg);
                    it = mbcVarB.e.values().iterator();
                    while (it.hasNext()) {
                        if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                            oec.c(bfcVar);
                            bfcVar.Y(mbcVarB, true);
                            break;
                        }
                    }
                }
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    bfcVar2 = bfcVar;
                    z2 = false;
                } else {
                    bfcVar2 = bfcVar;
                    z2 = false;
                }
            }
            boolQ = facVar.Q("google_analytics_tcf_data_enabled");
            if (boolQ == null) {
                zBooleanValue = true;
            } else {
                zBooleanValue = boolQ.booleanValue();
            }
            if (zBooleanValue) {
                oec.e(odcVar);
                odcVar.n.a("TCF client enabled.");
                oec.c(bfcVar2);
                bfcVar2.I();
                bfcVar2.zzj().n.a("Register tcfPrefChangeListener.");
                if (bfcVar2.v == null) {
                    bfcVar2.w = new ifc(bfcVar2, oecVar, 2);
                    r6c r6cVar4 = new r6c();
                    r6cVar4.b = bfcVar2;
                    bfcVar2.v = r6cVar4;
                }
                bfcVar2.G().O().registerOnSharedPreferenceChangeListener(bfcVar2.v);
                oec.c(bfcVar2);
                bfcVar2.h0();
            }
            if (zt9Var.f() == 0) {
                oec.e(odcVar);
                odcVar.o.b("Persisting first open", Long.valueOf(j));
                zt9Var.g(j);
            }
            oec.c(bfcVar2);
            cfcVar = bfcVar2.s;
            if (cfcVar.c()) {
                ydc ydcVar5 = cfcVar.a.f3799h;
                oec.b(ydcVar5);
                ydcVar5.y.k(null);
            }
            if (oecVar4.g()) {
                if (oecVar4.f()) {
                    oec.b(hhcVar);
                    hhcVar2 = hhcVar;
                    if (!hhcVar2.L0("android.permission.INTERNET")) {
                        oec.e(odcVar);
                        odcVar.g.a("App is missing INTERNET permission");
                    }
                    if (!hhcVar2.L0("android.permission.ACCESS_NETWORK_STATE")) {
                        oec.e(odcVar);
                        odcVar.g.a("App is missing ACCESS_NETWORK_STATE permission");
                    }
                    if (!Wrappers.packageManager(context).isCallerInstantApp()) {
                        if (!hhc.p0(context)) {
                            oec.e(odcVar);
                            odcVar.g.a("AppMeasurementReceiver not registered/enabled");
                        }
                        Preconditions.checkNotNull(context);
                        packageManager = context.getPackageManager();
                        if (packageManager != null) {
                        }
                        oec.e(odcVar);
                        odcVar.g.a("AppMeasurementService not registered/enabled");
                    }
                    oec.e(odcVar);
                    odcVar.g.a("Uploading is not possible. App measurement disabled");
                } else {
                    hhcVar2 = hhcVar;
                }
                oecVar2 = oecVar4;
            } else {
                hhcVar2 = hhcVar;
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    idcVarJ2 = oecVar4.j();
                    idcVarJ2.N();
                    if (TextUtils.isEmpty(idcVarJ2.o)) {
                        oecVar4.o();
                        strQ = oecVar4.j().Q();
                        ydcVar.I();
                        string2 = ydcVar.P().getString("gmp_app_id", null);
                        idc idcVarJ15 = oecVar4.j();
                        idcVarJ15.N();
                        str5 = idcVarJ15.o;
                        ydcVar.I();
                        if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                            oec.e(odcVar);
                            odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                            ydcVar.I();
                            ydcVar.I();
                            if (ydcVar.P().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit116 = ydcVar.P().edit();
                            editorEdit116.clear();
                            editorEdit116.apply();
                            if (boolValueOf != null) {
                                ydcVar.I();
                                SharedPreferences.Editor editorEdit117 = ydcVar.P().edit();
                                editorEdit117.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit117.apply();
                            }
                            oecVar4.k().R();
                            oecVar2 = oecVar4;
                            oecVar2.u.U();
                            oecVar2.u.T();
                            zt9Var.g(j);
                            h20Var2 = h20Var;
                            h20Var2.k(null);
                        } else {
                            h20Var2 = h20Var;
                            oecVar2 = oecVar4;
                        }
                        String strQ8 = oecVar2.j().Q();
                        ydcVar.I();
                        SharedPreferences.Editor editorEdit118 = ydcVar.P().edit();
                        editorEdit118.putString("gmp_app_id", strQ8);
                        editorEdit118.apply();
                        idc idcVarJ16 = oecVar2.j();
                        idcVarJ16.N();
                        String str17 = idcVarJ16.o;
                        ydcVar.I();
                        SharedPreferences.Editor editorEdit119 = ydcVar.P().edit();
                        editorEdit119.putString("admob_app_id", str17);
                        editorEdit119.apply();
                    } else {
                        h20Var2 = h20Var;
                        oecVar2 = oecVar4;
                    }
                } else {
                    oecVar4.o();
                    strQ = oecVar4.j().Q();
                    ydcVar.I();
                    string2 = ydcVar.P().getString("gmp_app_id", null);
                    idc idcVarJ17 = oecVar4.j();
                    idcVarJ17.N();
                    str5 = idcVarJ17.o;
                    ydcVar.I();
                    if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                        oec.e(odcVar);
                        odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                        ydcVar.I();
                        ydcVar.I();
                        if (ydcVar.P().contains("measurement_enabled")) {
                            boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                        } else {
                            boolValueOf = null;
                        }
                        SharedPreferences.Editor editorEdit1110 = ydcVar.P().edit();
                        editorEdit1110.clear();
                        editorEdit1110.apply();
                        if (boolValueOf != null) {
                            ydcVar.I();
                            SharedPreferences.Editor editorEdit1111 = ydcVar.P().edit();
                            editorEdit1111.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                            editorEdit1111.apply();
                        }
                        oecVar4.k().R();
                        oecVar2 = oecVar4;
                        oecVar2.u.U();
                        oecVar2.u.T();
                        zt9Var.g(j);
                        h20Var2 = h20Var;
                        h20Var2.k(null);
                    } else {
                        h20Var2 = h20Var;
                        oecVar2 = oecVar4;
                    }
                    String strQ9 = oecVar2.j().Q();
                    ydcVar.I();
                    SharedPreferences.Editor editorEdit1112 = ydcVar.P().edit();
                    editorEdit1112.putString("gmp_app_id", strQ9);
                    editorEdit1112.apply();
                    idc idcVarJ18 = oecVar2.j();
                    idcVarJ18.N();
                    String str18 = idcVarJ18.o;
                    ydcVar.I();
                    SharedPreferences.Editor editorEdit1113 = ydcVar.P().edit();
                    editorEdit1113.putString("admob_app_id", str18);
                    editorEdit1113.apply();
                }
                if (!ydcVar.R().i(zzjj$zza.ANALYTICS_STORAGE)) {
                    h20Var2.k(null);
                }
                oec.c(bfcVar2);
                bfcVar2.k0(h20Var2.j());
                oec.b(hhcVar2);
                ((oec) hhcVar2.b).a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                if (TextUtils.isEmpty(oecVar2.j().Q())) {
                    idcVarJ = oecVar2.j();
                    idcVarJ.N();
                    if (!TextUtils.isEmpty(idcVarJ.o)) {
                        zF = oecVar2.f();
                        sharedPreferences = ydcVar.d;
                        if (sharedPreferences == null) {
                            zContains = z2;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            ydcVar.N(!zF);
                        }
                        if (zF) {
                            oec.c(bfcVar2);
                            bfcVar2.e0();
                        }
                        ngc ngcVar7 = oecVar2.k;
                        oec.c(ngcVar7);
                        ngcVar7.f.b();
                        oecVar2.n().Q(new AtomicReference());
                        xfc xfcVarN7 = oecVar2.n();
                        Bundle bundleB7 = ydcVar.A.b();
                        xfcVarN7.I();
                        xfcVarN7.N();
                        xfcVarN7.S(new ky0(xfcVarN7, xfcVarN7.a0(false), bundleB7, false, 27));
                    }
                } else {
                    zF = oecVar2.f();
                    sharedPreferences = ydcVar.d;
                    if (sharedPreferences == null) {
                        zContains = z2;
                    } else {
                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                    }
                    if (!zContains) {
                        ydcVar.N(!zF);
                    }
                    if (zF) {
                        oec.c(bfcVar2);
                        bfcVar2.e0();
                    }
                    ngc ngcVar8 = oecVar2.k;
                    oec.c(ngcVar8);
                    ngcVar8.f.b();
                    oecVar2.n().Q(new AtomicReference());
                    xfc xfcVarN8 = oecVar2.n();
                    Bundle bundleB8 = ydcVar.A.b();
                    xfcVarN8.I();
                    xfcVarN8.N();
                    xfcVarN8.S(new ky0(xfcVarN8, xfcVarN8.a0(false), bundleB8, false, 27));
                }
            }
            if (zzoy.zza()) {
                oec.b(hhcVar2);
                hhcVar2.I();
                if (hhcVar2.Q0() == 1) {
                    zccVar2 = vbc.r0;
                    if (((Integer) zccVar2.a(null)).intValue() > 0) {
                        jMax = Math.max(500L, ((((long) ((Integer) zccVar2.a(null)).intValue()) * 1000) + ((long) new Random().nextInt(5000))) - oecVar2.n.elapsedRealtime());
                        if (jMax > 500) {
                            oec.e(odcVar);
                            odcVar.o.b("Waiting to fetch trigger URIs until some time after boot. Delay in millis", Long.valueOf(jMax));
                        }
                        oec.c(bfcVar2);
                        bfcVar2.I();
                        if (bfcVar2.m == null) {
                            bfcVar2.m = new ifc(bfcVar2, oecVar, 0);
                        }
                        bfcVar2.m.b(jMax);
                    } else {
                        oec.c(bfcVar2);
                        nec necVar4 = new nec(0);
                        necVar4.b = bfcVar2;
                        new Thread(necVar4).start();
                    }
                }
            }
            ydcVar.q.a(true);
        }
        facVar2.zzj().g.a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf == null) {
            listAsList = null;
        } else {
            stringArray = ((oec) facVar2.b).a.getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                listAsList = null;
            } else {
                listAsList = Arrays.asList(stringArray);
            }
        }
        if (listAsList == null) {
            idcVar2.k = listAsList;
        } else if (listAsList.isEmpty()) {
            idcVar2.zzj().l.a("Safelisted event list is empty. Ignoring");
        } else {
            it2 = listAsList.iterator();
            do {
                if (it2.hasNext()) {
                    idcVar2.k = listAsList;
                }
            } while (idcVar2.H().E0("safelisted event", (String) it2.next()));
        }
        if (packageManager2 != null) {
            idcVar2.m = InstantApps.isInstantApp(context3) ? 1 : 0;
        } else {
            idcVar2.m = 0;
        }
        ((oec) idcVar2.b).H.incrementAndGet();
        idcVar2.c = true;
        qfcVar = new qfc(oecVar4);
        qfcVar.O();
        oecVar4.x = qfcVar;
        if (!qfcVar.c) {
            j2b.h("Can't initialize twice");
            return;
        }
        qfcVar.d = (JobScheduler) ((oec) qfcVar.b).a.getSystemService("jobscheduler");
        ((oec) qfcVar.b).H.incrementAndGet();
        qfcVar.c = true;
        oec.e(odcVar);
        pdcVar = odcVar.m;
        pdcVar.b("App measurement initialized, version", 114010L);
        oec.e(odcVar);
        pdcVar.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        strP = idcVar.P();
        if (TextUtils.isEmpty(oecVar4.b)) {
            if (hhcVar3.K0(strP, facVar.d)) {
                oec.e(odcVar);
                pdcVar.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                oec.e(odcVar);
                pdcVar.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strP);
            }
        }
        oec.e(odcVar);
        odcVar.n.a("Debug-level message logging enabled");
        if (oecVar4.F != atomicInteger.get()) {
            oec.e(odcVar);
            odcVar.g.c("Not all components initialized", Integer.valueOf(oecVar4.F), Integer.valueOf(atomicInteger.get()));
        }
        oecVar4.y = true;
        zzdzVar = zecVar.g;
        context = oecVar4.a;
        j = oecVar4.I;
        bfcVar = oecVar4.p;
        oec.e(gecVar);
        gecVar.I();
        zccVar = vbc.L0;
        if (facVar.R(null, zccVar)) {
            z = false;
        } else {
            z = false;
        }
        if (!zzoy.zza()) {
            if (z) {
                oec.b(hhcVar3);
                oecVar3 = (oec) hhcVar3.b;
                hhcVar3.I();
                intentFilter = new IntentFilter();
                intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                if (oecVar3.g.R(null, zccVar)) {
                    intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                }
                pq1.registerReceiver(oecVar3.a, new zzq(oecVar3), intentFilter, 2);
                hhcVar3.zzj().n.a("Registered app receiver");
            }
        } else if (z) {
            oec.b(hhcVar3);
            oecVar3 = (oec) hhcVar3.b;
            hhcVar3.I();
            intentFilter = new IntentFilter();
            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            if (oecVar3.g.R(null, zccVar)) {
                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
            }
            pq1.registerReceiver(oecVar3.a, new zzq(oecVar3), intentFilter, 2);
            hhcVar3.zzj().n.a("Registered app receiver");
        }
        if (z) {
            oecVar4.m().P(((Long) vbc.y.a(null)).longValue());
        }
        oec.b(ydcVar);
        h20 h20Var4 = ydcVar.x;
        h20Var = ydcVar.f4623i;
        zt9Var = ydcVar.f4622h;
        xecVarR = ydcVar.R();
        int i8 = xecVarR.b;
        zzjmVarO = facVar.O("google_analytics_default_allow_ad_storage", false);
        zzjmVarO2 = facVar.O("google_analytics_default_allow_analytics_storage", false);
        zzjmVar = zzjm.UNINITIALIZED;
        if (zzjmVarO == zzjmVar) {
            hhcVar = hhcVar3;
            if (xec.h(-10, ydcVar.P().getInt("consent_source", 100))) {
                EnumMap enumMap3 = new EnumMap(zzjj$zza.class);
                enumMap3.put(zzjj$zza.AD_STORAGE, zzjmVarO);
                enumMap3.put(zzjj$zza.ANALYTICS_STORAGE, zzjmVarO2);
                xecVar = new xec(enumMap3, -10);
            } else if (!TextUtils.isEmpty(oecVar4.j().Q())) {
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    xecVar = null;
                } else {
                    xecVar = null;
                }
            } else if (TextUtils.isEmpty(oecVar4.j().Q())) {
                xecVar = null;
            } else {
                xecVar = null;
            }
        } else {
            hhcVar = hhcVar3;
            if (xec.h(-10, ydcVar.P().getInt("consent_source", 100))) {
                EnumMap enumMap4 = new EnumMap(zzjj$zza.class);
                enumMap4.put(zzjj$zza.AD_STORAGE, zzjmVarO);
                enumMap4.put(zzjj$zza.ANALYTICS_STORAGE, zzjmVarO2);
                xecVar = new xec(enumMap4, -10);
            } else if (!TextUtils.isEmpty(oecVar4.j().Q())) {
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    xecVar = null;
                } else {
                    xecVar = null;
                }
            } else if (TextUtils.isEmpty(oecVar4.j().Q())) {
                xecVar = null;
            } else {
                xecVar = null;
            }
        }
        if (xecVar != null) {
            oec.c(bfcVar);
            bfcVar.a0(xecVar, true);
            xecVar2 = xecVar;
        } else {
            xecVar2 = xecVarR;
        }
        oec.c(bfcVar);
        oecVar = (oec) bfcVar.b;
        bfcVar.Z(xecVar2);
        ydcVar.I();
        int i9 = mbc.c(ydcVar.P().getString("dma_consent_settings", null)).a;
        zzjmVarO3 = facVar.O("google_analytics_default_allow_ad_personalization_signals", true);
        if (zzjmVarO3 != zzjmVar) {
            oec.e(odcVar);
            odcVar.o.b("Default ad personalization consent from Manifest", zzjmVarO3);
        }
        zzjmVarO4 = facVar.O("google_analytics_default_allow_ad_user_data", true);
        if (zzjmVarO4 == zzjmVar) {
            if (!TextUtils.isEmpty(oecVar4.j().Q())) {
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    mbcVarB = mbc.b(30, zzdzVar.zzg);
                    it = mbcVarB.e.values().iterator();
                    while (it.hasNext()) {
                        if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                            oec.c(bfcVar);
                            bfcVar.Y(mbcVarB, true);
                            break;
                        }
                    }
                }
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    bfcVar2 = bfcVar;
                    z2 = false;
                } else {
                    bfcVar2 = bfcVar;
                    z2 = false;
                }
            } else {
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    mbcVarB = mbc.b(30, zzdzVar.zzg);
                    it = mbcVarB.e.values().iterator();
                    while (it.hasNext()) {
                        if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                            oec.c(bfcVar);
                            bfcVar.Y(mbcVarB, true);
                            break;
                        }
                    }
                }
                if (TextUtils.isEmpty(oecVar4.j().Q())) {
                    bfcVar2 = bfcVar;
                    z2 = false;
                } else {
                    bfcVar2 = bfcVar;
                    z2 = false;
                }
            }
        } else if (!TextUtils.isEmpty(oecVar4.j().Q())) {
            if (TextUtils.isEmpty(oecVar4.j().Q())) {
                mbcVarB = mbc.b(30, zzdzVar.zzg);
                it = mbcVarB.e.values().iterator();
                while (it.hasNext()) {
                    if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                        oec.c(bfcVar);
                        bfcVar.Y(mbcVarB, true);
                        break;
                    }
                }
            }
            if (TextUtils.isEmpty(oecVar4.j().Q())) {
                bfcVar2 = bfcVar;
                z2 = false;
            } else {
                bfcVar2 = bfcVar;
                z2 = false;
            }
        } else {
            if (TextUtils.isEmpty(oecVar4.j().Q())) {
                mbcVarB = mbc.b(30, zzdzVar.zzg);
                it = mbcVarB.e.values().iterator();
                while (it.hasNext()) {
                    if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                        oec.c(bfcVar);
                        bfcVar.Y(mbcVarB, true);
                        break;
                    }
                }
            }
            if (TextUtils.isEmpty(oecVar4.j().Q())) {
                bfcVar2 = bfcVar;
                z2 = false;
            } else {
                bfcVar2 = bfcVar;
                z2 = false;
            }
        }
        boolQ = facVar.Q("google_analytics_tcf_data_enabled");
        if (boolQ == null) {
            zBooleanValue = true;
        } else {
            zBooleanValue = boolQ.booleanValue();
        }
        if (zBooleanValue) {
            oec.e(odcVar);
            odcVar.n.a("TCF client enabled.");
            oec.c(bfcVar2);
            bfcVar2.I();
            bfcVar2.zzj().n.a("Register tcfPrefChangeListener.");
            if (bfcVar2.v == null) {
                bfcVar2.w = new ifc(bfcVar2, oecVar, 2);
                r6c r6cVar5 = new r6c();
                r6cVar5.b = bfcVar2;
                bfcVar2.v = r6cVar5;
            }
            bfcVar2.G().O().registerOnSharedPreferenceChangeListener(bfcVar2.v);
            oec.c(bfcVar2);
            bfcVar2.h0();
        }
        if (zt9Var.f() == 0) {
            oec.e(odcVar);
            odcVar.o.b("Persisting first open", Long.valueOf(j));
            zt9Var.g(j);
        }
        oec.c(bfcVar2);
        cfcVar = bfcVar2.s;
        if (cfcVar.c()) {
            ydc ydcVar6 = cfcVar.a.f3799h;
            oec.b(ydcVar6);
            ydcVar6.y.k(null);
        }
        if (oecVar4.g()) {
            if (oecVar4.f()) {
                oec.b(hhcVar);
                hhcVar2 = hhcVar;
                if (!hhcVar2.L0("android.permission.INTERNET")) {
                    oec.e(odcVar);
                    odcVar.g.a("App is missing INTERNET permission");
                }
                if (!hhcVar2.L0("android.permission.ACCESS_NETWORK_STATE")) {
                    oec.e(odcVar);
                    odcVar.g.a("App is missing ACCESS_NETWORK_STATE permission");
                }
                if (!Wrappers.packageManager(context).isCallerInstantApp()) {
                    if (!hhc.p0(context)) {
                        oec.e(odcVar);
                        odcVar.g.a("AppMeasurementReceiver not registered/enabled");
                    }
                    Preconditions.checkNotNull(context);
                    packageManager = context.getPackageManager();
                    if (packageManager != null) {
                    }
                    oec.e(odcVar);
                    odcVar.g.a("AppMeasurementService not registered/enabled");
                }
                oec.e(odcVar);
                odcVar.g.a("Uploading is not possible. App measurement disabled");
            } else {
                hhcVar2 = hhcVar;
            }
            oecVar2 = oecVar4;
        } else {
            hhcVar2 = hhcVar;
            if (TextUtils.isEmpty(oecVar4.j().Q())) {
                idcVarJ2 = oecVar4.j();
                idcVarJ2.N();
                if (TextUtils.isEmpty(idcVarJ2.o)) {
                    oecVar4.o();
                    strQ = oecVar4.j().Q();
                    ydcVar.I();
                    string2 = ydcVar.P().getString("gmp_app_id", null);
                    idc idcVarJ19 = oecVar4.j();
                    idcVarJ19.N();
                    str5 = idcVarJ19.o;
                    ydcVar.I();
                    if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                        oec.e(odcVar);
                        odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                        ydcVar.I();
                        ydcVar.I();
                        if (ydcVar.P().contains("measurement_enabled")) {
                            boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                        } else {
                            boolValueOf = null;
                        }
                        SharedPreferences.Editor editorEdit1114 = ydcVar.P().edit();
                        editorEdit1114.clear();
                        editorEdit1114.apply();
                        if (boolValueOf != null) {
                            ydcVar.I();
                            SharedPreferences.Editor editorEdit1115 = ydcVar.P().edit();
                            editorEdit1115.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                            editorEdit1115.apply();
                        }
                        oecVar4.k().R();
                        oecVar2 = oecVar4;
                        oecVar2.u.U();
                        oecVar2.u.T();
                        zt9Var.g(j);
                        h20Var2 = h20Var;
                        h20Var2.k(null);
                    } else {
                        h20Var2 = h20Var;
                        oecVar2 = oecVar4;
                    }
                    String strQ10 = oecVar2.j().Q();
                    ydcVar.I();
                    SharedPreferences.Editor editorEdit1116 = ydcVar.P().edit();
                    editorEdit1116.putString("gmp_app_id", strQ10);
                    editorEdit1116.apply();
                    idc idcVarJ110 = oecVar2.j();
                    idcVarJ110.N();
                    String str19 = idcVarJ110.o;
                    ydcVar.I();
                    SharedPreferences.Editor editorEdit1117 = ydcVar.P().edit();
                    editorEdit1117.putString("admob_app_id", str19);
                    editorEdit1117.apply();
                } else {
                    h20Var2 = h20Var;
                    oecVar2 = oecVar4;
                }
            } else {
                oecVar4.o();
                strQ = oecVar4.j().Q();
                ydcVar.I();
                string2 = ydcVar.P().getString("gmp_app_id", null);
                idc idcVarJ111 = oecVar4.j();
                idcVarJ111.N();
                str5 = idcVarJ111.o;
                ydcVar.I();
                if (hhc.v0(strQ, string2, str5, ydcVar.P().getString("admob_app_id", null))) {
                    oec.e(odcVar);
                    odcVar.m.a("Rechecking which service to use due to a GMP App Id change");
                    ydcVar.I();
                    ydcVar.I();
                    if (ydcVar.P().contains("measurement_enabled")) {
                        boolValueOf = Boolean.valueOf(ydcVar.P().getBoolean("measurement_enabled", true));
                    } else {
                        boolValueOf = null;
                    }
                    SharedPreferences.Editor editorEdit1118 = ydcVar.P().edit();
                    editorEdit1118.clear();
                    editorEdit1118.apply();
                    if (boolValueOf != null) {
                        ydcVar.I();
                        SharedPreferences.Editor editorEdit1119 = ydcVar.P().edit();
                        editorEdit1119.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                        editorEdit1119.apply();
                    }
                    oecVar4.k().R();
                    oecVar2 = oecVar4;
                    oecVar2.u.U();
                    oecVar2.u.T();
                    zt9Var.g(j);
                    h20Var2 = h20Var;
                    h20Var2.k(null);
                } else {
                    h20Var2 = h20Var;
                    oecVar2 = oecVar4;
                }
                String strQ11 = oecVar2.j().Q();
                ydcVar.I();
                SharedPreferences.Editor editorEdit11110 = ydcVar.P().edit();
                editorEdit11110.putString("gmp_app_id", strQ11);
                editorEdit11110.apply();
                idc idcVarJ112 = oecVar2.j();
                idcVarJ112.N();
                String str110 = idcVarJ112.o;
                ydcVar.I();
                SharedPreferences.Editor editorEdit11111 = ydcVar.P().edit();
                editorEdit11111.putString("admob_app_id", str110);
                editorEdit11111.apply();
            }
            if (!ydcVar.R().i(zzjj$zza.ANALYTICS_STORAGE)) {
                h20Var2.k(null);
            }
            oec.c(bfcVar2);
            bfcVar2.k0(h20Var2.j());
            oec.b(hhcVar2);
            ((oec) hhcVar2.b).a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            if (TextUtils.isEmpty(oecVar2.j().Q())) {
                idcVarJ = oecVar2.j();
                idcVarJ.N();
                if (!TextUtils.isEmpty(idcVarJ.o)) {
                    zF = oecVar2.f();
                    sharedPreferences = ydcVar.d;
                    if (sharedPreferences == null) {
                        zContains = z2;
                    } else {
                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                    }
                    if (!zContains) {
                        ydcVar.N(!zF);
                    }
                    if (zF) {
                        oec.c(bfcVar2);
                        bfcVar2.e0();
                    }
                    ngc ngcVar9 = oecVar2.k;
                    oec.c(ngcVar9);
                    ngcVar9.f.b();
                    oecVar2.n().Q(new AtomicReference());
                    xfc xfcVarN9 = oecVar2.n();
                    Bundle bundleB9 = ydcVar.A.b();
                    xfcVarN9.I();
                    xfcVarN9.N();
                    xfcVarN9.S(new ky0(xfcVarN9, xfcVarN9.a0(false), bundleB9, false, 27));
                }
            } else {
                zF = oecVar2.f();
                sharedPreferences = ydcVar.d;
                if (sharedPreferences == null) {
                    zContains = z2;
                } else {
                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                }
                if (!zContains) {
                    ydcVar.N(!zF);
                }
                if (zF) {
                    oec.c(bfcVar2);
                    bfcVar2.e0();
                }
                ngc ngcVar10 = oecVar2.k;
                oec.c(ngcVar10);
                ngcVar10.f.b();
                oecVar2.n().Q(new AtomicReference());
                xfc xfcVarN10 = oecVar2.n();
                Bundle bundleB10 = ydcVar.A.b();
                xfcVarN10.I();
                xfcVarN10.N();
                xfcVarN10.S(new ky0(xfcVarN10, xfcVarN10.a0(false), bundleB10, false, 27));
            }
        }
        if (zzoy.zza()) {
            oec.b(hhcVar2);
            hhcVar2.I();
            if (hhcVar2.Q0() == 1) {
                zccVar2 = vbc.r0;
                if (((Integer) zccVar2.a(null)).intValue() > 0) {
                    jMax = Math.max(500L, ((((long) ((Integer) zccVar2.a(null)).intValue()) * 1000) + ((long) new Random().nextInt(5000))) - oecVar2.n.elapsedRealtime());
                    if (jMax > 500) {
                        oec.e(odcVar);
                        odcVar.o.b("Waiting to fetch trigger URIs until some time after boot. Delay in millis", Long.valueOf(jMax));
                    }
                    oec.c(bfcVar2);
                    bfcVar2.I();
                    if (bfcVar2.m == null) {
                        bfcVar2.m = new ifc(bfcVar2, oecVar, 0);
                    }
                    bfcVar2.m.b(jMax);
                } else {
                    oec.c(bfcVar2);
                    nec necVar5 = new nec(0);
                    necVar5.b = bfcVar2;
                    new Thread(necVar5).start();
                }
            }
        }
        ydcVar.q.a(true);
    }

    /* JADX WARN: Code duplicated, block: B:264:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0228  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Long lValueOf;
        int i2 = 4;
        int i3 = 0;
        switch (this.a) {
            case 0:
                iy4 iy4Var = (iy4) this.b;
                d8a d8aVar = (d8a) iy4Var.a;
                try {
                    if (d8aVar.g(((Callable) this.c).call())) {
                        return;
                    } else {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                } catch (CancellationException unused) {
                    if (d8aVar.f()) {
                        return;
                    }
                    j2b.h("Cannot cancel a completed task.");
                    return;
                } catch (Exception e) {
                    iy4Var.h0(e);
                    return;
                }
            case 1:
                fca fcaVar = ((eca) this.c).c;
                Pair pair = (Pair) this.b;
                jd0 jd0Var = (jd0) pair.first;
                og0 og0Var = (og0) pair.second;
                og0Var.c.c(og0Var, "ThrottlingProducer", null);
                fcaVar.a.b(new eca(fcaVar, jd0Var), og0Var);
                return;
            case 2:
                vg9 vg9Var = ((zna) this.c).d;
                zk8 zk8Var = (zk8) this.b;
                vg9Var.getClass();
                vg9Var.c.w();
                int i4 = zk8Var.a;
                vg9Var.a.put(i4, zk8Var);
                vg9Var.b.put(i4, true);
                return;
            case 3:
                rza rzaVar = (rza) this.b;
                if (rzaVar != null) {
                    yq4 yq4Var = (yq4) this.c;
                    Object obj = rzaVar.a;
                    eb0 eb0VarJ = jx6.J(yq4Var);
                    ve veVar = (ve) obj;
                    veVar.getClass();
                    ((AdProcessCallback) veVar.b).processShowFail(eb0VarJ);
                    return;
                }
                return;
            case 4:
                yza yzaVar = (yza) this.c;
                hm9 hm9Var = yzaVar.f;
                if (hm9Var != null) {
                    VastAd vastAd = (VastAd) this.b;
                    VastView vastView = (VastView) hm9Var.d;
                    boolean z2 = hm9Var.b;
                    int i5 = VastView.i0;
                    vastView.d(yzaVar, vastAd, z2);
                    return;
                }
                return;
            case 5:
                yza yzaVar2 = (yza) this.c;
                hm9 hm9Var2 = yzaVar2.f;
                if (hm9Var2 != null) {
                    yq4 yq4Var2 = (yq4) this.b;
                    VastView vastView2 = (VastView) hm9Var2.d;
                    vastView2.m(vastView2.v, yzaVar2, new yq4(5, "Error loading video after showing with " + ((CacheControl) hm9Var2.c) + " - " + yq4Var2));
                    return;
                }
                return;
            case 6:
                q qVar = (q) this.c;
                try {
                    Partner partner = t6c.c;
                    if (partner != null && !qVar.b()) {
                        CreativeType creativeType = CreativeType.HTML_DISPLAY;
                        ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
                        Owner owner = Owner.NATIVE;
                        qVar.a(AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false), AdSessionContext.createHtmlAdSessionContext(partner, (WebView) this.b, "", ""));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    az5.i(th);
                    return;
                }
            case 7:
                ViewGroup viewGroup = (ViewGroup) this.b;
                r rVar = (r) this.c;
                try {
                    if (rVar.d != null) {
                        rVar.a(rVar.d, viewGroup);
                    } else {
                        rVar.g = new WeakReference(viewGroup);
                    }
                    return;
                } catch (Throwable th2) {
                    az5.i(th2);
                    return;
                }
            case 8:
                Context context = (Context) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    rw1.b(context);
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 9:
                sac sacVar = (sac) this.b;
                View view = (View) this.c;
                Log.i("HsdpLoadingPanel", "hideLoading");
                try {
                    if (view.getParent() != null) {
                        ((WindowManager) sacVar.c).removeView(view);
                    }
                    break;
                } catch (RuntimeException e3) {
                    Log.e("HsdpLoadingPanel", "Error removing view from WindowManager", e3);
                }
                sacVar.d = null;
                return;
            case 10:
                ((vec) this.b).zzd();
                if (gc1.p()) {
                    ((vec) this.b).zzl().R(this);
                    return;
                }
                z = ((ibc) this.c).c != 0;
                ((ibc) this.c).c = 0L;
                if (z) {
                    ((ibc) this.c).c();
                    return;
                }
                return;
            case 11:
                wbc wbcVar = (wbc) this.b;
                Runnable runnable = (Runnable) this.c;
                if (wbcVar.k != null || wbcVar.f) {
                    if (!wbcVar.f) {
                        runnable.run();
                        return;
                    }
                    if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                        Log.i("ServiceConnMgrImpl", "Waiting to bind to the service.");
                    }
                    ArrayList arrayList = wbcVar.d;
                    synchronized (arrayList) {
                        arrayList.add(runnable);
                        break;
                    }
                    return;
                }
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "Initiate binding to the service.");
                }
                ArrayList arrayList2 = wbcVar.d;
                synchronized (arrayList2) {
                    arrayList2.add(runnable);
                    break;
                }
                zp6 zp6Var = new zp6(wbcVar, 2);
                wbcVar.j = zp6Var;
                wbcVar.f = true;
                if (wbcVar.b.bindService(wbcVar.g, zp6Var, 65)) {
                    return;
                }
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "Failed to bind to the service.");
                }
                wbcVar.f = false;
                ArrayList arrayList3 = wbcVar.d;
                synchronized (arrayList3) {
                    arrayList3.clear();
                    break;
                }
                return;
            case 12:
                zp6 zp6Var2 = (zp6) this.b;
                wbc wbcVar2 = (wbc) zp6Var2.b;
                wbcVar2.k = (IInterface) wbcVar2.f4480h.b((IBinder) this.c);
                Log.i("ServiceConnMgrImpl", "notifyOnConnected");
                Iterator it = wbcVar2.e.iterator();
                while (it.hasNext()) {
                    ((eac) it.next()).getClass();
                    Log.i("HsdpClientImpl", "HSDP bound service connected");
                }
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "linkToDeath");
                }
                try {
                    IInterface iInterface = wbcVar2.k;
                    if (iInterface == null) {
                        throw null;
                    }
                    iInterface.asBinder().linkToDeath(wbcVar2.f4481i, 0);
                    wbc wbcVar3 = (wbc) zp6Var2.b;
                    wbcVar3.f = false;
                    synchronized (wbcVar3.d) {
                        try {
                            ArrayList arrayList4 = wbcVar3.d;
                            int size = arrayList4.size();
                            while (i3 < size) {
                                Object obj2 = arrayList4.get(i3);
                                i3++;
                                ((Runnable) obj2).run();
                            }
                            wbcVar3.d.clear();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    return;
                } catch (RemoteException e4) {
                    Log.e("ServiceConnMgrImpl", "linkToDeath failed", e4);
                }
                break;
            case 13:
                aec aecVar = (aec) this.c;
                bec becVar = aecVar.b;
                String str = aecVar.a;
                zzbz zzbzVar = (zzbz) this.b;
                oec oecVar = becVar.a;
                gec gecVar = oecVar.j;
                odc odcVar = oecVar.f3800i;
                oec.e(gecVar);
                gecVar.I();
                Bundle bundle = new Bundle();
                bundle.putString(CampaignEx.JSON_KEY_PACKAGE_NAME, str);
                try {
                    if (zzbzVar.zza(bundle) == null) {
                        oec.e(odcVar);
                        odcVar.g.a("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e5) {
                    oec.e(odcVar);
                    odcVar.g.b("Exception occurred while retrieving the Install Referrer", e5.getMessage());
                }
                gec gecVar2 = oecVar.j;
                oec.e(gecVar2);
                gecVar2.I();
                throw new IllegalStateException("Unexpected call on client side");
            case 14:
                a();
                return;
            case 15:
                b bVar = ((pec) this.c).a;
                bVar.e0();
                zzag zzagVar = (zzag) this.b;
                if (zzagVar.zzc.zza() == null) {
                    bVar.getClass();
                    zzp zzpVarO = bVar.O((String) Preconditions.checkNotNull(zzagVar.zza));
                    if (zzpVarO != null) {
                        bVar.n(zzagVar, zzpVarO);
                        return;
                    }
                    return;
                }
                bVar.getClass();
                zzp zzpVarO2 = bVar.O((String) Preconditions.checkNotNull(zzagVar.zza));
                if (zzpVarO2 != null) {
                    bVar.J(zzagVar, zzpVarO2);
                    return;
                }
                return;
            case 16:
                bfc bfcVar = (bfc) this.b;
                String str2 = (String) this.c;
                idc idcVarJ = ((oec) bfcVar.b).j();
                String str3 = idcVarJ.r;
                z = (str3 == null || str3.equals(str2)) ? false : true;
                idcVarJ.r = str2;
                if (z) {
                    ((oec) bfcVar.b).j().R();
                    return;
                }
                return;
            case 17:
                bfc.b0((bfc) this.b, (List) this.c);
                return;
            case 18:
                zzdq zzdqVar = (zzdq) this.b;
                bfc bfcVar2 = (bfc) this.c;
                ngc ngcVarL = bfcVar2.L();
                if (ngcVarL.G().R().i(zzjj$zza.ANALYTICS_STORAGE)) {
                    if (!ngcVarL.G().M(((oec) ngcVarL.b).n.currentTimeMillis()) && ngcVarL.G().s.f() != 0) {
                        lValueOf = Long.valueOf(ngcVarL.G().s.f());
                    }
                    if (lValueOf == null) {
                        hhc hhcVar = ((oec) bfcVar2.b).l;
                        oec.b(hhcVar);
                        hhcVar.d0(zzdqVar, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            zzdqVar.zza(null);
                            return;
                        } catch (RemoteException e6) {
                            odc odcVar2 = ((oec) bfcVar2.b).f3800i;
                            oec.e(odcVar2);
                            odcVar2.g.b("getSessionId failed with exception", e6);
                            return;
                        }
                    }
                }
                ngcVarL.zzj().l.a("Analytics storage consent denied; will not get session id");
                lValueOf = null;
                if (lValueOf == null) {
                    zzdqVar.zza(null);
                    return;
                }
                hhc hhcVar2 = ((oec) bfcVar2.b).l;
                oec.b(hhcVar2);
                hhcVar2.d0(zzdqVar, lValueOf.longValue());
                return;
            case 19:
                bfc bfcVar3 = (bfc) this.c;
                oec oecVar2 = (oec) bfcVar3.b;
                ydc ydcVarG = bfcVar3.G();
                mbc mbcVar = (mbc) this.b;
                ydcVarG.I();
                ydcVarG.I();
                mbc mbcVarC = mbc.c(ydcVarG.P().getString("dma_consent_settings", null));
                int i6 = mbcVar.a;
                if (!xec.h(i6, mbcVarC.a)) {
                    bfcVar3.zzj().m.b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i6));
                    return;
                }
                SharedPreferences.Editor editorEdit = ydcVarG.P().edit();
                editorEdit.putString("dma_consent_settings", mbcVar.b);
                editorEdit.apply();
                bfcVar3.zzj().o.b("Setting DMA consent(FE)", mbcVar);
                xfc xfcVarN = oecVar2.n();
                xfcVarN.I();
                xfcVarN.N();
                if (xfcVarN.X() && xfcVarN.H().N0() < 241200) {
                    xfc xfcVarN2 = oecVar2.n();
                    xfcVarN2.I();
                    xfcVarN2.N();
                    if (xfcVarN2.W()) {
                        xfcVarN2.S(new egc(xfcVarN2, xfcVarN2.a0(false), i2));
                        return;
                    }
                    return;
                }
                xfc xfcVarN3 = oecVar2.n();
                xfcVarN3.I();
                xfcVarN3.N();
                yfc yfcVar = new yfc(i3);
                yfcVar.b = xfcVarN3;
                xfcVarN3.S(yfcVar);
                return;
            case 20:
                ((bfc) this.c).T((Boolean) this.b, true);
                return;
            case 21:
                xfc xfcVar = (xfc) this.c;
                adc adcVar = xfcVar.e;
                if (adcVar == null) {
                    xfcVar.zzj().g.a("Failed to send current screen to service");
                    return;
                }
                try {
                    sfc sfcVar = (sfc) this.b;
                    if (sfcVar == null) {
                        adcVar.f(0L, null, null, ((oec) xfcVar.b).a.getPackageName());
                    } else {
                        adcVar.f(sfcVar.c, sfcVar.a, sfcVar.b, ((oec) xfcVar.b).a.getPackageName());
                    }
                    xfcVar.Z();
                    return;
                } catch (RemoteException e7) {
                    xfcVar.zzj().g.b("Failed to send current screen to the service", e7);
                    return;
                }
            case 22:
                bfc bfcVar4 = ((AppMeasurementDynamiteService) this.c).a.p;
                oec.c(bfcVar4);
                pz pzVar = (pz) this.b;
                bfcVar4.I();
                bfcVar4.N();
                yec yecVar = bfcVar4.e;
                if (pzVar != yecVar) {
                    Preconditions.checkState(yecVar == null, "EventInterceptor already set.");
                }
                bfcVar4.e = pzVar;
                return;
            case 23:
                xfc xfcVar2 = ((hgc) this.c).c;
                ComponentName componentName = (ComponentName) this.b;
                xfcVar2.I();
                if (xfcVar2.e != null) {
                    xfcVar2.e = null;
                    xfcVar2.zzj().o.b("Disconnected from device MeasurementService", componentName);
                    xfcVar2.I();
                    xfcVar2.T();
                    return;
                }
                return;
            case 24:
                ((lgc) ((Service) ((qza) this.b).a)).b((JobParameters) this.c);
                return;
            case 25:
                b bVar2 = (b) this.b;
                bVar2.e0();
                Runnable runnable2 = (Runnable) this.c;
                bVar2.zzl().I();
                if (bVar2.p == null) {
                    bVar2.p = new ArrayList();
                }
                bVar2.p.add(runnable2);
                bVar2.g0();
                return;
            default:
                eac eacVar = (eac) this.b;
                Bundle bundle2 = (Bundle) this.c;
                try {
                    wdc wdcVar = (wdc) eacVar.b.k;
                    if (wdcVar == null) {
                        return;
                    }
                    x9c x9cVar = eacVar.d;
                    vcc vccVar = (vcc) wdcVar;
                    Parcel parcelZza = vccVar.zza();
                    zzc.zzc(parcelZza, bundle2);
                    zzc.zzd(parcelZza, x9cVar);
                    vccVar.zzb(4, parcelZza);
                    return;
                } catch (DeadObjectException e8) {
                    Log.e("HsdpClientImpl", "hsdpService is dead", e8);
                    return;
                } catch (RemoteException e9) {
                    Log.e("HsdpClientImpl", "Failed to call hsdpService.endSession", e9);
                    return;
                }
        }
    }

    public /* synthetic */ y7a(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ y7a(Object obj, int i2, Object obj2, boolean z) {
        this.a = i2;
        this.c = obj;
        this.b = obj2;
    }

    public y7a(yza yzaVar, rza rzaVar, yq4 yq4Var) {
        this.a = 3;
        this.b = rzaVar;
        this.c = yq4Var;
    }

    public /* synthetic */ y7a(int i2) {
        this.a = i2;
    }
}
