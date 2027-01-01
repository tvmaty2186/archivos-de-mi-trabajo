package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import android.util.SparseArray;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.manager.l;
import defpackage.b46;
import defpackage.cd1;
import defpackage.ej;
import defpackage.iq9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ofa;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pf0;
import defpackage.q21;
import defpackage.rf0;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.yg4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/Object;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$convertData$2", f = "ForYouNewBookViewModel.kt", i = {0, 0, 0}, l = {336}, m = "invokeSuspend", n = {"sourceList", "result", "startOffset"}, nl = {345}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class ForYouNewBookViewModel$convertData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Object>, Object> {
    final /* synthetic */ List<HallBookBean> $bookBeanList;
    final /* synthetic */ boolean $hasCoupons;
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$convertData$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/Object;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$convertData$2$2", f = "ForYouNewBookViewModel.kt", i = {}, l = {339}, m = "invokeSuspend", n = {}, nl = {341}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Object>, Object> {
        final /* synthetic */ boolean $hasCoupons;
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ List<rf0> $result;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, d dVar, boolean z2, List<rf0> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$isRefresh = z;
            this.this$0 = dVar;
            this.$hasCoupons = z2;
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$isRefresh, this.this$0, this.$hasCoupons, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<Object> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                boolean z = this.$isRefresh;
                d dVar = this.this$0;
                if (!z) {
                    return Boxing.boxBoolean(dVar.k.addAll(this.$result));
                }
                b0 b0Var = dVar.E;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$hasCoupons);
                this.label = 1;
                if (b0Var.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            this.this$0.k.setNewData(this.$result);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouNewBookViewModel$convertData$2(d dVar, List<HallBookBean> list, boolean z, boolean z2, Continuation<? super ForYouNewBookViewModel$convertData$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$bookBeanList = list;
        this.$isRefresh = z;
        this.$hasCoupons = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouNewBookViewModel$convertData$2(this.this$0, this.$bookBeanList, this.$isRefresh, this.$hasCoupons, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<Object> continuation) {
        return ((ForYouNewBookViewModel$convertData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int size;
        String str;
        SparseArray sparseArray;
        String playURL;
        Object next;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        Throwable th = null;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            return obj;
        }
        kotlin.b.b(obj);
        d dVar = this.this$0;
        List<HallBookBean> list = this.$bookBeanList;
        dVar.getClass();
        for (HallBookBean hallBookBean : list) {
            if (hallBookBean.is_preview() == 1 || hallBookBean.getOnline_at() > 0) {
                NoticeSubscribeEntity noticeSubscribeEntity = new NoticeSubscribeEntity();
                noticeSubscribeEntity.setOnlineTimestamp(Long.valueOf(hallBookBean.getOnline_at() * 1000));
                noticeSubscribeEntity.setBookName(hallBookBean.getBook_title());
                noticeSubscribeEntity.setBookId(hallBookBean.getBook_id());
                l lVar = xxa.a;
                noticeSubscribeEntity.setKey(lVar.z() + hallBookBean.getBook_id());
                noticeSubscribeEntity.setBookTitle(hallBookBean.getBook_title());
                noticeSubscribeEntity.setUserId(String.valueOf(lVar.z()));
                noticeSubscribeEntity.setRemindStatus(hallBookBean.getSet_remind());
                noticeSubscribeEntity.setBookPic(hallBookBean.getBook_pic());
                noticeSubscribeEntity.setBookType(hallBookBean.getBook_type());
                Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
                NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(hallBookBean.getBook_id());
                if (noticeSubscribeEntityC != null) {
                    noticeSubscribeEntity.setCouponStatus(noticeSubscribeEntityC.getCouponStatus());
                    noticeSubscribeEntity.setCouponsCount(noticeSubscribeEntityC.getCouponsCount());
                }
                ofa.s().a(noticeSubscribeEntity);
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = this.$isRefresh;
        d dVar2 = this.this$0;
        int i3 = 0;
        if (z) {
            ej ejVar = dVar2.q;
            if (ejVar != null) {
                ejVar.a();
            }
            size = 0;
        } else {
            size = dVar2.k.size();
        }
        List<HallBookBean> list2 = this.$bookBeanList;
        d dVar3 = this.this$0;
        int i4 = 0;
        for (Object obj2 : list2) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                Throwable th2 = th;
                cd1.n();
                throw th2;
            }
            HallBookBean hallBookBean2 = (HallBookBean) obj2;
            List<PlayInfo> decodeInfo = hallBookBean2.getDecodeInfo();
            if (decodeInfo == null || !(!decodeInfo.isEmpty())) {
                th = th;
            } else {
                Iterator<T> it = decodeInfo.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        th = th;
                        next = th;
                        break;
                    }
                    next = it.next();
                    Integer multiBit = ((PlayInfo) next).getMultiBit();
                    if ((multiBit != null ? multiBit.intValue() : 0) < 1) {
                        break;
                    }
                    th = th;
                }
                PlayInfo playInfo = (PlayInfo) next;
                if (playInfo == null) {
                    playInfo = decodeInfo.get(0);
                }
                hallBookBean2.setPlayInfo(playInfo);
            }
            String str2 = i4 + "-" + hallBookBean2.getBook_id();
            PlayInfo playInfo2 = hallBookBean2.getPlayInfo();
            if (playInfo2 != null) {
                playURL = playInfo2.getPlayURL();
            } else {
                str = th;
            }
            if (str == 0 || str.length() == 0) {
                str = playURL;
            } else {
                arrayList.add(new iq9(str, str2));
                ej ejVar2 = dVar3.q;
                if (ejVar2 == null || (sparseArray = ejVar2.c) == null) {
                    str = playURL;
                } else {
                    str = playURL;
                    sparseArray.put(i4 + size, str2);
                }
            }
            arrayList2.add(new pf0(hallBookBean2));
            i4 = i5;
            th = th;
        }
        ej ejVar3 = this.this$0.q;
        if (ejVar3 != null) {
            int size2 = arrayList.size();
            while (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                iq9 iq9Var = (iq9) obj3;
                String str3 = iq9Var.a;
                String str4 = iq9Var.b;
                str3.getClass();
                q21 q21Var = q21.a;
                String strD = q21.d(str3);
                ejVar3.m.put(str4, strD);
                ejVar3.k().addUrl(strD, str4);
            }
        }
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$isRefresh, this.this$0, this.$hasCoupons, arrayList2, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
        this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList2);
        this.I$0 = size;
        this.label = 1;
        Object objS = ki1.S(yg4Var, anonymousClass2, this);
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }
}
