package com.cms.ad.sdk.core;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.AppsflyerConfig;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.ConfigUpdateListener;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.InitCallback;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.UserInfo;
import com.cms.ad.sdk.auto.AutoTaskManager;
import com.cms.ad.sdk.cache.SubSlotCacheManager;
import com.cms.ad.sdk.lifecycle.AppLifecycleMonitor;
import com.cms.ad.sdk.net.NetManager;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.AdServiceConfigManager;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.strategy.AdStrategy;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.cms.ad.sdk.strategy.gam.GamDirectLoader;
import com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader;
import com.facebook.AccessToken;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.services.core.fid.Constants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.q;
import defpackage.ws1;
import defpackage.xh5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0010¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b$\u0010\"J\u0015\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010)J*\u0010+\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b-\u0010.J&\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b1\u00102J*\u00103\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b3\u0010,J\u001f\u00104\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010)J\u0018\u00106\u001a\u0002052\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b6\u00107R\u0014\u00108\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020A8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010K\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\b&\u0010M\"\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001b\u0010W\u001a\u00020S8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010C\u001a\u0004\bU\u0010VR$\u0010X\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001b\u0010b\u001a\u00020^8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010C\u001a\u0004\b`\u0010aR$\u0010d\u001a\u0004\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010k\u001a\u0004\u0018\u00010j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0016\u0010q\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0017\u0010t\u001a\u00020s8\u0006¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR(\u0010}\u001a\u0004\u0018\u00010P2\b\u0010x\u001a\u0004\u0018\u00010P8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\by\u0010z\"\u0004\b{\u0010|¨\u0006~"}, d2 = {"Lcom/cms/ad/sdk/core/AdSdkCore;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "config", "Lcom/cms/ad/sdk/api/InitCallback;", "callback", "", "initSdk", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;Lcom/cms/ad/sdk/api/InitCallback;)V", "loadAd", "(Landroid/content/Context;)V", "showDebug", "", "subSlotId", "Lcom/cms/ad/sdk/api/CmsAd;", Constants.GET_INSTANCE, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "code", "any", NotificationCompat.CATEGORY_CALL, "(ILjava/lang/Object;)Ljava/lang/Object;", "Lcom/cms/ad/sdk/api/UserInfo;", "userInfo", "updateUserInfo", "(Lcom/cms/ad/sdk/api/UserInfo;)V", "getUserInfo", "()Lcom/cms/ad/sdk/api/UserInfo;", "appDeviceId", "updateDeviceInfo", "(Ljava/lang/String;)V", Keys.WebAuth.QUERY_LANGUAGE, "updateLanguage", "subDpId", "getStrategy", "(Ljava/lang/String;)Ljava/lang/String;", "ensureLifecycleAndColdStart", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;)V", "initAppsflyer", "initAdStrategy", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;Lcom/cms/ad/sdk/api/InitCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initS2sOnly", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/InitCallback;)V", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "Lorg/json/JSONObject;", "initializeGamChannel", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initGamOnly", "initPoint", "", "needUseThirdSdk", "(Lcom/cms/ad/sdk/api/CmsSdkConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "Lcom/cms/ad/sdk/api/Const$InitType;", "initState", "Lcom/cms/ad/sdk/api/Const$InitType;", "getInitState", "()Lcom/cms/ad/sdk/api/Const$InitType;", "setInitState", "(Lcom/cms/ad/sdk/api/Const$InitType;)V", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfigManager;", "adServiceConfigManager$delegate", "Lkotlin/Lazy;", "getAdServiceConfigManager", "()Lcom/cms/ad/sdk/serviceconfig/AdServiceConfigManager;", "adServiceConfigManager", "Lxh5;", "initJob", "Lxh5;", "Lcom/cms/ad/sdk/strategy/AdStrategy;", "strategy", "Lcom/cms/ad/sdk/strategy/AdStrategy;", "()Lcom/cms/ad/sdk/strategy/AdStrategy;", "setStrategy", "(Lcom/cms/ad/sdk/strategy/AdStrategy;)V", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "_adServiceConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "Lcom/cms/ad/sdk/core/AdRequestManager;", "adRequestManager$delegate", "getAdRequestManager", "()Lcom/cms/ad/sdk/core/AdRequestManager;", "adRequestManager", "cmsSdkConfig", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "getCmsSdkConfig", "()Lcom/cms/ad/sdk/api/CmsSdkConfig;", "setCmsSdkConfig", "(Lcom/cms/ad/sdk/api/CmsSdkConfig;)V", "Lcom/cms/ad/sdk/core/NotifyWithTool;", "notifyWithTool$delegate", "getNotifyWithTool", "()Lcom/cms/ad/sdk/core/NotifyWithTool;", "notifyWithTool", "Lcom/cms/ad/sdk/api/ConfigUpdateListener;", "configUpdateListener", "Lcom/cms/ad/sdk/api/ConfigUpdateListener;", "getConfigUpdateListener", "()Lcom/cms/ad/sdk/api/ConfigUpdateListener;", "setConfigUpdateListener", "(Lcom/cms/ad/sdk/api/ConfigUpdateListener;)V", "Lcom/cms/ad/sdk/core/AdLoadInfo;", "adLoadInfo", "Lcom/cms/ad/sdk/core/AdLoadInfo;", "getAdLoadInfo", "()Lcom/cms/ad/sdk/core/AdLoadInfo;", "setAdLoadInfo", "(Lcom/cms/ad/sdk/core/AdLoadInfo;)V", "coldStartReported", "Z", "Lcom/cms/ad/sdk/core/AdInitLifecycle;", "adInitLifecycle", "Lcom/cms/ad/sdk/core/AdInitLifecycle;", "getAdInitLifecycle", "()Lcom/cms/ad/sdk/core/AdInitLifecycle;", "value", "getAdServiceConfig", "()Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "setAdServiceConfig", "(Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;)V", "adServiceConfig", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdSdkCore {

    @Nullable
    private static volatile AdServiceConfig _adServiceConfig;

    @Nullable
    private static AdLoadInfo adLoadInfo;

    @Nullable
    private static CmsSdkConfig cmsSdkConfig;
    private static volatile boolean coldStartReported;

    @Nullable
    private static ConfigUpdateListener configUpdateListener;

    @Nullable
    private static xh5 initJob;

    @Nullable
    private static AdStrategy strategy;

    @NotNull
    public static final AdSdkCore INSTANCE = new AdSdkCore();

    @NotNull
    private static final String TAG = "AdSdkCore";

    @NotNull
    private static Const.InitType initState = Const.InitType.IDLE;

    /* JADX INFO: renamed from: adServiceConfigManager$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy adServiceConfigManager = a.b(new q(11));

    /* JADX INFO: renamed from: adRequestManager$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy adRequestManager = a.b(new q(12));

    /* JADX INFO: renamed from: notifyWithTool$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy notifyWithTool = a.b(new q(13));

    @NotNull
    private static final AdInitLifecycle adInitLifecycle = new AdSdkCore$adInitLifecycle$1();

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdSdkCore$initAdStrategy$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdSdkCore", f = "AdSdkCore.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {339, 369, 400}, m = "initAdStrategy", n = {"context", "config", "callback", "context", "config", "callback", "configError", "currentAdServiceConfig", "hasGamUnit", "hasMainAggregationUnit", "context", "config", "callback", "configError", "currentAdServiceConfig", "appContext", "hasGamUnit", "hasMainAggregationUnit"}, nl = {341, 370, TTAdConstant.MATE_IS_NULL_CODE}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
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
            return AdSdkCore.this.initAdStrategy(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdSdkCore$initAdStrategy$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdSdkCore$initAdStrategy$4", f = "AdSdkCore.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, nl = {376}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ CmsSdkConfig $config;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Context context, CmsSdkConfig cmsSdkConfig, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$config = cmsSdkConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$context, this.$config, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                AdSdkCore adSdkCore = AdSdkCore.INSTANCE;
                Context context = this.$context;
                CmsSdkConfig cmsSdkConfig = this.$config;
                this.label = 1;
                if (adSdkCore.initializeGamChannel(context, cmsSdkConfig, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdSdkCore$initGamOnly$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdSdkCore", f = "AdSdkCore.kt", i = {0, 0, 0}, l = {458}, m = "initGamOnly", n = {"context", "config", "callback"}, nl = {459}, s = {"L$0", "L$1", "L$2"}, v = 2)
    public static final class C05451 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05451(Continuation<? super C05451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdSdkCore.this.initGamOnly(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdSdkCore$initSdk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdSdkCore$initSdk$1", f = "AdSdkCore.kt", i = {1}, l = {294, 308}, m = "invokeSuspend", n = {MimeTypes.BASE_TYPE_APPLICATION}, nl = {295, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE}, s = {"L$0"}, v = 2)
    public static final class C05461 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ InitCallback $callback;
        final /* synthetic */ CmsSdkConfig $config;
        final /* synthetic */ Context $context;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05461(CmsSdkConfig cmsSdkConfig, Context context, InitCallback initCallback, Continuation<? super C05461> continuation) {
            super(2, continuation);
            this.$config = cmsSdkConfig;
            this.$context = context;
            this.$callback = initCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05461(this.$config, this.$context, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05461) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x0127, code lost:
        
            if (r13.initAdStrategy(r2, r4, r5, r12) == r0) goto L53;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 403
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.core.AdSdkCore.C05461.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdSdkCore$initializeGamChannel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdSdkCore", f = "AdSdkCore.kt", i = {0, 0, 0}, l = {440}, m = "initializeGamChannel", n = {"context", "config", "startTime"}, nl = {441}, s = {"L$0", "L$1", "J$0"}, v = 2)
    public static final class C05471 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05471(Continuation<? super C05471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdSdkCore.this.initializeGamChannel(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdSdkCore$needUseThirdSdk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdSdkCore", f = "AdSdkCore.kt", i = {0}, l = {561}, m = "needUseThirdSdk", n = {"config"}, nl = {TTAdConstant.STYLE_SIZE_RADIO_9_16}, s = {"L$0"}, v = 2)
    public static final class C05481 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05481(Continuation<? super C05481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdSdkCore.this.needUseThirdSdk(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdSdkCore$updateUserInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdSdkCore$updateUserInfo$1", f = "AdSdkCore.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, nl = {519}, s = {}, v = 2)
    public static final class C05491 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05491(Continuation<? super C05491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05491(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05491) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                NetManager netManager = NetManager.INSTANCE;
                this.label = 1;
                if (netManager.getConfigWithOutRetry(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    private AdSdkCore() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdRequestManager adRequestManager_delegate$lambda$0() {
        return new AdRequestManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdServiceConfigManager adServiceConfigManager_delegate$lambda$0() {
        return new AdServiceConfigManager();
    }

    public static /* synthetic */ Object call$default(AdSdkCore adSdkCore, int i2, Object obj, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            obj = null;
        }
        return adSdkCore.call(i2, obj);
    }

    private final void ensureLifecycleAndColdStart(Context context, CmsSdkConfig config) {
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application == null) {
            return;
        }
        AppLifecycleMonitor.INSTANCE.getInstance().init(application, config.getMainActivitySimpleName());
        if (coldStartReported) {
            return;
        }
        synchronized (this) {
            if (coldStartReported) {
                return;
            }
            coldStartReported = true;
            adInitLifecycle.appStart(Const.StartSdkType.COLD);
            Unit unit = Unit.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x027b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0281  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:124:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:126:0x02de  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0172, code lost:
    
        if (initGamOnly(r11, r10, r4, r2) == r3) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object initAdStrategy(android.content.Context r25, com.cms.ad.sdk.api.CmsSdkConfig r26, com.cms.ad.sdk.api.InitCallback r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 788
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.core.AdSdkCore.initAdStrategy(android.content.Context, com.cms.ad.sdk.api.CmsSdkConfig, com.cms.ad.sdk.api.InitCallback, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAdStrategy$lambda$1(long j, AdError adError) {
        adInitLifecycle.endInitChannel(Const.META_S2S, j, System.currentTimeMillis(), adError == null, adError);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initAppsflyer(Context context, CmsSdkConfig config) {
        String devKey;
        AppsflyerConfig appsflyerConfig = config.getAppsflyerConfig();
        if (appsflyerConfig == null || (devKey = appsflyerConfig.getDevKey()) == null || devKey.length() <= 0) {
            return;
        }
        AppsFlyerLib.getInstance().init(devKey, null, context);
        AppsFlyerLib.getInstance().start(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object initGamOnly(Context context, CmsSdkConfig cmsSdkConfig2, InitCallback initCallback, Continuation<? super Unit> continuation) throws JSONException {
        C05451 c05451;
        if (continuation instanceof C05451) {
            c05451 = (C05451) continuation;
            int i2 = c05451.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05451.label = i2 - Integer.MIN_VALUE;
            } else {
                c05451 = new C05451(continuation);
            }
        } else {
            c05451 = new C05451(continuation);
        }
        Object objInitializeGamChannel = c05451.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05451.label;
        if (i3 == 0) {
            b.b(objInitializeGamChannel);
            c05451.L$0 = context;
            c05451.L$1 = SpillingKt.nullOutSpilledVariable(cmsSdkConfig2);
            c05451.L$2 = initCallback;
            c05451.label = 1;
            objInitializeGamChannel = initializeGamChannel(context, cmsSdkConfig2, c05451);
            if (objInitializeGamChannel == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            initCallback = (InitCallback) c05451.L$2;
            context = (Context) c05451.L$0;
            b.b(objInitializeGamChannel);
        }
        CoroutineResult coroutineResult = (CoroutineResult) objInitializeGamChannel;
        if (coroutineResult instanceof CoroutineResult.Success) {
            initState = Const.InitType.SUCCESS;
            if (initCallback != null) {
                initCallback.success();
            }
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            loadAd(applicationContext);
            AutoTaskManager.Companion companion = AutoTaskManager.INSTANCE;
            AutoTaskManager.Companion.startAutoRequestConfig$default(companion, false, 1, null);
            AutoTaskManager.Companion.startAutoCheckCache$default(companion, false, 1, null);
            companion.startAutoUploadPoint();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppsFlyerProperties.CHANNEL, Const.ADMOB_GAM);
            jSONObject.put("gam_only", true);
            adInitLifecycle.endInitAdSdk(System.currentTimeMillis(), true, null, jSONObject);
        } else {
            if (!(coroutineResult instanceof CoroutineResult.Failure)) {
                l2c.g();
                return null;
            }
            initState = Const.InitType.FAIL;
            if (initCallback != null) {
                initCallback.fail(((CoroutineResult.Failure) coroutineResult).getAdError());
            }
            AdInitLifecycle.endInitAdSdk$default(adInitLifecycle, System.currentTimeMillis(), false, ((CoroutineResult.Failure) coroutineResult).getAdError(), null, 8, null);
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initPoint(Context context, CmsSdkConfig config) {
        ReportManager.INSTANCE.getInstance().initPointManager(context, ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdSdkCore$initPoint$dbInitJob$1(context, null), 3), config);
    }

    private final void initS2sOnly(Context context, InitCallback callback) throws JSONException {
        initState = Const.InitType.SUCCESS;
        if (callback != null) {
            callback.success();
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        loadAd(applicationContext);
        AutoTaskManager.Companion companion = AutoTaskManager.INSTANCE;
        AutoTaskManager.Companion.startAutoRequestConfig$default(companion, false, 1, null);
        AutoTaskManager.Companion.startAutoCheckCache$default(companion, false, 1, null);
        companion.startAutoUploadPoint();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppsFlyerProperties.CHANNEL, Const.META_S2S);
        jSONObject.put("s2s_only", true);
        adInitLifecycle.endInitAdSdk(System.currentTimeMillis(), true, null, jSONObject);
    }

    public static /* synthetic */ void initSdk$default(AdSdkCore adSdkCore, Context context, CmsSdkConfig cmsSdkConfig2, InitCallback initCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            initCallback = null;
        }
        adSdkCore.initSdk(context, cmsSdkConfig2, initCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object initializeGamChannel(Context context, CmsSdkConfig cmsSdkConfig2, Continuation<? super CoroutineResult<? extends JSONObject>> continuation) {
        C05471 c05471;
        long j;
        if (continuation instanceof C05471) {
            c05471 = (C05471) continuation;
            int i2 = c05471.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05471.label = i2 - Integer.MIN_VALUE;
            } else {
                c05471 = new C05471(continuation);
            }
        } else {
            c05471 = new C05471(continuation);
        }
        Object objInitialize = c05471.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05471.label;
        if (i3 == 0) {
            b.b(objInitialize);
            long jCurrentTimeMillis = System.currentTimeMillis();
            adInitLifecycle.startInitChannel(Const.ADMOB_GAM, jCurrentTimeMillis);
            GamDirectLoader gamDirectLoader = GamDirectLoader.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            AdServiceConfig adServiceConfig = getAdServiceConfig();
            c05471.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c05471.L$1 = SpillingKt.nullOutSpilledVariable(cmsSdkConfig2);
            c05471.J$0 = jCurrentTimeMillis;
            c05471.label = 1;
            objInitialize = gamDirectLoader.initialize(applicationContext, cmsSdkConfig2, adServiceConfig, c05471);
            if (objInitialize == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = c05471.J$0;
            b.b(objInitialize);
            j = j2;
        }
        CoroutineResult coroutineResult = (CoroutineResult) objInitialize;
        CoroutineResult.Failure failure = coroutineResult instanceof CoroutineResult.Failure ? (CoroutineResult.Failure) coroutineResult : null;
        adInitLifecycle.endInitChannel(Const.ADMOB_GAM, j, System.currentTimeMillis(), coroutineResult.isSuccess(), failure != null ? failure.getAdError() : null);
        return coroutineResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object needUseThirdSdk(CmsSdkConfig cmsSdkConfig2, Continuation<? super Boolean> continuation) {
        C05481 c05481;
        if (continuation instanceof C05481) {
            c05481 = (C05481) continuation;
            int i2 = c05481.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05481.label = i2 - Integer.MIN_VALUE;
            } else {
                c05481 = new C05481(continuation);
            }
        } else {
            c05481 = new C05481(continuation);
        }
        Object configWithOutRetry = c05481.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05481.label;
        if (i3 == 0) {
            b.b(configWithOutRetry);
            cmsSdkConfig = cmsSdkConfig2;
            NetManager netManager = NetManager.INSTANCE;
            c05481.L$0 = SpillingKt.nullOutSpilledVariable(cmsSdkConfig2);
            c05481.label = 1;
            configWithOutRetry = netManager.getConfigWithOutRetry(c05481);
            if (configWithOutRetry == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(configWithOutRetry);
        }
        CoroutineResult coroutineResult = (CoroutineResult) configWithOutRetry;
        return coroutineResult.isSuccess() ? Boxing.boxBoolean(((AdServiceConfig) coroutineResult.getGetData()).needUseThirdSdk()) : Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotifyWithTool notifyWithTool_delegate$lambda$0() {
        return new NotifyWithTool();
    }

    @Nullable
    public final Object call(int code, @Nullable Object any) {
        return getNotifyWithTool().call(code, any);
    }

    @NotNull
    public final AdInitLifecycle getAdInitLifecycle() {
        return adInitLifecycle;
    }

    @Nullable
    public final AdLoadInfo getAdLoadInfo() {
        return adLoadInfo;
    }

    @NotNull
    public final AdRequestManager getAdRequestManager() {
        return (AdRequestManager) adRequestManager.getValue();
    }

    @Nullable
    public final AdServiceConfig getAdServiceConfig() {
        return _adServiceConfig;
    }

    @NotNull
    public final AdServiceConfigManager getAdServiceConfigManager() {
        return (AdServiceConfigManager) adServiceConfigManager.getValue();
    }

    @Nullable
    public final CmsSdkConfig getCmsSdkConfig() {
        return cmsSdkConfig;
    }

    @Nullable
    public final ConfigUpdateListener getConfigUpdateListener() {
        return configUpdateListener;
    }

    @NotNull
    public final Const.InitType getInitState() {
        return initState;
    }

    @Nullable
    public final Object getInstance(@NotNull String str, @NotNull Continuation<? super CmsAd> continuation) {
        Logger.Companion companion = Logger.INSTANCE;
        String str2 = TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str2);
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("getInstance subSlotId = " + str);
            Log.i(strH, sb.toString());
        }
        if (initState == Const.InitType.SUCCESS) {
            return SubSlotCacheManager.INSTANCE.getAd(str, continuation);
        }
        return null;
    }

    @NotNull
    public final NotifyWithTool getNotifyWithTool() {
        return (NotifyWithTool) notifyWithTool.getValue();
    }

    @NotNull
    public final String getStrategy(@NotNull String subDpId) {
        ArrayList arrayList;
        List<SubSlot> subSlots;
        subDpId.getClass();
        AdServiceConfig adServiceConfig = getAdServiceConfig();
        if (adServiceConfig == null || (subSlots = adServiceConfig.getSubSlots()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : subSlots) {
                if (Intrinsics.b(((SubSlot) obj).getSubSlotId(), subDpId)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null) {
            return "";
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            for (UnitConfig unitConfig : ((SubSlot) obj2).getAdUnitList()) {
                if (unitConfig.getStrategy().length() != 0) {
                    return unitConfig.getStrategy();
                }
            }
        }
        return "";
    }

    @Nullable
    public final UserInfo getUserInfo() {
        CmsSdkConfig cmsSdkConfig2 = cmsSdkConfig;
        if (cmsSdkConfig2 != null) {
            return cmsSdkConfig2.getUserInfo();
        }
        return null;
    }

    public final void initSdk(@NotNull Context context, @NotNull CmsSdkConfig config, @Nullable InitCallback callback) {
        context.getClass();
        config.getClass();
        ensureLifecycleAndColdStart(context, config);
        if (config.getDebugLog() != null) {
            Boolean debugLog = config.getDebugLog();
            AdSdkCoreKt.setDebugLog(debugLog != null ? debugLog.booleanValue() : false);
        }
        initJob = ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05461(config, context, callback, null), 3);
    }

    public final void loadAd(@NotNull Context context) {
        context.getClass();
        getAdRequestManager().loadAd(context);
    }

    public final void setAdLoadInfo(@Nullable AdLoadInfo adLoadInfo2) {
        adLoadInfo = adLoadInfo2;
    }

    public final void setAdServiceConfig(@Nullable AdServiceConfig adServiceConfig) {
        _adServiceConfig = adServiceConfig;
        if (adServiceConfig != null) {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdSdkCore$adServiceConfig$1$1(adServiceConfig, null), 3);
        }
    }

    public final void setCmsSdkConfig(@Nullable CmsSdkConfig cmsSdkConfig2) {
        cmsSdkConfig = cmsSdkConfig2;
    }

    public final void setConfigUpdateListener(@Nullable ConfigUpdateListener configUpdateListener2) {
        configUpdateListener = configUpdateListener2;
    }

    public final void setInitState(@NotNull Const.InitType initType) {
        initType.getClass();
        initState = initType;
    }

    public final void setStrategy(@Nullable AdStrategy adStrategy) {
        strategy = adStrategy;
    }

    public final void showDebug(@NotNull Context context) {
        context.getClass();
        AdStrategy adStrategy = strategy;
        if (adStrategy != null) {
            adStrategy.showDebug(context);
        }
    }

    public final void updateDeviceInfo(@NotNull String appDeviceId) throws JSONException {
        appDeviceId.getClass();
        CmsSdkConfig cmsSdkConfig2 = cmsSdkConfig;
        if (Intrinsics.b(appDeviceId, cmsSdkConfig2 != null ? cmsSdkConfig2.getAppDeviceId() : null)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("app_device_id", appDeviceId);
        AdInitLifecycle adInitLifecycle2 = adInitLifecycle;
        adInitLifecycle2.updateDeviceStart(jSONObject);
        CmsSdkConfig cmsSdkConfig3 = cmsSdkConfig;
        if (cmsSdkConfig3 != null) {
            cmsSdkConfig3.setAppDeviceId(appDeviceId);
        }
        adInitLifecycle2.updateDeviceEnd(jSONObject);
    }

    public final void updateLanguage(@NotNull String lang) {
        CmsSdkConfig cmsSdkConfig2;
        lang.getClass();
        String string = StringsKt.x0(lang).toString();
        if (string.length() == 0 || (cmsSdkConfig2 = cmsSdkConfig) == null) {
            return;
        }
        cmsSdkConfig2.setLang(string);
    }

    public final void updateUserInfo(@NotNull UserInfo userInfo) throws JSONException {
        userInfo.getClass();
        CmsSdkConfig cmsSdkConfig2 = cmsSdkConfig;
        if (userInfo.equals(cmsSdkConfig2 != null ? cmsSdkConfig2.getUserInfo() : null)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AccessToken.USER_ID_KEY, userInfo.getUserId());
        jSONObject.put("user_type", userInfo.getUserType().getValue());
        AdInitLifecycle adInitLifecycle2 = adInitLifecycle;
        adInitLifecycle2.updateUserStart(jSONObject);
        CmsSdkConfig cmsSdkConfig3 = cmsSdkConfig;
        if (cmsSdkConfig3 != null) {
            cmsSdkConfig3.setUserInfo(userInfo);
        }
        MetaS2sLoader.INSTANCE.invalidateBidderToken();
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05491(null), 3);
        adInitLifecycle2.updateUserEnd(jSONObject);
    }

    @Nullable
    public final AdStrategy getStrategy() {
        return strategy;
    }
}
