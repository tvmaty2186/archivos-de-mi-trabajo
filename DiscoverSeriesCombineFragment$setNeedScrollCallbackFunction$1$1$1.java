package com.newleaf.app.android.victor.hall.discover.newhall;

import defpackage.m41;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1$1$1", f = "DiscoverSeriesCombineFragment.kt", i = {0, 1}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_MIDPOINT_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE}, m = "invokeSuspend", n = {"count", "count"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_THIRD_QUARTILE_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_UNMUTE_VALUE}, s = {"I$0", "I$0"}, v = 2)
public final class DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ m41 $channel;
    int I$0;
    int label;
    final /* synthetic */ DiscoverSeriesCombineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1$1$1(DiscoverSeriesCombineFragment discoverSeriesCombineFragment, m41 m41Var, Continuation<? super DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = discoverSeriesCombineFragment;
        this.$channel = m41Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1$1$1(this.this$0, this.$channel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (defpackage.l8c.e(50, r6) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r7.x(r3, r6) == r0) goto L21;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.b.b(r7)
            goto L57
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L19:
            int r1 = r6.I$0
            kotlin.b.b(r7)
            goto L44
        L1f:
            kotlin.b.b(r7)
            r7 = 0
            r1 = r7
        L24:
            com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment r7 = r6.this$0
            w7b r7 = r7.k()
            a04 r7 = (defpackage.a04) r7
            com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2 r7 = r7.s
            boolean r7 = r7.isComputingLayout()
            if (r7 == 0) goto L46
            r7 = 4
            if (r1 >= r7) goto L46
            r6.I$0 = r1
            r6.label = r3
            r4 = 50
            java.lang.Object r7 = defpackage.l8c.e(r4, r6)
            if (r7 != r0) goto L44
            goto L56
        L44:
            int r1 = r1 + r3
            goto L24
        L46:
            m41 r7 = r6.$channel
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r6.I$0 = r1
            r6.label = r2
            java.lang.Object r6 = r7.x(r3, r6)
            if (r6 != r0) goto L57
        L56:
            return r0
        L57:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
