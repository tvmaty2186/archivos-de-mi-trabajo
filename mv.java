package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.applovin.impl.sdk.m;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.mbridge.msdk.config.component.pipeline.a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.appchannel.AppDescImageDetailView;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.xbanner.XBanner;
import io.adjoe.johttp.Call;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mv implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mv(int i2, VictorApplication victorApplication, g98 g98Var, aa4 aa4Var) {
        this.a = 5;
        this.b = i2;
        this.c = victorApplication;
        this.d = g98Var;
        this.e = aa4Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        ep epVar = null;
        int i2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                AppDescImageDetailView appDescImageDetailView = (AppDescImageDetailView) this.c;
                x5b x5bVar = (x5b) this.d;
                List list = (List) this.e;
                int i4 = this.b;
                int i5 = AppDescImageDetailView.f;
                XBanner xBanner = x5bVar.q;
                ImageView imageView = x5bVar.r;
                xBanner.getClass();
                int i6 = ((z69.i() - ((xBanner.getHeight() * 150) / 360)) - z69.a(24.0f)) / 2;
                xBanner.setClipChildrenLeftRightMargin(i6, i6);
                XBanner xBanner2 = x5bVar.q;
                xBanner2.setAutoPlayAble(false);
                xBanner2.setIsClipChildrenMode(true);
                xBanner2.loadImage(new cp(24));
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ov((String) it.next()));
                }
                xBanner2.setBannerData(R.layout.item_app_detail_image_layout, arrayList);
                xBanner2.setCustomPageTransformer(new t62());
                xBanner2.setBannerCurrentItem(i4);
                imageView.getClass();
                goa.p(((z69.i() - ((xBanner2.getHeight() * 150) / 360)) - z69.a(24.0f)) / 2, imageView);
                goa.n(new db(appDescImageDetailView, 26), imageView);
                return;
            case 1:
                Call.a((Call) this.c, (Function1) this.d, this.b, (Function1) this.e);
                return;
            case 2:
                DiscoverFilterRankingFragment discoverFilterRankingFragment = (DiscoverFilterRankingFragment) this.c;
                kz3 kz3Var = (kz3) this.d;
                q qVar = (q) this.e;
                int i7 = this.b;
                if (discoverFilterRankingFragment.isAdded()) {
                    View view = discoverFilterRankingFragment.getView();
                    View view2 = kz3Var.d;
                    XSlidingTabLayout2 xSlidingTabLayout2 = kz3Var.v;
                    ViewPager2 viewPager2 = kz3Var.x;
                    if (view == view2 && qVar == viewPager2.getAdapter() && i7 == viewPager2.getCurrentItem()) {
                        View childAt = xSlidingTabLayout2.getChildAt(0);
                        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                        if (viewGroup == null) {
                            return;
                        }
                        int childCount = viewGroup.getChildCount();
                        int i8 = 0;
                        while (i8 < childCount) {
                            View childAt2 = viewGroup.getChildAt(i8);
                            ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.setMarginStart(0);
                                marginLayoutParams.setMarginEnd(i8 == viewGroup.getChildCount() - 1 ? 0 : goa.e(8.0f));
                                childAt2.setLayoutParams(marginLayoutParams);
                            }
                            childAt2.setBackground(pq1.getDrawable(discoverFilterRankingFragment.requireContext(), i8 == i7 ? R.drawable.bg_rs_fills_default_fill_3_stroke_line_default_line_3_corner49 : R.drawable.bg_rs_line_default_line_3_stroke_corner49));
                            TextView textView = (TextView) childAt2.findViewById(R.id.tv_tab_title);
                            if (textView != null) {
                                textView.setIncludeFontPadding(false);
                                if (i8 == i7) {
                                    w34.O(textView);
                                } else {
                                    w34.P(textView, null);
                                }
                            }
                            i8++;
                        }
                        viewGroup.requestLayout();
                        gf7.a(xSlidingTabLayout2, new tp2(xSlidingTabLayout2, discoverFilterRankingFragment, kz3Var, qVar, i7, viewGroup));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i9 = this.b;
                d dVar = (d) this.c;
                List list2 = (List) this.e;
                List list3 = (List) this.d;
                int i10 = dVar.v;
                ObservableArrayList observableArrayList = dVar.n;
                if (i9 == i10 && observableArrayList.size() == list2.size()) {
                    observableArrayList.addAll(list3);
                    return;
                }
                return;
            case 4:
                int i11 = this.b;
                e eVar = (e) this.c;
                List list4 = (List) this.e;
                List list5 = (List) this.d;
                int i12 = eVar.P;
                ObservableArrayList observableArrayList2 = eVar.t;
                if (i11 == i12 && observableArrayList2.size() == list4.size()) {
                    observableArrayList2.addAll(list5);
                    return;
                }
                return;
            case 5:
                int i13 = this.b;
                VictorApplication victorApplication = (VictorApplication) this.c;
                g98 g98Var = (g98) this.d;
                aa4 aa4Var = (aa4) this.e;
                ep epVar2 = xj6.n;
                if (epVar2 != null) {
                    epVar2.a();
                }
                xj6.n = null;
                if (i13 != xj6.m) {
                    return;
                }
                try {
                    Context applicationContext = victorApplication.getApplicationContext();
                    applicationContext.getClass();
                    ep epVar3 = new ep(applicationContext, g98Var, aa4Var, kr.b(), new h98(i13, i3));
                    try {
                        epVar3.c();
                        if (i13 == xj6.m) {
                            xj6.n = epVar3;
                        } else {
                            epVar3.a();
                        }
                        return;
                    } catch (Exception unused) {
                        epVar = epVar3;
                        if (epVar != null) {
                            epVar.a();
                        }
                        try {
                            px8 px8Var = Result.Companion;
                            Result.m806constructorimpl(Unit.a);
                            return;
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            js1.u(th);
                            return;
                        }
                    }
                } catch (Exception unused2) {
                }
                break;
            case 6:
                lwa lwaVar = (lwa) this.c;
                y90 y90Var = (y90) this.d;
                int i14 = this.b;
                Runnable runnable = (Runnable) this.e;
                m29 m29Var = lwaVar.f;
                try {
                    try {
                        m29 m29Var2 = lwaVar.c;
                        Objects.requireNonNull(m29Var2);
                        m29Var.n(new jwa(m29Var2, i2));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) lwaVar.a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            m29Var.n(new z32(lwaVar, y90Var, i14, 4));
                        } else {
                            lwaVar.a(y90Var, i14);
                        }
                    } finally {
                        runnable.run();
                    }
                    break;
                } catch (SynchronizationException unused3) {
                    lwaVar.d.s(y90Var, i14 + 1, false);
                }
                return;
            case 7:
                ((a) this.c).a((Map) this.d, (com.mbridge.msdk.config.dynamic.binddata.wrapper.a) this.e, this.b);
                return;
            default:
                ((m) this.c).a((String) this.d, this.b, (String) this.e);
                return;
        }
    }

    public /* synthetic */ mv(int i2, com.newleaf.app.android.victor.base.mvvm.a aVar, List list, List list2, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = aVar;
        this.e = list;
        this.d = list2;
    }

    public /* synthetic */ mv(Object obj, Object obj2, int i2, Object obj3, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = obj2;
        this.b = i2;
        this.e = obj3;
    }

    public /* synthetic */ mv(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i2;
    }
}
