package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.applovin.impl.m5;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.cms.ad.sdk.strategy.admob.AdMobBanner;
import com.cms.ad.sdk.strategy.admob.AdMobNative;
import com.cms.ad.sdk.strategy.admob.AdMobReward;
import com.cms.ad.sdk.strategy.admob.AdMobSplashFullScreen;
import com.crazymaple.eventtracking.HeadersProvider;
import com.google.ads.mediation.bidmachine.BidMachineMediationAdapter;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.concurrency.a;
import com.google.firebase.sessions.api.SessionSubscriber$Name;
import com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity;
import com.newleaf.app.android.victor.view.CodeBoxView;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import io.bidmachine.BidTokenCallback;
import io.bidmachine.protobuf.rendering.Rendering;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class zc implements OnPaidEventListener, OnUserEarnedRewardListener, kq5, ConsentInformation.OnConsentInfoUpdateFailureListener, OnSuccessListener, ud7, HeadersProvider, fc7, d54, ne7, BidTokenCallback, w4, qj8, lc2, sk1, Continuation, kv5, jv5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zc(ak akVar, ew5 ew5Var, xd6 xd6Var, IOException iOException, boolean z) {
        this.a = 29;
        this.b = xd6Var;
    }

    @Override // defpackage.d54
    public Object apply(Object obj) {
        return AppLovinNativeAdImpl.lambda$getOpenMeasurementVerificationScriptResources$11((rw) this.b, (m5) obj);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x02dd  */
    @Override // defpackage.sk1
    public Object c(tr trVar) {
        String str;
        String str2;
        String str3;
        FirebaseCrashlytics firebaseCrashlytics;
        boolean z;
        NetworkInfo activeNetworkInfo;
        Resources resources;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i2 = CrashlyticsRegistrar.d;
        System.currentTimeMillis();
        go3 go3Var = (go3) trVar.a(go3.class);
        po3 po3Var = (po3) trVar.a(po3.class);
        hh7 hh7VarJ = trVar.j(bu1.class);
        hh7 hh7VarJ2 = trVar.j(uj.class);
        hh7 hh7VarJ3 = trVar.j(wo3.class);
        ExecutorService executorService = (ExecutorService) trVar.c(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) trVar.c(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) trVar.c(crashlyticsRegistrar.c);
        go3Var.a();
        Context context = go3Var.a;
        String packageName = context.getPackageName();
        String str4 = "FirebaseCrashlytics";
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 19.4.0 for " + packageName, null);
        a aVar = new a(executorService, executorService2);
        em3 em3Var = new em3(context);
        ir irVar = new ir(go3Var);
        ur4 ur4Var = new ur4(context, packageName, po3Var, irVar);
        du1 du1Var = new du1(hh7VarJ);
        xj xjVar = new xj(hh7VarJ2);
        ut1 ut1Var = new ut1(irVar, em3Var);
        com.google.firebase.sessions.api.a aVar2 = com.google.firebase.sessions.api.a.a;
        SessionSubscriber$Name sessionSubscriber$Name = SessionSubscriber$Name.CRASHLYTICS;
        com.google.firebase.sessions.api.a aVar3 = com.google.firebase.sessions.api.a.a;
        yo3 yo3VarA = com.google.firebase.sessions.api.a.a(sessionSubscriber$Name);
        if (yo3VarA.b != null) {
            Objects.toString(sessionSubscriber$Name);
        } else {
            yo3VarA.b = ut1Var;
            Objects.toString(sessionSubscriber$Name);
            yo3VarA.a.b(null);
        }
        au1 au1Var = new au1(go3Var, ur4Var, du1Var, irVar, new wj(xjVar), new wj(xjVar), em3Var, ut1Var, new aa4(hh7VarJ3, 25), aVar);
        a aVar4 = au1Var.p;
        go3Var.a();
        String str5 = go3Var.c.b;
        int iU = ki1.u(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iU == 0) {
            iU = ki1.u(context, "com.crashlytics.android.build_id", "string");
        }
        String string = iU != 0 ? context.getResources().getString(iU) : null;
        ArrayList arrayList = new ArrayList();
        int iU2 = ki1.u(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iU3 = ki1.u(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iU4 = ki1.u(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iU2 == 0 || iU3 == 0 || iU4 == 0) {
            str = str5;
            str2 = string;
            str3 = "FirebaseCrashlytics";
            String.format("Could not find resources: %d %d %d", Integer.valueOf(iU2), Integer.valueOf(iU3), Integer.valueOf(iU4));
        } else {
            String[] stringArray = context.getResources().getStringArray(iU2);
            String[] stringArray2 = context.getResources().getStringArray(iU3);
            String[] stringArray3 = context.getResources().getStringArray(iU4);
            str = str5;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i3 = 0;
                while (i3 < stringArray3.length) {
                    int i4 = i3;
                    arrayList.add(new rt0(stringArray[i4], stringArray2[i4], stringArray3[i4]));
                    i3 = i4 + 1;
                    string = string;
                    str4 = str4;
                }
                str2 = string;
                str3 = str4;
            } else {
                str2 = string;
                str3 = "FirebaseCrashlytics";
                String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
            }
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ((rt0) obj).getClass();
        }
        String str6 = str;
        try {
            lv lvVarA = lv.a(context, ur4Var, str6, str2, arrayList, new py5(context, 8));
            fi4 fi4Var = new fi4(22);
            String str7 = lvVarA.f;
            String str8 = lvVarA.g;
            String strD = ur4Var.d();
            a4a a4aVar = new a4a(2);
            aa4 aa4Var = new aa4(a4aVar, 28);
            zr zrVar = new zr(em3Var);
            Locale locale = Locale.US;
            ra2 ra2Var = new ra2(fi4Var, yz0.h("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str6, "/settings"));
            String str9 = Build.MANUFACTURER;
            String str10 = ur4.f4314h;
            String strI = js1.i(str9.replaceAll(str10, ""), "/", Build.MODEL.replaceAll(str10, ""));
            String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str10, "");
            String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str10, "");
            int iU5 = ki1.u(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (iU5 == 0) {
                iU5 = ki1.u(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {iU5 != 0 ? context.getResources().getString(iU5) : null, str6, str8, str7};
            ArrayList arrayList2 = new ArrayList();
            for (int i6 = 0; i6 < 4; i6++) {
                String str11 = strArr[i6];
                if (str11 != null) {
                    arrayList2.add(str11.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList2);
            StringBuilder sb = new StringBuilder();
            int size2 = arrayList2.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                sb.append((String) obj2);
            }
            String string2 = sb.toString();
            String str12 = str3;
            com.google.firebase.crashlytics.internal.settings.a aVar5 = new com.google.firebase.crashlytics.internal.settings.a(context, new qg9(str6, strI, strReplaceAll, strReplaceAll2, ur4Var, string2.length() > 0 ? ki1.M(string2) : null, str8, str7, DeliveryMechanism.determineFrom(strD).getId()), a4aVar, aa4Var, zrVar, ra2Var, irVar);
            aVar5.c(aVar).addOnFailureListener(executorService3, new ho3(0));
            em3 em3Var2 = au1Var.j;
            Context context2 = au1Var.a;
            if (context2 == null || (resources = context2.getResources()) == null) {
                z = true;
            } else {
                int iU6 = ki1.u(context2, "com.crashlytics.RequireBuildId", "bool");
                if (iU6 > 0) {
                    z = resources.getBoolean(iU6);
                } else {
                    int iU7 = ki1.u(context2, "com.crashlytics.RequireBuildId", "string");
                    if (iU7 > 0) {
                        z = Boolean.parseBoolean(context2.getString(iU7));
                    } else {
                        z = true;
                    }
                }
            }
            String str13 = lvVarA.b;
            if (z && TextUtils.isEmpty(str13)) {
                Log.e(str12, ".");
                Log.e(str12, ".     |  | ");
                Log.e(str12, ".     |  |");
                Log.e(str12, ".     |  |");
                Log.e(str12, ".   \\ |  | /");
                Log.e(str12, ".    \\    /");
                Log.e(str12, ".     \\  /");
                Log.e(str12, ".      \\/");
                Log.e(str12, ".");
                Log.e(str12, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                Log.e(str12, ".");
                Log.e(str12, ".      /\\");
                Log.e(str12, ".     /  \\");
                Log.e(str12, ".    /    \\");
                Log.e(str12, ".   / |  | \\");
                Log.e(str12, ".     |  |");
                Log.e(str12, ".     |  |");
                Log.e(str12, ".     |  |");
                Log.e(str12, ".");
                j2b.h("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str14 = new ow0().a;
            try {
                au1Var.f = new py5("crash_marker", em3Var2);
                au1Var.e = new py5("initialization_marker", em3Var2);
                em3 em3Var3 = new em3(str14, em3Var2, aVar4);
                py5 py5Var = new py5(em3Var2);
                py5 py5Var2 = new py5(new ut9[]{new fi4(26)});
                ((hh7) au1Var.o.b).a(new l57(28));
                au1Var.f294h = new com.google.firebase.crashlytics.internal.common.a(au1Var.a, au1Var.f295i, au1Var.b, au1Var.j, au1Var.f, lvVarA, em3Var3, py5Var, em3.d(au1Var.a, au1Var.f295i, au1Var.j, lvVarA, py5Var, em3Var3, py5Var2, aVar5, au1Var.c, au1Var.m, au1Var.p), au1Var.n, au1Var.l, au1Var.m, au1Var.p);
                py5 py5Var3 = au1Var.e;
                em3 em3Var4 = (em3) py5Var3.b;
                String str15 = (String) py5Var3.c;
                em3Var4.getClass();
                boolean zExists = new File((File) em3Var4.c, str15).exists();
                try {
                    au1Var.g = Boolean.TRUE.equals((Boolean) aVar4.a.a.submit(new ht0(au1Var, 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                    au1Var.g = false;
                }
                com.google.firebase.crashlytics.internal.common.a aVar6 = au1Var.f294h;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                aVar6.e.a.a(new im0(19, aVar6, str14));
                hv1 hv1Var = new hv1(new aa4(aVar6, 10), aVar5, defaultUncaughtExceptionHandler, aVar6.j);
                aVar6.n = hv1Var;
                Thread.setDefaultUncaughtExceptionHandler(hv1Var);
                if (!zExists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    aVar4.a.a(new xt1(au1Var, aVar5, 0));
                } else {
                    au1Var.b(aVar5);
                }
            } catch (Exception e) {
                Log.e(str12, "Crashlytics was not started due to an exception during initialization", e);
                au1Var.f294h = null;
            }
            firebaseCrashlytics = new FirebaseCrashlytics(au1Var);
            System.currentTimeMillis();
            return firebaseCrashlytics;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e(str3, "Error retrieving app package info.", e2);
            firebaseCrashlytics = null;
        }
    }

    @Override // defpackage.lc2
    public void g(tb8 tb8Var) {
        ((du1) this.b).b.set((bu1) tb8Var.get());
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 4:
                return "Unsupported TaskName - " + ((Rendering.Phase.Event.Task.TaskName) obj).name();
            case 5:
                return "Unsupported ViewComponentType - " + ((Rendering.Phase.ViewComponent.ViewComponentType) obj).name();
            case 6:
                return "Unsupported EventName - " + ((Rendering.Phase.Event.EventName) obj).name();
            default:
                return "Unsupported ScaleType - " + ((Rendering.Image.ScaleType) obj).name();
        }
    }

    @Override // com.crazymaple.eventtracking.HeadersProvider
    public Map getHeaders() {
        jr jrVar = (jr) this.b;
        hq hqVar = (hq) jrVar.a.d.invoke();
        String str = hqVar.a;
        String str2 = hqVar.d;
        String str3 = hqVar.c;
        String str4 = Build.VERSION.RELEASE;
        String str5 = hqVar.b;
        if (!jrVar.f.matches(str)) {
            zg0.p("Failed requirement.");
            return null;
        }
        if (!StringsKt.V(str5)) {
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str5.getBytes(charset);
            bytes.getClass();
            if (bytes.length <= 64) {
                if (!StringsKt.V("0.2.3")) {
                    byte[] bytes2 = "0.2.3".getBytes(charset);
                    bytes2.getClass();
                    if (bytes2.length <= 64) {
                        byte[] bytes3 = str4.getBytes(charset);
                        bytes3.getClass();
                        if (bytes3.length > 64) {
                            zg0.p("Failed requirement.");
                            return null;
                        }
                        byte[] bytes4 = str3.getBytes(charset);
                        bytes4.getClass();
                        if (bytes4.length > 128) {
                            zg0.p("Failed requirement.");
                            return null;
                        }
                        byte[] bytes5 = str2.getBytes(charset);
                        bytes5.getClass();
                        if (bytes5.length > 16) {
                            zg0.p("Failed requirement.");
                            return null;
                        }
                        LinkedHashMap linkedHashMapG = b.g(new Pair("channelId", hqVar.a), new Pair("clientVer", str5), new Pair("sdkVersion", "0.2.3"), new Pair("osType", "Android"), new Pair("clientTraceId", jrVar.e));
                        if (str4.length() > 0) {
                            linkedHashMapG.put("deviceVersion", str4);
                        }
                        if (str3.length() > 0) {
                            linkedHashMapG.put("devId", str3);
                        }
                        if (str2.length() > 0) {
                            linkedHashMapG.put(Keys.WebAuth.QUERY_LANGUAGE, str2);
                        }
                        Collection collectionValues = linkedHashMapG.values();
                        collectionValues.getClass();
                        Collection<String> collection = collectionValues;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            for (String str6 : collection) {
                                str6.getClass();
                                for (int i2 = 0; i2 < str6.length(); i2++) {
                                    char cCharAt = str6.charAt(i2);
                                    if (Character.isISOControl(cCharAt) && cCharAt != '\t') {
                                        zg0.p("Failed requirement.");
                                        return null;
                                    }
                                }
                            }
                        }
                        return linkedHashMapG;
                    }
                }
                zg0.p("Failed requirement.");
                return null;
            }
        }
        zg0.p("Failed requirement.");
        return null;
    }

    @Override // defpackage.w4
    public boolean i(View view) {
        BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) this.b;
        int i2 = BottomSheetDragHandleView.j;
        return bottomSheetDragHandleView.c();
    }

    @Override // defpackage.kv5
    public void invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 26:
                ((ge6) ((dk) obj)).n = (PlaybackException) obj2;
                break;
            case 27:
                i42 i42Var = (i42) obj2;
                ge6 ge6Var = (ge6) ((dk) obj);
                ge6Var.x += i42Var.f2989h;
                ge6Var.y += i42Var.f;
                break;
            case 28:
                ((fe6) ((ck) obj)).o = (io.bidmachine.media3.common.PlaybackException) obj2;
                break;
            default:
                fe6 fe6Var = (fe6) ((ck) obj);
                fe6Var.getClass();
                fe6Var.w = ((xd6) obj2).a;
                break;
        }
    }

    @Override // defpackage.qj8
    public Map k() {
        return (HashMap) this.b;
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        ((com.newleaf.app.android.victor.profile.message.common.a) ((BaseMessageFragment) this.b).l()).m(false);
    }

    @Override // io.bidmachine.BidTokenCallback
    public void onCollected(String str) {
        SignalCallbacks signalCallbacks = (SignalCallbacks) this.b;
        hk0 hk0Var = BidMachineMediationAdapter.Companion;
        str.getClass();
        signalCallbacks.onSuccess(str);
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
    public void onConsentInfoUpdateFailure(FormError formError) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 8:
                j jVar = (j) obj;
                try {
                    zy5.a.e("Admob GDPR", "requestConsentError=" + formError);
                    jVar.k(formError);
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            default:
                ((rz7) obj).invoke(Boolean.FALSE);
                zy5.a.f("Admob GDPR", (formError != null ? Integer.valueOf(formError.getErrorCode()) : null) + ": " + (formError != null ? formError.getMessage() : null));
                break;
        }
    }

    @Override // com.google.android.gms.ads.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AdMobBanner._init_$lambda$0((AdMobBanner) obj, adValue);
                break;
            case 1:
                AdMobNative._init_$lambda$0((AdMobNative) obj, adValue);
                break;
            default:
                AdMobSplashFullScreen._init_$lambda$0((AdMobSplashFullScreen) obj, adValue);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((b0) this.b).invoke(obj);
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
        AdMobReward.show$lambda$0((AdMobReward) this.b, rewardItem);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return (Task) ((vt1) this.b).call();
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 11:
                return AndroidWebViewContainer.applySafeAreaInsets$lambda$6((AndroidWebViewContainer) obj, view, ktbVar);
            default:
                BindEmailCodeActivity bindEmailCodeActivity = (BindEmailCodeActivity) obj;
                int i3 = BindEmailCodeActivity.G;
                view.getClass();
                itb itbVar = ktbVar.a;
                if (itbVar.p(8)) {
                    ((q6) bindEmailCodeActivity.C()).s.b.a();
                    ((q6) bindEmailCodeActivity.C()).s.b.x = false;
                } else {
                    CodeBoxView codeBoxView = ((q6) bindEmailCodeActivity.C()).s.b;
                    ValueAnimator valueAnimator = codeBoxView.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    codeBoxView.r = null;
                    codeBoxView.q = false;
                    ((q6) bindEmailCodeActivity.C()).s.b.x = true;
                }
                wy4 wy4VarF = itbVar.f(7);
                wy4VarF.getClass();
                z69.q(wy4VarF);
                view.setPadding(wy4VarF.a, 0, wy4VarF.c, wy4VarF.d);
                return ktbVar;
        }
    }

    public /* synthetic */ zc(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj2;
    }

    public /* synthetic */ zc(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
