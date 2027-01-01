package defpackage;

import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dta implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UnlockControlHelpView b;
    public final /* synthetic */ h c;

    public /* synthetic */ dta(h hVar, UnlockControlHelpView unlockControlHelpView) {
        this.a = 0;
        this.c = hVar;
        this.b = unlockControlHelpView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        h hVar = this.c;
        UnlockControlHelpView unlockControlHelpView = this.b;
        switch (i2) {
            case 0:
                int i3 = UnlockControlHelpView.q;
                EpisodeEntity episodeEntity = hVar.F;
                if (episodeEntity != null) {
                    unlockControlHelpView.A(episodeEntity);
                }
                return Unit.a;
            case 1:
                int i4 = UnlockControlHelpView.q;
                return Boolean.valueOf(unlockControlHelpView.F(hVar));
            default:
                int i5 = UnlockControlHelpView.q;
                unlockControlHelpView.f(false, hVar, new ita(unlockControlHelpView, hVar));
                return Unit.a;
        }
    }

    public /* synthetic */ dta(UnlockControlHelpView unlockControlHelpView, h hVar, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
        this.c = hVar;
    }
}
