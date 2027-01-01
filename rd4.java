package defpackage;

import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import com.newleaf.app.android.victor.hall.a;
import com.newleaf.app.android.victor.hall.b;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rd4 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ b b;
    public final /* synthetic */ pq2 c;
    public final /* synthetic */ ExoTextureView d;
    public final /* synthetic */ Uri e;
    public final /* synthetic */ oq2 f;

    public rd4(View view, b bVar, pq2 pq2Var, ExoTextureView exoTextureView, Uri uri, oq2 oq2Var) {
        this.a = view;
        this.b = bVar;
        this.c = pq2Var;
        this.d = exoTextureView;
        this.e = uri;
        this.f = oq2Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Uri uri = this.e;
        this.a.removeOnAttachStateChangeListener(this);
        b bVar = this.b;
        MediaPlayer mediaPlayer = bVar.b;
        pq2 pq2Var = this.c;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            if (Intrinsics.b(bVar.c, view)) {
                return;
            }
            MediaPlayer mediaPlayer2 = bVar.b;
            pq2Var.invoke(mediaPlayer2 != null ? Long.valueOf(mediaPlayer2.getCurrentPosition()) : null);
            bVar.a(false);
            ExoTextureView exoTextureView = bVar.c;
            if (exoTextureView != null) {
                exoTextureView.setVisibility(8);
            }
        }
        view.getClass();
        bVar.c = (ExoTextureView) view;
        view.setVisibility(0);
        if (view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new ud4(view, bVar, pq2Var, 0));
        } else {
            if (Intrinsics.b(bVar.c, view)) {
                MediaPlayer mediaPlayer3 = bVar.b;
                if (mediaPlayer3 != null && mediaPlayer3.isPlaying()) {
                    MediaPlayer mediaPlayer4 = bVar.b;
                    pq2Var.invoke(mediaPlayer4 != null ? Long.valueOf(mediaPlayer4.getCurrentPosition()) : null);
                }
                bVar.a(false);
            }
            view.setVisibility(8);
        }
        MediaPlayer mediaPlayer5 = new MediaPlayer();
        bVar.b = mediaPlayer5;
        mediaPlayer5.setVolume(0.0f, 0.0f);
        MediaPlayer mediaPlayer6 = bVar.b;
        mediaPlayer6.getClass();
        si siVar = new si(mediaPlayer6, 2);
        ExoTextureView exoTextureView2 = this.d;
        exoTextureView2.setSurfaceTextureListener(siVar);
        MediaPlayer mediaPlayer7 = bVar.b;
        mediaPlayer7.getClass();
        mediaPlayer7.setLooping(true);
        MediaPlayer mediaPlayer8 = bVar.b;
        mediaPlayer8.getClass();
        mediaPlayer8.setOnErrorListener(new sd4(bVar, 0));
        MediaPlayer mediaPlayer9 = bVar.b;
        mediaPlayer9.getClass();
        mediaPlayer9.setOnCompletionListener(td4.a);
        MediaPlayer mediaPlayer10 = bVar.b;
        mediaPlayer10.getClass();
        mediaPlayer10.setOnPreparedListener(new a(bVar, exoTextureView2, this.f));
        try {
            MediaPlayer mediaPlayer11 = bVar.b;
            mediaPlayer11.getClass();
            mediaPlayer11.setDataSource(uri.toString());
            MediaPlayer mediaPlayer12 = bVar.b;
            mediaPlayer12.getClass();
            mediaPlayer12.prepareAsync();
        } catch (Exception e) {
            yz0.n(e, "setDataSource or prepareAsync error : ", "HallAutoPlayerHelper");
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
