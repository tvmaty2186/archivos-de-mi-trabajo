package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.profile.preference.DiscoverPreferenceDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hr2 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverPreferenceDialog b;

    public /* synthetic */ hr2(DiscoverPreferenceDialog discoverPreferenceDialog, int i2) {
        this.a = i2;
        this.b = discoverPreferenceDialog;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.a;
        DiscoverPreferenceDialog discoverPreferenceDialog = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                discoverPreferenceDialog.x();
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                discoverPreferenceDialog.x();
                break;
        }
    }
}
