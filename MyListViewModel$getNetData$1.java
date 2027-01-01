package com.newleaf.app.android.victor.library.viewmodel;

import android.os.Handler;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.bean.MyListResp;
import com.newleaf.app.android.victor.library.bean.UserHistoryAndListResp;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.dd1;
import defpackage.gx8;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.lf0;
import defpackage.m55;
import defpackage.mr6;
import defpackage.mv;
import defpackage.n3b;
import defpackage.od8;
import defpackage.qp;
import defpackage.qs6;
import defpackage.rs6;
import defpackage.ss6;
import defpackage.u44;
import defpackage.w5b;
import defpackage.ws1;
import defpackage.x39;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1", f = "MyListViewModel.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, nl = {217}, s = {}, v = 2)
final class MyListViewModel$getNetData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $requestUserId;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1$1", f = "MyListViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, nl = {93}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ String $requestUserId;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, boolean z, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dVar;
            this.$isRefresh = z;
            this.$requestUserId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$isRefresh, this.$requestUserId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ErrException {
            List<LibraryBookBean> recommended;
            List<LibraryBookBean> list;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                n3b n3bVarC = qp.c();
                d dVar = this.this$0;
                int i3 = dVar.t;
                String str = this.$isRefresh ? "" : dVar.u;
                this.label = 1;
                obj = n3bVarC.R1(i3, str, this);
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
            BaseResp baseResp = (BaseResp) obj;
            if (!baseResp.isResponceOk()) {
                gx8.f(6, "-5", null);
                return null;
            }
            d dVar2 = this.this$0;
            dVar2.q = false;
            dVar2.r = false;
            UserHistoryAndListResp userHistoryAndListResp = (UserHistoryAndListResp) baseResp.data;
            xxa.a.D0(this.$requestUserId, userHistoryAndListResp.getTest_group());
            if (this.$isRefresh) {
                ExecutorService executorService = od8.a;
                od8.d(PvPage.History, 0, 6);
                od8.d(PvPage.Library, 0, 6);
                this.this$0.l.setValue(userHistoryAndListResp.getVipSubCfg());
                VoteNextSeasonBean voting_for_next_season = userHistoryAndListResp.getVoting_for_next_season();
                if (voting_for_next_season != null) {
                    VoteNextSeasonBean.initCountdownEndTime$default(voting_for_next_season, 0L, 1, null);
                }
                this.this$0.x.setValue(userHistoryAndListResp.getVoting_for_next_season());
                this.this$0.s = !(userHistoryAndListResp.getBrowsingHistory() == 1);
                List<LibraryBookBean> myHistory = userHistoryAndListResp.getMyHistory();
                if (myHistory == null || !(!myHistory.isEmpty())) {
                    this.this$0.o.clear();
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(userHistoryAndListResp.getMyHistory());
                    if (userHistoryAndListResp.getMoreHistory() == 1) {
                        arrayList.add(w5b.a);
                    }
                    this.this$0.o.setNewData(arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                MyListResp myList = userHistoryAndListResp.getMyList();
                if (myList != null) {
                    d dVar3 = this.this$0;
                    String offset = myList.getOffset();
                    dVar3.u = offset != null ? offset : "";
                    List<LibraryBookBean> list2 = myList.getList();
                    if (list2 != null && (!list2.isEmpty())) {
                        List<LibraryBookBean> list3 = myList.getList();
                        ObservableArrayList observableArrayList = dVar3.p;
                        if (!d.o(observableArrayList, list3)) {
                            observableArrayList.setNewData(list3);
                        }
                        List<LibraryBookBean> list4 = myList.getList();
                        ArrayList arrayList3 = new ArrayList(dd1.o(list4, 10));
                        Iterator<T> it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(new rs6((LibraryBookBean) it.next()));
                        }
                        arrayList2.addAll(arrayList3);
                        dVar3.k.setValue(Boxing.boxBoolean(arrayList3.size() % dVar3.t == 0));
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(qs6.a);
                    List<LibraryBookBean> recommended2 = userHistoryAndListResp.getRecommended();
                    if (recommended2 != null) {
                        d dVar4 = this.this$0;
                        if (!recommended2.isEmpty()) {
                            List<LibraryBookBean> list5 = recommended2;
                            ArrayList arrayList4 = new ArrayList(dd1.o(list5, 10));
                            Iterator<T> it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(new ss6((LibraryBookBean) it2.next()));
                            }
                            arrayList2.addAll(arrayList4);
                            dVar4.k.setValue(Boxing.boxBoolean(false));
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    d dVar5 = this.this$0;
                    ObservableArrayList observableArrayList2 = dVar5.n;
                    if (d.o(observableArrayList2, arrayList2)) {
                        observableArrayList2.notifyChanged();
                    } else {
                        int i4 = dVar5.v + 1;
                        dVar5.v = i4;
                        if (arrayList2.size() <= 12) {
                            observableArrayList2.setNewData(arrayList2);
                        } else {
                            List listL0 = CollectionsKt.l0(arrayList2, 12);
                            List listJ = CollectionsKt.J(arrayList2, 12);
                            observableArrayList2.setNewData(listL0);
                            mv mvVar = new mv(i4, dVar5, listL0, listJ, 3);
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler == null || !mainHandler.post(mvVar)) {
                                mvVar.run();
                            }
                        }
                    }
                }
                this.this$0.m.setValue(Boxing.boxBoolean(true));
            } else {
                MyListResp myList2 = userHistoryAndListResp.getMyList();
                if (myList2 != null && (list = myList2.getList()) != null && (!list.isEmpty())) {
                    MyListResp myList3 = userHistoryAndListResp.getMyList();
                    d dVar6 = this.this$0;
                    String offset2 = myList3.getOffset();
                    dVar6.u = offset2 != null ? offset2 : "";
                    List<LibraryBookBean> list6 = myList3.getList();
                    if (list6 != null) {
                        d dVar7 = this.this$0;
                        dVar7.p.addAll(list6);
                        List<LibraryBookBean> list7 = list6;
                        ArrayList arrayList5 = new ArrayList(dd1.o(list7, 10));
                        Iterator<T> it3 = list7.iterator();
                        while (it3.hasNext()) {
                            arrayList5.add(new rs6((LibraryBookBean) it3.next()));
                        }
                        Boxing.boxBoolean(dVar7.n.addAll(arrayList5));
                    }
                    mr6 mr6Var = this.this$0.k;
                    List<LibraryBookBean> list8 = myList3.getList();
                    mr6Var.setValue(Boxing.boxBoolean((list8 != null ? list8.size() : 0) % this.this$0.t == 0));
                } else if (this.this$0.p.isEmpty() && (recommended = userHistoryAndListResp.getRecommended()) != null && (!recommended.isEmpty())) {
                    List<LibraryBookBean> recommended3 = userHistoryAndListResp.getRecommended();
                    ArrayList arrayList6 = new ArrayList(dd1.o(recommended3, 10));
                    Iterator<T> it4 = recommended3.iterator();
                    while (it4.hasNext()) {
                        arrayList6.add(new ss6((LibraryBookBean) it4.next()));
                    }
                    this.this$0.n.addAll(arrayList6);
                    this.this$0.k.setValue(Boxing.boxBoolean(false));
                } else {
                    this.this$0.k.setValue(Boxing.boxBoolean(false));
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1$2", f = "MyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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
            if (this.$isRefresh && this.this$0.n.isEmpty()) {
                this.this$0.g.setValue(UIStatus.STATE_SHOW_LOADING);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1$3", f = "MyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$getNetData$1$4", f = "MyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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
            dVar.r = false;
            dVar.q = false;
            com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/book/getUserHistoryAndList", new lf0(this.$isRefresh, dVar, 12));
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyListViewModel$getNetData$1(d dVar, boolean z, String str, Continuation<? super MyListViewModel$getNetData$1> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$isRefresh = z;
        this.$requestUserId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyListViewModel$getNetData$1(this.this$0, this.$isRefresh, this.$requestUserId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyListViewModel$getNetData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            j jVar = new j(new g(new h(new x39(new AnonymousClass1(this.this$0, this.$isRefresh, this.$requestUserId, null)), new AnonymousClass2(this.$isRefresh, this.this$0, null)), new AnonymousClass3(this.this$0, null)), new AnonymousClass4(this.this$0, this.$isRefresh, null));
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
