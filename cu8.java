package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class cu8 {
    public static final int a = r32.m() / 1000;
    public static final long b = r32.y() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    public static final int c = r32.f();
    public static final String d;

    static {
        d = r32.f == null ? "" : r32.f;
    }

    public static String a() {
        return d;
    }

    public static int b() {
        return a;
    }

    public static int c() {
        return c;
    }

    public static long d() {
        return b;
    }
}
