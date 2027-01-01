package com.newleaf.app.android.victor.ad;

import android.app.Activity;
import android.os.Handler;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.manager.l;
import defpackage.ae;
import defpackage.j2b;
import defpackage.js1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.qg;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.AdmobAdManager$init$1", f = "AdmobAdManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {196}, m = "invokeSuspend", n = {"$this$launch", "$this$tryCatch_u24default$iv", "it", "initCompleted", "showErrMsg$iv", "$i$f$tryCatch", "$i$a$-tryCatch$default-AdmobAdManager$init$1$1", "initTimeoutMs"}, nl = {206}, s = {"L$0", "L$1", "L$4", "L$5", "I$0", "I$1", "I$2", "J$0"}, v = 2)
final class AdmobAdManager$init$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdmobAdManager$init$1(g gVar, Activity activity, Continuation<? super AdmobAdManager$init$1> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$context = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdmobAdManager$init$1 admobAdManager$init$1 = new AdmobAdManager$init$1(this.this$0, this.$context, continuation);
        admobAdManager$init$1.L$0 = obj;
        return admobAdManager$init$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdmobAdManager$init$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        g gVar;
        String group;
        Object objK;
        Activity activity;
        AtomicBoolean atomicBoolean;
        ArrayList<UserTestGroupInfo> test_group;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                g gVar2 = this.this$0;
                if (gVar2.g == gVar2.d) {
                    AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                    EmptyList emptyList = EmptyList.INSTANCE;
                    if (!emptyList.isEmpty()) {
                        RequestConfiguration requestConfigurationBuild = MobileAds.getRequestConfiguration().toBuilder().setTestDeviceIds(emptyList).build();
                        requestConfigurationBuild.getClass();
                        MobileAds.setRequestConfiguration(requestConfigurationBuild);
                        js1.q(emptyList.size(), "Admob test devices configured count=", "AdmobAdManager");
                    }
                    com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "sdk_init", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 67108862);
                    this.this$0.q = System.currentTimeMillis();
                    Lazy lazy = g.u;
                    rv.r("AdmobAdManager", "AdmobManager init");
                    DomainNameUtils.getInstance().excludeCNDomain();
                    gVar = this.this$0;
                    Activity activity2 = this.$context;
                    gVar.g = gVar.e;
                    l lVar = xxa.a;
                    int i3 = 0;
                    if (lVar.a()) {
                        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                        UserInfo userInfoB = lVar.B();
                        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                            int size = test_group.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    group = null;
                                    break;
                                }
                                UserTestGroupInfo userTestGroupInfo = test_group.get(i4);
                                i4++;
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (Intrinsics.b(userTestGroupInfo2.getName(), "AdDelayTime")) {
                                    group = userTestGroupInfo2.getGroup();
                                    break;
                                }
                            }
                        } else {
                            group = null;
                            break;
                        }
                        Long lW0 = group != null ? StringsKt.w0(group) : null;
                        long jLongValue = (lW0 != null ? lW0.longValue() : 5L) * 1000;
                        Lazy lazy2 = g.u;
                        AdmobAdManager$init$1$1$initResult$1 admobAdManager$init$1$1$initResult$1 = new AdmobAdManager$init$1$1$initResult$1(activity2, atomicBoolean2, gVar, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$2 = gVar;
                        this.L$3 = activity2;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$5 = atomicBoolean2;
                        this.I$0 = 1;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.J$0 = jLongValue;
                        this.label = 1;
                        objK = kotlinx.coroutines.c.k(jLongValue, admobAdManager$init$1$1$initResult$1, this);
                        if (objK == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        activity = activity2;
                        atomicBoolean = atomicBoolean2;
                    } else {
                        MobileAds.initialize(activity2.getApplicationContext(), new qg(i3, gVar, activity2));
                    }
                }
                return Unit.a;
            }
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = this.I$0;
            atomicBoolean = (AtomicBoolean) this.L$5;
            activity = (Activity) this.L$3;
            gVar = (g) this.L$2;
            kotlin.b.b(obj);
            objK = obj;
            if (((Unit) objK) == null && !atomicBoolean.get()) {
                Lazy lazy3 = g.u;
                com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "sdk_init_timeout", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 67108862);
            }
            Lazy lazy4 = g.u;
            gVar.getClass();
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler != null) {
                mainHandler.post(new ae(3, gVar, activity));
            }
        } catch (Exception e) {
            if (1 != 0) {
                e.printStackTrace();
            }
        }
        return Unit.a;
    }
}
