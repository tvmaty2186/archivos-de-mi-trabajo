package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.util.AtomicFile;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.r2;
import com.applovin.mediation.adapters.AppLovinAdapterAdViewListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.crazymaple.apm.transport.ApmConfigRefreshResult$Status;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.crazymaple.im.core.AndroidRSIMAppStateMonitor;
import com.crazymaple.im.core.AndroidRSIMAppStateMonitor$start$callbackToRegister$1;
import com.crazymaple.im.core.RSIMAppStateCallback;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.ad.splash.b;
import com.newleaf.app.android.victor.appchannel.AppDescImageDetailView;
import com.newleaf.app.android.victor.bean.EcpmGrade;
import com.newleaf.app.android.victor.bean.StartAdSwitch;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView;
import com.newleaf.app.android.victor.interackPlayer.bean.BgmInfo;
import com.newleaf.app.android.victor.launch.StartupState;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.login.phone.dialog.AisVipActivateDialog;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.view.floatview.BaseFloatView;
import com.newleaf.app.android.victor.webReward.BaseRewardWebView;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import h.i;
import h.j;
import i.d;
import io.adjoe.executor.AsyncCall;
import io.bidmachine.AdRequest;
import io.bidmachine.protobuf.RequestExtension;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.t;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ae implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ae(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x039e A[Catch: all -> 0x0381, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0381, blocks: (B:115:0x0314, B:117:0x031d, B:121:0x032e, B:124:0x0339, B:128:0x0341, B:130:0x0379, B:136:0x0384, B:138:0x038a, B:140:0x0397, B:141:0x0399, B:145:0x039e, B:150:0x03d5, B:151:0x03d8, B:156:0x03dd, B:157:0x03e0, B:146:0x03cc, B:123:0x0335, B:154:0x03db), top: B:292:0x0314, inners: #5, #9, #10 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x03e1 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:258:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:260:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:262:0x05de  */
    /* JADX WARN: Code duplicated, block: B:263:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:265:0x05ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:258:0x05b6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Handler mainHandler;
        Handler mainHandler2;
        qq qqVar;
        AtomicFile atomicFile;
        FileOutputStream fileOutputStreamStartWrite;
        long j = 0;
        int i2 = 2;
        int i3 = 10;
        int i4 = 5;
        int i5 = 1;
        switch (this.a) {
            case 0:
                AdRequest.lambda$build$2((t) this.b, (RequestExtension.Builder) this.c);
                return;
            case 1:
                AdView adView = (AdView) this.b;
                ps0 ps0Var = (ps0) this.c;
                int i6 = AdView.q;
                hf hfVar = adView.adViewListener;
                if (hfVar != null) {
                    hfVar.A(adView, ps0Var);
                    return;
                }
                return;
            case 2:
                AdView adView2 = (AdView) this.b;
                h78 h78Var = (h78) this.c;
                int i7 = AdView.q;
                hf hfVar2 = adView2.adViewListener;
                if (hfVar2 != null) {
                    hfVar2.u(adView2, h78Var);
                    return;
                }
                return;
            case 3:
                g gVar = (g) this.b;
                Context context = (Context) this.c;
                l lVar = xxa.a;
                UserInfo userInfoB = lVar.B();
                if ((userInfoB != null ? userInfoB.getEcpmGrade() : null) == null) {
                    gVar.getClass();
                    rv.S("AdmobAdManager", "AdmobManager init success isSplitRewardAd=" + g.l());
                    if (g.l()) {
                        mainHandler2 = AppConfig.INSTANCE.getMainHandler();
                        if (mainHandler2 != null) {
                            mainHandler2.post(new pg(gVar, i5));
                        }
                    } else {
                        mainHandler = AppConfig.INSTANCE.getMainHandler();
                        if (mainHandler != null) {
                            mainHandler.post(new pg(gVar, i2));
                        }
                    }
                } else {
                    UserInfo userInfoB2 = lVar.B();
                    EcpmGrade ecpmGrade = userInfoB2 != null ? userInfoB2.getEcpmGrade() : null;
                    if (ji1.s(ecpmGrade != null ? ecpmGrade.getAdvList() : null)) {
                        gVar.getClass();
                        rv.S("AdmobAdManager", "AdmobManager init success isSplitRewardAd=" + g.l());
                        if (g.l()) {
                            mainHandler2 = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler2 != null) {
                                mainHandler2.post(new pg(gVar, i5));
                            }
                        } else {
                            mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new pg(gVar, i2));
                            }
                        }
                    } else {
                        my8 my8Var = new my8();
                        gVar.n = my8Var;
                        UserInfo userInfoB3 = lVar.B();
                        EcpmGrade ecpmGrade2 = userInfoB3 != null ? userInfoB3.getEcpmGrade() : null;
                        ecpmGrade2.getClass();
                        ArrayList<String> advList = ecpmGrade2.getAdvList();
                        advList.getClass();
                        my8Var.e = 0;
                        ArrayList arrayList = my8Var.f;
                        arrayList.clear();
                        arrayList.addAll(advList);
                        my8 my8Var2 = gVar.n;
                        if (my8Var2 != null) {
                            my8Var2.b();
                        }
                        tc2 tc2Var = gVar.r;
                        int i8 = gVar.f1906h;
                        UserInfo userInfoB4 = lVar.B();
                        EcpmGrade ecpmGrade3 = userInfoB4 != null ? userInfoB4.getEcpmGrade() : null;
                        ecpmGrade3.getClass();
                        tc2Var.sendEmptyMessageDelayed(i8, ((long) ecpmGrade3.getTime_out()) * 1000);
                    }
                }
                gVar.k(false);
                context.getClass();
                if (c.b == null) {
                    UserInfo userInfoB5 = lVar.B();
                    StartAdSwitch start_ad_switch = userInfoB5 != null ? userInfoB5.getStart_ad_switch() : null;
                    if (start_ad_switch != null && start_ad_switch.getEnable() && !lVar.g0()) {
                        c.b = new b();
                    }
                }
                Handler mainHandler3 = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler3 != null) {
                    mainHandler3.post(new zd(context, i5));
                    return;
                }
                return;
            case 4:
                AisVipActivateDialog aisVipActivateDialog = (AisVipActivateDialog) this.b;
                wi2 wi2Var = (wi2) this.c;
                FragmentActivity activity = aisVipActivateDialog.getActivity();
                if (activity == null || !u8b.n(activity)) {
                    MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = wi2Var.r;
                    maxDialogHeightNestedScrollView.getClass();
                    maxDialogHeightNestedScrollView.z(0.8f, 0);
                } else {
                    MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView2 = wi2Var.r;
                    maxDialogHeightNestedScrollView2.getClass();
                    maxDialogHeightNestedScrollView2.z(0.9f, 0);
                }
                wi2Var.r.requestLayout();
                return;
            case 5:
                AndroidRSIMAppStateMonitor androidRSIMAppStateMonitor = (AndroidRSIMAppStateMonitor) this.b;
                RSIMAppStateCallback rSIMAppStateCallback = (RSIMAppStateCallback) this.c;
                int i9 = AndroidRSIMAppStateMonitor$start$callbackToRegister$1.c;
                rSIMAppStateCallback.getClass();
                androidRSIMAppStateMonitor.g = null;
                rSIMAppStateCallback.onNetworkAvailable();
                return;
            case 6:
                aq aqVar = (aq) this.b;
                as5 as5Var = (as5) this.c;
                if (aqVar.d) {
                    return;
                }
                Boolean bool = aqVar.e;
                boolean z = as5Var.a;
                if (Intrinsics.b(bool, Boolean.valueOf(z))) {
                    return;
                }
                aqVar.e = Boolean.valueOf(z);
                Iterator it = CollectionsKt.q0(aqVar.c).iterator();
                while (it.hasNext()) {
                    ((zp) it.next()).d(z);
                }
                return;
            case 7:
                EventEnvelope eventEnvelope = (EventEnvelope) this.b;
                gq gqVar = (gq) this.c;
                if (Intrinsics.b(eventEnvelope.getSubEventName(), "app_stability")) {
                    gqVar.u = 0L;
                }
                gqVar.j();
                gqVar.o();
                return;
            case 8:
                gq gqVar2 = (gq) this.b;
                cb cbVar = (cb) this.c;
                String str = "";
                if (!gqVar2.z.c) {
                    gqVar2.r.set(false);
                    gqVar2.n();
                    return;
                }
                try {
                    try {
                        if (gqVar2.j) {
                            qqVar = new qq(ApmConfigRefreshResult$Status.NOT_STARTED, "", 0L);
                        } else if (SystemClock.elapsedRealtime() < gqVar2.s) {
                            ApmConfigRefreshResult$Status apmConfigRefreshResult$Status = ApmConfigRefreshResult$Status.THROTTLED;
                            ClientAPMConfig clientAPMConfig = gqVar2.q;
                            String configVersion = clientAPMConfig != null ? clientAPMConfig.getConfigVersion() : null;
                            if (configVersion == null) {
                                configVersion = "";
                            }
                            qqVar = new qq(apmConfigRefreshResult$Status, configVersion, gqVar2.s - SystemClock.elapsedRealtime());
                        } else {
                            qqVar = gqVar2.i();
                        }
                    } catch (Throwable th) {
                        gqVar2.r.set(false);
                        throw th;
                    }
                } catch (Throwable unused) {
                    if (gqVar2.b.a) {
                        try {
                            xz8.G("config.failed");
                            Process.myPid();
                            SystemClock.elapsedRealtime();
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                    ApmConfigRefreshResult$Status apmConfigRefreshResult$Status2 = ApmConfigRefreshResult$Status.FAILED;
                    ClientAPMConfig clientAPMConfig2 = gqVar2.q;
                    String configVersion2 = clientAPMConfig2 != null ? clientAPMConfig2.getConfigVersion() : null;
                    if (configVersion2 != null) {
                        str = configVersion2;
                    }
                    long jElapsedRealtime = gqVar2.s - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime >= 0) {
                        j = jElapsedRealtime;
                    }
                    qqVar = new qq(apmConfigRefreshResult$Status2, str, j);
                    break;
                }
                gqVar2.r.set(false);
                try {
                    px8 px8Var = Result.Companion;
                    cbVar.invoke(qqVar);
                    Result.m806constructorimpl(Unit.a);
                    break;
                } catch (Throwable th2) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th2);
                }
                gqVar2.n();
                return;
            case 9:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                File file = (File) this.c;
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Intrinsics.h("incidents");
                    throw null;
                }
                file.getClass();
                gh7 gh7Var = ((kw4) t).f3532i;
                gh7Var.getClass();
                wp wpVar = (wp) gh7Var.c.invoke();
                if (wpVar != null) {
                    synchronized (wpVar) {
                        try {
                            wpVar.a();
                            if (file.isFile()) {
                                long length = file.length();
                                if (1 <= length && length < 2097153) {
                                    FileInputStream fileInputStream = new FileInputStream(file);
                                    try {
                                        byte[] bArrG = e94.G(fileInputStream, 2097152);
                                        fileInputStream.close();
                                        if (bArrG != null) {
                                            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrG);
                                            bArrDigest.getClass();
                                            String strE = oz.E(bArrDigest, "", new cb(12), 30);
                                            File file2 = new File(wpVar.a, strE.concat(".trace"));
                                            File file3 = new File(wpVar.a, strE.concat(".json"));
                                            if (!file2.exists() || !file3.exists()) {
                                                if (file2.exists()) {
                                                    Regex regex = com.crazymaple.apm.transport.c.n;
                                                    String string = new JSONObject().put("modified_at_ms", file.lastModified()).put("received_at_ms", System.currentTimeMillis()).toString();
                                                    string.getClass();
                                                    xj6.v(file3, string);
                                                    atomicFile = new AtomicFile(file2);
                                                    fileOutputStreamStartWrite = atomicFile.startWrite();
                                                    try {
                                                        fileOutputStreamStartWrite.write(bArrG);
                                                        atomicFile.finishWrite(fileOutputStreamStartWrite);
                                                    } catch (Throwable th3) {
                                                        atomicFile.failWrite(fileOutputStreamStartWrite);
                                                        throw th3;
                                                    }
                                                } else {
                                                    File[] fileArrListFiles = wpVar.a.listFiles(new l(i5));
                                                    if (fileArrListFiles == null) {
                                                        fileArrListFiles = new File[0];
                                                    }
                                                    if (fileArrListFiles.length < 5) {
                                                        Regex regex2 = com.crazymaple.apm.transport.c.n;
                                                        String string2 = new JSONObject().put("modified_at_ms", file.lastModified()).put("received_at_ms", System.currentTimeMillis()).toString();
                                                        string2.getClass();
                                                        xj6.v(file3, string2);
                                                        atomicFile = new AtomicFile(file2);
                                                        fileOutputStreamStartWrite = atomicFile.startWrite();
                                                        fileOutputStreamStartWrite.write(bArrG);
                                                        atomicFile.finishWrite(fileOutputStreamStartWrite);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        try {
                                            throw th4;
                                        } catch (Throwable th5) {
                                            l8c.b(fileInputStream, th4);
                                            throw th5;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
                gh7Var.c();
                return;
            case 10:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                HttpURLConnection httpURLConnection = (HttpURLConnection) this.c;
                if (atomicInteger.compareAndSet(0, 1)) {
                    httpURLConnection.disconnect();
                    return;
                }
                return;
            case 11:
                zb9 zb9Var = (zb9) this.b;
                try {
                    ((Runnable) this.c).run();
                    return;
                } finally {
                    zb9Var.a();
                }
            case 12:
                View view = (View) this.b;
                AppDescImageDetailView appDescImageDetailView = (AppDescImageDetailView) this.c;
                view.setVisibility(8);
                appDescImageDetailView.setVisibility(8);
                Animation animation = appDescImageDetailView.c;
                if (animation != null) {
                    animation.setAnimationListener(null);
                }
                appDescImageDetailView.c = null;
                view.clearAnimation();
                return;
            case 13:
                Integer num = (Integer) this.b;
                List list = (List) this.c;
                list.getClass();
                if (CollectionsKt.H(bw.a, num) || !CollectionsKt.H(bw.b, num)) {
                    return;
                }
                if (bw.e >= 5) {
                    bw.b().clear();
                    bw.e = 0;
                    return;
                } else {
                    bw.b().addAll(0, list);
                    bw.e++;
                    return;
                }
            case 14:
                ((AppLovinAdLoadListener) this.b).adReceived((com.applovin.impl.sdk.ad.b) this.c);
                return;
            case 15:
                ((AppLovinAdapterAdViewListener) this.b).lambda$adReceived$0((AppLovinAd) this.c);
                return;
            case 16:
                ((AppLovinFullscreenActivity) this.b).a((Long) this.c);
                return;
            case 17:
                ((AppLovinFullscreenActivity) this.b).a((r2) this.c);
                return;
            case 18:
                dx dxVar = (dx) this.b;
                wt8 wt8Var = dxVar.b;
                tu9 tu9Var = dxVar.g;
                List list2 = (List) this.c;
                try {
                    AtomicBoolean atomicBoolean = dxVar.d;
                    cx cxVar = new cx(ow2.a, new j(tu9Var));
                    j2a j2aVar = cxVar.c;
                    if (atomicBoolean.get()) {
                        j2aVar.h(null);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        i iVar = new i(dxVar, (Class) it2.next(), null);
                        cxVar.a.invoke(StartupState.IN_PROGRESS);
                        cxVar.d.add(ki1.g(cxVar, null, null, new d(iVar, null), 3));
                    }
                    if (atomicBoolean.get()) {
                        j2aVar.h(null);
                    }
                    dxVar.c.set(cxVar);
                    wt8Var.getClass();
                    wt8Var.b(cxVar, null);
                    return;
                } catch (Throwable th7) {
                    tu9Var.a(StartupState.ERROR);
                    wt8Var.getClass();
                    wt8Var.b(null, th7);
                    throw th7;
                }
            case 19:
                AsyncCall.a((AtomicBoolean) this.b, (AsyncCall) this.c);
                return;
            case 20:
                Context context2 = (Context) this.b;
                pm1 pm1Var = (pm1) this.c;
                x20.a = (AudioManager) context2.getSystemService("audio");
                pm1Var.c();
                return;
            case 21:
                j30 j30Var = (j30) this.b;
                synchronized (((i42) this.c)) {
                }
                lf3 lf3Var = j30Var.b;
                int i10 = jya.a;
                q52 q52Var = lf3Var.a.s;
                q52Var.I(q52Var.E((xe6) q52Var.d.e), 1013, new h52(17));
                return;
            case 22:
                k30 k30Var = (k30) this.b;
                synchronized (((i42) this.c)) {
                }
                mf3 mf3Var = k30Var.b;
                int i11 = iya.a;
                r52 r52Var = mf3Var.a.r;
                r52Var.I(r52Var.E((ye6) r52Var.d.e), 1013, new h52(6));
                return;
            case 23:
                x72 x72Var = (x72) this.b;
                Object obj = this.c;
                Object obj2 = x72Var.e;
                x72Var.e = obj;
                if (obj2.equals(obj)) {
                    return;
                }
                rf3 rf3Var = ((gf3) x72Var.d).a;
                ((Integer) obj2).getClass();
                Integer num2 = (Integer) obj;
                int iIntValue = num2.intValue();
                rf3Var.S();
                rf3Var.G(1, 10, num2);
                rf3Var.G(2, 10, num2);
                rf3Var.m.e(21, new g52(iIntValue, i4));
                return;
            case 24:
                BaseBottomDialog baseBottomDialog = (BaseBottomDialog) this.b;
                w wVar = (w) this.c;
                try {
                    baseBottomDialog.d = true;
                    baseBottomDialog.show(wVar, "dialog");
                    return;
                } catch (Exception unused3) {
                    baseBottomDialog.d = false;
                    return;
                }
            case 25:
                BaseFloatView baseFloatView = (BaseFloatView) this.b;
                MotionEvent motionEvent = (MotionEvent) this.c;
                int i12 = BaseFloatView.z;
                baseFloatView.b(motionEvent);
                return;
            case 26:
                BaseRewardWebView baseRewardWebView = (BaseRewardWebView) this.b;
                String str2 = (String) this.c;
                int i13 = BaseRewardWebView.e;
                baseRewardWebView.evaluateJavascript("javascript:nativeToWeb(" + str2 + ")", null);
                return;
            case 27:
                BaseWebFloatingView baseWebFloatingView = (BaseWebFloatingView) this.b;
                String str3 = (String) this.c;
                int i14 = BaseWebFloatingView.A;
                try {
                    WebProtocol webProtocol = (WebProtocol) qc4.a.fromJson(str3, WebProtocol.class);
                    AtomicLong atomicLong = com.newleaf.app.android.victor.webReward.c.a;
                    Context context3 = baseWebFloatingView.getContext();
                    ds5 ds5VarD = xz8.D(baseWebFloatingView);
                    webProtocol.getClass();
                    com.newleaf.app.android.victor.webReward.c.c(context3, ds5VarD, webProtocol, baseWebFloatingView.getParams(), new b0(baseWebFloatingView, 23), baseWebFloatingView.m());
                    return;
                } catch (Exception e) {
                    zy5 zy5Var = zy5.a;
                    zy5.a.e("reelshort", "BaseWebFloatingView(), processWebMessage exception==>" + e);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("_err_code", "-99001");
                    linkedHashMap.put("_err_info", "BaseWebFloatingView(), processWebMessage exception: " + e);
                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                    cVar.getClass();
                    cVar.I("m_error_log", "", linkedHashMap);
                    return;
                }
            case 28:
                nj0 nj0Var = (nj0) this.b;
                String url = ((BgmInfo) this.c).getUrl();
                if (url == null) {
                    url = "";
                }
                try {
                    jv2 jv2Var = (jv2) nj0Var.e.getValue();
                    if (jv2Var != null) {
                        jv2Var.c(new r94(url), new j(i3, url, nj0Var));
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    nj0.c(ji1.v() ? "-1" : "-2", url, e2.toString());
                    return;
                }
            default:
                w7 w7Var = (w7) this.b;
                BindEmailActivityV3 bindEmailActivityV3 = (BindEmailActivityV3) this.c;
                int i15 = BindEmailActivityV3.F;
                AppCompatEditText appCompatEditText = w7Var.r;
                appCompatEditText.requestFocus();
                Object systemService = bindEmailActivityV3.getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(appCompatEditText, 1);
                    return;
                }
                return;
        }
    }
}
