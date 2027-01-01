package com.newleaf.app.android.victor.player.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.aliyun.player.AliPlayer;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.b;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.player.view.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.bw4;
import defpackage.c94;
import defpackage.dz7;
import defpackage.ei1;
import defpackage.fj7;
import defpackage.gd7;
import defpackage.goa;
import defpackage.hx7;
import defpackage.ji1;
import defpackage.k5b;
import defpackage.l5b;
import defpackage.lt8;
import defpackage.mq5;
import defpackage.my7;
import defpackage.oj2;
import defpackage.oq7;
import defpackage.oq8;
import defpackage.pq8;
import defpackage.qw4;
import defpackage.rp4;
import defpackage.rv;
import defpackage.tc2;
import defpackage.tp4;
import defpackage.tv;
import defpackage.v23;
import defpackage.w7b;
import defpackage.wi;
import defpackage.z02;
import defpackage.z69;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0014R\u0014\u0010&\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/PlayerMultipleControlView2;", "Landroid/widget/FrameLayout;", "Ltp4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "url", "", "setExtSubtitleUrl", "(Ljava/lang/String;)V", "", "getAlreadyBusinessCallBack", "()Z", "getPlayState", "()I", "getPrepareState", "()Ljava/lang/Boolean;", "boolean", "setEnableHide", "(Z)V", "Lcom/newleaf/app/android/victor/player/view/PlayerContainerView2;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setContainerView", "(Lcom/newleaf/app/android/victor/player/view/PlayerContainerView2;)V", "isClean", "setCleanScreen", NotificationCompat.CATEGORY_STATUS, "setSubtitleViewStatus", "getViewAdMeasurementHeight", "Landroidx/recyclerview/widget/RecyclerView;", "getPlayerRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "playerRecyclerView", "Lcom/newleaf/app/android/victor/player/view/h;", "getPlayerViewModel", "()Lcom/newleaf/app/android/victor/player/view/h;", "playerViewModel", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerMultipleControlView2 extends FrameLayout implements tp4 {
    public static final /* synthetic */ int g = 0;
    public final hx7 a;
    public PlayerContainerView2 b;
    public boolean c;
    public boolean d;
    public final tc2 e;
    public final fj7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerMultipleControlView2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.player_control_view_layout2, this, true);
        w7bVarC.getClass();
        this.a = (hx7) w7bVarC;
        this.c = true;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.e = new tc2(looperMyLooper, 102, new my7(this, 1));
        this.f = new fj7(this, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getPlayerRecyclerView() {
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            return playerContainerView2.getPlayerListView();
        }
        Intrinsics.h("containerView");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h getPlayerViewModel() {
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            return playerContainerView2.getMViewModel();
        }
        Intrinsics.h("containerView");
        throw null;
    }

    @Override // defpackage.tp4
    public final void A() {
        goa.n(new my7(this, 0), this.a.q);
    }

    @Override // defpackage.tp4
    public final void B() {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        k5bVarQ.l.r.A.setVisibility(4);
    }

    @Override // defpackage.tp4
    public final void C() {
        wi wiVar;
        AliPlayer aliPlayer;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (wiVar = k5bVarQ.c) == null || (aliPlayer = wiVar.G) == null) {
            return;
        }
        aliPlayer.surfaceChanged();
    }

    @Override // defpackage.tp4
    public final void E() {
        k5b k5bVarQ = Q();
        if (k5bVarQ != null) {
            k5bVarQ.r();
        }
    }

    @Override // defpackage.tp4
    public final void G() {
        this.d = true;
        hide();
        RelativeLayout relativeLayout = this.a.s;
        relativeLayout.getClass();
        goa.s(relativeLayout);
    }

    @Override // defpackage.tp4
    public final void H(int i2) {
        k5b k5bVarQ = Q();
        if (k5bVarQ != null) {
            k5bVarQ.s(i2);
        }
    }

    @Override // defpackage.tp4
    public final void I(int i2, boolean z) {
        EpisodeEntity episodeEntityP = P();
        if (episodeEntityP == null || !z || episodeEntityP.getIs_lock() == 1) {
            return;
        }
        hx7 hx7Var = this.a;
        hx7Var.v.setVisibility(0);
        k5b k5bVarQ = Q();
        if (k5bVarQ != null) {
            long j = ((long) i2) * 1000;
            wi wiVar = k5bVarQ.c;
            if (wiVar != null) {
                wiVar.q(j);
            }
        }
        TextView textView = hx7Var.v;
        textView.getClass();
        v23 v23Var = new v23();
        v23Var.a(mq5.b0(i2).concat(" / "), null);
        v23Var.a(mq5.b0(episodeEntityP.getDuration()), new gd7(11));
        Unit unit = Unit.a;
        textView.setText(v23Var.a);
    }

    @Override // defpackage.tp4
    public final void J(boolean z, boolean z2, boolean z3) {
        EpisodeEntity episodeEntityP;
        if (z && z3) {
            hx7 hx7Var = this.a;
            LinearLayout linearLayout = hx7Var.t;
            linearLayout.getClass();
            boolean zK = goa.k(linearLayout);
            LinearLayout linearLayout2 = hx7Var.t;
            if (zK) {
                linearLayout2.getClass();
                linearLayout2.setVisibility(8);
                return;
            } else {
                linearLayout2.getClass();
                linearLayout2.setVisibility(0);
                return;
            }
        }
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (episodeEntityP = P()) == null) {
            return;
        }
        qw4 qw4Var = k5bVarQ.l.r;
        qw4Var.getClass();
        if (!z) {
            if (T()) {
                if (z2) {
                    V(qw4Var);
                    return;
                } else {
                    S(qw4Var);
                    return;
                }
            }
            if (z2) {
                U(episodeEntityP, qw4Var, k5bVarQ);
                return;
            } else {
                R(qw4Var);
                return;
            }
        }
        if (T()) {
            ImageView imageView = qw4Var.v;
            imageView.getClass();
            if (goa.k(imageView)) {
                S(qw4Var);
                return;
            } else {
                V(qw4Var);
                return;
            }
        }
        View view = qw4Var.d;
        view.getClass();
        if (goa.k(view)) {
            R(qw4Var);
        } else {
            U(episodeEntityP, qw4Var, k5bVarQ);
        }
    }

    @Override // defpackage.tp4
    public final void K() {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        k5bVarQ.G();
        LinearLayout linearLayout = this.a.t;
        linearLayout.getClass();
        goa.i(linearLayout);
        this.e.removeMessages(102);
        this.c = true;
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            playerContainerView2.P(false);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    @Override // defpackage.tp4
    public final void L() {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        dz7 dz7Var = k5bVarQ.l;
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        Context context = getContext();
        context.getClass();
        oq7Var.j((EpisodePlayerActivity) context, true);
        dz7Var.r.v.setImageResource(R.drawable.icon_pause2);
        dz7Var.r.v.setContentDescription(ji1.o(R.string.description_episode_status_pause));
        this.c = true;
        PlayerContainerView2 playerContainerView3 = this.b;
        if (playerContainerView3 != null) {
            playerContainerView3.setUserPause(false);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    @Override // defpackage.tp4
    public final void M(long j) {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || this.d || !k5bVarQ.k()) {
            return;
        }
        k5bVarQ.l.K.setProgress((int) (j / 1000));
    }

    public final EpisodeEntity P() {
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            q adapter = playerContainerView2.getPlayerListView().getAdapter();
            if (adapter instanceof l) {
                l lVar = (l) adapter;
                PlayerContainerView2 playerContainerView3 = this.b;
                if (playerContainerView3 != null) {
                    try {
                        return (EpisodeEntity) lVar.a(playerContainerView3.getMCurrentPosition());
                    } catch (Exception unused) {
                        return null;
                    }
                }
                Intrinsics.h("containerView");
                throw null;
            }
        }
        return null;
    }

    public final k5b Q() {
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            return null;
        }
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        RecyclerView playerListView = playerContainerView2.getPlayerListView();
        PlayerContainerView2 playerContainerView3 = this.b;
        if (playerContainerView3 != null) {
            return tv.m(playerListView, playerContainerView3.getMCurrentPosition());
        }
        Intrinsics.h("containerView");
        throw null;
    }

    public final void R(qw4 qw4Var) {
        View view;
        if (qw4Var != null && (view = qw4Var.d) != null) {
            view.setVisibility(8);
        }
        LinearLayout linearLayout = this.a.t;
        linearLayout.getClass();
        goa.i(linearLayout);
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            playerContainerView2.P(false);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    public final void S(qw4 qw4Var) {
        ImageView imageView;
        if (qw4Var != null && (imageView = qw4Var.v) != null) {
            imageView.setVisibility(8);
        }
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            playerContainerView2.P(false);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    public final boolean T() {
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            return playerContainerView2.getVoteEntranceLongShow();
        }
        Intrinsics.h("containerView");
        throw null;
    }

    public final void U(EpisodeEntity episodeEntity, qw4 qw4Var, k5b k5bVar) {
        lt8.a.K0(episodeEntity.getSerial_number(), episodeEntity.getBook_id(), episodeEntity.getChapter_id(), episodeEntity.getT_book_id());
        View view = qw4Var.d;
        view.getClass();
        view.setVisibility(0);
        ImageView imageView = qw4Var.v;
        imageView.getClass();
        imageView.setVisibility(0);
        LinearLayout linearLayout = this.a.t;
        linearLayout.getClass();
        linearLayout.setVisibility(0);
        k5bVar.E(episodeEntity);
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVar.z(playerContainerView2.getMViewModel());
        PlayerContainerView2 playerContainerView3 = this.b;
        if (playerContainerView3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVar.A(playerContainerView3.getMViewModel());
        a();
        PlayerContainerView2 playerContainerView4 = this.b;
        if (playerContainerView4 != null) {
            playerContainerView4.P(true);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    public final void V(qw4 qw4Var) {
        ImageView imageView = qw4Var.v;
        imageView.getClass();
        goa.s(imageView);
        a();
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            playerContainerView2.P(true);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    @Override // defpackage.tp4
    public final void a() {
        if (this.c) {
            tc2 tc2Var = this.e;
            tc2Var.removeMessages(102);
            tc2Var.sendEmptyMessageDelayed(102, 3000L);
        }
    }

    @Override // defpackage.tp4
    public final int c() {
        wi wiVar;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (wiVar = k5bVarQ.c) == null) {
            return -1;
        }
        return wiVar.z();
    }

    @Override // defpackage.tp4
    public final void d() {
        k5b k5bVarQ = Q();
        if (k5bVarQ != null) {
            k5bVarQ.o(0L);
            wi wiVar = k5bVarQ.c;
            if (wiVar != null) {
                wiVar.s();
            }
        }
    }

    @Override // defpackage.tp4
    public final void e() {
        EpisodeEntity episodeEntityP;
        a();
        if (this.b == null || (episodeEntityP = P()) == null) {
            return;
        }
        if (episodeEntityP.getIs_lock() == 1) {
            PlayerContainerView2 playerContainerView2 = this.b;
            if (playerContainerView2 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            if (!playerContainerView2.getMViewModel().X()) {
                PlayerContainerView2 playerContainerView3 = this.b;
                if (playerContainerView3 != null) {
                    playerContainerView3.a1();
                    return;
                } else {
                    Intrinsics.h("containerView");
                    throw null;
                }
            }
        }
        k5b k5bVarQ = Q();
        if (k5bVarQ != null && k5bVarQ.k()) {
            PlayerContainerView2 playerContainerView4 = this.b;
            if (playerContainerView4 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            rp4.a(playerContainerView4, "PlayerMultipleControlView2.pauseClick", 4);
            show();
            PlayerContainerView2 playerContainerView5 = this.b;
            if (playerContainerView5 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            playerContainerView5.setUserPause(true);
        } else if (k5bVarQ == null || k5bVarQ.j() != 8) {
            PlayerContainerView2 playerContainerView6 = this.b;
            if (playerContainerView6 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            rp4.c(playerContainerView6, false, null, false, 7);
            hide();
        } else {
            PlayerContainerView2 playerContainerView7 = this.b;
            if (playerContainerView7 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            rp4.c(playerContainerView7, true, null, false, 6);
            hide();
            c.S(lt8.a, "chap_play_scene", "replay", episodeEntityP.getBook_id(), episodeEntityP.getChapter_id(), Integer.valueOf(episodeEntityP.getSerial_number()), 0, 96);
        }
        a();
    }

    @Override // defpackage.tp4
    public final oq8 f(int i2, long j, boolean z) {
        k5b k5bVarQ = Q();
        if (k5bVarQ != null) {
            wi wiVar = k5bVarQ.c;
            if ((wiVar != null ? wiVar.G : null) == null) {
                PlayerContainerView2 playerContainerView2 = this.b;
                if (playerContainerView2 == null) {
                    Intrinsics.h("containerView");
                    throw null;
                }
                ei1 ei1Var = playerContainerView2.getMViewModel().G1;
                PlayerContainerView2 playerContainerView3 = this.b;
                if (playerContainerView3 == null) {
                    Intrinsics.h("containerView");
                    throw null;
                }
                b bVar = playerContainerView3.getMViewModel().H1;
                String strH = k5bVarQ.h();
                if (strH == null) {
                    strH = "";
                }
                PlayInfo playInfoH = bVar.h(strH);
                PlayerContainerView2 playerContainerView4 = this.b;
                if (playerContainerView4 == null) {
                    Intrinsics.h("containerView");
                    throw null;
                }
                String str = playerContainerView4.getMViewModel().Z0;
                PlayerContainerView2 playerContainerView5 = this.b;
                if (playerContainerView5 == null) {
                    Intrinsics.h("containerView");
                    throw null;
                }
                Integer num = playerContainerView5.getMViewModel().W0;
                PlayerContainerView2 playerContainerView6 = this.b;
                if (playerContainerView6 == null) {
                    Intrinsics.h("containerView");
                    throw null;
                }
                k5bVarQ.c("startPlay.needPrepare", ei1Var, playInfoH, str, num, playerContainerView6.getMViewModel().j1);
            }
            wi wiVar2 = k5bVarQ.c;
            if (wiVar2 != null) {
                wiVar2.y(j, MovePlayer.MOVE_TO);
            }
            if (z) {
                boolean zT = T();
                dz7 dz7Var = k5bVarQ.l;
                if (zT) {
                    S(dz7Var.r);
                } else {
                    R(dz7Var.r);
                }
                this.e.removeMessages(102);
                this.c = true;
                return k5bVarQ.i();
            }
        }
        return null;
    }

    @Override // defpackage.tp4
    public final void g() {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 != null) {
            k5bVarQ.z(playerContainerView2.getMViewModel());
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    @Override // defpackage.tp4
    public boolean getAlreadyBusinessCallBack() {
        wi wiVar;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (wiVar = k5bVarQ.c) == null) {
            return false;
        }
        return wiVar.D;
    }

    @Override // defpackage.tp4
    public int getPlayState() {
        k5b k5bVarQ = Q();
        if (k5bVarQ != null) {
            return k5bVarQ.j();
        }
        return -1;
    }

    @Override // defpackage.tp4
    @Nullable
    public Boolean getPrepareState() {
        wi wiVar;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (wiVar = k5bVarQ.c) == null) {
            return null;
        }
        return wiVar.H;
    }

    @Override // defpackage.tp4
    public int getViewAdMeasurementHeight() {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return 0;
        }
        return k5bVarQ.l.r.N.getMeasuredHeight();
    }

    @Override // defpackage.tp4
    public final void h() {
        String special_desc;
        Handler mainHandler;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
        if (playletEntity == null || (special_desc = playletEntity.getSpecial_desc()) == null || (mainHandler = AppConfig.INSTANCE.getMainHandler()) == null) {
            return;
        }
        mainHandler.postDelayed(new bw4(this, 18, k5bVarQ, special_desc), 500L);
    }

    @Override // defpackage.tp4
    public final void hide() {
        dz7 dz7Var;
        dz7 dz7Var2;
        k5b k5bVarQ = Q();
        qw4 qw4Var = null;
        if (T()) {
            if (k5bVarQ != null && (dz7Var = k5bVarQ.l) != null) {
                qw4Var = dz7Var.r;
            }
            S(qw4Var);
        } else {
            if (k5bVarQ != null && (dz7Var2 = k5bVarQ.l) != null) {
                qw4Var = dz7Var2.r;
            }
            R(qw4Var);
        }
        this.e.removeMessages(102);
        this.c = true;
    }

    @Override // defpackage.tp4
    public final void i() {
        wi wiVar;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (wiVar = k5bVarQ.c) == null) {
            return;
        }
        wiVar.s();
    }

    @Override // defpackage.tp4
    public final boolean isPlaying() {
        k5b k5bVarQ = Q();
        if (k5bVarQ != null) {
            return k5bVarQ.k();
        }
        return false;
    }

    @Override // defpackage.tp4
    public final void j(int i2, int i3) {
        wi wiVar;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (wiVar = k5bVarQ.c) == null) {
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
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        k5bVarQ.H();
        if (T()) {
            LinearLayout linearLayout = this.a.t;
            linearLayout.getClass();
            goa.s(linearLayout);
        }
    }

    @Override // defpackage.tp4
    public final void l() {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        dz7 dz7Var = k5bVarQ.l;
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        Context context = getContext();
        context.getClass();
        oq7Var.j((EpisodePlayerActivity) context, false);
        dz7Var.r.v.setImageResource(R.drawable.icon_replay2);
        dz7Var.r.v.setContentDescription(ji1.o(R.string.description_episode_status_replay));
        show();
        this.c = false;
        this.e.removeMessages(102);
    }

    @Override // defpackage.tp4
    public final void m(Float f) {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || f == null) {
            return;
        }
        float fFloatValue = f.floatValue();
        wi wiVar = k5bVarQ.c;
        if (wiVar != null) {
            wiVar.A(fFloatValue);
        }
    }

    @Override // defpackage.tp4
    public final boolean n() {
        wi wiVar;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (wiVar = k5bVarQ.c) == null) {
            return false;
        }
        return wiVar.z;
    }

    @Override // defpackage.tp4
    public final void o(boolean z) {
        if (T()) {
            LinearLayout linearLayout = this.a.t;
            linearLayout.getClass();
            linearLayout.setVisibility(z ? 0 : 8);
        }
    }

    @Override // defpackage.tp4
    public final void onStopTrackingTouch(SeekBar seekBar) {
        EpisodeEntity episodeEntityP = P();
        if (episodeEntityP == null) {
            return;
        }
        hx7 hx7Var = this.a;
        RelativeLayout relativeLayout = hx7Var.s;
        RoundImageView roundImageView = hx7Var.r;
        relativeLayout.getClass();
        relativeLayout.setVisibility(8);
        this.d = false;
        hx7Var.v.setVisibility(8);
        roundImageView.setVisibility(8);
        roundImageView.setImageBitmap(null);
        int progress = seekBar != null ? seekBar.getProgress() : 0;
        String book_id = episodeEntityP.getBook_id();
        String chapter_id = episodeEntityP.getChapter_id();
        int serial_number = episodeEntityP.getSerial_number();
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        Long l = (Long) playerContainerView2.getMViewModel().o.getValue();
        c94.B(serial_number, progress, (int) ((l != null ? l.longValue() : 0L) / 1000), book_id, chapter_id);
        k5b k5bVarQ = Q();
        if (episodeEntityP.getIs_lock() == 1 && episodeEntityP.getPreviewTimeSec() <= progress) {
            PlayerContainerView2 playerContainerView3 = this.b;
            if (playerContainerView3 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            Long l2 = (Long) playerContainerView3.getMViewModel().o.getValue();
            M(l2 != null ? l2.longValue() : ((long) progress) * 1000);
            PlayerContainerView2 playerContainerView4 = this.b;
            if (playerContainerView4 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            playerContainerView4.getMViewModel().q1 = true;
            PlayerContainerView2 playerContainerView5 = this.b;
            if (playerContainerView5 != null) {
                playerContainerView5.w0();
                return;
            } else {
                Intrinsics.h("containerView");
                throw null;
            }
        }
        if (k5bVarQ != null) {
            k5bVarQ.o(((long) progress) * 1000);
        }
        PlayerContainerView2 playerContainerView6 = this.b;
        if (playerContainerView6 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        playerContainerView6.getMViewModel().o.setValue(Long.valueOf(((long) progress) * 1000));
        if (k5bVarQ != null && k5bVarQ.k()) {
            a();
            return;
        }
        PlayerContainerView2 playerContainerView7 = this.b;
        if (playerContainerView7 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        rp4.c(playerContainerView7, false, null, false, 7);
        L();
        hide();
    }

    @Override // defpackage.tp4
    public final void p() {
        k5b k5bVarQ = Q();
        tp4.D(this, false, !(k5bVarQ != null && k5bVarQ.k()), 4);
    }

    @Override // defpackage.tp4
    public final Boolean q() {
        wi wiVar;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (wiVar = k5bVarQ.c) == null) {
            return null;
        }
        return Boolean.valueOf(wiVar.S);
    }

    @Override // defpackage.tp4
    public final void r(Bitmap bitmap) {
        bitmap.getClass();
        EpisodeEntity episodeEntityP = P();
        if (episodeEntityP == null) {
            return;
        }
        int screen_mode = episodeEntityP.getScreen_mode();
        hx7 hx7Var = this.a;
        if (screen_mode == 1) {
            ViewGroup.LayoutParams layoutParams = hx7Var.r.getLayoutParams();
            layoutParams.width = z69.a(81.0f);
            layoutParams.height = z69.a(144.0f);
        } else {
            ViewGroup.LayoutParams layoutParams2 = hx7Var.r.getLayoutParams();
            layoutParams2.width = z69.a(144.0f);
            layoutParams2.height = z69.a(81.0f);
        }
        if (this.d) {
            RoundImageView roundImageView = hx7Var.r;
            roundImageView.getClass();
            if (!goa.k(roundImageView)) {
                RoundImageView roundImageView2 = hx7Var.r;
                roundImageView2.getClass();
                roundImageView2.setVisibility(0);
            }
        }
        if (this.d) {
            hx7Var.r.setImageBitmap(bitmap);
        }
    }

    @Override // defpackage.tp4
    public final boolean s(String str) {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return false;
        }
        dz7 dz7Var = k5bVarQ.l;
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        Context context = getContext();
        context.getClass();
        oq7Var.j((EpisodePlayerActivity) context, false);
        dz7Var.r.v.setImageResource(R.drawable.icon_play2);
        dz7Var.r.v.setContentDescription(ji1.o(R.string.description_episode_status_play));
        this.c = false;
        return k5bVarQ.n(str);
    }

    @Override // defpackage.tp4
    public final void seekTo(long j) {
        k5b k5bVarQ = Q();
        if (k5bVarQ != null) {
            k5bVarQ.o(j);
        }
    }

    @Override // defpackage.tp4
    public void setCleanScreen(boolean isClean) {
        RecyclerView playerRecyclerView;
        v layoutManager;
        k5b k5bVarA;
        if (this.b == null || (layoutManager = (playerRecyclerView = getPlayerRecyclerView()).getLayoutManager()) == null) {
            return;
        }
        int childCount = layoutManager.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            if (childAt != null) {
                c0 childViewHolder = playerRecyclerView.getChildViewHolder(childAt);
                l5b l5bVar = childViewHolder instanceof l5b ? (l5b) childViewHolder : null;
                if (l5bVar != null && (k5bVarA = l5bVar.a()) != null) {
                    k5bVarA.T(getPlayerViewModel(), !isClean, true);
                    k5bVarA.l.q.setCheck(isClean);
                }
            }
        }
    }

    @Override // defpackage.tp4
    public void setContainerView(@NotNull PlayerContainerView2 view) {
        view.getClass();
        this.b = view;
        LinearLayout linearLayout = this.a.t;
        linearLayout.getClass();
        linearLayout.setVisibility(0);
        RecyclerView playerRecyclerView = getPlayerRecyclerView();
        fj7 fj7Var = this.f;
        playerRecyclerView.removeOnChildAttachStateChangeListener(fj7Var);
        getPlayerRecyclerView().addOnChildAttachStateChangeListener(fj7Var);
    }

    @Override // defpackage.tp4
    public void setEnableHide(boolean z) {
        this.c = z;
    }

    @Override // defpackage.tp4
    public void setExtSubtitleUrl(@NotNull String url) {
        url.getClass();
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        k5bVarQ.p(url);
    }

    @Override // defpackage.tp4
    public void setSubtitleViewStatus(boolean status) {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        k5bVarQ.Q(status);
    }

    @Override // defpackage.tp4
    public final void show() {
        EpisodeEntity episodeEntityP;
        k5b k5bVarQ = Q();
        if (k5bVarQ == null || (episodeEntityP = P()) == null) {
            return;
        }
        qw4 qw4Var = k5bVarQ.l.r;
        qw4Var.getClass();
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            return;
        }
        if (T()) {
            V(qw4Var);
        } else {
            U(episodeEntityP, qw4Var, k5bVarQ);
        }
        hx7 hx7Var = this.a;
        TextView textView = hx7Var.v;
        RoundImageView roundImageView = hx7Var.r;
        textView.setVisibility(8);
        roundImageView.getClass();
        roundImageView.setVisibility(8);
        roundImageView.setImageBitmap(null);
        this.d = false;
        this.e.removeMessages(102);
        PlayerContainerView2 playerContainerView3 = this.b;
        if (playerContainerView3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        EpisodeEntity episodeEntity = playerContainerView3.getMViewModel().F;
        if (episodeEntity == null || episodeEntity.getIs_lock() != 1) {
            PlayerContainerView2 playerContainerView4 = this.b;
            if (playerContainerView4 != null) {
                playerContainerView4.P(true);
            } else {
                Intrinsics.h("containerView");
                throw null;
            }
        }
    }

    @Override // defpackage.tp4
    public final void t() {
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        if (playerContainerView2.getMViewModel().E == null || ji1.t()) {
            return;
        }
        PlayerContainerView2 playerContainerView3 = this.b;
        if (playerContainerView3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        EpisodeEntity episodeEntity = playerContainerView3.getMViewModel().F;
        if (episodeEntity != null && episodeEntity.getIs_lock() == 1) {
            PlayerContainerView2 playerContainerView4 = this.b;
            if (playerContainerView4 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            if (!playerContainerView4.getMViewModel().X()) {
                PlayerContainerView2 playerContainerView5 = this.b;
                if (playerContainerView5 != null) {
                    playerContainerView5.a1();
                    return;
                } else {
                    Intrinsics.h("containerView");
                    throw null;
                }
            }
        }
        PlayerContainerView2 playerContainerView6 = this.b;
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
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        dz7 dz7Var = k5bVarQ.l;
        if (z) {
            LottieAnimationView lottieAnimationView = dz7Var.v;
            lottieAnimationView.getClass();
            lottieAnimationView.setVisibility(0);
            dz7Var.v.i();
            return;
        }
        dz7Var.v.d();
        LottieAnimationView lottieAnimationView2 = dz7Var.v;
        lottieAnimationView2.getClass();
        lottieAnimationView2.setVisibility(8);
    }

    @Override // defpackage.tp4
    public final void v() {
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        dz7 dz7Var = k5bVarQ.l;
        dz7Var.r.v.setImageResource(R.drawable.icon_pause2);
        dz7Var.r.v.setContentDescription(ji1.o(R.string.description_episode_status_pause));
    }

    @Override // defpackage.tp4
    public final void w(EpisodeEntity episodeEntity) {
        episodeEntity.getClass();
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        rv.C("PlayCommon", "updatePlay url begin");
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        playerContainerView2.getMCurrentPosition();
        PlayerContainerView2 playerContainerView3 = this.b;
        if (playerContainerView3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarQ.u(playerContainerView3.getMViewModel().G1);
        PlayerContainerView2 playerContainerView4 = this.b;
        if (playerContainerView4 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarQ.m(Float.valueOf(playerContainerView4.getMViewModel().Y0), Long.valueOf(episodeEntity.getStartPlayDuration()), true);
        PlayerContainerView2 playerContainerView5 = this.b;
        if (playerContainerView5 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        ei1 ei1Var = playerContainerView5.getMViewModel().G1;
        PlayerContainerView2 playerContainerView6 = this.b;
        if (playerContainerView6 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        PlayInfo playInfoH = playerContainerView6.getMViewModel().H1.h(episodeEntity.getChapter_id());
        PlayerContainerView2 playerContainerView7 = this.b;
        if (playerContainerView7 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        String str = playerContainerView7.getMViewModel().Z0;
        PlayerContainerView2 playerContainerView8 = this.b;
        if (playerContainerView8 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        Integer num = playerContainerView8.getMViewModel().W0;
        PlayerContainerView2 playerContainerView9 = this.b;
        if (playerContainerView9 != null) {
            k5bVarQ.c("updatePlay.needPrepare", ei1Var, playInfoH, str, num, playerContainerView9.getMViewModel().j1);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    @Override // defpackage.tp4
    public final int x(EpisodeEntity episodeEntity, boolean z) {
        wi wiVar;
        episodeEntity.getClass();
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return -1;
        }
        dz7 dz7Var = k5bVarQ.l;
        int iJ = k5bVarQ.j();
        qw4 qw4Var = dz7Var.r;
        oj2 oj2Var = dz7Var.D;
        qw4 qw4Var2 = dz7Var.r;
        qw4Var.getClass();
        String thumbnail_url = episodeEntity.getThumbnail_url();
        if (thumbnail_url != null && (wiVar = k5bVarQ.c) != null && !thumbnail_url.equals("") && wiVar.I == null) {
            wiVar.I = thumbnail_url;
        }
        if (iJ != 5) {
            PlayerContainerView2 playerContainerView2 = this.b;
            if (playerContainerView2 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            if (!playerContainerView2.isUserPause) {
                oq7 oq7Var = playerContainerView2.getMViewModel().w1;
                Context context = getContext();
                context.getClass();
                oq7Var.j((EpisodePlayerActivity) context, true);
                qw4Var.v.setImageResource(R.drawable.icon_pause2);
                dz7Var.K.setMax((int) episodeEntity.getDuration());
            }
        }
        if (!z) {
            qw4Var2.getClass();
            ImageView imageView = qw4Var2.v;
            int iJ2 = k5bVarQ.j();
            if ((episodeEntity.getIs_lock() == 1 && !k5bVarQ.k()) || iJ2 == 7 || iJ2 == 6) {
                imageView.setImageResource(R.drawable.icon_play2);
            } else if (k5bVarQ.k()) {
                imageView.setImageResource(R.drawable.icon_pause2);
            } else if (iJ2 == 8) {
                imageView.setImageResource(R.drawable.icon_replay2);
                imageView.setContentDescription(ji1.o(R.string.description_episode_status_replay));
            }
        }
        k5bVarQ.E(episodeEntity);
        PlayerContainerView2 playerContainerView3 = this.b;
        if (playerContainerView3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarQ.z(playerContainerView3.getMViewModel());
        PlayerContainerView2 playerContainerView4 = this.b;
        if (playerContainerView4 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarQ.A(playerContainerView4.getMViewModel());
        PlayerContainerView2 playerContainerView5 = this.b;
        if (playerContainerView5 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarQ.y(playerContainerView5.getMViewModel(), episodeEntity);
        PlayerContainerView2 playerContainerView6 = this.b;
        if (playerContainerView6 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        k5bVarQ.P(playerContainerView6.getMViewModel(), episodeEntity);
        View view = oj2Var.d;
        view.getClass();
        if (goa.k(view)) {
            LottieAnimationView lottieAnimationView = dz7Var.v;
            oj2Var.r.h();
            View view2 = oj2Var.d;
            view2.getClass();
            view2.setVisibility(8);
            lottieAnimationView.getClass();
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.i();
        }
        if (getPlayerViewModel().d0()) {
            View view3 = qw4Var2.d;
            view3.getClass();
            view3.setVisibility(0);
            ImageView imageView2 = qw4Var2.v;
            imageView2.getClass();
            imageView2.setVisibility(8);
        }
        List<String> vtt_lang = episodeEntity.getVtt_lang();
        if (vtt_lang != null && (!vtt_lang.isEmpty())) {
            dz7Var.r.A.setVisibility(pq8.a() ? 4 : 0);
        }
        return iJ;
    }

    @Override // defpackage.tp4
    public final void y() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        k5b k5bVarA;
        PlayerContainerView2 playerContainerView2 = this.b;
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
                PlayerContainerView2 playerContainerView3 = this.b;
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
        k5b k5bVarQ = Q();
        if (k5bVarQ == null) {
            return;
        }
        dz7 dz7Var = k5bVarQ.l;
        qw4 qw4Var = dz7Var.r;
        qw4Var.getClass();
        PlayerContainerView2 playerContainerView2 = this.b;
        if (playerContainerView2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        Context context = getContext();
        context.getClass();
        oq7Var.j((EpisodePlayerActivity) context, true);
        qw4Var.v.setImageResource(R.drawable.icon_pause2);
        dz7Var.K.setProgress(0);
        qw4Var.t.setBackgroundResource(R.drawable.icon_item_video_like_none);
        qw4Var.r.setBackgroundResource(R.drawable.icon_item_video_collect_none_40);
        qw4Var.G.setText(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        qw4Var.C.setText(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    }

    @Override // defpackage.tp4
    public final void F() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerMultipleControlView2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerMultipleControlView2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PlayerMultipleControlView2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
