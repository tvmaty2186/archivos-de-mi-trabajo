package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nta implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ UnlockControlHelpView b;
    public final /* synthetic */ EpisodeEntity c;

    public /* synthetic */ nta(UnlockControlHelpView unlockControlHelpView, EpisodeEntity episodeEntity, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
        this.c = episodeEntity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        EpisodeEntity episodeEntity = this.c;
        UnlockControlHelpView unlockControlHelpView = this.b;
        switch (i2) {
            case 0:
                int i3 = UnlockControlHelpView.q;
                unlockControlHelpView.E(episodeEntity, true, false);
                break;
            case 1:
                int i4 = UnlockControlHelpView.q;
                unlockControlHelpView.E(episodeEntity, true, false);
                break;
            default:
                int i5 = UnlockControlHelpView.q;
                unlockControlHelpView.E(episodeEntity, true, false);
                break;
        }
    }
}
