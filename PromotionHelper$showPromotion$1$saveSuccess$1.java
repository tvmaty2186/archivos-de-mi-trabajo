package com.newleaf.app.android.victor.hall.foryou.manage;

import com.newleaf.app.android.victor.database.VideoChapterAdDaoRepository;
import com.newleaf.app.android.victor.database.VideoChapterAdEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)J"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.manage.PromotionHelper$showPromotion$1$saveSuccess$1", f = "PromotionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PromotionHelper$showPromotion$1$saveSuccess$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Long>, Object> {
    final /* synthetic */ String $chapterId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionHelper$showPromotion$1$saveSuccess$1(String str, Continuation<? super PromotionHelper$showPromotion$1$saveSuccess$1> continuation) {
        super(2, continuation);
        this.$chapterId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PromotionHelper$showPromotion$1$saveSuccess$1(this.$chapterId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Long> continuation) {
        return ((PromotionHelper$showPromotion$1$saveSuccess$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        VideoChapterAdEntity videoChapterAdEntity = new VideoChapterAdEntity();
        String str = this.$chapterId;
        videoChapterAdEntity.setKey(xxa.a.z() + str);
        videoChapterAdEntity.setChapterId(str);
        videoChapterAdEntity.setShowTime(System.currentTimeMillis());
        return Boxing.boxLong(VideoChapterAdDaoRepository.INSTANCE.getInstance().insertOrReplace(videoChapterAdEntity));
    }
}
