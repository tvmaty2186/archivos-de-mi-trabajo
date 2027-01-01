package com.newleaf.app.android.victor.share.ui;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.ap3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.share.ui.CustomShareDialog$shareEpisodesReport$1", f = "CustomShareDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CustomShareDialog$shareEpisodesReport$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public CustomShareDialog$shareEpisodesReport$1(Continuation<? super CustomShareDialog$shareEpisodesReport$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CustomShareDialog$shareEpisodesReport$1 customShareDialog$shareEpisodesReport$1 = new CustomShareDialog$shareEpisodesReport$1(continuation);
        customShareDialog$shareEpisodesReport$1.L$0 = obj;
        return customShareDialog$shareEpisodesReport$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((CustomShareDialog$shareEpisodesReport$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
        if (firebaseCrashlyticsC != null) {
            firebaseCrashlyticsC.recordException(errException);
        }
        return Unit.a;
    }
}
