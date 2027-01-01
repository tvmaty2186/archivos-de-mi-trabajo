package com.newleaf.app.android.victor.interackPlayer.dialog;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.BookDetailRelatedBooks;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.dd1;
import defpackage.goa;
import defpackage.jg8;
import defpackage.jp5;
import defpackage.jr0;
import defpackage.jv7;
import defpackage.kv7;
import defpackage.q05;
import defpackage.qh;
import defpackage.r05;
import defpackage.rv;
import defpackage.s05;
import defpackage.t05;
import defpackage.u05;
import defpackage.u8b;
import defpackage.uo4;
import defpackage.v05;
import defpackage.w05;
import defpackage.yu7;
import defpackage.z69;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/dialog/InteractCatalogDialog;", "Lcom/newleaf/app/android/victor/interackPlayer/dialog/InteractBaseCatalogDialog;", "Lyu7;", "<init>", "()V", "s05", "w05", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractCatalogDialog extends InteractBaseCatalogDialog<yu7> {
    public static final /* synthetic */ int x = 0;
    public int t;
    public kv7 u;
    public Function1 v;
    public jv7 w;

    public InteractCatalogDialog() {
        this.f = true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.u = null;
        this.v = null;
        InteractCatalogFragment interactCatalogFragmentY = y();
        if (interactCatalogFragmentY != null) {
            interactCatalogFragmentY.f = null;
        }
        this.w = null;
    }

    @Override // com.newleaf.app.android.victor.interackPlayer.dialog.InteractBaseCatalogDialog, com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        super.q();
        z();
        rv.Y(this, new r05(this, 0));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.player_catalog_layout2;
    }

    public final InteractCatalogFragment y() {
        ViewPager2 viewPager2;
        yu7 yu7Var = (yu7) this.c;
        q adapter = (yu7Var == null || (viewPager2 = yu7Var.y) == null) ? null : viewPager2.getAdapter();
        s05 s05Var = adapter instanceof s05 ? (s05) adapter : null;
        Fragment fragmentH = s05Var != null ? s05Var.h(0) : null;
        if (fragmentH instanceof InteractCatalogFragment) {
            return (InteractCatalogFragment) fragmentH;
        }
        return null;
    }

    public final void z() {
        Window window;
        List<BookDetailSeriesItem> list;
        String sort_name;
        Window window2;
        yu7 yu7Var = (yu7) this.c;
        if (yu7Var != null) {
            jp5 jp5Var = yu7Var.q;
            View view = yu7Var.d;
            ConstraintLayout constraintLayout = yu7Var.r;
            FragmentActivity activity = getActivity();
            int i2 = 1;
            int i3 = 0;
            if (activity != null && u8b.n(activity) && this.f) {
                Dialog dialog = getDialog();
                if (dialog != null && (window2 = dialog.getWindow()) != null) {
                    window2.setDimAmount(0.0f);
                }
                FrameLayout frameLayout = yu7Var.v;
                frameLayout.getClass();
                jr0.L(new q05(this, i3), frameLayout);
                constraintLayout.getClass();
                jr0.L(new uo4(3), constraintLayout);
                v(false);
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && u8b.q(activity2)) {
                    constraintLayout.setPaddingRelative(0, 0, z69.b, 0);
                }
            } else {
                Dialog dialog2 = getDialog();
                if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                    window.setDimAmount(0.5f);
                }
                view.getClass();
                u8b.a(view, -1, Integer.valueOf((int) (z69.f() * 0.65f)));
                m(false);
            }
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new qh(this, 9));
            } else {
                u();
            }
            goa.n(new q05(this, i2), yu7Var.s);
            BookDetailSeries bookDetailSeries = this.p;
            String string = (bookDetailSeries == null || (sort_name = bookDetailSeries.getSort_name()) == null) ? null : StringsKt.x0(sort_name).toString();
            if (string == null) {
                string = "";
            }
            jp5Var.y(this.j);
            jp5Var.w(this.k);
            jp5Var.x(string);
            TextView textView = jp5Var.s;
            textView.getClass();
            textView.setVisibility(string.length() > 0 ? 0 : 8);
            jp5Var.h();
            goa.n(new q05(this, 2), jp5Var.d);
            ArrayList arrayList = new ArrayList();
            String string2 = getString(R.string.episode_detail);
            string2.getClass();
            arrayList.add(new t05(string2));
            if (this.m) {
                String string3 = StringsKt.x0(this.o).toString();
                if (string3.length() == 0) {
                    string3 = getString(R.string.series_book_title);
                    string3.getClass();
                }
                arrayList.add(new v05(string3));
            }
            List list2 = this.q;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                BookDetailRelatedBooks bookDetailRelatedBooks = (BookDetailRelatedBooks) obj;
                String name = bookDetailRelatedBooks.getName();
                if (name != null && !StringsKt.V(name) && (list = bookDetailRelatedBooks.getList()) != null && !list.isEmpty()) {
                    arrayList2.add(obj);
                }
            }
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                BookDetailRelatedBooks bookDetailRelatedBooks2 = (BookDetailRelatedBooks) obj2;
                String name2 = bookDetailRelatedBooks2.getName();
                if (name2 == null) {
                    name2 = "";
                }
                arrayList.add(new u05(name2, bookDetailRelatedBooks2));
            }
            ArrayList arrayList3 = new ArrayList(dd1.o(arrayList, 10));
            int size2 = arrayList.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj3 = arrayList.get(i5);
                i5++;
                arrayList3.add(((w05) obj3).a);
            }
            int size3 = arrayList3.size();
            int iD = size3 <= 0 ? 0 : jg8.d(this.t, 0, size3 - 1);
            this.t = iD;
            kv7 kv7Var = this.u;
            if (kv7Var != null) {
                kv7Var.invoke(Integer.valueOf(iD));
            }
            boolean z = arrayList3.size() > 1;
            XSlidingTabLayout2 xSlidingTabLayout2 = yu7Var.w;
            ViewPager2 viewPager2 = yu7Var.y;
            xSlidingTabLayout2.getClass();
            xSlidingTabLayout2.setVisibility(z ? 0 : 8);
            View view2 = yu7Var.x;
            view2.getClass();
            view2.setVisibility(z ? 0 : 8);
            xSlidingTabLayout2.setSnapOnTabClick(true);
            xSlidingTabLayout2.setOnPageSelectedAction(new r05(this, i2));
            xSlidingTabLayout2.g(viewPager2, null, new s05(this, this, arrayList));
            xSlidingTabLayout2.f(iD, arrayList3);
            viewPager2.setOffscreenPageLimit(arrayList3.size());
            viewPager2.d(iD, false);
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
