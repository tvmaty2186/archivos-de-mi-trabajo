package com.newleaf.app.android.victor.profile.store;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.web.WebCustomDialog;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import defpackage.aa;
import defpackage.ca;
import defpackage.cf;
import defpackage.cx9;
import defpackage.ex9;
import defpackage.fo8;
import defpackage.fx9;
import defpackage.g14;
import defpackage.goa;
import defpackage.gx9;
import defpackage.he9;
import defpackage.hx9;
import defpackage.igb;
import defpackage.ix9;
import defpackage.jc7;
import defpackage.jg;
import defpackage.ji1;
import defpackage.jx9;
import defpackage.lb0;
import defpackage.mx9;
import defpackage.nk2;
import defpackage.nx9;
import defpackage.ox9;
import defpackage.px9;
import defpackage.qr5;
import defpackage.qx9;
import defpackage.rv;
import defpackage.t57;
import defpackage.u8b;
import defpackage.ue9;
import defpackage.ww4;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yt9;
import defpackage.yz7;
import defpackage.zx9;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/store/StoreOldFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lg14;", "Lzx9;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StoreOldFragment extends BaseVMFragment<g14, zx9> {
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2293i;
    public GridLayoutManager j;
    public int k;
    public SkuDetail l;
    public yt9 m;
    public long n;
    public final long o;
    public boolean p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final ca t;
    public final Lazy u;
    public final cf v;
    public final Lazy w;

    public StoreOldFragment() {
        super(true);
        this.f2292h = "";
        this.k = 11;
        this.o = 500L;
        this.q = a.b(new hx9(this, 0));
        this.r = a.b(new hx9(this, 1));
        int i2 = 2;
        this.s = a.b(new hx9(this, i2));
        ca caVarRegisterForActivityResult = registerForActivityResult(new aa(i2), new ix9(this));
        caVarRegisterForActivityResult.getClass();
        this.t = caVarRegisterForActivityResult;
        this.u = a.b(new hx9(this, 3));
        this.v = new cf(this, 12);
        this.w = a.b(new hx9(this, 4));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_old_store;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        HashMap map = nk2.a;
        b bVarA = nk2.a(TabType.STORE);
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        bVarA.j(lifecycle, null, null);
        ((zx9) l()).v = false;
        ((zx9) l()).u = false;
        Bundle arguments = getArguments();
        if (arguments != null) {
            zx9 zx9Var = (zx9) l();
            String string = arguments.getString("_pre_page_name");
            if (string == null) {
                string = "";
            }
            zx9Var.k = string;
            zx9 zx9Var2 = (zx9) l();
            String string2 = arguments.getString("orderSrc");
            if (string2 == null) {
                string2 = "main_scene_shop";
            }
            zx9Var2.l = string2;
            ((zx9) l()).m = (EnterStoreBookData) arguments.getSerializable("episodeEntity");
            ((zx9) l()).r = arguments.getString("playTraceId");
            ((zx9) l()).n = arguments.getInt("unlockFlow");
            zx9 zx9Var3 = (zx9) l();
            String string3 = arguments.getString("preFrom", "");
            string3.getClass();
            zx9Var3.o = string3;
            zx9 zx9Var4 = (zx9) l();
            String string4 = arguments.getString("click_clip_id", "");
            string4.getClass();
            zx9Var4.p = string4;
            zx9 zx9Var5 = (zx9) l();
            String string5 = arguments.getString("clip_id", "");
            string5.getClass();
            zx9Var5.q = string5;
            this.g = arguments.getInt("requestCode", 0);
            ((zx9) l()).s = arguments.getString("report_info");
            ((zx9) l()).t = arguments.getInt("pay_mode", -1);
            zx9 zx9Var6 = (zx9) l();
            String string6 = arguments.getString("appEntry", "others");
            string6.getClass();
            zx9Var6.z = string6;
        }
        ((zx9) l()).k(true);
        LiveEventBus.get("pay_success").observe(getViewLifecycleOwner(), new fx9(this, 4));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        g14 g14Var = (g14) k();
        ww4 ww4Var = g14Var.s;
        ww4Var.t.post(new yz7(this, g14Var));
        ww4Var.w.setText(getString(R.string.store));
        ImageView imageView = ww4Var.r;
        imageView.getClass();
        imageView.setVisibility(8);
        AppCompatTextView appCompatTextView = ww4Var.v;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(0);
        goa.n(new ue9(19), appCompatTextView);
        goa.n(new hx9(this, 6), ww4Var.q);
        g14Var.q.setOnClickRefresh(new hx9(this, 7));
        rv.Y(this, new gx9(this, 2));
        jx9 jx9Var = new jx9(this, getViewLifecycleOwner());
        ox9 ox9Var = new ox9(getViewLifecycleOwner(), 4, R.layout.item_store_sku_title_view);
        nx9 nx9Var = new nx9(getViewLifecycleOwner(), 4, R.layout.item_store_bottom_layout);
        mx9 mx9Var = new mx9(this, getViewLifecycleOwner());
        px9 px9Var = new px9(getViewLifecycleOwner(), 4, R.layout.item_store_valentine_layout);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((zx9) l()).g);
        observableListMultiTypeAdapter.register(StoreTopTip.class, (ItemViewDelegate) jx9Var);
        observableListMultiTypeAdapter.register(StoreBottomTip.class, (ItemViewDelegate) nx9Var);
        observableListMultiTypeAdapter.register(StoreSkuTitle.class, (ItemViewDelegate) ox9Var);
        observableListMultiTypeAdapter.register(StoreBanner.class, (ItemViewDelegate) mx9Var);
        observableListMultiTypeAdapter.register(StoreValentine.class, (ItemViewDelegate) px9Var);
        this.f2293i = observableListMultiTypeAdapter;
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((g14) k()).r;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerViewAtViewPager2.getContext(), 6);
        gridLayoutManager.g = (qx9) this.s.getValue();
        this.j = gridLayoutManager;
        lb0.Y(recyclerViewAtViewPager2, (cx9) this.r.getValue());
        recyclerViewAtViewPager2.setLayoutManager(this.j);
        recyclerViewAtViewPager2.setAdapter(this.f2293i);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1002) {
            ((zx9) l()).k(true);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        FragmentActivity activity;
        WebCustomDialog webCustomDialog;
        super.onResume();
        if (((zx9) l()).v) {
            return;
        }
        int i2 = 0;
        if (((zx9) l()).x) {
            ((zx9) l()).x = false;
            return;
        }
        if (((zx9) l()).u) {
            ((zx9) l()).u = false;
            return;
        }
        p pVar = p.a;
        if (p.f) {
            p.f = false;
            return;
        }
        igb igbVar = igb.d;
        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.STORE;
        if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
            return;
        }
        int i3 = 1;
        try {
            WeakReference weakReference = igbVar.c;
            if (weakReference != null && (webCustomDialog = (WebCustomDialog) weakReference.get()) != null && webCustomDialog.a()) {
                return;
            }
        } catch (Exception unused) {
        }
        yt9 yt9Var = com.newleaf.app.android.victor.lottery.a.j;
        if ((yt9Var == null || !yt9Var.isActive()) && com.newleaf.app.android.victor.lottery.a.k == null && (activity = getActivity()) != null) {
            p.u((AppCompatActivity) activity, new VipLimitTimeDiscountManager$DialogShowScene[]{vipLimitTimeDiscountManager$DialogShowScene}, (ReportBean) this.w.getValue(), null, null, new ex9(this, i2), new ex9(this, i3), 48);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return zx9.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        int i2 = 2;
        ((zx9) l()).A.observe(getViewLifecycleOwner(), new he9(2, new gx9(this, 3)));
        ((zx9) l()).B.observe(getViewLifecycleOwner(), new he9(2, new gx9(this, 4)));
        int i3 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG, String.class).observe(getViewLifecycleOwner(), new fx9(this, i3));
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_BINDING_LOGIN_DIALOG, Integer.TYPE).observe(getViewLifecycleOwner(), new fx9(this, 1));
        if (!xxa.a.Q()) {
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(getViewLifecycleOwner(), (jc7) this.u.getValue());
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new fx9(this, i2));
        ((zx9) l()).f4784i.observe(getViewLifecycleOwner(), new he9(2, new gx9(this, i3)));
    }

    public final xw5 v() {
        return (xw5) this.q.getValue();
    }

    public final void w(boolean z) {
        if (this.p) {
            return;
        }
        this.p = true;
        EnterStoreBookData enterStoreBookData = ((zx9) l()).m;
        String bookId = enterStoreBookData != null ? enterStoreBookData.getBookId() : null;
        EnterStoreBookData enterStoreBookData2 = ((zx9) l()).m;
        String chapterId = enterStoreBookData2 != null ? enterStoreBookData2.getChapterId() : null;
        EnterStoreBookData enterStoreBookData3 = ((zx9) l()).m;
        Integer numValueOf = enterStoreBookData3 != null ? Integer.valueOf(enterStoreBookData3.getSerialNumber()) : null;
        LiveEventBus.get("recharge_success").post(new fo8(bookId == null ? "" : bookId, chapterId == null ? "" : chapterId, "store_back", numValueOf != null ? numValueOf.intValue() : 0, z, Intrinsics.b(((zx9) l()).o, "interact") ? "interact" : "normal"));
    }

    public final void x(SkuDetail skuDetail, String str) {
        if (skuDetail != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.n < this.o) {
                return;
            }
            this.n = jElapsedRealtime;
            this.l = skuDetail;
            ((zx9) l()).v = true;
            this.f2292h = ji1.r();
            ((zx9) l()).w = false;
            ((zx9) l()).x = false;
            ReportBean reportBean = new ReportBean();
            reportBean.setSceneName("main_scene");
            reportBean.setPageName("store");
            if (str == null) {
                str = ((zx9) l()).l;
            }
            reportBean.setOrderSrc(str);
            reportBean.setTraceId(this.f2292h);
            reportBean.setPlayTraceId(((zx9) l()).r);
            FragmentActivity activity = getActivity();
            reportBean.setScreenType(activity != null ? Integer.valueOf(u8b.e(activity)) : 1);
            reportBean.setReportInfo(((zx9) l()).s);
            reportBean.setQuickBuy(0);
            reportBean.setClickClipId(((zx9) l()).p);
            reportBean.setClipId(((zx9) l()).q);
            EnterStoreBookData enterStoreBookData = ((zx9) l()).m;
            reportBean.setBookId(enterStoreBookData != null ? enterStoreBookData.getBookId() : null);
            EnterStoreBookData enterStoreBookData2 = ((zx9) l()).m;
            reportBean.setChapterId(enterStoreBookData2 != null ? enterStoreBookData2.getChapterId() : null);
            EnterStoreBookData enterStoreBookData3 = ((zx9) l()).m;
            reportBean.setChapterOrderId(enterStoreBookData3 != null ? Integer.valueOf(enterStoreBookData3.getSerialNumber()) : null);
            EnterStoreBookData enterStoreBookData4 = ((zx9) l()).m;
            reportBean.setTBookId(enterStoreBookData4 != null ? enterStoreBookData4.getTBookId() : null);
            com.newleaf.app.android.victor.paylib.a aVar = com.newleaf.app.android.victor.paylib.a.l;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.getClass();
            aVar.h(fragmentActivityRequireActivity, this.l, reportBean, this.v);
        }
    }

    public final void y(VipSkuDetail vipSkuDetail, String str, String str2) {
        String chapterId;
        String bookId;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            EnterStoreBookData enterStoreBookData = ((zx9) l()).m;
            String str3 = (enterStoreBookData == null || (bookId = enterStoreBookData.getBookId()) == null) ? "" : bookId;
            EnterStoreBookData enterStoreBookData2 = ((zx9) l()).m;
            String str4 = (enterStoreBookData2 == null || (chapterId = enterStoreBookData2.getChapterId()) == null) ? "" : chapterId;
            EnterStoreBookData enterStoreBookData3 = ((zx9) l()).m;
            Integer numValueOf = enterStoreBookData3 != null ? Integer.valueOf(enterStoreBookData3.getSerialNumber()) : null;
            if (str2 == null) {
                str2 = PopPosition.STORE.getValue();
            }
            t57.l(activity, "main_scene", "store", str3, str4, numValueOf, str2, str, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, getChildFragmentManager(), new jg(this, activity, 2));
        }
    }
}
