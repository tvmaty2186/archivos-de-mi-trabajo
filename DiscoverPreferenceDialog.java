package com.newleaf.app.android.victor.profile.preference;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.util.d;
import com.newleaf.app.android.victor.util.f;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.c27;
import defpackage.cd1;
import defpackage.dr2;
import defpackage.er2;
import defpackage.fb;
import defpackage.goa;
import defpackage.gr2;
import defpackage.hr2;
import defpackage.jr2;
import defpackage.lb0;
import defpackage.mr6;
import defpackage.r58;
import defpackage.rv;
import defpackage.s58;
import defpackage.tx1;
import defpackage.u8b;
import defpackage.ux1;
import defpackage.v48;
import defpackage.w48;
import defpackage.wx1;
import defpackage.xj2;
import defpackage.xw5;
import defpackage.z69;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/preference/DiscoverPreferenceDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lxj2;", "Ljr2;", "<init>", "()V", "c27", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverPreferenceDialog extends BottomSheetVMDialogFragment<xj2, jr2> {
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2277i;
    public final Lazy j = kotlin.a.b(new dr2(this, 2));

    public static final int A(int i2) {
        mr6 mr6Var = f.a;
        int iB = f.b();
        Integer numValueOf = Integer.valueOf(iB);
        if (iB <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i2 = numValueOf.intValue();
        }
        int i3 = (int) (i2 * 0.8f);
        if (i3 < 1) {
            return 1;
        }
        return i3;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 0;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((xw5) this.j.getValue()).dismiss();
        super.onDestroyView();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_discover_preference;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        List list = this.g;
        if (list != null) {
            jr2 jr2Var = (jr2) p();
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("preference_title") : null;
            if (string == null) {
                string = "";
            }
            Bundle arguments2 = getArguments();
            int i2 = arguments2 != null ? arguments2.getInt("shelf_id") : 0;
            if (!jr2Var.m) {
                jr2Var.m = true;
                jr2Var.f3420h = string;
                jr2Var.f3421i = i2;
                jr2Var.g = list;
                jr2Var.j.setValue(Boolean.valueOf(a.c(list)));
            }
            this.g = null;
        }
        this.f2277i = ((jr2) p()).g.isEmpty();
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
    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        if (this.f2277i) {
            dismissAllowingStateLoss();
            return;
        }
        a.e("show", "discover", Integer.valueOf(((jr2) p()).f3421i), null, 8);
        ((xj2) o()).t.setText(((jr2) p()).f3420h);
        ((xj2) o()).w.setBackground(new wx1(kotlin.collections.a.b(new ux1(cd1.i(new tx1(Color.parseColor("#CC810000"), 0.0f), new tx1(Color.parseColor("#403E0909"), 0.5f), new tx1(Color.parseColor("#00000000"), 1.0f)), CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM)), goa.e(16.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_TOP, null, 0.0f, 56));
        goa.n(new dr2(this, 0), ((xj2) o()).q);
        goa.n(new dr2(this, 1), ((xj2) o()).s);
        xj2 xj2Var = (xj2) o();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(s58.class, (ItemViewDelegate) new w48(getViewLifecycleOwner(), 0, R.layout.item_preference_title));
        observableListMultiTypeAdapter.register(r58.class, (ItemViewDelegate) new v48(getViewLifecycleOwner(), new er2(this, 3)));
        this.f2276h = observableListMultiTypeAdapter;
        MaxHeightRecyclerView maxHeightRecyclerView = xj2Var.r;
        maxHeightRecyclerView.e(goa.e(119.0f));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(maxHeightRecyclerView.getContext(), 2);
        gridLayoutManager.g = new gr2(observableListMultiTypeAdapter, 0);
        maxHeightRecyclerView.setLayoutManager(gridLayoutManager);
        maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
        lb0.Y(maxHeightRecyclerView, new c27(observableListMultiTypeAdapter));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = this.f2276h;
        if (observableListMultiTypeAdapter2 != null) {
            observableListMultiTypeAdapter2.setItems(((jr2) p()).g);
            if (!observableListMultiTypeAdapter2.getItems().isEmpty()) {
                observableListMultiTypeAdapter2.notifyItemRangeChanged(0, observableListMultiTypeAdapter2.getItems().size());
            }
        }
        z();
        View view = ((xj2) o()).d;
        view.getClass();
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new hr2(this, 0));
        } else {
            x();
        }
        rv.Y(this, new er2(this, 4));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return jr2.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
        if (this.f2277i) {
            return;
        }
        ((jr2) p()).j.observe(getViewLifecycleOwner(), new fb(25, new er2(this, 0)));
        ((jr2) p()).k.observe(getViewLifecycleOwner(), new fb(25, new er2(this, 1)));
        ((jr2) p()).l.observe(getViewLifecycleOwner(), new fb(25, new er2(this, 2)));
    }

    public final void y() {
        ((xj2) o()).r.e(goa.e(119.0f));
        ((xj2) o()).r.requestLayout();
        View view = ((xj2) o()).d;
        view.getClass();
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new hr2(this, 1));
        } else {
            x();
        }
    }

    public final void z() {
        FrameLayout frameLayout;
        try {
            FragmentActivity activity = getActivity();
            boolean z = false;
            int iA = 1;
            boolean z2 = activity != null && u8b.n(activity);
            boolean z3 = d.a().a;
            boolean z4 = z3 && d.a().c;
            if (z3 && !d.a().c) {
                z = true;
            }
            int i2 = z69.i();
            int iH = z69.h();
            int iMin = Math.min(i2, iH);
            if (iMin >= 1) {
                iA = iMin;
            }
            int iMax = Math.max(i2, iH);
            if ((z4 && iMax / iA < 1.5f) || z69.c) {
                iA = A(iA);
            } else if (z && z2) {
                iA = A(iA);
            } else if (!z2) {
                iA = -1;
            }
            Dialog dialog = getDialog();
            if (dialog != null && (frameLayout = (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet)) != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (layoutParams.width != iA) {
                    layoutParams.width = iA;
                    frameLayout.setLayoutParams(layoutParams);
                }
            }
            ViewGroup.LayoutParams layoutParams2 = ((xj2) o()).d.getLayoutParams();
            if (layoutParams2 == null || layoutParams2.width == iA) {
                return;
            }
            layoutParams2.width = iA;
            ((xj2) o()).d.setLayoutParams(layoutParams2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
