package defpackage;

import com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j7a extends x3 {
    public final /* synthetic */ TagRecommendFragment c;
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7a(TagRecommendFragment tagRecommendFragment, int i2) {
        super(5, false);
        this.c = tagRecommendFragment;
        this.d = i2;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        if (((a) this.c.l()).f2205h.get(i2) instanceof o57) {
            return this.d;
        }
        return 1;
    }
}
