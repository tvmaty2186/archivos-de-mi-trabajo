package com.newleaf.app.android.victor.library.viewmodel;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.library.bean.NewMyListPlaylistsResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getWatchListData$2", f = "NewMyListViewModel.kt", i = {1, 1, 1}, l = {376, 387}, m = "invokeSuspend", n = {"response", "data", "playlists"}, nl = {380, TTAdConstant.DOWNLOAD_APP_INFO_CODE}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class NewMyListViewModel$getWatchListData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ int $requestGeneration;
    final /* synthetic */ int $requestPage;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getWatchListData$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getWatchListData$2$1", f = "NewMyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ NewMyListPlaylistsResp $data;
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ List<SeriesCombineInfo> $playlists;
        final /* synthetic */ int $requestGeneration;
        final /* synthetic */ int $requestPage;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i2, e eVar, boolean z, List<SeriesCombineInfo> list, int i3, NewMyListPlaylistsResp newMyListPlaylistsResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestGeneration = i2;
            this.this$0 = eVar;
            this.$isRefresh = z;
            this.$playlists = list;
            this.$requestPage = i3;
            this.$data = newMyListPlaylistsResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestGeneration, this.this$0, this.$isRefresh, this.$playlists, this.$requestPage, this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            int i2 = this.$requestGeneration;
            e eVar = this.this$0;
            if (i2 != eVar.N) {
                return Unit.a;
            }
            boolean z = this.$isRefresh;
            ObservableArrayList observableArrayList = eVar.w;
            if (z) {
                observableArrayList.setNewData(this.$playlists);
            } else {
                Boxing.boxBoolean(observableArrayList.addAll(this.$playlists));
            }
            e eVar2 = this.this$0;
            eVar2.K = this.$requestPage + 1;
            eVar2.M = true;
            eVar2.L = false;
            NewMyListPlaylistsResp newMyListPlaylistsResp = this.$data;
            eVar2.y = newMyListPlaylistsResp != null ? newMyListPlaylistsResp.getTotal() : 0;
            mr6 mr6Var = this.this$0.p;
            NewMyListPlaylistsResp newMyListPlaylistsResp2 = this.$data;
            mr6Var.setValue(newMyListPlaylistsResp2 != null ? newMyListPlaylistsResp2.getEmptyText() : null);
            mr6 mr6Var2 = this.this$0.l;
            NewMyListPlaylistsResp newMyListPlaylistsResp3 = this.$data;
            mr6Var2.setValue(Boxing.boxBoolean(((newMyListPlaylistsResp3 != null ? newMyListPlaylistsResp3.isFinished() : 1) == 1 || this.$playlists.isEmpty()) ? false : true));
            this.this$0.o.setValue(Boxing.boxBoolean(false));
            this.this$0.n.setValue(Boxing.boxBoolean(true));
            this.this$0.m.setValue(Boxing.boxBoolean(this.$isRefresh));
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListViewModel$getWatchListData$2(int i2, e eVar, int i3, boolean z, Continuation<? super NewMyListViewModel$getWatchListData$2> continuation) {
        super(2, continuation);
        this.$requestPage = i2;
        this.this$0 = eVar;
        this.$requestGeneration = i3;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMyListViewModel$getWatchListData$2(this.$requestPage, this.this$0, this.$requestGeneration, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NewMyListViewModel$getWatchListData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e0, code lost:
    
        if (defpackage.ki1.S(r3, r6, r37) == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r38) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$getWatchListData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
