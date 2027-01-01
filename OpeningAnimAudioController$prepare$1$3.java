package com.newleaf.app.android.victor.player.opening;

import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.qf7;
import defpackage.rv;
import defpackage.u11;
import defpackage.ws1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.opening.OpeningAnimAudioController$prepare$1$3", f = "OpeningAnimAudioController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class OpeningAnimAudioController$prepare$1$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ int $myGeneration;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ com.newleaf.app.android.victor.interackPlayer.bgm.a $player;
    final /* synthetic */ qf7 $this_runCatching;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpeningAnimAudioController$prepare$1$3(int i2, qf7 qf7Var, com.newleaf.app.android.victor.interackPlayer.bgm.a aVar, String str, Function0<Unit> function0, Continuation<? super OpeningAnimAudioController$prepare$1$3> continuation) {
        super(2, continuation);
        this.$myGeneration = i2;
        this.$this_runCatching = qf7Var;
        this.$player = aVar;
        this.$filePath = str;
        this.$onError = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpeningAnimAudioController$prepare$1$3 openingAnimAudioController$prepare$1$3 = new OpeningAnimAudioController$prepare$1$3(this.$myGeneration, this.$this_runCatching, this.$player, this.$filePath, this.$onError, continuation);
        openingAnimAudioController$prepare$1$3.L$0 = obj;
        return openingAnimAudioController$prepare$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((OpeningAnimAudioController$prepare$1$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objH;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        int i2 = this.$myGeneration;
        qf7 qf7Var = this.$this_runCatching;
        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar = this.$player;
        String str = this.$filePath;
        try {
            px8 px8Var = Result.Companion;
            if (i2 == qf7Var.e && !qf7Var.d) {
                aVar.getClass();
                str.getClass();
                aVar.setDataSource(str);
                aVar.prepareAsync();
                objH = Result.m806constructorimpl(Unit.a);
                qf7 qf7Var2 = this.$this_runCatching;
                int i3 = this.$myGeneration;
                Function0<Unit> function0 = this.$onError;
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    rv.C("OpeningAnim", "audio setData failed: " + thM809exceptionOrNullimpl);
                    qf7Var2.a.post(new u11(i3, qf7Var2, function0, 15));
                }
                return Unit.a;
            }
            return Unit.a;
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
    }
}
