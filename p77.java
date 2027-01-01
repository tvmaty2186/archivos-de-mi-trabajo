package defpackage;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p77 {
    public static AudioAttributes a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    public static AudioAttributes.Builder b() {
        return new AudioAttributes.Builder();
    }

    public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i2) {
        return builder.setContentType(i2);
    }

    public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i2) {
        return builder.setLegacyStreamType(i2);
    }

    public static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i2) {
        return builder.setUsage(i2);
    }
}
