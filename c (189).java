package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.os.Bundle;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.viewmodel.j;
import defpackage.cd1;
import defpackage.cr2;
import defpackage.dp2;
import defpackage.ep2;
import defpackage.gg4;
import defpackage.gp2;
import defpackage.hb;
import defpackage.ke0;
import defpackage.kg4;
import defpackage.mr6;
import defpackage.pd9;
import defpackage.pn3;
import defpackage.qn3;
import defpackage.rv;
import defpackage.tg4;
import defpackage.yz0;
import defpackage.zq2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.newleaf.app.android.victor.hall.discover.viewmodel.c {
    public static final /* synthetic */ int Z = 0;
    public HallResponse C;
    public Function1 G;
    public boolean H;
    public boolean I;
    public int J;
    public boolean N;
    public tg4 O;
    public boolean P;
    public kg4 Q;
    public Pair R;
    public HallResponse T;
    public int U;
    public long V;
    public boolean W;
    public boolean X;
    public final String B = "DiscoverContentViewModel";
    public final mr6 D = new mr6();
    public final mr6 E = new mr6();
    public final mr6 F = new mr6();
    public String K = "";
    public final mr6 L = new mr6();
    public final mr6 M = new mr6();
    public final LinkedHashMap S = new LinkedHashMap();
    public final mr6 Y = new mr6();

    public static boolean E(int i2) {
        return (i2 == 4 || i2 == 10 || i2 == 11 || i2 == 12 || i2 == 15) ? false : true;
    }

    public static final void w(c cVar, ArrayList arrayList, int i2) {
        ArrayList<HallBookBean> books;
        cVar.getClass();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                HallBookShelf hallBookShelf = (HallBookShelf) obj;
                if (hallBookShelf.getUi_style() == 17 && ((books = hallBookShelf.getBooks()) == null || books.isEmpty())) {
                    cVar.Q = new kg4(i3, i2, hallBookShelf);
                    return;
                }
                i3 = i5;
            }
        }
    }

    public static final void x(c cVar, ArrayList arrayList, int i2) {
        ArrayList<HallBookBean> books;
        cVar.getClass();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                HallBookShelf hallBookShelf = (HallBookShelf) obj;
                if (hallBookShelf.getUi_style() == 15 && ((books = hallBookShelf.getBooks()) == null || books.isEmpty())) {
                    cVar.O = new tg4(i3, i2, hallBookShelf);
                }
                i3 = i5;
            }
        }
    }

    public final void A() {
        Object obj;
        if (this.P) {
            return;
        }
        ObservableArrayList observableArrayList = this.f2035i;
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
        } while (!(obj instanceof kg4));
        kg4 kg4Var = obj instanceof kg4 ? (kg4) obj : null;
        kg4 kg4Var2 = this.Q;
        if (kg4Var2 == null) {
            if (kg4Var == null) {
                return;
            } else {
                kg4Var2 = kg4Var;
            }
        }
        this.P = true;
        h("api/ms/hall/refreshTodayUpdateBookshelf", new dp2(this, 3), new DiscoverContentViewModel$getTodayUpdateBookshelf$2(kg4Var2, this, kg4Var, null));
    }

    public final void B() {
        Object obj;
        if (this.N) {
            return;
        }
        ObservableArrayList observableArrayList = this.f2035i;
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
        } while (!(obj instanceof tg4));
        tg4 tg4Var = this.O;
        if (tg4Var == null) {
            tg4Var = obj instanceof tg4 ? (tg4) obj : null;
        }
        if (tg4Var == null) {
            rv.S(this.B, "getWatchHistory  watchHistoryShelf is null");
        } else {
            this.N = true;
            h("api/ms/hall/GetReadHistoryBookshelf", new dp2(this, 4), new DiscoverContentViewModel$getWatchHistory$2(tg4Var, this, null));
        }
    }

    public final boolean C() {
        ObservableArrayList observableArrayList = this.f2035i;
        if (observableArrayList.isEmpty()) {
            return false;
        }
        Object obj = null;
        if (this.O != null) {
            this.O = null;
        }
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = observableArrayList.get(i2);
            i2++;
            if (obj2 instanceof tg4) {
                obj = obj2;
                break;
            }
        }
        return obj != null;
    }

    public final void D(e eVar, f fVar, Bundle bundle) {
        c cVar;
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
        if (hallResponseP == null) {
            cVar = this;
        } else {
            cVar = this;
            cVar.h(null, null, new DiscoverContentViewModel$dealCacheData$1(hallResponseP, cVar, this.V, null));
        }
        if (hallResponseP == null || !hallResponseP.getIsNetData()) {
            RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
            ArrayList<HallBookShelf> lists = hallResponseP != null ? hallResponseP.getLists() : null;
            cVar.z(refreshScene, lists == null || lists.isEmpty());
        }
    }

    public final void F() {
        HallChannelDetail hallChannelDetail;
        ArrayList<HallSecondChannelDetail> sonList;
        HallChannelDetail hallChannelDetail2;
        HallResponse hallResponse = this.C;
        HallSecondChannelDetail hallSecondChannelDetail = null;
        int i2 = 0;
        if ((hallResponse != null ? hallResponse.getShelfPageSize() : null) == null) {
            Object objW = CollectionsKt.W(this.f2035i);
            if (!(objW instanceof ke0)) {
                this.r.setValue(Boolean.FALSE);
                return;
            }
            int i3 = this.v;
            boolean z = this.w;
            if (i3 == 12) {
                if (z) {
                    return;
                }
                this.w = true;
                h("api/ms/hall/getBooksByTagV4", new dp2(this, i2), new DiscoverContentViewModel$queryCategoryBooks$2(this, null));
                return;
            }
            ke0 ke0Var = (ke0) objW;
            if (z) {
                return;
            }
            this.w = true;
            int i4 = ke0Var.g;
            h((i4 == 9 || i4 == 10) ? "api/ms/hall/hallWaterfallPagesV4" : "api/ms/hall/bookShelfPageV4", new dp2(this, 2), new DiscoverContentViewModel$getPageDataNew$2(this, ke0Var, null));
            return;
        }
        mr6 mr6Var = this.r;
        if (this.I || this.X || this.W) {
            return;
        }
        HallResponse hallResponse2 = this.T;
        if (hallResponse2 == null) {
            mr6Var.setValue(Boolean.FALSE);
            return;
        }
        if (hallResponse2.getShelfIsFinished() == 1) {
            mr6Var.setValue(Boolean.FALSE);
            return;
        }
        HallResponse hallResponse3 = this.C;
        if (hallResponse3 == null) {
            return;
        }
        ArrayList<HallChannelDetail> tabList = hallResponse3.getTabList();
        if (tabList != null) {
            int size = tabList.size();
            int i5 = 0;
            do {
                if (i5 >= size) {
                    hallChannelDetail2 = null;
                    break;
                } else {
                    hallChannelDetail2 = tabList.get(i5);
                    i5++;
                }
            } while (hallChannelDetail2.is_current() != 1);
            hallChannelDetail = hallChannelDetail2;
        } else {
            hallChannelDetail = null;
        }
        if (hallChannelDetail != null && (sonList = hallChannelDetail.getSonList()) != null) {
            int size2 = sonList.size();
            int i6 = 0;
            while (i6 < size2) {
                HallSecondChannelDetail hallSecondChannelDetail2 = sonList.get(i6);
                i6++;
                if (hallSecondChannelDetail2.isCurrent() == 1) {
                    hallSecondChannelDetail = hallSecondChannelDetail2;
                    break;
                }
            }
            hallSecondChannelDetail = hallSecondChannelDetail;
        }
        HallChannelDetail hallChannelDetail3 = hallChannelDetail;
        long j = this.V;
        int page = hallResponse2.getPage();
        if (page < 1) {
            page = 1;
        }
        int i7 = page + 1;
        int i8 = this.U;
        String str = this.l;
        this.W = true;
        h("api/ms/hall/infoV4", new ep2(i2, j, this), new DiscoverContentViewModel$getSeriesShelfPage$2(hallChannelDetail3, this, hallSecondChannelDetail, hallResponse3, i7, hallResponse2, str, i8, j, null));
    }

    public final void G(String str, boolean z) {
        h(null, null, new DiscoverContentViewModel$notifyItemCollect$1(this, str, z, null));
    }

    public final void H(String str) {
        Object next;
        str.getClass();
        pn3 pn3Var = new pn3(new qn3(CollectionsKt.F(this.f2035i), true, gp2.b));
        do {
            if (!pn3Var.hasNext()) {
                next = null;
                break;
            }
            next = pn3Var.next();
        } while (!((pd9) next).a.equals(str));
        pd9 pd9Var = (pd9) next;
        if (pd9Var == null) {
            return;
        }
        String str2 = pd9Var.a;
        if (pd9Var.b <= 0) {
            return;
        }
        LinkedHashMap linkedHashMap = this.S;
        Long l = (Long) linkedHashMap.get(str2);
        long jLongValue = (l != null ? l.longValue() : 0L) + 1;
        linkedHashMap.put(str2, Long.valueOf(jLongValue));
        h("api/ms/hall/refreshSeriesBookshelf", new hb(23, this, pd9Var), new DiscoverContentViewModel$refreshSeriesBookshelf$2(pd9Var, this, jLongValue, null));
    }

    public final void I(tg4 tg4Var) {
        try {
            if (this.f2035i.remove(tg4Var)) {
                this.L.postValue(Boolean.TRUE);
            }
        } catch (Exception e) {
            yz0.n(e, "removeWatchHistoryShelf  exception=", this.B);
        }
    }

    @Override // com.newleaf.app.android.victor.hall.discover.viewmodel.c
    public final boolean t() {
        e eVar = this.g;
        return eVar != null && this.n == eVar.m() && this.m == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean y(String str) {
        ObservableArrayList observableArrayList;
        HallBannerInfo hallPic;
        BannerJumpParam jump_param;
        String playlistId;
        boolean zB;
        if (str == null) {
            str = "";
        }
        String string = StringsKt.x0(str).toString();
        if (string.length() != 0 && ((observableArrayList = this.f2035i) == null || !observableArrayList.isEmpty())) {
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                if (t instanceof zq2) {
                    ArrayList arrayListE = ((zq2) t).e();
                    if (!arrayListE.isEmpty()) {
                        int size2 = arrayListE.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                Object obj = arrayListE.get(i3);
                                i3++;
                                String id = ((SeriesCombineInfo) obj).getId();
                                if (id == null) {
                                    id = "";
                                }
                                if (Intrinsics.b(StringsKt.x0(id).toString(), string)) {
                                    zB = true;
                                }
                            }
                        }
                    }
                    zB = false;
                } else if (t instanceof cr2) {
                    ArrayList arrayListE2 = ((cr2) t).e();
                    if (!arrayListE2.isEmpty()) {
                        int size3 = arrayListE2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size3) {
                                Object obj2 = arrayListE2.get(i4);
                                i4++;
                                String id2 = ((SeriesCombineInfo) obj2).getId();
                                if (id2 == null) {
                                    id2 = "";
                                }
                                if (Intrinsics.b(StringsKt.x0(id2).toString(), string)) {
                                    zB = true;
                                }
                            }
                        }
                    }
                    zB = false;
                } else if (t instanceof j) {
                    zB = Intrinsics.b(StringsKt.x0(((j) t).a()).toString(), string);
                } else {
                    if ((t instanceof gg4) && (hallPic = ((gg4) t).b.getHallPic()) != null && hallPic.getJump_type() == 2 && hallPic.getApp_page() == 15 && (jump_param = hallPic.getJump_param()) != null && (playlistId = jump_param.getPlaylistId()) != null && playlistId.length() > 0) {
                        BannerJumpParam jump_param2 = hallPic.getJump_param();
                        String playlistId2 = jump_param2 != null ? jump_param2.getPlaylistId() : null;
                        if (playlistId2 == null) {
                            playlistId2 = "";
                        }
                        if (Intrinsics.b(StringsKt.x0(playlistId2).toString(), string)) {
                            zB = true;
                        }
                    }
                    zB = false;
                }
                if (zB) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void z(RefreshScene refreshScene, boolean z) {
        if (this.I) {
            return;
        }
        int i2 = 1;
        this.I = true;
        this.V++;
        HallResponse hallResponse = this.C;
        boolean z2 = (hallResponse != null ? hallResponse.getShelfPageSize() : null) != null;
        this.X = z2;
        if (z2) {
            this.W = false;
        }
        if (refreshScene != RefreshScene.DROP_DOWN && refreshScene != RefreshScene.CLICK_TAB && z) {
            this.b.setValue(1);
        }
        h("api/ms/hall/infoV4", new dp2(this, i2), new DiscoverContentViewModel$getDiscoverDataByNet$2(this, refreshScene, null));
    }
}
