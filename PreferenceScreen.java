package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.newleaf.app.android.victor.R;
import defpackage.f6c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, f6c.r(context, R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle));
    }

    @Override // androidx.preference.Preference
    public final void f() {
        if (this.f == null && this.m.size() != 0) {
            throw null;
        }
    }
}
