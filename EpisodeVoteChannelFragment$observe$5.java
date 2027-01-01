package com.newleaf.app.android.victor.common.vote.v2;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.BookVoteBean;
import com.newleaf.app.android.victor.common.vote.CloseVotePopup;
import com.newleaf.app.android.victor.common.vote.CurVoteCountView;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.MyVotes;
import com.newleaf.app.android.victor.common.vote.PreviousWinsResultPop;
import com.newleaf.app.android.victor.common.vote.PreviousWinsTopBean;
import com.newleaf.app.android.victor.common.vote.VoteCountDownText;
import com.newleaf.app.android.victor.common.vote.VoteExpiredPopup;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.bjb;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.ejb;
import defpackage.goa;
import defpackage.h6a;
import defpackage.j2b;
import defpackage.kg8;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mjb;
import defpackage.mr6;
import defpackage.oa3;
import defpackage.oz3;
import defpackage.p57;
import defpackage.pa3;
import defpackage.qo2;
import defpackage.qr5;
import defpackage.tx1;
import defpackage.ux1;
import defpackage.w34;
import defpackage.w71;
import defpackage.ws1;
import defpackage.wx1;
import defpackage.x94;
import defpackage.yi0;
import defpackage.z69;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EpisodeVoteChannelFragment$observe$5 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EpisodeVoteChannelFragment this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {861}, m = "invokeSuspend", n = {}, nl = {889}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {862}, m = "invokeSuspend", n = {}, nl = {888}, s = {}, v = 2)
        public static final class C03721 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lh6a;", "tabItems", "", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 3, 0})
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$1$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03731 extends SuspendLambda implements Function2<List<? extends h6a>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03731(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03731> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03731 c03731 = new C03731(this.this$0, continuation);
                    c03731.L$0 = obj;
                    return c03731;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(List<h6a> list, Continuation<? super Unit> continuation) {
                    return ((C03731) create(list, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    h6a h6aVar;
                    List list = (List) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    if (list.isEmpty()) {
                        this.this$0.Q(false);
                        XSlidingTabLayout2 xSlidingTabLayout2 = ((oz3) this.this$0.k()).C;
                        xSlidingTabLayout2.getClass();
                        xSlidingTabLayout2.setVisibility(4);
                        Object parent = ((oz3) this.this$0.k()).C.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        if (view != null) {
                            view.setTouchDelegate(null);
                        }
                    } else {
                        this.this$0.Q(list.size() == 1 && (h6aVar = (h6a) CollectionsKt.firstOrNull(list)) != null && h6aVar.a == 2);
                        XSlidingTabLayout2 xSlidingTabLayout3 = ((oz3) this.this$0.k()).C;
                        xSlidingTabLayout3.getClass();
                        xSlidingTabLayout3.setVisibility(0);
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((h6a) it.next()).b);
                        }
                        ((oz3) this.this$0.k()).C.g(((oz3) this.this$0.k()).M, arrayList, new yi0(this.this$0, list));
                        Arguments arguments = ((c) this.this$0.l()).f1943i;
                        if (arguments != null && arguments.getPageType() == 1) {
                            Arguments arguments2 = ((c) this.this$0.l()).f1943i;
                            int selectTab = arguments2 != null ? arguments2.getSelectTab() : 0;
                            if (((oz3) this.this$0.k()).M.getCurrentItem() != selectTab && selectTab >= 0 && selectTab < list.size()) {
                                ((oz3) this.this$0.k()).M.d(selectTab, false);
                            }
                        }
                        EpisodeVoteChannelFragment episodeVoteChannelFragment = this.this$0;
                        ((oz3) episodeVoteChannelFragment.k()).C.post(new qo2(episodeVoteChannelFragment, 10));
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03721(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03721> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03721(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((C03721) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).l;
                    C03731 c03731 = new C03731(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03731, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                C03721 c03721 = new C03721(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, c03721, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$11, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$11", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {1016}, m = "invokeSuspend", n = {}, nl = {1030}, s = {}, v = 2)
    public static final class AnonymousClass11 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$11$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$11$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {1017}, m = "invokeSuspend", n = {}, nl = {1029}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$11$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/common/vote/BookVoteBean;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$11$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03751 extends SuspendLambda implements Function2<BookVoteBean, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03751(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03751> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03751 c03751 = new C03751(this.this$0, continuation);
                    c03751.L$0 = obj;
                    return c03751;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(BookVoteBean bookVoteBean, Continuation<? super Unit> continuation) {
                    return ((C03751) create(bookVoteBean, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    BookVoteBean bookVoteBean = (BookVoteBean) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    ((bjb) this.this$0.j.getValue()).g = bookVoteBean;
                    w childFragmentManager = this.this$0.getChildFragmentManager();
                    childFragmentManager.getClass();
                    oa3 oa3Var = new oa3(this.this$0, 6);
                    EpisodeVoteDialog episodeVoteDialog = new EpisodeVoteDialog();
                    Bundle bundle = new Bundle();
                    Arguments arguments = new Arguments(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
                    oa3Var.invoke(arguments);
                    Unit unit = Unit.a;
                    bundle.putParcelable("argument_extra", arguments);
                    episodeVoteDialog.setArguments(bundle);
                    episodeVoteDialog.D(childFragmentManager);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).z;
                    C03751 c03751 = new C03751(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03751, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass11(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$12", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {1032}, m = "invokeSuspend", n = {}, nl = {1063}, s = {}, v = 2)
    public static final class AnonymousClass12 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$12$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$12$1", f = "EpisodeVoteChannelFragment.kt", i = {0}, l = {1033}, m = "invokeSuspend", n = {"$this$repeatOnLifecycle"}, nl = {1062}, s = {"L$0"}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$12$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "myVotes", "Lcom/newleaf/app/android/victor/common/vote/MyVotes;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$12$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03761 extends SuspendLambda implements Function2<MyVotes, Continuation<? super Unit>, Object> {
                final /* synthetic */ ws1 $$this$repeatOnLifecycle;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03761(EpisodeVoteChannelFragment episodeVoteChannelFragment, ws1 ws1Var, Continuation<? super C03761> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                    this.$$this$repeatOnLifecycle = ws1Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03761 c03761 = new C03761(this.this$0, this.$$this$repeatOnLifecycle, continuation);
                    c03761.L$0 = obj;
                    return c03761;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(MyVotes myVotes, Continuation<? super Unit> continuation) {
                    return ((C03761) create(myVotes, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    MyVotes myVotes = (MyVotes) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    EpisodeVoteChannelFragment episodeVoteChannelFragment = this.this$0;
                    if (episodeVoteChannelFragment.m) {
                        CurVoteCountView curVoteCountView = ((oz3) episodeVoteChannelFragment.k()).P;
                        curVoteCountView.getClass();
                        curVoteCountView.setVisibility(8);
                        return Unit.a;
                    }
                    if (myVotes != null) {
                        p57.p("my_votes_show", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
                        CurVoteCountView curVoteCountView2 = ((oz3) episodeVoteChannelFragment.k()).P;
                        curVoteCountView2.getClass();
                        curVoteCountView2.setVisibility(0);
                        ((oz3) episodeVoteChannelFragment.k()).P.setData(myVotes);
                        ((oz3) episodeVoteChannelFragment.k()).P.setOnSubVipSuccess(new pa3(episodeVoteChannelFragment, 6));
                    } else {
                        CurVoteCountView curVoteCountView3 = ((oz3) episodeVoteChannelFragment.k()).P;
                        curVoteCountView3.getClass();
                        curVoteCountView3.setVisibility(8);
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ws1 ws1Var = (ws1) this.L$0;
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    f0 f0Var = ((c) this.this$0.l()).K;
                    C03761 c03761 = new C03761(this.this$0, ws1Var, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(f0Var, c03761, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass12(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass12) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$2", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {891}, m = "invokeSuspend", n = {}, nl = {894}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$2$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {892}, m = "invokeSuspend", n = {}, nl = {893}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final /* synthetic */ class C03771 extends AdaptedFunctionReference implements Function2<PreviousWinsTopBean, Continuation<? super Unit>, Object>, SuspendFunction {
                public C03771(Object obj) {
                    super(2, obj, EpisodeVoteChannelFragment.class, "bindPreviousWinsTop", "bindPreviousWinsTop(Lcom/newleaf/app/android/victor/common/vote/PreviousWinsTopBean;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(PreviousWinsTopBean previousWinsTopBean, Continuation<? super Unit> continuation) {
                    return AnonymousClass1.access$invokeSuspend$bindPreviousWinsTop((EpisodeVoteChannelFragment) this.receiver, previousWinsTopBean, continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            public static final Object access$invokeSuspend$bindPreviousWinsTop(EpisodeVoteChannelFragment episodeVoteChannelFragment, PreviousWinsTopBean previousWinsTopBean, Continuation continuation) {
                Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
                AppCompatTextView appCompatTextView = ((oz3) episodeVoteChannelFragment.k()).G;
                String title = previousWinsTopBean != null ? previousWinsTopBean.getTitle() : null;
                if (title == null) {
                    title = "";
                }
                appCompatTextView.setText(title);
                AppCompatTextView appCompatTextView2 = ((oz3) episodeVoteChannelFragment.k()).H;
                String subtitle = previousWinsTopBean != null ? previousWinsTopBean.getSubtitle() : null;
                if (subtitle == null) {
                    subtitle = "";
                }
                appCompatTextView2.setText(subtitle);
                AppCompatTextView appCompatTextView3 = ((oz3) episodeVoteChannelFragment.k()).F;
                String book_title = previousWinsTopBean != null ? previousWinsTopBean.getBook_title() : null;
                if (book_title == null) {
                    book_title = "";
                }
                appCompatTextView3.setText(book_title);
                AppCompatTextView appCompatTextView4 = ((oz3) episodeVoteChannelFragment.k()).I;
                String desc = previousWinsTopBean != null ? previousWinsTopBean.getDesc() : null;
                if (desc == null) {
                    desc = "";
                }
                appCompatTextView4.setText(desc);
                AppCompatTextView appCompatTextView5 = ((oz3) episodeVoteChannelFragment.k()).L;
                String watch_btn_text = previousWinsTopBean != null ? previousWinsTopBean.getWatch_btn_text() : null;
                appCompatTextView5.setText(watch_btn_text != null ? watch_btn_text : "");
                Set set = x94.a;
                String book_pic = previousWinsTopBean != null ? previousWinsTopBean.getBook_pic() : null;
                RoundImageView roundImageView = ((oz3) episodeVoteChannelFragment.k()).u;
                roundImageView.getClass();
                x94.m(book_pic, roundImageView, z69.a(4.0f), numValueOf, numValueOf, null, null, null, false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(111.0f)), null, null, 6, null), 8160);
                View view = ((oz3) episodeVoteChannelFragment.k()).q;
                ArrayList arrayListK = cd1.k(new tx1(Color.parseColor("#00000000"), 1.0f));
                CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle = CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM;
                view.setBackground(new wx1(cd1.k(new ux1(arrayListK, customBackgroundLinearDrawable2$Angle)), z69.b(4.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_ALL, new ux1(cd1.k(new tx1(Color.parseColor("#FFF1D8"), 0.0f), new tx1(Color.parseColor("#00F2881E"), 1.0f)), customBackgroundLinearDrawable2$Angle), z69.b(1.0f), 32));
                episodeVoteChannelFragment.P();
                episodeVoteChannelFragment.H();
                return Unit.a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    f0 f0Var = ((c) this.this$0.l()).p;
                    C03771 c03771 = new C03771(this.this$0);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(f0Var, c03771, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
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
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$3", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {896}, m = "invokeSuspend", n = {}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_FINISHED_VALUE}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$3$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {897}, m = "invokeSuspend", n = {}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_LOADED_VALUE}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$3$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "popup", "Lcom/newleaf/app/android/victor/common/vote/PreviousWinsResultPop;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$3$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03781 extends SuspendLambda implements Function2<PreviousWinsResultPop, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03781(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03781> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03781 c03781 = new C03781(this.this$0, continuation);
                    c03781.L$0 = obj;
                    return c03781;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(PreviousWinsResultPop previousWinsResultPop, Continuation<? super Unit> continuation) {
                    return ((C03781) create(previousWinsResultPop, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    PreviousWinsResultPop previousWinsResultPop = (PreviousWinsResultPop) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    Context context = this.this$0.getContext();
                    if (context != null) {
                        int i2 = w71.l;
                        previousWinsResultPop.getClass();
                        new w71(context, previousWinsResultPop).show();
                        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                        p57.p("popup_show", Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene", cVar.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, previousWinsResultPop.getHas_voted() ? 1 : 2, 16376);
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).q;
                    C03781 c03781 = new C03781(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03781, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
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
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$4", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_EXPIRED_VALUE}, m = "invokeSuspend", n = {}, nl = {933}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$4$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_INVALIDATED_VALUE}, m = "invokeSuspend", n = {}, nl = {932}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$4$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkg8;", "info", "", "<anonymous>", "(Lkg8;)V"}, k = 3, mv = {2, 3, 0})
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$4$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03791 extends SuspendLambda implements Function2<kg8, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03791(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03791> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03791 c03791 = new C03791(this.this$0, continuation);
                    c03791.L$0 = obj;
                    return c03791;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kg8 kg8Var, Continuation<? super Unit> continuation) {
                    return ((C03791) create(kg8Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kg8 kg8Var = (kg8) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    String str = kg8Var.d;
                    String str2 = kg8Var.e;
                    if (str != null && str.length() != 0) {
                        AppCompatTextView appCompatTextView = ((oz3) this.this$0.k()).D.t;
                        appCompatTextView.getClass();
                        appCompatTextView.setVisibility(0);
                    }
                    ((oz3) this.this$0.k()).E.setTextColor(-1);
                    AppCompatTextView appCompatTextView2 = ((oz3) this.this$0.k()).E;
                    appCompatTextView2.getClass();
                    w34.J(appCompatTextView2, new String[]{"#FFF1D9", "#FF9350"}, 1);
                    ((oz3) this.this$0.k()).E.setText(str2 != null ? str2 : "");
                    if ((this.this$0.getActivity() instanceof MainActivity) && (str2 == null || str2.length() == 0)) {
                        AppCompatTextView appCompatTextView3 = ((oz3) this.this$0.k()).K;
                        appCompatTextView3.getClass();
                        goa.u(goa.e(100.0f), appCompatTextView3);
                    }
                    ((oz3) this.this$0.k()).K.setTextColor(-1);
                    AppCompatTextView appCompatTextView4 = ((oz3) this.this$0.k()).K;
                    appCompatTextView4.getClass();
                    w34.J(appCompatTextView4, new String[]{"#FFF1D9", "#FF9350"}, 1);
                    ((oz3) this.this$0.k()).K.setText(kg8Var.a);
                    VoteCountDownText voteCountDownText = ((oz3) this.this$0.k()).J;
                    EpisodeVoteChannelFragment episodeVoteChannelFragment = this.this$0;
                    long j = kg8Var.c;
                    String str3 = kg8Var.b;
                    voteCountDownText.i(episodeVoteChannelFragment, j, str3 != null ? str3 : "");
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).o;
                    C03791 c03791 = new C03791(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03791, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$5", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {935}, m = "invokeSuspend", n = {}, nl = {940}, s = {}, v = 2)
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$5$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {936}, m = "invokeSuspend", n = {}, nl = {939}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$5$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "title", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$5$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03801 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03801(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03801> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03801 c03801 = new C03801(this.this$0, continuation);
                    c03801.L$0 = obj;
                    return c03801;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C03801) create(str, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    String str = (String) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    w childFragmentManager = this.this$0.getChildFragmentManager();
                    childFragmentManager.getClass();
                    str.getClass();
                    VotePreviousWinsRankingDialog votePreviousWinsRankingDialog = new VotePreviousWinsRankingDialog();
                    Bundle bundle = new Bundle();
                    bundle.putString("title", str);
                    votePreviousWinsRankingDialog.setArguments(bundle);
                    votePreviousWinsRankingDialog.D(childFragmentManager);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).s;
                    C03801 c03801 = new C03801(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03801, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$7", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {951}, m = "invokeSuspend", n = {}, nl = {972}, s = {}, v = 2)
    public static final class AnonymousClass7 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$7$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$7$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {952}, m = "invokeSuspend", n = {}, nl = {971}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$7$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "popup", "Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$7$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03821 extends SuspendLambda implements Function2<VoteExpiredPopup, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03821(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03821> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03821 c03821 = new C03821(this.this$0, continuation);
                    c03821.L$0 = obj;
                    return c03821;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VoteExpiredPopup voteExpiredPopup, Continuation<? super Unit> continuation) {
                    return ((C03821) create(voteExpiredPopup, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    VoteExpiredPopup voteExpiredPopup = (VoteExpiredPopup) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    this.this$0.I();
                    Context context = this.this$0.getContext();
                    if (context != null) {
                        EpisodeVoteChannelFragment episodeVoteChannelFragment = this.this$0;
                        int i2 = mjb.m;
                        Arguments arguments = ((c) episodeVoteChannelFragment.l()).f1943i;
                        boolean isFromPlayer = arguments != null ? arguments.getIsFromPlayer() : false;
                        voteExpiredPopup.getClass();
                        mjb mjbVar = new mjb(context, voteExpiredPopup, isFromPlayer);
                        mjbVar.show();
                        mjbVar.l = new oa3(episodeVoteChannelFragment, 7);
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).v;
                    C03821 c03821 = new C03821(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03821, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$9", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {992}, m = "invokeSuspend", n = {}, nl = {1006}, s = {}, v = 2)
    public static final class AnonymousClass9 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$9$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$9$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {993}, m = "invokeSuspend", n = {}, nl = {1005}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$9$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "closePop", "Lcom/newleaf/app/android/victor/common/vote/CloseVotePopup;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$9$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03841 extends SuspendLambda implements Function2<CloseVotePopup, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03841(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03841> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03841 c03841 = new C03841(this.this$0, continuation);
                    c03841.L$0 = obj;
                    return c03841;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CloseVotePopup closeVotePopup, Continuation<? super Unit> continuation) {
                    return ((C03841) create(closeVotePopup, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CloseVotePopup closeVotePopup = (CloseVotePopup) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    this.this$0.I();
                    Context context = this.this$0.getContext();
                    if (context != null) {
                        EpisodeVoteChannelFragment episodeVoteChannelFragment = this.this$0;
                        int i2 = ejb.l;
                        closeVotePopup.getClass();
                        ejb ejbVar = new ejb(context, closeVotePopup);
                        ejbVar.show();
                        ejbVar.k = new pa3(episodeVoteChannelFragment, 8);
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).x;
                    C03841 c03841 = new C03841(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03841, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass9(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass9) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeVoteChannelFragment$observe$5(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super EpisodeVoteChannelFragment$observe$5> continuation) {
        super(2, continuation);
        this.this$0 = episodeVoteChannelFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EpisodeVoteChannelFragment$observe$5 episodeVoteChannelFragment$observe$5 = new EpisodeVoteChannelFragment$observe$5(this.this$0, continuation);
        episodeVoteChannelFragment$observe$5.L$0 = obj;
        return episodeVoteChannelFragment$observe$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteChannelFragment$observe$5) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ki1.C(ws1Var, null, null, new AnonymousClass1(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass2(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass3(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass4(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass5(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass6(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass7(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass8(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass9(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass10(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass11(this.this$0, null), 3);
        ki1.C(ws1Var, null, null, new AnonymousClass12(this.this$0, null), 3);
        return Unit.a;
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$10", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {1008}, m = "invokeSuspend", n = {}, nl = {1014}, s = {}, v = 2)
    public static final class AnonymousClass10 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass10(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass10) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$10$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$10$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {1009}, m = "invokeSuspend", n = {}, nl = {1013}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).y;
                    C03741 c03741 = new C03741(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03741, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$10$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$10$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03741 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03741(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03741> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C03741(this.this$0, continuation);
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return ((C03741) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    mr6 mr6Var;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    ((oz3) this.this$0.k()).A.scrollTo(0, 0);
                    com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVarX = this.this$0.x();
                    if (eVarX != null && (mr6Var = eVarX.w) != null) {
                        mr6Var.setValue(Direction.UP);
                    }
                    return Unit.a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$6", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {942}, m = "invokeSuspend", n = {}, nl = {949}, s = {}, v = 2)
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$6$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {943}, m = "invokeSuspend", n = {}, nl = {948}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).u;
                    C03811 c03811 = new C03811(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03811, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$6$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "refreshFinish", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$6$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03811 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03811(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03811> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03811 c03811 = new C03811(this.this$0, continuation);
                    c03811.Z$0 = ((Boolean) obj).booleanValue();
                    return c03811;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return ((C03811) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    if (z) {
                        ((oz3) this.this$0.k()).z.b();
                    }
                    return Unit.a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$8", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {974}, m = "invokeSuspend", n = {}, nl = {990}, s = {}, v = 2)
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteChannelFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteChannelFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                lifecycle.getClass();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$8$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$8$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {975}, m = "invokeSuspend", n = {}, nl = {989}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteChannelFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteChannelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((c) this.this$0.l()).w;
                    C03831 c03831 = new C03831(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03831, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$8$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment$observe$5$8$1$1", f = "EpisodeVoteChannelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03831 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ EpisodeVoteChannelFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03831(EpisodeVoteChannelFragment episodeVoteChannelFragment, Continuation<? super C03831> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteChannelFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03831 c03831 = new C03831(this.this$0, continuation);
                    c03831.Z$0 = ((Boolean) obj).booleanValue();
                    return c03831;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return ((C03831) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Context context;
                    boolean z = this.Z$0;
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    this.this$0.I();
                    if (z && (context = this.this$0.getContext()) != null) {
                        EpisodeVoteChannelFragment episodeVoteChannelFragment = this.this$0;
                        w71 w71Var = new w71(context);
                        w71Var.show();
                        w71Var.j = new pa3(episodeVoteChannelFragment, 7);
                    }
                    return Unit.a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }
            }
        }
    }
}
