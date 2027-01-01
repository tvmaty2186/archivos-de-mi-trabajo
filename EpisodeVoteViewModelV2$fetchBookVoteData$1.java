package com.newleaf.app.android.victor.common.vote.v2;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.BookVoteBean;
import com.newleaf.app.android.victor.common.vote.VoteBar;
import com.newleaf.app.android.victor.common.vote.VoteCommend;
import com.newleaf.app.android.victor.common.vote.VoteExpiredPopup;
import com.newleaf.app.android.victor.common.vote.VoteHead;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cd1;
import defpackage.gx8;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.m55;
import defpackage.n3b;
import defpackage.p57;
import defpackage.qp;
import defpackage.u44;
import defpackage.ws1;
import defpackage.x39;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1", f = "EpisodeVoteViewModelV2.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE}, m = "invokeSuspend", n = {}, nl = {303}, s = {}, v = 2)
final class EpisodeVoteViewModelV2$fetchBookVoteData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ long $requestBalanceRevision;
    final /* synthetic */ long $requestVoteResponseRevision;
    final /* synthetic */ long $retentionRequestId;
    final /* synthetic */ String $voteId;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$1", f = "EpisodeVoteViewModelV2.kt", i = {1, 1, 1, 1}, l = {197, 242}, m = "invokeSuspend", n = {"resp", "$this$invokeSuspend_u24lambda_u240", "voteHead", "$i$a$-apply-EpisodeVoteViewModelV2$fetchBookVoteData$1$1$1"}, nl = {198, 245}, s = {"L$0", "L$2", "L$3", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ long $requestBalanceRevision;
        final /* synthetic */ long $requestVoteResponseRevision;
        final /* synthetic */ long $retentionRequestId;
        final /* synthetic */ String $voteId;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, long j, d dVar, long j2, long j3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bookId = str;
            this.$voteId = str2;
            this.$retentionRequestId = j;
            this.this$0 = dVar;
            this.$requestBalanceRevision = j2;
            this.$requestVoteResponseRevision = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$bookId, this.$voteId, this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, this.$requestVoteResponseRevision, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:55:0x0143  */
        /* JADX WARN: Code duplicated, block: B:57:0x0151  */
        /* JADX WARN: Code duplicated, block: B:59:0x0155  */
        /* JADX WARN: Code duplicated, block: B:66:0x016b  */
        /* JADX WARN: Code duplicated, block: B:73:0x017b  */
        /* JADX WARN: Code duplicated, block: B:76:0x0183  */
        /* JADX WARN: Code duplicated, block: B:77:0x0189  */
        /* JADX WARN: Code duplicated, block: B:80:0x0194  */
        /* JADX WARN: Code duplicated, block: B:83:0x01ab  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ErrException {
            Object objS0;
            BaseResp baseResp;
            BaseResp baseResp2;
            d dVar;
            com.newleaf.app.android.victor.report.kissreport.c cVar;
            String str;
            Arguments arguments;
            String str2;
            Arguments arguments2;
            String str3;
            Arguments arguments3;
            int chapOrderId;
            String chapId;
            String bookId;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                n3b n3bVarC = qp.c();
                String str4 = this.$bookId;
                String str5 = this.$voteId;
                this.label = 1;
                objS0 = n3bVarC.S0(str4, str5, this);
                if (objS0 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                kotlin.b.b(obj);
                objS0 = obj;
            } else {
                if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                baseResp2 = (BaseResp) this.L$0;
                kotlin.b.b(obj);
            }
            baseResp = baseResp2;
            dVar = this.this$0;
            if (!dVar.n) {
                dVar.n = true;
                cVar = lt8.a;
                if (Intrinsics.b(cVar.a, "player")) {
                    str = "chap_play_scene";
                } else {
                    str = "main_scene";
                }
                String str6 = str;
                String str7 = cVar.a;
                arguments = this.this$0.f1944h;
                if (arguments != null || (bookId = arguments.getBookId()) == null) {
                    str2 = "";
                } else {
                    str2 = bookId;
                }
                arguments2 = this.this$0.f1944h;
                if (arguments2 != null || (chapId = arguments2.getChapId()) == null) {
                    str3 = "";
                } else {
                    str3 = chapId;
                }
                arguments3 = this.this$0.f1944h;
                if (arguments3 != null) {
                    chapOrderId = arguments3.getChapOrderId();
                } else {
                    chapOrderId = -1;
                }
                VoteBar number_votes = ((BookVoteBean) baseResp.data).getNumber_votes();
                int number = number_votes != null ? number_votes.getNumber() : 0;
                int daily_left = ((BookVoteBean) baseResp.data).getDaily_left();
                VoteBar ranking = ((BookVoteBean) baseResp.data).getRanking();
                p57.p("vote_show", str6, str7, str2, str3, chapOrderId, number, 0, 0, daily_left, ranking != null ? ranking.getNumber() : -1, null, null, null, 0, 31104);
            }
            return Unit.a;
            baseResp = (BaseResp) objS0;
            if (!baseResp.isResponceOk()) {
                gx8.f(6, "-5", null);
                return null;
            }
            long j = this.$retentionRequestId;
            d dVar2 = this.this$0;
            if (j == dVar2.t) {
                T t = baseResp.data;
                t.getClass();
                BookVoteBean bookVoteBean = (BookVoteBean) t;
                long j2 = this.$requestBalanceRevision;
                d dVar3 = this.this$0;
                dVar2.m(bookVoteBean, j2 == dVar3.r && !dVar3.u, this.$requestVoteResponseRevision == dVar3.v);
            }
            T t2 = baseResp.data;
            d dVar4 = this.this$0;
            BookVoteBean bookVoteBean2 = (BookVoteBean) t2;
            dVar4.w = bookVoteBean2.getTask_vote_left();
            VoteHead voteHead = new VoteHead(bookVoteBean2.getTitle(), bookVoteBean2.getSubtitle(), bookVoteBean2.getCount_down(), bookVoteBean2.getBook_pic(), bookVoteBean2.getT_book_id(), bookVoteBean2.getBook_id(), bookVoteBean2.getStart_play(), bookVoteBean2.getBook_type(), bookVoteBean2.getModule_name());
            dVar4.j.setNewData(cd1.i(voteHead, bookVoteBean2));
            List<VoteCommend> recommend = bookVoteBean2.getRecommend();
            if (recommend != null) {
                dVar4.k.setNewData(recommend);
            }
            bookVoteBean2.getGuide_gems_title();
            bookVoteBean2.getGuide_gems_subtitle();
            bookVoteBean2.getGuide_subscribe_title();
            bookVoteBean2.getGuide_subscribe_subtitle();
            Arguments arguments4 = dVar4.f1944h;
            if (arguments4 != null) {
                arguments4.getBookId();
            }
            Arguments arguments5 = dVar4.f1944h;
            if (arguments5 != null) {
                arguments5.getChapId();
            }
            Arguments arguments6 = dVar4.f1944h;
            if (arguments6 != null) {
                arguments6.getChapOrderId();
            }
            VoteBar number_votes2 = ((BookVoteBean) baseResp.data).getNumber_votes();
            dVar4.l = number_votes2 != null ? number_votes2.getNumber() : 0;
            if (bookVoteBean2.getExpired()) {
                LiveEventBus.get(EventBusConfigKt.EVENT_HIDE_BOOK_VOTE_ENTRANCE).post(Boxing.boxBoolean(true));
                if (bookVoteBean2.getExpired_popup() != null) {
                    b0 b0Var = dVar4.f1945i;
                    VoteExpiredPopup expired_popup = bookVoteBean2.getExpired_popup();
                    this.L$0 = baseResp;
                    this.L$1 = t2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(bookVoteBean2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(voteHead);
                    this.I$0 = 0;
                    this.label = 2;
                    if (b0Var.emit(expired_popup, this) != coroutine_suspended) {
                        baseResp2 = baseResp;
                        baseResp = baseResp2;
                    }
                    return coroutine_suspended;
                }
            }
            dVar = this.this$0;
            if (!dVar.n) {
                dVar.n = true;
                cVar = lt8.a;
                if (Intrinsics.b(cVar.a, "player")) {
                    str = "chap_play_scene";
                } else {
                    str = "main_scene";
                }
                String str8 = str;
                String str9 = cVar.a;
                arguments = this.this$0.f1944h;
                if (arguments != null) {
                    str2 = "";
                } else {
                    str2 = "";
                }
                arguments2 = this.this$0.f1944h;
                if (arguments2 != null) {
                    str3 = "";
                } else {
                    str3 = "";
                }
                arguments3 = this.this$0.f1944h;
                if (arguments3 != null) {
                    chapOrderId = arguments3.getChapOrderId();
                } else {
                    chapOrderId = -1;
                }
                VoteBar number_votes3 = ((BookVoteBean) baseResp.data).getNumber_votes();
                int number2 = number_votes3 != null ? number_votes3.getNumber() : 0;
                int daily_left2 = ((BookVoteBean) baseResp.data).getDaily_left();
                VoteBar ranking2 = ((BookVoteBean) baseResp.data).getRanking();
                p57.p("vote_show", str8, str9, str2, str3, chapOrderId, number2, 0, 0, daily_left2, ranking2 != null ? ranking2.getNumber() : -1, null, null, null, 0, 31104);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$2", f = "EpisodeVoteViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $retentionRequestId;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, d dVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$retentionRequestId = j;
            this.this$0 = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$retentionRequestId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            long j = this.$retentionRequestId;
            d dVar = this.this$0;
            if (j == dVar.t) {
                dVar.o = null;
                dVar.q = null;
            }
            dVar.g.setValue(UIStatus.STATE_SHOW_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$3", f = "EpisodeVoteViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements u44 {
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(d dVar, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.this$0 = dVar;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(this.this$0, continuation).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$4", f = "EpisodeVoteViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements u44 {
        final /* synthetic */ long $requestVoteResponseRevision;
        final /* synthetic */ long $retentionRequestId;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(long j, d dVar, long j2, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.$retentionRequestId = j;
            this.this$0 = dVar;
            this.$requestVoteResponseRevision = j2;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$retentionRequestId, this.this$0, this.$requestVoteResponseRevision, continuation);
            anonymousClass4.L$0 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            long j = this.$retentionRequestId;
            d dVar = this.this$0;
            if (j == dVar.t) {
                if (this.$requestVoteResponseRevision == dVar.v) {
                    dVar.o = null;
                }
                dVar.q = null;
            }
            kp2 kp2Var = new kp2(dVar, 18);
            dVar.getClass();
            com.newleaf.app.android.victor.base.mvvm.a.e(th, "/api/video/book/votePage", kp2Var);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$fetchBookVoteData$1$5", f = "EpisodeVoteViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(obj, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                kotlin.b.b(obj);
                return Unit.a;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeVoteViewModelV2$fetchBookVoteData$1(String str, String str2, long j, d dVar, long j2, long j3, Continuation<? super EpisodeVoteViewModelV2$fetchBookVoteData$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$voteId = str2;
        this.$retentionRequestId = j;
        this.this$0 = dVar;
        this.$requestBalanceRevision = j2;
        this.$requestVoteResponseRevision = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodeVoteViewModelV2$fetchBookVoteData$1(this.$bookId, this.$voteId, this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, this.$requestVoteResponseRevision, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteViewModelV2$fetchBookVoteData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            j jVar = new j(new g(new h(new x39(new AnonymousClass1(this.$bookId, this.$voteId, this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, this.$requestVoteResponseRevision, null)), new AnonymousClass2(this.$retentionRequestId, this.this$0, null)), new AnonymousClass3(this.this$0, null)), new AnonymousClass4(this.$retentionRequestId, this.this$0, this.$requestVoteResponseRevision, null));
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(null);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.f(jVar, anonymousClass5, this) == coroutine_suspended) {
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
