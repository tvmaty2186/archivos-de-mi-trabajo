package com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[PlaylistCreatorStudioViewModel.RefreshType.values().length];
        try {
            iArr[PlaylistCreatorStudioViewModel.RefreshType.PULL_DOWN_REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PlaylistCreatorStudioViewModel.RefreshType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PlaylistCreatorStudioViewModel.RefreshType.STANDARD_REFRESH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PlaylistCreatorStudioViewModel.RefreshType.SILENT_REFRESH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
