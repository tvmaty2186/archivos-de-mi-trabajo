package com.newleaf.app.android.victor.profile.wallet.bill.viewmodel;

import android.app.Activity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.BaseBillRecordModel;
import com.newleaf.app.android.victor.bean.BillFilterInfo;
import com.newleaf.app.android.victor.bean.BillFilterOptionInfo;
import com.newleaf.app.android.victor.bean.BillRecordEntity;
import com.newleaf.app.android.victor.bean.BillRecordFirstContentModel;
import com.newleaf.app.android.victor.bean.BillRecordInfo;
import com.newleaf.app.android.victor.bean.BillRecordLastContentModel;
import com.newleaf.app.android.victor.bean.BillRecordMiddleContentModel;
import com.newleaf.app.android.victor.bean.BillRecordTitleModel;
import defpackage.c94;
import defpackage.cd1;
import defpackage.ed8;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.o57;
import defpackage.os6;
import defpackage.ws1;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.BillRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1", f = "BillRecordViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class BillRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, a aVar, boolean z) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.this$0 = aVar;
        this.$isRefresh$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BillRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1 billRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1 = new BillRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.this$0, this.$isRefresh$inlined);
        billRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return billRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BillRecordViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02f8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        BillRecordInfo info;
        m55.getCOROUTINE_SUSPENDED();
        Throwable th = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        BillRecordEntity billRecordEntity = (BillRecordEntity) this.$resp$inlined.data;
        if (billRecordEntity != null) {
            a aVar = this.this$0;
            List<BillFilterInfo> filter = billRecordEntity.getFilter();
            ObservableArrayList observableArrayList = aVar.f2311i;
            if (observableArrayList.isEmpty() && filter != null) {
                List<BillFilterInfo> list = filter;
                if (!list.isEmpty()) {
                    Iterator<T> it = filter.iterator();
                    while (it.hasNext()) {
                        List<BillFilterOptionInfo> options = ((BillFilterInfo) it.next()).getOptions();
                        if (options != null) {
                            int i2 = 0;
                            for (Object obj2 : options) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                BillFilterOptionInfo billFilterOptionInfo = (BillFilterOptionInfo) obj2;
                                billFilterOptionInfo.setSelected(i2 == 0);
                                billFilterOptionInfo.setClicked(false);
                                i2 = i3;
                            }
                        }
                    }
                    observableArrayList.setNewData(list);
                }
            }
            boolean z = this.$isRefresh$inlined;
            a aVar2 = this.this$0;
            if (z) {
                List<BillRecordInfo> lists = billRecordEntity.getLists();
                mr6 mr6Var = aVar2.j;
                ObservableArrayList observableArrayList2 = aVar2.f2310h;
                mr6 mr6Var2 = aVar2.l;
                List<BillRecordInfo> list2 = lists;
                ed8 ed8Var = ed8.a;
                if (list2 == null || list2.isEmpty()) {
                    Activity activityD = os6.a.d();
                    activityD.getClass();
                    if (!c94.b(activityD)) {
                        observableArrayList2.setNewData(cd1.e(ed8Var));
                    }
                    mr6Var.setValue(UIStatus.STATE_EMPTY_DATA);
                    mr6Var2.setValue(Boolean.FALSE);
                } else {
                    aVar2.m++;
                    try {
                        ArrayList arrayList = new ArrayList();
                        LinkedHashMap linkedHashMapL = aVar2.l(lists);
                        if (linkedHashMapL != null) {
                            for (Map.Entry entry : linkedHashMapL.entrySet()) {
                                String str = (String) entry.getKey();
                                List list3 = (List) entry.getValue();
                                Throwable th2 = th;
                                arrayList.add(new BillRecordTitleModel(str));
                                if (list3.size() > 1) {
                                    int i4 = 0;
                                    for (Object obj3 : list3) {
                                        int i5 = i4 + 1;
                                        if (i4 < 0) {
                                            cd1.n();
                                            throw th2;
                                        }
                                        BillRecordInfo billRecordInfo = (BillRecordInfo) obj3;
                                        if (i4 == 0) {
                                            arrayList.add(new BillRecordFirstContentModel(billRecordInfo));
                                        } else if (billRecordInfo.getIsLastItem()) {
                                            arrayList.add(new BillRecordLastContentModel(billRecordInfo));
                                        } else {
                                            arrayList.add(new BillRecordMiddleContentModel(billRecordInfo));
                                        }
                                        i4 = i5;
                                    }
                                } else {
                                    BillRecordInfo billRecordInfo2 = (BillRecordInfo) CollectionsKt.R(0, list3);
                                    if (billRecordInfo2 != null) {
                                        arrayList.add(new BillRecordMiddleContentModel(billRecordInfo2));
                                    }
                                }
                                th = th2;
                            }
                        }
                        Activity activityD2 = os6.a.d();
                        activityD2.getClass();
                        if (!c94.b(activityD2)) {
                            arrayList.add(0, ed8Var);
                        }
                        observableArrayList2.setNewData(arrayList);
                    } catch (Exception e) {
                        yz0.n(e, "dealFirstData error=", aVar2.g);
                    }
                    if (lists.size() % aVar2.n == 0) {
                        mr6Var2.setValue(Boolean.TRUE);
                    } else {
                        observableArrayList2.add(new o57(ji1.o(R.string.no_more_hint), 2));
                        mr6Var2.setValue(Boolean.FALSE);
                    }
                    mr6Var.setValue(UIStatus.STATE_HIDE_LOADING);
                }
            } else {
                List<BillRecordInfo> lists2 = billRecordEntity.getLists();
                aVar2.getClass();
                mr6 mr6Var3 = aVar2.l;
                ObservableArrayList observableArrayList3 = aVar2.f2310h;
                List<BillRecordInfo> list4 = lists2;
                if (list4 == null || list4.isEmpty()) {
                    observableArrayList3.add(new o57(ji1.o(R.string.no_more_hint), 2));
                    mr6Var3.setValue(Boolean.FALSE);
                } else {
                    aVar2.m++;
                    try {
                        Object objW = CollectionsKt.W(observableArrayList3);
                        LinkedHashMap linkedHashMapL2 = aVar2.l(lists2);
                        ArrayList arrayList2 = new ArrayList();
                        if (linkedHashMapL2 != null) {
                            for (Map.Entry entry2 : linkedHashMapL2.entrySet()) {
                                String str2 = (String) entry2.getKey();
                                List list5 = (List) entry2.getValue();
                                BaseBillRecordModel baseBillRecordModel = objW instanceof BaseBillRecordModel ? (BaseBillRecordModel) objW : null;
                                if (Intrinsics.b((baseBillRecordModel == null || (info = baseBillRecordModel.getInfo()) == null) ? null : info.getFormatTime(), str2)) {
                                    observableArrayList3.remove(objW);
                                    if (((BaseBillRecordModel) objW).getInfo().getIsOnlyItem()) {
                                        ((BaseBillRecordModel) objW).getInfo().setOnlyItem(false);
                                        arrayList2.add(new BillRecordFirstContentModel(((BaseBillRecordModel) objW).getInfo()));
                                    } else {
                                        ((BaseBillRecordModel) objW).getInfo().setLastItem(false);
                                        arrayList2.add(new BillRecordMiddleContentModel(((BaseBillRecordModel) objW).getInfo()));
                                    }
                                    int i6 = 0;
                                    for (Object obj4 : list5) {
                                        int i7 = i6 + 1;
                                        if (i6 < 0) {
                                            cd1.n();
                                            throw null;
                                        }
                                        BillRecordInfo billRecordInfo3 = (BillRecordInfo) obj4;
                                        if (billRecordInfo3.getIsLastItem()) {
                                            arrayList2.add(new BillRecordLastContentModel(billRecordInfo3));
                                        } else {
                                            arrayList2.add(new BillRecordMiddleContentModel(billRecordInfo3));
                                        }
                                        i6 = i7;
                                    }
                                } else {
                                    arrayList2.add(new BillRecordTitleModel(str2));
                                    if (list5.size() > 1) {
                                        int i8 = 0;
                                        for (Object obj5 : list5) {
                                            int i9 = i8 + 1;
                                            if (i8 < 0) {
                                                cd1.n();
                                                throw null;
                                            }
                                            BillRecordInfo billRecordInfo4 = (BillRecordInfo) obj5;
                                            if (i8 == 0) {
                                                arrayList2.add(new BillRecordFirstContentModel(billRecordInfo4));
                                            } else if (billRecordInfo4.getIsLastItem()) {
                                                arrayList2.add(new BillRecordLastContentModel(billRecordInfo4));
                                            } else {
                                                arrayList2.add(new BillRecordMiddleContentModel(billRecordInfo4));
                                            }
                                            i8 = i9;
                                        }
                                    } else {
                                        BillRecordInfo billRecordInfo5 = (BillRecordInfo) CollectionsKt.R(0, list5);
                                        if (billRecordInfo5 != null) {
                                            arrayList2.add(new BillRecordMiddleContentModel(billRecordInfo5));
                                        }
                                    }
                                }
                            }
                        }
                        observableArrayList3.addAll(arrayList2);
                    } catch (Exception e2) {
                        yz0.n(e2, "dealFirstData error=", aVar2.g);
                    }
                    if (lists2.size() % aVar2.n == 0) {
                        mr6Var3.setValue(Boolean.TRUE);
                    } else {
                        observableArrayList3.add(new o57(ji1.o(R.string.no_more_hint), 2));
                        mr6Var3.setValue(Boolean.FALSE);
                    }
                }
                aVar2.k.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
            }
        }
        return Unit.a;
    }
}
