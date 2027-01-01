package com.newleaf.app.android.victor.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.l;
import defpackage.ct8;
import defpackage.d7b;
import defpackage.e15;
import defpackage.g58;
import defpackage.g61;
import defpackage.goa;
import defpackage.jk8;
import defpackage.jl5;
import defpackage.km2;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.nk2;
import defpackage.os6;
import defpackage.qk2;
import defpackage.rv;
import defpackage.rz7;
import defpackage.u58;
import defpackage.w7b;
import defpackage.wq8;
import defpackage.xxa;
import defpackage.yz0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/ScoringDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lkm2;", "Landroid/view/View$OnTouchListener;", "Lqk2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScoringDialog extends BaseBottomDialog<km2> implements View.OnTouchListener, qk2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1957i;
    public boolean m;
    public Context n;
    public final e15 s;
    public final g61 t;
    public TabType u;
    public final int j = 1;
    public final int k = 2;
    public final int l = 3;
    public String o = "";
    public String p = "";
    public String q = "";
    public boolean r = true;

    public ScoringDialog() {
        this.e = false;
        this.s = new e15(this, 27);
        this.t = new g61(this, 7);
        this.u = TabType.HOME;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    public final int A() {
        int i2;
        w7b w7bVar = this.c;
        if (((km2) w7bVar) == null) {
            return 0;
        }
        w7bVar.getClass();
        ?? IsChecked = ((km2) w7bVar).x.isChecked();
        w7b w7bVar2 = this.c;
        w7bVar2.getClass();
        if (((km2) w7bVar2).y.isChecked()) {
            i2 = IsChecked;
            i2 = IsChecked + 1;
        }
        i2 = IsChecked;
        w7b w7bVar3 = this.c;
        w7bVar3.getClass();
        int i3 = i2;
        if (((km2) w7bVar3).z.isChecked()) {
            i3 = i2 + 1;
        }
        w7b w7bVar4 = this.c;
        w7bVar4.getClass();
        int i4 = i3;
        if (((km2) w7bVar4).A.isChecked()) {
            i4 = i3 + 1;
        }
        w7b w7bVar5 = this.c;
        w7bVar5.getClass();
        return ((km2) w7bVar5).B.isChecked() ? i4 + 1 : i4;
    }

    public final void B(String str) {
        str.getClass();
        this.q = str;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    public final void C() {
        TextView textView;
        TextView textView2;
        String string;
        ConstraintLayout constraintLayout;
        int iA = A();
        km2 km2Var = (km2) this.c;
        if (km2Var != null && (constraintLayout = km2Var.q) != null) {
            constraintLayout.setVisibility(iA <= 3 ? 0 : 8);
        }
        Context context = getContext();
        if (context != null && com.newleaf.app.android.victor.util.e.b((AppCompatActivity) context) && iA > 3) {
            w7b w7bVar = this.c;
            w7bVar.getClass();
            com.newleaf.app.android.victor.util.e.a(((km2) w7bVar).d);
        }
        km2 km2Var2 = (km2) this.c;
        String string2 = null;
        if (km2Var2 != null && (textView2 = km2Var2.D) != null) {
            if (iA > 4) {
                Context context2 = getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.app_scoring_desc);
                } else {
                    string = null;
                }
            } else {
                Context context3 = getContext();
                if (context3 != null) {
                    string = context3.getString(R.string.app_scoring_desc2);
                } else {
                    string = null;
                }
            }
            textView2.setText(string);
        }
        km2 km2Var3 = (km2) this.c;
        if (km2Var3 == null || (textView = km2Var3.E) == null) {
            return;
        }
        if (iA > 4) {
            Context context4 = getContext();
            if (context4 != null) {
                string2 = context4.getString(R.string.rate_popup_five_stars_button);
            }
        } else {
            Context context5 = getContext();
            if (context5 != null) {
                string2 = context5.getString(R.string.rate_popup_not_five_stars_button);
            }
        }
        textView.setText(string2);
    }

    @Override // defpackage.qk2
    public final /* bridge */ /* synthetic */ String b() {
        return null;
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getF1965i() {
        return this.f1956h;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        try {
            this.u = tabType;
            this.f1956h = System.currentTimeMillis();
            Activity activityE = os6.a.e();
            activityE.getClass();
            w supportFragmentManager = ((FragmentActivity) activityE).getSupportFragmentManager();
            supportFragmentManager.getClass();
            x(supportFragmentManager);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: getCloseTime, reason: from getter */
    public final long getJ() {
        return this.f1957i;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        HashMap map = nk2.a;
        nk2.e(wq8.a(ScoringDialog.class));
        this.f1957i = System.currentTimeMillis();
        nk2.a(this.u).o();
        nk2.a(this.u).s();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        if (!this.m) {
            z(this.j, "next_time");
        }
        super.onDismiss(dialogInterface);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Dialog dialog;
        View currentFocus;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0 && ((km2) this.c) != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (currentFocus instanceof EditText)) {
            int[] iArr = {0, 0};
            currentFocus.getLocationInWindow(iArr);
            int i2 = iArr[0];
            boolean z = true;
            int i3 = iArr[1];
            int height = currentFocus.getHeight() + i3;
            int width = currentFocus.getWidth() + i2;
            if (motionEvent.getRawX() > i2 && motionEvent.getRawX() < width && motionEvent.getRawY() > i3 && motionEvent.getRawY() < height) {
                z = false;
            }
            Context context = getContext();
            if (context != null) {
                boolean zB = com.newleaf.app.android.victor.util.e.b((AppCompatActivity) context);
                if (z && zB) {
                    w7b w7bVar = this.c;
                    w7bVar.getClass();
                    com.newleaf.app.android.victor.util.e.a(((km2) w7bVar).d);
                }
            }
        }
        return false;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        View view;
        EditText editText;
        v(false);
        mr6 mr6Var = com.newleaf.app.android.victor.util.f.a;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        com.newleaf.app.android.victor.util.f.a(contextRequireContext);
        m(false);
        rv.Y(this, new rz7(this, 21));
        km2 km2Var = (km2) this.c;
        if (km2Var != null) {
            CheckBox checkBox = km2Var.B;
            CheckBox checkBox2 = km2Var.A;
            CheckBox checkBox3 = km2Var.z;
            CheckBox checkBox4 = km2Var.y;
            Context context = getContext();
            AccessibilityManager accessibilityManager = (AccessibilityManager) (context != null ? context.getSystemService("accessibility") : null);
            boolean zIsEnabled = accessibilityManager != null ? accessibilityManager.isEnabled() : false;
            CheckBox checkBox5 = km2Var.x;
            if (zIsEnabled) {
                e15 e15Var = this.s;
                checkBox5.setOnClickListener(e15Var);
                checkBox4.setOnClickListener(e15Var);
                checkBox3.setOnClickListener(e15Var);
                checkBox2.setOnClickListener(e15Var);
                checkBox.setOnClickListener(e15Var);
            } else {
                g61 g61Var = this.t;
                checkBox5.setOnCheckedChangeListener(g61Var);
                checkBox4.setOnCheckedChangeListener(g61Var);
                checkBox3.setOnCheckedChangeListener(g61Var);
                checkBox2.setOnCheckedChangeListener(g61Var);
                checkBox.setOnCheckedChangeListener(g61Var);
            }
            d7b.o(km2Var.C, new jk8(this, 11));
            km2 km2Var2 = (km2) this.c;
            goa.n(new a(this, 2), km2Var2 != null ? km2Var2.E : null);
            km2 km2Var3 = (km2) this.c;
            goa.n(new u58(this, 17), km2Var3 != null ? km2Var3.u : null);
            km2 km2Var4 = (km2) this.c;
            if (km2Var4 != null && (editText = km2Var4.r) != null) {
                editText.addTextChangedListener(new ct8(this, 1));
            }
        }
        km2 km2Var5 = (km2) this.c;
        if (km2Var5 == null || (view = km2Var5.d) == null) {
            return;
        }
        view.setOnTouchListener(this);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_scoring_layout;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void x(w wVar) {
        wVar.getClass();
        super.x(wVar);
        if (this.r) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            int iT = com.newleaf.app.android.victor.util.g.t() + 1;
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            l lVar = xxa.a;
            g58Var.h(iT, "app_rate_show_count_" + lVar.A());
            long jCurrentTimeMillis = System.currentTimeMillis();
            g58 g58Var2 = com.newleaf.app.android.victor.util.g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var2.i(jCurrentTimeMillis, "app_rate_show_time_stamp_" + lVar.A());
        }
        z(0, "show");
    }

    public final void y(boolean z) {
        km2 km2Var = (km2) this.c;
        if (km2Var != null) {
            km2Var.x.setEnabled(z);
            km2Var.y.setEnabled(z);
            km2Var.z.setEnabled(z);
            km2Var.A.setEnabled(z);
            km2Var.B.setEnabled(z);
            km2Var.r.setEnabled(z);
        }
    }

    public final void z(int i2, String str) {
        LinkedHashMap linkedHashMapO = jl5.o("_action", str);
        linkedHashMapO.put("_scene_name", this.o);
        linkedHashMapO.put("_page_name", this.p);
        yz0.t(linkedHashMapO, "popup_scene", this.q, i2, "jump_type");
        if (str.equals("sent") || str.equals("write_a_comment")) {
            linkedHashMapO.put("score", Integer.valueOf(A()));
        }
        lt8.a.I("m_custom_event", "rating_popup_stat_v2", linkedHashMapO);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
