package com.newleaf.app.android.victor.library.fragment;

import android.text.TextUtils;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import defpackage.z04;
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
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment$notifyItemCollect$1", f = "NewHistoryViewAllFragment.kt", i = {0}, l = {701}, m = "invokeSuspend", n = {"splitString"}, nl = {709}, s = {"L$0"}, v = 2)
final class NewHistoryViewAllFragment$notifyItemCollect$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $eventMsg;
    final /* synthetic */ boolean $isCollect;
    Object L$0;
    int label;
    final /* synthetic */ NewHistoryViewAllFragment this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment$notifyItemCollect$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment$notifyItemCollect$1$3", f = "NewHistoryViewAllFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NewHistoryViewAllFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(NewHistoryViewAllFragment newHistoryViewAllFragment, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = newHistoryViewAllFragment;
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
            q adapter = ((z04) this.this$0.k()).r.getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeChanged(0, ((com.newleaf.app.android.victor.library.viewmodel.a) this.this$0.l()).g.size(), "");
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewHistoryViewAllFragment$notifyItemCollect$1(String str, NewHistoryViewAllFragment newHistoryViewAllFragment, boolean z, Continuation<? super NewHistoryViewAllFragment$notifyItemCollect$1> continuation) {
        super(2, continuation);
        this.$eventMsg = str;
        this.this$0 = newHistoryViewAllFragment;
        this.$isCollect = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewHistoryViewAllFragment$notifyItemCollect$1(this.$eventMsg, this.this$0, this.$isCollect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NewHistoryViewAllFragment$notifyItemCollect$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
                    ObservableArrayList observableArrayList = ((com.newleaf.app.android.victor.library.viewmodel.a) this.this$0.l()).g;
                    boolean z = this.$isCollect;
                    int size = observableArrayList.size();
                    while (i3 < size) {
                        T t = observableArrayList.get(i3);
                        i3++;
                        if (t instanceof LibraryBookBean) {
                            Iterator it = listSplit$default.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!TextUtils.equals((String) next, ((LibraryBookBean) t).getBook_id()));
                            if (((String) next) != null) {
                                ((LibraryBookBean) t).setCollect(z);
                            }
                        }
                    }
                } else {
                    ObservableArrayList observableArrayList2 = ((com.newleaf.app.android.victor.library.viewmodel.a) this.this$0.l()).g;
                    String str2 = this.$eventMsg;
                    boolean z2 = this.$isCollect;
                    int size2 = observableArrayList2.size();
                    while (i3 < size2) {
                        T t2 = observableArrayList2.get(i3);
                        i3++;
                        if (t2 instanceof LibraryBookBean) {
                            LibraryBookBean libraryBookBean = (LibraryBookBean) t2;
                            if (TextUtils.equals(str2, libraryBookBean.getBook_id())) {
                                libraryBookBean.setCollect(z2);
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
