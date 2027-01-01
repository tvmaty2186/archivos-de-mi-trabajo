package defpackage;

import android.widget.CompoundButton;
import androidx.preference.CheckBoxPreference;
import androidx.preference.SwitchPreference;
import androidx.preference.SwitchPreferenceCompat;
import androidx.preference.TwoStatePreference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x51 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ TwoStatePreference b;

    public /* synthetic */ x51(TwoStatePreference twoStatePreference, int i2) {
        this.a = i2;
        this.b = twoStatePreference;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.a;
        TwoStatePreference twoStatePreference = this.b;
        switch (i2) {
            case 0:
                ((CheckBoxPreference) twoStatePreference).k(z);
                break;
            case 1:
                ((SwitchPreference) twoStatePreference).k(z);
                break;
            default:
                ((SwitchPreferenceCompat) twoStatePreference).k(z);
                break;
        }
    }
}
