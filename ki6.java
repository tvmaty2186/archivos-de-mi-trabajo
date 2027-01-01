package defpackage;

import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class ki6 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[MergePaths$MergePathsMode.values().length];
        a = iArr;
        try {
            iArr[MergePaths$MergePathsMode.MERGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[MergePaths$MergePathsMode.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[MergePaths$MergePathsMode.SUBTRACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[MergePaths$MergePathsMode.INTERSECT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[MergePaths$MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
