package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RtlHardcoded"})
public enum ViewPosition {
    TopLeft(51),
    TopCenter(49),
    TopRight(53),
    Center(17),
    BottomLeft(83),
    BottomCenter(81),
    BottomRight(85);

    private final int a;

    ViewPosition(int i2) {
        this.a = i2;
    }

    @NonNull
    public static ViewPosition fromJsString(@Nullable String str, @NonNull ViewPosition viewPosition) {
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str) {
                case "center":
                    return Center;
                case "top-right":
                    return TopRight;
                case "top-left":
                    return TopLeft;
                case "bottom-left":
                    return BottomLeft;
                case "bottom-right":
                    return BottomRight;
                case "bottom-center":
                    return BottomCenter;
                case "top-center":
                    return TopCenter;
            }
        }
        return viewPosition;
    }

    public int getGravity() {
        return this.a;
    }

    @NonNull
    public static ViewPosition fromJsString(@Nullable String str) {
        return fromJsString(str, TopRight);
    }
}
