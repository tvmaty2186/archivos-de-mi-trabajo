package defpackage;

import android.media.SoundPool;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class dq9 implements SoundPool.OnLoadCompleteListener {
    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i2, int i3) {
        if (i3 == 0) {
            soundPool.play(i2, 1.0f, 1.0f, 0, 0, 1.0f);
        } else {
            eq9.b.entrySet().removeIf(new ob1(4, new vd(i2, 3)));
        }
    }
}
