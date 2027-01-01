package com.newleaf.app.android.victor.hall;

import android.media.MediaPlayer;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import defpackage.ds5;
import defpackage.wc;
import defpackage.yz0;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public final ds5 a;
    public MediaPlayer b;
    public ExoTextureView c;

    public b(ds5 ds5Var) {
        ds5Var.getClass();
        this.a = ds5Var;
        ds5Var.getLifecycle().a(new wc(this, 4));
    }

    public final boolean a(boolean z) {
        MediaPlayer mediaPlayer = this.b;
        boolean z2 = mediaPlayer != null;
        if (mediaPlayer != null) {
            try {
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, null, null, new HallAutoPlayerHelper$releasePlayer$2$1(mediaPlayer, null));
            } catch (Exception e) {
                yz0.n(e, "release error ", "HallAutoPlayerHelper");
                return z2;
            }
        }
        this.b = null;
        if (z) {
            this.c = null;
        }
        return z2;
    }
}
