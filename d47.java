package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d47 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewPlayerPanelView b;

    public /* synthetic */ d47(NewPlayerPanelView newPlayerPanelView, int i2) {
        this.a = i2;
        this.b = newPlayerPanelView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        NewPlayerPanelView newPlayerPanelView = this.b;
        switch (i2) {
            case 0:
                NewPlayerPanelView.B(newPlayerPanelView);
                break;
            default:
                NewPlayerPanelView.B(newPlayerPanelView);
                break;
        }
    }
}
