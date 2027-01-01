package com.newleaf.app.android.victor.ad.cmsAd;

import android.app.Activity;
import android.app.Application;
import android.os.Process;
import com.cms.ad.sdk.api.AdmobRewardAdFastUnit;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.UserInfo;
import com.google.android.ump.ConsentDebugSettings;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.l;
import defpackage.bu8;
import defpackage.gc1;
import defpackage.gx;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.oz;
import defpackage.r32;
import defpackage.rv;
import defpackage.s2b;
import defpackage.wq8;
import defpackage.ws1;
import defpackage.xxa;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.cmsAd.RsAdManager$initCmsAdSdk$1", f = "RsAdManager.kt", i = {0, 0}, l = {344}, m = "invokeSuspend", n = {"deviceIds", "umpDeviceId"}, nl = {345}, s = {"L$0", "L$1"}, v = 2)
final class RsAdManager$initCmsAdSdk$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RsAdManager$initCmsAdSdk$1(Activity activity, Continuation<? super RsAdManager$initCmsAdSdk$1> continuation) {
        super(2, continuation);
        this.$context = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RsAdManager$initCmsAdSdk$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RsAdManager$initCmsAdSdk$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<String> list;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        Object obj2 = null;
        if (i2 == 0) {
            kotlin.b.b(obj);
            rv.S("RsAdManager", "init cms");
            AdFromChannel adFromChannel = c.a;
            Lazy lazy = s2b.a;
            if (!s2b.p(3)) {
                CmsAdSdk.INSTANCE.registerLoadInfo(EmptyList.INSTANCE, new b());
            }
            CmsAdSdk.INSTANCE.configUpdate(new gc1(16));
            Const.UserType userTypeE = c.e();
            userTypeE.getClass();
            c.e = userTypeE;
            EmptyList emptyList = EmptyList.INSTANCE;
            Activity activity = this.$context;
            for (Object obj3 : emptyList) {
                if (new ConsentDebugSettings.Builder(activity).addTestDeviceHashedId((String) obj3).build().isTestDevice()) {
                    obj2 = obj3;
                    break;
                }
            }
            String str = (String) obj2;
            if (str != null) {
                CmsAdSdk.INSTANCE.openUmpTest(this.$context, str);
            }
            l lVar = xxa.a;
            this.L$0 = emptyList;
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 1;
            Object objF = lVar.f(this);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = emptyList;
            obj = objF;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = (List) this.L$0;
            kotlin.b.b(obj);
        }
        CmsAdSdk.Companion companion = CmsAdSdk.INSTANCE;
        Application application = this.$context.getApplication();
        application.getClass();
        CmsSdkConfig cmsSdkConfig = new CmsSdkConfig();
        AdFromChannel adFromChannel2 = c.a;
        cmsSdkConfig.setAppId("20002");
        cmsSdkConfig.setUserInfo(new UserInfo(xxa.a.A(), c.e));
        cmsSdkConfig.setTestDeviceIds(list);
        cmsSdkConfig.setMaxSdkKey("AGASBVugtENsQAVi-STTBmB9Khvqgq9s4JJFqBxhPJXrT2XSU5xfr7qApi-UW8KbSdsGqnyE5U3ZWb0_gyfW3T");
        cmsSdkConfig.setProcessId(String.valueOf(Process.myPid()));
        cmsSdkConfig.setAdmobChannelInitTimeOut(Boxing.boxInt(15));
        cmsSdkConfig.setAdmobRewardAdFastUnit(new AdmobRewardAdFastUnit("ca-app-pub-8061354412279216/5187885676", Const.Admob.REWARD_FAST_KEY, Const.Admob.REWARD_FAST_VALUE));
        cmsSdkConfig.setAppChannelId(AppConstants.CHANNEL_ID);
        cmsSdkConfig.setInstallId(bu8.a());
        cmsSdkConfig.setActivateId(lt8.a.l);
        cmsSdkConfig.setAdId((String) obj);
        cmsSdkConfig.setAndroidId(gx.g());
        cmsSdkConfig.setLang(r32.s());
        cmsSdkConfig.setAppDeviceId(gx.g());
        cmsSdkConfig.setAppVersion(gx.f());
        cmsSdkConfig.setApiVersion(AppConstants.API_VERSION);
        cmsSdkConfig.setDebugLog(Boxing.boxBoolean(false));
        cmsSdkConfig.setRequestHostType(Const.RequestHostType.RELEASE);
        cmsSdkConfig.setUseUmpForInit(false);
        cmsSdkConfig.setMetaS2sTestMode(false);
        cmsSdkConfig.setMainActivitySimpleName(wq8.a(MainActivity.class).getSimpleName());
        cmsSdkConfig.setAutoLoadAdTypes(oz.Q(new Const.AdType[]{Const.AdType.REWARD, Const.AdType.SPLASH, Const.AdType.SPLASH_FULL_SCREEN}));
        Unit unit = Unit.a;
        companion.init(application, cmsSdkConfig, new a(this.$context));
        return Unit.a;
    }
}
