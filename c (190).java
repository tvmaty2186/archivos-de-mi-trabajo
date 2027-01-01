package com.newleaf.app.android.victor.hall.discover.viewmodel;

import android.util.SparseArray;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTab;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTag;
import com.newleaf.app.android.victor.hall.bean.QueryBooksByTagResponse;
import defpackage.ag4;
import defpackage.cd1;
import defpackage.dv9;
import defpackage.ee1;
import defpackage.gd1;
import defpackage.ip2;
import defpackage.iu2;
import defpackage.ji1;
import defpackage.jy8;
import defpackage.ke0;
import defpackage.kp2;
import defpackage.kq2;
import defpackage.le0;
import defpackage.lf4;
import defpackage.mr6;
import defpackage.o57;
import defpackage.rf4;
import defpackage.rv;
import defpackage.s2b;
import defpackage.sg4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends com.newleaf.app.android.victor.base.mvvm.a {
    public com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f f2034h;
    public kq2 j;
    public int k;
    public HallSecondChannelDetail o;
    public final mr6 r;
    public final mr6 s;
    public final mr6 t;
    public final mr6 u;
    public int v;
    public volatile boolean w;
    public boolean x;
    public int y;
    public static final HashMap z = new HashMap();
    public static final HashMap A = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f2035i = new ObservableArrayList();
    public String l = "";
    public int m = -1;
    public int n = -1;
    public final LinkedHashSet p = new LinkedHashSet();
    public final SparseArray q = new SparseArray();

    public c() {
        new mr6();
        new mr6();
        this.r = new mr6(Boolean.FALSE);
        new mr6();
        mr6 mr6Var = new mr6();
        this.s = mr6Var;
        this.t = mr6Var;
        this.u = new mr6();
    }

    public static void l(Object obj, List list) {
        list.getClass();
        if (list.isEmpty() || (obj instanceof o57)) {
            return;
        }
        list.add(new o57(null, 3));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.a, defpackage.xab
    public final void d() {
        z.clear();
    }

    public final void j(int i2, String str, ArrayList arrayList) {
        if (i2 <= 0 || str == null || str.length() == 0 || arrayList == null || arrayList.isEmpty()) {
            Integer numValueOf = arrayList != null ? Integer.valueOf(arrayList.size()) : null;
            StringBuilder sbN = dv9.n(i2, "DiscoverViewModel cacheRankList error shelfId=", " tabName=", str, " rankList size=");
            sbN.append(numValueOf);
            rv.B(sbN.toString());
            return;
        }
        SparseArray sparseArray = this.q;
        HashMap map = (HashMap) sparseArray.get(i2);
        if (map == null) {
            map = new HashMap();
            sparseArray.put(i2, map);
        }
        rf4 rf4Var = new rf4();
        rf4Var.a = arrayList;
        rf4Var.b = null;
        map.put(str, rf4Var);
    }

    public final void k() {
        Object obj;
        ObservableArrayList observableArrayList = this.f2035i;
        try {
            if (t()) {
                int size = observableArrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    } else {
                        obj = observableArrayList.get(i2);
                        i2++;
                    }
                } while (!(obj instanceof sg4));
                if (obj != null) {
                    observableArrayList.remove(obj);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void m() {
        HallSecondChannelTab tab;
        mr6 mr6Var;
        HallSecondChannelDetail hallSecondChannelDetail = this.o;
        if (hallSecondChannelDetail == null || (tab = hallSecondChannelDetail.getTab()) == null || !tab.isShowRedPoint()) {
            return;
        }
        Lazy lazy = s2b.a;
        HallSecondChannelDetail hallSecondChannelDetail2 = this.o;
        s2b.t(hallSecondChannelDetail2 != null ? hallSecondChannelDetail2.getRedPointTabMark() : null);
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar = this.g;
        if (eVar == null || (mr6Var = eVar.x) == null) {
            return;
        }
        HallSecondChannelDetail hallSecondChannelDetail3 = this.o;
        mr6Var.postValue(hallSecondChannelDetail3 != null ? hallSecondChannelDetail3.getRedPointTabMark() : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final ArrayList n(QueryBooksByTagResponse queryBooksByTagResponse, boolean z2, boolean z3) {
        ke0 ke0Var;
        queryBooksByTagResponse.getClass();
        ArrayList arrayList = null;
        if (z3) {
            Object objW = CollectionsKt.W(this.f2035i);
            if (objW instanceof ke0) {
                ke0Var = (ke0) objW;
            } else {
                ke0Var = null;
            }
        } else {
            ke0Var = null;
        }
        a aVar = ip2.a;
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar = this.g;
        ArrayList arrayListR = a.r(eVar != null ? Integer.valueOf(eVar.n()) : null, queryBooksByTagResponse.getBooks(), ke0Var, z2, false, Integer.valueOf(this.v));
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar2 = this.g;
        ArrayList arrayListR2 = a.r(eVar2 != null ? Integer.valueOf(eVar2.n()) : null, queryBooksByTagResponse.getRecBooks(), ke0Var, z2, true, Integer.valueOf(this.v));
        if ((arrayListR != null && (!arrayListR.isEmpty())) || (arrayListR2 != null && (!arrayListR2.isEmpty()))) {
            arrayList = new ArrayList();
            if ((arrayListR == null || arrayListR.isEmpty()) && z3) {
                arrayList.add(new lf4());
            } else if (arrayListR != null && (!arrayListR.isEmpty())) {
                arrayList.addAll(arrayListR);
            }
            if (arrayListR2 != null && (!arrayListR2.isEmpty())) {
                String strO = ji1.o(R.string.recommend_for_you);
                strO.getClass();
                arrayList.add(new ag4(strO));
                arrayList.addAll(arrayListR2);
            }
        }
        return arrayList;
    }

    public final int o() {
        HallSecondChannelDetail hallSecondChannelDetail;
        HallSecondChannelDetail hallSecondChannelDetail2;
        HallSecondChannelTab tab;
        HallSecondChannelTab tab2;
        HallSecondChannelDetail hallSecondChannelDetail3 = this.o;
        if (hallSecondChannelDetail3 == null || hallSecondChannelDetail3.getType() != 0 || (!((hallSecondChannelDetail = this.o) == null || (tab2 = hallSecondChannelDetail.getTab()) == null || tab2.getTabId() != -999) || (hallSecondChannelDetail2 = this.o) == null || (tab = hallSecondChannelDetail2.getTab()) == null)) {
            return 0;
        }
        return tab.getTabId();
    }

    public final String p() {
        HallSecondChannelDetail hallSecondChannelDetail;
        HallSecondChannelTag tag;
        String tagId;
        HallSecondChannelDetail hallSecondChannelDetail2 = this.o;
        return (hallSecondChannelDetail2 == null || hallSecondChannelDetail2.getType() != 1 || (hallSecondChannelDetail = this.o) == null || (tag = hallSecondChannelDetail.getTag()) == null || (tagId = tag.getTagId()) == null) ? "" : tagId;
    }

    public final Integer q() {
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar = this.g;
        if (eVar != null) {
            return Integer.valueOf(eVar.n());
        }
        return null;
    }

    public final void r(int i2, String str, int i3, iu2 iu2Var, kp2 kp2Var, ee1 ee1Var) {
        List list;
        if (str == null || str.length() == 0) {
            kp2Var.invoke(new Throwable("tabName is empty"));
            rv.B("DiscoverViewModel getRankListByShelfId tabName is empty");
            return;
        }
        HashMap map = (HashMap) this.q.get(i2);
        rf4 rf4Var = map != null ? (rf4) map.get(str) : null;
        if (rf4Var != null && (list = rf4Var.a) != null && (!list.isEmpty())) {
            ee1Var.invoke(list, rf4Var.b);
        } else {
            iu2Var.invoke();
            h("api/ms/hall/getRankV4", new kp2(kp2Var, 5), new DiscoverViewModel$requestRankBooks$2(i2, str, i3, this, ee1Var, null));
        }
    }

    public final String s() {
        HallSecondChannelTag tag;
        String tagId;
        HallSecondChannelDetail hallSecondChannelDetail;
        HallSecondChannelTab tab;
        String strValueOf;
        HallSecondChannelTab tab2;
        HallSecondChannelDetail hallSecondChannelDetail2 = this.o;
        if (hallSecondChannelDetail2 == null || hallSecondChannelDetail2.getType() != 0) {
            HallSecondChannelDetail hallSecondChannelDetail3 = this.o;
            return (hallSecondChannelDetail3 == null || (tag = hallSecondChannelDetail3.getTag()) == null || (tagId = tag.getTagId()) == null) ? "" : tagId;
        }
        HallSecondChannelDetail hallSecondChannelDetail4 = this.o;
        return ((hallSecondChannelDetail4 != null && (tab2 = hallSecondChannelDetail4.getTab()) != null && tab2.getTabId() == -999) || (hallSecondChannelDetail = this.o) == null || (tab = hallSecondChannelDetail.getTab()) == null || (strValueOf = String.valueOf(tab.getTabId())) == null) ? "" : strValueOf;
    }

    public abstract boolean t();

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(String str) {
        int i2;
        if (str == null || str.length() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList();
        ObservableArrayList observableArrayList = this.f2035i;
        int size = observableArrayList.size();
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        while (i4 < size) {
            T t = observableArrayList.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw null;
            }
            if (t instanceof le0) {
                le0 le0Var = (le0) t;
                HallBookShelf hallBookShelf = le0Var.b;
                ArrayList<HallBookBean> books = hallBookShelf.getBooks();
                if (books != null) {
                    Iterator<HallBookBean> it = books.iterator();
                    it.getClass();
                    int ui_style = hallBookShelf.getUi_style();
                    if (ui_style == 1 || ui_style == 9 || ui_style == 10 || ui_style == 11) {
                        int i6 = 0;
                        while (it.hasNext()) {
                            HallBookBean next = it.next();
                            next.getClass();
                            if (Intrinsics.b(next.getBook_id(), str)) {
                                it.remove();
                                i6++;
                            }
                        }
                        ArrayList<HallBookBean> books2 = hallBookShelf.getBooks();
                        if (books2 == null || books2.isEmpty()) {
                            arrayList2.add(t);
                        }
                        if (i6 > 0) {
                            le0Var.e = true;
                            ArrayList<HallBookBean> books3 = hallBookShelf.getBooks();
                            if (books3 != null && (!books3.isEmpty())) {
                                linkedHashSet.add(t);
                            }
                        }
                    }
                }
            } else if (t instanceof ke0) {
                ke0 ke0Var = (ke0) t;
                if (Intrinsics.b(ke0Var.b.getBook_id(), str) && ((i2 = ke0Var.g) == 1 || i2 == 9 || i2 == 10 || i2 == 11)) {
                    arrayList.add(Integer.valueOf(i3));
                    z2 = true;
                }
            }
            i3 = i5;
        }
        if (!arrayList.isEmpty()) {
            jy8 jy8Var = jy8.a;
            jy8Var.getClass();
            gd1.r(arrayList, jy8Var);
            int size2 = arrayList.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj = arrayList.get(i7);
                i7++;
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue >= 0 && iIntValue < observableArrayList.size()) {
                    observableArrayList.remove(iIntValue);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj2 = arrayList2.get(i8);
                i8++;
                le0 le0Var2 = (le0) obj2;
                int size4 = observableArrayList.size();
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i10 >= size4) {
                        i9 = -1;
                        break;
                    }
                    T t2 = observableArrayList.get(i10);
                    i10++;
                    if (Intrinsics.b(t2, le0Var2)) {
                        break;
                    } else {
                        i9++;
                    }
                }
                if (i9 >= 0) {
                    if (i9 > 1) {
                        int i11 = i9 - 1;
                        if (observableArrayList.get(i11) instanceof ag4) {
                            observableArrayList.remove(i9);
                            observableArrayList.remove(i11);
                        } else {
                            observableArrayList.remove(i9);
                        }
                    } else {
                        observableArrayList.remove(i9);
                    }
                }
            }
        }
        if (z2) {
            ArrayList arrayList3 = new ArrayList();
            int size5 = observableArrayList.size();
            int i12 = 0;
            int i13 = 0;
            while (i13 < size5) {
                T t3 = observableArrayList.get(i13);
                i13++;
                int i14 = i12 + 1;
                if (i12 < 0) {
                    cd1.n();
                    throw null;
                }
                if (t3 instanceof ag4) {
                    if (i12 == observableArrayList.size() - 1) {
                        arrayList3.add(Integer.valueOf(i12));
                    } else if (!(observableArrayList.get(i14) instanceof ke0)) {
                        arrayList3.add(Integer.valueOf(i12));
                    }
                }
                i12 = i14;
            }
            if (!arrayList3.isEmpty()) {
                jy8 jy8Var2 = jy8.a;
                jy8Var2.getClass();
                gd1.r(arrayList3, jy8Var2);
                int size6 = arrayList3.size();
                int i15 = 0;
                while (i15 < size6) {
                    Object obj3 = arrayList3.get(i15);
                    i15++;
                    int iIntValue2 = ((Number) obj3).intValue();
                    if (iIntValue2 >= 0 && iIntValue2 < observableArrayList.size()) {
                        observableArrayList.remove(iIntValue2);
                    }
                }
            }
        }
        int size7 = observableArrayList.size();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i18 < size7) {
            T t4 = observableArrayList.get(i18);
            i18++;
            if (t4 instanceof ke0) {
                ke0 ke0Var2 = (ke0) t4;
                ke0Var2.d = i16;
                ke0Var2.a = i17;
                i17++;
            } else if (t4 instanceof le0) {
                ((le0) t4).c = i16;
                i16++;
            } else if (t4 instanceof ag4) {
                i16++;
                i17 = 0;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            int iIndexOf = observableArrayList.indexOf((le0) it2.next());
            Integer numValueOf = Integer.valueOf(iIndexOf);
            if (iIndexOf < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                arrayList4.add(numValueOf);
            }
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        this.s.setValue(arrayList4);
    }

    public final void v(int i2, String str) {
        str.getClass();
        this.u.setValue(Boolean.FALSE);
        h("api/video/user/addFeedbackRecords", null, new DiscoverViewModel$requestFeedbackRecords$1(str, i2, this, null));
    }
}
