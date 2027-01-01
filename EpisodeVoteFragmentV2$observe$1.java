package com.newleaf.app.android.victor.common.vote.v2;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.VoteExpiredPopup;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mjb;
import defpackage.qr5;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$observe$1", f = "EpisodeVoteFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EpisodeVoteFragmentV2$observe$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EpisodeVoteFragmentV2 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$observe$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$observe$1$1", f = "EpisodeVoteFragmentV2.kt", i = {}, l = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, m = "invokeSuspend", n = {}, nl = {128}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EpisodeVoteFragmentV2 this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$observe$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$observe$1$1$1", f = "EpisodeVoteFragmentV2.kt", i = {}, l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, m = "invokeSuspend", n = {}, nl = {127}, s = {}, v = 2)
        public static final class C03851 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EpisodeVoteFragmentV2 this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$observe$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "popup", "Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$observe$1$1$1$1", f = "EpisodeVoteFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03861 extends SuspendLambda implements Function2<VoteExpiredPopup, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ EpisodeVoteFragmentV2 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03861(EpisodeVoteFragmentV2 episodeVoteFragmentV2, Continuation<? super C03861> continuation) {
                    super(2, continuation);
                    this.this$0 = episodeVoteFragmentV2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03861 c03861 = new C03861(this.this$0, continuation);
                    c03861.L$0 = obj;
                    return c03861;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VoteExpiredPopup voteExpiredPopup, Continuation<? super Unit> continuation) {
                    return ((C03861) create(voteExpiredPopup, continuation)).invokeSuspend(Unit.a);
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
                    if (this.this$0.getActivity() instanceof EpisodePlayerActivity) {
                        Fragment parentFragment = this.this$0.getParentFragment();
                        EpisodeVoteDialog episodeVoteDialog = parentFragment instanceof EpisodeVoteDialog ? (EpisodeVoteDialog) parentFragment : null;
                        if (episodeVoteDialog != null) {
                            episodeVoteDialog.H();
                            EpisodeVoteFragmentV2 episodeVoteFragmentV2 = episodeVoteDialog.f1930h;
                            if (episodeVoteFragmentV2 != null) {
                                episodeVoteFragmentV2.w();
                            }
                        }
                    }
                    Context context = this.this$0.getContext();
                    if (context != null) {
                        EpisodeVoteFragmentV2 episodeVoteFragmentV3 = this.this$0;
                        int i2 = mjb.m;
                        Arguments arguments = ((d) episodeVoteFragmentV3.l()).f1944h;
                        boolean isFromPlayer = arguments != null ? arguments.getIsFromPlayer() : false;
                        voteExpiredPopup.getClass();
                        new mjb(context, voteExpiredPopup, isFromPlayer).show();
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03851(EpisodeVoteFragmentV2 episodeVoteFragmentV2, Continuation<? super C03851> continuation) {
                super(2, continuation);
                this.this$0 = episodeVoteFragmentV2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03851(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((C03851) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    b0 b0Var = ((d) this.this$0.l()).f1945i;
                    C03861 c03861 = new C03861(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.e.f(b0Var, c03861, this) == coroutine_suspended) {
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
        public AnonymousClass1(EpisodeVoteFragmentV2 episodeVoteFragmentV2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = episodeVoteFragmentV2;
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
                C03851 c03851 = new C03851(this.this$0, null);
                this.label = 1;
                if (androidx.lifecycle.d.a(lifecycle, lifecycle$State, c03851, this) == coroutine_suspended) {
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
    public EpisodeVoteFragmentV2$observe$1(EpisodeVoteFragmentV2 episodeVoteFragmentV2, Continuation<? super EpisodeVoteFragmentV2$observe$1> continuation) {
        super(2, continuation);
        this.this$0 = episodeVoteFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EpisodeVoteFragmentV2$observe$1 episodeVoteFragmentV2$observe$1 = new EpisodeVoteFragmentV2$observe$1(this.this$0, continuation);
        episodeVoteFragmentV2$observe$1.L$0 = obj;
        return episodeVoteFragmentV2$observe$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteFragmentV2$observe$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        return Unit.a;
    }
}
