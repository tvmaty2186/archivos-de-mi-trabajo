package defpackage;

import android.widget.CompoundButton;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.newleaf.app.android.victor.view.DeleteLibraryView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class me2 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a = 1;

    public /* synthetic */ me2() {
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.a) {
            case 0:
                int i2 = DeleteLibraryView.u;
                compoundButton.getClass();
                break;
            default:
                ReactSwitchManager.ON_CHECKED_CHANGE_LISTENER$lambda$2(compoundButton, z);
                break;
        }
    }

    public /* synthetic */ me2(DeleteLibraryView deleteLibraryView) {
    }
}
