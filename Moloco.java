package com.moloco.sdk.publisher;

import android.content.Context;
import android.os.Build;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.appevents.i;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.protobuf.Internal;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.Init$SDKInitResponse$SupportedNetworks;
import com.moloco.sdk.acm.AndroidClientMetrics$a;
import com.moloco.sdk.c5;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.publisher.j0;
import com.moloco.sdk.internal.publisher.k;
import com.moloco.sdk.internal.publisher.m;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.internal.services.bidtoken.g;
import com.moloco.sdk.internal.services.bidtoken.h;
import com.moloco.sdk.internal.services.bidtoken.l;
import com.moloco.sdk.internal.services.n;
import com.moloco.sdk.internal.services.p;
import com.moloco.sdk.j3;
import com.moloco.sdk.o4;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import com.moloco.sdk.q4;
import com.moloco.sdk.service_locator.j;
import com.moloco.sdk.v4;
import com.moloco.sdk.x4;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.abc;
import defpackage.b46;
import defpackage.c33;
import defpackage.d33;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.qr5;
import defpackage.qub;
import defpackage.rv;
import defpackage.u82;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yt9;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u0004H\u0081@¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016JM\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172 \u0010\u001e\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 JM\u0010!\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172 \u0010\u001e\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`\u001dH\u0007¢\u0006\u0004\b!\u0010 JU\u0010$\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172 \u0010\u001e\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`\u001dH\u0007¢\u0006\u0004\b$\u0010%JM\u0010&\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172 \u0010\u001e\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`\u001dH\u0007¢\u0006\u0004\b&\u0010 JM\u0010)\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172 \u0010\u001e\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`(H\u0007¢\u0006\u0004\b)\u0010 JM\u0010,\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172 \u0010\u001e\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`+H\u0007¢\u0006\u0004\b,\u0010 JM\u0010/\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172 \u0010\u001e\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`.H\u0007¢\u0006\u0004\b/\u0010 J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b4\u0010\u0006J\u0017\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u000fJ\u000f\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u0010\u0003J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u00020\u0017H\u0002¢\u0006\u0004\b:\u0010;R2\u0010>\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0=0<8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bB\u0010\u0003\u001a\u0004\b@\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00170C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010H\u001a\u0004\bX\u0010YR*\u0010\\\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\\\u0010]\u0012\u0004\bb\u0010\u0003\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR*\u00105\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b5\u0010c\u0012\u0004\bg\u0010\u0003\u001a\u0004\bd\u0010e\"\u0004\bf\u0010\u000fR\u0016\u0010j\u001a\u0004\u0018\u00010\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00170k8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u001a\u0010o\u001a\u0002098FX\u0087\u0004¢\u0006\f\u0012\u0004\bq\u0010\u0003\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lcom/moloco/sdk/publisher/Moloco;", "", "<init>", "()V", "", "clearState$moloco_sdk_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearState", "Lcom/moloco/sdk/publisher/init/MolocoInitParams;", "initParam", "Lcom/moloco/sdk/publisher/MolocoInitializationListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "initialize", "(Lcom/moloco/sdk/publisher/init/MolocoInitParams;Lcom/moloco/sdk/publisher/MolocoInitializationListener;)V", "logMolocoInfo", "(Lcom/moloco/sdk/publisher/init/MolocoInitParams;)V", "Lcom/moloco/sdk/publisher/MediationInfo;", "mediationInfo", "Landroid/content/Context;", "context", "Lcom/moloco/sdk/publisher/MolocoBidTokenListener;", "getBidToken", "(Lcom/moloco/sdk/publisher/MediationInfo;Landroid/content/Context;Lcom/moloco/sdk/publisher/MolocoBidTokenListener;)V", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "watermarkString", "Lkotlin/Function2;", "Lcom/moloco/sdk/publisher/Banner;", "Lcom/moloco/sdk/publisher/MolocoAdError$AdCreateError;", "Lcom/moloco/sdk/publisher/CreateBannerCallback;", "callback", "createBanner", "(Lcom/moloco/sdk/publisher/MediationInfo;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "createBannerTablet", "Lcom/moloco/sdk/publisher/BannerAdSize;", TJAdUnitConstants.String.SIZE, "createMolocoBanner", "(Lcom/moloco/sdk/publisher/MediationInfo;Ljava/lang/String;Lcom/moloco/sdk/publisher/BannerAdSize;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "createMREC", "Lcom/moloco/sdk/publisher/NativeAd;", "Lcom/moloco/sdk/publisher/CreateNativeAdCallback;", "createNativeAd", "Lcom/moloco/sdk/publisher/InterstitialAd;", "Lcom/moloco/sdk/publisher/CreateInterstitialAdCallback;", "createInterstitial", "Lcom/moloco/sdk/publisher/RewardedInterstitialAd;", "Lcom/moloco/sdk/publisher/CreateRewardedInterstitialAdCallback;", "createRewardedInterstitial", "Lcom/moloco/sdk/c5;", "sdkInitResponse", "processInitConfigs", "(Lcom/moloco/sdk/c5;)V", "updateAndroidClientMetricsOnInitSuccess", "initParams", "initializeAndroidClientMetrics", "initializeILRD", "mediationName", "", "shouldInitializeILRD", "(Ljava/lang/String;)Z", "", "", "pendingInitByMediator", "Ljava/util/Map;", "getPendingInitByMediator$moloco_sdk_release", "()Ljava/util/Map;", "getPendingInitByMediator$moloco_sdk_release$annotations", "", "_failedMediations", "Ljava/util/Set;", "Lcom/moloco/sdk/internal/publisher/j0;", "initializationHandler$delegate", "Lkotlin/Lazy;", "getInitializationHandler", "()Lcom/moloco/sdk/internal/publisher/j0;", "initializationHandler", "Lcom/moloco/sdk/internal/services/bidtoken/g;", "bidTokenHandler$delegate", "getBidTokenHandler", "()Lcom/moloco/sdk/internal/services/bidtoken/g;", "bidTokenHandler", "Lcom/moloco/sdk/internal/publisher/k;", "adCreator$delegate", "getAdCreator", "()Lcom/moloco/sdk/internal/publisher/k;", "adCreator", "Lws1;", "scope$delegate", "getScope", "()Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lxh5;", "initJob", "Lxh5;", "getInitJob", "()Lxh5;", "setInitJob", "(Lxh5;)V", "getInitJob$annotations", "Lcom/moloco/sdk/publisher/init/MolocoInitParams;", "getInitParams", "()Lcom/moloco/sdk/publisher/init/MolocoInitParams;", "setInitParams", "getInitParams$annotations", "getAppKey$moloco_sdk_release", "()Ljava/lang/String;", "appKey", "", "getFailedMediations$moloco_sdk_release", "()Ljava/util/Set;", "failedMediations", "isInitialized", "()Z", "isInitialized$annotations", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
public final class Moloco {

    @Nullable
    private static xh5 initJob;

    @Nullable
    private static MolocoInitParams initParams;

    @NotNull
    public static final Moloco INSTANCE = new Moloco();

    @NotNull
    private static final Map<String, List<MolocoInitializationListener>> pendingInitByMediator = new LinkedHashMap();

    @NotNull
    private static final Set<String> _failedMediations = new LinkedHashSet();

    /* JADX INFO: renamed from: initializationHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy initializationHandler = kotlin.a.b(new com.facebook.imageformat.d(28));

    /* JADX INFO: renamed from: bidTokenHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy bidTokenHandler = kotlin.a.b(new com.facebook.imageformat.d(29));

    /* JADX INFO: renamed from: adCreator$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy adCreator = kotlin.a.b(new b(0));

    /* JADX INFO: renamed from: scope$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy scope = kotlin.a.b(new b(1));
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Init$SDKInitResponse$SupportedNetworks.values().length];
            try {
                iArr[Init$SDKInitResponse$SupportedNetworks.LEVEL_PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createBanner$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$createBanner$1", f = "Moloco.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ Function2<Banner, MolocoAdError.AdCreateError, Unit> $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(MediationInfo mediationInfo, String str, String str2, Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
                String name = this.$mediationInfo.getName();
                aVar.getClass();
                com.moloco.sdk.acm.recorder.c cVarA = com.moloco.sdk.acm.recorder.a.a(name);
                k adCreator = Moloco.INSTANCE.getAdCreator();
                String name2 = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = ki1.S(adCreator.e, new com.moloco.sdk.internal.publisher.b.g(adCreator, cVarA, str, str2, name2, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            n0 n0Var = (n0) obj;
            if (n0Var instanceof m0) {
                pair = new Pair(((m0) n0Var).a, null);
            } else {
                if (!(n0Var instanceof l0)) {
                    l2c.g();
                    return null;
                }
                pair = new Pair(null, ((l0) n0Var).a);
            }
            Banner banner = (Banner) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("Banner for adUnitId: ");
            sb.append(this.$adUnitId);
            sb.append(" has error: ");
            sb.append(banner == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb.toString(), null, false, 12, null);
            this.$callback.invoke(banner, adCreateError);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createBannerTablet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$createBannerTablet$1", f = "Moloco.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28411 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ Function2<Banner, MolocoAdError.AdCreateError, Unit> $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28411(MediationInfo mediationInfo, String str, String str2, Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> function2, Continuation<? super C28411> continuation) {
            super(2, continuation);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28411(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C28411) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
                String name = this.$mediationInfo.getName();
                aVar.getClass();
                com.moloco.sdk.acm.recorder.c cVarA = com.moloco.sdk.acm.recorder.a.a(name);
                k adCreator = Moloco.INSTANCE.getAdCreator();
                String name2 = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = ki1.S(adCreator.e, new com.moloco.sdk.internal.publisher.b.h(adCreator, cVarA, str, str2, name2, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            n0 n0Var = (n0) obj;
            if (n0Var instanceof m0) {
                pair = new Pair(((m0) n0Var).a, null);
            } else {
                if (!(n0Var instanceof l0)) {
                    l2c.g();
                    return null;
                }
                pair = new Pair(null, ((l0) n0Var).a);
            }
            Banner banner = (Banner) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("Banner for adUnitId: ");
            sb.append(this.$adUnitId);
            sb.append(" has error: ");
            sb.append(banner == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb.toString(), null, false, 12, null);
            this.$callback.invoke(banner, adCreateError);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createInterstitial$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$createInterstitial$1", f = "Moloco.kt", i = {}, l = {422}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28421 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ Function2<InterstitialAd, MolocoAdError.AdCreateError, Unit> $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28421(MediationInfo mediationInfo, String str, String str2, Function2<? super InterstitialAd, ? super MolocoAdError.AdCreateError, Unit> function2, Continuation<? super C28421> continuation) {
            super(2, continuation);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28421(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C28421) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
                String name = this.$mediationInfo.getName();
                aVar.getClass();
                com.moloco.sdk.acm.recorder.c cVarA = com.moloco.sdk.acm.recorder.a.a(name);
                k adCreator = Moloco.INSTANCE.getAdCreator();
                String name2 = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = ki1.S(adCreator.e, new com.moloco.sdk.internal.publisher.b.i(adCreator, cVarA, str, str2, name2, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            n0 n0Var = (n0) obj;
            if (n0Var instanceof m0) {
                pair = new Pair(((m0) n0Var).a, null);
            } else {
                if (!(n0Var instanceof l0)) {
                    l2c.g();
                    return null;
                }
                pair = new Pair(null, ((l0) n0Var).a);
            }
            InterstitialAd interstitialAd = (InterstitialAd) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("Interstitial for adUnitId: ");
            sb.append(this.$adUnitId);
            sb.append(" has error: ");
            sb.append(interstitialAd == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb.toString(), null, false, 12, null);
            this.$callback.invoke(interstitialAd, adCreateError);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createMREC$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$createMREC$1", f = "Moloco.kt", i = {}, l = {361}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28431 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ Function2<Banner, MolocoAdError.AdCreateError, Unit> $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28431(MediationInfo mediationInfo, String str, String str2, Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> function2, Continuation<? super C28431> continuation) {
            super(2, continuation);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28431(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C28431) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
                String name = this.$mediationInfo.getName();
                aVar.getClass();
                com.moloco.sdk.acm.recorder.c cVarA = com.moloco.sdk.acm.recorder.a.a(name);
                k adCreator = Moloco.INSTANCE.getAdCreator();
                String name2 = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = ki1.S(adCreator.e, new com.moloco.sdk.internal.publisher.b.j(adCreator, cVarA, str, str2, name2, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            n0 n0Var = (n0) obj;
            if (n0Var instanceof m0) {
                pair = new Pair(((m0) n0Var).a, null);
            } else {
                if (!(n0Var instanceof l0)) {
                    l2c.g();
                    return null;
                }
                pair = new Pair(null, ((l0) n0Var).a);
            }
            Banner banner = (Banner) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("MREC for adUnitId: ");
            sb.append(this.$adUnitId);
            sb.append(" has error: ");
            sb.append(banner == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb.toString(), null, false, 12, null);
            this.$callback.invoke(banner, adCreateError);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createMolocoBanner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$createMolocoBanner$1", f = "Moloco.kt", i = {}, l = {326, 327, 328, 329, 330}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28441 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ Function2<Banner, MolocoAdError.AdCreateError, Unit> $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ BannerAdSize $size;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28441(MediationInfo mediationInfo, BannerAdSize bannerAdSize, String str, String str2, Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> function2, Continuation<? super C28441> continuation) {
            super(2, continuation);
            this.$mediationInfo = mediationInfo;
            this.$size = bannerAdSize;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28441(this.$mediationInfo, this.$size, this.$adUnitId, this.$watermarkString, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C28441) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007d, code lost:
        
            if (r2 == r1) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00ac, code lost:
        
            if (r2 == r1) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00db, code lost:
        
            if (r2 == r1) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x010c, code lost:
        
            if (r2 == r1) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x013d, code lost:
        
            if (r2 == r1) goto L44;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 417
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.publisher.Moloco.C28441.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createNativeAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$createNativeAd$1", f = "Moloco.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28451 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ Function2<NativeAd, MolocoAdError.AdCreateError, Unit> $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28451(MediationInfo mediationInfo, String str, String str2, Function2<? super NativeAd, ? super MolocoAdError.AdCreateError, Unit> function2, Continuation<? super C28451> continuation) {
            super(2, continuation);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28451(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C28451) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
                String name = this.$mediationInfo.getName();
                aVar.getClass();
                com.moloco.sdk.acm.recorder.c cVarA = com.moloco.sdk.acm.recorder.a.a(name);
                k adCreator = Moloco.INSTANCE.getAdCreator();
                String name2 = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = ki1.S(adCreator.e, new com.moloco.sdk.internal.publisher.b.k(adCreator, cVarA, str, str2, name2, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            n0 n0Var = (n0) obj;
            if (n0Var instanceof m0) {
                pair = new Pair(((m0) n0Var).a, null);
            } else {
                if (!(n0Var instanceof l0)) {
                    l2c.g();
                    return null;
                }
                pair = new Pair(null, ((l0) n0Var).a);
            }
            NativeAd nativeAd = (NativeAd) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("Native Ad for adUnitId: ");
            sb.append(this.$adUnitId);
            sb.append(" has error: ");
            sb.append(nativeAd == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb.toString(), null, false, 12, null);
            this.$callback.invoke(nativeAd, adCreateError);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createRewardedInterstitial$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$createRewardedInterstitial$1", f = "Moloco.kt", i = {}, l = {452}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28461 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ Function2<RewardedInterstitialAd, MolocoAdError.AdCreateError, Unit> $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28461(MediationInfo mediationInfo, String str, String str2, Function2<? super RewardedInterstitialAd, ? super MolocoAdError.AdCreateError, Unit> function2, Continuation<? super C28461> continuation) {
            super(2, continuation);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28461(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C28461) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
                String name = this.$mediationInfo.getName();
                aVar.getClass();
                com.moloco.sdk.acm.recorder.c cVarA = com.moloco.sdk.acm.recorder.a.a(name);
                k adCreator = Moloco.INSTANCE.getAdCreator();
                String name2 = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = ki1.S(adCreator.e, new com.moloco.sdk.internal.publisher.b.l(adCreator, cVarA, str, str2, name2, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            n0 n0Var = (n0) obj;
            if (n0Var instanceof m0) {
                pair = new Pair(((m0) n0Var).a, null);
            } else {
                if (!(n0Var instanceof l0)) {
                    l2c.g();
                    return null;
                }
                pair = new Pair(null, ((l0) n0Var).a);
            }
            RewardedInterstitialAd rewardedInterstitialAd = (RewardedInterstitialAd) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("Rewarded for adUnitId: ");
            sb.append(this.$adUnitId);
            sb.append(" has error: ");
            sb.append(rewardedInterstitialAd == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb.toString(), null, false, 12, null);
            this.$callback.invoke(rewardedInterstitialAd, adCreateError);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$getBidToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$getBidToken$1", f = "Moloco.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28471 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ MolocoBidTokenListener $listener;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ com.moloco.sdk.acm.recorder.b $metricsRecorder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28471(com.moloco.sdk.acm.recorder.b bVar, MediationInfo mediationInfo, MolocoBidTokenListener molocoBidTokenListener, Continuation<? super C28471> continuation) {
            super(2, continuation);
            this.$metricsRecorder = bVar;
            this.$mediationInfo = mediationInfo;
            this.$listener = molocoBidTokenListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28471(this.$metricsRecorder, this.$mediationInfo, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C28471) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Handling bid token request", null, false, 12, null);
                g bidTokenHandler = Moloco.INSTANCE.getBidTokenHandler();
                com.moloco.sdk.acm.recorder.b bVar = this.$metricsRecorder;
                MediationInfo mediationInfo = this.$mediationInfo;
                MolocoBidTokenListener molocoBidTokenListener = this.$listener;
                this.label = 1;
                if (((h) bidTokenHandler).a(bVar, mediationInfo, molocoBidTokenListener, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$initialize$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.moloco.sdk.publisher.Moloco$initialize$2", f = "Moloco.kt", i = {}, l = {149, 151, 174}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ MolocoInitParams $initParam;
        final /* synthetic */ MolocoInitializationListener $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MolocoInitParams molocoInitParams, MolocoInitializationListener molocoInitializationListener, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$initParam = molocoInitParams;
            this.$listener = molocoInitializationListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$initParam, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:29:0x0114  */
        /* JADX WARN: Code duplicated, block: B:32:0x011d A[LOOP:2: B:31:0x011b->B:32:0x011d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:36:0x012c  */
        /* JADX WARN: Code duplicated, block: B:38:0x0130  */
        /* JADX WARN: Code duplicated, block: B:75:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:81:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0152, code lost:
        
            if (r1.updateAndroidClientMetricsOnInitSuccess(r18) == r6) goto L40;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 493
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.publisher.Moloco.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private Moloco() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k adCreator_delegate$lambda$9() {
        return new k(INSTANCE.getInitializationHandler().c, com.moloco.sdk.service_locator.h.b(), new m(), new Moloco$adCreator$2$1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h bidTokenHandler_delegate$lambda$8() {
        return new h((com.moloco.sdk.internal.services.bidtoken.k) l.a.getValue(), INSTANCE.getInitializationHandler(), com.moloco.sdk.service_locator.h.b());
    }

    public static final void createBanner(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String watermarkString, @NotNull Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> callback) {
        mediationInfo.getClass();
        adUnitId.getClass();
        callback.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner async for adUnitId: " + adUnitId, null, false, 12, null);
        ki1.C(INSTANCE.getScope(), null, null, new AnonymousClass1(mediationInfo, adUnitId, watermarkString, callback, null), 3);
    }

    public static /* synthetic */ void createBanner$default(MediationInfo mediationInfo, String str, String str2, Function2 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        createBanner(mediationInfo, str, str2, function2);
    }

    public static final void createBannerTablet(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String watermarkString, @NotNull Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> callback) {
        mediationInfo.getClass();
        adUnitId.getClass();
        callback.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner tablet async for adUnitId: " + adUnitId, null, false, 12, null);
        ki1.C(INSTANCE.getScope(), null, null, new C28411(mediationInfo, adUnitId, watermarkString, callback, null), 3);
    }

    public static /* synthetic */ void createBannerTablet$default(MediationInfo mediationInfo, String str, String str2, Function2 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        createBannerTablet(mediationInfo, str, str2, function2);
    }

    public static final void createInterstitial(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String watermarkString, @NotNull Function2<? super InterstitialAd, ? super MolocoAdError.AdCreateError, Unit> callback) {
        mediationInfo.getClass();
        adUnitId.getClass();
        callback.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating interstitial ad for mediation async for adUnitId: " + adUnitId, null, false, 12, null);
        ki1.C(INSTANCE.getScope(), null, null, new C28421(mediationInfo, adUnitId, watermarkString, callback, null), 3);
    }

    public static /* synthetic */ void createInterstitial$default(MediationInfo mediationInfo, String str, String str2, Function2 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        createInterstitial(mediationInfo, str, str2, function2);
    }

    public static final void createMREC(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String watermarkString, @NotNull Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> callback) {
        mediationInfo.getClass();
        adUnitId.getClass();
        callback.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner MREC async for adUnitId: " + adUnitId, null, false, 12, null);
        ki1.C(INSTANCE.getScope(), null, null, new C28431(mediationInfo, adUnitId, watermarkString, callback, null), 3);
    }

    public static /* synthetic */ void createMREC$default(MediationInfo mediationInfo, String str, String str2, Function2 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        createMREC(mediationInfo, str, str2, function2);
    }

    public static final void createMolocoBanner(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @NotNull BannerAdSize size, @Nullable String watermarkString, @NotNull Function2<? super Banner, ? super MolocoAdError.AdCreateError, Unit> callback) {
        mediationInfo.getClass();
        adUnitId.getClass();
        size.getClass();
        callback.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating Moloco banner async for adUnitId: " + adUnitId + ", size: " + size, null, false, 12, null);
        ki1.C(INSTANCE.getScope(), null, null, new C28441(mediationInfo, size, adUnitId, watermarkString, callback, null), 3);
    }

    public static /* synthetic */ void createMolocoBanner$default(MediationInfo mediationInfo, String str, BannerAdSize bannerAdSize, String str2, Function2 function2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        createMolocoBanner(mediationInfo, str, bannerAdSize, str2, function2);
    }

    public static final void createNativeAd(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String watermarkString, @NotNull Function2<? super NativeAd, ? super MolocoAdError.AdCreateError, Unit> callback) {
        mediationInfo.getClass();
        adUnitId.getClass();
        callback.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating native ad for mediation async for adUnitId: " + adUnitId, null, false, 12, null);
        ki1.C(INSTANCE.getScope(), null, null, new C28451(mediationInfo, adUnitId, watermarkString, callback, null), 3);
    }

    public static /* synthetic */ void createNativeAd$default(MediationInfo mediationInfo, String str, String str2, Function2 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        createNativeAd(mediationInfo, str, str2, function2);
    }

    public static final void createRewardedInterstitial(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String watermarkString, @NotNull Function2<? super RewardedInterstitialAd, ? super MolocoAdError.AdCreateError, Unit> callback) {
        mediationInfo.getClass();
        adUnitId.getClass();
        callback.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating rewarded ad for mediation async for adUnitId: " + adUnitId, null, false, 12, null);
        ki1.C(INSTANCE.getScope(), null, null, new C28461(mediationInfo, adUnitId, watermarkString, callback, null), 3);
    }

    public static /* synthetic */ void createRewardedInterstitial$default(MediationInfo mediationInfo, String str, String str2, Function2 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        createRewardedInterstitial(mediationInfo, str, str2, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k getAdCreator() {
        return (k) adCreator.getValue();
    }

    public static final void getBidToken(@NotNull MediationInfo mediationInfo, @NotNull Context context, @NotNull MolocoBidTokenListener listener) {
        mediationInfo.getClass();
        context.getClass();
        listener.getClass();
        w.b(context);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Fetching bid token", null, false, 12, null);
        com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
        String name = mediationInfo.getName();
        aVar.getClass();
        ki1.C(com.moloco.sdk.internal.scheduling.a.a, null, null, new C28471(com.moloco.sdk.acm.recorder.a.a(name), mediationInfo, listener, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g getBidTokenHandler() {
        return (g) bidTokenHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j0 getInitializationHandler() {
        return (j0) initializationHandler.getValue();
    }

    private final ws1 getScope() {
        return (ws1) scope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 initializationHandler_delegate$lambda$7() {
        return new j0(com.moloco.sdk.service_locator.h.b());
    }

    public static final synchronized void initialize(@NotNull MolocoInitParams initParam, @Nullable MolocoInitializationListener listener) {
        try {
            initParam.getClass();
            Moloco moloco = INSTANCE;
            moloco.logMolocoInfo(initParam);
            if (initParam.getAppKey().length() == 0) {
                throw new IllegalArgumentException("Moloco SDK initialized with empty appKey");
            }
            if (isInitialized()) {
                if (Intrinsics.b(initParam.getAppKey(), moloco.getAppKey$moloco_sdk_release())) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Already initialized. Returning and notifying listener", null, false, 12, null);
                    if (moloco.shouldInitializeILRD(initParam.getMediationInfo().getName())) {
                        moloco.initializeILRD();
                    }
                    if (listener != null) {
                        i.g(listener, j0.f);
                    }
                } else {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Already initialized but with different appKey. Returning error and notifying listener", null, false, 12, null);
                    _failedMediations.add(initParam.getMediationInfo().getName());
                    com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
                    String name = initParam.getMediationInfo().getName();
                    aVar.getClass();
                    com.moloco.sdk.acm.recorder.a.a(name).a(new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailureDifferentAppKey.c()));
                    if (listener != null) {
                        MolocoInitStatus molocoInitStatus = j0.f;
                        i.g(listener, new MolocoInitStatus(Initialization.FAILURE, "Moloco SDK failed to initialize due to unexpected app key"));
                    }
                }
                return;
            }
            synchronized (moloco) {
                try {
                    xh5 xh5Var = initJob;
                    if (xh5Var == null || !xh5Var.isActive()) {
                        Unit unit = Unit.a;
                        initParams = initParam;
                        w.b(initParam.getAppContext());
                        pa2 pa2Var = ow2.a;
                        initJob = ki1.C(abc.b(u82.b), null, null, new AnonymousClass2(initParam, listener, null), 3);
                        return;
                    }
                    String appKey = initParam.getAppKey();
                    MolocoInitParams molocoInitParams = initParams;
                    if (!Intrinsics.b(appKey, molocoInitParams != null ? molocoInitParams.getAppKey() : null)) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Init Job active with different appKey. Notifying listener and avoiding init", null, false, 12, null);
                        _failedMediations.add(initParam.getMediationInfo().getName());
                        com.moloco.sdk.acm.recorder.a aVar2 = com.moloco.sdk.acm.recorder.b.Companion;
                        String name2 = initParam.getMediationInfo().getName();
                        aVar2.getClass();
                        com.moloco.sdk.acm.recorder.a.a(name2).a(new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailureDifferentAppKey.c()));
                        if (listener != null) {
                            MolocoInitStatus molocoInitStatus2 = j0.f;
                            i.g(listener, new MolocoInitStatus(Initialization.FAILURE, "Moloco SDK failed to initialize due to unexpected app key during existing initialization"));
                        }
                        return;
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Init Job active with same appKey. Queuing listener and returning for mediator: " + initParam.getMediationInfo().getName(), null, false, 12, null);
                    String name3 = initParam.getMediationInfo().getName();
                    Map<String, List<MolocoInitializationListener>> map = pendingInitByMediator;
                    List<MolocoInitializationListener> arrayList = map.get(name3);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(name3, arrayList);
                    }
                    List<MolocoInitializationListener> list = arrayList;
                    if (listener != null) {
                        list.add(listener);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static /* synthetic */ void initialize$default(MolocoInitParams molocoInitParams, MolocoInitializationListener molocoInitializationListener, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            molocoInitializationListener = null;
        }
        initialize(molocoInitParams, molocoInitializationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeAndroidClientMetrics(MolocoInitParams initParams2) {
        getInitializationHandler().getClass();
        try {
            j.b();
            com.moloco.sdk.internal.configs.a aVar = com.moloco.sdk.internal.configs.b.a;
            com.moloco.sdk.acm.a aVar2 = com.moloco.sdk.acm.a.a;
            String appKey = initParams2.getAppKey();
            String str = aVar.a;
            Context appContext = initParams2.getAppContext();
            long j = aVar.b;
            Pair pair = new Pair("AppKey", initParams2.getAppKey());
            Pair pair2 = new Pair("AppBundle", com.moloco.sdk.service_locator.e.a().a().a);
            Pair pair3 = new Pair("AppVersion", com.moloco.sdk.service_locator.e.a().a().b);
            Pair pair4 = new Pair("SdkVersion", BuildConfig.SDK_VERSION_NAME);
            com.moloco.sdk.service_locator.e.b().a();
            Pair pair5 = new Pair("OS", "android");
            com.moloco.sdk.service_locator.e.b().a();
            com.moloco.sdk.acm.g gVar = new com.moloco.sdk.acm.g(appKey, str, appContext, j, kotlin.collections.b.h(pair, pair2, pair3, pair4, pair5, new Pair("osv", Build.VERSION.RELEASE)));
            Lazy lazy = com.moloco.sdk.acm.services.c.a;
            com.moloco.sdk.acm.services.c.h("AndroidClientMetrics", "ACM initialize");
            AtomicReference atomicReference = com.moloco.sdk.acm.a.f1617h;
            com.moloco.sdk.acm.f fVar = com.moloco.sdk.acm.f.UNINITIALIZED;
            com.moloco.sdk.acm.f fVar2 = com.moloco.sdk.acm.f.INITIALIZING;
            while (!atomicReference.compareAndSet(fVar, fVar2)) {
                if (atomicReference.get() != fVar) {
                    return;
                }
            }
            com.moloco.sdk.acm.a.d = new com.moloco.sdk.acm.k(gVar.a, gVar.b, gVar.d, gVar.e);
            ki1.C(com.moloco.sdk.acm.a.g, null, null, new AndroidClientMetrics$a(gVar, null, null), 3);
        } catch (IllegalStateException unused) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "Moloco", "ACM cannot be initialized as Moloco SDK cannot be initialized", null, false, 12, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeILRD() {
        Object objM806constructorimpl;
        c5 c5Var = getInitializationHandler().d;
        if (c5Var == null) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "Moloco", "ILRD cannot be initialized as Moloco SDK is not initialized", null, false, 12, null);
            return;
        }
        com.moloco.sdk.internal.ilrd.g gVar = (com.moloco.sdk.internal.ilrd.g) com.moloco.sdk.service_locator.b.e.getValue();
        gVar.getClass();
        if (gVar.b != null) {
            px8 px8Var = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(Unit.a);
        } else {
            v4 v4VarF = c5Var.l() ? c5Var.f() : null;
            if (v4VarF == null) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = qub.d(new Exception("No ILRD configuration found"));
            } else {
                Internal.ListAdapter listAdapterF = v4VarF.f();
                if (!v4VarF.getEnabled()) {
                    px8 px8Var3 = Result.Companion;
                    objM806constructorimpl = qub.d(new Exception("Publisher has not opted into ILRD collection"));
                } else if (listAdapterF.isEmpty()) {
                    px8 px8Var4 = Result.Companion;
                    objM806constructorimpl = qub.d(new Exception("No ILRD supported networks available"));
                } else {
                    pa2 pa2Var = ow2.a;
                    uq1 uq1VarB = abc.b(u82.b.plus(rv.b()));
                    String strD = v4VarF.d();
                    strD.getClass();
                    com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVarB = j.b();
                    c33 c33Var = d33.b;
                    int iE = v4VarF.e();
                    DurationUnit durationUnit = DurationUnit.SECONDS;
                    long jP0 = rv.p0(iE, durationUnit);
                    int maxBatchSize = v4VarF.getMaxBatchSize();
                    long jP1 = rv.p0(v4VarF.g(), durationUnit);
                    long jP2 = rv.p0(v4VarF.c(), durationUnit);
                    com.moloco.sdk.internal.services.g gVarB = com.moloco.sdk.service_locator.h.b();
                    ProcessLifecycleOwner.Companion.getClass();
                    qr5 lifecycle = ProcessLifecycleOwner.newInstance.getLifecycle();
                    n nVar = (n) com.moloco.sdk.service_locator.h.c.getValue();
                    String strH = c5Var.h();
                    strH.getClass();
                    String appId = c5Var.getAppId();
                    appId.getClass();
                    com.moloco.sdk.internal.ilrd.m mVar = new com.moloco.sdk.internal.ilrd.m(uq1VarB, gVar.a, new com.moloco.sdk.internal.ilrd.a(uq1VarB, strD, fVarB, jP0, maxBatchSize, jP1, jP2, gVarB, lifecycle, nVar, strH, appId, (com.moloco.sdk.internal.services.d) com.moloco.sdk.service_locator.k.a.getValue()), listAdapterF);
                    gVar.b = mVar;
                    synchronized (mVar) {
                        yt9 yt9Var = mVar.e;
                        if (yt9Var == null || !yt9Var.isActive()) {
                            mVar.e = ki1.C(uq1VarB, null, null, new com.moloco.sdk.internal.ilrd.e.b(mVar, null), 3);
                        }
                    }
                    px8 px8Var5 = Result.Companion;
                    objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                }
            }
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
        if (thM809exceptionOrNullimpl != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", yz0.i(thM809exceptionOrNullimpl, new StringBuilder("ILRD initialization failed. ")), null, false, 12, null);
        }
    }

    public static final boolean isInitialized() {
        return INSTANCE.getInitializationHandler().c.a.getValue() == Initialization.SUCCESS;
    }

    private final void logMolocoInfo(MolocoInitParams initParam) {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "=====================================", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "Moloco SDK initializing", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "SDK Version: 4.11.1", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "Mediation: " + initParam.getMediationInfo().getName(), null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "isInitialized: " + isInitialized(), null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "=====================================", null, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processInitConfigs(c5 sdkInitResponse) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j jVar;
        com.moloco.sdk.internal.configs.a aVar;
        if (sdkInitResponse.k()) {
            o4 o4VarD = sdkInitResponse.d();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.debug$default(molocoLogger, "Moloco", "Init response has eventCollectionConfig", false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "eventCollectionConfig:", false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "eventCollectionEnabled: " + o4VarD.e(), false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "mrefCollectionEnabled: " + o4VarD.f(), false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "appFgUrl: " + o4VarD.c(), false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "appBgUrl: " + o4VarD.b(), false, 4, null);
            com.moloco.sdk.internal.services.events.c cVar = (com.moloco.sdk.internal.services.events.c) com.moloco.sdk.service_locator.l.c.getValue();
            boolean zE = o4VarD.e();
            boolean zF = o4VarD.f();
            String strC = o4VarD.c();
            strC.getClass();
            String strB = o4VarD.b();
            strB.getClass();
            cVar.getClass();
            cVar.a = new com.moloco.sdk.internal.services.events.e(strC, strB, zE, zF);
            if (o4VarD.e()) {
                p pVarA = com.moloco.sdk.service_locator.b.a();
                pVarA.getClass();
                MolocoLogger.debug$default(molocoLogger, "AnalyticsApplicationLifecycleTrackerImpl", "Start observing application lifecycle events", false, 4, null);
                ki1.C(pVarA.c, null, null, new com.moloco.sdk.internal.services.g.b(pVarA, null), 3);
            }
        } else {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "Moloco", "Init response does not have eventCollectionConfig", false, 4, null);
        }
        com.moloco.sdk.internal.services.config.a aVar2 = (com.moloco.sdk.internal.services.config.a) com.moloco.sdk.service_locator.c.a.getValue();
        aVar2.getClass();
        LinkedHashMap linkedHashMap = aVar2.a;
        Iterator it = aVar2.c.iterator();
        while (it.hasNext()) {
            ((com.moloco.sdk.internal.services.config.handlers.a) it.next()).getClass();
            if (sdkInitResponse.m()) {
                x4 x4VarG = sdkInitResponse.g();
                String url = x4VarG.getUrl();
                url.getClass();
                aVar = new com.moloco.sdk.internal.configs.a(url, x4VarG.c());
            } else {
                aVar = com.moloco.sdk.internal.configs.b.a;
            }
            linkedHashMap.put(com.moloco.sdk.internal.configs.a.class.getName(), aVar);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "RemoteConfigService", "Adding config: ".concat(com.moloco.sdk.internal.configs.a.class.getName()), null, false, 12, null);
        }
        String name = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j.class.getName();
        Internal.ProtobufList protobufListE = sdkInitResponse.e();
        protobufListE.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(protobufListE, 10));
        Iterator<E> it2 = protobufListE.iterator();
        while (it2.hasNext()) {
            arrayList.add(((q4) it2.next()).getName());
        }
        boolean zContains = arrayList.contains("ANDROID_STREAMING_ENABLED");
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger2, "RemoteConfigService", "Adding StreamingEnabled: " + zContains, null, false, 12, null);
        if (sdkInitResponse.j() && sdkInitResponse.b().d() && sdkInitResponse.b().b().d()) {
            j3 j3VarC = sdkInitResponse.b().b().c();
            jVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j(((int) sdkInitResponse.b().b().c().d()) > 0 ? ((int) j3VarC.d()) * 1024 : 512000, zContains, sdkInitResponse.b().b().c().c() > 0.0d ? j3VarC.c() : 1.0d);
        } else {
            jVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j(512000, zContains, 1.0d);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j jVar2 = jVar;
        MolocoLogger.debug$default(molocoLogger2, "RemoteConfigService", "Parsed and adding MediaConfig: " + jVar2.a + ", " + jVar2.b + ", " + jVar2.c + ", 209715200 ", false, 4, null);
        linkedHashMap.put(name, jVar2);
        Internal.ProtobufList<q4> protobufListE2 = sdkInitResponse.e();
        protobufListE2.getClass();
        for (q4 q4Var : protobufListE2) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "RemoteConfigService", "Adding ExperimentalFeatureFlag: " + q4Var.getName(), null, false, 12, null);
            LinkedHashMap linkedHashMap2 = aVar2.b;
            String name2 = q4Var.getName();
            String value = q4Var.getValue();
            linkedHashMap2.put(name2, (value == null || value.length() == 0) ? null : q4Var.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ws1 scope_delegate$lambda$10() {
        pa2 pa2Var = ow2.a;
        return abc.b(b46.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldInitializeILRD(String mediationName) {
        v4 v4VarF;
        c5 c5Var = getInitializationHandler().d;
        if (c5Var == null || (v4VarF = c5Var.f()) == null) {
            return false;
        }
        Internal.ListAdapter<Init$SDKInitResponse$SupportedNetworks> listAdapterF = v4VarF.f();
        ArrayList arrayList = new ArrayList(dd1.o(listAdapterF, 10));
        for (Init$SDKInitResponse$SupportedNetworks init$SDKInitResponse$SupportedNetworks : listAdapterF) {
            String lowerCase = ((init$SDKInitResponse$SupportedNetworks == null ? -1 : WhenMappings.$EnumSwitchMapping$0[init$SDKInitResponse$SupportedNetworks.ordinal()]) == 1 ? "LevelPlay" : init$SDKInitResponse$SupportedNetworks.name()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(lowerCase);
        }
        String lowerCase2 = mediationName.toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        return arrayList.contains(lowerCase2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateAndroidClientMetricsOnInitSuccess(Continuation<? super Unit> continuation) {
        com.moloco.sdk.internal.configs.a aVar = (com.moloco.sdk.internal.configs.a) ((com.moloco.sdk.internal.services.config.a) com.moloco.sdk.service_locator.c.a.getValue()).a(com.moloco.sdk.internal.configs.a.class, com.moloco.sdk.internal.configs.b.a);
        Object objC = com.moloco.sdk.acm.a.a.c(new com.moloco.sdk.acm.j(aVar.a, Boxing.boxLong(aVar.b)), continuation);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b7, code lost:
    
        if (r12 == r1) goto L37;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object clearState$moloco_sdk_release(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.moloco.sdk.publisher.Moloco$clearState$1
            if (r0 == 0) goto L13
            r0 = r13
            com.moloco.sdk.publisher.Moloco$clearState$1 r0 = (com.moloco.sdk.publisher.Moloco$clearState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.moloco.sdk.publisher.Moloco$clearState$1 r0 = new com.moloco.sdk.publisher.Moloco$clearState$1
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            kotlin.b.b(r13)
            goto Lba
        L2e:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r5
        L34:
            java.lang.Object r12 = r0.L$0
            com.moloco.sdk.publisher.Moloco r12 = (com.moloco.sdk.publisher.Moloco) r12
            kotlin.b.b(r13)
            goto L68
        L3c:
            kotlin.b.b(r13)
            com.moloco.sdk.internal.MolocoLogger r6 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r10 = 4
            r11 = 0
            java.lang.String r7 = "Moloco"
            java.lang.String r8 = "clearState() unit testing function called"
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.debug$default(r6, r7, r8, r9, r10, r11)
            com.moloco.sdk.publisher.Moloco.initParams = r5
            xh5 r13 = com.moloco.sdk.publisher.Moloco.initJob
            if (r13 == 0) goto L68
            r0.L$0 = r12
            r0.label = r4
            r13.h(r5)
            java.lang.Object r13 = r13.m0(r0)
            java.lang.Object r2 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r13 != r2) goto L63
            goto L65
        L63:
            kotlin.Unit r13 = kotlin.Unit.a
        L65:
            if (r13 != r1) goto L68
            goto Lb9
        L68:
            com.moloco.sdk.publisher.Moloco.initJob = r5
            java.util.Map<java.lang.String, java.util.List<com.moloco.sdk.publisher.MolocoInitializationListener>> r13 = com.moloco.sdk.publisher.Moloco.pendingInitByMediator
            r13.clear()
            com.moloco.sdk.internal.publisher.j0 r12 = r12.getInitializationHandler()
            r0.L$0 = r5
            r0.label = r3
            r12.d = r5
            kotlinx.coroutines.flow.f0 r13 = r12.e
            r13.j(r5)
            kotlinx.coroutines.flow.f0 r12 = r12.b
            r12.j(r5)
            com.moloco.sdk.service_locator.f r12 = com.moloco.sdk.service_locator.f.a
            kotlin.Lazy r12 = com.moloco.sdk.service_locator.f.e
            java.lang.Object r12 = r12.getValue()
            com.moloco.sdk.internal.services.init.j r12 = (com.moloco.sdk.internal.services.init.j) r12
            r12.d = r5
            com.moloco.sdk.internal.services.init.f r12 = r12.b
            kotlin.coroutines.CoroutineContext r13 = r12.b
            com.moloco.sdk.internal.services.init.h$b r2 = new com.moloco.sdk.internal.services.init.h$b
            r2.<init>(r12, r5)
            java.lang.Object r12 = defpackage.ki1.S(r13, r2, r0)
            java.lang.Object r13 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r12 != r13) goto La3
            goto La5
        La3:
            kotlin.Unit r12 = kotlin.Unit.a
        La5:
            java.lang.Object r13 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r12 != r13) goto Lac
            goto Lae
        Lac:
            kotlin.Unit r12 = kotlin.Unit.a
        Lae:
            java.lang.Object r13 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r12 != r13) goto Lb5
            goto Lb7
        Lb5:
            kotlin.Unit r12 = kotlin.Unit.a
        Lb7:
            if (r12 != r1) goto Lba
        Lb9:
            return r1
        Lba:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.publisher.Moloco.clearState$moloco_sdk_release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final String getAppKey$moloco_sdk_release() {
        MolocoInitParams molocoInitParams = initParams;
        if (molocoInitParams != null) {
            return molocoInitParams.getAppKey();
        }
        return null;
    }

    @NotNull
    public final Set<String> getFailedMediations$moloco_sdk_release() {
        return CollectionsKt.t0(_failedMediations);
    }

    @Nullable
    public final xh5 getInitJob() {
        return initJob;
    }

    @Nullable
    public final MolocoInitParams getInitParams() {
        return initParams;
    }

    @NotNull
    public final Map<String, List<MolocoInitializationListener>> getPendingInitByMediator$moloco_sdk_release() {
        return pendingInitByMediator;
    }

    public final void setInitJob(@Nullable xh5 xh5Var) {
        initJob = xh5Var;
    }

    public final void setInitParams(@Nullable MolocoInitParams molocoInitParams) {
        initParams = molocoInitParams;
    }

    public static /* synthetic */ void getInitJob$annotations() {
    }

    public static /* synthetic */ void getInitParams$annotations() {
    }

    public static /* synthetic */ void getPendingInitByMediator$moloco_sdk_release$annotations() {
    }

    public static /* synthetic */ void isInitialized$annotations() {
    }

    public static final void initialize(@NotNull MolocoInitParams molocoInitParams) {
        molocoInitParams.getClass();
        initialize$default(molocoInitParams, null, 2, null);
    }
}
