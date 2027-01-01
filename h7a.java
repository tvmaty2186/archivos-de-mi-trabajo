package defpackage;

import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h7a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ TagRecommendFragment b;

    public /* synthetic */ h7a(TagRecommendFragment tagRecommendFragment, int i2) {
        this.a = i2;
        this.b = tagRecommendFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        TagRecommendFragment tagRecommendFragment = this.b;
        switch (i2) {
            case 0:
                ((a) tagRecommendFragment.l()).j(tagRecommendFragment.k, tagRecommendFragment.v());
                return Unit.a;
            default:
                Fragment fragmentRequireParentFragment = tagRecommendFragment.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
        }
    }
}
