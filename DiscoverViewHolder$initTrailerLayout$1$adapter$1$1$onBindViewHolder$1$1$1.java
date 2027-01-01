package com.newleaf.app.android.victor.hall.discover;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o95;
import defpackage.ofa;
import defpackage.rea;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.DiscoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1", f = "DiscoverViewHolder.kt", i = {0}, l = {TTAdConstant.IMAGE_MODE_1012}, m = "invokeSuspend", n = {"$this$launch"}, nl = {1013}, s = {"L$0"}, v = 2)
final class DiscoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallBookBean $item;
    final /* synthetic */ com.newleaf.app.android.victor.notice.c $noticeSubscribeManager;
    final /* synthetic */ o95 $this_apply;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1(com.newleaf.app.android.victor.notice.c cVar, HallBookBean hallBookBean, o95 o95Var, Continuation<? super DiscoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1> continuation) {
        super(2, continuation);
        this.$noticeSubscribeManager = cVar;
        this.$item = hallBookBean;
        this.$this_apply = o95Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1 discoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1 = new DiscoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1(this.$noticeSubscribeManager, this.$item, this.$this_apply, continuation);
        discoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1.L$0 = obj;
        return discoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        final int i3 = 1;
        if (i2 == 0) {
            kotlin.b.b(obj);
            com.newleaf.app.android.victor.notice.c cVar = this.$noticeSubscribeManager;
            String book_id = this.$item.getBook_id();
            book_id.getClass();
            this.L$0 = ws1Var;
            this.label = 1;
            obj = cVar.m(book_id, this);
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
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            return Unit.a;
        }
        boolean zBooleanValue = bool.booleanValue();
        final HallBookBean hallBookBean = this.$item;
        com.newleaf.app.android.victor.notice.c cVar2 = this.$noticeSubscribeManager;
        o95 o95Var = this.$this_apply;
        try {
            if (zBooleanValue) {
                Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
                com.newleaf.app.android.victor.notice.a aVarS = ofa.s();
                String book_id2 = hallBookBean.getBook_id();
                book_id2.getClass();
                NoticeSubscribeEntity noticeSubscribeEntityC = aVarS.c(book_id2);
                final int i4 = 0;
                int couponStatus = noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getCouponStatus() : 0;
                String book_id3 = hallBookBean.getBook_id();
                book_id3.getClass();
                cVar2.e(book_id3, Boxing.boxInt(couponStatus), new Function1() { // from class: uu2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i5 = i4;
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        switch (i5) {
                            case 0:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(0);
                                }
                                break;
                            case 1:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(1);
                                }
                                break;
                            default:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(1);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
            } else if (hallBookBean.getOnline_at() <= 0) {
                String book_id4 = hallBookBean.getBook_id();
                book_id4.getClass();
                final int i5 = 2;
                cVar2.p(book_id4, new Function1() { // from class: uu2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i6 = i5;
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        switch (i6) {
                            case 0:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(0);
                                }
                                break;
                            case 1:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(1);
                                }
                                break;
                            default:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(1);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
            } else if (System.currentTimeMillis() / 1000 > hallBookBean.getOnline_at()) {
                rea.j(o95Var.r.getContext().getString(R.string.book_already_online));
            } else {
                String book_id5 = hallBookBean.getBook_id();
                book_id5.getClass();
                cVar2.k(book_id5, new Function1() { // from class: uu2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i6 = i3;
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        switch (i6) {
                            case 0:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(0);
                                }
                                break;
                            case 1:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(1);
                                }
                                break;
                            default:
                                if (zBooleanValue2) {
                                    hallBookBean.setSet_remind(1);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
