package defpackage;

import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jta implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ UnlockControlHelpView c;
    public final /* synthetic */ EpisodeEntity d;

    public /* synthetic */ jta(UnlockControlHelpView unlockControlHelpView, EpisodeEntity episodeEntity, boolean z) {
        this.c = unlockControlHelpView;
        this.d = episodeEntity;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        EpisodeEntity episodeEntity = this.d;
        UnlockControlHelpView unlockControlHelpView = this.c;
        boolean z = this.b;
        Boolean bool = (Boolean) obj;
        switch (i2) {
            case 0:
                UnlockControlHelpView.t(unlockControlHelpView, episodeEntity, z, bool.booleanValue(), 4);
                break;
            default:
                bool.getClass();
                if (z) {
                    UnlockControlHelpView.t(unlockControlHelpView, episodeEntity, false, false, 14);
                } else {
                    int i3 = UnlockControlHelpView.q;
                    unlockControlHelpView.z(episodeEntity, false);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jta(boolean z, UnlockControlHelpView unlockControlHelpView, EpisodeEntity episodeEntity) {
        this.b = z;
        this.c = unlockControlHelpView;
        this.d = episodeEntity;
    }
}
