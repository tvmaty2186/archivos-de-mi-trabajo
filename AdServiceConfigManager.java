package com.cms.ad.sdk.serviceconfig;

import android.util.Log;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.net.NetManager;
import com.cms.ad.sdk.store.Settings;
import com.cms.ad.sdk.strategy.CoroutineResult;
import defpackage.aj1;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.yz0;
import defpackage.zi1;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\u0006J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@¢\u0006\u0004\b\n\u0010\u0006J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/AdServiceConfigManager;", "", "<init>", "()V", "", "getConfigType", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConfig", "Lzi1;", "Lcom/cms/ad/sdk/serviceconfig/ConfigInitResult;", "initConfigFromNetWork", "Lcom/cms/ad/sdk/api/AdError;", "initAdServiceConfig", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdServiceConfigManager {

    @NotNull
    private final String TAG = "AdServiceConfigManager";

    /* JADX INFO: renamed from: com.cms.ad.sdk.serviceconfig.AdServiceConfigManager$getConfigType$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.serviceconfig.AdServiceConfigManager", f = "AdServiceConfig.kt", i = {0, 0}, l = {740}, m = "getConfigType", n = {"it", "$i$a$-let-AdServiceConfigManager$getConfigType$2"}, nl = {741}, s = {"L$0", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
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
            return AdServiceConfigManager.this.getConfigType(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.serviceconfig.AdServiceConfigManager$initAdServiceConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.serviceconfig.AdServiceConfigManager", f = "AdServiceConfig.kt", i = {1, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5, 5, 5}, l = {800, EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_WIN_VALUE, 811, 814, 818, 820}, m = "initAdServiceConfig", n = {"data", "mustWaitNetwork", "data", "mustWaitNetwork", "data", "mustWaitNetwork", "data", "configDeferred", "mustWaitNetwork", "data", "configDeferred", "configResult", "mustWaitNetwork"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE, 808, 813, 818, 820, 821}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class C05921 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05921(Continuation<? super C05921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdServiceConfigManager.this.initAdServiceConfig(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.serviceconfig.AdServiceConfigManager$initConfigFromNetWork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.serviceconfig.AdServiceConfigManager", f = "AdServiceConfig.kt", i = {0}, l = {758}, m = "initConfigFromNetWork", n = {"deferred"}, nl = {759}, s = {"L$0"}, v = 2)
    public static final class C05931 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05931(Continuation<? super C05931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdServiceConfigManager.this.initConfigFromNetWork(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.serviceconfig.AdServiceConfigManager$initConfigFromNetWork$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.serviceconfig.AdServiceConfigManager$initConfigFromNetWork$2", f = "AdServiceConfig.kt", i = {}, l = {768}, m = "invokeSuspend", n = {}, nl = {769}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $configJson;
        final /* synthetic */ zi1 $deferred;
        int label;
        final /* synthetic */ AdServiceConfigManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, AdServiceConfigManager adServiceConfigManager, zi1 zi1Var, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$configJson = str;
            this.this$0 = adServiceConfigManager;
            this.$deferred = zi1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$configJson, this.this$0, this.$deferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    b.b(obj);
                    if (this.$configJson.length() > 0) {
                        Settings settings = Settings.INSTANCE;
                        String str = this.$configJson;
                        this.label = 1;
                        if (settings.saveConfig(str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        ((aj1) this.$deferred).e0(new ConfigInitResult(false, AdError.INSTANCE.create(Const.ErrorType.CONFIG_DATA_EMPTY)));
                    }
                    return Unit.a;
                }
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                Logger.Companion companion = Logger.INSTANCE;
                String tag = this.this$0.getTAG();
                if (AdSdkCoreKt.getDebugLog()) {
                    Log.i("CmsAdSdk_" + tag, " thread: " + Thread.currentThread().getName() + " 保存配置成功");
                }
                ((aj1) this.$deferred).e0(new ConfigInitResult(true, null, 2, null));
            } catch (Exception e) {
                Logger.Companion companion2 = Logger.INSTANCE;
                String tag2 = this.this$0.getTAG();
                if (AdSdkCoreKt.getDebugLog()) {
                    String strH = jl5.h("CmsAdSdk_", tag2);
                    StringBuilder sb = new StringBuilder(" thread: ");
                    StringBuilder sbK = yz0.k(' ', "保存配置失败: ", sb);
                    sbK.append(e.getMessage());
                    sb.append(sbK.toString());
                    Log.e(strH, sb.toString());
                }
                ((aj1) this.$deferred).e0(new ConfigInitResult(false, AdError.INSTANCE.create(Const.ErrorType.CONFIG_FAIL, e)));
            }
            return Unit.a;
        }
    }

    @Nullable
    public final Object getConfig(@NotNull Continuation<? super String> continuation) {
        return AdSdkCore.INSTANCE.getCmsSdkConfig() != null ? Settings.INSTANCE.getConfig(continuation) : "";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getConfigType(@NotNull Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object config = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(config);
            CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
            if (cmsSdkConfig == null) {
                return "";
            }
            Settings settings = Settings.INSTANCE;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(cmsSdkConfig);
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            config = settings.getConfig(anonymousClass1);
            if (config == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(config);
        }
        String str = (String) config;
        return str != null ? String.valueOf(new JSONObject(str).optInt("sdk_init_type")) : "";
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x013d  */
    /* JADX WARN: Code duplicated, block: B:60:0x015d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d7  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0181, code lost:
    
        if (r11 == r1) goto L70;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object initAdServiceConfig(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.cms.ad.sdk.api.AdError> r11) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.serviceconfig.AdServiceConfigManager.initAdServiceConfig(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object initConfigFromNetWork(@NotNull Continuation<? super zi1> continuation) {
        C05931 c05931;
        zi1 zi1Var;
        if (continuation instanceof C05931) {
            c05931 = (C05931) continuation;
            int i2 = c05931.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05931.label = i2 - Integer.MIN_VALUE;
            } else {
                c05931 = new C05931(continuation);
            }
        } else {
            c05931 = new C05931(continuation);
        }
        Object obj = c05931.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05931.label;
        if (i3 == 0) {
            b.b(obj);
            aj1 aj1Var = new aj1();
            NetManager netManager = NetManager.INSTANCE;
            c05931.L$0 = aj1Var;
            c05931.label = 1;
            Object configWithRetry = netManager.getConfigWithRetry(c05931);
            if (configWithRetry == coroutine_suspended) {
                return coroutine_suspended;
            }
            zi1Var = aj1Var;
            obj = configWithRetry;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zi1Var = (zi1) c05931.L$0;
            b.b(obj);
        }
        CoroutineResult coroutineResult = (CoroutineResult) obj;
        if (!(coroutineResult instanceof CoroutineResult.Success)) {
            if (coroutineResult instanceof CoroutineResult.Failure) {
                ((aj1) zi1Var).e0(new ConfigInitResult(false, ((CoroutineResult.Failure) coroutineResult).getAdError()));
            }
            return zi1Var;
        }
        Object data = ((CoroutineResult.Success) coroutineResult).getData();
        AdServiceConfig adServiceConfig = data instanceof AdServiceConfig ? (AdServiceConfig) data : null;
        if (adServiceConfig == null) {
            Boxing.boxBoolean(((aj1) zi1Var).e0(new ConfigInitResult(false, AdError.INSTANCE.create(Const.ErrorType.CONFIG_DATA_EMPTY))));
            return zi1Var;
        }
        String json = adServiceConfig.getJson();
        if (json == null) {
            json = "";
        }
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AnonymousClass2(json, this, zi1Var, null), 3);
        return zi1Var;
    }
}
