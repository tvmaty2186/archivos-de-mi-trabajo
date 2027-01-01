package com.newleaf.app.android.victor.share.ui;

import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.share.ui.CustomShareDialog$Companion$show$3", f = "CustomShareDialog.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, nl = {149}, s = {}, v = 2)
final class CustomShareDialog$Companion$show$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ShareReportParams $reportParams;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomShareDialog$Companion$show$3(ShareReportParams shareReportParams, Continuation<? super CustomShareDialog$Companion$show$3> continuation) {
        super(2, continuation);
        this.$reportParams = shareReportParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomShareDialog$Companion$show$3(this.$reportParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CustomShareDialog$Companion$show$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            gi1 gi1Var = (gi1) ji1.n(gi1.class);
            String bookId = this.$reportParams.getBookId();
            String chapterId = this.$reportParams.getChapterId();
            this.label = 1;
            if (gi1Var.j(bookId, chapterId, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
