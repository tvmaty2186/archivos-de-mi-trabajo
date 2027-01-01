package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ma3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EpisodePlayerActivity b;

    public /* synthetic */ ma3(EpisodePlayerActivity episodePlayerActivity, int i2) {
        this.a = i2;
        this.b = episodePlayerActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        EpisodePlayerActivity episodePlayerActivity = this.b;
        switch (i2) {
            case 0:
                Boolean bool = episodePlayerActivity.X;
                boolean z = ((n07) obj).b;
                if (!Intrinsics.b(bool, Boolean.valueOf(z))) {
                    episodePlayerActivity.X = Boolean.valueOf(z);
                    if (z) {
                        rv.S("PlayEpisode", "[Network] EpisodePlay NetWork Connected");
                    } else {
                        rea.g(R.string.no_network_check_network);
                        rv.C("PlayEpisode", "[Network] EpisodePlay NetWork DisConnected");
                    }
                }
                break;
            case 1:
                ((Boolean) obj).getClass();
                Regex regex = EpisodePlayerActivity.c0;
                episodePlayerActivity.Q();
                break;
            case 2:
                ((Boolean) obj).getClass();
                Regex regex2 = EpisodePlayerActivity.c0;
                episodePlayerActivity.finish();
                break;
            case 3:
                ((Boolean) obj).getClass();
                Regex regex3 = EpisodePlayerActivity.c0;
                episodePlayerActivity.finish();
                break;
            case 4:
                ((Boolean) obj).getClass();
                Regex regex4 = EpisodePlayerActivity.c0;
                episodePlayerActivity.Q();
                break;
            case 5:
                Regex regex5 = EpisodePlayerActivity.c0;
                episodePlayerActivity.N().dismiss();
                episodePlayerActivity.T();
                break;
            default:
                Regex regex6 = EpisodePlayerActivity.c0;
                ((vd7) obj).getClass();
                episodePlayerActivity.M();
                break;
        }
        return Unit.a;
    }
}
