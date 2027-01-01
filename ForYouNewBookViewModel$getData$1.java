package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.ForYouResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.gx8;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.lf0;
import defpackage.m55;
import defpackage.n3b;
import defpackage.o57;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qf0;
import defpackage.qp;
import defpackage.u44;
import defpackage.u82;
import defpackage.ws1;
import defpackage.x39;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1", f = "ForYouNewBookViewModel.kt", i = {}, l = {300}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.MRAID_ERROR_VALUE}, s = {}, v = 2)
final class ForYouNewBookViewModel$getData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ForYouChannelInfo $channelInfo;
    final /* synthetic */ boolean $isRefresh;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1$1", f = "ForYouNewBookViewModel.kt", i = {1, 1, 1, 2, 2, 2}, l = {208, 238, 247}, m = "invokeSuspend", n = {"resp", "list", "$i$a$-let-ForYouNewBookViewModel$getData$1$1$1", "resp", "list", "$i$a$-let-ForYouNewBookViewModel$getData$1$1$1"}, nl = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, PsExtractor.VIDEO_STREAM_MASK, 249}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ ForYouChannelInfo $channelInfo;
        final /* synthetic */ boolean $isRefresh;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, ForYouChannelInfo forYouChannelInfo, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dVar;
            this.$channelInfo = forYouChannelInfo;
            this.$isRefresh = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$channelInfo, this.$isRefresh, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x012e  */
        /* JADX WARN: Code duplicated, block: B:64:0x019b  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v1 */
        /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r15v3 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z;
            Object objB2;
            String str;
            d dVar;
            List<HallBookBean> list;
            String book_id;
            d dVar2;
            List<HallBookBean> list2;
            String book_id2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            String str2 = "";
            if (i2 == 0) {
                kotlin.b.b(obj);
                n3b n3bVarC = qp.c();
                n3bVarC.getClass();
                int i3 = this.this$0.n;
                int type = this.$channelInfo.getType();
                int tabId = this.$channelInfo.getTabId();
                Integer numBoxInt = Boxing.boxInt(this.this$0.m);
                String str3 = this.$isRefresh ? "" : this.this$0.p;
                this.label = 1;
                z = 1;
                objB2 = n3bVarC.b2(i3, type, tabId, (480 & 8) != 0 ? 0 : 0, (480 & 16) != 0 ? "" : null, (480 & 32) != 0 ? null : numBoxInt, (480 & 64) != 0 ? null : str3, (480 & 128) != 0 ? "" : null, (480 & 256) != 0 ? null : null, this);
                if (objB2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    list2 = (List) this.L$2;
                    dVar2 = (d) this.L$1;
                    kotlin.b.b(obj);
                    if (list2.size() < dVar2.m / 2) {
                        dVar2.C.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                        dVar2.k.add(new qf0(new o57(null, 3)));
                    }
                    return Unit.a;
                }
                if (i2 != 3) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = (List) this.L$2;
                dVar = (d) this.L$1;
                kotlin.b.b(obj);
                str = null;
                if (list.size() < dVar.m) {
                    dVar.C.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    dVar.k.add(new qf0(new o57(str, 3)));
                }
                return Unit.a;
            }
            kotlin.b.b(obj);
            objB2 = obj;
            z = 1;
            BaseResp baseResp = (BaseResp) objB2;
            if (!baseResp.isResponceOk()) {
                gx8.f(6, "-5", null);
                return null;
            }
            d dVar3 = this.this$0;
            ((ForYouResp) baseResp.data).getShow_session_id();
            dVar3.getClass();
            List<HallBookBean> lists = ((ForYouResp) baseResp.data).getLists();
            if (lists != null && !lists.isEmpty()) {
                if (this.$isRefresh) {
                    this.this$0.n(z);
                }
                List<HallBookBean> lists2 = ((ForYouResp) baseResp.data).getLists();
                if (lists2 != null) {
                    d dVar4 = this.this$0;
                    boolean z2 = this.$isRefresh;
                    dVar4.n += z;
                    if (z2) {
                        dVar4.C.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                        HallBookBean hallBookBean = (HallBookBean) CollectionsKt.W(lists2);
                        if (hallBookBean != null && (book_id2 = hallBookBean.getBook_id()) != null) {
                            str2 = book_id2;
                        }
                        dVar4.p = str2;
                        boolean hasRemindCoupons = ((ForYouResp) baseResp.data).getHasRemindCoupons();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(baseResp);
                        this.L$1 = dVar4;
                        this.L$2 = lists2;
                        this.I$0 = 0;
                        this.label = 2;
                        pa2 pa2Var = ow2.a;
                        Object objS = ki1.S(u82.b, new ForYouNewBookViewModel$convertData$2(dVar4, lists2, z, hasRemindCoupons, null), this);
                        if (objS != m55.getCOROUTINE_SUSPENDED()) {
                            objS = Unit.a;
                        }
                        if (objS != coroutine_suspended) {
                            dVar2 = dVar4;
                            list2 = lists2;
                            if (list2.size() < dVar2.m / 2) {
                                dVar2.C.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                                dVar2.k.add(new qf0(new o57(null, 3)));
                            }
                        }
                    } else {
                        str = null;
                        HallBookBean hallBookBean2 = (HallBookBean) CollectionsKt.W(lists2);
                        if (hallBookBean2 != null && (book_id = hallBookBean2.getBook_id()) != null) {
                            str2 = book_id;
                        }
                        dVar4.p = str2;
                        boolean hasRemindCoupons2 = ((ForYouResp) baseResp.data).getHasRemindCoupons();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(baseResp);
                        this.L$1 = dVar4;
                        this.L$2 = lists2;
                        this.I$0 = 0;
                        this.label = 3;
                        pa2 pa2Var2 = ow2.a;
                        Object objS2 = ki1.S(u82.b, new ForYouNewBookViewModel$convertData$2(dVar4, lists2, false, hasRemindCoupons2, null), this);
                        if (objS2 != m55.getCOROUTINE_SUSPENDED()) {
                            objS2 = Unit.a;
                        }
                        if (objS2 != coroutine_suspended) {
                            dVar = dVar4;
                            list = lists2;
                            if (list.size() < dVar.m) {
                                dVar.C.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                                dVar.k.add(new qf0(new o57(str, 3)));
                            }
                        }
                    }
                    return coroutine_suspended;
                }
            } else {
                if (this.$isRefresh) {
                    gx8.f(6, "-3", null);
                    return null;
                }
                this.this$0.o = SystemClock.elapsedRealtime();
                this.this$0.C.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                Boxing.boxBoolean(this.this$0.k.add(new qf0(new o57(null, 3))));
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1$2", f = "ForYouNewBookViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, d dVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$isRefresh = z;
            this.this$0 = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$isRefresh, this.this$0, continuation);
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
            boolean z = this.$isRefresh;
            if (z) {
                this.this$0.n = 1;
            }
            if (z && this.this$0.k.isEmpty()) {
                this.this$0.g.setValue(UIStatus.STATE_SHOW_LOADING);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1$3", f = "ForYouNewBookViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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
            d dVar = this.this$0;
            dVar.l = false;
            dVar.g.setValue(UIStatus.STATE_HIDE_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$getData$1$4", f = "ForYouNewBookViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements u44 {
        final /* synthetic */ boolean $isRefresh;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(d dVar, boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.this$0 = dVar;
            this.$isRefresh = z;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, this.$isRefresh, continuation);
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
            d dVar = this.this$0;
            lf0 lf0Var = new lf0(this.$isRefresh, dVar, 6);
            dVar.getClass();
            com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/hall/forYouV4", lf0Var);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouNewBookViewModel$getData$1(d dVar, ForYouChannelInfo forYouChannelInfo, boolean z, Continuation<? super ForYouNewBookViewModel$getData$1> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$channelInfo = forYouChannelInfo;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouNewBookViewModel$getData$1(this.this$0, this.$channelInfo, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouNewBookViewModel$getData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            j jVar = new j(new kotlinx.coroutines.flow.g(new kotlinx.coroutines.flow.h(new x39(new AnonymousClass1(this.this$0, this.$channelInfo, this.$isRefresh, null)), new AnonymousClass2(this.$isRefresh, this.this$0, null)), new AnonymousClass3(this.this$0, null)), new AnonymousClass4(this.this$0, this.$isRefresh, null));
            this.label = 1;
            if (kotlinx.coroutines.flow.e.e(jVar, this) == coroutine_suspended) {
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
