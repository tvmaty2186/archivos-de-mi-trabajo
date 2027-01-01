package com.newleaf.app.android.victor.hall;

import android.media.MediaPlayer;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import defpackage.ki1;
import defpackage.oq2;
import defpackage.sr2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ b a;
    public final /* synthetic */ ExoTextureView b;
    public final /* synthetic */ oq2 c;

    public a(b bVar, ExoTextureView exoTextureView, oq2 oq2Var) {
        this.a = bVar;
        this.b = exoTextureView;
        this.c = oq2Var;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        b bVar = this.a;
        MediaPlayer mediaPlayer2 = bVar.b;
        int videoWidth = mediaPlayer2 != null ? mediaPlayer2.getVideoWidth() : -1;
        MediaPlayer mediaPlayer3 = bVar.b;
        int videoHeight = mediaPlayer3 != null ? mediaPlayer3.getVideoHeight() : -1;
        if (videoWidth != -1 && videoHeight != -1) {
            ExoTextureView exoTextureView = this.b;
            exoTextureView.setResizeMode(4);
            exoTextureView.a(videoWidth, videoHeight);
        }
        ki1.C(androidx.lifecycle.b.a(bVar.a), null, null, new HallAutoPlayerHelper$withResumed$1(bVar, new sr2(2, bVar, this.c), null), 3);
    }
}
