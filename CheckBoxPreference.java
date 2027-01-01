package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import defpackage.bf8;
import defpackage.f6c;
import defpackage.x51;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public final x51 r;

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, 0);
        this.r = new x51(this, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bf8.a, i2, 0);
        String string = typedArrayObtainStyledAttributes.getString(5);
        this.n = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.m) {
            d();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        this.o = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.m) {
            d();
        }
        this.q = typedArrayObtainStyledAttributes.getBoolean(3, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void i(View view) {
        super.i(view);
        if (((AccessibilityManager) this.a.getSystemService("accessibility")).isEnabled()) {
            KeyEvent.Callback callbackFindViewById = view.findViewById(R.id.checkbox);
            boolean z = callbackFindViewById instanceof CompoundButton;
            if (z) {
                ((CompoundButton) callbackFindViewById).setOnCheckedChangeListener(null);
            }
            if (callbackFindViewById instanceof Checkable) {
                ((Checkable) callbackFindViewById).setChecked(this.m);
            }
            if (z) {
                ((CompoundButton) callbackFindViewById).setOnCheckedChangeListener(this.r);
            }
            l(view.findViewById(R.id.summary));
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, f6c.r(context, com.newleaf.app.android.victor.R.attr.checkBoxPreferenceStyle, R.attr.checkBoxPreferenceStyle));
    }
}
