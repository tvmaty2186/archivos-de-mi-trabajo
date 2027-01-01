package com.newleaf.app.android.victor.hall.serieslist;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.lf0;
import defpackage.mr6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2075h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2076i = new mr6();
    public boolean j = true;
    public int k = 1;
    public String l = "";
    public int m = 1;
    public String n = "";
    public String o = "";
    public volatile boolean p;

    public final void j(boolean z) {
        if (this.p) {
            return;
        }
        this.p = true;
        if (z) {
            this.n = "";
            this.o = "";
            this.f2075h.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("api/ms/hall/getBooksBySearchBar", new lf0(z, this, 24), new SeriesSecondaryListViewModel$getNetData$2(z, this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List k(String str, boolean z) {
        if (str == null) {
            str = "";
        }
        int i2 = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(dd1.o(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.x0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        Set setT0 = CollectionsKt.t0(arrayList2);
        if (setT0.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList3 = new ArrayList();
        ObservableArrayList observableArrayList = this.g;
        int size2 = observableArrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            T t = observableArrayList.get(i4);
            i4++;
            int i5 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            if (t instanceof HallBookBean) {
                HallBookBean hallBookBean = (HallBookBean) t;
                if (setT0.contains(hallBookBean.getBook_id()) && hallBookBean.getIs_collect() != z) {
                    hallBookBean.set_collect(z ? 1 : 0);
                    arrayList3.add(Integer.valueOf(i2));
                }
            }
            i2 = i5;
        }
        return arrayList3;
    }
}
