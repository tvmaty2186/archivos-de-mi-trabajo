package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.os.Bundle;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import defpackage.hr7;
import defpackage.ms2;
import defpackage.ql4;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g extends com.newleaf.app.android.victor.hall.discover.viewmodel.c {
    public static final /* synthetic */ int I = 0;
    public Function1 B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    public int G;
    public String H = "";

    public static final void w(g gVar, HallResponse hallResponse, HallBookShelf hallBookShelf) {
        gVar.getClass();
        gVar.E = hallResponse.getHall_id();
        gVar.F = hallBookShelf != null ? hallBookShelf.getBatchId() : 0;
        gVar.G = hallBookShelf != null ? hallBookShelf.getBs_id() : 0;
        gVar.H = hallBookShelf != null ? hallBookShelf.getLastPlayListId() : null;
        gVar.l = hallResponse.getShow_session_id();
    }

    public final void A() {
        if (this.D || !Intrinsics.b(this.r.getValue(), Boolean.TRUE)) {
            return;
        }
        this.D = true;
        h("api/ms/hall/bookShelfPageV4", new ms2(this, 1), new DiscoverSeriesCombineViewModel$loadMoreData$2(this, null));
    }

    public final void B(List list) {
        list.getClass();
        if (this.D) {
            return;
        }
        h(null, null, new DiscoverSeriesCombineViewModel$notifyItemCollect$1(list, this, null));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    public final void C(String str, hr7 hr7Var) {
        int iIntValue;
        Integer intOrNull;
        hr7Var.getClass();
        SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
        String id = seriesCombineInfo.getId();
        if (id == null) {
            id = "";
        }
        String string = StringsKt.x0(id).toString();
        if (string.length() == 0) {
            return;
        }
        if (!str.equals("show") || this.p.add(string)) {
            String str2 = hr7Var.a;
            Integer num = hr7Var.d;
            int iIntValue2 = num != null ? num.intValue() : this.E;
            String str3 = hr7Var.f;
            int iIntValue3 = (str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) ? this.n : intOrNull.intValue();
            Integer num2 = hr7Var.e;
            if (num2 == null) {
                iIntValue = this.G;
            } else {
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = this.G;
                }
            }
            ql4.K(str, 0, iIntValue2, iIntValue3, iIntValue, str2, string, seriesCombineInfo.getAuditStatus(), null, 16, seriesCombineInfo.getMarkText());
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.viewmodel.c
    public final boolean t() {
        e eVar = this.g;
        return eVar != null && this.n == eVar.m() && this.m == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x(String str) {
        SeriesCombineInfo seriesCombineInfo;
        if (str == null) {
            str = "";
        }
        String string = StringsKt.x0(str).toString();
        if (string.length() == 0) {
            return false;
        }
        ObservableArrayList observableArrayList = this.f2035i;
        if (observableArrayList != null && observableArrayList.isEmpty()) {
            return false;
        }
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            String id = null;
            hr7 hr7Var = t instanceof hr7 ? (hr7) t : null;
            if (hr7Var != null && (seriesCombineInfo = hr7Var.f2952h) != null) {
                id = seriesCombineInfo.getId();
            }
            if (id == null) {
                id = "";
            }
            if (Intrinsics.b(StringsKt.x0(id).toString(), string)) {
                return true;
            }
        }
        return false;
    }

    public final void y(RefreshScene refreshScene, boolean z) {
        if (this.D) {
            return;
        }
        this.D = true;
        if (refreshScene != RefreshScene.DROP_DOWN && refreshScene != RefreshScene.CLICK_TAB && z) {
            this.b.setValue(1);
        }
        h("api/ms/hall/infoV4", new ms2(this, 0), new DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2(this, refreshScene, null));
    }

    public final void z(e eVar, f fVar, Bundle bundle) {
        this.g = eVar;
        this.f2034h = fVar;
        if (bundle != null) {
            this.m = bundle.getInt("hall_content_position");
            this.n = bundle.getInt("hall_first_channel_id");
            Serializable serializable = bundle.getSerializable("hall_second_channel_info");
            this.o = serializable instanceof HallSecondChannelDetail ? (HallSecondChannelDetail) serializable : null;
        }
        m();
        HallResponse hallResponseP = eVar != null ? eVar.p(this.n, this.o) : null;
        if (hallResponseP != null) {
            h(null, null, new DiscoverSeriesCombineViewModel$dealCacheData$1(hallResponseP, this, null));
        }
        if (hallResponseP == null || !hallResponseP.getIsNetData()) {
            RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
            ArrayList<HallBookShelf> lists = hallResponseP != null ? hallResponseP.getLists() : null;
            y(refreshScene, lists == null || lists.isEmpty());
        }
    }
}
