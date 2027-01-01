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
import defpackage.ts6;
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
import kotlin.collections.EmptyList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1", f = "NewMyListViewModel.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, nl = {335}, s = {}, v = 2)
final class NewMyListViewModel$getNetData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ long $requestSavedVersion;
    final /* synthetic */ String $requestUserId;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$1", f = "NewMyListViewModel.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, nl = {201}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ long $requestSavedVersion;
        final /* synthetic */ String $requestUserId;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, boolean z, String str, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = eVar;
            this.$isRefresh = z;
            this.$requestUserId = str;
            this.$requestSavedVersion = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$isRefresh, this.$requestUserId, this.$requestSavedVersion, continuation);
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
                e eVar = this.this$0;
                int i3 = eVar.I;
                String str = this.$isRefresh ? "" : eVar.J;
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
            this.this$0.B = false;
            UserHistoryAndListResp userHistoryAndListResp = (UserHistoryAndListResp) baseResp.data;
            xxa.a.D0(this.$requestUserId, userHistoryAndListResp.getTest_group());
            if (this.$isRefresh) {
                e eVar2 = this.this$0;
                MyListResp myList = userHistoryAndListResp.getMyList();
                eVar2.x = myList != null ? myList.getTotal() : 0;
                this.this$0.z = false;
                ExecutorService executorService = od8.a;
                od8.d(PvPage.History, 0, 6);
                od8.d(PvPage.Library, 0, 6);
                this.this$0.r.setValue(userHistoryAndListResp.getVipSubCfg());
                VoteNextSeasonBean voting_for_next_season = userHistoryAndListResp.getVoting_for_next_season();
                if (voting_for_next_season != null) {
                    VoteNextSeasonBean.initCountdownEndTime$default(voting_for_next_season, 0L, 1, null);
                }
                this.this$0.R.setValue(userHistoryAndListResp.getVoting_for_next_season());
                this.this$0.H = !(userHistoryAndListResp.getBrowsingHistory() == 1);
                List<LibraryBookBean> myHistory = userHistoryAndListResp.getMyHistory();
                if (myHistory == null || !(!myHistory.isEmpty())) {
                    this.this$0.u.clear();
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(userHistoryAndListResp.getMyHistory());
                    if (userHistoryAndListResp.getMoreHistory() == 1) {
                        arrayList.add(w5b.a);
                    }
                    this.this$0.u.setNewData(arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                e eVar3 = this.this$0;
                MyListResp myList2 = userHistoryAndListResp.getMyList();
                List<LibraryBookBean> list2 = myList2 != null ? myList2.getList() : null;
                if (list2 == null) {
                    list2 = EmptyList.INSTANCE;
                }
                ObservableArrayList observableArrayList = eVar3.v;
                if (!e.r(observableArrayList, list2)) {
                    observableArrayList.setNewData(list2);
                }
                MyListResp myList3 = userHistoryAndListResp.getMyList();
                if (myList3 != null) {
                    e eVar4 = this.this$0;
                    String offset = myList3.getOffset();
                    eVar4.J = offset != null ? offset : "";
                    List<LibraryBookBean> list3 = myList3.getList();
                    if (list3 != null && (!list3.isEmpty())) {
                        List<LibraryBookBean> list4 = myList3.getList();
                        ArrayList arrayList3 = new ArrayList(dd1.o(list4, 10));
                        Iterator<T> it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(new rs6((LibraryBookBean) it.next()));
                        }
                        arrayList2.addAll(arrayList3);
                        eVar4.k.setValue(Boxing.boxBoolean(arrayList3.size() % eVar4.I == 0));
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(qs6.a);
                    List<LibraryBookBean> recommended2 = userHistoryAndListResp.getRecommended();
                    if (recommended2 != null) {
                        e eVar5 = this.this$0;
                        if (!recommended2.isEmpty()) {
                            arrayList2.add(ts6.a);
                            List<LibraryBookBean> list5 = recommended2;
                            ArrayList arrayList4 = new ArrayList(dd1.o(list5, 10));
                            Iterator<T> it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(new ss6((LibraryBookBean) it2.next()));
                            }
                            arrayList2.addAll(arrayList4);
                            eVar5.k.setValue(Boxing.boxBoolean(false));
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    e eVar6 = this.this$0;
                    ObservableArrayList observableArrayList2 = eVar6.t;
                    if (e.r(observableArrayList2, arrayList2)) {
                        observableArrayList2.notifyChanged();
                    } else {
                        int i4 = eVar6.P + 1;
                        eVar6.P = i4;
                        if (arrayList2.size() <= 12) {
                            observableArrayList2.setNewData(arrayList2);
                        } else {
                            List listL0 = CollectionsKt.l0(arrayList2, 12);
                            List listJ = CollectionsKt.J(arrayList2, 12);
                            observableArrayList2.setNewData(listL0);
                            mv mvVar = new mv(i4, eVar6, listL0, listJ, 4);
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler == null || !mainHandler.post(mvVar)) {
                                mvVar.run();
                            }
                        }
                    }
                }
                e eVar7 = this.this$0;
                eVar7.D = this.$requestSavedVersion;
                eVar7.s.setValue(Boxing.boxBoolean(true));
            } else {
                MyListResp myList4 = userHistoryAndListResp.getMyList();
                if (myList4 != null && (list = myList4.getList()) != null && (!list.isEmpty())) {
                    MyListResp myList5 = userHistoryAndListResp.getMyList();
                    this.this$0.x = myList5.getTotal();
                    e eVar8 = this.this$0;
                    String offset2 = myList5.getOffset();
                    eVar8.J = offset2 != null ? offset2 : "";
                    List<LibraryBookBean> list6 = myList5.getList();
                    if (list6 != null) {
                        e eVar9 = this.this$0;
                        List<LibraryBookBean> list7 = list6;
                        Iterator<T> it3 = list7.iterator();
                        while (it3.hasNext()) {
                            ((LibraryBookBean) it3.next()).setCheck(eVar9.z);
                        }
                        boolean z = eVar9.z;
                        ArrayList arrayList5 = eVar9.f2124h;
                        if (z) {
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj2 : list7) {
                                if (!arrayList5.contains((LibraryBookBean) obj2)) {
                                    arrayList6.add(obj2);
                                }
                            }
                            arrayList5.addAll(arrayList6);
                        }
                        eVar9.v.addAll(list6);
                        ArrayList arrayList7 = new ArrayList(dd1.o(list7, 10));
                        Iterator<T> it4 = list7.iterator();
                        while (it4.hasNext()) {
                            arrayList7.add(new rs6((LibraryBookBean) it4.next()));
                        }
                        Boxing.boxBoolean(eVar9.t.addAll(arrayList7));
                    }
                    mr6 mr6Var = this.this$0.k;
                    List<LibraryBookBean> list8 = myList5.getList();
                    mr6Var.setValue(Boxing.boxBoolean((list8 != null ? list8.size() : 0) % this.this$0.I == 0));
                } else if (this.this$0.v.isEmpty() && (recommended = userHistoryAndListResp.getRecommended()) != null && (!recommended.isEmpty())) {
                    List<LibraryBookBean> recommended3 = userHistoryAndListResp.getRecommended();
                    ArrayList arrayList8 = new ArrayList(dd1.o(recommended3, 10));
                    Iterator<T> it5 = recommended3.iterator();
                    while (it5.hasNext()) {
                        arrayList8.add(new ss6((LibraryBookBean) it5.next()));
                    }
                    this.this$0.t.addAll(arrayList8);
                    this.this$0.k.setValue(Boxing.boxBoolean(false));
                } else {
                    this.this$0.k.setValue(Boxing.boxBoolean(false));
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$2", f = "NewMyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, e eVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$isRefresh = z;
            this.this$0 = eVar;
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
            if (this.$isRefresh && this.this$0.t.isEmpty()) {
                this.this$0.g.setValue(UIStatus.STATE_SHOW_LOADING);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$3", f = "NewMyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements u44 {
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(e eVar, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.this$0 = eVar;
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

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$4", f = "NewMyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements u44 {
        final /* synthetic */ boolean $isRefresh;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(e eVar, boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.this$0 = eVar;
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
            e eVar = this.this$0;
            eVar.B = false;
            com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/book/getUserHistoryAndList", new lf0(this.$isRefresh, eVar, 14));
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "cause", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getNetData$1$5", f = "NewMyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass5 extends SuspendLambda implements u44 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(e eVar, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.this$0 = eVar;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, continuation);
            anonymousClass5.L$0 = th;
            return anonymousClass5.invokeSuspend(Unit.a);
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
            e eVar = this.this$0;
            eVar.G = false;
            boolean z = eVar.E;
            eVar.E = false;
            if (th == null && z && eVar.D != eVar.C) {
                eVar.o(true);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListViewModel$getNetData$1(e eVar, boolean z, String str, long j, Continuation<? super NewMyListViewModel$getNetData$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$isRefresh = z;
        this.$requestUserId = str;
        this.$requestSavedVersion = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMyListViewModel$getNetData$1(this.this$0, this.$isRefresh, this.$requestUserId, this.$requestSavedVersion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NewMyListViewModel$getNetData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            g gVar = new g(new j(new g(new h(new x39(new AnonymousClass1(this.this$0, this.$isRefresh, this.$requestUserId, this.$requestSavedVersion, null)), new AnonymousClass2(this.$isRefresh, this.this$0, null)), new AnonymousClass3(this.this$0, null)), new AnonymousClass4(this.this$0, this.$isRefresh, null)), new AnonymousClass5(this.this$0, null));
            this.label = 1;
            if (kotlinx.coroutines.flow.e.e(gVar, this) == coroutine_suspended) {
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
