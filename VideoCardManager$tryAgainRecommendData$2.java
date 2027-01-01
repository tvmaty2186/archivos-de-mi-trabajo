package com.newleaf.app.android.victor.player.ad;

import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.net.HttpException;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.u3b;
import defpackage.u44;
import defpackage.ws1;
import defpackage.yg4;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainRecommendData$2", f = "VideoCardManager.kt", i = {1, 1, 1, 1, 1, 1}, l = {1546, 1755}, m = "invokeSuspend", n = {"ret", "json", "data", "item", "playerUrl", "$i$f$runOnMain"}, nl = {1553, 1758}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
final class VideoCardManager$tryAgainRecommendData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ u3b $cacheData;
    final /* synthetic */ u44 $onSuccess;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardManager$tryAgainRecommendData$2(u3b u3bVar, d dVar, String str, u44 u44Var, Continuation<? super VideoCardManager$tryAgainRecommendData$2> continuation) {
        super(2, continuation);
        this.$cacheData = u3bVar;
        this.this$0 = dVar;
        this.$bookId = str;
        this.$onSuccess = u44Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCardManager$tryAgainRecommendData$2(this.$cacheData, this.this$0, this.$bookId, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoCardManager$tryAgainRecommendData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws HttpException {
        JsonObject card_data;
        List<HallBookBean> book_list;
        RecommendVideoCardData recommendVideoCardData;
        BaseResp baseResp;
        int size;
        AppCompatActivity appCompatActivity;
        HallBookBean hallBookBean;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            VideoCardManager$tryAgainRecommendData$2$ret$1 videoCardManager$tryAgainRecommendData$2$ret$1 = new VideoCardManager$tryAgainRecommendData$2$ret$1(this.$bookId, this.$cacheData, this.this$0, null);
            this.label = 1;
            obj = kotlinx.coroutines.c.k(3000L, videoCardManager$tryAgainRecommendData$2$ret$1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            kotlin.b.b(obj);
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            recommendVideoCardData = (RecommendVideoCardData) this.L$2;
            baseResp = (BaseResp) this.L$0;
            kotlin.b.b(obj);
        }
        size = recommendVideoCardData.getBook_list().size();
        for (int i3 = 1; i3 < size; i3++) {
            appCompatActivity = this.this$0.g;
            if (appCompatActivity != null && (hallBookBean = (HallBookBean) CollectionsKt.R(i3, recommendVideoCardData.getBook_list())) != null) {
                d dVar = this.this$0;
                u3b u3bVar = this.$cacheData;
                T t = baseResp.data;
                t.getClass();
                dVar.h(appCompatActivity, hallBookBean, u3bVar, ((VideoCardData) t).getRequest_delay_seconds());
            }
        }
        return Unit.a;
        BaseResp baseResp2 = (BaseResp) obj;
        if (baseResp2 == null || !baseResp2.isResponceOk()) {
            throw new HttpException("data is error");
        }
        VideoCardData videoCardData = (VideoCardData) baseResp2.data;
        if (videoCardData == null || (card_data = videoCardData.getCard_data()) == null) {
            throw new HttpException("data is error");
        }
        RecommendVideoCardData recommendVideoCardData2 = (RecommendVideoCardData) qc4.a.fromJson((JsonElement) card_data, RecommendVideoCardData.class);
        if (recommendVideoCardData2 == null || (book_list = recommendVideoCardData2.getBook_list()) == null || book_list.isEmpty()) {
            throw new HttpException("data is error");
        }
        u3b u3bVar2 = this.$cacheData;
        u3bVar2.a = (VideoCardData) baseResp2.data;
        u3bVar2.c = false;
        HallBookBean hallBookBean2 = (HallBookBean) CollectionsKt.P(recommendVideoCardData2.getBook_list());
        this.this$0.getClass();
        String strO = d.o(hallBookBean2);
        u44 u44Var = this.$onSuccess;
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a;
        VideoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1 videoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1 = new VideoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1(null, u44Var, hallBookBean2, strO, baseResp2);
        this.L$0 = baseResp2;
        this.L$1 = SpillingKt.nullOutSpilledVariable(card_data);
        this.L$2 = recommendVideoCardData2;
        this.L$3 = SpillingKt.nullOutSpilledVariable(hallBookBean2);
        this.L$4 = SpillingKt.nullOutSpilledVariable(strO);
        this.I$0 = 0;
        this.label = 2;
        if (ki1.S(yg4Var, videoCardManager$tryAgainRecommendData$2$invokeSuspend$$inlined$runOnMain$1, this) != coroutine_suspended) {
            recommendVideoCardData = recommendVideoCardData2;
            baseResp = baseResp2;
            size = recommendVideoCardData.getBook_list().size();
            while (i3 < size) {
                appCompatActivity = this.this$0.g;
                if (appCompatActivity != null) {
                    d dVar2 = this.this$0;
                    u3b u3bVar3 = this.$cacheData;
                    T t2 = baseResp.data;
                    t2.getClass();
                    dVar2.h(appCompatActivity, hallBookBean, u3bVar3, ((VideoCardData) t2).getRequest_delay_seconds());
                }
            }
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
