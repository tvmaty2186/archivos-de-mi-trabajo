package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import android.os.SystemClock;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.ForYouResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouViewModel$getData$2", f = "ForYouViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {232, 270, 273}, m = "invokeSuspend", n = {"cacheVideoList", "videoMap", "videoJson", "apiServer", "requestTime", "cacheVideoList", "videoMap", "videoJson", "apiServer", "ret", "list", "requestTime", "it", "$i$a$-let-ForYouViewModel$getData$2$5", "cacheVideoList", "videoMap", "videoJson", "apiServer", "ret", "list", "requestTime"}, nl = {243, 272, 298}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"}, v = 2)
final class ForYouViewModel$getData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ForYouChannelInfo $channelInfo;
    final /* synthetic */ boolean $isDelay;
    final /* synthetic */ boolean $isFirstLoad;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $pushBookId;
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ f this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouViewModel$getData$2$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouViewModel$getData$2$6", f = "ForYouViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFirstLoad;
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ ArrayList<HallBookBean> $list;
        final /* synthetic */ BaseResp<ForYouResp> $ret;
        int label;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(ArrayList<HallBookBean> arrayList, boolean z, f fVar, boolean z2, BaseResp<ForYouResp> baseResp, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$list = arrayList;
            this.$isRefresh = z;
            this.this$0 = fVar;
            this.$isFirstLoad = z2;
            this.$ret = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$list, this.$isRefresh, this.this$0, this.$isFirstLoad, this.$ret, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            a aVar;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            boolean zIsEmpty = this.$list.isEmpty();
            boolean z = this.$isRefresh;
            f fVar = this.this$0;
            if (zIsEmpty) {
                if (z) {
                    fVar.b.setValue(Boxing.boxInt(4));
                } else {
                    fVar.n = SystemClock.elapsedRealtime();
                    this.this$0.b.setValue(Boxing.boxInt(7));
                }
            } else if (z) {
                fVar.f2054i.setNewData(this.$list);
                f.k(this.this$0, this.$list);
                this.this$0.b.setValue(Boxing.boxInt(2));
            } else {
                fVar.f2054i.addAll(this.$list);
                this.this$0.b.setValue(Boxing.boxInt(3));
            }
            if (this.$isFirstLoad && this.$isRefresh && (aVar = this.this$0.v) != null) {
                aVar.j(this.$ret.data.getWatchContinueInfo());
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouViewModel$getData$2(boolean z, f fVar, ForYouChannelInfo forYouChannelInfo, boolean z2, String str, boolean z3, Continuation<? super ForYouViewModel$getData$2> continuation) {
        super(2, continuation);
        this.$isRefresh = z;
        this.this$0 = fVar;
        this.$channelInfo = forYouChannelInfo;
        this.$isFirstLoad = z2;
        this.$pushBookId = str;
        this.$isDelay = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouViewModel$getData$2(this.$isRefresh, this.this$0, this.$channelInfo, this.$isFirstLoad, this.$pushBookId, this.$isDelay, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouViewModel$getData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x021e, code lost:
    
        if (defpackage.ki1.S(r4, r4, r20) == r1) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouViewModel$getData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
