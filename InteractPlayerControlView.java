package com.newleaf.app.android.victor.interackPlayer.view;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.view.RecyclerViewAtPlayer;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.b35;
import defpackage.b73;
import defpackage.c94;
import defpackage.dz7;
import defpackage.e25;
import defpackage.goa;
import defpackage.hx7;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.mq5;
import defpackage.qw4;
import defpackage.r25;
import defpackage.tc2;
import defpackage.v23;
import defpackage.w7b;
import defpackage.x05;
import defpackage.y25;
import defpackage.yn4;
import defpackage.z02;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/view/InteractPlayerControlView;", "Landroid/widget/RelativeLayout;", "Lyn4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "boolean", "", "setEnableHide", "(Z)V", "Lcom/newleaf/app/android/victor/interackPlayer/fragment/PlayerContainerFragment;", "fragment", "setContainerFragment", "(Lcom/newleaf/app/android/victor/interackPlayer/fragment/PlayerContainerFragment;)V", "Lhx7;", "a", "Lhx7;", "getMBinding", "()Lhx7;", "setMBinding", "(Lhx7;)V", "mBinding", "Lcom/newleaf/app/android/victor/interackPlayer/viewmodel/a;", "getPlayerViewModel", "()Lcom/newleaf/app/android/victor/interackPlayer/viewmodel/a;", "playerViewModel", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractPlayerControlView extends RelativeLayout implements yn4 {
    public static final /* synthetic */ int f = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public hx7 mBinding;
    public PlayerContainerFragment b;
    public boolean c;
    public boolean d;
    public final tc2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlayerControlView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.player_control_view_layout2, this, true);
        w7bVarC.getClass();
        this.mBinding = (hx7) w7bVarC;
        this.c = true;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.e = new tc2(looperMyLooper, 102, new e25(this, 0));
    }

    private final a getPlayerViewModel() {
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment != null) {
            return playerContainerFragment.J();
        }
        Intrinsics.h("containerView");
        throw null;
    }

    public final void b() {
        y25 y25VarG = g();
        if (y25VarG == null) {
            return;
        }
        y25VarG.b(getPlayerViewModel());
    }

    public final void c(InteractEntity interactEntity, InteractClipEntity interactClipEntity, boolean z) {
        interactEntity.getClass();
        y25 y25VarG = g();
        if (y25VarG == null) {
            return;
        }
        dz7 dz7Var = y25VarG.c;
        qw4 qw4Var = dz7Var.r;
        SeekBar seekBar = dz7Var.K;
        qw4Var.getClass();
        if (z) {
            qw4Var.v.setImageResource(R.drawable.icon_pause2);
            seekBar.setProgress(0);
        }
        y25VarG.d(interactEntity);
        y25VarG.b(getPlayerViewModel());
        y25VarG.c(getPlayerViewModel());
        y25VarG.a(getPlayerViewModel(), interactEntity, interactClipEntity);
        int duration = (int) interactClipEntity.getDuration();
        Integer numValueOf = Integer.valueOf(duration);
        if (duration <= 0) {
            numValueOf = null;
        }
        seekBar.setMax(numValueOf != null ? numValueOf.intValue() : 1);
    }

    public final void d() {
        if (this.c) {
            tc2 tc2Var = this.e;
            tc2Var.removeMessages(102);
            tc2Var.sendEmptyMessageDelayed(102, 3000L);
        }
    }

    public final void e() {
        InteractEntity interactEntityF;
        d();
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment == null || playerContainerFragment.m || (interactEntityF = f()) == null) {
            return;
        }
        int is_lock = interactEntityF.getIs_lock();
        PlayerContainerFragment playerContainerFragment2 = this.b;
        if (is_lock == 1) {
            if (playerContainerFragment2 != null) {
                playerContainerFragment2.i0(false);
                return;
            } else {
                Intrinsics.h("containerView");
                throw null;
            }
        }
        if (playerContainerFragment2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        boolean zP = playerContainerFragment2.P();
        PlayerContainerFragment playerContainerFragment3 = this.b;
        if (zP) {
            if (playerContainerFragment3 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            playerContainerFragment3.U("pause_on");
            k();
            m();
            getPlayerViewModel().P = true;
        } else {
            if (playerContainerFragment3 == null) {
                Intrinsics.h("containerView");
                throw null;
            }
            PlayerContainerFragment.d0(playerContainerFragment3, null, false, 7);
            l();
            h();
        }
        d();
    }

    public final InteractEntity f() {
        BaseEpisodeEntity baseEpisodeEntity;
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment != null) {
            RecyclerViewAtPlayer recyclerViewAtPlayer = ((r25) playerContainerFragment.k()).t;
            recyclerViewAtPlayer.getClass();
            q adapter = recyclerViewAtPlayer.getAdapter();
            if (adapter instanceof b35) {
                b35 b35Var = (b35) adapter;
                PlayerContainerFragment playerContainerFragment2 = this.b;
                if (playerContainerFragment2 == null) {
                    Intrinsics.h("containerView");
                    throw null;
                }
                try {
                    baseEpisodeEntity = (BaseEpisodeEntity) b35Var.a(playerContainerFragment2.j);
                } catch (Exception unused) {
                    baseEpisodeEntity = null;
                }
                if (baseEpisodeEntity instanceof InteractEntity) {
                    return (InteractEntity) baseEpisodeEntity;
                }
            }
        }
        return null;
    }

    public final y25 g() {
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment != null) {
            RecyclerViewAtPlayer recyclerViewAtPlayer = ((r25) playerContainerFragment.k()).t;
            recyclerViewAtPlayer.getClass();
            v layoutManager = recyclerViewAtPlayer.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                PlayerContainerFragment playerContainerFragment2 = this.b;
                if (playerContainerFragment2 == null) {
                    Intrinsics.h("containerView");
                    throw null;
                }
                c0 c0VarFindViewHolderForLayoutPosition = recyclerViewAtPlayer.findViewHolderForLayoutPosition(playerContainerFragment2.j);
                if (c0VarFindViewHolderForLayoutPosition == null) {
                    c0VarFindViewHolderForLayoutPosition = recyclerViewAtPlayer.findViewHolderForLayoutPosition(linearLayoutManager.findFirstVisibleItemPosition());
                }
                if (c0VarFindViewHolderForLayoutPosition instanceof y25) {
                    return (y25) c0VarFindViewHolderForLayoutPosition;
                }
            }
        }
        return null;
    }

    @NotNull
    public final hx7 getMBinding() {
        return this.mBinding;
    }

    public final void h() {
        y25 y25VarG = g();
        if (y25VarG == null) {
            return;
        }
        View view = y25VarG.c.r.d;
        view.getClass();
        goa.i(view);
        LinearLayout linearLayout = this.mBinding.t;
        linearLayout.getClass();
        goa.i(linearLayout);
        this.e.removeMessages(102);
        this.c = true;
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment != null) {
            if (playerContainerFragment != null) {
                playerContainerFragment.D(false);
            } else {
                Intrinsics.h("containerView");
                throw null;
            }
        }
    }

    public final void i(int i2, boolean z) {
        InteractClipEntity interactClipEntity;
        InteractEntity interactEntity = getPlayerViewModel().s;
        if (interactEntity == null || (interactClipEntity = getPlayerViewModel().t) == null || !z || interactEntity.getIs_lock() == 1) {
            return;
        }
        this.mBinding.v.setVisibility(0);
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        playerContainerFragment.L();
        TextView textView = this.mBinding.v;
        textView.getClass();
        v23 v23Var = new v23();
        v23Var.a(mq5.b0(i2).concat(" / "), null);
        v23Var.a(mq5.b0(interactClipEntity.getDuration()), new b73(26));
        Unit unit = Unit.a;
        textView.setText(v23Var.a);
    }

    public final void j(SeekBar seekBar) {
        InteractEntity interactEntityF = f();
        if (interactEntityF == null) {
            return;
        }
        RelativeLayout relativeLayout = this.mBinding.s;
        relativeLayout.getClass();
        relativeLayout.setVisibility(8);
        this.d = false;
        this.mBinding.v.setVisibility(8);
        this.mBinding.r.setVisibility(8);
        this.mBinding.r.setImageBitmap(null);
        int progress = seekBar.getProgress();
        String book_id = interactEntityF.getBook_id();
        String chapter_id = interactEntityF.getChapter_id();
        int serial_number = interactEntityF.getSerial_number();
        Long l = (Long) getPlayerViewModel().g.getValue();
        c94.B(serial_number, progress, (int) ((l != null ? l.longValue() : 0L) / 1000), book_id, chapter_id);
        if (interactEntityF.getIs_lock() == 1) {
            Long l2 = (Long) getPlayerViewModel().g.getValue();
            long jLongValue = l2 != null ? l2.longValue() : ((long) progress) * 1000;
            y25 y25VarG = g();
            if (y25VarG == null || this.d) {
                return;
            }
            y25VarG.c.K.setProgress((int) (jLongValue / 1000));
            return;
        }
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        long j = ((long) progress) * 1000;
        playerContainerFragment.L().h(j);
        getPlayerViewModel().g.setValue(Long.valueOf(j));
        PlayerContainerFragment playerContainerFragment2 = this.b;
        if (playerContainerFragment2 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        if (playerContainerFragment2.P()) {
            d();
            return;
        }
        PlayerContainerFragment playerContainerFragment3 = this.b;
        if (playerContainerFragment3 == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        PlayerContainerFragment.d0(playerContainerFragment3, null, false, 7);
        l();
        h();
    }

    public final void k() {
        y25 y25VarG = g();
        if (y25VarG == null) {
            return;
        }
        dz7 dz7Var = y25VarG.c;
        dz7Var.r.v.setImageResource(R.drawable.icon_play2);
        dz7Var.r.v.setContentDescription(ji1.o(R.string.description_episode_status_play));
        this.c = false;
        ImageView imageView = dz7Var.r.v;
        imageView.getClass();
        goa.s(imageView);
    }

    public final void l() {
        y25 y25VarG = g();
        if (y25VarG == null) {
            return;
        }
        dz7 dz7Var = y25VarG.c;
        dz7Var.r.v.setImageResource(R.drawable.icon_pause2);
        dz7Var.r.v.setContentDescription(ji1.o(R.string.description_episode_status_pause));
        this.c = true;
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment != null) {
            playerContainerFragment.J().P = false;
        }
    }

    public final void m() {
        y25 y25VarG = g();
        if (y25VarG == null) {
            return;
        }
        qw4 qw4Var = y25VarG.c.r;
        qw4Var.getClass();
        View view = qw4Var.d;
        view.getClass();
        if (!goa.k(view)) {
            a playerViewModel = getPlayerViewModel();
            playerViewModel.getClass();
            InteractClipEntity interactClipEntity = playerViewModel.t;
            if (interactClipEntity == null || !x05.b(interactClipEntity)) {
                view.getClass();
                view.setVisibility(0);
                ImageView imageView = qw4Var.v;
                imageView.getClass();
                imageView.setVisibility(0);
                LinearLayout linearLayout = this.mBinding.t;
                linearLayout.getClass();
                linearLayout.setVisibility(0);
            }
        }
        this.mBinding.v.setVisibility(8);
        RoundImageView roundImageView = this.mBinding.r;
        roundImageView.getClass();
        roundImageView.setVisibility(8);
        this.mBinding.r.setImageBitmap(null);
        this.d = false;
        this.e.removeMessages(102);
        if (this.b != null) {
            InteractEntity interactEntity = getPlayerViewModel().s;
            if (interactEntity == null || interactEntity.getIs_lock() != 1) {
                PlayerContainerFragment playerContainerFragment = this.b;
                if (playerContainerFragment != null) {
                    playerContainerFragment.D(true);
                } else {
                    Intrinsics.h("containerView");
                    throw null;
                }
            }
        }
    }

    public final void n(String str, boolean z) {
        PlayerContainerFragment playerContainerFragment = this.b;
        if (playerContainerFragment == null) {
            Intrinsics.h("containerView");
            throw null;
        }
        playerContainerFragment.U(str);
        k();
        m();
        PlayerContainerFragment playerContainerFragment2 = this.b;
        if (playerContainerFragment2 != null) {
            playerContainerFragment2.J().P = z;
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    public final void o(boolean z, boolean z2) {
        InteractEntity interactEntityF;
        a playerViewModel = getPlayerViewModel();
        playerViewModel.getClass();
        InteractClipEntity interactClipEntity = playerViewModel.t;
        if (interactClipEntity != null && x05.b(interactClipEntity)) {
            LinearLayout linearLayout = this.mBinding.t;
            linearLayout.getClass();
            boolean zK = goa.k(linearLayout);
            hx7 hx7Var = this.mBinding;
            if (zK) {
                LinearLayout linearLayout2 = hx7Var.t;
                linearLayout2.getClass();
                linearLayout2.setVisibility(8);
                return;
            } else {
                LinearLayout linearLayout3 = hx7Var.t;
                linearLayout3.getClass();
                linearLayout3.setVisibility(0);
                return;
            }
        }
        y25 y25VarG = g();
        if (y25VarG == null || (interactEntityF = f()) == null) {
            return;
        }
        qw4 qw4Var = y25VarG.c.r;
        qw4Var.getClass();
        ImageView imageView = qw4Var.v;
        View view = qw4Var.d;
        if (!z) {
            if (!z2) {
                view.getClass();
                view.setVisibility(8);
                LinearLayout linearLayout4 = this.mBinding.t;
                linearLayout4.getClass();
                linearLayout4.setVisibility(8);
                PlayerContainerFragment playerContainerFragment = this.b;
                if (playerContainerFragment != null) {
                    playerContainerFragment.D(false);
                    return;
                } else {
                    Intrinsics.h("containerView");
                    throw null;
                }
            }
            lt8.a.K0(interactEntityF.getSerial_number(), interactEntityF.getBook_id(), interactEntityF.getChapter_id(), interactEntityF.getT_book_id());
            view.getClass();
            view.setVisibility(0);
            imageView.getClass();
            imageView.setVisibility(0);
            LinearLayout linearLayout5 = this.mBinding.t;
            linearLayout5.getClass();
            linearLayout5.setVisibility(0);
            y25VarG.d(interactEntityF);
            y25VarG.b(getPlayerViewModel());
            y25VarG.c(getPlayerViewModel());
            d();
            PlayerContainerFragment playerContainerFragment2 = this.b;
            if (playerContainerFragment2 != null) {
                playerContainerFragment2.D(true);
                return;
            } else {
                Intrinsics.h("containerView");
                throw null;
            }
        }
        view.getClass();
        if (goa.k(view)) {
            view.getClass();
            view.setVisibility(8);
            LinearLayout linearLayout6 = this.mBinding.t;
            linearLayout6.getClass();
            linearLayout6.setVisibility(8);
            PlayerContainerFragment playerContainerFragment3 = this.b;
            if (playerContainerFragment3 != null) {
                playerContainerFragment3.D(false);
                return;
            } else {
                Intrinsics.h("containerView");
                throw null;
            }
        }
        lt8.a.K0(interactEntityF.getSerial_number(), interactEntityF.getBook_id(), interactEntityF.getChapter_id(), interactEntityF.getT_book_id());
        view.getClass();
        view.setVisibility(0);
        imageView.getClass();
        imageView.setVisibility(0);
        LinearLayout linearLayout7 = this.mBinding.t;
        linearLayout7.getClass();
        linearLayout7.setVisibility(0);
        y25VarG.d(interactEntityF);
        y25VarG.b(getPlayerViewModel());
        y25VarG.c(getPlayerViewModel());
        d();
        PlayerContainerFragment playerContainerFragment4 = this.b;
        if (playerContainerFragment4 != null) {
            playerContainerFragment4.D(true);
        } else {
            Intrinsics.h("containerView");
            throw null;
        }
    }

    public void setContainerFragment(@NotNull PlayerContainerFragment fragment) {
        fragment.getClass();
        this.b = fragment;
    }

    public void setEnableHide(boolean z) {
        this.c = z;
    }

    public final void setMBinding(@NotNull hx7 hx7Var) {
        hx7Var.getClass();
        this.mBinding = hx7Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractPlayerControlView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractPlayerControlView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ InteractPlayerControlView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
