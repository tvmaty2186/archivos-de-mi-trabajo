package com.newleaf.app.android.victor.common;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import defpackage.j2b;
import defpackage.l67;
import defpackage.m55;
import defpackage.os6;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.NoticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1", f = "NoticeManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NoticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public NoticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NoticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1 noticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1 = new NoticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1(continuation);
        noticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return noticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeManage$getNotice$3$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        l67 l67Var = d.c;
        if (l67Var != null) {
            Activity activityE = os6.a.e();
            if (activityE instanceof AppCompatActivity) {
                ((AppCompatActivity) activityE).getSupportFragmentManager().h0(l67Var);
            }
        }
        d.c = null;
        boolean z = d.a;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/ms/hall/actor/qry_new_remind", new NoticeManage$getNewDramaOnline$1(null), new NoticeManage$getNewDramaOnline$2(null));
        return Unit.a;
    }
}
