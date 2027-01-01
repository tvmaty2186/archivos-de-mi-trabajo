package com.newleaf.app.android.victor.vip.v2;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscribeVipInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.web.WebCustomDialog;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import com.newleaf.app.android.victor.vip.ComingSoonInfo;
import com.newleaf.app.android.victor.vip.HaveVipInterestGroupInfo;
import com.newleaf.app.android.victor.vip.InterestGroupInfo;
import com.newleaf.app.android.victor.vip.InterestInfo;
import com.newleaf.app.android.victor.vip.RecommendInfo;
import com.newleaf.app.android.victor.vip.VipAisActivateEntry;
import com.newleaf.app.android.victor.vip.VipAisExpiredEntry;
import com.newleaf.app.android.victor.vip.VipBenefitDialogConfig;
import com.newleaf.app.android.victor.vip.VipMainInfoResp;
import com.newleaf.app.android.victor.vip.VipPausedSubscriptionEntry;
import com.newleaf.app.android.victor.vip.VipTipsBeanV2;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$lambda$6$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$lambda$7$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.vip.v2.a;
import defpackage.aa;
import defpackage.bhb;
import defpackage.ca;
import defpackage.cd1;
import defpackage.cgb;
import defpackage.chb;
import defpackage.eya;
import defpackage.fgb;
import defpackage.fhb;
import defpackage.fo8;
import defpackage.g58;
import defpackage.ghb;
import defpackage.goa;
import defpackage.he9;
import defpackage.igb;
import defpackage.j2b;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.jr0;
import defpackage.js1;
import defpackage.ki1;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.na4;
import defpackage.nh;
import defpackage.nh1;
import defpackage.o0a;
import defpackage.ph;
import defpackage.ph4;
import defpackage.pq1;
import defpackage.qy9;
import defpackage.rea;
import defpackage.rh4;
import defpackage.rl9;
import defpackage.so8;
import defpackage.sz9;
import defpackage.t57;
import defpackage.ta;
import defpackage.tp0;
import defpackage.tx1;
import defpackage.u8b;
import defpackage.un8;
import defpackage.ux1;
import defpackage.w34;
import defpackage.w69;
import defpackage.w71;
import defpackage.ww4;
import defpackage.wx1;
import defpackage.x0a;
import defpackage.xgb;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y4;
import defpackage.ygb;
import defpackage.yt9;
import defpackage.z69;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/vip/v2/VipMainActivityV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lta;", "Lcom/newleaf/app/android/victor/vip/v2/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipMainActivityV2 extends BaseVMActivity<ta, a> {
    public static final /* synthetic */ int W = 0;
    public final LinkedHashSet E;
    public String F;
    public final float G;
    public VipSkuDetail H;
    public boolean I;
    public boolean J;
    public boolean K;
    public rh4 L;
    public yt9 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public SubscriptionCouponInfo Q;
    public VipSkuDetail R;
    public final Lazy S;
    public final ca T;
    public final Lazy U;
    public final Lazy V;

    public VipMainActivityV2() {
        super(0);
        this.E = new LinkedHashSet();
        this.F = "";
        this.G = 130.0f;
        this.N = true;
        this.S = kotlin.a.b(new ygb(this, 7));
        this.T = registerForActivityResult(new aa(2), new eya(this, 4));
        this.U = kotlin.a.b(new ygb(this, 8));
        this.V = kotlin.a.b(new ygb(this, 9));
    }

    public static final void K(final VipMainActivityV2 vipMainActivityV2, final VipBenefitDialogConfig vipBenefitDialogConfig) {
        vipMainActivityV2.getClass();
        l lVar = xxa.a;
        if (!lVar.p0() || StringsKt.V(vipBenefitDialogConfig.getPopupId()) || vipBenefitDialogConfig.getPopupTimes() <= 0) {
            return;
        }
        g gVar = g.a;
        String popupId = vipBenefitDialogConfig.getPopupId();
        popupId.getClass();
        int i2 = 0;
        int i3 = 1;
        if (popupId.length() != 0) {
            String strI = js1.i(lVar.A(), "_vip_benefit_popup_", popupId);
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            if (g58Var.b(0, strI).intValue() >= 1) {
                return;
            }
        }
        w71 w71Var = new w71(vipMainActivityV2, new cgb(vipBenefitDialogConfig.getTitle(), vipBenefitDialogConfig.getSubtitle(), vipBenefitDialogConfig.getDesc(), vipBenefitDialogConfig.getConfirmBtnText(), new ygb(vipMainActivityV2, i2), new ygb(vipMainActivityV2, i3), null));
        w71Var.setOnShowListener(new DialogInterface.OnShowListener(vipMainActivityV2) { // from class: zgb
            public final /* synthetic */ VipMainActivityV2 b;

            {
                this.b = vipMainActivityV2;
            }

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i4 = VipMainActivityV2.W;
                g gVar2 = g.a;
                String popupId2 = vipBenefitDialogConfig.getPopupId();
                popupId2.getClass();
                if (popupId2.length() != 0) {
                    String strI2 = js1.i(xxa.a.A(), "_vip_benefit_popup_", popupId2);
                    g58 g58Var2 = g.b;
                    if (g58Var2 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    int iIntValue = g58Var2.b(0, strI2).intValue();
                    g58 g58Var3 = g.b;
                    if (g58Var3 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var3.h(iIntValue + 1, strI2);
                }
                a.l((a) this.b.D(), "novel_vip_activity_popopup", null, null, null, null, null, 62);
            }
        });
        w71Var.show();
    }

    public static String O(SubscriptionCouponInfo subscriptionCouponInfo) {
        String string;
        List<String> listI = cd1.i(subscriptionCouponInfo.getPromotion_desc_text(), subscriptionCouponInfo.getVip_subtitle());
        ArrayList arrayList = new ArrayList();
        for (String str : listI) {
            String str2 = null;
            if (str != null && (string = StringsKt.x0(str).toString()) != null && string.length() > 0) {
                str2 = string;
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return CollectionsKt.U(arrayList, " ", null, null, null, 62);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_vip_main_v2_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        this.I = false;
        b bVar = na4.a;
        if (ji1.s(bVar.e)) {
            k kVar = k.k;
            b.t(bVar, kVar.e(), "inapp");
            b.t(bVar, kVar.h(), "subs");
        }
        a aVar = (a) D();
        Intent intent = getIntent();
        xxa.a.p0();
        if (intent != null) {
            intent.getStringExtra("tBookId");
            aVar.k = intent.getStringExtra("storyId");
            aVar.l = intent.getStringExtra("chapId");
            aVar.m = Integer.valueOf(intent.getIntExtra("chapOrderId", 0));
            aVar.j = intent.getStringExtra("play_trace_id");
            aVar.n = intent.getIntExtra("requestCode", 0);
            aVar.o = intent.getStringExtra("report_info");
            aVar.p = intent.getIntExtra("pay_mode", -1);
            String stringExtra = intent.getStringExtra("appEntry");
            if (stringExtra == null) {
                stringExtra = "profile";
            }
            aVar.q = stringExtra;
        }
        aVar.j(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ((ta) C()).v.a();
        TextView textView = ((ta) C()).B;
        textView.getClass();
        int i2 = 0;
        w34.J(textView, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
        ConstraintLayout constraintLayout = ((ta) C()).q;
        constraintLayout.getClass();
        jr0.O(constraintLayout, goa.e(4.0f));
        ConstraintLayout constraintLayout2 = ((ta) C()).r;
        ArrayList arrayListK = cd1.k(new tx1(Color.parseColor("#2E1303"), 0.0f), new tx1(Color.parseColor("#1B120C"), 0.2f));
        CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle = CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM;
        constraintLayout2.setBackground(new wx1(cd1.k(new ux1(arrayListK, customBackgroundLinearDrawable2$Angle)), z69.a(12.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_TOP, new ux1(cd1.k(new tx1(Color.parseColor("#FFEFEE"), 0.0f), new tx1(Color.parseColor("#33FFF7EE"), 0.05f), new tx1(Color.parseColor("#00281A0A"), 1.0f)), customBackgroundLinearDrawable2$Angle), z69.a(0.5f), 32));
        goa.n(new ygb(this, 2), ((ta) C()).q);
        new w69(this, new xgb(this, i2));
        ta taVar = (ta) C();
        ww4 ww4Var = taVar.y;
        ww4Var.w.setAlpha(0.0f);
        ww4Var.w.setText(getString(R.string.vipcenter_title));
        ImageView imageView = ww4Var.r;
        imageView.getClass();
        int i3 = 4;
        imageView.setVisibility(4);
        ww4Var.q.setOnClickListener(new sz9(this, 9));
        ConstraintLayout constraintLayout3 = taVar.s;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(goa.e(16.0f));
        gradientDrawable.setColor(Color.parseColor("#1AFFFFFF"));
        constraintLayout3.setBackground(gradientDrawable);
        u8b.r(goa.e(14.0f), constraintLayout3);
        int i4 = 3;
        goa.n(new ygb(this, i4), constraintLayout3);
        int i5 = 6;
        taVar.u.setOnClickRefresh(new ygb(this, i5));
        taVar.w.addOnScrollListener(new tp0(i4, this, taVar));
        if (((a) D()).n == 107) {
            rea.c(getString(R.string.joinvip_hd_toast));
        }
        ((ta) C()).w.setItemAnimator(null);
        RecyclerView recyclerView = ((ta) C()).w;
        recyclerView.getClass();
        lb0.Y(recyclerView, new rl9(0, 0, 0, goa.e(12.0f)));
        ((ta) C()).w.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = ((ta) C()).w;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).f2426h);
        rh4 rh4Var = new rh4(this, (a) D());
        this.L = rh4Var;
        observableListMultiTypeAdapter.register(o0a.class, (ItemViewDelegate) rh4Var);
        observableListMultiTypeAdapter.register(ComingSoonInfo.class, (ItemViewDelegate) new nh1(this, ((a) D()).n, new bhb(this, i2), new chb(this, 0)));
        observableListMultiTypeAdapter.register(RecommendInfo.class, (ItemViewDelegate) new so8(this, ((a) D()).n, new chb(this, 1)));
        observableListMultiTypeAdapter.register(VipTipsBeanV2.class, (ItemViewDelegate) new fhb(this, this));
        observableListMultiTypeAdapter.register(InterestGroupInfo.class, (ItemViewDelegate) new fgb(this, (a) D()));
        observableListMultiTypeAdapter.register(HaveVipInterestGroupInfo.class, (ItemViewDelegate) new ph4(this, (a) D()));
        observableListMultiTypeAdapter.register(SubscribeVipInfo.class, (ItemViewDelegate) new x0a(this, new xgb(this, i3), new bhb(this, 1)));
        observableListMultiTypeAdapter.register(VipAisActivateEntry.class, (ItemViewDelegate) new nh(this, (a) D()));
        observableListMultiTypeAdapter.register(VipAisExpiredEntry.class, (ItemViewDelegate) new ph(this, 0, R.layout.item_vip_ais_expired_layout));
        observableListMultiTypeAdapter.register(VipPausedSubscriptionEntry.class, (ItemViewDelegate) new ghb(this, new xgb(this, 5), new xgb(this, i5)));
        recyclerView2.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: ahb
            public final /* synthetic */ VipMainActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                VipMainActivityV2 vipMainActivityV2 = this.b;
                switch (i3) {
                    case 0:
                        int i4 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 1:
                        int i5 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 2:
                        int i6 = VipMainActivityV2.W;
                        p pVar = p.a;
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.MEMBER;
                        if (p.g(vipLimitTimeDiscountManager$DialogShowScene)) {
                            igb igbVar = igb.d;
                            if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                                try {
                                    ((a) vipMainActivityV2.D()).j(false);
                                    igbVar.b(vipLimitTimeDiscountManager$DialogShowScene);
                                    if (vipMainActivityV2.R()) {
                                        vipMainActivityV2.T(true);
                                        vipMainActivityV2.setResult(106);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        if (vipMainActivityV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((a) vipMainActivityV2.D()).j(false);
                            if (vipMainActivityV2.R()) {
                                vipMainActivityV2.T(true);
                                vipMainActivityV2.setResult(106);
                            }
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        int i7 = VipMainActivityV2.W;
                        try {
                            yt9 yt9Var = vipMainActivityV2.M;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            vipMainActivityV2.M = ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$6$0$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    default:
                        int i8 = VipMainActivityV2.W;
                        ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$7$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2), 3);
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER).observe(this, new jc7(this) { // from class: ahb
            public final /* synthetic */ VipMainActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                VipMainActivityV2 vipMainActivityV2 = this.b;
                switch (i4) {
                    case 0:
                        int i5 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 1:
                        int i6 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 2:
                        int i7 = VipMainActivityV2.W;
                        p pVar = p.a;
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.MEMBER;
                        if (p.g(vipLimitTimeDiscountManager$DialogShowScene)) {
                            igb igbVar = igb.d;
                            if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                                try {
                                    ((a) vipMainActivityV2.D()).j(false);
                                    igbVar.b(vipLimitTimeDiscountManager$DialogShowScene);
                                    if (vipMainActivityV2.R()) {
                                        vipMainActivityV2.T(true);
                                        vipMainActivityV2.setResult(106);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        if (vipMainActivityV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((a) vipMainActivityV2.D()).j(false);
                            if (vipMainActivityV2.R()) {
                                vipMainActivityV2.T(true);
                                vipMainActivityV2.setResult(106);
                            }
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        int i8 = VipMainActivityV2.W;
                        try {
                            yt9 yt9Var = vipMainActivityV2.M;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            vipMainActivityV2.M = ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$6$0$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    default:
                        int i9 = VipMainActivityV2.W;
                        ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$7$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2), 3);
                        break;
                }
            }
        });
        ((a) D()).b.observe(this, new he9(5, new xgb(this, i3)));
        final int i4 = 2;
        ((a) D()).g.observe(this, new he9(5, new xgb(this, i4)));
        final int i5 = 3;
        ((a) D()).f2427i.observe(this, new he9(5, new xgb(this, i5)));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new jc7(this) { // from class: ahb
            public final /* synthetic */ VipMainActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i4;
                VipMainActivityV2 vipMainActivityV2 = this.b;
                switch (i6) {
                    case 0:
                        int i7 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 1:
                        int i8 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 2:
                        int i9 = VipMainActivityV2.W;
                        p pVar = p.a;
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.MEMBER;
                        if (p.g(vipLimitTimeDiscountManager$DialogShowScene)) {
                            igb igbVar = igb.d;
                            if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                                try {
                                    ((a) vipMainActivityV2.D()).j(false);
                                    igbVar.b(vipLimitTimeDiscountManager$DialogShowScene);
                                    if (vipMainActivityV2.R()) {
                                        vipMainActivityV2.T(true);
                                        vipMainActivityV2.setResult(106);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        if (vipMainActivityV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((a) vipMainActivityV2.D()).j(false);
                            if (vipMainActivityV2.R()) {
                                vipMainActivityV2.T(true);
                                vipMainActivityV2.setResult(106);
                            }
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        int i10 = VipMainActivityV2.W;
                        try {
                            yt9 yt9Var = vipMainActivityV2.M;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            vipMainActivityV2.M = ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$6$0$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    default:
                        int i11 = VipMainActivityV2.W;
                        ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$7$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2), 3);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_APP_RATE_DIALOG, String.class).observe(this, new jc7(this) { // from class: ahb
            public final /* synthetic */ VipMainActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i5;
                VipMainActivityV2 vipMainActivityV2 = this.b;
                switch (i6) {
                    case 0:
                        int i7 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 1:
                        int i8 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 2:
                        int i9 = VipMainActivityV2.W;
                        p pVar = p.a;
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.MEMBER;
                        if (p.g(vipLimitTimeDiscountManager$DialogShowScene)) {
                            igb igbVar = igb.d;
                            if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                                try {
                                    ((a) vipMainActivityV2.D()).j(false);
                                    igbVar.b(vipLimitTimeDiscountManager$DialogShowScene);
                                    if (vipMainActivityV2.R()) {
                                        vipMainActivityV2.T(true);
                                        vipMainActivityV2.setResult(106);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        if (vipMainActivityV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((a) vipMainActivityV2.D()).j(false);
                            if (vipMainActivityV2.R()) {
                                vipMainActivityV2.T(true);
                                vipMainActivityV2.setResult(106);
                            }
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        int i10 = VipMainActivityV2.W;
                        try {
                            yt9 yt9Var = vipMainActivityV2.M;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            vipMainActivityV2.M = ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$6$0$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    default:
                        int i11 = VipMainActivityV2.W;
                        ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$7$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2), 3);
                        break;
                }
            }
        });
        final int i6 = 4;
        LiveEventBus.get(EventBusConfigKt.EVENT_AIS_ACTIVATE_SUCCESS).observe(this, new jc7(this) { // from class: ahb
            public final /* synthetic */ VipMainActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i7 = i6;
                VipMainActivityV2 vipMainActivityV2 = this.b;
                switch (i7) {
                    case 0:
                        int i8 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 1:
                        int i9 = VipMainActivityV2.W;
                        ((a) vipMainActivityV2.D()).j(false);
                        break;
                    case 2:
                        int i10 = VipMainActivityV2.W;
                        p pVar = p.a;
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.MEMBER;
                        if (p.g(vipLimitTimeDiscountManager$DialogShowScene)) {
                            igb igbVar = igb.d;
                            if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                                try {
                                    ((a) vipMainActivityV2.D()).j(false);
                                    igbVar.b(vipLimitTimeDiscountManager$DialogShowScene);
                                    if (vipMainActivityV2.R()) {
                                        vipMainActivityV2.T(true);
                                        vipMainActivityV2.setResult(106);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                        }
                        if (vipMainActivityV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((a) vipMainActivityV2.D()).j(false);
                            if (vipMainActivityV2.R()) {
                                vipMainActivityV2.T(true);
                                vipMainActivityV2.setResult(106);
                            }
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        int i11 = VipMainActivityV2.W;
                        try {
                            yt9 yt9Var = vipMainActivityV2.M;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            vipMainActivityV2.M = ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$6$0$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    default:
                        int i12 = VipMainActivityV2.W;
                        ki1.C(androidx.lifecycle.b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$7$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2), 3);
                        break;
                }
            }
        });
        ki1.C(androidx.lifecycle.b.a(this), null, null, new VipMainActivityV2$observe$9(this, null), 3);
    }

    public final void L(VipSkuDetail vipSkuDetail, SubscriptionCouponInfo subscriptionCouponInfo) {
        this.R = vipSkuDetail;
        this.Q = subscriptionCouponInfo;
        U();
        ((ta) C()).z.setGravity(17);
        if (subscriptionCouponInfo != null) {
            ((ta) C()).A.setText(R.string.vip_subscription_resume);
            String strO = O(subscriptionCouponInfo);
            ((ta) C()).z.setText(strO);
            TextView textView = ((ta) C()).z;
            textView.getClass();
            textView.setVisibility(StringsKt.V(strO) ? 8 : 0);
            return;
        }
        ((ta) C()).A.setText(R.string.vip_list_title);
        if (vipSkuDetail != null) {
            Q(vipSkuDetail);
            return;
        }
        TextView textView2 = ((ta) C()).z;
        textView2.getClass();
        textView2.setVisibility(8);
    }

    public final void M() {
        l lVar = xxa.a;
        if (lVar.I() != 2 || lVar.H() <= 0) {
            ConstraintLayout constraintLayout = ((ta) C()).s;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            TextView textView = ((ta) C()).y.w;
            textView.getClass();
            textView.setVisibility(0);
            return;
        }
        ConstraintLayout constraintLayout2 = ((ta) C()).s;
        constraintLayout2.getClass();
        constraintLayout2.setVisibility(0);
        TextView textView2 = ((ta) C()).y.w;
        textView2.getClass();
        textView2.setVisibility(8);
        ((ta) C()).C.setText(String.valueOf(lVar.H()));
    }

    public final xw5 N() {
        return (xw5) this.S.getValue();
    }

    public final ReportBean P() {
        return (ReportBean) this.V.getValue();
    }

    public final void Q(VipSkuDetail vipSkuDetail) {
        String vipSubtitle = vipSkuDetail.getVipSubtitle();
        if (vipSubtitle == null || vipSubtitle.length() == 0) {
            TextView textView = ((ta) C()).z;
            textView.getClass();
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = ((ta) C()).z;
        textView2.getClass();
        textView2.setVisibility(0);
        String vipSubtitle2 = vipSkuDetail.getVipSubtitle();
        Lazy lazy = qy9.a;
        if (vipSubtitle2 == null) {
            vipSubtitle2 = "";
        }
        String vipSubtitle3 = vipSkuDetail.getVipSubtitle();
        if (vipSubtitle3 == null) {
            vipSubtitle3 = "";
        }
        if (StringsKt.M(vipSubtitle3, "-F_P-", false)) {
            String strM = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
            if (strM == null) {
                strM = jl5.h("$ ", vipSkuDetail.getPromotion_price());
            }
            vipSubtitle2 = d.u(vipSubtitle2, "-F_P-", strM, false);
        }
        String vipSubtitle4 = vipSkuDetail.getVipSubtitle();
        if (StringsKt.M(vipSubtitle4 != null ? vipSubtitle4 : "", "-S_P-", false)) {
            String strM2 = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
            if (strM2 == null) {
                strM2 = jl5.h("$ ", vipSkuDetail.getPrice());
            }
            vipSubtitle2 = d.u(vipSubtitle2, "-S_P-", strM2, false);
        }
        ((ta) C()).z.setText(vipSubtitle2);
    }

    public final boolean R() {
        return ((a) D()).n == 107 || ((a) D()).n == 108 || ((a) D()).n == 111 || ((a) D()).n == 113;
    }

    public final void S(HallBookBean hallBookBean, int i2, String str) {
        if (hallBookBean != null) {
            try {
                c cVar = lt8.a;
                String book_id = hallBookBean.getBook_id();
                String t_book_id = hallBookBean.getT_book_id();
                boolean z = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                c.j(cVar, "my_vip", book_id, null, null, i2, 0, t_book_id, null, str, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, 0, 0, null, 127116);
                com.newleaf.app.android.victor.common.a.f(this, hallBookBean.getBook_id(), hallBookBean.getBook_type(), null, null, "my_vip", false, i2, str, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536820060);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void T(boolean z) {
        if (this.P) {
            return;
        }
        this.P = true;
        String str = getIntent().getBooleanExtra("fromPlayerRechargePanel", false) ? "recharge_panel_vip_back" : "vip_back";
        String str2 = ((a) D()).k;
        String str3 = ((a) D()).l;
        Integer num = ((a) D()).m;
        String str4 = Intrinsics.b(((a) D()).q, "interact") ? "interact" : "normal";
        Observable<Object> observable = LiveEventBus.get("recharge_success");
        if (str2 == null) {
            str2 = "";
        }
        observable.post(new fo8(str2, str3 != null ? str3 : "", str, num != null ? num.intValue() : 0, z, str4));
    }

    public final void U() {
        ConstraintLayout constraintLayout = ((ta) C()).r;
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        ((ta) C()).r.setBackgroundColor(pq1.getColor(this, R.color.backgrounds_background_1));
        ConstraintLayout constraintLayout2 = ((ta) C()).r;
        constraintLayout2.getClass();
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        if (layoutParams == null) {
            j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = goa.e(104.0f);
        constraintLayout2.setLayoutParams(layoutParams);
        ResumeSubscriptionModuleView resumeSubscriptionModuleView = ((ta) C()).v;
        resumeSubscriptionModuleView.getClass();
        resumeSubscriptionModuleView.setVisibility(8);
        TextView textView = ((ta) C()).B;
        textView.getClass();
        textView.setVisibility(8);
        VipListViewV4 vipListViewV4 = ((ta) C()).x;
        vipListViewV4.getClass();
        vipListViewV4.setVisibility(8);
        ConstraintLayout constraintLayout3 = ((ta) C()).q;
        constraintLayout3.getClass();
        ViewGroup.LayoutParams layoutParams2 = constraintLayout3.getLayoutParams();
        if (layoutParams2 == null) {
            j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
        layoutParams3.j = -1;
        layoutParams3.f198i = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = goa.e(16.0f);
        constraintLayout3.setLayoutParams(layoutParams3);
        ((ta) C()).z.setGravity(8388611);
    }

    public final void V(SubscriptionCouponInfo subscriptionCouponInfo) {
        int i2 = xxa.a.p0() ? 8 : 9;
        String order_id = subscriptionCouponInfo.getOrder_id();
        if (order_id == null) {
            order_id = "";
        }
        if (this.E.add(i2 + ":" + order_id)) {
            t57.i("entrance_show", i2, subscriptionCouponInfo, P(), null, null, 112);
        }
    }

    public final void W(VipSkuDetail vipSkuDetail, String str, String str2) {
        String str3 = ((a) D()).k;
        String str4 = ((a) D()).l;
        Integer num = ((a) D()).m;
        if (str2 == null) {
            str2 = PopPosition.VIP_RETAIN.getValue();
        }
        t57.l(this, "main_scene", "my_vip", str3, str4, num, str2, str, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, getSupportFragmentManager(), new y4(this, 15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X(int i2) {
        VipMainInfoResp vipMainInfoResp = (VipMainInfoResp) ((a) D()).g.getValue();
        if (vipMainInfoResp != null) {
            try {
                ((a) D()).s = i2;
                InterestInfo benefits_list = vipMainInfoResp.getBenefits_list();
                InterestInfo upcoming_benefits_list = vipMainInfoResp.getUpcoming_benefits_list();
                if (i2 == 2) {
                    benefits_list = vipMainInfoResp.getAdBenefitsList();
                    upcoming_benefits_list = vipMainInfoResp.getAdUpcomingBenefitsList();
                }
                int i3 = 0;
                if (((a) D()).r) {
                    ObservableArrayList observableArrayList = ((a) D()).f2426h;
                    int size = observableArrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        T t = observableArrayList.get(i4);
                        i4++;
                        int i5 = i3 + 1;
                        if (i3 < 0) {
                            cd1.n();
                            throw null;
                        }
                        if (t instanceof HaveVipInterestGroupInfo) {
                            ((HaveVipInterestGroupInfo) t).setOwnedInterest(benefits_list);
                            ((HaveVipInterestGroupInfo) t).setNotOwnedInterest(upcoming_benefits_list);
                            q adapter = ((ta) C()).w.getAdapter();
                            if (adapter != null) {
                                adapter.notifyItemChanged(i3);
                            }
                        }
                        i3 = i5;
                    }
                    return;
                }
                ObservableArrayList observableArrayList2 = ((a) D()).f2426h;
                int size2 = observableArrayList2.size();
                int i6 = 0;
                while (i6 < size2) {
                    T t2 = observableArrayList2.get(i6);
                    i6++;
                    int i7 = i3 + 1;
                    if (i3 < 0) {
                        cd1.n();
                        throw null;
                    }
                    if (t2 instanceof InterestGroupInfo) {
                        ((InterestGroupInfo) t2).setOwnedInterest(benefits_list);
                        ((InterestGroupInfo) t2).setNotOwnedInterest(upcoming_benefits_list);
                        q adapter2 = ((ta) C()).w.getAdapter();
                        if (adapter2 != null) {
                            adapter2.notifyItemChanged(i3);
                        }
                    }
                    i3 = i7;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "my_vip");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        VipMainActivityV2 vipMainActivityV2;
        WebCustomDialog webCustomDialog;
        TextView textView;
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "my_vip", this.D, null, false, ((a) D()).n == 109 ? 1 : null, com.newleaf.app.android.victor.fcm.b.d, 24);
        com.newleaf.app.android.victor.fcm.b.d = null;
        lt8.a.s1("my_vip");
        un8 un8Var = com.newleaf.app.android.victor.paylib.webpay.a.f.e;
        if (un8Var == null || !un8Var.isShowing()) {
            if (this.K) {
                this.K = false;
            } else if (this.I) {
                this.I = false;
            } else {
                p pVar = p.a;
                if (p.f) {
                    p.f = false;
                } else {
                    igb igbVar = igb.d;
                    VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.MEMBER;
                    if (!igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                        try {
                            WeakReference weakReference = igbVar.c;
                            if (weakReference == null || (webCustomDialog = (WebCustomDialog) weakReference.get()) == null || !webCustomDialog.a()) {
                                yt9 yt9Var = com.newleaf.app.android.victor.lottery.a.j;
                                if ((yt9Var == null || !yt9Var.isActive()) && com.newleaf.app.android.victor.lottery.a.k == null) {
                                    vipMainActivityV2 = this;
                                    p.u(vipMainActivityV2, new VipLimitTimeDiscountManager$DialogShowScene[]{vipLimitTimeDiscountManager$DialogShowScene}, P(), null, com.newleaf.app.android.victor.deeplink.b.I.H, new bhb(this, 4), new bhb(this, 5), 16);
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            vipMainActivityV2 = this;
        } else {
            vipMainActivityV2 = this;
        }
        rh4 rh4Var = vipMainActivityV2.L;
        if (rh4Var != null && (textView = rh4Var.b) != null) {
            textView.setText(String.valueOf(xxa.a.H()));
        }
        vipMainActivityV2.M();
        if (vipMainActivityV2.N) {
            q adapter = ((ta) vipMainActivityV2.C()).w.getAdapter();
            if ((adapter != null ? adapter.getItemCount() : 0) > 0) {
                ((ta) vipMainActivityV2.C()).w.scrollToPosition(0);
                ((ta) vipMainActivityV2.C()).y.t.setBackgroundColor(Color.argb(0, 0, 0, 0));
            }
        }
        if (vipMainActivityV2.O) {
            vipMainActivityV2.O = false;
            ((a) vipMainActivityV2.D()).j(false);
        }
        vipMainActivityV2.N = true;
    }
}
