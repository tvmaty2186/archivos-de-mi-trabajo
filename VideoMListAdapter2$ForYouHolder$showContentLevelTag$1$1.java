package com.newleaf.app.android.victor.hall.foryou.adapterMul;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import defpackage.j2b;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.adapterMul.VideoMListAdapter2$ForYouHolder$showContentLevelTag$1$1", f = "VideoMListAdapter2.kt", i = {}, l = {1596}, m = "invokeSuspend", n = {}, nl = {1597}, s = {}, v = 2)
final class VideoMListAdapter2$ForYouHolder$showContentLevelTag$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ KoreanRating $data;
    final /* synthetic */ HallBookBean $item;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMListAdapter2$ForYouHolder$showContentLevelTag$1$1(KoreanRating koreanRating, a aVar, HallBookBean hallBookBean, Continuation<? super VideoMListAdapter2$ForYouHolder$showContentLevelTag$1$1> continuation) {
        super(2, continuation);
        this.$data = koreanRating;
        this.this$0 = aVar;
        this.$item = hallBookBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoMListAdapter2$ForYouHolder$showContentLevelTag$1$1(this.$data, this.this$0, this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoMListAdapter2$ForYouHolder$showContentLevelTag$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            long gradeShowSecond = ((long) this.$data.getGradeShowSecond()) * 1000;
            this.label = 1;
            if (l8c.e(gradeShowSecond, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        KoLevelTagView koLevelTagView = this.this$0.m.z;
        koLevelTagView.getClass();
        koLevelTagView.setVisibility(8);
        this.this$0.t(this.$item);
        return Unit.a;
    }
}
