package com.cms.ad.sdk.strategy.gam;

import android.content.Context;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.cms.ad.sdk.strategy.admob.AdMobStrategy;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import defpackage.aj1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.xh5;
import defpackage.zi1;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/cms/ad/sdk/strategy/gam/GamDirectLoader;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "config", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "serviceConfig", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "Lorg/json/JSONObject;", "initialize", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdUnitState;", "adUnitState", "load", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/cms/ad/sdk/strategy/admob/AdMobStrategy;", "strategy", "Lcom/cms/ad/sdk/strategy/admob/AdMobStrategy;", "Lzi1;", GatewayException.GATEWAY_RESPONSE_DEPTH_INITIALIZATION, "Lzi1;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GamDirectLoader {

    @NotNull
    public static final GamDirectLoader INSTANCE = new GamDirectLoader();

    @NotNull
    private static final AdMobStrategy strategy = new AdMobStrategy(Const.ChannelType.ADMOB_GAM);

    @NotNull
    private static final zi1 initialization = new aj1();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Const.AdType.values().length];
            try {
                iArr[Const.AdType.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Const.AdType.REWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Const.AdType.SPLASH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Const.AdType.SPLASH_FULL_SCREEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Const.AdType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Const.AdType.BANNER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.gam.GamDirectLoader$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.gam.GamDirectLoader", f = "GamDirectLoader.kt", i = {0, 0, 0, 1, 1, 1}, l = {28, 30}, m = "initialize", n = {"context", "config", "serviceConfig", "context", "config", "serviceConfig"}, nl = {30, -1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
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
            return GamDirectLoader.this.initialize(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.gam.GamDirectLoader$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.gam.GamDirectLoader", f = "GamDirectLoader.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6}, l = {39, 44, 45, 46, 47, 48, 49}, m = "load", n = {"context", "adLinkInfo", "adUnitState", "context", "adLinkInfo", "adUnitState", "initResult", "context", "adLinkInfo", "adUnitState", "initResult", "context", "adLinkInfo", "adUnitState", "initResult", "context", "adLinkInfo", "adUnitState", "initResult", "context", "adLinkInfo", "adUnitState", "initResult", "context", "adLinkInfo", "adUnitState", "initResult"}, nl = {40, 45, 46, 47, 48, 49, 50}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    public static final class C06011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C06011(Continuation<? super C06011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GamDirectLoader.this.load(null, null, null, this);
        }
    }

    private GamDirectLoader() {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object initialize(@NotNull Context context, @NotNull CmsSdkConfig cmsSdkConfig, @Nullable AdServiceConfig adServiceConfig, @NotNull Continuation<? super CoroutineResult<? extends JSONObject>> continuation) {
        AnonymousClass1 anonymousClass1;
        xh5 xh5Var;
        Context context2;
        Object objM;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(obj);
            xh5 xh5Var2 = initialization;
            if (((d) xh5Var2).g0()) {
                zi1 zi1Var = initialization;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cmsSdkConfig);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(adServiceConfig);
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 2;
                objM = ((aj1) zi1Var).m(anonymousClass1);
                if (objM != coroutine_suspended) {
                    return objM;
                }
            } else {
                AdMobStrategy adMobStrategy = strategy;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cmsSdkConfig);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(adServiceConfig);
                anonymousClass1.L$3 = xh5Var2;
                anonymousClass1.label = 1;
                Object objInit = adMobStrategy.init(context, cmsSdkConfig, adServiceConfig, anonymousClass1);
                if (objInit != coroutine_suspended) {
                    xh5Var = xh5Var2;
                    obj = objInit;
                    context2 = context;
                }
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            return obj;
        }
        xh5Var = (zi1) anonymousClass1.L$3;
        adServiceConfig = (AdServiceConfig) anonymousClass1.L$2;
        cmsSdkConfig = (CmsSdkConfig) anonymousClass1.L$1;
        context2 = (Context) anonymousClass1.L$0;
        b.b(obj);
        ((aj1) xh5Var).e0(obj);
        context = context2;
        zi1 zi1Var2 = initialization;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cmsSdkConfig);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(adServiceConfig);
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
        objM = ((aj1) zi1Var2).m(anonymousClass1);
        if (objM != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objM;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:34:0x0120  */
    /* JADX WARN: Code duplicated, block: B:39:0x0148  */
    /* JADX WARN: Code duplicated, block: B:44:0x016f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0196  */
    /* JADX WARN: Code duplicated, block: B:54:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0119, code lost:
    
        if (r4 == r8) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0141, code lost:
    
        if (r4 == r8) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0169, code lost:
    
        if (r4 == r8) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0190, code lost:
    
        if (r4 == r8) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01b7, code lost:
    
        if (r4 == r8) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01dd, code lost:
    
        if (r4 == r8) goto L56;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object load(@org.jetbrains.annotations.NotNull android.content.Context r5, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdLinkInfo r6, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdUnitState r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.cms.ad.sdk.strategy.CoroutineResult<? extends java.lang.Object>> r8) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.strategy.gam.GamDirectLoader.load(android.content.Context, com.cms.ad.sdk.request.AdLinkInfo, com.cms.ad.sdk.request.AdUnitState, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
