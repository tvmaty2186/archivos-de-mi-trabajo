package com.newleaf.app.android.victor.hall.plantgrass;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import defpackage.cp3;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.qr7;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2059h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2060i = new mr6();
    public final mr6 j = new mr6();
    public final cp3 k = new cp3(1);
    public final mr6 l = new mr6();
    public String m = "";
    public int n;
    public volatile boolean o;
    public volatile boolean p;

    public final void j() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.f2059h.setValue(UIStatus.STATE_SHOW_LOADING);
        h("api/ms/playlist/detail", new qr7(this, 0), new PlantGrassSeriesDetailViewModel$loadDetailData$2(this, null));
    }

    public final void k(String str, String str2) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "watch_list_detail");
        linkedHashMap.put("_pre_page_name", str2);
        linkedHashMap.put("watch_list_id", this.m);
        lt8.a.I("m_custom_event", "watch_list_detail_page", linkedHashMap);
    }

    public final void l(String str) {
        if (str == null) {
            str = "";
        }
        String string = StringsKt.x0(str).toString();
        if (string.length() == 0) {
            return;
        }
        SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) this.j.getValue();
        List<SeriesCombineBookInfo> list = seriesCombineInfo != null ? seriesCombineInfo.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        List<SeriesCombineBookInfo> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            String resolvedBookId = ((SeriesCombineBookInfo) it.next()).getResolvedBookId();
            if (Intrinsics.b(resolvedBookId != null ? StringsKt.x0(resolvedBookId).toString() : null, string)) {
                j();
                return;
            }
        }
    }
}
