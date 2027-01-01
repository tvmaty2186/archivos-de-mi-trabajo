package com.newleaf.app.android.victor.view;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/view/ImageLoadState;", "", "EMPTY", "LOADING", "READY", "FAILED", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ImageLoadState {
    public static final ImageLoadState EMPTY;
    public static final ImageLoadState FAILED;
    public static final ImageLoadState LOADING;
    public static final ImageLoadState READY;
    public static final /* synthetic */ ImageLoadState[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        ImageLoadState imageLoadState = new ImageLoadState("EMPTY", 0);
        EMPTY = imageLoadState;
        ImageLoadState imageLoadState2 = new ImageLoadState("LOADING", 1);
        LOADING = imageLoadState2;
        ImageLoadState imageLoadState3 = new ImageLoadState("READY", 2);
        READY = imageLoadState3;
        ImageLoadState imageLoadState4 = new ImageLoadState("FAILED", 3);
        FAILED = imageLoadState4;
        ImageLoadState[] imageLoadStateArr = {imageLoadState, imageLoadState2, imageLoadState3, imageLoadState4};
        a = imageLoadStateArr;
        b = kotlin.enums.a.a(imageLoadStateArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static ImageLoadState valueOf(String str) {
        return (ImageLoadState) Enum.valueOf(ImageLoadState.class, str);
    }

    public static ImageLoadState[] values() {
        return (ImageLoadState[]) a.clone();
    }
}
