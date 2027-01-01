package defpackage;

import com.crazymaple.reelshort.novel.read.adpter.NovelListAdapter$PayloadType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class x97 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[NovelListAdapter$PayloadType.values().length];
        try {
            iArr[NovelListAdapter$PayloadType.UPDATE_CONTENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NovelListAdapter$PayloadType.SET_AUTO_UNLOCK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NovelListAdapter$PayloadType.STATUS_CHANGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[NovelListAdapter$PayloadType.UPDATE_UNLOCK_PANEL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
