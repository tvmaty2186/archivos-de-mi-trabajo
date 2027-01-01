package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.manager.l;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ofa;
import defpackage.ws1;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverDataHelper$Companion$asyncCacheBannerTrailerDataNew$1", f = "DiscoverDataHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DiscoverDataHelper$Companion$asyncCacheBannerTrailerDataNew$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<HallBookShelf> $list;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverDataHelper$Companion$asyncCacheBannerTrailerDataNew$1(ArrayList<HallBookShelf> arrayList, Continuation<? super DiscoverDataHelper$Companion$asyncCacheBannerTrailerDataNew$1> continuation) {
        super(2, continuation);
        this.$list = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverDataHelper$Companion$asyncCacheBannerTrailerDataNew$1(this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverDataHelper$Companion$asyncCacheBannerTrailerDataNew$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        a aVar = ip2.a;
        ArrayList<HallBookShelf> arrayList = this.$list;
        if (arrayList != null) {
            Iterator<HallBookShelf> it = arrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                HallBookShelf next = it.next();
                next.getClass();
                HallBookShelf hallBookShelf = next;
                int ui_style = hallBookShelf.getUi_style();
                if (ui_style != 5) {
                    switch (ui_style) {
                        case 1001:
                        case 1002:
                        case 1003:
                            ArrayList<HallBannerInfo> banners = hallBookShelf.getBanners();
                            if (banners != null) {
                                Iterator<HallBannerInfo> it2 = banners.iterator();
                                it2.getClass();
                                while (it2.hasNext()) {
                                    HallBannerInfo next2 = it2.next();
                                    next2.getClass();
                                    HallBannerInfo hallBannerInfo = next2;
                                    if (hallBannerInfo.getOnlineCountDown() > 0) {
                                        NoticeSubscribeEntity noticeSubscribeEntity = new NoticeSubscribeEntity();
                                        noticeSubscribeEntity.setOnlineTimestamp(Long.valueOf(hallBannerInfo.getOnlineAt() * 1000));
                                        noticeSubscribeEntity.setBookName(hallBannerInfo.getBookTitle());
                                        noticeSubscribeEntity.setBookId(hallBannerInfo.getBook_id());
                                        l lVar = xxa.a;
                                        noticeSubscribeEntity.setKey(lVar.z() + hallBannerInfo.getBook_id());
                                        noticeSubscribeEntity.setBookTitle(hallBannerInfo.getTitle());
                                        noticeSubscribeEntity.setUserId(String.valueOf(lVar.z()));
                                        noticeSubscribeEntity.setCouponStatus(hallBannerInfo.getCouponStatus());
                                        noticeSubscribeEntity.setRemindStatus(hallBannerInfo.getNetRemindState());
                                        noticeSubscribeEntity.setCouponsCount(hallBannerInfo.getCouponCount());
                                        noticeSubscribeEntity.setBookPic(hallBannerInfo.getBookPic());
                                        Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
                                        ofa.s().a(noticeSubscribeEntity);
                                    }
                                }
                            }
                            break;
                    }
                } else {
                    ArrayList<HallBookBean> books = hallBookShelf.getBooks();
                    if (books != null) {
                        Iterator<HallBookBean> it3 = books.iterator();
                        it3.getClass();
                        while (it3.hasNext()) {
                            HallBookBean next3 = it3.next();
                            next3.getClass();
                            HallBookBean hallBookBean = next3;
                            NoticeSubscribeEntity noticeSubscribeEntity2 = new NoticeSubscribeEntity();
                            noticeSubscribeEntity2.setOnlineTimestamp(Long.valueOf(hallBookBean.getOnline_at() * 1000));
                            noticeSubscribeEntity2.setBookName(hallBookBean.getBook_title());
                            noticeSubscribeEntity2.setBookId(hallBookBean.getBook_id());
                            l lVar2 = xxa.a;
                            noticeSubscribeEntity2.setKey(lVar2.z() + hallBookBean.getBook_id());
                            noticeSubscribeEntity2.setBookTitle(hallBookBean.getBook_title());
                            noticeSubscribeEntity2.setUserId(String.valueOf(lVar2.z()));
                            noticeSubscribeEntity2.setCouponStatus(hallBookBean.getGet_coupon_status());
                            noticeSubscribeEntity2.setRemindStatus(hallBookBean.getSet_remind());
                            noticeSubscribeEntity2.setCouponsCount(hallBookBean.getToday_received_coupons());
                            String book_pic = hallBookBean.getBook_pic();
                            if (book_pic == null) {
                                book_pic = "";
                            }
                            noticeSubscribeEntity2.setBookPic(book_pic);
                            Lazy lazy2 = com.newleaf.app.android.victor.notice.a.d;
                            ofa.s().a(noticeSubscribeEntity2);
                        }
                    }
                }
            }
        }
        return Unit.a;
    }
}
