package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.util.Rational;
import android.view.TextureView;
import android.view.ViewTreeObserver;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PictureInPictureConfig;
import com.newleaf.app.android.victor.manager.PipManager$Status;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.util.g;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oq7 {
    public static final AtomicBoolean o = new AtomicBoolean(false);
    public Rational a;
    public Rect b;
    public boolean c;
    public int d;
    public boolean e;
    public boolean f;
    public rp4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextureView f3831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3832i;
    public boolean j;
    public Activity k;
    public PipManager$Status l;
    public int m;
    public EpisodePlayerActivity n;

    public static final void a(oq7 oq7Var) {
        PictureInPictureConfig pip_config;
        if (bq7.d() || oq7Var.f) {
            oq7Var.c = false;
        }
        if (oq7Var.c) {
            g gVar = g.a;
            if (g.S()) {
                oq7Var.c = false;
                EpisodePlayerActivity episodePlayerActivity = oq7Var.n;
                if (episodePlayerActivity == null || (pip_config = k.k.r().getPip_config()) == null) {
                    return;
                }
                int type = pip_config.getType();
                if (type == 1) {
                    oq7Var.f = true;
                    oq7Var.g(episodePlayerActivity);
                    return;
                }
                if (type == 2) {
                    if (g.W(null)) {
                        oq7Var.f = true;
                        oq7Var.g(episodePlayerActivity);
                        g.p0();
                        return;
                    }
                    return;
                }
                if (type == 3 && g.W(Integer.valueOf(pip_config.getDay()))) {
                    oq7Var.f = true;
                    oq7Var.g(episodePlayerActivity);
                    g.p0();
                }
            }
        }
    }

    public static RemoteAction b(Activity activity, int i2, String str, int i3, int i4) {
        h43.e();
        return h43.b(Icon.createWithResource(activity, i2), str, str, PendingIntent.getBroadcast(activity, i3, new Intent("com.newleaf.app.android.victor.pip_control_action").putExtra("control_type_key", i4), 67108864));
    }

    public static PictureInPictureParams i(oq7 oq7Var, Activity activity, int i2, int i3, int i4, int i5) {
        oq7Var.getClass();
        boolean z = true;
        if (i3 == 0 || i4 == 0) {
            if (i2 == 1) {
                i4 = 640;
                i3 = 360;
            } else {
                i3 = 640;
                i4 = 360;
            }
        }
        Rational rational = new Rational(i3, i4);
        float fD = z69.d();
        float fC = z69.c();
        if (fD == 0.0f || fC == 0.0f || (rational.floatValue() > fD && rational.floatValue() < fC)) {
            z = false;
        } else {
            rational = i4 > i3 ? new Rational(360, 640) : new Rational(640, 360);
        }
        Rational rational2 = rational;
        Rect rect = new Rect();
        TextureView textureView = oq7Var.f3831h;
        if (textureView != null) {
            textureView.getGlobalVisibleRect(rect);
            if (z) {
                float fWidth = rect.width() / rational2.floatValue();
                int iHeight = rect.top + ((int) ((rect.height() - fWidth) / 2.0f));
                rect.top = iHeight;
                rect.bottom = iHeight + ((int) fWidth);
            }
        }
        return oq7Var.h(activity, false, true, rational2, rect);
    }

    public final void c(EpisodePlayerActivity episodePlayerActivity, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 31) {
            episodePlayerActivity.enterPictureInPictureMode(i(this, episodePlayerActivity, i2, i3, i4, 32));
            int i5 = 1;
            if (!bq7.d()) {
                this.c = true;
                return;
            }
            TextureView textureView = this.f3831h;
            if (textureView != null) {
                rv.S("PipManager", "setListenLayoutChangeToSurfaceChanged");
                if (textureView.getTag(R.id.pip_listen_layout_change) != null) {
                    return;
                }
                if (!textureView.isAttachedToWindow()) {
                    textureView.addOnAttachStateChangeListener(new jg0(textureView, i5, this));
                    return;
                }
                int i6 = 0;
                lq7 lq7Var = new lq7(i6, textureView, this);
                textureView.getViewTreeObserver().addOnGlobalLayoutListener(lq7Var);
                textureView.setTag(R.id.pip_listen_layout_change, lq7Var);
                if (textureView.isAttachedToWindow()) {
                    textureView.addOnAttachStateChangeListener(new mq7(i6, textureView));
                    return;
                }
                Object tag = textureView.getTag(R.id.pip_listen_layout_change);
                if (tag instanceof ViewTreeObserver.OnGlobalLayoutListener) {
                    textureView.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) tag);
                    textureView.setTag(R.id.pip_listen_layout_change, null);
                }
            }
        }
    }

    public final void d(EpisodePlayerActivity episodePlayerActivity, PlayerContainerView2 playerContainerView2) {
        playerContainerView2.getClass();
        this.n = episodePlayerActivity;
        this.g = playerContainerView2;
        this.d = episodePlayerActivity.getTaskId();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.newleaf.app.android.victor.pip_control_action");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        au auVar = new au(playerContainerView2);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                episodePlayerActivity.registerReceiver(auVar, intentFilter, 2);
            } else {
                episodePlayerActivity.registerReceiver(auVar, intentFilter);
            }
        } catch (Exception unused) {
            rv.C("PipManager", "initBroadcastReceiver error");
        }
        kq7 kq7Var = new kq7(this);
        AppConfig.INSTANCE.getApplication().registerActivityLifecycleCallbacks(kq7Var);
        episodePlayerActivity.getLifecycle().a(new jq7(this, episodePlayerActivity, auVar, kq7Var, 0));
    }

    public final boolean e(Activity activity) {
        if (activity == null && (activity = this.n) == null) {
            return this.f3832i;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return activity.isInPictureInPictureMode() || this.f3832i;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0044  */
    public final void f(PipManager$Status pipManager$Status) {
        oq7 oq7Var;
        pipManager$Status.getClass();
        EpisodePlayerActivity episodePlayerActivity = this.n;
        if (episodePlayerActivity == null || Build.VERSION.SDK_INT < 31) {
            oq7Var = this;
        } else {
            int i2 = hq7.$EnumSwitchMapping$0[pipManager$Status.ordinal()];
            boolean z = true;
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
                if (i2 != 5) {
                    l2c.g();
                    return;
                }
                z = false;
            }
            boolean z2 = z;
            Rational rational = this.a;
            Rect rect = this.b;
            if (rational == null || rect == null) {
                oq7Var = this;
            } else {
                try {
                    oq7Var = this;
                    try {
                        oq7Var.h(episodePlayerActivity, z2, this.e, rational, rect);
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e = e2;
                    oq7Var = this;
                }
            }
        }
        oq7Var.l = pipManager$Status;
    }

    public final void g(EpisodePlayerActivity episodePlayerActivity) {
        rp4 rp4Var = this.g;
        final int i2 = 1;
        if (rp4Var != null) {
            rp4Var.setUserPauseStatus(true);
        }
        rp4 rp4Var2 = this.g;
        if (rp4Var2 != null) {
            rp4.a(rp4Var2, "PipManager.showRequestPermissionDialog", 6);
        }
        final int i3 = 0;
        lb0.c0(episodePlayerActivity, "back", new Function0(this) { // from class: gq7
            public final /* synthetic */ oq7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                oq7 oq7Var = this.b;
                switch (i4) {
                    case 0:
                        rp4 rp4Var3 = oq7Var.g;
                        if (rp4Var3 != null) {
                            rp4Var3.setUserPauseStatus(false);
                        }
                        break;
                    default:
                        rp4 rp4Var4 = oq7Var.g;
                        if (rp4Var4 != null) {
                            rp4.c(rp4Var4, false, null, false, 7);
                        }
                        break;
                }
                return Unit.a;
            }
        }, new Function0(this) { // from class: gq7
            public final /* synthetic */ oq7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                oq7 oq7Var = this.b;
                switch (i4) {
                    case 0:
                        rp4 rp4Var3 = oq7Var.g;
                        if (rp4Var3 != null) {
                            rp4Var3.setUserPauseStatus(false);
                        }
                        break;
                    default:
                        rp4 rp4Var4 = oq7Var.g;
                        if (rp4Var4 != null) {
                            rp4.c(rp4Var4, false, null, false, 7);
                        }
                        break;
                }
                return Unit.a;
            }
        });
    }

    public final PictureInPictureParams h(Activity activity, boolean z, boolean z2, Rational rational, Rect rect) {
        List<RemoteAction> listI;
        this.e = z2;
        this.a = rational;
        this.b = rect;
        PictureInPictureParams.Builder builder = new PictureInPictureParams.Builder();
        if (z) {
            listI = EmptyList.INSTANCE;
        } else {
            RemoteAction[] remoteActionArr = new RemoteAction[3];
            remoteActionArr[0] = b(activity, R.drawable.icon_pip_seek_back, "back", 1002, 1002);
            remoteActionArr[1] = z2 ? b(activity, R.drawable.icon_pip_player_pause, CampaignEx.JSON_NATIVE_VIDEO_PAUSE, 1004, 1004) : b(activity, R.drawable.icon_pip_player_start, "playing", 1003, 1003);
            remoteActionArr[2] = b(activity, R.drawable.icon_pip_seek_forward, ToolBar.FORWARD, 1001, 1001);
            listI = cd1.i(remoteActionArr);
        }
        PictureInPictureParams pictureInPictureParamsBuild = builder.setActions(listI).setAspectRatio(rational).setSourceRectHint(rect).build();
        activity.setPictureInPictureParams(pictureInPictureParamsBuild);
        pictureInPictureParamsBuild.getClass();
        return pictureInPictureParamsBuild;
    }

    public final void j(EpisodePlayerActivity episodePlayerActivity, boolean z) {
        if (!e(episodePlayerActivity) || Build.VERSION.SDK_INT < 31 || this.e == z) {
            return;
        }
        Rational rational = this.a;
        Rect rect = this.b;
        if (rational == null || rect == null) {
            return;
        }
        try {
            h(episodePlayerActivity, false, z, rational, rect);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
