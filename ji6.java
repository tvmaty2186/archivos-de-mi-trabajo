package defpackage;

import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ji6 implements up1 {
    public final MergePaths$MergePathsMode a;
    public final boolean b;

    public ji6(String str, MergePaths$MergePathsMode mergePaths$MergePathsMode, boolean z) {
        this.a = mergePaths$MergePathsMode;
        this.b = z;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        if (((HashSet) bVar.o.b).contains(LottieFeatureFlag.MergePathsApi19)) {
            return new li6(this);
        }
        dz5.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.a + '}';
    }
}
