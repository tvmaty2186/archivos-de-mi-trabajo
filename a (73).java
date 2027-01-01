package io.bidmachine.rendering.internal.adform.video.player.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import defpackage.abc;
import defpackage.c0b;
import defpackage.eyb;
import defpackage.foa;
import defpackage.fyb;
import defpackage.gra;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ppb;
import defpackage.qz0;
import defpackage.rv;
import defpackage.sd4;
import defpackage.ss1;
import defpackage.uq1;
import defpackage.vxb;
import defpackage.vyb;
import defpackage.ws1;
import io.bidmachine.rendering.internal.d;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends vyb {
    public static final uq1 q = abc.b(new ss1("MediaPlayerReleaseProcess").plus(rv.b()).plus(d.f3246i.b()));
    public final Context m;
    public MediaPlayer n;
    public final b o;
    public float p;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class g extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ MediaPlayer c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(MediaPlayer mediaPlayer, Continuation continuation) {
            super(2, continuation);
            this.c = mediaPlayer;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((g) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            g gVar = new g(this.c, continuation);
            gVar.b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            try {
                this.c.reset();
                Unit unit = Unit.a;
            } catch (Throwable unused) {
            }
            try {
                this.c.release();
                Unit unit2 = Unit.a;
            } catch (Throwable unused2) {
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.m = applicationContext;
        this.n = A();
        b bVar = new b(context);
        bVar.setListener(new ppb(this));
        bVar.setMediaPlayer(this.n);
        this.o = bVar;
        this.p = 1.0f;
    }

    public static void B(MediaPlayer mediaPlayer) {
        mediaPlayer.getClass();
        mediaPlayer.setOnPreparedListener(null);
        mediaPlayer.setOnErrorListener(null);
        mediaPlayer.setOnSeekCompleteListener(null);
        mediaPlayer.setOnCompletionListener(null);
        mediaPlayer.setOnVideoSizeChangedListener(null);
        try {
            mediaPlayer.setVolume(0.0f, 0.0f);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
        ki1.C(q, null, null, new g(mediaPlayer, null), 3);
    }

    public final MediaPlayer A() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setLooping(false);
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
        mediaPlayer.setOnPreparedListener(new eyb(this));
        mediaPlayer.setOnErrorListener(new sd4(this, 2));
        mediaPlayer.setOnSeekCompleteListener(new fyb(this));
        mediaPlayer.setOnCompletionListener(new c0b(this, 1));
        return mediaPlayer;
    }

    @Override // defpackage.vyb
    public final long c() {
        return this.n.getCurrentPosition();
    }

    @Override // defpackage.vyb
    public final void e(float f) {
        this.n.setVolume(f, f);
    }

    @Override // defpackage.vyb
    public final void f(long j) {
        this.n.seekTo((int) j);
    }

    @Override // defpackage.vyb
    public final long h() {
        return this.n.getDuration();
    }

    @Override // defpackage.vyb
    public final void k(Uri uri) throws IOException {
        uri.getClass();
        B(this.n);
        MediaPlayer mediaPlayerA = A();
        float f = this.p;
        mediaPlayerA.setVolume(f, f);
        mediaPlayerA.setDataSource(this.m, uri);
        this.o.setMediaPlayer(mediaPlayerA);
        this.n = mediaPlayerA;
    }

    @Override // defpackage.vyb
    public final float m() {
        return this.p;
    }

    @Override // defpackage.vyb
    public final void n(float f) {
        this.p = f;
        e(f);
        i(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vyb
    public final void o() {
        this.f4429h = null;
        io.bidmachine.util.a aVar = this.b;
        aVar.c.set(false);
        aVar.b();
        vxb vxbVar = this.a;
        ((AtomicBoolean) vxbVar.b).set(false);
        gra.a.getClass();
        try {
            if (vxbVar instanceof qz0) {
                ((qz0) vxbVar).a(true);
            }
        } catch (Throwable unused) {
        }
        foa.a.removeCallbacks(vxbVar);
        b bVar = this.o;
        bVar.a(null);
        Surface surface = bVar.d;
        if (surface != null) {
            surface.release();
        }
        bVar.d = null;
        bVar.c = null;
        bVar.a.setSurfaceTextureListener(null);
        B(this.n);
    }

    @Override // defpackage.vyb
    public final boolean p() {
        return this.n.isPlaying();
    }

    @Override // defpackage.vyb
    public final void q() {
        this.n.pause();
    }

    @Override // defpackage.vyb
    public final void r() {
        this.n.start();
    }

    @Override // defpackage.vyb
    public final void s() {
        this.n.prepareAsync();
    }

    @Override // defpackage.vyb
    public final void t() {
        this.n.stop();
    }

    @Override // defpackage.vyb
    public final View u() {
        return this.o;
    }

    @Override // defpackage.vyb
    public final void y() {
        q();
        v();
    }

    @Override // defpackage.vyb
    public final void z() {
        r();
        w();
    }
}
