package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.text.TextUtils;
import android.util.SparseArray;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTab;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.p;
import defpackage.b52;
import defpackage.fq2;
import defpackage.jl5;
import defpackage.mr6;
import defpackage.rv;
import defpackage.s2b;
import defpackage.xxa;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.newleaf.app.android.victor.base.mvvm.a {
    public HallResponse g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2029i;
    public String k;
    public yt9 l;
    public yt9 m;
    public int n;
    public boolean o;
    public int j = -1;
    public final Lazy p = kotlin.a.b(new b52(20));
    public final SparseArray q = new SparseArray();
    public final mr6 r = new mr6();
    public final mr6 s = new mr6();
    public final mr6 t = new mr6();
    public final mr6 u = new mr6();
    public final ArrayList v = new ArrayList();
    public final mr6 w = new mr6();
    public final mr6 x = new mr6();

    public static final void j(e eVar, HallResponse hallResponse) {
        HallChannelDetail hallChannelDetail;
        HallSecondChannelDetail hallSecondChannelDetail;
        ArrayList<HallSecondChannelDetail> sonList;
        HallSecondChannelDetail hallSecondChannelDetail2;
        HallChannelDetail hallChannelDetail2;
        mr6 mr6Var = eVar.b;
        ArrayList<HallChannelDetail> tabList = hallResponse.getTabList();
        if (tabList != null) {
            int size = tabList.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    hallChannelDetail2 = null;
                    break;
                } else {
                    hallChannelDetail2 = tabList.get(i2);
                    i2++;
                }
            } while (hallChannelDetail2.is_current() != 1);
            hallChannelDetail = hallChannelDetail2;
        } else {
            hallChannelDetail = null;
        }
        if (hallChannelDetail == null || (sonList = hallChannelDetail.getSonList()) == null) {
            hallSecondChannelDetail = null;
        } else {
            int size2 = sonList.size();
            int i3 = 0;
            do {
                if (i3 >= size2) {
                    hallSecondChannelDetail2 = null;
                    break;
                } else {
                    hallSecondChannelDetail2 = sonList.get(i3);
                    i3++;
                }
            } while (hallSecondChannelDetail2.isCurrent() != 1);
            hallSecondChannelDetail = hallSecondChannelDetail2;
        }
        t(hallResponse.getTabList());
        eVar.g = hallResponse;
        eVar.f2029i = hallChannelDetail != null ? hallChannelDetail.getTab_id() : 0;
        if (hallSecondChannelDetail == null) {
            eVar.j = -999;
        } else if (hallSecondChannelDetail.getType() == 1) {
            eVar.k = hallSecondChannelDetail.getTagId();
            eVar.j = -1;
        } else {
            eVar.j = hallSecondChannelDetail.getTabId();
            eVar.k = null;
        }
        eVar.q.clear();
        eVar.f2028h = hallResponse.getTabMd5();
        mr6 mr6Var2 = eVar.u;
        List<String> searchKeywordList = hallResponse.getSearchKeywordList();
        if (searchKeywordList == null) {
            searchKeywordList = (ArrayList) eVar.p.getValue();
        }
        mr6Var2.setValue(searchKeywordList);
        mr6 mr6Var3 = eVar.r;
        ArrayList<HallChannelDetail> tabList2 = hallResponse.getTabList();
        if (tabList2 == null) {
            tabList2 = new ArrayList<>();
        }
        mr6Var3.setValue(tabList2);
        ArrayList<HallBookShelf> lists = hallResponse.getLists();
        if (lists == null || !(!lists.isEmpty())) {
            mr6Var.setValue(4);
        } else {
            mr6Var.setValue(2);
        }
    }

    public static void t(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                HallChannelDetail hallChannelDetail = (HallChannelDetail) obj;
                ArrayList<HallSecondChannelDetail> sonList = hallChannelDetail.getSonList();
                HallSecondChannelDetail hallSecondChannelDetail = null;
                if (sonList != null) {
                    int size2 = sonList.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        HallSecondChannelDetail hallSecondChannelDetail2 = sonList.get(i3);
                        i3++;
                        HallSecondChannelTab tab = hallSecondChannelDetail2.getTab();
                        if (tab != null && tab.isShowRedPoint()) {
                            hallSecondChannelDetail = hallSecondChannelDetail2;
                            break;
                        }
                    }
                    hallSecondChannelDetail = hallSecondChannelDetail;
                }
                if (hallSecondChannelDetail != null) {
                    int tab_id = hallChannelDetail.getTab_id();
                    HallSecondChannelTab tab2 = hallSecondChannelDetail.getTab();
                    String str = tab_id + SubSlotAdStatusManager.SPLIT_S + (tab2 != null ? Integer.valueOf(tab2.getTabId()) : "");
                    hallChannelDetail.setShowRedPoint(true);
                    hallChannelDetail.setRedPointTabMark(str);
                    hallSecondChannelDetail.setRedPointTabMark(str);
                } else if (hallChannelDetail.isShowRedPoint()) {
                    hallChannelDetail.setRedPointTabMark(String.valueOf(hallChannelDetail.getTab_id()));
                }
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.a, defpackage.xab
    public final void d() {
        this.q.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0099, code lost:
    
        if (android.text.TextUtils.equals(r1 != null ? r1.getSecondChannelId() : null, r7 != null ? r7.getSecondChannelId() : null) != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(com.newleaf.app.android.victor.hall.bean.HallResponse r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto La4
            java.util.ArrayList r1 = r10.getLists()
            if (r1 == 0) goto La4
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 != r2) goto La4
            java.util.ArrayList r1 = r10.getTabList()
            if (r1 == 0) goto La4
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            com.newleaf.app.android.victor.hall.bean.HallChannelDetail r1 = (com.newleaf.app.android.victor.hall.bean.HallChannelDetail) r1
            if (r1 != 0) goto L21
            goto La4
        L21:
            java.util.ArrayList r3 = r10.getTabList()
            if (r3 == 0) goto La4
            int r4 = r3.size()
            r5 = r0
        L2c:
            r6 = 0
            if (r5 >= r4) goto L3f
            java.lang.Object r7 = r3.get(r5)
            int r5 = r5 + 1
            r8 = r7
            com.newleaf.app.android.victor.hall.bean.HallChannelDetail r8 = (com.newleaf.app.android.victor.hall.bean.HallChannelDetail) r8
            int r8 = r8.is_current()
            if (r8 != r2) goto L2c
            goto L40
        L3f:
            r7 = r6
        L40:
            com.newleaf.app.android.victor.hall.bean.HallChannelDetail r7 = (com.newleaf.app.android.victor.hall.bean.HallChannelDetail) r7
            if (r7 != 0) goto L46
            goto La4
        L46:
            int r3 = r1.getTab_id()
            int r4 = r7.getTab_id()
            if (r3 == r4) goto L51
            goto La4
        L51:
            java.util.ArrayList r1 = r1.getSonList()
            if (r1 == 0) goto L5e
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail r1 = (com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail) r1
            goto L5f
        L5e:
            r1 = r6
        L5f:
            java.util.ArrayList r3 = r7.getSonList()
            if (r3 == 0) goto L80
            int r4 = r3.size()
            r5 = r0
        L6a:
            if (r5 >= r4) goto L7c
            java.lang.Object r7 = r3.get(r5)
            int r5 = r5 + 1
            r8 = r7
            com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail r8 = (com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail) r8
            int r8 = r8.isCurrent()
            if (r8 != r2) goto L6a
            goto L7d
        L7c:
            r7 = r6
        L7d:
            com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail r7 = (com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail) r7
            goto L81
        L80:
            r7 = r6
        L81:
            if (r1 != 0) goto L85
            if (r7 == 0) goto L9b
        L85:
            if (r1 == 0) goto L8c
            java.lang.String r1 = r1.getSecondChannelId()
            goto L8d
        L8c:
            r1 = r6
        L8d:
            if (r7 == 0) goto L94
            java.lang.String r3 = r7.getSecondChannelId()
            goto L95
        L94:
            r3 = r6
        L95:
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 == 0) goto La4
        L9b:
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$asyncCacheDiscoverData$1$1 r0 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$asyncCacheDiscoverData$1$1
            r0.<init>(r10, r6)
            r9.h(r6, r6, r0)
            return r2
        La4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e.k(com.newleaf.app.android.victor.hall.bean.HallResponse):boolean");
    }

    public final void l() {
        int popupBundleSwitch;
        int iJ;
        p pVar = p.a;
        int i2 = 0;
        if (p.f) {
            p.f = false;
            return;
        }
        Integer num = com.newleaf.app.android.victor.marketing.a.d;
        if (num == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
            UserInfo userInfoB = xxa.a.B();
            popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
        } else {
            popupBundleSwitch = num.intValue();
        }
        boolean z = popupBundleSwitch == 1;
        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
        vipLimitTimeDiscountManager$DialogShowScene.getClass();
        l lVar = xxa.a;
        VipLimitTimePopupConfig vipLimitTimePopupConfigG = lVar.G();
        if (vipLimitTimePopupConfigG != null) {
            rv.S("VipLimitTimeDiscountManager", "--isMeetTriggerCondition   curScene=" + vipLimitTimeDiscountManager$DialogShowScene + "  triggerScene=" + vipLimitTimePopupConfigG.getTriggerScene() + "  popupStage=" + vipLimitTimePopupConfigG.getPopupStage() + " --");
            if (p.o(new VipLimitTimeDiscountManager$DialogShowScene[]{vipLimitTimeDiscountManager$DialogShowScene}, vipLimitTimePopupConfigG.getTriggerScene())) {
                try {
                    VipLimitTimePopupConfig vipLimitTimePopupConfigG2 = lVar.G();
                    if (vipLimitTimePopupConfigG2 != null) {
                        Lazy lazy = s2b.a;
                        iJ = s2b.j(vipLimitTimePopupConfigG2.getConfigId());
                    } else {
                        iJ = 0;
                    }
                } catch (Exception unused) {
                }
                if (iJ >= vipLimitTimePopupConfigG.getPopupStage()) {
                    i2 = 1;
                }
            }
        }
        int i3 = i2 ^ 1;
        yt9 yt9Var = this.l;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.l = h("/api/video/hall/checkPop", null, new DiscoverFirstChannelViewModel$checkHallDialog$1(i3, z, this, null));
    }

    public final int m() {
        ArrayList<HallChannelDetail> tabList;
        HallChannelDetail hallChannelDetail;
        HallResponse hallResponse = this.g;
        if (hallResponse == null || (tabList = hallResponse.getTabList()) == null || (hallChannelDetail = (HallChannelDetail) CollectionsKt.firstOrNull(tabList)) == null) {
            return 0;
        }
        return hallChannelDetail.getTab_id();
    }

    public final int n() {
        HallResponse hallResponse = this.g;
        if (hallResponse != null) {
            return hallResponse.getHall_id();
        }
        return 0;
    }

    public final void o(RefreshScene refreshScene) {
        if (this.o) {
            return;
        }
        int i2 = this.n;
        this.o = true;
        this.b.setValue(1);
        h("api/ms/hall/infoV4", new fq2(this, i2), new DiscoverFirstChannelViewModel$getNetData$2(refreshScene, i2, this, null));
    }

    public final HallResponse p(int i2, HallSecondChannelDetail hallSecondChannelDetail) {
        if (i2 != this.f2029i || hallSecondChannelDetail == null) {
            return null;
        }
        if ((hallSecondChannelDetail.getType() == 1 || hallSecondChannelDetail.getTabId() != this.j) && !(hallSecondChannelDetail.getType() == 1 && TextUtils.equals(hallSecondChannelDetail.getTagId(), this.k))) {
            return null;
        }
        return this.g;
    }

    public final void q() {
        this.b.setValue(1);
        int i2 = this.n;
        h(null, new fq2(i2, this, 1), new DiscoverFirstChannelViewModel$initData$2(i2, this, null));
    }

    public final boolean r(HallResponse hallResponse, Function0 function0) {
        HallChannelDetail hallChannelDetail;
        HallSecondChannelDetail hallSecondChannelDetail;
        ArrayList<HallSecondChannelDetail> sonList;
        HallSecondChannelDetail hallSecondChannelDetail2;
        HallChannelDetail hallChannelDetail2;
        hallResponse.getClass();
        if (TextUtils.equals(this.f2028h, hallResponse.getTabMd5())) {
            return false;
        }
        rv.C("DiscoverFirstChannelViewModel", jl5.i("--isChannelMd5Change newMd5=", hallResponse.getTabMd5(), " oldMD5=", this.f2028h, "  --"));
        function0.invoke();
        try {
            ArrayList<HallChannelDetail> tabList = hallResponse.getTabList();
            if (tabList != null) {
                int size = tabList.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        hallChannelDetail2 = null;
                        break;
                    }
                    hallChannelDetail2 = tabList.get(i2);
                    i2++;
                } while (hallChannelDetail2.is_current() != 1);
                hallChannelDetail = hallChannelDetail2;
            } else {
                hallChannelDetail = null;
            }
            if (hallChannelDetail == null || (sonList = hallChannelDetail.getSonList()) == null) {
                hallSecondChannelDetail = null;
            } else {
                int size2 = sonList.size();
                int i3 = 0;
                do {
                    if (i3 >= size2) {
                        hallSecondChannelDetail2 = null;
                        break;
                    }
                    hallSecondChannelDetail2 = sonList.get(i3);
                    i3++;
                } while (hallSecondChannelDetail2.isCurrent() != 1);
                hallSecondChannelDetail = hallSecondChannelDetail2;
            }
            t(hallResponse.getTabList());
            hallResponse.setNetData(true);
            this.g = hallResponse;
            this.f2028h = hallResponse.getTabMd5();
            this.f2029i = hallChannelDetail != null ? hallChannelDetail.getTab_id() : 0;
            if (hallSecondChannelDetail != null) {
                if (hallSecondChannelDetail.getType() == 1) {
                    this.k = hallSecondChannelDetail.getTagId();
                    this.j = -1;
                } else {
                    this.j = hallSecondChannelDetail.getTabId();
                    this.k = null;
                }
            }
            this.q.clear();
        } catch (Exception e) {
            rv.C("DiscoverFirstChannelViewModel", "--updatePreloadData exception=" + e + " --");
        }
        ArrayList<HallChannelDetail> tabList2 = hallResponse.getTabList();
        if (tabList2 == null) {
            tabList2 = new ArrayList<>();
        }
        this.r.setValue(tabList2);
        return true;
    }

    public final void s(int i2, int i3) {
        yt9 yt9Var = this.m;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        int i4 = this.n + 1;
        this.n = i4;
        this.b.setValue(1);
        this.m = h(null, new fq2(i4, this, 2), new DiscoverFirstChannelViewModel$openNovelBenefitChannel$2(i2, i3, i4, this, null));
    }
}
