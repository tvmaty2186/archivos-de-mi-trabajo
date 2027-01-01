package com.newleaf.app.android.victor;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.aa4;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.tt8;
import defpackage.ws1;
import defpackage.xh5;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.MainActivity$startPlayerStartupInitializer$1", f = "MainActivity.kt", i = {}, l = {TTAdConstant.VIDEO_URL_CODE}, m = "invokeSuspend", n = {}, nl = {TTAdConstant.VIDEO_COVER_URL_CODE}, s = {}, v = 2)
final class MainActivity$startPlayerStartupInitializer$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ xh5 $playerJob;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$startPlayerStartupInitializer$1(xh5 xh5Var, MainActivity mainActivity, Continuation<? super MainActivity$startPlayerStartupInitializer$1> continuation) {
        super(2, continuation);
        this.$playerJob = xh5Var;
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$startPlayerStartupInitializer$1(this.$playerJob, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainActivity$startPlayerStartupInitializer$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            this.label = 1;
            if (l8c.e(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        if (this.$playerJob.isActive()) {
            MainActivity mainActivity = this.this$0;
            boolean z = MainActivity.P;
            mainActivity.getClass();
            if (AppConfig.INSTANCE.getInitAliPlayerSDK() != 2) {
                aa4 aa4Var = tt8.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("AliYunSDK", Long.valueOf(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS));
                linkedHashMap.put("AliYunInit", "2");
                Unit unit = Unit.a;
                aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
            }
        }
        return Unit.a;
    }
}
