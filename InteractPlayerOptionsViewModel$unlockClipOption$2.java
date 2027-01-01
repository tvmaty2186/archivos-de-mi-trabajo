package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractPlayerOptionsViewModel$unlockClipOption$2", f = "InteractPlayerOptionsViewModel.kt", i = {1, 1}, l = {44, 92}, m = "invokeSuspend", n = {"ret", "$i$f$runOnMain"}, nl = {45, 95}, s = {"L$0", "I$0"}, v = 2)
final class InteractPlayerOptionsViewModel$unlockClipOption$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ int $card;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ String $clipId;
    final /* synthetic */ int $price;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ InteractPlayerOptionsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlayerOptionsViewModel$unlockClipOption$2(InteractPlayerOptionsViewModel interactPlayerOptionsViewModel, int i2, String str, String str2, String str3, int i3, Continuation<? super InteractPlayerOptionsViewModel$unlockClipOption$2> continuation) {
        super(2, continuation);
        this.this$0 = interactPlayerOptionsViewModel;
        this.$card = i2;
        this.$bookId = str;
        this.$chapterId = str2;
        this.$clipId = str3;
        this.$price = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractPlayerOptionsViewModel$unlockClipOption$2(this.this$0, this.$card, this.$bookId, this.$chapterId, this.$clipId, this.$price, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractPlayerOptionsViewModel$unlockClipOption$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
    
        if (defpackage.ki1.S(r1, r4, r11) == r0) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractPlayerOptionsViewModel$unlockClipOption$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
