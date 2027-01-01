package com.newleaf.app.android.victor.player.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.aliyun.player.AliPlayer;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.b;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.LandControlView;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.dz7;
import defpackage.ei1;
import defpackage.goa;
import defpackage.gx7;
import defpackage.ji1;
import defpackage.k5b;
import defpackage.l25;
import defpackage.l5b;
import defpackage.lt8;
import defpackage.mq5;
import defpackage.oj2;
import defpackage.oq7;
import defpackage.oq8;
import defpackage.rp4;
import defpackage.rv;
import defpackage.tc2;
import defpackage.tp4;
import defpackage.tv;
import defpackage.wi;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0019J\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0016\u0010&\u001a\u0004\u0018\u00010#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/PlayerControlViewLand;", "Landroid/widget/RelativeLayout;", "Ltp4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "url", "", "setExtSubtitleUrl", "(Ljava/lang/String;)V", "", "getAlreadyBusinessCallBack", "()Z", "getPlayState", "()I", "getPrepareState", "()Ljava/lang/Boolean;", "isClean", "setCleanScreen", "(Z)V", NotificationCompat.CATEGORY_STATUS, "setSubtitleViewStatus", "getViewAdMeasurementHeight", "boolean", "setEnableHide", "Lcom/newleaf/app/android/victor/player/view/PlayerContainerView2;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setContainerView", "(Lcom/newleaf/app/android/victor/player/view/PlayerContainerView2;)V", "Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "getCurEpisodeEntity", "()Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "curEpisodeEntity", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerControlViewLand extends RelativeLayout implements tp4 {
    public boolean a;
    public boolean b;
    public PlayerContainerView2 c;
    public final tc2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerControlViewLand(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = true;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.d = new tc2(looperMyLooper, 102, new l25(this, 21));
    }

    private final EpisodeEntity getCurEpisodeEntity() {
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 != null) {
            return playerContainerView2.getMViewModel().F;
        }
        Intrinsics.h("containerView");
        throw null;
    }

    @Override // defpackage.tp4
    public final void B() {
        k5b k5bVarN = N();
        if (k5bVarN == null) {
            return;
        }
        k5bVarN.l.r.A.setVisibility(4);
    }

    @Override // defpackage.tp4
    public final void C() {
        wi wiVar;
        AliPlayer aliPlayer;
        k5b k5bVarN = N();
        if (k5bVarN == null || (wiVar = k5bVarN.c) == null || (aliPlayer = wiVar.G) == null) {
            return;
        }
        aliPlayer.surfaceChanged();
    }

    @Override // defpackage.tp4
    public final void E() {
        k5b k5bVarN = N();
        if (k5bVarN != null) {
            k5bVarN.r();
        }
    }

    @Override // defpackage.tp4
    public final void F() {
        LandControlView landControlViewI;
        k5b k5bVarN = N();
        if (k5bVarN == null || (landControlViewI = k5bVarN.I(true)) == null) {
            return;
        }
        landControlViewI.g();
    }

    @Override // defpackage.tp4
    public final void G() {
        this.b = true;
        this.d.removeMessages(102);
    }

    @Override // defpackage.tp4
    public final void H(int i2) {
        k5b k5bVarN = N();
        if (k5bVarN != null) {
            k5bVarN.s(i2);
        }
    }

    @Override // defpackage.tp4
    public final void J(boolean z, boolean z2, boolean z3) {
        LandControlView landControlViewI;
        k5b k5bVarN = N();
        if (k5bVarN != null && (landControlViewI = k5bVarN.I(true)) != null) {
            landControlViewI.n(z, z2, z3);
        }
        int i2 = 8;
        if (z && z3) {
            setVisibility(getVisibility() != 0 ? 0 : 8);
            return;
        }
        if (getCurEpisodeEntity() != null) {
            if (z) {
                if (getVisibility() != 0) {
                    a();
                    i2 = 0;
                }
            } else if (z2) {
                a();
                i2 = 0;
            }
            setVisibility(i2);
        }
    }

    @Override // defpackage.tp4
    public final void K() {
        LandControlView landControlViewI;
        k5b k5bVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (landControlViewI = k5bVarN.I(true)) == null || (k5bVar = landControlViewI.j) == null) {
            return;
        }
        k5bVar.G();
        dz7 dz7Var = k5bVar.l;
        oj2 oj2Var = dz7Var.D;
        LottieAnimationView lottieAnimationView = dz7Var.v;
        View view = oj2Var.d;
        view.getClass();
        if (goa.k(view)) {
            oj2 oj2Var2 = dz7Var.D;
            lottieAnimationView.getClass();
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.i();
            ImageView imageView = landControlViewI.f2244i.t;
            imageView.getClass();
            imageView.setVisibility(8);
            View view2 = oj2Var2.d;
            view2.getClass();
            view2.setVisibility(8);
            oj2Var2.r.h();
        }
    }

    @Override // defpackage.tp4
    public final void L() {
        LandControlView landControlViewI;
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        Context context = getContext();
        context.getClass();
        oq7Var.j((EpisodePlayerActivity) context, true);
        k5b k5bVarN = N();
        if (k5bVarN != null && (landControlViewI = k5bVarN.I(true)) != null) {
            gx7 gx7Var = landControlViewI.f2244i;
            gx7Var.t.setImageResource(R.drawable.icon_pause2);
            gx7Var.t.setContentDescription(ji1.o(R.string.description_episode_status_pause));
        }
        this.a = true;
        PlayerContainerView2 playerContainerView3 = this.c;
        if (playerContainerView3 != null) {
            playerContainerView3.setUserPause(false);
        }
    }

    @Override // defpackage.tp4
    public final void M(long j) {
        LandControlView landControlViewI;
        k5b k5bVarN = N();
        if (k5bVarN == null || !k5bVarN.k() || (landControlViewI = k5bVarN.I(true)) == null) {
            return;
        }
        gx7 gx7Var = landControlViewI.f2244i;
        long j2 = j / 1000;
        gx7Var.H.setText(mq5.b0(j2));
        if (landControlViewI.f) {
            return;
        }
        gx7Var.B.setProgress((int) j2);
    }

    public final k5b N() {
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            return null;
        }
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        RecyclerView playerListView = playerContainerView2.getPlayerListView();
        PlayerContainerView2 playerContainerView3 = this.c;
        if (playerContainerView3 != null) {
            return tv.m(playerListView, playerContainerView3.getMCurrentPosition());
        }
        Intrinsics.h("containerView");
        throw null;
    }

    @Override // defpackage.tp4
    public final void a() {
        if (this.a) {
            tc2 tc2Var = this.d;
            tc2Var.removeMessages(102);
            tc2Var.sendEmptyMessageDelayed(102, 3000L);
        }
    }

    @Override // defpackage.tp4
    public final int c() {
        wi wiVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (wiVar = k5bVarN.c) == null) {
            return -1;
        }
        return wiVar.z();
    }

    @Override // defpackage.tp4
    public final void d() {
        k5b k5bVarN = N();
        if (k5bVarN != null) {
            k5bVarN.o(0L);
            wi wiVar = k5bVarN.c;
            if (wiVar != null) {
                wiVar.s();
            }
        }
    }

    @Override // defpackage.tp4
    public final void e() {
        a();
        EpisodeEntity curEpisodeEntity = getCurEpisodeEntity();
        if (curEpisodeEntity != null && curEpisodeEntity.getIs_lock() == 1) {
            PlayerContainerView2 playerContainerView2 = this.c;
            if (playerContainerView2 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            if (!playerContainerView2.getMViewModel().X()) {
                PlayerContainerView2 playerContainerView3 = this.c;
                if (playerContainerView3 != null) {
                    playerContainerView3.a1();
                    return;
                } else {
                    Intrinsics.h("containerView");
                    throw null;
                }
            }
        }
        k5b k5bVarN = N();
        if (k5bVarN != null && k5bVarN.k()) {
            PlayerContainerView2 playerContainerView4 = this.c;
            if (playerContainerView4 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            rp4.a(playerContainerView4, "PlayerControlViewLand.pauseClick", 4);
            show();
            PlayerContainerView2 playerContainerView5 = this.c;
            if (playerContainerView5 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            playerContainerView5.setUserPause(true);
        } else if (k5bVarN == null || k5bVarN.j() != 8) {
            PlayerContainerView2 playerContainerView6 = this.c;
            if (playerContainerView6 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            rp4.c(playerContainerView6, false, null, false, 7);
            hide();
        } else {
            PlayerContainerView2 playerContainerView7 = this.c;
            if (playerContainerView7 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            rp4.c(playerContainerView7, true, null, false, 6);
            hide();
            c cVar = lt8.a;
            EpisodeEntity curEpisodeEntity2 = getCurEpisodeEntity();
            String book_id = curEpisodeEntity2 != null ? curEpisodeEntity2.getBook_id() : null;
            EpisodeEntity curEpisodeEntity3 = getCurEpisodeEntity();
            String chapter_id = curEpisodeEntity3 != null ? curEpisodeEntity3.getChapter_id() : null;
            EpisodeEntity curEpisodeEntity4 = getCurEpisodeEntity();
            c.S(cVar, "chap_play_scene", "replay", book_id, chapter_id, curEpisodeEntity4 != null ? Integer.valueOf(curEpisodeEntity4.getSerial_number()) : null, 0, 96);
        }
        a();
    }

    @Override // defpackage.tp4
    public final oq8 f(int i2, long j, boolean z) {
        k5b k5bVarN = N();
        if (k5bVarN == null) {
            return null;
        }
        wi wiVar = k5bVarN.c;
        boolean z2 = false;
        if (wiVar != null) {
            String str = wiVar.f;
            z2 = !(str == null || StringsKt.V(str));
        }
        if (!z2) {
            PlayerContainerView2 playerContainerView2 = this.c;
            if (playerContainerView2 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            ei1 ei1Var = playerContainerView2.getMViewModel().G1;
            PlayerContainerView2 playerContainerView3 = this.c;
            if (playerContainerView3 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            b bVar = playerContainerView3.getMViewModel().H1;
            String strH = k5bVarN.h();
            if (strH == null) {
                strH = "";
            }
            PlayInfo playInfoH = bVar.h(strH);
            PlayerContainerView2 playerContainerView4 = this.c;
            if (playerContainerView4 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            String str2 = playerContainerView4.getMViewModel().Z0;
            PlayerContainerView2 playerContainerView5 = this.c;
            if (playerContainerView5 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            Integer num = playerContainerView5.getMViewModel().W0;
            PlayerContainerView2 playerContainerView6 = this.c;
            if (playerContainerView6 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            k5bVarN.c("startPlay.needPrepare", ei1Var, playInfoH, str2, num, playerContainerView6.getMViewModel().j1);
        }
        wi wiVar2 = k5bVarN.c;
        if (wiVar2 != null) {
            wiVar2.y(j, MovePlayer.MOVE_TO);
        }
        return k5bVarN.i();
    }

    @Override // defpackage.tp4
    public final void g() {
        LandControlView landControlViewI;
        k5b k5bVarN = N();
        if (k5bVarN == null || (landControlViewI = k5bVarN.I(true)) == null) {
            return;
        }
        landControlViewI.c();
    }

    @Override // defpackage.tp4
    public boolean getAlreadyBusinessCallBack() {
        wi wiVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (wiVar = k5bVarN.c) == null) {
            return false;
        }
        return wiVar.D;
    }

    @Override // defpackage.tp4
    public int getPlayState() {
        k5b k5bVarN = N();
        if (k5bVarN != null) {
            return k5bVarN.j();
        }
        return -1;
    }

    @Override // defpackage.tp4
    @Nullable
    public Boolean getPrepareState() {
        wi wiVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (wiVar = k5bVarN.c) == null) {
            return null;
        }
        return wiVar.H;
    }

    @Override // defpackage.tp4
    public int getViewAdMeasurementHeight() {
        return 0;
    }

    @Override // defpackage.tp4
    public final void hide() {
        LandControlView landControlViewI;
        setVisibility(8);
        k5b k5bVarN = N();
        if (k5bVarN != null && (landControlViewI = k5bVarN.I(true)) != null) {
            landControlViewI.i();
        }
        this.d.removeMessages(102);
        this.a = true;
    }

    @Override // defpackage.tp4
    public final void i() {
        wi wiVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (wiVar = k5bVarN.c) == null) {
            return;
        }
        wiVar.s();
    }

    @Override // defpackage.tp4
    public final boolean isPlaying() {
        k5b k5bVarN = N();
        if (k5bVarN != null) {
            return k5bVarN.k();
        }
        return false;
    }

    @Override // defpackage.tp4
    public final void j(int i2, int i3) {
        wi wiVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (wiVar = k5bVarN.c) == null) {
            return;
        }
        oq8 oq8Var = wiVar.m;
        int i4 = oq8Var.k;
        if (i4 == 0) {
            i4 = oq8Var.l;
        }
        oq8Var.m = i4;
        if (i2 == 0) {
            oq8Var.l = i3;
        }
        oq8Var.k = i2;
    }

    @Override // defpackage.tp4
    public final void k() {
        LandControlView landControlViewI;
        k5b k5bVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (landControlViewI = k5bVarN.I(true)) == null || (k5bVar = landControlViewI.j) == null) {
            return;
        }
        k5bVar.H();
        landControlViewI.o(k5bVar);
    }

    @Override // defpackage.tp4
    public final void l() {
        LandControlView landControlViewI;
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        Context context = getContext();
        context.getClass();
        oq7Var.j((EpisodePlayerActivity) context, false);
        k5b k5bVarN = N();
        if (k5bVarN != null && (landControlViewI = k5bVarN.I(true)) != null) {
            gx7 gx7Var = landControlViewI.f2244i;
            gx7Var.t.setImageResource(R.drawable.icon_replay2);
            gx7Var.t.setContentDescription(ji1.o(R.string.description_episode_status_replay));
            landControlViewI.m();
        }
        show();
        this.a = false;
        this.d.removeMessages(102);
    }

    @Override // defpackage.tp4
    public final void m(Float f) {
        LandControlView landControlViewI;
        if (f != null) {
            k5b k5bVarN = N();
            if (k5bVarN != null) {
                float fFloatValue = f.floatValue();
                wi wiVar = k5bVarN.c;
                if (wiVar != null) {
                    wiVar.A(fFloatValue);
                }
            }
            k5b k5bVarN2 = N();
            if (k5bVarN2 == null || (landControlViewI = k5bVarN2.I(true)) == null) {
                return;
            }
            landControlViewI.f2244i.G.setText(f + "x");
        }
    }

    @Override // defpackage.tp4
    public final boolean n() {
        wi wiVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (wiVar = k5bVarN.c) == null) {
            return false;
        }
        return wiVar.z;
    }

    @Override // defpackage.tp4
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b = false;
        int progress = seekBar != null ? seekBar.getProgress() : 0;
        k5b k5bVarN = N();
        EpisodeEntity curEpisodeEntity = getCurEpisodeEntity();
        if (curEpisodeEntity != null && curEpisodeEntity.getIs_lock() == 1) {
            EpisodeEntity curEpisodeEntity2 = getCurEpisodeEntity();
            if ((curEpisodeEntity2 != null ? curEpisodeEntity2.getPreviewTimeSec() : 0) <= progress) {
                PlayerContainerView2 playerContainerView2 = this.c;
                if (playerContainerView2 != null) {
                    playerContainerView2.w0();
                    return;
                } else {
                    Intrinsics.h("containerView");
                    throw null;
                }
            }
        }
        if (k5bVarN != null && k5bVarN.k()) {
            a();
            return;
        }
        PlayerContainerView2 playerContainerView3 = this.c;
        if (playerContainerView3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        rp4.c(playerContainerView3, false, null, false, 7);
        L();
        hide();
    }

    @Override // defpackage.tp4
    public final void p() {
        k5b k5bVarN = N();
        tp4.D(this, false, !(k5bVarN != null && k5bVarN.k()), 4);
    }

    @Override // defpackage.tp4
    public final Boolean q() {
        wi wiVar;
        k5b k5bVarN = N();
        if (k5bVarN == null || (wiVar = k5bVarN.c) == null) {
            return null;
        }
        return Boolean.valueOf(wiVar.S);
    }

    @Override // defpackage.tp4
    public final void r(Bitmap bitmap) {
        LandControlView landControlViewI;
        bitmap.getClass();
        k5b k5bVarN = N();
        if (k5bVarN == null || (landControlViewI = k5bVarN.I(true)) == null) {
            return;
        }
        gx7 gx7Var = landControlViewI.f2244i;
        if (landControlViewI.f) {
            RoundImageView roundImageView = gx7Var.u;
            roundImageView.getClass();
            if (!goa.k(roundImageView)) {
                gx7Var.u.setVisibility(0);
            }
        }
        if (landControlViewI.f) {
            gx7Var.u.setImageBitmap(bitmap);
        }
    }

    @Override // defpackage.tp4
    public final boolean s(String str) {
        k5b k5bVarN = N();
        if (k5bVarN == null) {
            return false;
        }
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        Context context = getContext();
        context.getClass();
        oq7Var.j((EpisodePlayerActivity) context, false);
        LandControlView landControlViewI = k5bVarN.I(true);
        if (landControlViewI != null) {
            gx7 gx7Var = landControlViewI.f2244i;
            gx7Var.t.setImageResource(R.drawable.icon_play2);
            gx7Var.t.setContentDescription(ji1.o(R.string.description_episode_status_play));
        }
        this.a = false;
        return k5bVarN.n(str);
    }

    @Override // defpackage.tp4
    public final void seekTo(long j) {
        k5b k5bVarN = N();
        if (k5bVarN != null) {
            k5bVarN.o(j);
        }
    }

    @Override // defpackage.tp4
    public void setContainerView(@NotNull PlayerContainerView2 view) {
        view.getClass();
        this.c = view;
    }

    @Override // defpackage.tp4
    public void setEnableHide(boolean z) {
        this.a = z;
    }

    @Override // defpackage.tp4
    public void setExtSubtitleUrl(@NotNull String url) {
        url.getClass();
        k5b k5bVarN = N();
        if (k5bVarN == null) {
            return;
        }
        k5bVarN.p(url);
    }

    @Override // defpackage.tp4
    public void setSubtitleViewStatus(boolean status) {
        k5b k5bVarN = N();
        if (k5bVarN == null) {
            return;
        }
        k5bVarN.Q(status);
    }

    @Override // defpackage.tp4
    public final void show() {
        LandControlView landControlViewI;
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            return;
        }
        if (getVisibility() == 8) {
            setVisibility(0);
        }
        k5b k5bVarN = N();
        if (k5bVarN != null && (landControlViewI = k5bVarN.I(true)) != null) {
            landControlViewI.m();
        }
        this.b = false;
        this.d.removeMessages(102);
        this.a = false;
    }

    @Override // defpackage.tp4
    public final void t() {
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        if (playerContainerView2.getMViewModel().E == null || ji1.t()) {
            return;
        }
        PlayerContainerView2 playerContainerView3 = this.c;
        if (playerContainerView3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        EpisodeEntity episodeEntity = playerContainerView3.getMViewModel().F;
        if (episodeEntity != null && episodeEntity.getIs_lock() == 1) {
            PlayerContainerView2 playerContainerView4 = this.c;
            if (playerContainerView4 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            if (!playerContainerView4.getMViewModel().X()) {
                PlayerContainerView2 playerContainerView5 = this.c;
                if (playerContainerView5 != null) {
                    playerContainerView5.a1();
                    return;
                } else {
                    Intrinsics.h("containerView");
                    throw null;
                }
            }
        }
        PlayerContainerView2 playerContainerView6 = this.c;
        if (playerContainerView6 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        if (playerContainerView6.q0() || !isPlaying()) {
            return;
        }
        tp4.D(this, true, false, 6);
    }

    @Override // defpackage.tp4
    public final void u(boolean z) {
        k5b k5bVarN = N();
        if (k5bVarN == null) {
            return;
        }
        dz7 dz7Var = k5bVarN.l;
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            oj2 oj2Var = dz7Var.D;
            LottieAnimationView lottieAnimationView = dz7Var.v;
            oj2Var.r.h();
            View view = dz7Var.D.d;
            view.getClass();
            view.setVisibility(8);
            if (z) {
                lottieAnimationView.getClass();
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.i();
            } else {
                lottieAnimationView.d();
                lottieAnimationView.getClass();
                lottieAnimationView.setVisibility(8);
            }
        } else {
            LottieAnimationView lottieAnimationView2 = dz7Var.v;
            oj2 oj2Var2 = dz7Var.D;
            lottieAnimationView2.d();
            LottieAnimationView lottieAnimationView3 = dz7Var.v;
            lottieAnimationView3.getClass();
            lottieAnimationView3.setVisibility(8);
            if (z) {
                View view2 = oj2Var2.d;
                view2.getClass();
                view2.setVisibility(0);
                oj2Var2.r.i();
            } else {
                oj2Var2.r.h();
                View view3 = oj2Var2.d;
                view3.getClass();
                view3.setVisibility(8);
            }
        }
        LandControlView landControlViewI = k5bVarN.I(true);
        if (landControlViewI != null) {
            gx7 gx7Var = landControlViewI.f2244i;
            if (z) {
                ImageView imageView = gx7Var.t;
                imageView.getClass();
                imageView.setVisibility(8);
            } else {
                ImageView imageView2 = gx7Var.t;
                imageView2.getClass();
                imageView2.setVisibility(0);
            }
        }
    }

    @Override // defpackage.tp4
    public final void v() {
        LandControlView landControlViewI;
        k5b k5bVarN = N();
        if (k5bVarN == null || (landControlViewI = k5bVarN.I(true)) == null) {
            return;
        }
        gx7 gx7Var = landControlViewI.f2244i;
        gx7Var.t.setImageResource(R.drawable.icon_pause2);
        gx7Var.t.setContentDescription(String.valueOf(R.string.description_episode_status_pause));
    }

    @Override // defpackage.tp4
    public final void w(EpisodeEntity episodeEntity) {
        episodeEntity.getClass();
        k5b k5bVarN = N();
        if (k5bVarN == null) {
            return;
        }
        rv.C("PlayCommon2", "updatePlay url begin");
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        playerContainerView2.getMCurrentPosition();
        PlayerContainerView2 playerContainerView3 = this.c;
        if (playerContainerView3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarN.u(playerContainerView3.getMViewModel().G1);
        PlayerContainerView2 playerContainerView4 = this.c;
        if (playerContainerView4 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarN.m(Float.valueOf(playerContainerView4.getMViewModel().Y0), Long.valueOf(episodeEntity.getStartPlayDuration()), true);
        PlayerContainerView2 playerContainerView5 = this.c;
        if (playerContainerView5 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarN.d(playerContainerView5.getMViewModel().G1);
        PlayerContainerView2 playerContainerView6 = this.c;
        if (playerContainerView6 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        ei1 ei1Var = playerContainerView6.getMViewModel().G1;
        PlayerContainerView2 playerContainerView7 = this.c;
        if (playerContainerView7 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        PlayInfo playInfoH = playerContainerView7.getMViewModel().H1.h(episodeEntity.getChapter_id());
        PlayerContainerView2 playerContainerView8 = this.c;
        if (playerContainerView8 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        String str = playerContainerView8.getMViewModel().Z0;
        PlayerContainerView2 playerContainerView9 = this.c;
        if (playerContainerView9 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        Integer num = playerContainerView9.getMViewModel().W0;
        PlayerContainerView2 playerContainerView10 = this.c;
        if (playerContainerView10 != null) {
            k5bVarN.c("updatePlay.needPrepare", ei1Var, playInfoH, str, num, playerContainerView10.getMViewModel().j1);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    @Override // defpackage.tp4
    public final int x(EpisodeEntity episodeEntity, boolean z) {
        episodeEntity.getClass();
        k5b k5bVarN = N();
        if (k5bVarN == null) {
            return -1;
        }
        int iJ = k5bVarN.j();
        if (iJ != 5) {
            PlayerContainerView2 playerContainerView2 = this.c;
            if (playerContainerView2 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            if (!playerContainerView2.isUserPause) {
                oq7 oq7Var = playerContainerView2.getMViewModel().w1;
                Context context = getContext();
                context.getClass();
                oq7Var.j((EpisodePlayerActivity) context, true);
            }
        }
        LandControlView landControlViewI = k5bVarN.I(true);
        if (landControlViewI != null) {
            landControlViewI.d(episodeEntity, z);
        }
        return iJ;
    }

    @Override // defpackage.tp4
    public final void y() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        k5b k5bVarA;
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            return;
        }
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        RecyclerView playerListView = playerContainerView2.getPlayerListView();
        v layoutManager = playerListView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) > (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            return;
        }
        while (true) {
            c0 c0VarFindViewHolderForAdapterPosition = playerListView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            l5b l5bVar = c0VarFindViewHolderForAdapterPosition instanceof l5b ? (l5b) c0VarFindViewHolderForAdapterPosition : null;
            if (l5bVar != null && (k5bVarA = l5bVar.a()) != null) {
                PlayerContainerView2 playerContainerView3 = this.c;
                if (playerContainerView3 == null) {
                    Intrinsics.h("containerView");
                    throw null;
                }
                k5bVarA.t(playerContainerView3.getMViewModel().G1);
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    @Override // defpackage.tp4
    public final void z() {
        LandControlView landControlViewI;
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        Context context = getContext();
        context.getClass();
        oq7Var.j((EpisodePlayerActivity) context, true);
        k5b k5bVarN = N();
        if (k5bVarN == null || (landControlViewI = k5bVarN.I(true)) == null) {
            return;
        }
        gx7 gx7Var = landControlViewI.f2244i;
        gx7Var.t.setImageResource(R.drawable.icon_pause2);
        gx7Var.t.setContentDescription(ji1.o(R.string.description_episode_status_pause));
        gx7Var.H.setText("00:00");
        gx7Var.K.setText("00:00");
        gx7Var.B.setProgress(0);
        gx7Var.s.setBackgroundResource(R.drawable.item_video_like_none_land);
        gx7Var.r.setBackgroundResource(R.drawable.icon_item_video_collect_none);
        gx7Var.F.setText(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        gx7Var.D.setText(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    }

    @Override // defpackage.tp4
    public final void A() {
    }

    @Override // defpackage.tp4
    public final void h() {
    }

    @Override // defpackage.tp4
    public final void o(boolean z) {
    }

    @Override // defpackage.tp4
    public void setCleanScreen(boolean isClean) {
    }

    @Override // defpackage.tp4
    public final void I(int i2, boolean z) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerControlViewLand(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerControlViewLand(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PlayerControlViewLand(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
