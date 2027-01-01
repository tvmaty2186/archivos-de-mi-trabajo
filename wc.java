package defpackage;

import android.media.MediaPlayer;
import android.os.Handler;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.newleaf.app.android.victor.hall.b;
import com.newleaf.app.android.victor.interackPlayer.bgm.a;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.player.ad.c;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wc implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ wc(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        ld2 ld2Var;
        bt1 bt1Var;
        av6 av6Var;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    ((xc) obj).c();
                    return;
                }
                return;
            case 1:
                nj0 nj0Var = (nj0) obj;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    nj0Var.g = null;
                    nj0Var.d = null;
                    a aVar = nj0Var.c;
                    if (aVar != null) {
                        aVar.release();
                    }
                    nj0Var.c = null;
                    return;
                }
                return;
            case 2:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                new HashMap();
                o64[] o64VarArr = (o64[]) obj;
                if (o64VarArr.length > 0) {
                    o64 o64Var = o64VarArr[0];
                    throw null;
                }
                if (o64VarArr.length <= 0) {
                    return;
                }
                o64 o64Var2 = o64VarArr[0];
                throw null;
            case 3:
                ((e36) obj).k(false);
                return;
            case 4:
                b bVar = (b) obj;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                int i3 = qd4.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i3 == 1) {
                    try {
                        MediaPlayer mediaPlayer3 = bVar.b;
                        if (mediaPlayer3 == null || mediaPlayer3.isPlaying() || (mediaPlayer = bVar.b) == null) {
                            return;
                        }
                        mediaPlayer.start();
                        return;
                    } catch (Exception e) {
                        yz0.n(e, "resumePlayer error : ", "HallAutoPlayerHelper");
                        return;
                    }
                }
                if (i3 != 2) {
                    if (i3 != 3) {
                        return;
                    }
                    bVar.a(true);
                    return;
                }
                try {
                    MediaPlayer mediaPlayer4 = bVar.b;
                    if (mediaPlayer4 == null || !mediaPlayer4.isPlaying() || (mediaPlayer2 = bVar.b) == null) {
                        return;
                    }
                    mediaPlayer2.pause();
                    return;
                } catch (Exception e2) {
                    yz0.n(e2, "pausePlayer error : ", "HallAutoPlayerHelper");
                    return;
                }
            case 5:
                InteractPlayerOptionsView interactPlayerOptionsView = (InteractPlayerOptionsView) obj;
                Handler handler = interactPlayerOptionsView.z;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                int i4 = m25.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i4 != 1) {
                    if (i4 == 2 && (ld2Var = interactPlayerOptionsView.B) != null) {
                        handler.removeCallbacks(ld2Var);
                        return;
                    }
                    return;
                }
                ld2 ld2Var2 = interactPlayerOptionsView.B;
                if (ld2Var2 != null) {
                    handler.removeCallbacks(ld2Var2);
                    handler.postDelayed(ld2Var2, interactPlayerOptionsView.C);
                    return;
                }
                return;
            case 6:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    c cVar = (c) obj;
                    cVar.b = false;
                    for (Map.Entry entry : cVar.d().entrySet()) {
                        zu6 zu6Var = (zu6) entry.getValue();
                        Object obj2 = zu6Var.a;
                        if (obj2 instanceof NativeAd) {
                            ((NativeAd) obj2).destroy();
                        } else if (obj2 instanceof com.cms.ad.sdk.api.nativeAd.NativeAd) {
                            ((com.cms.ad.sdk.api.nativeAd.NativeAd) obj2).destroy();
                        }
                        NativeAdView nativeAdView = zu6Var.c;
                        if (nativeAdView != null) {
                            nativeAdView.destroy();
                        }
                    }
                    cVar.d().clear();
                    for (String str : cVar.e().keySet()) {
                        bv6 bv6Var = (bv6) cVar.e().get(str);
                        if (bv6Var != null && (av6Var = bv6Var.c) != null) {
                            ((Handler) cVar.l.getValue()).removeCallbacks(av6Var);
                        }
                        cVar.e().put(str, null);
                    }
                    xa xaVar = cVar.n;
                    if (xaVar != null) {
                        ab6 ab6Var = ct1.a;
                        if (ab6Var.B().containsKey(1000)) {
                            bt1Var = (bt1) js1.g(1000, ab6Var.B());
                        } else {
                            bt1Var = new bt1(1000);
                            ab6Var.B().put(1000, bt1Var);
                        }
                        bt1Var.d(xaVar);
                        cVar.n = null;
                    }
                    cVar.f = null;
                    cVar.g = null;
                    cVar.f2165h = null;
                    return;
                }
                return;
            case 7:
                jo8 jo8Var = (jo8) obj;
                boolean z = jo8Var.d;
                wi wiVar = jo8Var.n;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                int i5 = go8.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i5 != 1) {
                    if (i5 == 2 && z) {
                        if (wiVar != null) {
                            wiVar.o();
                        }
                        RecommendBook recommendBookD = jo8.d(jo8Var);
                        if (recommendBookD != null) {
                            jo8Var.g(recommendBookD, "pause_on");
                            return;
                        }
                        return;
                    }
                    return;
                }
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = jo8Var.q;
                if (playerExitRecommendLayoutManager != null && playerExitRecommendLayoutManager.isAttachedToWindow() && z) {
                    if (wiVar != null && wiVar.p == 10) {
                        jo8.h(jo8Var, jo8Var.e);
                        return;
                    }
                    if (wiVar != null) {
                        wiVar.s();
                    }
                    RecommendBook recommendBookD2 = jo8.d(jo8Var);
                    if (recommendBookD2 != null) {
                        jo8Var.f(recommendBookD2, "pause_off");
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                lo8 lo8Var = (lo8) obj;
                wi wiVar2 = lo8Var.f;
                int i6 = ko8.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            return;
                        }
                        lo8Var.m = null;
                        lo8Var.k = null;
                        return;
                    }
                    if ((wiVar2 != null ? wiVar2.n : null) == Controller.RECOMMEND) {
                        if (wiVar2 != null) {
                            wiVar2.o();
                        }
                        RecommendBook recommendBookF = lo8Var.f(lo8Var.d);
                        if (recommendBookF != null) {
                            lo8Var.k(recommendBookF, "pause_on");
                            return;
                        }
                        return;
                    }
                    return;
                }
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager2 = lo8Var.k;
                if (playerExitRecommendLayoutManager2 == null || !playerExitRecommendLayoutManager2.isAttachedToWindow()) {
                    return;
                }
                if (wiVar2 != null && wiVar2.p == 10) {
                    lo8.m(lo8Var, lo8Var.d);
                    RecommendBook recommendBookF2 = lo8Var.f(lo8Var.d);
                    if (recommendBookF2 != null) {
                        lo8Var.j(recommendBookF2, "begin");
                        return;
                    }
                    return;
                }
                if (wiVar2 != null) {
                    wiVar2.s();
                }
                RecommendBook recommendBookF3 = lo8Var.f(lo8Var.d);
                if (recommendBookF3 != null) {
                    lo8Var.j(recommendBookF3, "pause_off");
                    return;
                }
                return;
            default:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_PAUSE) {
                    ((com.newleaf.app.android.victor.view.floatview.c) obj).c();
                    return;
                }
                return;
        }
    }
}
