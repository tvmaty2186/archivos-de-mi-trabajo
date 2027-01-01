package com.aliyun.subtitle;

import com.aliyun.player.IPlayer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SubTitleBase {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum SubtitleType {
        SubtitleTypeUnknown,
        SubtitleTypeAss,
        SubtitleTypeSsa,
        SubtitleTypeVtt,
        SubtitleTypeSrt
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class VideoDimensions {
        public boolean valid = false;
        public int videoDisplayHeight;
        public int videoDisplayWidth;
        public int videoHeight;
        public int videoWidth;
    }

    public static VideoDimensions getVideoDimensionsWhenRenderChanged(int i2, int i3, int i4, int i5, IPlayer.ScaleMode scaleMode) {
        VideoDimensions videoDimensions = new VideoDimensions();
        if (i2 != 0 && i3 != 0 && i4 != 0 && i5 != 0) {
            if (scaleMode != IPlayer.ScaleMode.SCALE_TO_FILL && scaleMode != IPlayer.ScaleMode.SCALE_ASPECT_FILL) {
                int i6 = i2 * i5;
                int i7 = i4 * i3;
                if (i6 < i7) {
                    i4 = (int) (((i5 * 1.0f) * i2) / i3);
                } else if (i6 > i7) {
                    i5 = (int) (((i4 * 1.0f) * i3) / i2);
                }
            }
            videoDimensions.valid = true;
            videoDimensions.videoWidth = i2;
            videoDimensions.videoHeight = i3;
            videoDimensions.videoDisplayWidth = i4;
            videoDimensions.videoDisplayHeight = i5;
        }
        return videoDimensions;
    }
}
