package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.player.bean.Cast;
import defpackage.cd1;
import defpackage.j2b;
import defpackage.k08;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.SameCastViewModel$getSeeAllNetData$2", f = "SameCastViewModel.kt", i = {0, 1, 1}, l = {86, 90}, m = "invokeSuspend", n = {"bookId", "bookId", "ret"}, nl = {85, 114}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class SameCastViewModel$getSeeAllNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.viewmodel.SameCastViewModel$getSeeAllNetData$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.SameCastViewModel$getSeeAllNetData$2$1", f = "SameCastViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ BaseResp<List<Cast>> $ret;
        int label;
        final /* synthetic */ g this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, BaseResp<List<Cast>> baseResp, g gVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isRefresh = z;
            this.$ret = baseResp;
            this.this$0 = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isRefresh, this.$ret, this.this$0, continuation);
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
            int i2 = 0;
            if (this.$isRefresh) {
                ArrayList arrayList = new ArrayList();
                List<Cast> list = this.$ret.data;
                list.getClass();
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        cd1.n();
                        throw null;
                    }
                    Cast cast = (Cast) obj2;
                    int openSeeAll = cast.getOpenSeeAll();
                    List<HallBookBean> book_info = cast.getBook_info();
                    if (book_info == null) {
                        book_info = new ArrayList<>();
                    }
                    arrayList.add(new k08(cast, openSeeAll, book_info));
                    i2 = i3;
                }
                this.this$0.f2055h.setNewData(arrayList);
            } else {
                List<Cast> list2 = this.$ret.data;
                list2.getClass();
                g gVar = this.this$0;
                for (Object obj3 : list2) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        cd1.n();
                        throw null;
                    }
                    Cast cast2 = (Cast) obj3;
                    ObservableArrayList observableArrayList = gVar.f2055h;
                    int openSeeAll2 = cast2.getOpenSeeAll();
                    List<HallBookBean> book_info2 = cast2.getBook_info();
                    if (book_info2 == null) {
                        book_info2 = new ArrayList<>();
                    }
                    observableArrayList.add(new k08(cast2, openSeeAll2, book_info2));
                    i2 = i4;
                }
            }
            if (this.this$0.f2055h.isEmpty() && this.$isRefresh) {
                this.this$0.g.setValue(UIStatus.STATE_EMPTY_DATA);
            } else {
                this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SameCastViewModel$getSeeAllNetData$2(g gVar, boolean z, Continuation<? super SameCastViewModel$getSeeAllNetData$2> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SameCastViewModel$getSeeAllNetData$2(this.this$0, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SameCastViewModel$getSeeAllNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0121, code lost:
    
        if (defpackage.ki1.S(r3, r5, r11) == r0) goto L47;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.foryou.viewmodel.SameCastViewModel$getSeeAllNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
