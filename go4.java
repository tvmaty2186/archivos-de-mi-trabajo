package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.view.TextureView;
import android.view.ViewGroup;
import com.crazymaple.common.base.AppConfig;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class go4 {
    public final Context a;
    public final ViewGroup b;
    public final ContentProgressProvider c;
    public final ah6 d;
    public final q57 e;
    public long f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public pz2 f2877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaPlayer f2878i;
    public final TextureView j;
    public to4 k;
    public final no4 l;

    public go4(Context context, ViewGroup viewGroup, ContentProgressProvider contentProgressProvider, ah6 ah6Var) {
        context.getClass();
        contentProgressProvider.getClass();
        this.a = context;
        this.b = viewGroup;
        this.c = contentProgressProvider;
        this.d = ah6Var;
        q57 q57Var = new q57(11);
        this.e = q57Var;
        this.g = a.b(new qy3(29));
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f2878i = mediaPlayer;
        TextureView textureView = new TextureView(viewGroup.getContext());
        this.j = textureView;
        textureView.setSurfaceTextureListener(new si(this, 3));
        mediaPlayer.setOnVideoSizeChangedListener(new do4(this, 0));
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        this.l = new no4(mediaPlayer, (AudioManager) systemService, viewGroup, new fo4(this), q57Var);
    }

    public final void a() {
        to4 to4Var = this.k;
        if (to4Var != null) {
            to4Var.f();
        }
        to4 to4Var2 = this.k;
        if (to4Var2 != null) {
            AdsManager adsManager = to4Var2.f4217h;
            if (adsManager != null) {
                adsManager.destroy();
            }
            to4Var2.f4217h = null;
            AdsLoader adsLoader = to4Var2.g;
            if (adsLoader != null) {
                adsLoader.release();
            }
            to4Var2.l = false;
        }
        this.k = null;
        this.l.B0(false);
        try {
            this.f2878i.release();
        } catch (Exception unused) {
        }
        pz2 pz2Var = this.f2877h;
        if (pz2Var != null) {
            ((kl3) this.g.getValue()).getClass();
            kl3.a(pz2Var);
            this.f2877h = null;
        }
        ex0.a(tv.x(AppConfig.INSTANCE.getApplication()));
    }

    public final void b() {
        to4 to4Var = this.k;
        if (to4Var != null) {
            to4Var.b();
        }
        this.k = null;
    }

    public final void c() {
        no4 no4Var = this.l;
        ro4 ro4Var = no4Var.l;
        ArrayList arrayList = no4Var.m;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((VideoAdPlayer.VideoAdPlayerCallback) obj).onContentComplete();
        }
    }
}
