package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import defpackage.b46;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mf4;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$notifyItemCollect$1", f = "DiscoverCategoryViewModelV2.kt", i = {0, 0, 0, 0, 0, 0}, l = {931}, m = "invokeSuspend", n = {"bannerViewModel", "banners", "splitString", "hasChanged", "targetCollect", "$i$f$runOnMain"}, nl = {934}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 2)
final class DiscoverCategoryViewModelV2$notifyItemCollect$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $eventMsg;
    final /* synthetic */ boolean $isCollect;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModelV2$notifyItemCollect$1(b bVar, String str, boolean z, Continuation<? super DiscoverCategoryViewModelV2$notifyItemCollect$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$eventMsg = str;
        this.$isCollect = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverCategoryViewModelV2$notifyItemCollect$1(this.this$0, this.$eventMsg, this.$isCollect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModelV2$notifyItemCollect$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HallBookShelf hallBookShelf;
        ArrayList<HallBannerInfo> banners;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Object objFirstOrNull = CollectionsKt.firstOrNull(this.this$0.f2035i);
            String str = this.$eventMsg;
            if (str != null && str.length() > 0 && (objFirstOrNull instanceof mf4) && (banners = (hallBookShelf = ((mf4) objFirstOrNull).b).getBanners()) != null && (!banners.isEmpty())) {
                ArrayList<HallBannerInfo> banners2 = hallBookShelf.getBanners();
                boolean z = this.$isCollect;
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                if (StringsKt.M(this.$eventMsg, ",", false)) {
                    List listSplit$default = StringsKt__StringsKt.split$default(this.$eventMsg, new String[]{","}, false, 0, 6, null);
                    ArrayList arrayList = new ArrayList(dd1.o(listSplit$default, 10));
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        arrayList.add(StringsKt.x0((String) it.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        if (((String) obj2).length() > 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    Set setT0 = CollectionsKt.t0(arrayList2);
                    if (banners2 != null) {
                        int size2 = banners2.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            HallBannerInfo hallBannerInfo = banners2.get(i4);
                            i4++;
                            HallBannerInfo hallBannerInfo2 = hallBannerInfo;
                            String book_id = hallBannerInfo2.getBook_id();
                            if (book_id != null && setT0.contains(book_id) && hallBannerInfo2.is_collect() != z) {
                                hallBannerInfo2.set_collect(z ? 1 : 0);
                                ref$BooleanRef.element = true;
                            }
                        }
                    }
                } else if (banners2 != null) {
                    String str2 = this.$eventMsg;
                    int size3 = banners2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        HallBannerInfo hallBannerInfo3 = banners2.get(i5);
                        i5++;
                        HallBannerInfo hallBannerInfo4 = hallBannerInfo3;
                        if (TextUtils.equals(str2, hallBannerInfo4.getBook_id()) && hallBannerInfo4.is_collect() != z) {
                            hallBannerInfo4.set_collect(z ? 1 : 0);
                            ref$BooleanRef.element = true;
                        }
                    }
                }
                if (ref$BooleanRef.element) {
                    b bVar = this.this$0;
                    pa2 pa2Var = ow2.a;
                    yg4 yg4Var = b46.a;
                    DiscoverCategoryViewModelV2$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1 discoverCategoryViewModelV2$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1 = new DiscoverCategoryViewModelV2$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1(null, bVar);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(objFirstOrNull);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(banners2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(",");
                    this.L$3 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
                    this.I$0 = z ? 1 : 0;
                    this.I$1 = 0;
                    this.label = 1;
                    if (ki1.S(yg4Var, discoverCategoryViewModelV2$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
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
