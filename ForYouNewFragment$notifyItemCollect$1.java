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
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment$notifyItemCollect$1", f = "ForYouNewFragment.kt", i = {0}, l = {740}, m = "invokeSuspend", n = {"splitString"}, nl = {748}, s = {"L$0"}, v = 2)
final class ForYouNewFragment$notifyItemCollect$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $eventMsg;
    final /* synthetic */ boolean $isCollect;
    Object L$0;
    int label;
    final /* synthetic */ ForYouNewFragment this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment$notifyItemCollect$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment$notifyItemCollect$1$3", f = "ForYouNewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ForYouNewFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ForYouNewFragment forYouNewFragment, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = forYouNewFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
                adapter.notifyItemRangeChanged(0, ((f) this.this$0.l()).f2054i.size(), BaseForYouVideoListAdapter$NotifyType.COLLECT);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouNewFragment$notifyItemCollect$1(String str, ForYouNewFragment forYouNewFragment, boolean z, Continuation<? super ForYouNewFragment$notifyItemCollect$1> continuation) {
        super(2, continuation);
        this.$eventMsg = str;
        this.this$0 = forYouNewFragment;
        this.$isCollect = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouNewFragment$notifyItemCollect$1(this.$eventMsg, this.this$0, this.$isCollect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouNewFragment$notifyItemCollect$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            String str = this.$eventMsg;
            if (str != null && str.length() != 0) {
                int i3 = 0;
                if (StringsKt.M(this.$eventMsg, ",", false)) {
                    List listSplit$default = StringsKt__StringsKt.split$default(this.$eventMsg, new String[]{","}, false, 0, 6, null);
                    ObservableArrayList observableArrayList = ((f) this.this$0.l()).f2054i;
                    boolean z = this.$isCollect;
                    int size = observableArrayList.size();
                    while (i3 < size) {
                        T t = observableArrayList.get(i3);
                        i3++;
                        HallBookBean hallBookBean = (HallBookBean) t;
                        Iterator it = listSplit$default.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.b((String) next, hallBookBean.getBook_id()));
                        if (((String) next) != null) {
                            hallBookBean.set_collect(z ? 1 : 0);
                            if (z) {
                                hallBookBean.setCollect_count(hallBookBean.getCollect_count() + 1);
                            } else {
                                hallBookBean.setCollect_count(hallBookBean.getCollect_count() - 1);
                            }
                        }
                    }
                } else {
                    ObservableArrayList observableArrayList2 = ((f) this.this$0.l()).f2054i;
                    String str2 = this.$eventMsg;
                    boolean z2 = this.$isCollect;
                    int size2 = observableArrayList2.size();
                    while (i3 < size2) {
                        T t2 = observableArrayList2.get(i3);
                        i3++;
                        HallBookBean hallBookBean2 = (HallBookBean) t2;
                        if (Intrinsics.b(str2, hallBookBean2.getBook_id())) {
                            hallBookBean2.set_collect(z2 ? 1 : 0);
                            if (z2) {
                                hallBookBean2.setCollect_count(hallBookBean2.getCollect_count() + 1);
                            } else {
                                hallBookBean2.setCollect_count(hallBookBean2.getCollect_count() - 1);
                            }
                        }
                    }
                }
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(",");
                this.label = 1;
                if (ki1.S(yg4Var, anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
