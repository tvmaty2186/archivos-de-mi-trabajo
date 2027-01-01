package defpackage;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.preference.SeekBarPreference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j99 implements View.OnKeyListener {
    public final /* synthetic */ SeekBarPreference a;

    public j99(SeekBarPreference seekBarPreference) {
        this.a = seekBarPreference;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && ((this.a.r || (i2 != 21 && i2 != 22)) && i2 != 23 && i2 != 66)) {
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
        }
        return false;
    }
}
