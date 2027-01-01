package com.newleaf.app.android.victor.hall.foryou.adapterMul;

import android.view.View;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.adapterMul.VideoMListAdapter2$ForYouHolder$showAiLevelTag$7", f = "VideoMListAdapter2.kt", i = {}, l = {1633}, m = "invokeSuspend", n = {}, nl = {1634}, s = {}, v = 2)
final class VideoMListAdapter2$ForYouHolder$showAiLevelTag$7 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $duration;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMListAdapter2$ForYouHolder$showAiLevelTag$7(int i2, a aVar, Continuation<? super VideoMListAdapter2$ForYouHolder$showAiLevelTag$7> continuation) {
        super(2, continuation);
        this.$duration = i2;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoMListAdapter2$ForYouHolder$showAiLevelTag$7(this.$duration, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoMListAdapter2$ForYouHolder$showAiLevelTag$7) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                b.b(obj);
                long j = ((long) this.$duration) * 1000;
                this.label = 1;
                if (l8c.e(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            a aVar = this.this$0;
            View view = aVar.x;
            aVar.w = view != null ? jr0.b(view) : null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
