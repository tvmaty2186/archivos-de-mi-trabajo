package com.newleaf.app.android.victor.common;

import android.app.Activity;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import defpackage.j2b;
import defpackage.jna;
import defpackage.m55;
import defpackage.ws1;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.DialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1", f = "DialogManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context$inlined;
    final /* synthetic */ NoticeDetail $detail$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, Activity activity, NoticeDetail noticeDetail) {
        super(2, continuation);
        this.$context$inlined = activity;
        this.$detail$inlined = noticeDetail;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1 dialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1 = new DialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.$context$inlined, this.$detail$inlined);
        dialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return dialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DialogManagerImp$showDefaultDialog$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (!this.$context$inlined.isFinishing() && !this.$context$inlined.isDestroyed()) {
            WeakReference weakReference = com.newleaf.app.android.victor.dialog.g.q;
            jna.c0(this.$context$inlined, this.$detail$inlined);
            boolean z = d.a;
        }
        return Unit.a;
    }
}
