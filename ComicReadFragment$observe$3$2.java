package com.crazymaple.reelshort.comic.read.fragment;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.ag1;
import defpackage.b46;
import defpackage.cd1;
import defpackage.ed0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment$observe$3$2", f = "ComicReadFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {554}, m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "item$iv", "data", "$completion$iv", "$i$f$forEachIndexed", "index$iv", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "$i$a$-forEachIndexed-ComicReadFragment$observe$3$2$1", "$i$f$runOnMain"}, nl = {557}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
final class ComicReadFragment$observe$3$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Pair<Boolean, Integer> $it;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ ComicReadFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicReadFragment$observe$3$2(ComicReadFragment comicReadFragment, Pair<Boolean, Integer> pair, Continuation<? super ComicReadFragment$observe$3$2> continuation) {
        super(2, continuation);
        this.this$0 = comicReadFragment;
        this.$it = pair;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComicReadFragment$observe$3$2(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicReadFragment$observe$3$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            List listQ = this.this$0.z().Q();
            ComicReadFragment comicReadFragment = this.this$0;
            Pair<Boolean, Integer> pair = this.$it;
            int i3 = 0;
            for (Object obj2 : listQ) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                ed0 ed0Var = (ed0) obj2;
                if (ed0Var instanceof ag1) {
                    ag1 ag1Var = (ag1) ed0Var;
                    if (Intrinsics.b(ag1Var.f.getChapter_id(), comicReadFragment.z().T()) && ag1Var.g == pair.getSecond().intValue()) {
                        pa2 pa2Var = ow2.a;
                        yg4 yg4Var = b46.a;
                        ComicReadFragment$observe$3$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 comicReadFragment$observe$3$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new ComicReadFragment$observe$3$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(null, comicReadFragment, i3);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(listQ);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(ed0Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(this);
                        this.I$0 = 0;
                        this.I$1 = i4;
                        this.I$2 = i3;
                        this.I$3 = 0;
                        this.I$4 = 0;
                        this.label = 1;
                        if (ki1.S(yg4Var, comicReadFragment$observe$3$2$invokeSuspend$lambda$0$$inlined$runOnMain$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                i3 = i4;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        return Unit.a;
    }
}
