package com.newleaf.app.android.victor.util;

import com.google.gson.Gson;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.SplashConfigBean;
import defpackage.ex0;
import defpackage.g58;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.jd7;
import defpackage.ji1;
import defpackage.m55;
import defpackage.mu8;
import defpackage.op0;
import defpackage.ou8;
import defpackage.ow8;
import defpackage.qc4;
import defpackage.qy9;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$requestSplashScreenConfig$1", f = "CommonNetWorkUtils.kt", i = {0}, l = {480}, m = "invokeSuspend", n = {"$this$simpleLaunch"}, nl = {479}, s = {"L$0"}, v = 2)
final class CommonNetWorkUtils$requestSplashScreenConfig$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public CommonNetWorkUtils$requestSplashScreenConfig$1(Continuation<? super CommonNetWorkUtils$requestSplashScreenConfig$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommonNetWorkUtils$requestSplashScreenConfig$1 commonNetWorkUtils$requestSplashScreenConfig$1 = new CommonNetWorkUtils$requestSplashScreenConfig$1(continuation);
        commonNetWorkUtils$requestSplashScreenConfig$1.L$0 = obj;
        return commonNetWorkUtils$requestSplashScreenConfig$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$requestSplashScreenConfig$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String resourcesUrl;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            gi1 gi1Var = (gi1) ji1.n(gi1.class);
            this.L$0 = ws1Var;
            this.label = 1;
            obj = gi1Var.w(this);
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
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp.isSuccess()) {
            try {
                T t = baseResp.data;
                String str = "";
                if (t == 0 || (resourcesUrl = ((SplashConfigBean) t).getResourcesUrl()) == null || resourcesUrl.length() == 0) {
                    g gVar = g.a;
                    g.t0("");
                    Boxing.boxBoolean(ex0.b(ex0.f().getAbsolutePath()));
                } else {
                    g gVar2 = g.a;
                    String strZ = g.z();
                    if (strZ.length() == 0) {
                        T t2 = baseResp.data;
                        t2.getClass();
                        SplashConfigBean splashConfigBean = (SplashConfigBean) t2;
                        mu8 mu8Var = new mu8();
                        String resourcesUrl2 = splashConfigBean.getResourcesUrl();
                        Lazy lazy = qy9.a;
                        if (resourcesUrl2 != null) {
                            str = resourcesUrl2;
                        }
                        mu8Var.h(str);
                        mu8Var.d();
                        ou8 ou8VarB = mu8Var.b();
                        jd7 jd7Var = ow8.a;
                        ow8.b(ou8VarB, null, new op0(splashConfigBean, 14), 6);
                        String json = qc4.a.toJson(baseResp.data);
                        json.getClass();
                        g.t0(json);
                    } else {
                        Gson gson = qc4.a;
                        SplashConfigBean splashConfigBean2 = (SplashConfigBean) gson.fromJson(strZ, SplashConfigBean.class);
                        if (!Intrinsics.b(splashConfigBean2.getId(), ((SplashConfigBean) baseResp.data).getId())) {
                            String id = splashConfigBean2.getId();
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var.c().t(g.x(id));
                            g58 g58Var2 = g.b;
                            if (g58Var2 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var2.c().t(g.y(id));
                            T t3 = baseResp.data;
                            t3.getClass();
                            SplashConfigBean splashConfigBean3 = (SplashConfigBean) t3;
                            mu8 mu8Var2 = new mu8();
                            String resourcesUrl3 = splashConfigBean3.getResourcesUrl();
                            Lazy lazy2 = qy9.a;
                            if (resourcesUrl3 != null) {
                                str = resourcesUrl3;
                            }
                            mu8Var2.h(str);
                            mu8Var2.d();
                            ou8 ou8VarB2 = mu8Var2.b();
                            jd7 jd7Var2 = ow8.a;
                            ow8.b(ou8VarB2, null, new op0(splashConfigBean3, 14), 6);
                            String json2 = gson.toJson(baseResp.data);
                            json2.getClass();
                            g.t0(json2);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return Unit.a;
    }
}
