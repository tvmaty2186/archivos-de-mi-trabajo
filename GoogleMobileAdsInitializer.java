package com.cms.ad.sdk.strategy.admob;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.cms.ad.sdk.strategy.admob.GoogleMobileAdsInitializer;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.aj1;
import defpackage.j2b;
import defpackage.la4;
import defpackage.lh1;
import defpackage.m55;
import defpackage.oc;
import defpackage.rv;
import defpackage.s20;
import defpackage.vb;
import defpackage.yz0;
import defpackage.zi1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/GoogleMobileAdsInitializer;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "config", "", "timeoutSeconds", "Lzi1;", "Lcom/cms/ad/sdk/strategy/admob/GoogleMobileAdsInitializer$InitSnapshot;", "deferred", "", "startInitialization", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;ILzi1;)V", "Lcom/cms/ad/sdk/api/Const$ChannelType;", "channelType", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "Lorg/json/JSONObject;", "initialize", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;ILcom/cms/ad/sdk/api/Const$ChannelType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "initDeferred", "Lzi1;", "InitSnapshot", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GoogleMobileAdsInitializer {

    @NotNull
    private static final String TAG = "GoogleMobileAdsInit";

    @Nullable
    private static zi1 initDeferred;

    @NotNull
    public static final GoogleMobileAdsInitializer INSTANCE = new GoogleMobileAdsInitializer();

    @NotNull
    private static final Mutex mutex = rv.a();

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.admob.GoogleMobileAdsInitializer$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.admob.GoogleMobileAdsInitializer", f = "GoogleMobileAdsInitializer.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {163, 41}, m = "initialize", n = {"context", "config", "channelType", "$this$withLock_u24default$iv", "timeoutSeconds", "$i$f$withLock", "context", "config", "channelType", "deferred", "timeoutSeconds"}, nl = {164, -1}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleMobileAdsInitializer.this.initialize(null, null, 0, null, this);
        }
    }

    private GoogleMobileAdsInitializer() {
    }

    private final void startInitialization(Context context, CmsSdkConfig config, int timeoutSeconds, zi1 deferred) {
        try {
            List<String> testDeviceIds = config.getTestDeviceIds();
            ArrayList arrayList = new ArrayList();
            for (Object obj : testDeviceIds) {
                if (!StringsKt.V((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List listQ0 = CollectionsKt.q0(CollectionsKt.s0(arrayList));
            if (!listQ0.isEmpty()) {
                startInitialization$runOnMain(new la4(listQ0, 0));
            }
            if (config.getUseUmpForInit()) {
                UmpManager.checkUmp$default(UmpManager.INSTANCE.getInstance(context), null, true, false, new lh1(deferred, timeoutSeconds, context, 1), 5, null);
            } else {
                startInitialization$initializeMobileAds(timeoutSeconds, context, deferred);
            }
        } catch (Exception e) {
            aj1 aj1Var = (aj1) deferred;
            aj1Var.e0(new InitSnapshot(0, null, null, e, 7, null));
        }
    }

    private static final void startInitialization$initializeMobileAds(int i2, Context context, zi1 zi1Var) {
        startInitialization$runOnMain(new vb(i2, context, zi1Var, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startInitialization$initializeMobileAds$lambda$1(final int i2, Context context, final zi1 zi1Var) {
        if (i2 > 0) {
            try {
                new Handler(Looper.getMainLooper()).postDelayed(new s20(zi1Var, i2, 10), ((long) i2) * 1000);
            } catch (Exception e) {
                Logger.Companion companion = Logger.INSTANCE;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb = new StringBuilder(" thread: ");
                    StringBuilder sbK = yz0.k(' ', "MobileAds.initialize failed: ", sb);
                    sbK.append(e.getMessage());
                    sb.append(sbK.toString());
                    Log.i("CmsAdSdk_GoogleMobileAdsInit", sb.toString());
                }
                aj1 aj1Var = (aj1) zi1Var;
                aj1Var.e0(new InitSnapshot(0, null, null, e, 7, null));
            }
        }
        MobileAds.initialize(context, new OnInitializationCompleteListener() { // from class: ka4
            @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
            public final void onInitializationComplete(InitializationStatus initializationStatus) {
                GoogleMobileAdsInitializer.startInitialization$initializeMobileAds$lambda$1$1(zi1Var, i2, initializationStatus);
            }
        });
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startInitialization$initializeMobileAds$lambda$1$0(zi1 zi1Var, int i2) {
        aj1 aj1Var = (aj1) zi1Var;
        aj1Var.e0(new InitSnapshot(i2, null, null, null, 14, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startInitialization$initializeMobileAds$lambda$1$1(zi1 zi1Var, int i2, InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        aj1 aj1Var = (aj1) zi1Var;
        aj1Var.e0(new InitSnapshot(i2, initializationStatus.getAdapterStatusMap(), null, null, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startInitialization$lambda$3(List list) {
        MobileAds.setRequestConfiguration(new RequestConfiguration.Builder().setTestDeviceIds(list).build());
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startInitialization$lambda$4(zi1 zi1Var, int i2, Context context, CoroutineResult coroutineResult) {
        AdError adErrorCreate;
        coroutineResult.getClass();
        if (coroutineResult.isSuccess()) {
            startInitialization$initializeMobileAds(i2, context, zi1Var);
        } else {
            CoroutineResult.Failure failure = coroutineResult instanceof CoroutineResult.Failure ? (CoroutineResult.Failure) coroutineResult : null;
            if (failure == null || (adErrorCreate = failure.getAdError()) == null) {
                adErrorCreate = AdError.INSTANCE.create(Const.ErrorType.INIT_PRIVACY);
            }
            ((aj1) zi1Var).e0(new InitSnapshot(0, null, adErrorCreate, null, 11, null));
        }
        return Unit.a;
    }

    private static final void startInitialization$runOnMain(Function0<Unit> function0) {
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new oc(14, function0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object initialize(@NotNull Context context, @NotNull CmsSdkConfig cmsSdkConfig, int i2, @NotNull Const.ChannelType channelType, @NotNull Continuation<? super CoroutineResult<? extends JSONObject>> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex2;
        Const.ChannelType channelType2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objM = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        try {
            if (i4 == 0) {
                b.b(objM);
                mutex2 = mutex;
                anonymousClass1.L$0 = context;
                anonymousClass1.L$1 = cmsSdkConfig;
                anonymousClass1.L$2 = channelType;
                anonymousClass1.L$3 = mutex2;
                anonymousClass1.I$0 = i2;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                if (mutex2.a(anonymousClass1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i4 == 1) {
                i2 = anonymousClass1.I$0;
                Mutex mutex3 = (Mutex) anonymousClass1.L$3;
                channelType = (Const.ChannelType) anonymousClass1.L$2;
                cmsSdkConfig = (CmsSdkConfig) anonymousClass1.L$1;
                Context context2 = (Context) anonymousClass1.L$0;
                b.b(objM);
                mutex2 = mutex3;
                context = context2;
            } else {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                channelType2 = (Const.ChannelType) anonymousClass1.L$2;
                b.b(objM);
            }
            return ((InitSnapshot) objM).toCoroutineResult(channelType2);
            zi1 aj1Var = initDeferred;
            if (aj1Var == null) {
                aj1Var = new aj1();
                initDeferred = aj1Var;
                GoogleMobileAdsInitializer googleMobileAdsInitializer = INSTANCE;
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                googleMobileAdsInitializer.startInitialization(applicationContext, cmsSdkConfig, i2, aj1Var);
            }
            mutex2.b(null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cmsSdkConfig);
            anonymousClass1.L$2 = channelType;
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(aj1Var);
            anonymousClass1.I$0 = i2;
            anonymousClass1.label = 2;
            objM = ((aj1) aj1Var).m(anonymousClass1);
            if (objM != coroutine_suspended) {
                channelType2 = channelType;
                return ((InitSnapshot) objM).toCoroutineResult(channelType2);
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            mutex2.b(null);
            throw th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/GoogleMobileAdsInitializer$InitSnapshot;", "", "timeoutSeconds", "", "adapterStatusMap", "", "", "Lcom/google/android/gms/ads/initialization/AdapterStatus;", "privacyError", "Lcom/cms/ad/sdk/api/AdError;", "initializationError", "", "<init>", "(ILjava/util/Map;Lcom/cms/ad/sdk/api/AdError;Ljava/lang/Throwable;)V", "getTimeoutSeconds", "()I", "getAdapterStatusMap", "()Ljava/util/Map;", "getPrivacyError", "()Lcom/cms/ad/sdk/api/AdError;", "getInitializationError", "()Ljava/lang/Throwable;", "toCoroutineResult", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "Lorg/json/JSONObject;", "channelType", "Lcom/cms/ad/sdk/api/Const$ChannelType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitSnapshot {

        @Nullable
        private final Map<String, AdapterStatus> adapterStatusMap;

        @Nullable
        private final Throwable initializationError;

        @Nullable
        private final AdError privacyError;
        private final int timeoutSeconds;

        public /* synthetic */ InitSnapshot(int i2, Map map, AdError adError, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? null : map, (i3 & 4) != 0 ? null : adError, (i3 & 8) != 0 ? null : th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InitSnapshot copy$default(InitSnapshot initSnapshot, int i2, Map map, AdError adError, Throwable th, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = initSnapshot.timeoutSeconds;
            }
            if ((i3 & 2) != 0) {
                map = initSnapshot.adapterStatusMap;
            }
            if ((i3 & 4) != 0) {
                adError = initSnapshot.privacyError;
            }
            if ((i3 & 8) != 0) {
                th = initSnapshot.initializationError;
            }
            return initSnapshot.copy(i2, map, adError, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        @Nullable
        public final Map<String, AdapterStatus> component2() {
            return this.adapterStatusMap;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final AdError getPrivacyError() {
            return this.privacyError;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getInitializationError() {
            return this.initializationError;
        }

        @NotNull
        public final InitSnapshot copy(int timeoutSeconds, @Nullable Map<String, ? extends AdapterStatus> adapterStatusMap, @Nullable AdError privacyError, @Nullable Throwable initializationError) {
            return new InitSnapshot(timeoutSeconds, adapterStatusMap, privacyError, initializationError);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitSnapshot)) {
                return false;
            }
            InitSnapshot initSnapshot = (InitSnapshot) other;
            return this.timeoutSeconds == initSnapshot.timeoutSeconds && Intrinsics.b(this.adapterStatusMap, initSnapshot.adapterStatusMap) && Intrinsics.b(this.privacyError, initSnapshot.privacyError) && Intrinsics.b(this.initializationError, initSnapshot.initializationError);
        }

        @Nullable
        public final Map<String, AdapterStatus> getAdapterStatusMap() {
            return this.adapterStatusMap;
        }

        @Nullable
        public final Throwable getInitializationError() {
            return this.initializationError;
        }

        @Nullable
        public final AdError getPrivacyError() {
            return this.privacyError;
        }

        public final int getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.timeoutSeconds) * 31;
            Map<String, AdapterStatus> map = this.adapterStatusMap;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            AdError adError = this.privacyError;
            int iHashCode3 = (iHashCode2 + (adError == null ? 0 : adError.hashCode())) * 31;
            Throwable th = this.initializationError;
            return iHashCode3 + (th != null ? th.hashCode() : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final CoroutineResult<JSONObject> toCoroutineResult(@NotNull Const.ChannelType channelType) throws JSONException {
            channelType.getClass();
            AdError adError = this.privacyError;
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i2 = 2;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (adError != null) {
                return new CoroutineResult.Failure(adError, objArr2 == true ? 1 : 0, i2, defaultConstructorMarker);
            }
            Throwable th = this.initializationError;
            if (th != null) {
                return new CoroutineResult.Failure(AdError.INSTANCE.create(channelType == Const.ChannelType.ADMOB_GAM ? Const.ErrorType.GAM_INIT : Const.ErrorType.ADMOB_INIT, th), objArr == true ? 1 : 0, i2, defaultConstructorMarker);
            }
            JSONArray jSONArray = new JSONArray();
            Map<String, AdapterStatus> map = this.adapterStatusMap;
            if (map != null) {
                for (Map.Entry<String, AdapterStatus> entry : map.entrySet()) {
                    String key = entry.getKey();
                    AdapterStatus value = entry.getValue();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("adapterClass", key);
                    jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, value.getDescription());
                    jSONObject.put("duration", value.getLatency() + "ms");
                    jSONArray.put(jSONObject);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("list", jSONArray);
            jSONObject2.put("version", MobileAds.getVersion());
            jSONObject2.put("cannel", channelType.getValue());
            jSONObject2.put("type", this.timeoutSeconds != 0 ? 1 : 0);
            return new CoroutineResult.Success(jSONObject2, false, 0, 6, null);
        }

        @NotNull
        public String toString() {
            return "InitSnapshot(timeoutSeconds=" + this.timeoutSeconds + ", adapterStatusMap=" + this.adapterStatusMap + ", privacyError=" + this.privacyError + ", initializationError=" + this.initializationError + ')';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InitSnapshot(int i2, @Nullable Map<String, ? extends AdapterStatus> map, @Nullable AdError adError, @Nullable Throwable th) {
            this.timeoutSeconds = i2;
            this.adapterStatusMap = map;
            this.privacyError = adError;
            this.initializationError = th;
        }

        public InitSnapshot() {
            this(0, null, null, null, 15, null);
        }
    }
}
