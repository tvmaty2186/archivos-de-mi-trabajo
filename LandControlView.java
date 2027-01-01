package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.c35;
import defpackage.dz7;
import defpackage.goa;
import defpackage.gx7;
import defpackage.i2b;
import defpackage.ji1;
import defpackage.k5b;
import defpackage.ln5;
import defpackage.lt8;
import defpackage.m03;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.on5;
import defpackage.qy9;
import defpackage.tp4;
import defpackage.v23;
import defpackage.w34;
import defpackage.w7b;
import defpackage.wi;
import defpackage.xxa;
import defpackage.z02;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R*\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011R\u0016\u0010'\u001a\u0004\u0018\u00010$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/player/view/LandControlView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "", "a", "Lkotlin/jvm/functions/Function0;", "getOnClickCatalog", "()Lkotlin/jvm/functions/Function0;", "setOnClickCatalog", "(Lkotlin/jvm/functions/Function0;)V", "onClickCatalog", "b", "getOnClickSpeed", "setOnClickSpeed", "onClickSpeed", "c", "getShowUnlockPanel", "setShowUnlockPanel", "showUnlockPanel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getDoubleClickListener", "setDoubleClickListener", "doubleClickListener", "Ltp4;", "e", "getGetPlayerControl", "setGetPlayerControl", "getPlayerControl", "Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "getCurEpisodeEntity", "()Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "curEpisodeEntity", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LandControlView extends RelativeLayout {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function0 onClickCatalog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function0 onClickSpeed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function0 showUnlockPanel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function0 doubleClickListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function0 getPlayerControl;
    public boolean f;
    public Animation g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Animation f2243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gx7 f2244i;
    public k5b j;
    public h k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandControlView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.player_control_view_land, this, true);
        w7bVarC.getClass();
        this.f2244i = (gx7) w7bVarC;
    }

    public static Unit a(LandControlView landControlView) {
        tp4 tp4Var;
        mr6 mr6Var;
        h hVar = landControlView.k;
        if ((hVar == null || (mr6Var = hVar.b0) == null) ? false : Intrinsics.b(mr6Var.getValue(), Boolean.TRUE)) {
            Function0 function0 = landControlView.getPlayerControl;
            if (function0 != null && (tp4Var = (tp4) function0.invoke()) != null) {
                tp4Var.a();
            }
            EpisodeEntity curEpisodeEntity = landControlView.getCurEpisodeEntity();
            if (curEpisodeEntity != null) {
                boolean z = curEpisodeEntity.getIs_like() == 0;
                if (z) {
                    curEpisodeEntity.set_like(1);
                    curEpisodeEntity.setLike_count(curEpisodeEntity.getLike_count() + 1);
                } else {
                    curEpisodeEntity.set_like(0);
                    curEpisodeEntity.setLike_count(curEpisodeEntity.getLike_count() - 1);
                }
                if (z) {
                    i2b.b();
                }
                landControlView.e(curEpisodeEntity, false);
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, z ? "api/video/chapter/like" : "api/video/chapter/unlike", new LandControlView$clickLike$1(z, curEpisodeEntity, landControlView, null), new LandControlView$clickLike$2(z, curEpisodeEntity, landControlView, null));
            }
        }
        return Unit.a;
    }

    public static Unit b(LandControlView landControlView) {
        PlayletEntity playletEntity;
        PlayletEntity playletEntity2;
        PlayletEntity playletEntity3;
        PlayletEntity playletEntity4;
        PlayletEntity playletEntity5;
        tp4 tp4Var;
        mr6 mr6Var;
        h hVar = landControlView.k;
        if ((hVar == null || (mr6Var = hVar.b0) == null) ? false : Intrinsics.b(mr6Var.getValue(), Boolean.TRUE)) {
            Function0 function0 = landControlView.getPlayerControl;
            if (function0 != null && (tp4Var = (tp4) function0.invoke()) != null) {
                tp4Var.a();
            }
            EpisodeEntity curEpisodeEntity = landControlView.getCurEpisodeEntity();
            if (curEpisodeEntity != null) {
                Context context = landControlView.getContext();
                context.getClass();
                h hVar2 = landControlView.k;
                boolean z = (hVar2 == null || (playletEntity5 = hVar2.E) == null || playletEntity5.is_collect() != 0) ? false : true;
                if (z) {
                    curEpisodeEntity.set_collect(1);
                    curEpisodeEntity.setCollect_count(curEpisodeEntity.getCollect_count() + 1);
                    h hVar3 = landControlView.k;
                    if (hVar3 != null && (playletEntity4 = hVar3.E) != null) {
                        playletEntity4.set_collect(1);
                        playletEntity4.setCollect_count(playletEntity4.getCollect_count() + 1);
                    }
                } else {
                    curEpisodeEntity.set_collect(0);
                    curEpisodeEntity.setCollect_count(curEpisodeEntity.getCollect_count() - 1);
                    h hVar4 = landControlView.k;
                    if (hVar4 != null && (playletEntity = hVar4.E) != null) {
                        playletEntity.set_collect(0);
                        playletEntity.setCollect_count(playletEntity.getCollect_count() - 1);
                    }
                }
                if (z) {
                    i2b.b();
                }
                EpisodeEntity curEpisodeEntity2 = landControlView.getCurEpisodeEntity();
                if (curEpisodeEntity2 != null) {
                    landControlView.e(curEpisodeEntity2, true);
                }
                CollectBookEntity collectBookEntity = new CollectBookEntity();
                CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                String book_id = curEpisodeEntity.getBook_id();
                Lazy lazy = qy9.a;
                if (book_id == null) {
                    book_id = "";
                }
                collectBookEntity.setKey(companion.getKey(book_id));
                collectBookEntity.setBookId(curEpisodeEntity.getBook_id());
                collectBookEntity.setBookType(curEpisodeEntity.getBook_type());
                collectBookEntity.setTBookId(curEpisodeEntity.getT_book_id());
                collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                h hVar5 = landControlView.k;
                collectBookEntity.setBookTitle((hVar5 == null || (playletEntity3 = hVar5.E) == null) ? null : playletEntity3.getBook_title());
                h hVar6 = landControlView.k;
                collectBookEntity.setBookPic((hVar6 == null || (playletEntity2 = hVar6.E) == null) ? null : playletEntity2.getBook_pic());
                collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                collectBookEntity.setIsSyncNetwork(false);
                String chapter_id = curEpisodeEntity.getChapter_id();
                int serial_number = curEpisodeEntity.getSerial_number();
                AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                int video_type = curEpisodeEntity.getVideo_type();
                h hVar7 = landControlView.k;
                net.a.b(collectBookEntity, z, chapter_id, serial_number, "chap_play_scene", "player", appCompatActivity, 0, video_type, "player_tool", hVar7 != null ? hVar7.R0 : null, hVar7 != null ? hVar7.x1 : null, 640);
            }
        }
        return Unit.a;
    }

    private final EpisodeEntity getCurEpisodeEntity() {
        h hVar = this.k;
        if (hVar != null) {
            return hVar.F;
        }
        return null;
    }

    public final void c() {
        PlayletEntity playletEntity;
        PlayletEntity playletEntity2;
        gx7 gx7Var = this.f2244i;
        AppCompatTextView appCompatTextView = gx7Var.D;
        appCompatTextView.getClass();
        w34.r(appCompatTextView);
        AppCompatTextView appCompatTextView2 = gx7Var.D;
        h hVar = this.k;
        appCompatTextView2.setText(mq5.r((hVar == null || (playletEntity2 = hVar.E) == null) ? 0L : playletEntity2.getCollect_count()));
        h hVar2 = this.k;
        if (hVar2 == null || (playletEntity = hVar2.E) == null || playletEntity.is_collect() != 1) {
            gx7Var.r.setBackgroundResource(R.drawable.icon_item_video_collect_none);
            gx7Var.r.setContentDescription(ji1.o(R.string.description_collect));
        } else {
            gx7Var.r.setBackgroundResource(R.drawable.icon_item_video_collect_40);
            gx7Var.r.setContentDescription(ji1.o(R.string.description_un_collect));
        }
    }

    public final void d(EpisodeEntity episodeEntity, boolean z) {
        wi wiVar;
        episodeEntity.getClass();
        k5b k5bVar = this.j;
        if (k5bVar == null) {
            return;
        }
        int iJ = k5bVar.j();
        gx7 gx7Var = this.f2244i;
        if (iJ != 5) {
            gx7Var.t.setImageResource(R.drawable.icon_pause2);
            gx7Var.t.setContentDescription(ji1.o(R.string.description_episode_status_pause));
        }
        if (z) {
            TextView textView = gx7Var.H;
            SeekBar seekBar = gx7Var.B;
            textView.setText("00:00");
            gx7Var.K.setText(mq5.b0(episodeEntity.getDuration()));
            seekBar.setProgress(0);
            seekBar.setMax((int) episodeEntity.getDuration());
        }
        int iJ2 = k5bVar.j();
        if ((episodeEntity.getIs_lock() == 1 && !k5bVar.k() && iJ2 != 4) || iJ2 == 7 || iJ2 == 6) {
            gx7Var.t.setImageResource(R.drawable.icon_play2);
        } else if (k5bVar.k()) {
            gx7Var.t.setImageResource(R.drawable.icon_pause2);
        } else if (iJ2 == 8) {
            gx7Var.t.setImageResource(R.drawable.icon_replay2);
            gx7Var.t.setContentDescription(ji1.o(R.string.description_episode_status_replay));
        }
        TextView textView2 = gx7Var.G;
        h hVar = this.k;
        textView2.setText((hVar != null ? Float.valueOf(hVar.Y0) : 1) + "x");
        String thumbnail_url = episodeEntity.getThumbnail_url();
        if (thumbnail_url != null && (wiVar = k5bVar.c) != null && !thumbnail_url.equals("") && wiVar.I == null) {
            wiVar.I = thumbnail_url;
        }
        g();
        f(episodeEntity);
        c();
        o(k5bVar);
    }

    public final void e(EpisodeEntity episodeEntity, boolean z) {
        PlayletEntity playletEntity;
        gx7 gx7Var = this.f2244i;
        if (z) {
            AppCompatTextView appCompatTextView = gx7Var.D;
            appCompatTextView.getClass();
            w34.r(appCompatTextView);
            AppCompatTextView appCompatTextView2 = gx7Var.D;
            h hVar = this.k;
            appCompatTextView2.setText(mq5.r((hVar == null || (playletEntity = hVar.E) == null) ? 0L : playletEntity.getCollect_count()));
        } else {
            AppCompatTextView appCompatTextView3 = gx7Var.F;
            appCompatTextView3.getClass();
            w34.r(appCompatTextView3);
            gx7Var.F.setText(mq5.r(episodeEntity.getLike_count()));
        }
        if (this.g == null) {
            this.g = AnimationUtils.loadAnimation(getContext(), R.anim.baner_text_anim_click_in);
        }
        Animation animation = this.g;
        if (animation != null) {
            animation.setDuration(120L);
        }
        Animation animation2 = this.g;
        if (animation2 != null) {
            animation2.setAnimationListener(new on5(this, z, episodeEntity));
        }
        if (z) {
            gx7Var.r.startAnimation(this.g);
        } else {
            gx7Var.s.startAnimation(this.g);
        }
    }

    public final void f(EpisodeEntity episodeEntity) {
        gx7 gx7Var = this.f2244i;
        AppCompatTextView appCompatTextView = gx7Var.F;
        appCompatTextView.getClass();
        w34.r(appCompatTextView);
        gx7Var.F.setText(mq5.r(episodeEntity.getLike_count()));
        if (episodeEntity.getIs_like() == 1) {
            gx7Var.s.setBackgroundResource(R.drawable.icon_item_video_like);
            gx7Var.s.setContentDescription(ji1.o(R.string.description_dislike));
        } else {
            gx7Var.s.setBackgroundResource(R.drawable.item_video_like_none_land);
            gx7Var.s.setContentDescription(ji1.o(R.string.description_like));
        }
    }

    public final void g() {
        EpisodeEntity episodeEntity;
        PlayletEntity playletEntity;
        PlayletEntity playletEntity2;
        gx7 gx7Var = this.f2244i;
        TextView textView = gx7Var.E;
        TextView textView2 = gx7Var.C;
        h hVar = this.k;
        textView.setText((hVar == null || (playletEntity2 = hVar.E) == null) ? null : playletEntity2.getBook_title());
        h hVar2 = this.k;
        if (hVar2 == null || (episodeEntity = hVar2.F) == null || (playletEntity = hVar2.E) == null) {
            return;
        }
        textView2.getClass();
        textView2.getClass();
        w34.k(textView2, new ln5(episodeEntity, playletEntity, hVar2, 0));
    }

    @Nullable
    public final Function0<Unit> getDoubleClickListener() {
        return this.doubleClickListener;
    }

    @Nullable
    public final Function0<tp4> getGetPlayerControl() {
        return this.getPlayerControl;
    }

    @Nullable
    public final Function0<Unit> getOnClickCatalog() {
        return this.onClickCatalog;
    }

    @Nullable
    public final Function0<Unit> getOnClickSpeed() {
        return this.onClickSpeed;
    }

    @Nullable
    public final Function0<Unit> getShowUnlockPanel() {
        return this.showUnlockPanel;
    }

    public final void h() {
        EpisodeEntity episodeEntity;
        h hVar;
        h hVar2 = this.k;
        if (hVar2 == null || (episodeEntity = hVar2.F) == null || episodeEntity.getIs_lock() != 1 || (hVar = this.k) == null || hVar.w(null)) {
            Function0 function0 = this.onClickSpeed;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Function0 function1 = this.showUnlockPanel;
        if (function1 != null) {
            function1.invoke();
        }
    }

    public final void i() {
        ImageView imageView = this.f2244i.t;
        imageView.getClass();
        goa.s(imageView);
        setVisibility(8);
        Animation animation = this.g;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.f2243h;
        if (animation2 != null) {
            animation2.cancel();
        }
    }

    public final void j(int i2, boolean z) {
        tp4 tp4Var;
        EpisodeEntity curEpisodeEntity;
        if (z && ((curEpisodeEntity = getCurEpisodeEntity()) == null || curEpisodeEntity.getIs_lock() != 1)) {
            gx7 gx7Var = this.f2244i;
            gx7Var.J.setVisibility(0);
            k5b k5bVar = this.j;
            if (k5bVar != null) {
                long j = ((long) i2) * 1000;
                wi wiVar = k5bVar.c;
                if (wiVar != null) {
                    wiVar.q(j);
                }
            }
            TextView textView = gx7Var.J;
            textView.getClass();
            v23 v23Var = new v23();
            v23Var.a(mq5.b0(i2), new c35(7));
            EpisodeEntity curEpisodeEntity2 = getCurEpisodeEntity();
            v23Var.a(" / ".concat(mq5.b0(curEpisodeEntity2 != null ? curEpisodeEntity2.getDuration() : 0L)), new c35(5));
            Unit unit = Unit.a;
            textView.setText(v23Var.a);
        }
        Function0 function0 = this.getPlayerControl;
        if (function0 == null || (tp4Var = (tp4) function0.invoke()) == null) {
            return;
        }
        tp4Var.I(i2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ec, code lost:
    
        if ((r6 != null ? r6.getPreviewTimeSec() : 0) > r11) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(android.widget.SeekBar r11) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.LandControlView.k(android.widget.SeekBar):void");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    public final void l() {
        SeekBar seekBar = this.f2244i.B;
        EpisodeEntity curEpisodeEntity = getCurEpisodeEntity();
        boolean z = true;
        if (curEpisodeEntity != null && curEpisodeEntity.getIs_lock() == 1) {
            h hVar = this.k;
            if (hVar != null) {
                mr6 mr6Var = h.h2;
                if (!hVar.w(null)) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        seekBar.setEnabled(z);
    }

    public final void m() {
        if (getVisibility() == 8) {
            setVisibility(0);
        }
        gx7 gx7Var = this.f2244i;
        SeekBar seekBar = gx7Var.B;
        ImageView imageView = gx7Var.v;
        TextView textView = gx7Var.G;
        RoundImageView roundImageView = gx7Var.u;
        ConcurrentHashMap concurrentHashMap = m03.a;
        Context context = getContext();
        context.getClass();
        seekBar.setThumb(m03.b(context, R.drawable.seekbar_thumb));
        SeekBar seekBar2 = gx7Var.B;
        Context context2 = getContext();
        context2.getClass();
        seekBar2.setProgressDrawable(m03.b(context2, R.drawable.seekbar_bg));
        this.f = false;
        gx7Var.J.setVisibility(8);
        roundImageView.setVisibility(8);
        roundImageView.setImageBitmap(null);
        l();
        EpisodeEntity curEpisodeEntity = getCurEpisodeEntity();
        if (curEpisodeEntity == null || !curEpisodeEntity.isComplete()) {
            textView.getClass();
            textView.setVisibility(0);
            imageView.getClass();
            imageView.setVisibility(0);
            return;
        }
        textView.getClass();
        textView.setVisibility(8);
        imageView.getClass();
        imageView.setVisibility(8);
    }

    public final void n(boolean z, boolean z2, boolean z3) {
        gx7 gx7Var = this.f2244i;
        if (z && z3) {
            if (getVisibility() == 0) {
                setVisibility(8);
                return;
            }
            setVisibility(0);
            RelativeLayout relativeLayout = gx7Var.x;
            relativeLayout.getClass();
            relativeLayout.setVisibility(8);
            return;
        }
        l();
        EpisodeEntity curEpisodeEntity = getCurEpisodeEntity();
        if (curEpisodeEntity != null) {
            ImageView imageView = gx7Var.v;
            imageView.getClass();
            imageView.setVisibility(0);
            TextView textView = gx7Var.G;
            textView.getClass();
            textView.setVisibility(0);
            gx7Var.K.setText(mq5.b0(curEpisodeEntity.getDuration()));
            gx7Var.B.setMax((int) curEpisodeEntity.getDuration());
            RelativeLayout relativeLayout2 = gx7Var.x;
            relativeLayout2.getClass();
            relativeLayout2.setVisibility(0);
            if (z) {
                if (getVisibility() == 0) {
                    setVisibility(8);
                    return;
                }
                lt8.a.K0(curEpisodeEntity.getSerial_number(), curEpisodeEntity.getBook_id(), curEpisodeEntity.getChapter_id(), curEpisodeEntity.getT_book_id());
                setVisibility(0);
                f(curEpisodeEntity);
                c();
                return;
            }
            if (!z2) {
                setVisibility(8);
                return;
            }
            lt8.a.K0(curEpisodeEntity.getSerial_number(), curEpisodeEntity.getBook_id(), curEpisodeEntity.getChapter_id(), curEpisodeEntity.getT_book_id());
            setVisibility(0);
            f(curEpisodeEntity);
            c();
        }
    }

    public final void o(k5b k5bVar) {
        dz7 dz7Var = k5bVar.l;
        dz7 dz7Var2 = k5bVar.l;
        LottieAnimationView lottieAnimationView = dz7Var.v;
        lottieAnimationView.getClass();
        if (goa.k(lottieAnimationView)) {
            dz7Var2.v.d();
            LottieAnimationView lottieAnimationView2 = dz7Var2.v;
            lottieAnimationView2.getClass();
            goa.i(lottieAnimationView2);
            ImageView imageView = this.f2244i.t;
            imageView.getClass();
            goa.i(imageView);
            View view = dz7Var2.D.d;
            view.getClass();
            goa.s(view);
            dz7Var2.D.r.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animation animation = this.g;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.f2243h;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.g;
        if (animation3 != null) {
            animation3.setAnimationListener(null);
        }
        Animation animation4 = this.f2243h;
        if (animation4 != null) {
            animation4.setAnimationListener(null);
        }
        gx7 gx7Var = this.f2244i;
        gx7Var.s.clearAnimation();
        gx7Var.r.clearAnimation();
        this.g = null;
        this.f2243h = null;
    }

    public final void setDoubleClickListener(@Nullable Function0<Unit> function0) {
        this.doubleClickListener = function0;
    }

    public final void setGetPlayerControl(@Nullable Function0<? extends tp4> function0) {
        this.getPlayerControl = function0;
    }

    public final void setOnClickCatalog(@Nullable Function0<Unit> function0) {
        this.onClickCatalog = function0;
    }

    public final void setOnClickSpeed(@Nullable Function0<Unit> function0) {
        this.onClickSpeed = function0;
    }

    public final void setShowUnlockPanel(@Nullable Function0<Unit> function0) {
        this.showUnlockPanel = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LandControlView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LandControlView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ LandControlView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
