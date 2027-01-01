package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.SerialBeforeCompleteView;
import io.ktor.http.CookieKt;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yr1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ yr1(boolean z, int i2) {
        this.a = i2;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        boolean z = false;
        boolean z2 = this.b;
        switch (i2) {
            case 0:
                Pair pair = (Pair) obj;
                Set set = CookieKt.a;
                pair.getClass();
                return Boolean.valueOf((z2 && d.y((String) pair.getFirst(), "$", false)) ? false : true);
            case 1:
                if (((Boolean) obj).booleanValue() && z2) {
                    rea.g(R.string.added_to_library);
                }
                return Unit.a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = PlayerRecommendVideoCardView.A;
                if (zBooleanValue && z2) {
                    rea.g(R.string.added_to_library);
                }
                return Unit.a;
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf((z2 && ((pd8) entry.getValue()).w) ? false : true);
            case 4:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i4 = SerialBeforeCompleteView.m;
                if (zBooleanValue2 && z2) {
                    rea.g(R.string.added_to_library);
                }
                return Unit.a;
            default:
                EpisodeEntity episodeEntity = (EpisodeEntity) obj;
                episodeEntity.getClass();
                if (episodeEntity.getViewType() == 1 || (z2 && episodeEntity.getViewType() == 2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
