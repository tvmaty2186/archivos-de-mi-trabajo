package com.newleaf.app.android.victor.profile.about;

import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.LogoShowConfig;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.c;
import defpackage.a0;
import defpackage.b0;
import defpackage.c0;
import defpackage.d0;
import defpackage.dd1;
import defpackage.f0;
import defpackage.f6;
import defpackage.g0;
import defpackage.goa;
import defpackage.gx;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.r88;
import defpackage.rea;
import defpackage.s88;
import defpackage.u88;
import defpackage.x94;
import defpackage.z69;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/about/AboutUsActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lf6;", "Lg0;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AboutUsActivity extends BaseVMActivity<f6, g0> {
    public static final /* synthetic */ int I = 0;
    public int E;
    public long F;
    public final Lazy G;
    public final u88 H;

    public AboutUsActivity() {
        super(0);
        this.G = kotlin.a.b(new a0(this, 1));
        this.H = new u88(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_about_us;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        if (!ji1.w(this)) {
            rea.i(this, ji1.o(R.string.common_load_fail_network_error));
            return;
        }
        g0 g0Var = (g0) D();
        g0Var.b.setValue(1);
        g0Var.h("api/video/sys/aboutUs", new b0(g0Var, 1), new AboutUsViewModel$getOptions$2(g0Var, null));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ((f6) C()).s.r.setVisibility(4);
        ((f6) C()).s.w.setText(getString(R.string.about_us));
        goa.n(new a0(this, 0), ((f6) C()).s.q);
        TextView textView = ((f6) C()).t;
        textView.getClass();
        textView.setText(getString(R.string.version_s, gx.f()));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.newleaf.app.android.victor.profile.about.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = AboutUsActivity.I;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AboutUsActivity aboutUsActivity = this.a;
                int i3 = aboutUsActivity.E;
                if (i3 == 0 || jElapsedRealtime - aboutUsActivity.F < 500) {
                    aboutUsActivity.E = i3 + 1;
                    aboutUsActivity.F = jElapsedRealtime;
                } else {
                    aboutUsActivity.E = 1;
                    aboutUsActivity.F = jElapsedRealtime;
                }
                if (aboutUsActivity.E >= 5) {
                    Lazy lazy = c.a;
                    c.c(null, null, null, new AboutUsActivity$bindVersionActions$1$1(aboutUsActivity, null));
                    aboutUsActivity.E = 0;
                }
            }
        });
        LogoShowConfig logoShow = k.k.r().getLogoShow();
        String url = logoShow != null ? logoShow.getUrl() : null;
        if (logoShow == null || !logoShow.getEnable_about() || url == null || StringsKt.V(url)) {
            ImageView imageView = ((f6) C()).q;
            imageView.getClass();
            imageView.setVisibility(8);
        } else {
            ImageView imageView2 = ((f6) C()).q;
            imageView2.getClass();
            imageView2.setVisibility(0);
            Set set = x94.a;
            ImageView imageView3 = ((f6) C()).q;
            imageView3.getClass();
            x94.g(url, imageView3, null, null, null, new Pair(Integer.valueOf(z69.a(82.0f)), Integer.valueOf(z69.a(36.0f))), false, false, false, null, 8156);
        }
        ((f6) C()).r.setLayoutManager(new LinearLayoutManager(this));
        ((f6) C()).r.setAdapter(this.H);
        ((f6) C()).r.addItemDecoration(new r88());
        L();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return g0.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((g0) D()).b.observe(this, new f0(0, new b0(this, 0)));
    }

    public final void K(String str) {
        if (str != null) {
            d0 d0Var = new d0(str, 0);
            WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
            d0Var.invoke(webPageConfig);
            Intent intent = new Intent(this, (Class<?>) WebActivity.class);
            intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
            startActivity(intent);
        }
    }

    public final void L() {
        ObservableArrayList observableArrayList = ((g0) D()).g;
        ArrayList arrayList = new ArrayList();
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            if (t instanceof AboutUsOption) {
                arrayList.add(t);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            AboutUsOption aboutUsOption = (AboutUsOption) obj;
            String title = aboutUsOption.getTitle();
            if (title == null) {
                title = "";
            }
            arrayList2.add(new s88(title, aboutUsOption.getSubtitle(), null, null, false, 0, new c0(0, this, aboutUsOption), 252));
        }
        u88 u88Var = this.H;
        u88Var.getClass();
        ArrayList arrayList3 = (ArrayList) u88Var.j;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        u88Var.notifyDataSetChanged();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((g0) D()).g("main_scene", "about_us");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "about_us", this.D, null, false, null, null, 120);
        lt8.a.s1("about_us");
    }
}
