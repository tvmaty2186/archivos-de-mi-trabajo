package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.Cast;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.w65;
import defpackage.wz7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.PlayingDetailDesViewHolder$clickFollow$1", f = "PlayingDetailDesViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayingDetailDesViewHolder$clickFollow$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ w65 $binding;
    final /* synthetic */ Cast $cast;
    int label;
    final /* synthetic */ wz7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayingDetailDesViewHolder$clickFollow$1(Cast cast, wz7 wz7Var, w65 w65Var, Continuation<? super PlayingDetailDesViewHolder$clickFollow$1> continuation) {
        super(2, continuation);
        this.$cast = cast;
        this.this$0 = wz7Var;
        this.$binding = w65Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayingDetailDesViewHolder$clickFollow$1(this.$cast, this.this$0, this.$binding, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((PlayingDetailDesViewHolder$clickFollow$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        int iIs_follow = this.$cast.is_follow();
        Cast cast = this.$cast;
        if (iIs_follow == 0) {
            cast.set_follow(1);
        } else {
            cast.set_follow(0);
        }
        wz7 wz7Var = this.this$0;
        w65 w65Var = this.$binding;
        boolean z = this.$cast.is_follow() == 1;
        wz7Var.getClass();
        wz7.a(w65Var, z);
        rea.g(R.string.network_exception_des);
        return Unit.a;
    }
}
