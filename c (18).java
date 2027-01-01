package kotlinx.coroutines.flow.internal;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xh5;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ir3 {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ ws1 b;
    public final /* synthetic */ d c;
    public final /* synthetic */ ir3 d;

    public c(Ref$ObjectRef ref$ObjectRef, ws1 ws1Var, d dVar, ir3 ir3Var) {
        this.a = ref$ObjectRef;
        this.b = ws1Var;
        this.c = dVar;
        this.d = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, yt9] */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
        if (continuation instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) continuation;
            int i2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1.label = i2 - Integer.MIN_VALUE;
            } else {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
            }
        } else {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
        }
        Object obj2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            xh5 xh5Var = (xh5) this.a.element;
            if (xh5Var != null) {
                xh5Var.h(new ChildCancelledException());
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0 = this;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1 = obj;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$2 = xh5Var;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.label = 1;
                if (xh5Var.m0(channelFlowTransformLatest$flowCollect$3$1$emit$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1;
            this = (c) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0;
            kotlin.b.b(obj2);
        }
        this.a.element = ki1.C(this.b, null, CoroutineStart.UNDISPATCHED, new ChannelFlowTransformLatest$flowCollect$3$1$2(this.c, this.d, obj, null), 1);
        return Unit.a;
    }
}
