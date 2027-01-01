package io.bidmachine;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.az5;
import defpackage.b2c;
import defpackage.b7c;
import defpackage.be;
import defpackage.d5c;
import defpackage.eb0;
import defpackage.g5c;
import defpackage.iub;
import defpackage.jl5;
import defpackage.lb0;
import defpackage.lo0;
import defpackage.qf;
import defpackage.rya;
import defpackage.t6c;
import defpackage.tv;
import defpackage.vj0;
import defpackage.w7c;
import defpackage.wj0;
import defpackage.xj0;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.App;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.protobuf.sdk.Placement;
import io.bidmachine.protobuf.sdk.Regs;
import io.bidmachine.protobuf.sdk.SDK;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class BidMachine {
    public static final String NAME = "BidMachine";
    private static final String TAG = "BidMachine";
    public static final String VERSION = "3.8.0";

    @NonNull
    public static String getBidToken(@NonNull Context context, @NonNull AdPlacementConfig adPlacementConfig) {
        RequestTokenPayload requestTokenPayloadBuild;
        Context applicationContext = context.getApplicationContext();
        BidMachineTrackingObject bidMachineTrackingObject = u.a;
        AdsType adsType = adPlacementConfig.getAdFormat().getAdsType();
        try {
            AdFormat adFormat = adPlacementConfig.getAdFormat();
            AdsType adsType2 = adFormat.getAdsType();
            t tVarC = t.c();
            b7c b7cVarD = tVarC.d(applicationContext);
            io.bidmachine.internal.j jVar = b7cVarD.f322h;
            MaskedSignals.Builder builderNewBuilder = MaskedSignals.newBuilder();
            RequestTokenPayload.Builder builderNewBuilder2 = RequestTokenPayload.newBuilder();
            Placement.Builder placementBuilder = builderNewBuilder2.getPlacementBuilder();
            placementBuilder.setAdFormat(lb0.n(adFormat));
            placementBuilder.setAdType(adsType2.getName());
            String placementId = adPlacementConfig.getPlacementId();
            if (placementId != null) {
                placementBuilder.setPlacementId(StringValue.of(placementId));
            }
            CustomParams customParams = adPlacementConfig.getCustomParams();
            if (customParams != null) {
                Struct.Builder builderNewBuilder3 = Struct.newBuilder();
                customParams.fillStructBuilder(builderNewBuilder3);
                if (builderNewBuilder3.getFieldsCount() > 0) {
                    placementBuilder.setCustomData(builderNewBuilder3);
                }
            }
            App.Builder builderNewBuilder4 = App.newBuilder();
            tVarC.f3268h.build(applicationContext, builderNewBuilder4);
            builderNewBuilder2.setAppData(builderNewBuilder4);
            SDK.Builder sdkver = SDK.newBuilder().setSdk("BidMachine").setSdkver("3.8.0");
            AtomicBoolean atomicBoolean = t6c.a;
            sdkver.setOmidpn("Appodeal");
            sdkver.setOmidpv(BuildConfig.OMSDK_VERSION_NAME);
            builderNewBuilder2.setPlacementData(sdkver);
            tVarC.f3269i.build(applicationContext, builderNewBuilder2, builderNewBuilder, b7cVarD.f, jVar);
            tVarC.j.build(applicationContext, builderNewBuilder2, b7cVarD.a, adsType2);
            u.a(applicationContext, builderNewBuilder2, adPlacementConfig);
            Regs.Builder builderNewBuilder5 = Regs.newBuilder();
            tv.b(builderNewBuilder5, builderNewBuilder, b7cVarD);
            builderNewBuilder2.setRegsData(builderNewBuilder5);
            Struct.Builder builderNewBuilder6 = Struct.newBuilder();
            Struct privateStruct = ExtraParamsManager.get().getPrivateStruct(applicationContext);
            if (privateStruct != null) {
                builderNewBuilder6.putAllFields(privateStruct.getFieldsMap());
            }
            if (builderNewBuilder6.getFieldsCount() > 0) {
                builderNewBuilder2.setExt(builderNewBuilder6.build());
            }
            requestTokenPayloadBuild = builderNewBuilder2.build();
        } catch (Throwable th) {
            az5.i(th);
            requestTokenPayloadBuild = null;
        }
        String str = "";
        if (requestTokenPayloadBuild == null) {
            u.a.eventFinish(TrackEventType.GetBidToken, adsType, null, eb0.c("Failed to create RequestTokenPayload"));
        } else {
            try {
                String strEncodeToString = Base64.encodeToString(requestTokenPayloadBuild.toByteArray(), 2);
                u.a.eventFinish(TrackEventType.GetBidToken, adsType, null, null);
                str = strEncodeToString;
            } catch (Exception e) {
                u.a.eventFinish(TrackEventType.GetBidToken, adsType, null, eb0.e("Failed to encode RequestTokenPayload", e));
                u.c(requestTokenPayloadBuild.getTokenHashValue());
            }
        }
        az5.b("BidMachine", new qf(str, 3));
        return str;
    }

    @Nullable
    public static Object getExtrasParam(@NonNull Context context, @NonNull String str) {
        return ExtraParamsManager.get().getPublic(context, str);
    }

    public static void initialize(@NonNull Context context, @NonNull String str, @Nullable InitializationCallback initializationCallback) {
        az5.b("BidMachine", new qf(str, 2));
        t tVarC = t.c();
        b2c b2cVar = tVarC.o;
        t.h(context);
        if (tVarC.c.get()) {
            if (initializationCallback == null) {
                return;
            }
            rya.l(new iub(initializationCallback, 26));
            return;
        }
        if (context == null) {
            az5.d("Initialization fail: Context is not provided");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            az5.d("Initialization fail: Source id is not provided");
            return;
        }
        if (initializationCallback != null) {
            tVarC.a.add(initializationCallback);
        }
        int i2 = 0;
        if (tVarC.b.compareAndSet(false, true)) {
            Context applicationContext = context.getApplicationContext();
            tVarC.s = applicationContext;
            tVarC.t = str;
            b2cVar.getClass();
            applicationContext.getClass();
            b2cVar.a = applicationContext.getApplicationContext();
            b2cVar.b = BidMachineSharedPreferenceKt.INSTANCE.getLastBMIFVTtlSessionCount(applicationContext);
            SessionManager sessionManager = SessionManager.get();
            sessionManager.addObserver(b2cVar);
            sessionManager.attachContext(applicationContext);
            sessionManager.resume();
            int[] iArr = lo0.a;
            if (applicationContext.getApplicationContext() != null && !lo0.d && rya.j(applicationContext, "android.permission.BLUETOOTH")) {
                try {
                    BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                    if (defaultAdapter != null) {
                        defaultAdapter.getProfileProxy(applicationContext.getApplicationContext(), lo0.c, lo0.a[0]);
                        lo0.d = true;
                    }
                } catch (Exception unused) {
                }
            }
            UserAgentManager.initialize(context);
            g5c g5cVar = new g5c();
            g5cVar.a = applicationContext.getApplicationContext();
            io.bidmachine.rendering.a.b = g5cVar;
            tVarC.C = new x(applicationContext, str, tVarC.D);
            rya.k(new d5c(i2, tVarC, applicationContext));
        }
    }

    public static boolean isInitialized() {
        return t.c().c.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getBidToken$17(String str) {
        return jl5.h("getBidToken - ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBidToken$18(BidTokenCallback bidTokenCallback, Context context, AdPlacementConfig adPlacementConfig) {
        bidTokenCallback.onCollected(getBidToken(context, adPlacementConfig));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$initialize$0(String str) {
        return jl5.h("initialize - ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setConsentConfig$3(boolean z, String str) {
        return "setConsentConfig - " + z + ", " + str;
    }

    private static defpackage.n lambda$setConsentConfig$4(boolean z, String str, defpackage.n nVar) {
        Boolean boolValueOf = Boolean.valueOf(z);
        nVar.getClass();
        return defpackage.n.a(defpackage.n.a(nVar, null, null, boolValueOf, null, null, null, null, null, 251), str, null, null, null, null, null, null, null, 254);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setConsentStatus$5(boolean z) {
        return "setConsentStatus - " + z;
    }

    private static defpackage.n lambda$setConsentStatus$6(boolean z, defpackage.n nVar) {
        Boolean boolValueOf = Boolean.valueOf(z);
        nVar.getClass();
        return defpackage.n.a(nVar, null, null, boolValueOf, null, null, null, null, null, 251);
    }

    private static defpackage.n lambda$setCoppa$10(Boolean bool, defpackage.n nVar) {
        nVar.getClass();
        return defpackage.n.a(defpackage.n.a(nVar, null, null, null, bool, null, null, null, null, 247), null, null, null, null, null, null, null, bool, 127);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setCoppa$9(Boolean bool) {
        return "setCoppa - " + bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setEndpoint$1(String str) {
        return jl5.h("setEndpoint - ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$setGPP$13(String str, List list) {
        String string;
        String string2;
        List list2 = list;
        Handler handler = rya.a;
        if (list2 == null || list2.isEmpty()) {
            string = null;
        } else {
            try {
                StringBuilder sb = new StringBuilder(list.size());
                for (Object obj : list) {
                    if (obj != null && (string2 = obj.toString()) != null) {
                        if (sb.length() > 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(string2);
                    }
                }
                string = sb.toString();
            } catch (Throwable unused) {
                string = null;
            }
        }
        return jl5.i("setGPP - ", str, ", [", string, "]");
    }

    private static defpackage.n lambda$setGPP$14(String str, List list, defpackage.n nVar) {
        nVar.getClass();
        return defpackage.n.a(defpackage.n.a(nVar, null, null, null, null, null, str, null, null, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE), null, null, null, null, null, null, list, null, 191);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setNonPersonalized$15(Boolean bool) {
        return "setNonPersonalized - " + bool;
    }

    private static defpackage.n lambda$setNonPersonalized$16(Boolean bool, defpackage.n nVar) {
        nVar.getClass();
        return defpackage.n.a(nVar, null, null, null, null, null, null, null, bool, 127);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setSubjectToGDPR$7(Boolean bool) {
        return "setSubjectToGDPR - " + bool;
    }

    private static defpackage.n lambda$setSubjectToGDPR$8(Boolean bool, defpackage.n nVar) {
        nVar.getClass();
        return defpackage.n.a(nVar, null, bool, null, null, null, null, null, null, 253);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setTestMode$2(boolean z) {
        return "setTestMode - " + z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setUSPrivacyString$11(String str) {
        return jl5.h("setUSPrivacyString - ", str);
    }

    private static defpackage.n lambda$setUSPrivacyString$12(String str, defpackage.n nVar) {
        nVar.getClass();
        return defpackage.n.a(nVar, null, null, null, null, str, null, null, null, 239);
    }

    public static void registerAdRequestListener(@NonNull AdRequest.AdRequestListener<?> adRequestListener) {
        az5.c("BidMachine", "registerAdRequestListener");
        t tVarC = t.c();
        if (adRequestListener == null) {
            return;
        }
        tVarC.m.add(adRequestListener);
    }

    public static void registerNetworks(@NonNull NetworkConfig... networkConfigArr) {
        az5.c("BidMachine", "registerNetworks with NetworkConfig array");
        NetworkRegistry.registerNetworks(networkConfigArr);
    }

    @Deprecated
    public static void setConsentConfig(boolean z, @Nullable String str) {
        az5.b("BidMachine", new xj0(z, str));
        w7c w7cVar = t.c().f;
        w7cVar.getClass();
        defpackage.n nVarLambda$setConsentConfig$4 = lambda$setConsentConfig$4(z, str, w7cVar.b);
        nVarLambda$setConsentConfig$4.getClass();
        w7cVar.b = nVarLambda$setConsentConfig$4;
    }

    public static void setConsentStatus(boolean z) {
        az5.b("BidMachine", new wj0(z, 1));
        w7c w7cVar = t.c().f;
        w7cVar.getClass();
        defpackage.n nVarLambda$setConsentStatus$6 = lambda$setConsentStatus$6(z, w7cVar.b);
        nVarLambda$setConsentStatus$6.getClass();
        w7cVar.b = nVarLambda$setConsentStatus$6;
    }

    public static void setCoppa(@Nullable Boolean bool) {
        az5.b("BidMachine", new vj0(0, bool));
        w7c w7cVar = t.c().f;
        w7cVar.getClass();
        defpackage.n nVarLambda$setCoppa$10 = lambda$setCoppa$10(bool, w7cVar.b);
        nVarLambda$setCoppa$10.getClass();
        w7cVar.b = nVarLambda$setCoppa$10;
    }

    public static void setEndpoint(@NonNull String str) {
        az5.b("BidMachine", new qf(str, 4));
        UrlProvider.setEndpoint(str);
    }

    public static void setGPP(@Nullable String str, @Nullable List<Integer> list) {
        az5.b("BidMachine", new defpackage.j(11, str, list));
        w7c w7cVar = t.c().f;
        w7cVar.getClass();
        defpackage.n nVarLambda$setGPP$14 = lambda$setGPP$14(str, list, w7cVar.b);
        nVarLambda$setGPP$14.getClass();
        w7cVar.b = nVarLambda$setGPP$14;
    }

    public static void setLoggingEnabled(boolean z) {
        if (Debugger.isLoggingLock()) {
            az5.c("BidMachine", "setLoggingEnabled skipped");
            return;
        }
        if (z) {
            az5.g(true);
            az5.c("BidMachine", "setLoggingEnabled - true");
        } else {
            az5.c("BidMachine", "setLoggingEnabled - false");
            az5.g(false);
        }
        NetworkRegistry.setLoggingEnabled(z);
    }

    public static void setNonPersonalized(@Nullable Boolean bool) {
        az5.b("BidMachine", new vj0(2, bool));
        w7c w7cVar = t.c().f;
        w7cVar.getClass();
        defpackage.n nVarLambda$setNonPersonalized$16 = lambda$setNonPersonalized$16(bool, w7cVar.b);
        nVarLambda$setNonPersonalized$16.getClass();
        w7cVar.b = nVarLambda$setNonPersonalized$16;
    }

    public static void setPublisher(@Nullable Publisher publisher) {
        az5.c("BidMachine", "setPublisher");
        t.c().v = publisher;
    }

    public static void setSubjectToGDPR(@Nullable Boolean bool) {
        az5.b("BidMachine", new vj0(1, bool));
        w7c w7cVar = t.c().f;
        w7cVar.getClass();
        defpackage.n nVarLambda$setSubjectToGDPR$8 = lambda$setSubjectToGDPR$8(bool, w7cVar.b);
        nVarLambda$setSubjectToGDPR$8.getClass();
        w7cVar.b = nVarLambda$setSubjectToGDPR$8;
    }

    public static void setTargetingParams(@Nullable TargetingParams targetingParams) {
        az5.c("BidMachine", "setTargetingParams");
        t tVarC = t.c();
        if (targetingParams == null) {
            targetingParams = new TargetingParams();
        }
        tVarC.u = targetingParams;
    }

    public static void setTestMode(boolean z) {
        if (Debugger.isTestModeLock()) {
            az5.c("BidMachine", "setTestMode skipped");
        } else {
            az5.b("BidMachine", new wj0(z, 0));
            t.c().w = z;
        }
    }

    @Deprecated
    public static void setUSPrivacyString(@Nullable String str) {
        az5.b("BidMachine", new qf(str, 5));
        w7c w7cVar = t.c().f;
        w7cVar.getClass();
        defpackage.n nVarLambda$setUSPrivacyString$12 = lambda$setUSPrivacyString$12(str, w7cVar.b);
        nVarLambda$setUSPrivacyString$12.getClass();
        w7cVar.b = nVarLambda$setUSPrivacyString$12;
    }

    public static void unregisterAdRequestListener(@NonNull AdRequest.AdRequestListener<?> adRequestListener) {
        az5.c("BidMachine", "unregisterAdRequestListener");
        t tVarC = t.c();
        if (adRequestListener == null) {
            return;
        }
        tVarC.m.remove(adRequestListener);
    }

    public static void registerNetworks(@NonNull Context context, @NonNull String str) {
        az5.c("BidMachine", "registerNetworks with JSON string");
        NetworkRegistry.registerNetworks(context, str);
    }

    public static void registerNetworks(@NonNull Context context, @NonNull String str, @Nullable NetworkRegistryCallback networkRegistryCallback) {
        az5.c("BidMachine", "registerNetworks with JSON string");
        NetworkRegistry.registerNetworks(context, str, networkRegistryCallback);
    }

    public static void initialize(@NonNull Context context, @NonNull String str) {
        initialize(context, str, null);
    }

    @NonNull
    @Deprecated
    public static String getBidToken(@NonNull Context context, @NonNull AdsFormat adsFormat) {
        return getBidToken(context, new AdPlacementConfig.Builder(adsFormat.toAdFormat()).build());
    }

    @Deprecated
    public static void getBidToken(@NonNull Context context, @NonNull AdsFormat adsFormat, @NonNull BidTokenCallback bidTokenCallback) {
        getBidToken(context, new AdPlacementConfig.Builder(adsFormat.toAdFormat()).build(), bidTokenCallback);
    }

    public static void getBidToken(@NonNull Context context, @NonNull AdPlacementConfig adPlacementConfig, @NonNull BidTokenCallback bidTokenCallback) {
        BidTokenTaskManager.execute(new be(bidTokenCallback, 9, context.getApplicationContext(), adPlacementConfig));
    }
}
