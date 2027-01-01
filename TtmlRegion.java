package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class TtmlRegion {
    public final String id;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final float textSize;
    public final int textSizeType;
    public final float width;

    public TtmlRegion(String str, float f, float f2, int i2, int i3, float f3, int i4, float f4) {
        this.id = str;
        this.position = f;
        this.line = f2;
        this.lineType = i2;
        this.lineAnchor = i3;
        this.width = f3;
        this.textSizeType = i4;
        this.textSize = f4;
    }

    public TtmlRegion(String str) {
        this(str, Float.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }
}
