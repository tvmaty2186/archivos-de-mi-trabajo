package com.newleaf.app.android.victor.common;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import defpackage.abc;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.sy0;
import defpackage.tt8;
import defpackage.ws1;
import defpackage.wt8;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$3", f = "HeartBeatManager.kt", i = {0}, l = {PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED}, m = "invokeSuspend", n = {"$this$launch"}, nl = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, s = {"L$0"}, v = 2)
final class HeartBeatManager$startHeartBeat$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public HeartBeatManager$startHeartBeat$3(Continuation<? super HeartBeatManager$startHeartBeat$3> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HeartBeatManager$startHeartBeat$3 heartBeatManager$startHeartBeat$3 = new HeartBeatManager$startHeartBeat$3(continuation);
        heartBeatManager$startHeartBeat$3.L$0 = obj;
        return heartBeatManager$startHeartBeat$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HeartBeatManager$startHeartBeat$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0032 -> B:16:0x0035). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                if (abc.C(ws1Var) || c.f1924h) {
                    return Unit.a;
                }
                this.L$0 = ws1Var;
                this.label = 1;
                if (l8c.e(58000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
        } catch (Exception e) {
            e.toString();
        }
        wt8 wt8Var = (wt8) tt8.a.b;
        wt8Var.getClass();
        ExecutorService executorService = (ExecutorService) wt8Var.e;
        if (executorService != null) {
            executorService.execute(new sy0(wt8Var, 0, 4));
        }
        if (abc.C(ws1Var)) {
        }
        return Unit.a;
    }
}
