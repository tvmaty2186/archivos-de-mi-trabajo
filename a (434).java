package com.newleaf.app.android.victor.interackPlayer.bgm;

import android.animation.ValueAnimator;
import android.media.MediaPlayer;
import defpackage.gb6;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends MediaPlayer {
    public float a = 0.1f;
    public final gb6 b = new gb6();
    public boolean c;

    @Override // android.media.MediaPlayer
    public final boolean isPlaying() {
        if (this.c) {
            return false;
        }
        return super.isPlaying();
    }

    @Override // android.media.MediaPlayer
    public final void release() {
        ValueAnimator valueAnimator = (ValueAnimator) this.b.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new BgmPlayer$release$1(this, null));
    }
}
