package com.newleaf.app.android.victor.hall.foryou.fragment;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment$notifyItemAdult$1", f = "ForYouNewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ForYouNewFragment$notifyItemAdult$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $adult;
    final /* synthetic */ String $bookId;
    int label;
    final /* synthetic */ ForYouNewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouNewFragment$notifyItemAdult$1(String str, ForYouNewFragment forYouNewFragment, Integer num, Continuation<? super ForYouNewFragment$notifyItemAdult$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.this$0 = forYouNewFragment;
        this.$adult = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouNewFragment$notifyItemAdult$1(this.$bookId, this.this$0, this.$adult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouNewFragment$notifyItemAdult$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        Object obj2 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        String str = this.$bookId;
        if (str != null && str.length() != 0) {
            ObservableArrayList observableArrayList = ((f) this.this$0.l()).f2054i;
            String str2 = this.$bookId;
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = observableArrayList.get(i2);
                i2++;
                if (Intrinsics.b(str2, ((HallBookBean) obj3).getBook_id())) {
                    obj2 = obj3;
                    break;
                }
            }
            HallBookBean hallBookBean = (HallBookBean) obj2;
            if (hallBookBean != null) {
                Integer num = this.$adult;
                StartPlay start_play = hallBookBean.getStart_play();
                if (start_play != null) {
                    start_play.setAdult_content_remind(num != null ? num.intValue() : 0);
                }
            }
        }
        return Unit.a;
    }
}
