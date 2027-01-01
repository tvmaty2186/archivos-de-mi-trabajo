package defpackage;

import com.opensource.svgaplayer.proto.AudioEntity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o29 {
    public final int a;
    public final int b;
    public Integer c;
    public Integer d;

    public o29(AudioEntity audioEntity) {
        Integer num = audioEntity.startFrame;
        this.a = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.endFrame;
        this.b = num2 != null ? num2.intValue() : 0;
    }
}
