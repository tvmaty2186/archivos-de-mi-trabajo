package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.button.MaterialButton;
import com.newleaf.app.android.victor.R;
import defpackage.d7b;
import defpackage.dv9;
import defpackage.g96;
import defpackage.j96;
import defpackage.lw3;
import defpackage.pe8;
import defpackage.r6b;
import defpackage.tv;
import defpackage.vca;
import defpackage.zg0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class MaterialTimePicker extends DialogFragment {
    public TimePickerView e;
    public ViewStub f;
    public g g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f1077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public vca f1078i;
    public int j;
    public int k;
    public CharSequence m;
    public CharSequence o;
    public CharSequence q;
    public MaterialButton r;
    public Button s;
    public TimeModel u;
    public final LinkedHashSet a = new LinkedHashSet();
    public final LinkedHashSet b = new LinkedHashSet();
    public final LinkedHashSet c = new LinkedHashSet();
    public final LinkedHashSet d = new LinkedHashSet();
    public int l = 0;
    public int n = 0;
    public int p = 0;
    public int t = 0;
    public int v = 0;

    public final void j(MaterialButton materialButton) {
        vca vcaVar;
        Pair pair;
        g gVar;
        if (materialButton == null || this.e == null || this.f == null) {
            return;
        }
        vca vcaVar2 = this.f1078i;
        if (vcaVar2 != null) {
            vcaVar2.hide();
        }
        int i2 = this.t;
        TimePickerView timePickerView = this.e;
        ViewStub viewStub = this.f;
        if (i2 == 0) {
            g gVar2 = this.g;
            if (gVar2 == null) {
                gVar = gVar2;
                gVar = new g(timePickerView, this.u);
            }
            gVar = gVar2;
            this.g = gVar;
            vcaVar = gVar;
        } else {
            if (this.f1077h == null) {
                this.f1077h = new l((LinearLayout) viewStub.inflate(), this.u);
            }
            l lVar = this.f1077h;
            lVar.e.setChecked(false);
            lVar.f.setChecked(false);
            vcaVar = this.f1077h;
        }
        this.f1078i = vcaVar;
        vcaVar.show();
        this.f1078i.invalidate();
        int i3 = this.t;
        if (i3 == 0) {
            pair = new Pair(Integer.valueOf(this.j), Integer.valueOf(R.string.material_timepicker_text_input_mode_description));
        } else {
            if (i3 != 1) {
                zg0.p(dv9.h("no icon for mode: ", i3));
                return;
            }
            pair = new Pair(Integer.valueOf(this.k), Integer.valueOf(R.string.material_timepicker_clock_mode_description));
        }
        materialButton.setIconResource(((Integer) pair.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) pair.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        if (bundle == null) {
            return;
        }
        TimeModel timeModel = (TimeModel) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.u = timeModel;
        if (timeModel == null) {
            this.u = new TimeModel();
        }
        this.t = bundle.getInt("TIME_PICKER_INPUT_MODE", this.u.a != 1 ? 0 : 1);
        this.l = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.m = bundle.getCharSequence("TIME_PICKER_TITLE_TEXT");
        this.n = bundle.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        this.o = bundle.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
        this.p = bundle.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        this.q = bundle.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
        this.v = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        int i2 = this.v;
        if (i2 == 0) {
            TypedValue typedValueZ = tv.Z(R.attr.materialTimePickerTheme, requireContext());
            i2 = typedValueZ == null ? 0 : typedValueZ.data;
        }
        Dialog dialog = new Dialog(contextRequireContext, i2);
        Context context = dialog.getContext();
        g96 g96Var = new g96(context, null, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, pe8.L, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        this.k = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.j = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        g96Var.k(context);
        g96Var.n(ColorStateList.valueOf(color));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(g96Var);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        View decorView = window.getDecorView();
        WeakHashMap weakHashMap = d7b.a;
        g96Var.m(r6b.i(decorView));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.material_timepicker_dialog, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(R.id.material_timepicker_view);
        this.e = timePickerView;
        timePickerView.z = this;
        this.f = (ViewStub) viewGroup2.findViewById(R.id.material_textinput_timepicker);
        this.r = (MaterialButton) viewGroup2.findViewById(R.id.material_timepicker_mode_button);
        TextView textView = (TextView) viewGroup2.findViewById(R.id.header_title);
        int i2 = this.l;
        if (i2 != 0) {
            textView.setText(i2);
        } else if (!TextUtils.isEmpty(this.m)) {
            textView.setText(this.m);
        }
        j(this.r);
        Button button = (Button) viewGroup2.findViewById(R.id.material_timepicker_ok_button);
        button.setOnClickListener(new j96(this, 0));
        int i3 = this.n;
        if (i3 != 0) {
            button.setText(i3);
        } else if (!TextUtils.isEmpty(this.o)) {
            button.setText(this.o);
        }
        Button button2 = (Button) viewGroup2.findViewById(R.id.material_timepicker_cancel_button);
        this.s = button2;
        button2.setOnClickListener(new j96(this, 1));
        int i4 = this.p;
        if (i4 != 0) {
            this.s.setText(i4);
        } else if (!TextUtils.isEmpty(this.q)) {
            this.s.setText(this.q);
        }
        Button button3 = this.s;
        if (button3 != null) {
            button3.setVisibility(isCancelable() ? 0 : 8);
        }
        this.r.setOnClickListener(new j96(this, 2));
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f1078i = null;
        this.g = null;
        this.f1077h = null;
        TimePickerView timePickerView = this.e;
        if (timePickerView != null) {
            timePickerView.z = null;
            this.e = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.u);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.t);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.l);
        bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", this.m);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.n);
        bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.o);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.p);
        bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.q);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.v);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f1078i instanceof l) {
            view.postDelayed(new lw3(this, 22), 100L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        Button button = this.s;
        if (button != null) {
            button.setVisibility(isCancelable() ? 0 : 8);
        }
    }
}
