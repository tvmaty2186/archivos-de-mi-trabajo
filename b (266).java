package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.util.LruCache;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import defpackage.ag4;
import defpackage.b21;
import defpackage.b46;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.op0;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.rv;
import defpackage.u82;
import defpackage.ve1;
import defpackage.xo2;
import defpackage.ya1;
import defpackage.yg4;
import defpackage.yo2;
import defpackage.yt9;
import defpackage.z11;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.newleaf.app.android.victor.hall.discover.viewmodel.c {
    public static final /* synthetic */ int R = 0;
    public Function1 G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean N;
    public yt9 O;
    public final mr6 B = new mr6();
    public final mr6 C = new mr6();
    public final mr6 D = new mr6();
    public final mr6 E = new mr6();
    public final mr6 F = new mr6();
    public String L = "";
    public final ArrayList M = new ArrayList();
    public boolean P = true;
    public final LruCache Q = new LruCache(10);

    public static String A(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) it.next();
            Iterable list2 = discoverCategoryInfo.getList();
            if (list2 == null) {
                list2 = EmptyList.INSTANCE;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                FilterTagInfo filterTagInfo = (FilterTagInfo) obj;
                if (filterTagInfo.isSelect() && !filterTagInfo.isAll()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                String id = ((FilterTagInfo) obj2).getId();
                if (id != null) {
                    arrayList3.add(id);
                }
            }
            List listH0 = CollectionsKt.h0(arrayList3);
            String str = listH0.isEmpty() ? null : discoverCategoryInfo.getCategoryType() + ":" + discoverCategoryInfo.getSortNum() + ":" + CollectionsKt.U(listH0, ",", null, null, null, 62);
            if (str != null) {
                arrayList.add(str);
            }
        }
        String strU = CollectionsKt.U(CollectionsKt.h0(arrayList), ";", null, null, null, 62);
        return strU.length() == 0 ? "all" : strU;
    }

    public static void F(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty() || !z) {
            return;
        }
        if (CollectionsKt.firstOrNull(arrayList) instanceof ag4) {
            arrayList.set(0, new ag4(""));
        } else {
            arrayList.add(0, new ag4(""));
        }
    }

    public static void H(b bVar, RefreshScene refreshScene, RequestScene requestScene, int i2) {
        boolean z = (i2 & 1) != 0;
        RefreshScene refreshScene2 = (i2 & 2) != 0 ? RefreshScene.OTHER : refreshScene;
        RequestScene requestScene2 = (i2 & 4) != 0 ? RequestScene.REQUEST_DEFAULT : requestScene;
        if (z || !bVar.w) {
            yt9 yt9Var = bVar.O;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            bVar.I = false;
            bVar.w = false;
            bVar.w = true;
            boolean z2 = z && (requestScene2 == RequestScene.REQUEST_FILTER || requestScene2 == RequestScene.REQUEST_SORT);
            if (z) {
                bVar.y = 0;
                if (refreshScene2 != RefreshScene.DROP_DOWN && !z2) {
                    bVar.D.setValue(1);
                }
            }
            ve1 ve1Var = new ve1(z, refreshScene2, bVar, 2);
            DiscoverCategoryViewModelV2$queryCategoryBooks$2 discoverCategoryViewModelV2$queryCategoryBooks$2 = new DiscoverCategoryViewModelV2$queryCategoryBooks$2(z2, bVar, requestScene2, refreshScene2, z, null);
            ya1 ya1VarL = hya.L(bVar);
            pa2 pa2Var = ow2.a;
            bVar.O = ki1.C(ya1VarL, u82.b, null, new DiscoverCategoryViewModelV2$launchCancelableRequest$1(discoverCategoryViewModelV2$queryCategoryBooks$2, bVar, "api/ms/hall/getBooksByTagV4", ve1Var, null), 2);
        }
    }

    public static final String w(b bVar) {
        String json;
        ArrayList arrayListE;
        ArrayList arrayList = bVar.M;
        try {
            if (arrayList.isEmpty()) {
                json = "";
            } else {
                HashMap map = new HashMap();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) obj;
                    Iterable list = discoverCategoryInfo.getList();
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (((FilterTagInfo) obj2).isSelect()) {
                            arrayList2.add(obj2);
                        }
                    }
                    String strValueOf = String.valueOf(discoverCategoryInfo.getCategoryType());
                    if (!arrayList2.isEmpty()) {
                        int size2 = arrayList2.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                Object obj3 = arrayList2.get(i3);
                                i3++;
                                if (((FilterTagInfo) obj3).isAll()) {
                                    arrayListE = cd1.e("all");
                                }
                            }
                            map.put(strValueOf, arrayListE);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
                    int size3 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = arrayList2.get(i4);
                        i4++;
                        String id = ((FilterTagInfo) obj4).getId();
                        if (id == null) {
                            id = "";
                        }
                        arrayList3.add(id);
                    }
                    arrayListE = new ArrayList(arrayList3);
                    map.put(strValueOf, arrayListE);
                }
                json = qc4.a.toJson(map);
            }
            json.getClass();
            return json;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object x(b bVar, RequestScene requestScene, ContinuationImpl continuationImpl) {
        DiscoverCategoryViewModelV2$restorePageCache$1 discoverCategoryViewModelV2$restorePageCache$1;
        bVar.getClass();
        if (continuationImpl instanceof DiscoverCategoryViewModelV2$restorePageCache$1) {
            discoverCategoryViewModelV2$restorePageCache$1 = (DiscoverCategoryViewModelV2$restorePageCache$1) continuationImpl;
            int i2 = discoverCategoryViewModelV2$restorePageCache$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoverCategoryViewModelV2$restorePageCache$1.label = i2 - Integer.MIN_VALUE;
            } else {
                discoverCategoryViewModelV2$restorePageCache$1 = new DiscoverCategoryViewModelV2$restorePageCache$1(bVar, continuationImpl);
            }
        } else {
            discoverCategoryViewModelV2$restorePageCache$1 = new DiscoverCategoryViewModelV2$restorePageCache$1(bVar, continuationImpl);
        }
        Object obj = discoverCategoryViewModelV2$restorePageCache$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = discoverCategoryViewModelV2$restorePageCache$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            yo2 yo2Var = (yo2) bVar.Q.get(new xo2(bVar.J, bVar.K, A(bVar.M)));
            if (yo2Var == null) {
                return Boxing.boxBoolean(false);
            }
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            DiscoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1 discoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1 = new DiscoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1(null, bVar, yo2Var, requestScene);
            discoverCategoryViewModelV2$restorePageCache$1.L$0 = SpillingKt.nullOutSpilledVariable(requestScene);
            discoverCategoryViewModelV2$restorePageCache$1.L$1 = SpillingKt.nullOutSpilledVariable(yo2Var);
            discoverCategoryViewModelV2$restorePageCache$1.I$0 = 0;
            discoverCategoryViewModelV2$restorePageCache$1.label = 1;
            if (ki1.S(yg4Var, discoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1, discoverCategoryViewModelV2$restorePageCache$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Boxing.boxBoolean(true);
    }

    public final void B() {
        ArrayList arrayList = this.M;
        if (arrayList.isEmpty()) {
            f fVar = this.f2034h;
            ArrayList arrayList2 = fVar != null ? fVar.m : null;
            if (arrayList2 == null || !(!arrayList2.isEmpty())) {
                return;
            }
            arrayList.addAll(arrayList2);
        }
    }

    public final void C(RefreshScene refreshScene, boolean z) {
        yt9 yt9Var = this.O;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.w = false;
        this.I = true;
        if (refreshScene != RefreshScene.DROP_DOWN && refreshScene != RefreshScene.CLICK_TAB && z) {
            this.b.setValue(1);
        }
        op0 op0Var = new op0(this, 29);
        DiscoverCategoryViewModelV2$getDiscoverDataByNet$2 discoverCategoryViewModelV2$getDiscoverDataByNet$2 = new DiscoverCategoryViewModelV2$getDiscoverDataByNet$2(this, refreshScene, null);
        ya1 ya1VarL = hya.L(this);
        pa2 pa2Var = ow2.a;
        this.O = ki1.C(ya1VarL, u82.b, null, new DiscoverCategoryViewModelV2$launchCancelableRequest$1(discoverCategoryViewModelV2$getDiscoverDataByNet$2, this, "api/ms/hall/infoV4", op0Var, null), 2);
    }

    public final boolean D() {
        HallSecondChannelDetail hallSecondChannelDetail = this.o;
        return (hallSecondChannelDetail == null || hallSecondChannelDetail.getIsFilterResultPage()) ? false : true;
    }

    public final void E() {
        mr6 mr6Var = this.r;
        try {
            B();
            if (this.M.isEmpty()) {
                mr6Var.setValue(Boolean.FALSE);
            } else {
                H(this, null, null, 6);
            }
        } catch (Exception e) {
            mr6Var.setValue(Boolean.TRUE);
            rv.C("DiscoverDataHelper", "--DiscoverCategoryViewModel  loadMoreBooks->  exception=" + e + " --");
        }
    }

    public final void G(String str, boolean z) {
        h(null, null, new DiscoverCategoryViewModelV2$notifyItemCollect$1(this, str, z, null));
    }

    public final void I(xo2 xo2Var, List list, int i2) {
        this.Q.put(xo2Var, new yo2(CollectionsKt.q0(list), this.L, this.l, this.P, i2, this.v));
    }

    public final void J(List list) {
        List<b21> list2 = list;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            loop0: for (b21 b21Var : list2) {
                List<z11> list3 = b21Var.e;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (z11 z11Var : list3) {
                        if (!Intrinsics.b(z11Var.b, "ID_ALL") && (!b21Var.a || z11Var.a != 0)) {
                            z = true;
                            break loop0;
                        }
                    }
                }
            }
        }
        this.F.setValue(!z ? ji1.o(R.string.category_filter_all_content) : ji1.o(R.string.category_filter_selected_filters));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.viewmodel.c
    public final boolean t() {
        e eVar = this.g;
        return eVar != null && this.n == eVar.m() && this.m == 0;
    }

    public final xo2 y() {
        ArrayList arrayListN;
        BookSortInfo bookSortInfo;
        int i2 = this.J;
        f fVar = this.f2034h;
        return new xo2(i2, (fVar == null || (arrayListN = fVar.n()) == null || (bookSortInfo = (BookSortInfo) CollectionsKt.firstOrNull(arrayListN)) == null) ? 0 : bookSortInfo.getType(), "all");
    }

    public final void z(List list) {
        Object obj;
        ArrayList arrayList;
        z11 z11Var;
        Iterator it;
        list.getClass();
        f fVar = this.f2034h;
        if (fVar == null) {
            return;
        }
        List list2 = list;
        int i2 = 10;
        ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
        Iterator it2 = list2.iterator();
        while (true) {
            z11 z11Var2 = null;
            if (it2.hasNext()) {
                DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) it2.next();
                b21 b21Var = new b21(false, discoverCategoryInfo, 28);
                Iterable list3 = discoverCategoryInfo.getList();
                if (list3 == null) {
                    list3 = EmptyList.INSTANCE;
                }
                Iterable iterable = list3;
                ArrayList arrayList3 = new ArrayList(dd1.o(iterable, i2));
                Iterator it3 = iterable.iterator();
                int i3 = 0;
                while (true) {
                    String id = "ID_ALL";
                    if (it3.hasNext()) {
                        Object next = it3.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            cd1.n();
                            throw null;
                        }
                        FilterTagInfo filterTagInfo = (FilterTagInfo) next;
                        if (!filterTagInfo.isAll()) {
                            id = filterTagInfo.getId();
                        }
                        arrayList3.add(new z11(i3, id, filterTagInfo.getText(), b21Var));
                        i3 = i4;
                    }
                }
                b21Var.c = arrayList3;
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList3.get(i5);
                    i5++;
                    z11 z11Var3 = (z11) obj2;
                    ArrayList<FilterTagInfo> list4 = discoverCategoryInfo.getList();
                    if (list4 != null && !list4.isEmpty()) {
                        int size2 = list4.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                it = it2;
                                break;
                                break;
                            }
                            FilterTagInfo filterTagInfo2 = list4.get(i6);
                            int i7 = i6 + 1;
                            FilterTagInfo filterTagInfo3 = filterTagInfo2;
                            it = it2;
                            String str = z11Var3.b;
                            String str2 = z11Var3.b;
                            if (Intrinsics.b(str, "ID_ALL") ? filterTagInfo3.isAll() : Intrinsics.b(filterTagInfo3.getId(), str2)) {
                                ArrayList<FilterTagInfo> list5 = discoverCategoryInfo.getList();
                                if (list5 != null && !list5.isEmpty()) {
                                    int size3 = list5.size();
                                    int i8 = 0;
                                    while (i8 < size3) {
                                        FilterTagInfo filterTagInfo4 = list5.get(i8);
                                        i8++;
                                        FilterTagInfo filterTagInfo5 = filterTagInfo4;
                                        if (filterTagInfo5.isSelect()) {
                                            if (Intrinsics.b(str2, "ID_ALL") ? filterTagInfo5.isAll() : Intrinsics.b(filterTagInfo5.getId(), str2)) {
                                                arrayList4.add(obj2);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            it2 = it;
                            i6 = i7;
                        }
                    } else {
                        it = it2;
                        break;
                    }
                    it2 = it;
                }
                Iterator it4 = it2;
                List list6 = b21Var.e;
                list6.addAll(arrayList4);
                if (list6.isEmpty() && (arrayList = b21Var.c) != null && (z11Var = (z11) CollectionsKt.firstOrNull(arrayList)) != null) {
                    list6.add(z11Var);
                }
                b21Var.d = (z11) CollectionsKt.firstOrNull(list6);
                arrayList2.add(b21Var);
                it2 = it4;
                i2 = 10;
            } else {
                ArrayList arrayList5 = new ArrayList(arrayList2);
                b21 b21Var2 = new b21(true, null, 30);
                ArrayList arrayListN = fVar.n();
                ArrayList arrayList6 = new ArrayList(dd1.o(arrayListN, 10));
                int size4 = arrayListN.size();
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i10 >= size4) {
                        b21Var2.c = arrayList6;
                        int size5 = arrayList6.size();
                        int i11 = 0;
                        do {
                            if (i11 >= size5) {
                                obj = null;
                                break;
                            } else {
                                obj = arrayList6.get(i11);
                                i11++;
                            }
                        } while (!Intrinsics.b(((z11) obj).b, String.valueOf(fVar.p)));
                        z11 z11Var4 = (z11) obj;
                        if (z11Var4 == null) {
                            ArrayList arrayList7 = b21Var2.c;
                            if (arrayList7 != null) {
                                z11Var2 = (z11) CollectionsKt.firstOrNull(arrayList7);
                            }
                        } else {
                            z11Var2 = z11Var4;
                        }
                        b21Var2.d = z11Var2;
                        if (z11Var2 != null) {
                            b21Var2.e.add(z11Var2);
                        }
                        arrayList5.add(b21Var2);
                        this.E.setValue(arrayList5);
                        J(arrayList5);
                        this.r.setValue(Boolean.valueOf(this.P));
                        return;
                    }
                    Object obj3 = arrayListN.get(i10);
                    i10++;
                    int i12 = i9 + 1;
                    if (i9 < 0) {
                        cd1.n();
                        throw null;
                    }
                    BookSortInfo bookSortInfo = (BookSortInfo) obj3;
                    arrayList6.add(new z11(i9, String.valueOf(bookSortInfo.getType()), i9 == 0 ? ji1.o(R.string.filter_tag_all) : bookSortInfo.getTitle(), b21Var2));
                    i9 = i12;
                }
            }
        }
    }
}
