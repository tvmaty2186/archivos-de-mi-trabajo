package com.newleaf.app.android.victor.profile.autounlock;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.AutoUnlockResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o60;
import defpackage.r60;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1", f = "AutoUnlockListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class AutoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AutoUnlockResp $data$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ r60 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, r60 r60Var, AutoUnlockResp autoUnlockResp) {
        super(2, continuation);
        this.this$0 = r60Var;
        this.$data$inlined = autoUnlockResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AutoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1 autoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1 = new AutoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$data$inlined);
        autoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return autoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AutoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.f4016h.setValue(UIStatus.STATE_HIDE_LOADING);
        Integer episode = this.$data$inlined.getEpisode();
        if (episode != null) {
            Boxing.boxBoolean(this.this$0.g.add(new o60(1, episode.intValue())));
        }
        Integer novel = this.$data$inlined.getNovel();
        if (novel != null) {
            Boxing.boxBoolean(this.this$0.g.add(new o60(4, novel.intValue())));
        }
        Integer comic = this.$data$inlined.getComic();
        if (comic != null) {
            this.this$0.g.add(new o60(3, comic.intValue()));
        }
        return Unit.a;
    }
}
