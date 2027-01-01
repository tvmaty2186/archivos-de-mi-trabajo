package com.newleaf.app.android.victor.hall.discover.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.aj0;
import defpackage.da8;
import defpackage.goa;
import defpackage.gr2;
import defpackage.ix3;
import defpackage.ji1;
import defpackage.l49;
import defpackage.lp0;
import defpackage.m49;
import defpackage.n49;
import defpackage.o57;
import defpackage.p49;
import defpackage.qo8;
import defpackage.rl9;
import defpackage.rv;
import defpackage.sp4;
import defpackage.tl2;
import defpackage.u8b;
import defpackage.v08;
import defpackage.vc8;
import defpackage.vk;
import defpackage.w08;
import defpackage.z69;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/dialog/SameTagDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Ltl2;", "Lcom/newleaf/app/android/victor/hall/foryou/viewmodel/h;", "<init>", "()V", "n39", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SameTagDialog extends BottomSheetVMDialogFragment<tl2, h> {
    public int j;
    public GridLayoutManager k;
    public Function0 m;
    public Pair n;
    public final Lazy g = kotlin.a.b(new vc8(22));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2017h = kotlin.a.b(new vc8(23));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2018i = kotlin.a.b(new n49(this, 2));
    public boolean l = true;
    public int o = -1;
    public final vk p = new vk(this, 8);

    public final void A() {
        int iH = z69.h();
        FragmentActivity activity = getActivity();
        int i2 = 1;
        if (activity != null) {
            u8b.n(activity);
        }
        ((tl2) o()).d.getLayoutParams().height = (int) (((double) iH) * 0.8d);
        ((tl2) o()).d.requestLayout();
        BottomSheetBehavior bottomSheetBehavior = this.d;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.M((int) (z69.h() * 0.6f));
        }
        ((tl2) o()).t.post(new l49(this, i2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int n() {
        return 4;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((tl2) o()).d.getViewTreeObserver().removeOnGlobalLayoutListener(this.p);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        Function0 function0 = this.m;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        BottomSheetBehavior bottomSheetBehavior = this.d;
        this.o = bottomSheetBehavior != null ? bottomSheetBehavior.L : -1;
        super.onPause();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        BottomSheetBehavior bottomSheetBehavior;
        super.onStart();
        int i2 = this.o;
        if ((i2 == 3 || i2 == 4) && (bottomSheetBehavior = this.d) != null) {
            bottomSheetBehavior.N(i2);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int q() {
        return (int) (z69.h() * 0.6f);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_playing_detail_sametag;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        ((tl2) o()).t.post(new l49(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        int iL = l();
        Integer numValueOf = Integer.valueOf(iL);
        if (iL <= 0) {
            numValueOf = null;
        }
        this.j = numValueOf != null ? numValueOf.intValue() : z69.i();
        rv.Y(this, new m49(this, 0));
        Bundle arguments = getArguments();
        if (arguments != null) {
            TagBean tagBean = (TagBean) arguments.getSerializable("tagBean");
            if (tagBean != null) {
                ((tl2) o()).v.getClass();
                tagBean.getTagName();
                ((tl2) o()).v.setText(tagBean.getTagName());
                ((h) p()).m = tagBean;
            }
            ((h) p()).n = arguments.getString("curPageName");
            ((h) p()).o = arguments.getString("_pre_page_name");
            h hVar = (h) p();
            String string = arguments.getString("_scene_name");
            if (string == null) {
                string = "";
            }
            hVar.p = string;
            ((h) p()).l = arguments.getInt("enterType");
            ((h) p()).u = (sp4) arguments.getSerializable("playletEntity");
            h hVar2 = (h) p();
            int i2 = arguments.getInt("book_type");
            Integer numValueOf2 = Integer.valueOf(i2);
            if (i2 == 0) {
                numValueOf2 = null;
            }
            hVar2.r = numValueOf2;
        }
        int i3 = 1;
        if (z()) {
            ((tl2) o()).d.setBackgroundResource(R.drawable.bg_rs_fills_backgrounds_bg_2_top_corner24);
            ((tl2) o()).u.setBackgroundResource(R.drawable.bg_rs_fills_default_fill_2_corner12);
            TextView textView = ((tl2) o()).v;
            textView.setMaxLines(1);
            textView.setIncludeFontPadding(false);
            textView.setTextAppearance(R.style.rs_headline_semibold);
            textView.setTextColor(ji1.g(R.color.rs_texticon_default_primary));
        }
        A();
        BottomSheetBehavior bottomSheetBehavior = this.d;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.w(new aj0(this, 5));
        }
        goa.n(new n49(this, 0), ((tl2) o()).q);
        ((tl2) o()).r.setAsyncBackground(true);
        ((tl2) o()).r.getLayoutParams().height = (q() / 4) * 3;
        ((tl2) o()).r.setOnClickRefresh(new n49(this, 1));
        ((tl2) o()).r.setEmptyErrorMsg(getString(R.string.common_no_data));
        ((tl2) o()).t.setNestedScrollingEnabled(false);
        ((tl2) o()).t.D(new RefreshFooterView(getContext(), null));
        ((tl2) o()).t.B = false;
        ((tl2) o()).t.A(true);
        ((tl2) o()).t.L = false;
        ((tl2) o()).t.K = false;
        ((tl2) o()).t.C(new da8(this, 12));
        int iA = z69.a(z() ? 16.0f : 18.0f);
        int iY = y(iA);
        int i4 = (iY * 140) / 105;
        this.n = new Pair(Integer.valueOf(iY), Integer.valueOf(i4));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((h) p()).f2058i);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        if (z()) {
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new w08(this, (h) p(), new lp0(this, iA, 8)));
        } else {
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new p49(this, iY, i4));
        }
        boolean z = z();
        Lazy lazy = this.f2018i;
        Lazy lazy2 = this.g;
        ((tl2) o()).s.addItemDecoration(z ? new v08(((Number) lazy2.getValue()).intValue(), ((Number) lazy.getValue()).intValue()) : new rl9(0, ((Number) lazy2.getValue()).intValue(), ((Number) lazy.getValue()).intValue(), true));
        if (z()) {
            ((tl2) o()).s.setPadding(((tl2) o()).s.getPaddingLeft(), ((tl2) o()).s.getPaddingTop(), ((tl2) o()).s.getPaddingRight(), z69.a(34.0f));
        }
        ((tl2) o()).s.setAdapter(observableListMultiTypeAdapter);
        RecyclerView recyclerView = ((tl2) o()).s;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), z69.c ? 4 : 3, 0);
        this.k = gridLayoutManager;
        gridLayoutManager.g = new gr2(this, i3);
        recyclerView.setLayoutManager(gridLayoutManager);
        ((tl2) o()).s.addOnScrollListener(new qo8(this, i3));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return h.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
        ((h) p()).f2057h.observe(this, new ix3(11, new m49(this, 1)));
    }

    public final int y(int i2) {
        return ((z() ? this.j : z69.i()) - ((i2 * 2) + (((Number) this.g.getValue()).intValue() * ((z69.c ? 4 : 3) - 1)))) / (z69.c ? 4 : 3);
    }

    public final boolean z() {
        return ((Boolean) this.f2017h.getValue()).booleanValue();
    }
}
