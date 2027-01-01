package com.newleaf.app.android.victor.player.view;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.j2b;
import defpackage.m55;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerContainerView2$showRemindLayout$1$1$3", f = "PlayerContainerView2.kt", i = {}, l = {5478}, m = "invokeSuspend", n = {}, nl = {5479}, s = {}, v = 2)
final class PlayerContainerView2$showRemindLayout$1$1$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $llRemind;
    final /* synthetic */ PlayletEntity $this_apply;
    final /* synthetic */ TextView $tvRemind;
    int label;
    final /* synthetic */ PlayerContainerView2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2$showRemindLayout$1$1$3(PlayerContainerView2 playerContainerView2, PlayletEntity playletEntity, View view, TextView textView, Continuation<? super PlayerContainerView2$showRemindLayout$1$1$3> continuation) {
        super(2, continuation);
        this.this$0 = playerContainerView2;
        this.$this_apply = playletEntity;
        this.$llRemind = view;
        this.$tvRemind = textView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerView2$showRemindLayout$1$1$3(this.this$0, this.$this_apply, this.$llRemind, this.$tvRemind, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerView2$showRemindLayout$1$1$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            com.newleaf.app.android.victor.notice.c noticeSubscribeManager = this.this$0.getNoticeSubscribeManager();
            String book_id = this.$this_apply.getBook_id();
            this.label = 1;
            obj = noticeSubscribeManager.m(book_id, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            return Unit.a;
        }
        boolean zBooleanValue = bool.booleanValue();
        View view = this.$llRemind;
        if (view != null) {
            view.setSelected(zBooleanValue);
        }
        TextView textView = this.$tvRemind;
        if (textView != null) {
            textView.setText(this.this$0.getContext().getString(zBooleanValue ? R.string.notice_reserved : R.string.remind_me));
        }
        return Unit.a;
    }
}
