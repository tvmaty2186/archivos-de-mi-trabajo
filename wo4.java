package defpackage;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.crazymaple.common.base.AppConfig;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.a;
import kotlin.random.Random;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wo4 {
    public static final Lazy r = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new uo4(0));
    public boolean a;
    public pz2 c;
    public ConstraintLayout d;
    public ViewGroup e;
    public ContentProgressProvider f;
    public iw7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextureView f4506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaPlayer f4507i;
    public to4 j;
    public int k;
    public long l;
    public BaseEpisodeEntity m;
    public final s57 o;
    public final jx1 p;
    public final jo4 q;
    public final Lazy b = a.b(new uo4(1));
    public String n = "";

    public wo4() {
        s57 s57Var = new s57(11);
        this.o = s57Var;
        this.p = new jx1(this, 25);
        Object systemService = AppConfig.INSTANCE.getApplication().getSystemService("audio");
        systemService.getClass();
        jo4 jo4Var = new jo4(null, (AudioManager) systemService, null, new opb(this, 29), s57Var);
        jo4Var.z0();
        this.q = jo4Var;
    }

    public static void a(TextureView textureView, int i2, int i3) {
        textureView.getClass();
        float f = i2;
        float fI = f / z69.i();
        float f2 = i3;
        float fH = f2 / (z69.h() - goa.e(64.0f));
        if (fI < fH) {
            fI = fH;
        }
        int iCeil = (int) Math.ceil(f / fI);
        int iCeil2 = (int) Math.ceil(f2 / fI);
        ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new ConstraintLayout.LayoutParams(iCeil, iCeil2);
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = iCeil;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = iCeil2;
        layoutParams2.F = 0.5f;
        layoutParams2.E = 0.5f;
        layoutParams2.t = 0;
        layoutParams2.v = 0;
        layoutParams2.f198i = 0;
        layoutParams2.l = 0;
        textureView.setLayoutParams(layoutParams2);
    }

    public static String e(long j, String str) {
        str.getClass();
        return d.u(d.u(str, "&correlator=", "&correlator=" + Random.Default.nextInt(10000), false), "&vid_d=", y02.i(j, "&vid_d="), false);
    }

    public static void h(wo4 wo4Var, Context context, EpisodeEntity episodeEntity, String str, int i2) {
        Context context2;
        boolean z = (i2 & 2) == 0;
        EpisodeEntity episodeEntity2 = (i2 & 4) != 0 ? null : episodeEntity;
        String str2 = (i2 & 8) != 0 ? "" : str;
        wo4Var.getClass();
        context.getClass();
        str2.getClass();
        if (xxa.a.p0() || wo4Var.a) {
            return;
        }
        to4 to4Var = wo4Var.j;
        if ((to4Var == null || !to4Var.l) && wo4Var.c == null) {
            kl3 kl3VarF = wo4Var.f();
            pz2 pz2Var = wo4Var.c;
            if (pz2Var != null) {
                kl3VarF.getClass();
                if (l8c.f3547i == null) {
                    AppConfig.INSTANCE.getApplication().getApplicationContext().getClass();
                }
                ny2 ny2Var = fd7.c().a;
                synchronized (ny2Var) {
                    ArrayList arrayList = ny2Var.d;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            ArrayList arrayList2 = ny2Var.c;
                            int size2 = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    break;
                                }
                                Object obj = arrayList2.get(i4);
                                i4++;
                                iy2 iy2Var = (iy2) obj;
                                if (!iy2Var.f && iy2Var.b.equals(pz2Var)) {
                                    return;
                                }
                            }
                        } else {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            iy2 iy2Var2 = (iy2) obj2;
                            if (!iy2Var2.f && iy2Var2.b.equals(pz2Var)) {
                                return;
                            }
                        }
                    }
                }
            } else {
                kl3VarF.getClass();
            }
            if (ji1.w(context)) {
                wo4Var.m = episodeEntity2;
                wo4Var.n = str2;
                wo4Var.a = false;
                String pre_ad_url = k.k.r().getPre_ad_url();
                if (pre_ad_url == null || pre_ad_url.length() == 0) {
                    iw7 iw7Var = wo4Var.g;
                    if (iw7Var != null) {
                        iw7Var.x(0.0f, true);
                        return;
                    }
                    return;
                }
                String strE = e(3600L, pre_ad_url);
                if (!z) {
                    wo4Var.k = 0;
                }
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler != null) {
                    mainHandler.removeCallbacksAndMessages(wo4Var.p);
                }
                to4 to4Var2 = wo4Var.j;
                if (to4Var2 != null) {
                    to4Var2.b();
                }
                ConstraintLayout constraintLayout = wo4Var.d;
                if ((constraintLayout != null ? constraintLayout.getParent() : null) != null) {
                    ConstraintLayout constraintLayout2 = wo4Var.d;
                    ViewParent parent = constraintLayout2 != null ? constraintLayout2.getParent() : null;
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(wo4Var.d);
                    }
                }
                wo4Var.j = null;
                wo4Var.e = null;
                wo4Var.f = null;
                wo4Var.g = null;
                try {
                    MediaPlayer mediaPlayer = wo4Var.f4507i;
                    if (mediaPlayer != null) {
                        mediaPlayer.release();
                    }
                } catch (Exception unused) {
                }
                wo4Var.f4507i = null;
                wo4Var.f4506h = null;
                wo4Var.d = null;
                pz2 pz2Var2 = wo4Var.c;
                if (pz2Var2 != null) {
                    wo4Var.f().getClass();
                    kl3.a(pz2Var2);
                    wo4Var.c = null;
                }
                if (wo4Var.d == null) {
                    context2 = context;
                    wo4Var.d = new ConstraintLayout(new MutableContextWrapper(context2));
                } else {
                    context2 = context;
                }
                ConstraintLayout constraintLayout3 = wo4Var.d;
                constraintLayout3.getClass();
                String strS = r32.s();
                if (strS.equals("in")) {
                    strS = "id";
                }
                String str3 = strS;
                ContentProgressProvider kd4Var = wo4Var.f;
                if (kd4Var == null) {
                    kd4Var = new kd4(9);
                }
                to4 to4Var3 = new to4(context2, constraintLayout3, str3, kd4Var, wo4Var.q, new wt9(wo4Var, 27), wo4Var.o, false, 20005);
                wo4Var.j = to4Var3;
                jo4 jo4Var = wo4Var.q;
                jo4Var.B = episodeEntity2;
                to4Var3.m = episodeEntity2;
                jo4Var.C = str2;
                to4Var3.n = str2;
                to4Var3.c(strE);
                wo4Var.l = System.currentTimeMillis();
            }
        }
    }

    public final void b() {
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.removeCallbacksAndMessages(this.p);
        }
        to4 to4Var = this.j;
        if (to4Var != null) {
            to4Var.f();
        }
        to4 to4Var2 = this.j;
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
        this.j = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.m = null;
        this.n = "";
        jo4 jo4Var = this.q;
        jo4Var.B0(false);
        jo4Var.f3738h = null;
        jo4Var.j = null;
        try {
            MediaPlayer mediaPlayer = this.f4507i;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Exception unused) {
        }
        this.f4507i = null;
        this.a = false;
        ConstraintLayout constraintLayout = this.d;
        if ((constraintLayout != null ? constraintLayout.getParent() : null) != null) {
            ConstraintLayout constraintLayout2 = this.d;
            ViewParent parent = constraintLayout2 != null ? constraintLayout2.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.d);
            }
        }
        this.d = null;
        pz2 pz2Var = this.c;
        if (pz2Var != null) {
            f().getClass();
            kl3.a(pz2Var);
            this.c = null;
        }
    }

    public final void c() {
        Handler mainHandler;
        b();
        if (!os6.a.h() || this.k > 3 || (mainHandler = AppConfig.INSTANCE.getMainHandler()) == null) {
            return;
        }
        mainHandler.postDelayed(new oc(15, this.p), (long) (Math.pow(4.0d, this.k - 1) * 5000.0d));
    }

    public final void d() {
        iw7 iw7Var = this.g;
        if (iw7Var != null) {
            iw7Var.x(0.0f, true);
        }
        b();
    }

    public final kl3 f() {
        return (kl3) this.b.getValue();
    }

    public final void g() {
        jo4 jo4Var = this.q;
        jo4Var.getClass();
        try {
            MediaPlayer mediaPlayer = jo4Var.f3738h;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                if (!jo4Var.z) {
                    this.e = null;
                    this.f = null;
                    this.g = null;
                    this.m = null;
                    this.n = "";
                    try {
                        MediaPlayer mediaPlayer2 = this.f4507i;
                        if (mediaPlayer2 != null) {
                            mediaPlayer2.release();
                        }
                    } catch (Exception unused) {
                    }
                    this.f4507i = null;
                    this.f4506h = null;
                    return;
                }
            }
        } catch (Exception unused2) {
        }
        c();
    }
}
