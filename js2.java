package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class js2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverSeriesCombineFragment b;

    public /* synthetic */ js2(DiscoverSeriesCombineFragment discoverSeriesCombineFragment, int i2) {
        this.a = i2;
        this.b = discoverSeriesCombineFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DiscoverSeriesCombineFragment discoverSeriesCombineFragment = this.b;
        switch (i2) {
            case 0:
                c.S(lt8.a, "main_scene", "create_watchlist_entry", null, null, null, ((g) discoverSeriesCombineFragment.l()).G, 92);
                int i3 = UgcPlaylistPublishActivity.E;
                Context contextRequireContext = discoverSeriesCombineFragment.requireContext();
                contextRequireContext.getClass();
                k53.r(contextRequireContext, "discover", 0, null);
                break;
            default:
                discoverSeriesCombineFragment.J(RefreshScene.OTHER);
                break;
        }
        return Unit.a;
    }
}
