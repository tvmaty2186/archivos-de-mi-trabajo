package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.os.Bundle;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.rv;
import defpackage.uo2;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.hall.discover.viewmodel.c {
    public static final /* synthetic */ int M = 0;
    public Function1 E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public boolean L;
    public final mr6 B = new mr6();
    public final mr6 C = new mr6();
    public final mr6 D = new mr6();
    public String J = "";
    public final ArrayList K = new ArrayList();

    public static void C(a aVar, RefreshScene refreshScene, RequestScene requestScene, int i2) {
        boolean z = (i2 & 1) != 0;
        if ((i2 & 2) != 0) {
            refreshScene = RefreshScene.OTHER;
        }
        RefreshScene refreshScene2 = refreshScene;
        if ((i2 & 4) != 0) {
            requestScene = RequestScene.REQUEST_DEFAULT;
        }
        RequestScene requestScene2 = requestScene;
        if (aVar.w) {
            return;
        }
        aVar.w = true;
        if (z) {
            aVar.y = 0;
            if (refreshScene2 != RefreshScene.DROP_DOWN) {
                aVar.D.setValue(1);
            }
        }
        aVar.h("api/ms/hall/getBooksByTagV4", new lf0(z, aVar, 3), new DiscoverCategoryViewModel$queryCategoryBooks$2(aVar, z, refreshScene2, requestScene2, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A() {
        int i2;
        mr6 mr6Var = this.r;
        try {
            w();
            if (!this.K.isEmpty()) {
                C(this, null, null, 6);
                return;
            }
            f fVar = this.f2034h;
            Object[] objArr = 0;
            int i3 = 1;
            if (fVar != null && (i2 = this.H) > 0) {
                if (this.x) {
                    return;
                }
                this.x = true;
                fVar.k(i2, new uo2(this, objArr == true ? 1 : 0), new uo2(this, i3));
                return;
            }
            mr6Var.setValue(Boolean.TRUE);
            boolean z = this.f2034h == null;
            rv.C("DiscoverDataHelper", "--DiscoverCategoryViewModel  loadMoreBooks->  mSecondViewModel==null->" + z + " curBsId=" + this.H + " --");
        } catch (Exception e) {
            mr6Var.setValue(Boolean.TRUE);
            rv.C("DiscoverDataHelper", "--DiscoverCategoryViewModel  loadMoreBooks->  exception=" + e + " --");
        }
    }

    public final void B(String str, boolean z) {
        h(null, null, new DiscoverCategoryViewModel$notifyItemCollect$1(this, str, z, null));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.viewmodel.c
    public final boolean t() {
        e eVar = this.g;
        return eVar != null && this.n == eVar.m() && this.m == 0;
    }

    public final void w() {
        ArrayList arrayList = this.K;
        if (arrayList.isEmpty()) {
            f fVar = this.f2034h;
            ArrayList arrayList2 = fVar != null ? fVar.m : null;
            if (arrayList2 == null || !(!arrayList2.isEmpty())) {
                return;
            }
            arrayList.addAll(arrayList2);
        }
    }

    public final void x(RefreshScene refreshScene, boolean z) {
        if (this.G) {
            return;
        }
        this.G = true;
        if (refreshScene != RefreshScene.DROP_DOWN && refreshScene != RefreshScene.CLICK_TAB && z) {
            this.b.setValue(1);
        }
        h("api/ms/hall/infoV4", new uo2(this, 2), new DiscoverCategoryViewModel$getDiscoverDataByNet$2(this, refreshScene, null));
    }

    public final void y(e eVar, f fVar, Bundle bundle) {
        this.g = eVar;
        this.f2034h = fVar;
        if (bundle != null) {
            this.m = bundle.getInt("hall_content_position");
            this.n = bundle.getInt("hall_first_channel_id");
            Serializable serializable = bundle.getSerializable("hall_second_channel_info");
            this.o = serializable instanceof HallSecondChannelDetail ? (HallSecondChannelDetail) serializable : null;
        }
        m();
        w();
        f fVar2 = this.f2034h;
        this.I = fVar2 != null ? fVar2.p : 0;
        HallSecondChannelDetail hallSecondChannelDetail = this.o;
        if (hallSecondChannelDetail != null && hallSecondChannelDetail.getIsFilterResultPage()) {
            if (!this.K.isEmpty()) {
                C(this, null, RequestScene.REQUEST_FILTER, 3);
                return;
            } else {
                this.D.setValue(11);
                rv.C("DiscoverDataHelper", "DiscoverCategoryViewModel  initData-> FilterResultPage Filter TagList is Empty");
                return;
            }
        }
        HallResponse hallResponseP = eVar != null ? eVar.p(this.n, this.o) : null;
        if (hallResponseP != null) {
            h(null, null, new DiscoverCategoryViewModel$dealCacheData$1(hallResponseP, this, null));
        }
        if (hallResponseP == null || !hallResponseP.getIsNetData()) {
            RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
            ArrayList<HallBookShelf> lists = hallResponseP != null ? hallResponseP.getLists() : null;
            x(refreshScene, lists == null || lists.isEmpty());
        }
    }

    public final boolean z() {
        HallSecondChannelDetail hallSecondChannelDetail = this.o;
        return (hallSecondChannelDetail == null || hallSecondChannelDetail.getIsFilterResultPage()) ? false : true;
    }
}
