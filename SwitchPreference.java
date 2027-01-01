package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.Switch;
import defpackage.bf8;
import defpackage.f6c;
import defpackage.x51;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SwitchPreference extends TwoStatePreference {
    public final x51 r;
    public final String s;
    public final String t;

    public SwitchPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, 0);
        this.r = new x51(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bf8.k, i2, 0);
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.n = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.m) {
            d();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(6);
        this.o = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.m) {
            d();
        }
        String string3 = typedArrayObtainStyledAttributes.getString(9);
        this.s = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        d();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.t = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        d();
        this.q = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void i(View view) {
        super.i(view);
        if (((AccessibilityManager) this.a.getSystemService("accessibility")).isEnabled()) {
            KeyEvent.Callback callbackFindViewById = view.findViewById(R.id.switch_widget);
            boolean z = callbackFindViewById instanceof Switch;
            if (z) {
                ((Switch) callbackFindViewById).setOnCheckedChangeListener(null);
            }
            if (callbackFindViewById instanceof Checkable) {
                ((Checkable) callbackFindViewById).setChecked(this.m);
            }
            if (z) {
                Switch r0 = (Switch) callbackFindViewById;
                r0.setTextOn(this.s);
                r0.setTextOff(this.t);
                r0.setOnCheckedChangeListener(this.r);
            }
            l(view.findViewById(R.id.summary));
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, f6c.r(context, com.newleaf.app.android.victor.R.attr.switchPreferenceStyle, R.attr.switchPreferenceStyle));
    }
}
