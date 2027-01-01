package com.newleaf.app.android.victor.hall.series;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.w;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import defpackage.ck6;
import defpackage.goa;
import defpackage.mm2;
import defpackage.pc9;
import defpackage.qc9;
import defpackage.qy9;
import defpackage.rc9;
import defpackage.rv;
import defpackage.rz7;
import defpackage.u58;
import defpackage.u8b;
import defpackage.x57;
import defpackage.y02;
import defpackage.yc9;
import defpackage.z69;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/series/SeriesBookDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lmm2;", "Lx57;", "Lyc9;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesBookDialog extends BottomSheetVMDialogFragment<mm2, x57> implements yc9 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2067i;
    public boolean m;
    public int n;
    public String g = "discover";
    public int j = -1;
    public String k = "";
    public String l = "";

    public static final int y(SeriesBookDialog seriesBookDialog) {
        int i2 = seriesBookDialog.n;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        pc9 pc9VarE = qc9.a.e(seriesBookDialog.l, null);
        if (pc9VarE != null) {
            ArrayList arrayList = pc9VarE.c;
            if (!arrayList.isEmpty()) {
                int iA = z69.a(96.0f);
                int iA2 = z69.a(16.0f);
                return ((iA + iA2) * arrayList.size()) + z69.a(0.0f) + (pc9VarE.f ? z69.a(72.0f) + iA2 : 0);
            }
        }
        return 0;
    }

    public final void A() {
        if (this.f != null) {
            l();
            View view = ((mm2) o()).d;
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new rc9(this, 1));
                return;
            }
            int iY = y(this);
            Integer numValueOf = Integer.valueOf(iY);
            if (iY <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                z(numValueOf.intValue());
            } else {
                x();
            }
        }
    }

    public final void B(String str) {
        String string = StringsKt.x0(str).toString();
        ((mm2) o()).s.setText(string);
        TextView textView = ((mm2) o()).s;
        textView.getClass();
        textView.setVisibility(string.length() > 0 ? 0 : 8);
    }

    @Override // defpackage.yc9
    public final void g(String str) {
        String string = StringsKt.x0(str).toString();
        if (string.length() <= 0 || this.f == null) {
            return;
        }
        B(string);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z = bundle != null;
        this.m = z;
        if (z) {
            this.c = true;
        }
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        qc9.a.a(this.l);
        super.onDestroyView();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.m) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_series_book;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("_pre_page_name");
            Lazy lazy = qy9.a;
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                string = "discover";
            }
            this.g = string;
            this.f2066h = arguments.getInt("shelf_id", 0);
            this.f2067i = arguments.getInt("shelf_id_position", 0);
            this.j = arguments.getInt("channel_id", -1);
            String string2 = arguments.getString("second_channel_id");
            if (string2 == null) {
                string2 = "";
            }
            this.k = string2;
            String string3 = arguments.getString("series_id");
            this.l = string3 != null ? string3 : "";
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.7f);
        }
        BottomSheetBehavior bottomSheetBehavior = this.d;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.K = false;
        }
        A();
        rv.Y(this, new rz7(this, 23));
        B("");
        goa.n(new u58(this, 21), ((mm2) o()).r);
        if (getChildFragmentManager().C(R.id.fragment_container) != null) {
            return;
        }
        w childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.a aVarG = y02.g(childFragmentManager, childFragmentManager);
        aVarG.d(R.id.fragment_container, ck6.p(this.g, this.f2066h, this.f2067i, this.j, this.k, null, this.l, 3, null, 0, z69.a(0.0f), 800), null);
        aVarG.f(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return x57.class;
    }

    public final void z(int i2) {
        int iF = (((int) (z69.f() * 0.5f)) - ((mm2) o()).q.getTop()) - ((mm2) o()).d.getPaddingBottom();
        if (iF <= 0) {
            return;
        }
        if (i2 > iF) {
            i2 = iF;
        }
        View view = ((mm2) o()).d;
        view.getClass();
        u8b.a(view, -1, -2);
        FragmentContainerView fragmentContainerView = ((mm2) o()).q;
        fragmentContainerView.getClass();
        u8b.a(fragmentContainerView, -1, Integer.valueOf(i2));
        View view2 = ((mm2) o()).d;
        view2.getClass();
        if (!view2.isLaidOut() || view2.isLayoutRequested()) {
            view2.addOnLayoutChangeListener(new rc9(this, 0));
        } else {
            x();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
    }
}
