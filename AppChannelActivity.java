package com.newleaf.app.android.victor.appchannel;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.appchannel.b;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tiktok.util.UrlConst;
import defpackage.bh7;
import defpackage.fb;
import defpackage.ft;
import defpackage.goa;
import defpackage.ht;
import defpackage.ji1;
import defpackage.jt;
import defpackage.kt;
import defpackage.lt8;
import defpackage.m6;
import defpackage.r34;
import defpackage.rl9;
import defpackage.rv;
import defpackage.sb4;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zc;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import razerdp.basepopup.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/AppChannelActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lm6;", "Lcom/newleaf/app/android/victor/appchannel/b;", "<init>", "()V", "hw6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppChannelActivity extends BaseVMActivity<m6, b> {
    public static final /* synthetic */ int L = 0;
    public String E;
    public String F;
    public String G;
    public int H;
    public String I;
    public int J;
    public boolean K;

    public AppChannelActivity() {
        super(0);
        this.E = "";
        this.F = "";
        this.G = "";
        this.I = "";
        this.K = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_app_channel_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        String stringExtra = getIntent().getStringExtra("appId");
        if (stringExtra != null) {
            this.E = stringExtra;
        }
        String stringExtra2 = getIntent().getStringExtra("fromPage");
        if (stringExtra2 != null) {
            this.F = stringExtra2;
        }
        this.H = getIntent().getIntExtra(RequestParameters.POSITION, 0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ((m6) C()).H.setAlpha(0.0f);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: gt
            public final /* synthetic */ AppChannelActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                AppChannelActivity appChannelActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = AppChannelActivity.L;
                        appChannelActivity.finish();
                        break;
                    case 1:
                        int i5 = AppChannelActivity.L;
                        AppInfoBean appInfoBean = (AppInfoBean) ((b) appChannelActivity.D()).j.getValue();
                        if (appInfoBean != null && !appInfoBean.getTask_list().isEmpty()) {
                            int[] iArr = {0, 0};
                            ((m6) appChannelActivity.C()).x.getLocationInWindow(iArr);
                            float fA = (iArr[0] - z69.a(10.0f)) / ((m6) appChannelActivity.C()).s.getWidth();
                            String task_desc = appInfoBean.getTask_list().get(0).getTask_desc();
                            task_desc.getClass();
                            fx fxVar = new fx(appChannelActivity, 0);
                            fxVar.i(R.layout.popup_app_task_bonus_requstion_layout);
                            a aVar = fxVar.c;
                            aVar.z = null;
                            aVar.q = true;
                            aVar.z = new ColorDrawable(Color.parseColor("#00000000"));
                            aVar.q = true;
                            aVar.w = 81;
                            ((TextView) fxVar.c(R.id.tv_content)).setText(task_desc);
                            ConstraintLayout constraintLayout = (ConstraintLayout) fxVar.c(R.id.cl_root);
                            d dVar = new d();
                            dVar.f(constraintLayout);
                            dVar.k(R.id.iv_arrow).e.x = fA;
                            dVar.b(constraintLayout);
                            fxVar.j(((m6) appChannelActivity.C()).B);
                        }
                        break;
                    case 2:
                        int i6 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    case 3:
                        int i7 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    default:
                        int i8 = AppChannelActivity.L;
                        ((b) appChannelActivity.D()).j(appChannelActivity.E);
                        break;
                }
                return Unit.a;
            }
        }, ((m6) C()).v);
        ((m6) C()).z.setEmptyErrorMsg(getString(R.string.app_rewards_empty_tips));
        final int i3 = 4;
        ((m6) C()).z.setOnClickRefresh(new Function0(this) { // from class: gt
            public final /* synthetic */ AppChannelActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                AppChannelActivity appChannelActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = AppChannelActivity.L;
                        appChannelActivity.finish();
                        break;
                    case 1:
                        int i6 = AppChannelActivity.L;
                        AppInfoBean appInfoBean = (AppInfoBean) ((b) appChannelActivity.D()).j.getValue();
                        if (appInfoBean != null && !appInfoBean.getTask_list().isEmpty()) {
                            int[] iArr = {0, 0};
                            ((m6) appChannelActivity.C()).x.getLocationInWindow(iArr);
                            float fA = (iArr[0] - z69.a(10.0f)) / ((m6) appChannelActivity.C()).s.getWidth();
                            String task_desc = appInfoBean.getTask_list().get(0).getTask_desc();
                            task_desc.getClass();
                            fx fxVar = new fx(appChannelActivity, 0);
                            fxVar.i(R.layout.popup_app_task_bonus_requstion_layout);
                            a aVar = fxVar.c;
                            aVar.z = null;
                            aVar.q = true;
                            aVar.z = new ColorDrawable(Color.parseColor("#00000000"));
                            aVar.q = true;
                            aVar.w = 81;
                            ((TextView) fxVar.c(R.id.tv_content)).setText(task_desc);
                            ConstraintLayout constraintLayout = (ConstraintLayout) fxVar.c(R.id.cl_root);
                            d dVar = new d();
                            dVar.f(constraintLayout);
                            dVar.k(R.id.iv_arrow).e.x = fA;
                            dVar.b(constraintLayout);
                            fxVar.j(((m6) appChannelActivity.C()).B);
                        }
                        break;
                    case 2:
                        int i7 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    case 3:
                        int i8 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    default:
                        int i9 = AppChannelActivity.L;
                        ((b) appChannelActivity.D()).j(appChannelActivity.E);
                        break;
                }
                return Unit.a;
            }
        });
        ((m6) C()).F.setScrollViewListener(new zc(this, 13));
        final int i4 = 1;
        goa.n(new Function0(this) { // from class: gt
            public final /* synthetic */ AppChannelActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                AppChannelActivity appChannelActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = AppChannelActivity.L;
                        appChannelActivity.finish();
                        break;
                    case 1:
                        int i7 = AppChannelActivity.L;
                        AppInfoBean appInfoBean = (AppInfoBean) ((b) appChannelActivity.D()).j.getValue();
                        if (appInfoBean != null && !appInfoBean.getTask_list().isEmpty()) {
                            int[] iArr = {0, 0};
                            ((m6) appChannelActivity.C()).x.getLocationInWindow(iArr);
                            float fA = (iArr[0] - z69.a(10.0f)) / ((m6) appChannelActivity.C()).s.getWidth();
                            String task_desc = appInfoBean.getTask_list().get(0).getTask_desc();
                            task_desc.getClass();
                            fx fxVar = new fx(appChannelActivity, 0);
                            fxVar.i(R.layout.popup_app_task_bonus_requstion_layout);
                            a aVar = fxVar.c;
                            aVar.z = null;
                            aVar.q = true;
                            aVar.z = new ColorDrawable(Color.parseColor("#00000000"));
                            aVar.q = true;
                            aVar.w = 81;
                            ((TextView) fxVar.c(R.id.tv_content)).setText(task_desc);
                            ConstraintLayout constraintLayout = (ConstraintLayout) fxVar.c(R.id.cl_root);
                            d dVar = new d();
                            dVar.f(constraintLayout);
                            dVar.k(R.id.iv_arrow).e.x = fA;
                            dVar.b(constraintLayout);
                            fxVar.j(((m6) appChannelActivity.C()).B);
                        }
                        break;
                    case 2:
                        int i8 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    case 3:
                        int i9 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    default:
                        int i10 = AppChannelActivity.L;
                        ((b) appChannelActivity.D()).j(appChannelActivity.E);
                        break;
                }
                return Unit.a;
            }
        }, ((m6) C()).x);
        final int i5 = 2;
        goa.n(new Function0(this) { // from class: gt
            public final /* synthetic */ AppChannelActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                AppChannelActivity appChannelActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = AppChannelActivity.L;
                        appChannelActivity.finish();
                        break;
                    case 1:
                        int i8 = AppChannelActivity.L;
                        AppInfoBean appInfoBean = (AppInfoBean) ((b) appChannelActivity.D()).j.getValue();
                        if (appInfoBean != null && !appInfoBean.getTask_list().isEmpty()) {
                            int[] iArr = {0, 0};
                            ((m6) appChannelActivity.C()).x.getLocationInWindow(iArr);
                            float fA = (iArr[0] - z69.a(10.0f)) / ((m6) appChannelActivity.C()).s.getWidth();
                            String task_desc = appInfoBean.getTask_list().get(0).getTask_desc();
                            task_desc.getClass();
                            fx fxVar = new fx(appChannelActivity, 0);
                            fxVar.i(R.layout.popup_app_task_bonus_requstion_layout);
                            a aVar = fxVar.c;
                            aVar.z = null;
                            aVar.q = true;
                            aVar.z = new ColorDrawable(Color.parseColor("#00000000"));
                            aVar.q = true;
                            aVar.w = 81;
                            ((TextView) fxVar.c(R.id.tv_content)).setText(task_desc);
                            ConstraintLayout constraintLayout = (ConstraintLayout) fxVar.c(R.id.cl_root);
                            d dVar = new d();
                            dVar.f(constraintLayout);
                            dVar.k(R.id.iv_arrow).e.x = fA;
                            dVar.b(constraintLayout);
                            fxVar.j(((m6) appChannelActivity.C()).B);
                        }
                        break;
                    case 2:
                        int i9 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    case 3:
                        int i10 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    default:
                        int i11 = AppChannelActivity.L;
                        ((b) appChannelActivity.D()).j(appChannelActivity.E);
                        break;
                }
                return Unit.a;
            }
        }, ((m6) C()).U);
        final int i6 = 3;
        goa.n(new Function0(this) { // from class: gt
            public final /* synthetic */ AppChannelActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                AppChannelActivity appChannelActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = AppChannelActivity.L;
                        appChannelActivity.finish();
                        break;
                    case 1:
                        int i9 = AppChannelActivity.L;
                        AppInfoBean appInfoBean = (AppInfoBean) ((b) appChannelActivity.D()).j.getValue();
                        if (appInfoBean != null && !appInfoBean.getTask_list().isEmpty()) {
                            int[] iArr = {0, 0};
                            ((m6) appChannelActivity.C()).x.getLocationInWindow(iArr);
                            float fA = (iArr[0] - z69.a(10.0f)) / ((m6) appChannelActivity.C()).s.getWidth();
                            String task_desc = appInfoBean.getTask_list().get(0).getTask_desc();
                            task_desc.getClass();
                            fx fxVar = new fx(appChannelActivity, 0);
                            fxVar.i(R.layout.popup_app_task_bonus_requstion_layout);
                            a aVar = fxVar.c;
                            aVar.z = null;
                            aVar.q = true;
                            aVar.z = new ColorDrawable(Color.parseColor("#00000000"));
                            aVar.q = true;
                            aVar.w = 81;
                            ((TextView) fxVar.c(R.id.tv_content)).setText(task_desc);
                            ConstraintLayout constraintLayout = (ConstraintLayout) fxVar.c(R.id.cl_root);
                            d dVar = new d();
                            dVar.f(constraintLayout);
                            dVar.k(R.id.iv_arrow).e.x = fA;
                            dVar.b(constraintLayout);
                            fxVar.j(((m6) appChannelActivity.C()).B);
                        }
                        break;
                    case 2:
                        int i10 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    case 3:
                        int i11 = AppChannelActivity.L;
                        appChannelActivity.L();
                        break;
                    default:
                        int i12 = AppChannelActivity.L;
                        ((b) appChannelActivity.D()).j(appChannelActivity.E);
                        break;
                }
                return Unit.a;
            }
        }, ((m6) C()).d0);
        m6 m6Var = (m6) C();
        RecyclerView recyclerView = m6Var.E;
        RecyclerView recyclerView2 = m6Var.D;
        recyclerView2.addItemDecoration(new rl9(0, z69.a(5.0f), 0, true));
        recyclerView2.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((b) D()).f1915h);
        observableListMultiTypeAdapter.register(AppInfoBean.TaskDetailBean.RewardBean.class, (ItemViewDelegate) new a(this));
        recyclerView2.setAdapter(observableListMultiTypeAdapter);
        RecyclerView recyclerView3 = m6Var.C;
        recyclerView3.addItemDecoration(ji1.x() ? new rl9(z69.a(7.0f), 0, 0, true) : new rl9(0, z69.a(7.0f), 0, true));
        recyclerView3.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter(((b) D()).f1916i);
        observableListMultiTypeAdapter2.register(String.class, (ItemViewDelegate) new ht(this));
        recyclerView3.setAdapter(observableListMultiTypeAdapter2);
        bh7.O(recyclerView3);
        new sb4(8388611).attachToRecyclerView(recyclerView3);
        recyclerView.addItemDecoration(ji1.x() ? new rl9(z69.a(15.0f), 0, 0, true) : new rl9(0, z69.a(15.0f), 0, true));
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter3 = new ObservableListMultiTypeAdapter(((b) D()).g);
        observableListMultiTypeAdapter3.register(AppInfoBean.class, (ItemViewDelegate) new jt(this, m6Var));
        recyclerView.setAdapter(observableListMultiTypeAdapter3);
        bh7.O(recyclerView);
        new sb4(8388611).attachToRecyclerView(recyclerView);
        r34.g(getOnBackPressedDispatcher(), this, new ft(this, i5));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((b) D()).g.addOnListChangedCallback(new kt(this, 0));
        ((b) D()).j.observe(this, new fb(2, new ft(this, 0)));
        ((b) D()).b.observe(this, new fb(2, new ft(this, 1)));
    }

    public final void K() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(this.I);
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setFlags(268435456);
            startActivity(launchIntentForPackage);
        } else {
            rv.B("打开应用失败: packageName = " + this.I);
        }
        c cVar = lt8.a;
        String str = this.F;
        String str2 = this.G;
        c.L(this.H + 1, 840, cVar, "readnow_click", str, null, str2, str2, null);
    }

    public final void L() {
        List<AppInfoBean.TaskDetailBean> task_list;
        if (StringsKt.M(this.I, "http://", false) || StringsKt.M(this.I, UrlConst.HTTPS, false)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(this.I));
                startActivity(intent);
            } catch (Exception e) {
                yz0.p("===================exception--> ", e);
            }
            c cVar = lt8.a;
            String str = this.F;
            String str2 = this.G;
            c.L(this.H + 1, 840, cVar, "readnow_click", str, null, str2, str2, null);
            return;
        }
        AppInfoBean appInfoBean = (AppInfoBean) ((b) D()).j.getValue();
        int button_status = (appInfoBean == null || appInfoBean.getTask_list().isEmpty()) ? 0 : appInfoBean.getTask_list().get(0).getButton_status();
        if (!ji1.c(this.I) && button_status != 1) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setData(Uri.parse("market://details?id=" + this.I));
                intent2.setPackage("com.android.vending");
                if (intent2.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent2);
                }
                b bVar = (b) D();
                String str3 = this.E;
                str3.getClass();
                bVar.h("api/video/trafficGuidance/begin", null, new AppChannelViewModel$startTrafficGuidance$1(str3, null));
                c cVar2 = lt8.a;
                String str4 = this.F;
                String str5 = this.G;
                c.L(this.H + 1, 840, cVar2, "download_click", str4, null, str5, str5, null);
                return;
            } catch (Exception e2) {
                yz0.p("exception = ", e2);
                return;
            }
        }
        AppInfoBean appInfoBean2 = (AppInfoBean) ((b) D()).j.getValue();
        if (appInfoBean2 == null || (task_list = appInfoBean2.getTask_list()) == null || task_list.isEmpty()) {
            return;
        }
        int button_status2 = task_list.get(0).getButton_status();
        if (button_status2 == 0) {
            b bVar2 = (b) D();
            String str6 = this.E;
            str6.getClass();
            bVar2.h("api/video/trafficGuidance/begin", null, new AppChannelViewModel$startTrafficGuidance$1(str6, null));
            K();
            return;
        }
        if (button_status2 == 1) {
            androidx.lifecycle.b.a(this).b(new AppChannelActivity$taskClickAction$3$1(task_list, this, null));
        } else if (button_status2 == 2 && this.J == task_list.get(0).getReward_list().size()) {
            K();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        ((b) D()).j(this.E);
        lt8.a.a0("main_scene", "app_download", 0, this.K ? this.F : "", "", null, null);
        this.K = false;
    }
}
