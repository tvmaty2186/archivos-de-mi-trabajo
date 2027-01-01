package com.newleaf.app.android.victor.hall.foryou.fragment;

import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.adapter.BaseForYouVideoListAdapter$NotifyType;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import defpackage.b46;
import defpackage.c04;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment$notifyItemLike$1", f = "ForYouNewFragment.kt", i = {}, l = {770}, m = "invokeSuspend", n = {}, nl = {777}, s = {}, v = 2)
final class ForYouNewFragment$notifyItemLike$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ boolean $isLike;
    int label;
    final /* synthetic */ ForYouNewFragment this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment$notifyItemLike$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment$notifyItemLike$1$2", f = "ForYouNewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ForYouNewFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ForYouNewFragment forYouNewFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = forYouNewFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            q adapter = ((c04) this.this$0.k()).u.getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeChanged(0, ((f) this.this$0.l()).f2054i.size(), BaseForYouVideoListAdapter$NotifyType.LIKE);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouNewFragment$notifyItemLike$1(ForYouNewFragment forYouNewFragment, String str, String str2, boolean z, Continuation<? super ForYouNewFragment$notifyItemLike$1> continuation) {
        super(2, continuation);
        this.this$0 = forYouNewFragment;
        this.$bookId = str;
        this.$chapterId = str2;
        this.$isLike = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouNewFragment$notifyItemLike$1(this.this$0, this.$bookId, this.$chapterId, this.$isLike, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouNewFragment$notifyItemLike$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            ObservableArrayList observableArrayList = ((f) this.this$0.l()).f2054i;
            String str = this.$bookId;
            String str2 = this.$chapterId;
            boolean z = this.$isLike;
            int size = observableArrayList.size();
            int i3 = 0;
            while (i3 < size) {
                T t = observableArrayList.get(i3);
                i3++;
                HallBookBean hallBookBean = (HallBookBean) t;
                if (Intrinsics.b(str, hallBookBean.getBook_id()) && Intrinsics.b(str2, hallBookBean.getChapter_id())) {
                    hallBookBean.set_like(z ? 1 : 0);
                    if (z) {
                        hallBookBean.setLike_count(hallBookBean.getLike_count() + 1);
                    } else {
                        hallBookBean.setLike_count(hallBookBean.getLike_count() - 1);
                    }
                }
            }
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
