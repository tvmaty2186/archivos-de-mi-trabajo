package com.crazymaple.reelshort.comic.read.activity;

import com.crazymaple.reelshort.comic.read.bean.ComicRecord;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.google.gson.Gson;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.HeartBeatBean;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qc4;
import defpackage.qp;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel$heartbeat$2", f = "ComicViewModel.kt", i = {0}, l = {851}, m = "invokeSuspend", n = {"record"}, nl = {853}, s = {"L$0"}, v = 2)
final class ComicViewModel$heartbeat$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicViewModel$heartbeat$2(c cVar, Continuation<? super ComicViewModel$heartbeat$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComicViewModel$heartbeat$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicViewModel$heartbeat$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        BookChapterEntity bookChapterEntity;
        String json;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            BookChapterEntity bookChapterEntityK = this.this$0.k();
            if ((bookChapterEntityK == null || !bookChapterEntityK.isReadEnable()) && (bookChapterEntity = this.this$0.F) != null) {
                Gson gson = qc4.a;
                String chapter_id = bookChapterEntity.getChapter_id();
                if (chapter_id == null) {
                    chapter_id = "";
                }
                json = gson.toJson(new ComicRecord(chapter_id, this.this$0.G));
            } else {
                if (this.this$0.T().length() == 0) {
                    return Unit.a;
                }
                BookChapterEntity bookChapterEntityK2 = this.this$0.k();
                if (bookChapterEntityK2 != null && !bookChapterEntityK2.isAdultLeveAgree()) {
                    return Unit.a;
                }
                json = qc4.a.toJson(new ComicRecord(this.this$0.T(), this.this$0.U()));
            }
            String str = json;
            n3b n3bVarC = qp.c();
            n3bVarC.getClass();
            String strS = this.this$0.S();
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 1;
            obj = n3b.B(n3bVarC, strS, null, str, null, this, 10);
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
        if (baseResp != null) {
            if (!baseResp.isResponceOk()) {
                throw new ErrException("-5", baseResp.msg, null, 4, null);
            }
            l lVar = xxa.a;
            T t = baseResp.data;
            t.getClass();
            lVar.F0((HeartBeatBean) t);
        }
        return Unit.a;
    }
}
