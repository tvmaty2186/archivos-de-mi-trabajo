package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hy9 {
    public final Context a;
    public final Handler b;
    public final mf3 c;
    public final AudioManager d;
    public au e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2974h;

    public hy9(Context context, Handler handler, mf3 mf3Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = handler;
        this.c = mf3Var;
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
        jna.i(audioManager);
        this.d = audioManager;
        this.f = 3;
        this.g = b(audioManager, 3);
        int i2 = this.f;
        this.f2974h = iya.a >= 23 ? audioManager.isStreamMute(i2) : b(audioManager, i2) == 0;
        au auVar = new au(this, 5);
        try {
            iya.C(applicationContext, auVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.e = auVar;
        } catch (RuntimeException e) {
            hw6.v0("Error registering stream volume receiver", e);
        }
    }

    public static int b(AudioManager audioManager, int i2) {
        try {
            return audioManager.getStreamVolume(i2);
        } catch (RuntimeException e) {
            hw6.v0("Could not retrieve stream volume for stream type " + i2, e);
            return audioManager.getStreamMaxVolume(i2);
        }
    }

    public final int a() {
        if (iya.a >= 28) {
            return this.d.getStreamMinVolume(this.f);
        }
        return 0;
    }

    public final void c() {
        boolean zIsStreamMute;
        int i2 = this.f;
        AudioManager audioManager = this.d;
        int iB = b(audioManager, i2);
        int i3 = this.f;
        if (iya.a >= 23) {
            zIsStreamMute = audioManager.isStreamMute(i3);
        } else {
            zIsStreamMute = b(audioManager, i3) == 0;
        }
        if (this.g == iB && this.f2974h == zIsStreamMute) {
            return;
        }
        this.g = iB;
        this.f2974h = zIsStreamMute;
        this.c.a.l.d(30, new kf3(iB, zIsStreamMute));
    }
}
