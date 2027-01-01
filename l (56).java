package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputLayout;
import com.newleaf.app.android.victor.R;
import defpackage.ca6;
import defpackage.d7b;
import defpackage.f94;
import defpackage.g5;
import defpackage.vca;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class l implements vca {
    public final LinearLayout a;
    public final TimeModel b;
    public final j c;
    public final j d;
    public final ChipTextInputComboView e;
    public final ChipTextInputComboView f;
    public final EditText g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EditText f1080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MaterialButtonToggleGroup f1081i;

    public l(LinearLayout linearLayout, TimeModel timeModel) {
        j jVar = new j(this, 0);
        this.c = jVar;
        j jVar2 = new j(this, 1);
        this.d = jVar2;
        this.a = linearLayout;
        this.b = timeModel;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(R.id.material_minute_text_input);
        this.e = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(R.id.material_hour_text_input);
        this.f = chipTextInputComboView2;
        View viewFindViewById = chipTextInputComboView.findViewById(R.id.material_label);
        TextInputLayout textInputLayout = chipTextInputComboView.b;
        View viewFindViewById2 = chipTextInputComboView2.findViewById(R.id.material_label);
        TextInputLayout textInputLayout2 = chipTextInputComboView2.b;
        ((TextView) viewFindViewById).setText(resources.getString(R.string.material_timepicker_minute));
        ((TextView) viewFindViewById2).setText(resources.getString(R.string.material_timepicker_hour));
        chipTextInputComboView.setTag(R.id.selection_type, 12);
        chipTextInputComboView2.setTag(R.id.selection_type, 10);
        if (timeModel.a == 0) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) linearLayout.findViewById(R.id.material_clock_period_toggle);
            this.f1081i = materialButtonToggleGroup;
            materialButtonToggleGroup.c.add(new i(this, 0));
            this.f1081i.setVisibility(0);
            d();
        }
        g5 g5Var = new g5(this, 12);
        chipTextInputComboView2.setOnClickListener(g5Var);
        chipTextInputComboView.setOnClickListener(g5Var);
        ca6 hourInputValidator = timeModel.getHourInputValidator();
        EditText editText = chipTextInputComboView2.c;
        InputFilter[] filters = editText.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = hourInputValidator;
        editText.setFilters(inputFilterArr);
        ca6 minuteInputValidator = timeModel.getMinuteInputValidator();
        EditText editText2 = chipTextInputComboView.c;
        InputFilter[] filters2 = editText2.getFilters();
        InputFilter[] inputFilterArr2 = (InputFilter[]) Arrays.copyOf(filters2, filters2.length + 1);
        inputFilterArr2[filters2.length] = minuteInputValidator;
        editText2.setFilters(inputFilterArr2);
        EditText editText3 = textInputLayout2.getEditText();
        this.g = editText3;
        EditText editText4 = textInputLayout.getEditText();
        this.f1080h = editText4;
        h hVar = new h(chipTextInputComboView2, chipTextInputComboView, timeModel);
        d7b.o(chipTextInputComboView2.a, new k(linearLayout.getContext(), timeModel, 0));
        d7b.o(chipTextInputComboView.a, new k(linearLayout.getContext(), timeModel, 1));
        editText3.addTextChangedListener(jVar2);
        editText4.addTextChangedListener(jVar);
        c(timeModel);
        EditText editText5 = textInputLayout2.getEditText();
        EditText editText6 = textInputLayout.getEditText();
        editText5.setImeOptions(268435461);
        editText6.setImeOptions(268435462);
        editText5.setOnEditorActionListener(hVar);
        editText5.setOnKeyListener(hVar);
        editText6.setOnKeyListener(hVar);
    }

    public final void a(int i2) {
        this.b.d = i2;
        this.e.setChecked(i2 == 12);
        this.f.setChecked(i2 == 10);
        d();
    }

    public final void b() {
        TimeModel timeModel = this.b;
        this.e.setChecked(timeModel.d == 12);
        this.f.setChecked(timeModel.d == 10);
    }

    public final void c(TimeModel timeModel) {
        EditText editText = this.g;
        j jVar = this.d;
        editText.removeTextChangedListener(jVar);
        EditText editText2 = this.f1080h;
        j jVar2 = this.c;
        editText2.removeTextChangedListener(jVar2);
        Locale locale = this.a.getResources().getConfiguration().locale;
        String str = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(timeModel.c));
        String str2 = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(timeModel.getHourForDisplay()));
        ChipTextInputComboView chipTextInputComboView = this.e;
        j jVar3 = chipTextInputComboView.d;
        EditText editText3 = chipTextInputComboView.c;
        String text = TimeModel.formatText(chipTextInputComboView.getResources(), str);
        chipTextInputComboView.a.setText(text);
        if (!TextUtils.isEmpty(text)) {
            editText3.removeTextChangedListener(jVar3);
            editText3.setText(text);
            editText3.addTextChangedListener(jVar3);
        }
        ChipTextInputComboView chipTextInputComboView2 = this.f;
        j jVar4 = chipTextInputComboView2.d;
        EditText editText4 = chipTextInputComboView2.c;
        String text2 = TimeModel.formatText(chipTextInputComboView2.getResources(), str2);
        chipTextInputComboView2.a.setText(text2);
        if (!TextUtils.isEmpty(text2)) {
            editText4.removeTextChangedListener(jVar4);
            editText4.setText(text2);
            editText4.addTextChangedListener(jVar4);
        }
        editText.addTextChangedListener(jVar);
        editText2.addTextChangedListener(jVar2);
        d();
    }

    public final void d() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f1081i;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.b(this.b.e == 0 ? R.id.material_clock_period_am_button : R.id.material_clock_period_pm_button, true);
    }

    @Override // defpackage.vca
    public final void hide() {
        LinearLayout linearLayout = this.a;
        View focusedChild = linearLayout.getFocusedChild();
        if (focusedChild != null) {
            f94.u(focusedChild, false);
        }
        linearLayout.setVisibility(8);
    }

    @Override // defpackage.vca
    public final void invalidate() {
        c(this.b);
    }

    @Override // defpackage.vca
    public final void show() {
        this.a.setVisibility(0);
        a(this.b.d);
    }
}
