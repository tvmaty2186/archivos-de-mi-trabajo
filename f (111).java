package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTab;
import defpackage.b52;
import defpackage.cd1;
import defpackage.hb;
import defpackage.jl5;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.rv;
import defpackage.v10;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends com.newleaf.app.android.victor.base.mvvm.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f2030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2031i;
    public HallChannelDetail j;
    public int k;
    public final ArrayList m;
    public int n;
    public ArrayList o;
    public int p;
    public final Lazy q;
    public final Lazy g = kotlin.a.b(new b52(23));
    public final mr6 l = new mr6();

    public f() {
        ArrayList arrayList = new ArrayList();
        this.m = arrayList;
        this.o = arrayList;
        this.q = kotlin.a.b(new b52(24));
    }

    public static /* synthetic */ void m(f fVar, int i2, int i3, Function1 function1, Function1 function2, int i4) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        fVar.l(i2, i3, false, (i4 & 8) != 0 ? null : function1, (i4 & 16) != 0 ? null : function2);
    }

    public static /* synthetic */ void q(f fVar, String str, String str2, String str3, int i2) {
        if ((i2 & 4) != 0) {
            str3 = "";
        }
        fVar.p(0, str, str2, str3);
    }

    public final ArrayList j(HallChannelDetail hallChannelDetail) {
        int tabCategory;
        ArrayList<HallSecondChannelDetail> sonList;
        if (hallChannelDetail != null) {
            try {
                tabCategory = hallChannelDetail.getTabCategory();
            } catch (Exception e) {
                rv.C("DiscoverDataHelper", "DiscoverSecondChannelViewModel checkAndDealChannelList Exception=" + e);
                return new ArrayList();
            }
        } else {
            tabCategory = 0;
        }
        if (tabCategory != 1 && tabCategory != 2 && tabCategory != 3 && tabCategory != 4 && tabCategory != 5) {
            if (hallChannelDetail == null || (sonList = hallChannelDetail.getSonList()) == null || !(!sonList.isEmpty())) {
                return cd1.e(new HallSecondChannelDetail(0, new HallSecondChannelTab(-999, null, null, null, 0, false, 0, false, 254, null), null, null, 13, null));
            }
            ArrayList arrayList = new ArrayList();
            ArrayList<HallSecondChannelDetail> sonList2 = hallChannelDetail.getSonList();
            sonList2.getClass();
            arrayList.addAll(sonList2);
            if (hallChannelDetail.isShowFilter()) {
                m(this, hallChannelDetail.getTab_id(), 0, null, null, 30);
                HallSecondChannelDetail hallSecondChannelDetail = new HallSecondChannelDetail(-1, null, null, null, 14, null);
                hallSecondChannelDetail.setFilterResultPage(true);
                hallSecondChannelDetail.setDefaultTabCategory(3);
                arrayList.add(hallSecondChannelDetail);
            }
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                ((HallSecondChannelDetail) obj).setItemSelect(i2 == 0);
                i2 = i4;
            }
            return arrayList;
        }
        HallSecondChannelDetail hallSecondChannelDetail2 = new HallSecondChannelDetail(-1, null, null, null, 14, null);
        hallSecondChannelDetail2.setDefaultTabCategory(hallChannelDetail != null ? hallChannelDetail.getTabCategory() : 0);
        return cd1.e(hallSecondChannelDetail2);
    }

    public final void k(int i2, Function1 function1, Function1 function2) {
        this.n = i2;
        ArrayList arrayList = this.m;
        if (arrayList.isEmpty()) {
            m(this, 0, i2, function1, function2, 4);
        } else if (function2 != null) {
            function2.invoke(arrayList);
        }
    }

    public final void l(int i2, int i3, boolean z, Function1 function1, Function1 function2) {
        if (i2 != 0 || i3 != 0) {
            if (z) {
                this.b.setValue(1);
            }
            h("api/ms/hall/getCategoryInfoV4", new hb(28, this, function1), new DiscoverSecondChannelViewModel$getCategoryTagInfo$2(this, i2, i3, function2, null));
        } else {
            rv.C("DiscoverDataHelper", "getCategoryTagInfo tabId and bsId value is zero");
            if (function1 != null) {
                function1.invoke(null);
            }
        }
    }

    public final ArrayList n() {
        return (ArrayList) this.q.getValue();
    }

    public final boolean o(ArrayList arrayList, Function0 function0) {
        HallChannelDetail hallChannelDetail;
        HallResponse hallResponse;
        Object obj;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i2);
                i2++;
            } while (((HallChannelDetail) obj).is_current() != 1);
            hallChannelDetail = (HallChannelDetail) obj;
        } else {
            hallChannelDetail = null;
        }
        if (TextUtils.equals(this.f2031i, hallChannelDetail != null ? hallChannelDetail.getTab_md5() : null)) {
            return false;
        }
        rv.C("DiscoverSecondChannelViewModel", jl5.i("--isChannelMd5Change newMd5=", hallChannelDetail != null ? hallChannelDetail.getTab_md5() : null, " oldMD5=", this.f2031i, "  --"));
        function0.invoke();
        this.j = hallChannelDetail;
        this.f2031i = hallChannelDetail != null ? hallChannelDetail.getTab_md5() : null;
        e eVar = this.f2030h;
        if (eVar != null && arrayList != null && (!arrayList.isEmpty()) && (hallResponse = eVar.g) != null) {
            hallResponse.setTabList(arrayList);
        }
        this.l.setValue(j(this.j));
        return true;
    }

    public final void p(int i2, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", "discover");
        HallChannelDetail hallChannelDetail = this.j;
        linkedHashMapN.put("tab_id", Integer.valueOf(hallChannelDetail != null ? hallChannelDetail.getTab_id() : 0));
        linkedHashMapN.put("son_tab_id", str2);
        e eVar = this.f2030h;
        linkedHashMapN.put("hall_id", eVar != null ? Integer.valueOf(eVar.n()) : null);
        yz0.t(linkedHashMapN, "filter_tag_info", str3, i2, "story_cnt");
        lt8.a.I("m_custom_event", "home_filter_page_click", linkedHashMapN);
    }

    public final void r(int i2, String str) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", "discover");
        HallChannelDetail hallChannelDetail = this.j;
        linkedHashMapN.put("tab_id", Integer.valueOf(hallChannelDetail != null ? hallChannelDetail.getTab_id() : 0));
        e eVar = this.f2030h;
        linkedHashMapN.put("hall_id", eVar != null ? Integer.valueOf(eVar.n()) : null);
        linkedHashMapN.put("sort_id", Integer.valueOf(i2));
        lt8.a.I("m_custom_event", "home_sort_page_click", linkedHashMapN);
    }
}
