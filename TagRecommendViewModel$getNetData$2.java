package com.newleaf.app.android.victor.player.dialog.beforeComplete;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendViewModel$getNetData$2", f = "TagRecommendViewModel.kt", i = {1}, l = {67, 69}, m = "invokeSuspend", n = {"ret"}, nl = {68, 82}, s = {"L$0"}, v = 2)
final class TagRecommendViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $excludeBookId;
    final /* synthetic */ String $tagId;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendViewModel$getNetData$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendViewModel$getNetData$2$1", f = "TagRecommendViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<ItemPageList> $ret;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, BaseResp<ItemPageList> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
            this.$ret = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$ret, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<HallBookBean> books;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.this$0.f2206i = false;
            ItemPageList itemPageList = this.$ret.data;
            if (itemPageList != null && (books = itemPageList.getBooks()) != null) {
                this.this$0.f2205h.setNewData(books);
            }
            boolean zIsEmpty = this.this$0.f2205h.isEmpty();
            a aVar = this.this$0;
            if (zIsEmpty) {
                aVar.g.setValue(UIStatus.STATE_EMPTY_DATA);
            } else {
                aVar.g.setValue(UIStatus.STATE_HIDE_LOADING);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagRecommendViewModel$getNetData$2(String str, String str2, a aVar, Continuation<? super TagRecommendViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.$tagId = str;
        this.$excludeBookId = str2;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TagRecommendViewModel$getNetData$2(this.$tagId, this.$excludeBookId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((TagRecommendViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        if (defpackage.ki1.S(r1, r4, r7) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L57
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L35
        L21:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            java.lang.String r1 = r7.$tagId
            java.lang.String r5 = r7.$excludeBookId
            r7.label = r4
            java.lang.Object r8 = r8.t0(r1, r5, r7)
            if (r8 != r0) goto L35
            goto L56
        L35:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            boolean r1 = r8.isSuccess()
            if (r1 == 0) goto L5a
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendViewModel$getNetData$2$1 r4 = new com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendViewModel$getNetData$2$1
            com.newleaf.app.android.victor.player.dialog.beforeComplete.a r5 = r7.this$0
            r4.<init>(r5, r8, r2)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r1, r4, r7)
            if (r7 != r0) goto L57
        L56:
            return r0
        L57:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L5a:
            com.newleaf.app.android.victor.player.dialog.beforeComplete.a r7 = r7.this$0
            r0 = 0
            r7.f2206i = r0
            com.newleaf.app.android.victor.net.exception.ErrException r1 = new com.newleaf.app.android.victor.net.exception.ErrException
            java.lang.String r3 = r8.msg
            r5 = 4
            r6 = 0
            java.lang.String r2 = "-5"
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
