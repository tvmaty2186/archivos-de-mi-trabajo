package defpackage;

import android.app.Activity;
import android.content.Context;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.WorkDatabase;
import com.applovin.impl.g3;
import com.applovin.impl.i;
import com.applovin.impl.m0;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.h;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.sdk.d;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.WebSocketTransport;
import com.crazymaple.im.event.ErrorEvent;
import com.crazymaple.im.exception.UnclassifiedError;
import com.crazymaple.im.internal.protocol.Protocol;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.e;
import com.facebook.appevents.iap.f;
import com.facebook.appevents.ml.ModelManager$Task;
import com.facebook.internal.g1;
import com.facebook.j0;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.google.android.ump.FormError;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.cmsrn.bridge.permission.NativePermissionModule;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.paylib.dialog.PaymentProtectionDialog;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.reelshort.test.TestDownloadActivity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.logging.Logger;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m91 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m91(PaymentProtectionDialog paymentProtectionDialog, w wVar, String str, ReportBean reportBean) {
        this.a = 16;
        this.b = paymentProtectionDialog;
        this.c = wVar;
        this.e = str;
        this.d = reportBean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objH;
        Object objH2;
        JsonElement jsonElement;
        Object objH3;
        JsonElement jsonElement2;
        String[] strArrF;
        int i2 = 2;
        int i3 = 1;
        bufferedWriter = null;
        BufferedWriter bufferedWriter = null;
        switch (this.a) {
            case 0:
                Client client = (Client) this.b;
                WebSocketTransport webSocketTransport = (WebSocketTransport) this.c;
                Function0 function0 = (Function0) this.d;
                String str = (String) this.e;
                Client.Companion companion = Client.INSTANCE;
                webSocketTransport.getClass();
                function0.getClass();
                str.getClass();
                if (client.c != webSocketTransport) {
                    return;
                }
                try {
                    function0.invoke();
                    return;
                } catch (Throwable th) {
                    StringBuilder sbO = js1.o("transport ", str, " exception error=");
                    sbO.append(th.getClass().getName());
                    sbO.append(": ");
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    sbO.append(message);
                    Client.f(sbO.toString());
                    client.k.onError(client, new ErrorEvent(new UnclassifiedError(th), null, 2, null));
                    Client.processDisconnect$default(client, 2, "bad protocol (" + str + ')', false, null, 8, null);
                    return;
                }
            case 1:
                Client client2 = (Client) this.b;
                Protocol.Command command = (Protocol.Command) this.c;
                CompletionCallback completionCallback = (CompletionCallback) this.d;
                Throwable th2 = (Throwable) this.e;
                Client.Companion companion2 = Client.INSTANCE;
                completionCallback.getClass();
                client2.a(command);
                th2.getClass();
                completionCallback.onFail(th2);
                return;
            case 2:
                AudioTrack audioTrack = (AudioTrack) this.b;
                du4 du4Var = (du4) this.c;
                Handler handler = (Handler) this.d;
                m3 m3Var = (m3) this.e;
                int i4 = 25;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (du4Var != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new im0(i4, du4Var, m3Var));
                    }
                    synchronized (i62.j0) {
                        try {
                            int i5 = i62.l0 - 1;
                            i62.l0 = i5;
                            if (i5 == 0) {
                                i62.k0.shutdown();
                                i62.k0 = null;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th4) {
                    if (du4Var != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new im0(i4, du4Var, m3Var));
                    }
                    synchronized (i62.j0) {
                        try {
                            int i6 = i62.l0 - 1;
                            i62.l0 = i6;
                            if (i6 == 0) {
                                i62.k0.shutdown();
                                i62.k0 = null;
                            }
                            throw th4;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            case 3:
                qa2 qa2Var = (qa2) this.b;
                y90 y90Var = (y90) this.c;
                String str2 = y90Var.a;
                fka fkaVar = (fka) this.d;
                w80 w80Var = (w80) this.e;
                qa2Var.getClass();
                Logger logger = qa2.f;
                try {
                    bka bkaVarA = qa2Var.c.a(str2);
                    if (bkaVarA == null) {
                        String str3 = "Transport backend '" + str2 + "' is not registered";
                        logger.warning(str3);
                        fkaVar.d(new IllegalArgumentException(str3));
                    } else {
                        qa2Var.e.n(new cd(qa2Var, 4, y90Var, ((o21) bkaVarA).a(w80Var)));
                        fkaVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    fkaVar.d(e);
                    return;
                }
            case 4:
                DevLoadingModule.showMessage$lambda$0((DevLoadingModule) this.b, (String) this.e, (Double) this.c, (Double) this.d);
                return;
            case 5:
                ImageStoreManager.getBase64ForTag$lambda$0((ImageStoreManager) this.b, (String) this.e, (Callback) this.c, (Callback) this.d);
                return;
            case 6:
                ImageViewUtils.a((String) this.e, (l) this.b, (ImageView) this.c, (Uri) this.d);
                return;
            case 7:
                e eVar = (e) this.b;
                Runnable runnable = (Runnable) this.c;
                InAppPurchaseUtils.IAPProductType iAPProductType = (InAppPurchaseUtils.IAPProductType) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                if (st1.a.contains(e.class)) {
                    return;
                }
                try {
                    Class cls = eVar.e;
                    iAPProductType.getClass();
                    InAppPurchaseUtils.e(eVar.b, eVar.f891i, eVar.d(), eVar.k.a(iAPProductType, arrayList), Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new bp1(eVar, runnable, i3)));
                    return;
                } catch (Throwable th6) {
                    st1.a(e.class, th6);
                    return;
                }
            case 8:
                f fVar = (f) this.b;
                Runnable runnable2 = (Runnable) this.c;
                InAppPurchaseUtils.IAPProductType iAPProductType2 = (InAppPurchaseUtils.IAPProductType) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (st1.a.contains(f.class)) {
                    return;
                }
                try {
                    Class cls2 = fVar.n;
                    Object objNewProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new bp1(fVar, new Object[]{runnable2}, i2));
                    Object objF = fVar.f(iAPProductType2, arrayList2);
                    if (objF != null) {
                        InAppPurchaseUtils.e(fVar.b, fVar.v, fVar.d(), objF, objNewProxyInstance);
                        return;
                    }
                    return;
                } catch (Throwable th7) {
                    st1.a(f.class, th7);
                    return;
                }
            case 9:
                Object obj = this.b;
                wq wqVar = (wq) this.c;
                Function2 function2 = (Function2) this.d;
                xq xqVar = (xq) this.e;
                synchronized (obj) {
                    try {
                        if (!((Boolean) wqVar.invoke()).booleanValue()) {
                            qh5 qh5Var = new qh5(Thread.getDefaultUncaughtExceptionHandler(), function2);
                            Thread.setDefaultUncaughtExceptionHandler(qh5Var);
                            xqVar.invoke(qh5Var);
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
                return;
            case 10:
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) this.b;
                EarnRewardWebView earnRewardWebView = (EarnRewardWebView) this.c;
                Function1 function1 = (Function1) this.d;
                String str4 = (String) this.e;
                if (lotteryFloatingView.M) {
                    return;
                }
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl((WebProtocol) qc4.a.fromJson(str4, WebProtocol.class));
                } catch (Throwable th9) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th9);
                }
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                WebProtocol webProtocol = (WebProtocol) objH;
                if (!Intrinsics.b(webProtocol != null ? webProtocol.getName() : null, "floatingBoxAction")) {
                    function1.invoke(str4);
                    if (Intrinsics.b(webProtocol != null ? webProtocol.getName() : null, "firstLoadFinish")) {
                        try {
                            JsonObject params = webProtocol.getParams();
                            objH2 = Result.m806constructorimpl((params == null || (jsonElement = params.get("isSuccess")) == null) ? null : Boolean.valueOf(jsonElement.getAsBoolean()));
                            break;
                        } catch (Throwable th10) {
                            px8 px8Var3 = Result.Companion;
                            objH2 = y02.h(th10);
                        }
                        if (Intrinsics.b(Result.m812isFailureimpl(objH2) ? null : objH2, Boolean.FALSE)) {
                            lotteryFloatingView.n(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), null, 6, null));
                json.getClass();
                earnRewardWebView.a(json);
                try {
                    JsonObject params2 = webProtocol.getParams();
                    objH3 = Result.m806constructorimpl((params2 == null || (jsonElement2 = params2.get(HandleInvocationsFromAdViewer.KEY_ACTION)) == null) ? null : jsonElement2.getAsString());
                } catch (Throwable th11) {
                    px8 px8Var4 = Result.Companion;
                    objH3 = y02.h(th11);
                }
                String str5 = (String) (Result.m812isFailureimpl(objH3) ? null : objH3);
                if (Intrinsics.b(str5, "show")) {
                    function1.invoke(c94.H(new WebProtocol(null, "pageRender", null, 5, null)));
                    return;
                } else {
                    if (Intrinsics.b(str5, "close")) {
                        lotteryFloatingView.n(true);
                        return;
                    }
                    return;
                }
                break;
            case 11:
                Fragment fragment = (Fragment) this.b;
                View view = (View) this.c;
                TabType tabType = (TabType) this.d;
                MainFragment mainFragment = (MainFragment) this.e;
                if (fragment.getView() != view) {
                    return;
                }
                if (tabType == TabType.FOR_YOU) {
                    if (fragment.getParentFragment() == mainFragment) {
                        LinkedHashSet linkedHashSet = MainFragment.L;
                        mainFragment.A(fragment, tabType);
                        return;
                    }
                    return;
                }
                LinkedHashSet linkedHashSet2 = MainFragment.L;
                mainFragment.B(mainFragment.T(), view);
                if (tabType == TabType.HOME) {
                    MainFragment.z(mainFragment.T(), view);
                    return;
                }
                return;
            case 12:
                ((MaxFullscreenAdImpl) this.b).a((Activity) this.c, (Context) this.d, (i) this.e);
                return;
            case 13:
                ((MaxFullscreenAdImpl) this.b).a((String) this.e, (String) this.c, (Activity) this.d);
                return;
            case 14:
                ((MediationServiceImpl) this.b).a((g3) this.c, (Long) this.d, (MaxAdListener) this.e);
                return;
            case 15:
                NativePermissionModule.requestPermission$lambda$1((NativePermissionModule) this.b, (String) this.e, (Promise) this.c, (AppCompatActivity) this.d);
                return;
            case 16:
                PaymentProtectionDialog paymentProtectionDialog = (PaymentProtectionDialog) this.b;
                w wVar = (w) this.c;
                String str6 = (String) this.e;
                ReportBean reportBean = (ReportBean) this.d;
                paymentProtectionDialog.dismissAllowingStateLoss();
                PaymentProtectionDialog paymentProtectionDialog2 = new PaymentProtectionDialog();
                paymentProtectionDialog2.f2157h = str6;
                paymentProtectionDialog2.f2158i = reportBean;
                paymentProtectionDialog2.x(wVar);
                return;
            case 17:
                fy8 fy8Var = (fy8) this.b;
                String str7 = (String) this.e;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                um4 um4Var = new um4();
                um4Var.e(null, "https://v-api.crazymaplestudios.com/");
                String str10 = um4Var.b().d;
                um4 um4Var2 = new um4();
                um4Var2.e(null, "https://d1k8g7qaebqd28.cloudfront.net/");
                String str11 = um4Var2.b().d;
                if ((!TextUtils.equals(str10, str7) && !TextUtils.equals(str11, str7)) || "Socket closed".equals(str8) || "Socket is closed".equals(str8)) {
                    return;
                }
                if (SystemClock.elapsedRealtime() - fy8Var.c <= 15000) {
                    yz0.q("checkChangeBaseUrl host = ", str7, " error = ", str9, "fy8");
                    fy8Var.c("request_failed", str7, str9);
                    return;
                }
                yz0.q("checkChangeBaseUrl host = ", str7, " error = ", str9, "fy8");
                fy8Var.f = str9;
                if (TextUtils.equals(str10, str7)) {
                    lt8.a.getClass();
                    c.M("host_switch", "https://v-api.crazymaplestudios.com/", "https://d1k8g7qaebqd28.cloudfront.net/", str9);
                    fy8Var.e = "https://d1k8g7qaebqd28.cloudfront.net/";
                    fy8Var.h("https://d1k8g7qaebqd28.cloudfront.net/");
                    return;
                }
                lt8.a.getClass();
                c.M("host_switch", "https://d1k8g7qaebqd28.cloudfront.net/", "https://v-api.crazymaplestudios.com/", str9);
                fy8Var.e = "https://v-api.crazymaplestudios.com/";
                fy8Var.h("https://v-api.crazymaplestudios.com/");
                return;
            case 18:
                List list = (List) this.b;
                tub tubVar = (tub) this.c;
                tm1 tm1Var = (tm1) this.d;
                WorkDatabase workDatabase = (WorkDatabase) this.e;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((k69) it.next()).d(tubVar.a);
                }
                m69.b(tm1Var, workDatabase, list);
                return;
            case 19:
                rd9 rd9Var = (rd9) this.b;
                td9 td9Var = (td9) this.c;
                RecyclerView recyclerView = (RecyclerView) this.d;
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) this.e;
                rd9Var.k = false;
                if (rd9Var.f4036i == null) {
                    return;
                }
                if (td9Var.g(recyclerView)) {
                    rd9Var.notifyItemRangeChanged(0, rd9Var.getItemCount(), k05.f3449h);
                }
                View view2 = baseRecyclerViewRootViewHolder.itemView;
                view2.getClass();
                td9.b(view2, rd9Var.f4036i);
                return;
            case 20:
                TestDownloadActivity testDownloadActivity = (TestDownloadActivity) this.b;
                String str12 = (String) this.e;
                gz2 gz2Var = (gz2) this.c;
                nl3 nl3Var = (nl3) this.d;
                LinkedHashSet linkedHashSet3 = testDownloadActivity.L;
                LinkedHashSet linkedHashSet4 = testDownloadActivity.K;
                LinkedHashSet linkedHashSet5 = testDownloadActivity.J;
                LinkedHashMap linkedHashMap = testDownloadActivity.H;
                String str13 = gz2Var.a;
                if (linkedHashMap.containsKey(str13)) {
                    testDownloadActivity.R = gz2Var;
                    if (nl3Var instanceof ml3) {
                        linkedHashSet5.add(str13);
                        linkedHashSet4.remove(str13);
                        linkedHashSet3.remove(str13);
                        File file = ((ml3) nl3Var).a;
                        testDownloadActivity.P(file.length(), file.length());
                        testDownloadActivity.Q(jl5.i("下载完成: ", file.getName(), " (", TestDownloadActivity.O(gz2Var), ")"));
                        testDownloadActivity.K(do3.k(str12, " ", TestDownloadActivity.O(gz2Var), " 完成 -> ", file.getAbsolutePath()));
                        return;
                    }
                    if (!(nl3Var instanceof ll3)) {
                        l2c.g();
                        return;
                    }
                    linkedHashSet5.remove(str13);
                    ll3 ll3Var = (ll3) nl3Var;
                    String str14 = ll3Var.a;
                    if (linkedHashSet4.contains(str13)) {
                        testDownloadActivity.Q("已暂停，点击继续可恢复 (" + TestDownloadActivity.O(gz2Var) + ")");
                        testDownloadActivity.K("任务暂停 " + TestDownloadActivity.O(gz2Var) + ": " + str14);
                        return;
                    }
                    if (linkedHashSet3.contains(str13) || !ji1.w(testDownloadActivity)) {
                        linkedHashSet3.add(str13);
                        testDownloadActivity.Q("网络不可用，等待恢复后续传 (" + TestDownloadActivity.O(gz2Var) + ")");
                        testDownloadActivity.K("网络异常导致下载停止 " + TestDownloadActivity.O(gz2Var) + ": " + str14);
                        return;
                    }
                    if (Intrinsics.b(str14, "CANCELED")) {
                        testDownloadActivity.Q("任务已取消 (" + TestDownloadActivity.O(gz2Var) + ")");
                        testDownloadActivity.K("任务取消 ".concat(TestDownloadActivity.O(gz2Var)));
                        return;
                    }
                    testDownloadActivity.Q(jl5.i("下载失败: ", str14, " (", TestDownloadActivity.O(gz2Var), ")"));
                    String strO = TestDownloadActivity.O(gz2Var);
                    Throwable th12 = ll3Var.b;
                    String message2 = th12 != null ? th12.getMessage() : null;
                    if (message2 == null) {
                        message2 = "";
                    }
                    StringBuilder sbO2 = dv9.o("下载失败 ", strO, ": ", str14, ", ");
                    sbO2.append(message2);
                    testDownloadActivity.K(sbO2.toString());
                    return;
                }
                return;
            case 21:
                em3 em3Var = (em3) this.b;
                String str15 = (String) this.e;
                Map map = (Map) this.c;
                List list2 = (List) this.d;
                rj6 rj6Var = (rj6) em3Var.b;
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) em3Var.g;
                if (((String) atomicMarkableReference.getReference()) != null) {
                    rj6Var.i(str15, (String) atomicMarkableReference.getReference());
                }
                if (!map.isEmpty()) {
                    rj6Var.h(str15, map, false);
                }
                if (list2.isEmpty()) {
                    return;
                }
                File fileF = rj6Var.a.f(str15, "rollouts-state");
                if (list2.isEmpty()) {
                    rj6.g(fileF, "Rollout state is empty for session: " + str15);
                    return;
                }
                try {
                    try {
                        String strE = rj6.e(list2);
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileF), rj6.b));
                        try {
                            bufferedWriter2.write(strE);
                            bufferedWriter2.flush();
                            ki1.i(bufferedWriter2, "Failed to close rollouts state file.");
                            return;
                        } catch (Exception unused) {
                            bufferedWriter = bufferedWriter2;
                            rj6.f(fileF);
                            ki1.i(bufferedWriter, "Failed to close rollouts state file.");
                            return;
                        } catch (Throwable th13) {
                            th = th13;
                            bufferedWriter = bufferedWriter2;
                            ki1.i(bufferedWriter, "Failed to close rollouts state file.");
                            throw th;
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Throwable th14) {
                    th = th14;
                }
                break;
            case 22:
                JSONObject jSONObject = (JSONObject) this.b;
                String str16 = (String) this.e;
                acb acbVar = (acb) this.c;
                String str17 = (String) this.d;
                if (st1.a.contains(acb.class)) {
                    return;
                }
                try {
                    str16.getClass();
                    try {
                        String lowerCase = g1.m(j0.a()).toLowerCase();
                        lowerCase.getClass();
                        float[] fArrL = mk3.l(lowerCase, jSONObject);
                        String strN = mk3.n(str16, acbVar.d, lowerCase);
                        if (fArrL != null && (strArrF = wl6.f(ModelManager$Task.MTML_APP_EVENT_PREDICTION, new float[][]{fArrL}, new String[]{strN})) != null) {
                            String str18 = strArrF[0];
                            o48.a(str17, str18);
                            if (Intrinsics.b(str18, "other")) {
                                return;
                            }
                            HashSet hashSet = acb.e;
                            u57.k(str18, str16, fArrL);
                            return;
                        }
                        return;
                    } catch (Exception unused3) {
                        return;
                    }
                } catch (Throwable th15) {
                    st1.a(acb.class, th15);
                    return;
                }
            case 23:
                ((a) this.b).a((FormError) this.c, (m0) this.d, (a.InterfaceC0027a) this.e);
                return;
            case 24:
                com.vungle.ads.internal.load.c.a((File) this.b, (com.vungle.ads.internal.load.c) this.c, (com.vungle.ads.internal.downloader.l) this.d, (com.vungle.ads.internal.load.i) this.e);
                return;
            case 25:
                com.vungle.ads.internal.load.c.a((com.vungle.ads.internal.downloader.l) this.b, (com.vungle.ads.internal.load.i) this.c, (com.vungle.ads.internal.load.c) this.d, (com.vungle.ads.internal.downloader.c) this.e);
                return;
            case 26:
                ((d) this.b).a((File) this.c, (d.c) this.d, (d.a) this.e);
                return;
            case 27:
                ((com.applovin.impl.g1) this.b).a((AppLovinNativeAdImpl) this.c, (Activity) this.d, (Uri) this.e);
                return;
            case 28:
                ((com.applovin.impl.g1) this.b).a((com.applovin.impl.adview.a) this.c, (Activity) this.d, (Uri) this.e);
                return;
            default:
                ((h) this.b).a((MaxAdapter.OnCompletionListener) this.c, (MaxAdapterInitializationParameters) this.d, (Activity) this.e);
                return;
        }
    }

    public /* synthetic */ m91(int i2, String str, Object obj, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.e = str;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ m91(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ m91(String str, l lVar, ImageView imageView, Uri uri) {
        this.a = 6;
        this.e = str;
        this.b = lVar;
        this.c = imageView;
        this.d = uri;
    }
}
