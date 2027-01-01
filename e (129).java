package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectItem;
import defpackage.cd1;
import defpackage.hr7;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.ql4;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.newleaf.app.android.victor.base.mvvm.a {
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean p;
    public int q;
    public String r;
    public String s;
    public String t;
    public boolean w;
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2051h = new mr6(UIStatus.STATE_HIDE_LOADING);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2052i = new mr6();
    public String j = "";
    public boolean o = true;
    public final LinkedHashSet u = new LinkedHashSet();
    public final LinkedHashMap v = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public final void j() {
        ObservableArrayList observableArrayList = this.g;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            LinkedHashMap linkedHashMap = this.v;
            if (i3 >= size) {
                if (this.m) {
                    return;
                }
                linkedHashMap.clear();
                this.w = false;
                return;
            }
            T t = observableArrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            hr7 hr7Var = t instanceof hr7 ? (hr7) t : null;
            if (hr7Var != null) {
                SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
                PlayListCollectItem playListCollectItem = (PlayListCollectItem) linkedHashMap.get(seriesCombineInfo.getId());
                if (playListCollectItem != null || this.w) {
                    if (playListCollectItem != null) {
                        long collectCount = playListCollectItem.getCollectCount();
                        if (collectCount < 0) {
                            collectCount = 0;
                        }
                        seriesCombineInfo.setCollectCount(collectCount);
                        seriesCombineInfo.setCollect(playListCollectItem.isCollect());
                    } else {
                        if (seriesCombineInfo.isCollect() == 1) {
                            long collectCount2 = seriesCombineInfo.getCollectCount();
                            if (collectCount2 < 1) {
                                collectCount2 = 1;
                            }
                            seriesCombineInfo.setCollectCount(collectCount2 - 1);
                        }
                        seriesCombineInfo.setCollect(0);
                    }
                    observableArrayList.notifyChanged(i2);
                }
            }
            i2 = i4;
        }
    }

    public final void k(boolean z) {
        if (this.m) {
            return;
        }
        if (z || this.o) {
            this.m = true;
            if (this.g.isEmpty()) {
                this.f2051h.setValue(UIStatus.STATE_SHOW_LOADING);
            }
            h("api/ms/hall/forYouPlaylistPage", new kp2(this, 27), new ForYouPlaylistViewModel$load$2(this, z ? 1 : 1 + this.q, z, null));
        }
    }

    public final void l(int i2, String str) {
        LinkedHashMap linkedHashMapG = kotlin.collections.b.g(new Pair("_action", str), new Pair("_scene_name", "main_scene"), new Pair("_page_name", "for_you"), new Pair("sub_page_id", Integer.valueOf(this.k)), new Pair("sub_page_rank", Integer.valueOf(this.l)));
        if (i2 > 0) {
            linkedHashMapG.put("duration", Integer.valueOf(i2));
        }
        lt8.a.I("m_custom_event", "sub_page_click", linkedHashMapG);
    }

    public final void m(String str, hr7 hr7Var) {
        hr7Var.getClass();
        SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
        String id = seriesCombineInfo.getId();
        if (id != null) {
            if (StringsKt.V(id)) {
                id = null;
            }
            String str2 = id;
            if (str2 == null) {
                return;
            }
            if (!str.equals("show") || this.u.add(str2)) {
                ql4.K(str, 4, 0, this.k, 10019, "for_you", str2, seriesCombineInfo.getAuditStatus(), "main_scene", 32, seriesCombineInfo.getMarkText());
            }
        }
    }
}
