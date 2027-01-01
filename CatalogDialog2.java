package com.newleaf.app.android.victor.player.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.player.bean.BookDetailRelatedBooks;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.CatalogPropItem;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.a11;
import defpackage.b11;
import defpackage.bbb;
import defpackage.c11;
import defpackage.cd1;
import defpackage.cw1;
import defpackage.dd1;
import defpackage.ebb;
import defpackage.goa;
import defpackage.i14;
import defpackage.jg8;
import defpackage.jp5;
import defpackage.jr0;
import defpackage.pq1;
import defpackage.qh;
import defpackage.rv;
import defpackage.ti1;
import defpackage.u8b;
import defpackage.w01;
import defpackage.wq8;
import defpackage.x01;
import defpackage.xc0;
import defpackage.xxa;
import defpackage.y01;
import defpackage.yu7;
import defpackage.z01;
import defpackage.z69;
import defpackage.zab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/CatalogDialog2;", "Lcom/newleaf/app/android/victor/player/dialog/BaseCatalogDialog;", "Lyu7;", "<init>", "()V", "y01", "c11", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CatalogDialog2 extends BaseCatalogDialog<yu7> {
    public final zab u;
    public int v;
    public Function1 w;
    public List x;
    public List y;

    public CatalogDialog2() {
        final Function0 function0 = null;
        this.u = new zab(wq8.a(h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.dialog.CatalogDialog2$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.dialog.CatalogDialog2$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.dialog.CatalogDialog2$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.f = true;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.x = emptyList;
        this.y = emptyList;
    }

    public static String D(long j) {
        if (j < 0) {
            j = 0;
        }
        return String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / 3600), Long.valueOf((j % 3600) / 60), Long.valueOf(j % 60)}, 3));
    }

    public final h A() {
        return (h) this.u.getValue();
    }

    public final void B(String str, List list) {
        CatalogView catalogView;
        if (str == null) {
            str = "";
        }
        this.r = str;
        if (list == null) {
            list = new ArrayList();
        }
        this.s = list;
        EpisodeCatalogFragment episodeCatalogFragmentZ = z();
        if (episodeCatalogFragmentZ != null) {
            String str2 = this.r;
            List arrayList = this.s;
            episodeCatalogFragmentZ.e = str2 != null ? str2 : "";
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            episodeCatalogFragmentZ.f = arrayList;
            i14 i14Var = episodeCatalogFragmentZ.b;
            if (i14Var == null || (catalogView = i14Var.r) == null) {
                return;
            }
            String str3 = episodeCatalogFragmentZ.e;
            str3.getClass();
            catalogView.b = str3;
            ObservableArrayList observableArrayList = catalogView.d;
            observableArrayList.clear();
            observableArrayList.addAll(arrayList);
            catalogView.g();
        }
    }

    public final void C() {
        Window window;
        List<BookDetailSeriesItem> list;
        String schedule_text;
        String sort_name;
        Window window2;
        yu7 yu7Var = (yu7) this.c;
        if (yu7Var != null) {
            jp5 jp5Var = yu7Var.q;
            ConstraintLayout constraintLayout = yu7Var.r;
            View view = yu7Var.d;
            FragmentActivity activity = getActivity();
            int i2 = 1;
            if (activity != null && u8b.n(activity) && this.f) {
                Dialog dialog = getDialog();
                if (dialog != null && (window2 = dialog.getWindow()) != null) {
                    window2.setDimAmount(0.0f);
                }
                FrameLayout frameLayout = yu7Var.v;
                frameLayout.getClass();
                jr0.L(new w01(this, i2), frameLayout);
                constraintLayout.getClass();
                jr0.L(new xc0(19), constraintLayout);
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
                view.addOnLayoutChangeListener(new qh(this, 4));
            } else {
                u();
            }
            goa.n(new w01(this, 2), yu7Var.s);
            BookDetailSeries bookDetailSeries = this.p;
            String string = (bookDetailSeries == null || (sort_name = bookDetailSeries.getSort_name()) == null) ? null : StringsKt.x0(sort_name).toString();
            if (string == null) {
                string = "";
            }
            PlayletEntity playletEntity = A().E;
            boolean z = xxa.a.i0() && ((playletEntity != null && playletEntity.getSerial_status() == 1) || (playletEntity != null && playletEntity.getSerial_status() == 2));
            jp5Var.y(this.j);
            jp5Var.w(this.k);
            TextView textView = jp5Var.v;
            TextView textView2 = jp5Var.u;
            TextView textView3 = jp5Var.s;
            jp5Var.x(string);
            jp5Var.t.setMaxLines(z ? 1 : 2);
            textView3.getClass();
            textView3.setVisibility(string.length() > 0 ? 0 : 8);
            textView3.setTextColor(pq1.getColor(view.getContext(), z ? R.color.texticon_secondary : R.color.texticon_tertiary));
            int latest_episode = playletEntity != null ? playletEntity.getLatest_episode() : 0;
            ImageView imageView = jp5Var.r;
            imageView.getClass();
            imageView.setVisibility((!z || string.length() <= 0 || latest_episode <= 0) ? 8 : 0);
            textView2.getClass();
            textView2.setVisibility((!z || latest_episode <= 0) ? 8 : 0);
            if (z && latest_episode > 0) {
                textView2.setText(getString(R.string.serial_book_updated_to_episode, Integer.valueOf(latest_episode)));
            }
            String string2 = (playletEntity == null || (schedule_text = playletEntity.getSchedule_text()) == null) ? null : StringsKt.x0(schedule_text).toString();
            if (string2 == null) {
                string2 = "";
            }
            textView.getClass();
            textView.setVisibility((!z || string2.length() <= 0) ? 8 : 0);
            if (z && string2.length() > 0) {
                textView.setText(string2);
            }
            jp5Var.h();
            goa.n(new w01(this, 3), jp5Var.d);
            E(yu7Var);
            ArrayList arrayList = new ArrayList();
            String string3 = getString(R.string.episode_detail);
            string3.getClass();
            arrayList.add(new z01(string3));
            if (this.m) {
                String string4 = StringsKt.x0(this.o).toString();
                if (string4.length() == 0) {
                    string4 = getString(R.string.series_book_title);
                    string4.getClass();
                }
                arrayList.add(new b11(string4));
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
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                BookDetailRelatedBooks bookDetailRelatedBooks2 = (BookDetailRelatedBooks) obj2;
                String name2 = bookDetailRelatedBooks2.getName();
                if (name2 == null) {
                    name2 = "";
                }
                arrayList.add(new a11(name2, bookDetailRelatedBooks2));
            }
            ArrayList arrayList3 = new ArrayList(dd1.o(arrayList, 10));
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList.get(i4);
                i4++;
                arrayList3.add(((c11) obj3).a);
            }
            int size3 = arrayList3.size();
            int iD = size3 <= 0 ? 0 : jg8.d(this.v, 0, size3 - 1);
            this.v = iD;
            boolean z2 = arrayList3.size() > 1;
            XSlidingTabLayout2 xSlidingTabLayout2 = yu7Var.w;
            ViewPager2 viewPager2 = yu7Var.y;
            xSlidingTabLayout2.getClass();
            xSlidingTabLayout2.setVisibility(z2 ? 0 : 8);
            View view2 = yu7Var.x;
            view2.getClass();
            view2.setVisibility(z2 ? 0 : 8);
            xSlidingTabLayout2.setSnapOnTabClick(true);
            xSlidingTabLayout2.setOnPageSelectedAction(new x01(this, i2));
            xSlidingTabLayout2.g(viewPager2, null, new y01(this, this, arrayList));
            xSlidingTabLayout2.f(iD, arrayList3);
            viewPager2.setOffscreenPageLimit(arrayList3.size());
            viewPager2.d(iD, false);
        }
    }

    public final void E(yu7 yu7Var) {
        int i2;
        List list = this.x;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CatalogPropItem catalogPropItem = (CatalogPropItem) obj;
            if (catalogPropItem.getStatus() != 4) {
                int type = catalogPropItem.getType();
                if (type != 1) {
                    if (type == 2 && catalogPropItem.getRemaining_quantity() > 0) {
                        arrayList.add(obj);
                    }
                } else if (catalogPropItem.getRemaining_seconds() > 0) {
                    arrayList.add(obj);
                }
            }
        }
        int i3 = 0;
        List listI0 = CollectionsKt.i0(arrayList, ti1.a(new PropertyReference1Impl() { // from class: com.newleaf.app.android.victor.player.dialog.CatalogDialog2$updateCatalogPropsView$props$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Integer.valueOf(((CatalogPropItem) obj2).getType());
            }
        }, new PropertyReference1Impl() { // from class: com.newleaf.app.android.victor.player.dialog.CatalogDialog2$updateCatalogPropsView$props$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Integer.valueOf(((CatalogPropItem) obj2).getScope());
            }
        }));
        List<CatalogPropItem> list2 = listI0;
        ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
        for (CatalogPropItem catalogPropItem2 : list2) {
            arrayList2.add(catalogPropItem2.getType() + "_" + catalogPropItem2.getScope() + "_" + catalogPropItem2.getBook_id());
        }
        if (Intrinsics.b(this.y, arrayList2) && yu7Var.t.getChildCount() == listI0.size()) {
            for (Object obj2 : listI0) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                ((TextView) yu7Var.t.getChildAt(i3).findViewById(R.id.tv_prop_content)).setText(y((CatalogPropItem) obj2));
                i3 = i4;
            }
            return;
        }
        this.y = arrayList2;
        LinearLayout linearLayout = yu7Var.t;
        linearLayout.removeAllViews();
        int i5 = 0;
        for (Object obj3 : list2) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                cd1.n();
                throw null;
            }
            CatalogPropItem catalogPropItem3 = (CatalogPropItem) obj3;
            View viewInflate = LayoutInflater.from(yu7Var.d.getContext()).inflate(R.layout.item_catalog_prop_progress, (ViewGroup) linearLayout, false);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_prop_icon);
            if (catalogPropItem3.getType() == 1 && catalogPropItem3.getScope() == 1) {
                i2 = R.drawable.icon_catalog_time_pass;
            } else if (catalogPropItem3.getType() == 1) {
                i2 = R.drawable.icon_catalog_all_time_pass;
            } else {
                i2 = (catalogPropItem3.getType() == 2 && catalogPropItem3.getScope() == 1) ? R.drawable.icon_catalog_chapter_pass : R.drawable.icon_catalog_all_chapter_pass;
            }
            imageView.setImageResource(i2);
            ((TextView) viewInflate.findViewById(R.id.tv_prop_content)).setText(y(catalogPropItem3));
            if (i5 > 0) {
                ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.setMarginStart(goa.e(4.0f));
                }
            }
            linearLayout.addView(viewInflate);
            i5 = i6;
        }
        HorizontalScrollView horizontalScrollView = yu7Var.u;
        horizontalScrollView.getClass();
        horizontalScrollView.setVisibility(listI0.isEmpty() ? 8 : 0);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.w = null;
        EpisodeCatalogFragment episodeCatalogFragmentZ = z();
        if (episodeCatalogFragmentZ != null) {
            episodeCatalogFragmentZ.j = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        PlayerContainerView2 playerContainerView2;
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        FragmentActivity activity = getActivity();
        EpisodePlayerActivity episodePlayerActivity = activity instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) activity : null;
        if (episodePlayerActivity == null || (playerContainerView2 = episodePlayerActivity.a0) == null) {
            return;
        }
        playerContainerView2.getR().p();
    }

    @Override // com.newleaf.app.android.victor.player.dialog.BaseCatalogDialog, com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        EpisodeEntity episodeEntity;
        super.q();
        PlayletEntity playletEntity = A().E;
        if (playletEntity == null || (episodeEntity = A().F) == null) {
            dismissAllowingStateLoss();
            return;
        }
        String t_book_id = playletEntity.getT_book_id();
        t_book_id.getClass();
        this.f2175h = t_book_id;
        String book_id = playletEntity.getBook_id();
        book_id.getClass();
        this.f2176i = book_id;
        playletEntity.getUpdate_status();
        playletEntity.getUpdate_time_text();
        String book_title = playletEntity.getBook_title();
        book_title.getClass();
        this.j = book_title;
        String book_pic = playletEntity.getBook_pic();
        book_pic.getClass();
        this.k = book_pic;
        this.l = playletEntity.getRead_count();
        this.m = A().c0;
        String str = A().d0;
        str.getClass();
        this.n = str;
        String str2 = A().e0;
        str2.getClass();
        this.o = str2;
        this.p = A().f0;
        List list = A().g0;
        list.getClass();
        this.q = list;
        String chapter_id = episodeEntity.getChapter_id();
        if (chapter_id == null) {
            chapter_id = "";
        }
        this.r = chapter_id;
        this.t = playletEntity.getEarlyAccessDescBean();
        this.s = CollectionsKt.r0(A().t);
        List list2 = A().o0;
        list2.getClass();
        this.x = list2;
        EpisodeCatalogFragment episodeCatalogFragmentZ = z();
        if (episodeCatalogFragmentZ != null) {
            episodeCatalogFragmentZ.f2182i = list2;
        }
        yu7 yu7Var = (yu7) this.c;
        if (yu7Var != null) {
            E(yu7Var);
        }
        this.v = A().h0;
        C();
        int i2 = 0;
        this.g = new w01(this, i2);
        rv.Y(this, new x01(this, i2));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.player_catalog_layout2;
    }

    public final String y(CatalogPropItem catalogPropItem) {
        if (catalogPropItem.getType() == 1 && catalogPropItem.getScope() == 1) {
            String string = getString(R.string.catalog_current_title_time_pass, D(catalogPropItem.getRemaining_seconds()));
            string.getClass();
            return string;
        }
        if (catalogPropItem.getType() == 1) {
            String string2 = getString(R.string.catalog_all_titles_time_pass, D(catalogPropItem.getRemaining_seconds()));
            string2.getClass();
            return string2;
        }
        if (catalogPropItem.getType() == 2 && catalogPropItem.getScope() == 1) {
            String string3 = getString(R.string.catalog_current_title_unlock_pass, Integer.valueOf(catalogPropItem.getRemaining_quantity()));
            string3.getClass();
            return string3;
        }
        String string4 = getString(R.string.catalog_all_titles_unlock_pass, Integer.valueOf(catalogPropItem.getRemaining_quantity()));
        string4.getClass();
        return string4;
    }

    public final EpisodeCatalogFragment z() {
        ViewPager2 viewPager2;
        yu7 yu7Var = (yu7) this.c;
        q adapter = (yu7Var == null || (viewPager2 = yu7Var.y) == null) ? null : viewPager2.getAdapter();
        y01 y01Var = adapter instanceof y01 ? (y01) adapter : null;
        Fragment fragmentH = y01Var != null ? y01Var.h(0) : null;
        if (fragmentH instanceof EpisodeCatalogFragment) {
            return (EpisodeCatalogFragment) fragmentH;
        }
        return null;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
