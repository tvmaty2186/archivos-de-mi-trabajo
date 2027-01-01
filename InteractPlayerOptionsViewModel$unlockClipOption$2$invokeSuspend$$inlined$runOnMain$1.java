package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractOptionInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.UnlockClipOptionBean;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.m55;
import defpackage.rea;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1", f = "InteractPlayerOptionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class InteractPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InteractPlayerOptionsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, InteractPlayerOptionsViewModel interactPlayerOptionsViewModel) {
        super(2, continuation);
        this.$ret$inlined = baseResp;
        this.this$0 = interactPlayerOptionsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InteractPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1 interactPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1 = new InteractPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$ret$inlined, this.this$0);
        interactPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return interactPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractPlayerOptionsViewModel$unlockClipOption$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        InteractClipEntity interactClipEntity;
        List<InteractOptionInfo> options;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        rea.j(((UnlockClipOptionBean) this.$ret$inlined.data).getErr_msg());
        a aVar = this.this$0.j;
        if (aVar != null && (interactClipEntity = aVar.t) != null && (options = ((UnlockClipOptionBean) this.$ret$inlined.data).getOptions()) != null) {
            interactClipEntity.setOptions(options);
        }
        throw new ErrException("-5", "", null, 4, null);
    }
}
