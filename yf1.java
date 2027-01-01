package defpackage;

import com.crazymaple.reelshort.comic.read.adapter.ComicListAdapter$PayloadType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class yf1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ComicListAdapter$PayloadType.values().length];
        try {
            iArr[ComicListAdapter$PayloadType.LOAD_IMAGE_NETWORK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ComicListAdapter$PayloadType.STATUS_CHANGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ComicListAdapter$PayloadType.SET_AUTO_UNLOCK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ComicListAdapter$PayloadType.UPDATE_UNLOCK_PANEL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
