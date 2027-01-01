package defpackage;

import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class tf1 extends ju1 {
    public final /* synthetic */ int g;

    public /* synthetic */ tf1(int i2) {
        this.g = i2;
    }

    @Override // defpackage.ju1
    public final boolean e(Object obj, Object obj2) {
        switch (this.g) {
            case 0:
                return ((ed0) obj2).a((ed0) obj);
            case 1:
                return Intrinsics.b(((EpisodeEntity) obj).getVideo_pic(), ((EpisodeEntity) obj2).getVideo_pic());
            case 2:
                return Intrinsics.b(((BaseEpisodeEntity) obj).getVideo_pic(), ((BaseEpisodeEntity) obj2).getVideo_pic());
            default:
                return ((tf0) obj2).a((tf0) obj);
        }
    }

    @Override // defpackage.ju1
    public final boolean f(Object obj, Object obj2) {
        switch (this.g) {
            case 0:
                return ((ed0) obj2).b((ed0) obj);
            case 1:
                return Intrinsics.b(((EpisodeEntity) obj).getChapter_id(), ((EpisodeEntity) obj2).getChapter_id());
            case 2:
                return Intrinsics.b(((BaseEpisodeEntity) obj).getChapter_id(), ((BaseEpisodeEntity) obj2).getChapter_id());
            default:
                return ((tf0) obj2).b((tf0) obj);
        }
    }

    @Override // defpackage.ju1
    public final Object w(Object obj, Object obj2) {
        switch (this.g) {
            case 0:
                return ((ed0) obj2).c((ed0) obj);
            case 1:
                return ((EpisodeEntity) obj2).getVideo_pic();
            case 2:
                return ((BaseEpisodeEntity) obj2).getVideo_pic();
            default:
                return ((tf0) obj2).c((tf0) obj);
        }
    }
}
