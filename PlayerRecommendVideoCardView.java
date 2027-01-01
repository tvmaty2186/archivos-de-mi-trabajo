package com.newleaf.app.android.victor.player.ad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.player.ad.d;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.SwitchBookBean;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.ei1;
import defpackage.fe;
import defpackage.ft6;
import defpackage.goa;
import defpackage.ib;
import defpackage.iy4;
import defpackage.j72;
import defpackage.jc7;
import defpackage.jg0;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.kf5;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.m2b;
import defpackage.mq5;
import defpackage.n39;
import defpackage.nq8;
import defpackage.nw7;
import defpackage.qr5;
import defpackage.r97;
import defpackage.rh1;
import defpackage.rv;
import defpackage.sp4;
import defpackage.u57;
import defpackage.uy7;
import defpackage.vy7;
import defpackage.w34;
import defpackage.wi;
import defpackage.x94;
import defpackage.yr1;
import defpackage.yt9;
import defpackage.z69;
import defpackage.zo6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.VictorApiUtils$addCollectBook$job$3;
import net.VictorApiUtils$addCollectBook$job$4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR#\u0010\u0016\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010.\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\n\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/view/PlayerRecommendVideoCardView;", "Lcom/newleaf/app/android/victor/player/ad/view/BaseVideoCardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getReportStoryId", "()Ljava/lang/String;", "", "isCollect", "", "setCollect", "(I)V", "Lkf5;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lkf5;", "mBinding", "Lwi;", "t", "getPlayerManager", "()Lwi;", "playerManager", "Lei1;", "u", "getPlayerPool", "()Lei1;", "playerPool", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "x", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "getItem", "()Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "setItem", "(Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;)V", "item", "y", "Ljava/lang/String;", "getPlayerUrl", "setPlayerUrl", "(Ljava/lang/String;)V", "playerUrl", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerRecommendVideoCardView extends BaseVideoCardView {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy playerManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy playerPool;
    public final vy7 v;
    public final vy7 w;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public HallBookBean item;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public String playerUrl;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v4, types: [vy7] */
    /* JADX WARN: Type inference failed for: r3v5, types: [vy7] */
    public PlayerRecommendVideoCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        final int i2 = 1;
        this.mBinding = a.b(new nw7(this, i2));
        this.playerManager = a.b(new ib(context, 13));
        this.playerPool = a.b(new r97(17));
        final int i3 = 0;
        this.v = new jc7(this) { // from class: vy7
            public final /* synthetic */ PlayerRecommendVideoCardView b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        int i5 = PlayerRecommendVideoCardView.A;
                        str.getClass();
                        playerRecommendVideoCardView.F(str, true);
                        break;
                    default:
                        int i6 = PlayerRecommendVideoCardView.A;
                        str.getClass();
                        playerRecommendVideoCardView.F(str, false);
                        break;
                }
            }
        };
        this.w = new jc7(this) { // from class: vy7
            public final /* synthetic */ PlayerRecommendVideoCardView b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i2;
                PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        int i5 = PlayerRecommendVideoCardView.A;
                        str.getClass();
                        playerRecommendVideoCardView.F(str, true);
                        break;
                    default:
                        int i6 = PlayerRecommendVideoCardView.A;
                        str.getClass();
                        playerRecommendVideoCardView.F(str, false);
                        break;
                }
            }
        };
    }

    public static sp4 A(HallBookBean hallBookBean) {
        String chapter_id;
        String chapter_id2;
        String str = "";
        if (hallBookBean.getBook_type() == 2) {
            InteractPlayletEntity interactPlayletEntity = new InteractPlayletEntity(hallBookBean.getBook_id(), 0, null, 6, null);
            interactPlayletEntity.setT_book_id(hallBookBean.getT_book_id());
            String book_title = hallBookBean.getBook_title();
            if (book_title == null) {
                book_title = "";
            }
            interactPlayletEntity.setBook_title(book_title);
            String book_pic = hallBookBean.getBook_pic();
            if (book_pic == null) {
                book_pic = "";
            }
            interactPlayletEntity.setBook_pic(book_pic);
            String special_desc = hallBookBean.getSpecial_desc();
            if (special_desc == null) {
                special_desc = "";
            }
            interactPlayletEntity.setSpecial_desc(special_desc);
            interactPlayletEntity.setTag_list(hallBookBean.getTag_list());
            interactPlayletEntity.setCast(hallBookBean.getCast());
            InteractEntity interactEntity = new InteractEntity(0, 0, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, null, null, null, 0, 0L, 67108863, null);
            interactEntity.setBook_id(hallBookBean.getBook_id());
            StartPlay start_play = hallBookBean.getStart_play();
            if (start_play != null && (chapter_id2 = start_play.getChapter_id()) != null) {
                str = chapter_id2;
            }
            interactEntity.setChapter_id(str);
            StartPlay start_play2 = hallBookBean.getStart_play();
            interactEntity.setSerial_number(start_play2 != null ? start_play2.getChapter_index() : -1);
            interactEntity.setT_book_id(hallBookBean.getT_book_id());
            interactEntity.setVideo_type(hallBookBean.getVideo_type());
            interactEntity.set_lock(hallBookBean.getIs_lock());
            interactPlayletEntity.setCurEpisodeEntity(interactEntity);
            return interactPlayletEntity;
        }
        PlayletEntity playletEntity = new PlayletEntity(hallBookBean.getBook_id(), 0, null, null, 14, null);
        playletEntity.setT_book_id(hallBookBean.getT_book_id());
        int book_type = hallBookBean.getBook_type();
        Integer numValueOf = Integer.valueOf(book_type);
        if (book_type <= 0) {
            numValueOf = null;
        }
        playletEntity.setBook_type(numValueOf != null ? numValueOf.intValue() : 1);
        String book_title2 = hallBookBean.getBook_title();
        if (book_title2 == null) {
            book_title2 = "";
        }
        playletEntity.setBook_title(book_title2);
        String book_pic2 = hallBookBean.getBook_pic();
        if (book_pic2 == null) {
            book_pic2 = "";
        }
        playletEntity.setBook_pic(book_pic2);
        String special_desc2 = hallBookBean.getSpecial_desc();
        if (special_desc2 == null) {
            special_desc2 = "";
        }
        playletEntity.setSpecial_desc(special_desc2);
        playletEntity.setTag_list(hallBookBean.getTag_list());
        playletEntity.setCast(hallBookBean.getCast());
        EpisodeEntity episodeEntity = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
        episodeEntity.setBook_id(hallBookBean.getBook_id());
        StartPlay start_play3 = hallBookBean.getStart_play();
        if (start_play3 != null && (chapter_id = start_play3.getChapter_id()) != null) {
            str = chapter_id;
        }
        episodeEntity.setChapter_id(str);
        StartPlay start_play4 = hallBookBean.getStart_play();
        episodeEntity.setSerial_number(start_play4 != null ? start_play4.getChapter_index() : -1);
        episodeEntity.setT_book_id(hallBookBean.getT_book_id());
        episodeEntity.setVideo_type(hallBookBean.getVideo_type());
        episodeEntity.set_lock(hallBookBean.getIs_lock());
        playletEntity.setCurEpisodeEntity(episodeEntity);
        return playletEntity;
    }

    private final kf5 getMBinding() {
        return (kf5) this.mBinding.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final wi getPlayerManager() {
        return (wi) this.playerManager.getValue();
    }

    private final ei1 getPlayerPool() {
        return (ei1) this.playerPool.getValue();
    }

    private final void setCollect(int isCollect) {
        if (isCollect == 1) {
            getMBinding().r.setImageResource(R.drawable.icon_collect_16);
            getMBinding().B.setText(ji1.o(R.string.banner_button_added));
        } else {
            getMBinding().r.setImageResource(R.drawable.icon_collect_none_16);
            getMBinding().B.setText(ji1.o(R.string.banner_button_add));
        }
    }

    public static Unit u(PlayerRecommendVideoCardView playerRecommendVideoCardView, HallBookBean hallBookBean) {
        List<Cast> cast;
        Cast cast2;
        AppCompatActivity activity = playerRecommendVideoCardView.getActivity();
        if (activity != null && (cast = hallBookBean.getCast()) != null && (cast2 = (Cast) CollectionsKt.firstOrNull(cast)) != null) {
            c cVar = lt8.a;
            String book_id = hallBookBean.getBook_id();
            String actor_id = cast2.getActor_id();
            String str = actor_id == null ? "" : actor_id;
            String actor_name = cast2.getActor_name();
            c.J(1, 128, cVar, "player", "book_intro", book_id, str, actor_name == null ? "" : actor_name, "chap_play_scene");
            playerRecommendVideoCardView.getPlayerManager().o();
            LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
            w supportFragmentManager = activity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            String actor_id2 = cast2.getActor_id();
            List<Cast> cast3 = hallBookBean.getCast();
            if (cast3 == null) {
                cast3 = new ArrayList<>();
            }
            mq5.W(supportFragmentManager, "", "chap_play_scene", "player", actor_id2, cast3, A(hallBookBean), 1, hallBookBean.getReport(), new uy7(playerRecommendVideoCardView, 0));
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public static Unit v(HallBookBean hallBookBean, AppCompatActivity appCompatActivity, PlayerRecommendVideoCardView playerRecommendVideoCardView) {
        String chapter_id;
        int i2 = 1;
        ?? r0 = hallBookBean.getIs_collect() == 0 ? 1 : 0;
        rh1 rh1Var = new rh1();
        rh1Var.a = r0;
        String book_id = hallBookBean.getBook_id();
        if (book_id == null) {
            book_id = "";
        }
        rh1Var.b = book_id;
        StartPlay start_play = hallBookBean.getStart_play();
        if (start_play == null || (chapter_id = start_play.getChapter_id()) == null) {
            chapter_id = "";
        }
        rh1Var.c = chapter_id;
        StartPlay start_play2 = hallBookBean.getStart_play();
        rh1Var.d = start_play2 != null ? Integer.valueOf(start_play2.getChapter_index()) : null;
        rh1Var.e = "chap_play_scene";
        rh1Var.f = "player";
        String t_book_id = hallBookBean.getT_book_id();
        if (t_book_id == null) {
            t_book_id = "";
        }
        rh1Var.g = t_book_id;
        rh1Var.f4050h = hallBookBean.getVideo_type();
        rh1Var.f4051i = "full_screen_card";
        String report = hallBookBean.getReport();
        rh1Var.k = report != null ? report : "";
        rh1Var.l = new yr1(r0, 2);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        yt9 yt9VarC = com.newleaf.app.android.victor.util.c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
        qr5 lifecycle = appCompatActivity.getLifecycle();
        if (lifecycle != null) {
            lifecycle.a(new m2b(yt9VarC, i2));
        }
        hallBookBean.set_collect(r0);
        playerRecommendVideoCardView.setCollect(hallBookBean.getIs_collect());
        return Unit.a;
    }

    public static Unit w(PlayerRecommendVideoCardView playerRecommendVideoCardView, HallBookBean hallBookBean, TagBean tagBean) {
        int i2 = 1;
        AppCompatActivity activity = playerRecommendVideoCardView.getActivity();
        if (activity != null) {
            c cVar = lt8.a;
            String book_id = hallBookBean.getBook_id();
            String tagId = tagBean.getTagId();
            String str = tagId == null ? "" : tagId;
            String tagName = tagBean.getTagName();
            c.a1(cVar, "player", "full_screen_card", book_id, str, tagName == null ? "" : tagName, 1, null, "chap_play_scene", 64);
            playerRecommendVideoCardView.getPlayerManager().o();
            LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
            w supportFragmentManager = activity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            sp4 sp4VarA = A(hallBookBean);
            int book_type = hallBookBean.getBook_type();
            Integer numValueOf = Integer.valueOf(book_type);
            if (book_type <= 0) {
                numValueOf = null;
            }
            n39.H(supportFragmentManager, "", "chap_play_scene", "player", tagBean, sp4VarA, 5, Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 1), new uy7(playerRecommendVideoCardView, i2));
        }
        return Unit.a;
    }

    public static Unit x(PlayerRecommendVideoCardView playerRecommendVideoCardView, HallBookBean hallBookBean, String str, int i2) {
        hallBookBean.getClass();
        playerRecommendVideoCardView.item = hallBookBean;
        playerRecommendVideoCardView.setCountdownValue(i2);
        playerRecommendVideoCardView.playerUrl = str;
        playerRecommendVideoCardView.g();
        playerRecommendVideoCardView.m();
        playerRecommendVideoCardView.E();
        j72 j72Var = playerRecommendVideoCardView.getMBinding().t;
        j72Var.getClass();
        playerRecommendVideoCardView.p(j72Var);
        return Unit.a;
    }

    public static final void z(PlayerRecommendVideoCardView playerRecommendVideoCardView) {
        playerRecommendVideoCardView.getPlayerManager().B(playerRecommendVideoCardView.getPlayerPool(), false);
        playerRecommendVideoCardView.getPlayerManager().h();
        playerRecommendVideoCardView.getPlayerPool().a();
    }

    public final void B() {
        AppCompatActivity activity;
        if (this.z || (activity = getActivity()) == null) {
            return;
        }
        this.z = true;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(activity, this.v);
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(activity, this.w);
    }

    public final void C(HallBookBean hallBookBean) {
        if (hallBookBean.getBook_id().length() == 0 || hallBookBean.getVideo_type() == 5) {
            return;
        }
        c();
        int i2 = PlayingDetailActivity.G;
        Context context = getContext();
        context.getClass();
        u57.j(context, "player", "full_screen_card", hallBookBean.getReport(), A(hallBookBean), null, 32);
    }

    public final void D() {
        AppCompatActivity activity;
        qr5 lifecycle;
        Lifecycle$State lifecycle$StateB;
        if (!isAttachedToWindow() || (activity = getActivity()) == null || (lifecycle = activity.getLifecycle()) == null || (lifecycle$StateB = lifecycle.b()) == null || !lifecycle$StateB.isAtLeast(Lifecycle$State.RESUMED)) {
            return;
        }
        getPlayerManager().s();
    }

    public final void E() {
        String str = this.playerUrl;
        if (str == null || str.length() == 0) {
            rv.C("CommonViewHolder", "PlayerRecommendVideoCardView startPlay playerUrl is null");
            post(new zo6(this, 27));
        } else {
            getPlayerManager().q = new iy4(this);
            nq8.f(getPlayerManager(), 0, null, 6);
        }
    }

    public final void F(String str, boolean z) {
        String book_id;
        HallBookBean hallBookBean = this.item;
        if (hallBookBean == null || (book_id = hallBookBean.getBook_id()) == null || str == null || str.length() == 0) {
            return;
        }
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
        if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
            return;
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            if (Intrinsics.b((String) it.next(), book_id)) {
                hallBookBean.set_collect(z ? 1 : 0);
                setCollect(hallBookBean.getIs_collect());
                return;
            }
        }
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void g() {
        int iE;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        B();
        ImageView imageView = getMBinding().A.r;
        imageView.getClass();
        int i2 = 8;
        imageView.setVisibility(8);
        getMBinding().q.removeAllViews();
        final HallBookBean hallBookBean = this.item;
        if (hallBookBean == null) {
            getMBinding().z.i();
            return;
        }
        if (getMBinding().z.e.j()) {
            getMBinding().z.h();
        }
        FrameLayout frameLayout = getMBinding().y;
        frameLayout.getClass();
        frameLayout.setVisibility(8);
        getMBinding().q.addView(getPlayerManager().m(), new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView2 = getMBinding().A.q;
        imageView2.getClass();
        imageView2.setVisibility(8);
        ImageView imageView3 = getMBinding().A.q;
        imageView3.getClass();
        final int i3 = 3;
        jr0.L(new uy7(this, i3), imageView3);
        getPlayerManager().e(-1, "recommend_card");
        getPlayerManager().g(getPlayerPool());
        hallBookBean.getAspectRatio();
        final int i4 = 0;
        if (hallBookBean.getAspectRatio() == 0.0f) {
            AppCompatActivity activity = getActivity();
            iE = activity != null ? com.newleaf.app.android.victor.common.a.d(activity, hallBookBean.getScreen_mode()) : 0;
        } else {
            iE = com.newleaf.app.android.victor.common.a.e(hallBookBean.getScreen_mode(), hallBookBean.getAspectRatio(), 0, 0);
        }
        if (iE == 0) {
            getPlayerManager().v(ReelScaleMode.SCALE_ASPECT_FIT);
        } else {
            getPlayerManager().v(ReelScaleMode.SCALE_ASPECT_FILL);
        }
        String str = this.playerUrl;
        if (str == null || str.length() == 0) {
            rv.C("CommonViewHolder", "PlayerRecommendVideoCardView playerUrl is null");
        } else {
            wi playerManager = getPlayerManager();
            String str2 = this.playerUrl;
            str2.getClass();
            playerManager.u(str2);
            getPlayerManager().p();
        }
        TextView textView = getMBinding().F;
        String book_title = hallBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        final int i5 = 2;
        goa.n(new Function0(this) { // from class: ty7
            public final /* synthetic */ PlayerRecommendVideoCardView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String chapter_id;
                int i6 = i5;
                HallBookBean hallBookBean2 = hallBookBean;
                PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 1:
                        int i8 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.k("play_click");
                        playerRecommendVideoCardView.c();
                        String strJ = ji1.j(-1, 90014, -1);
                        if (hallBookBean2.getBook_type() != 2) {
                            Observable<Object> observable = LiveEventBus.get("book_switch");
                            String book_id = hallBookBean2.getBook_id();
                            observable.post(new SwitchBookBean(book_id == null ? "" : book_id, null, 0L, 90014, strJ, hallBookBean2.getReport(), 6, null));
                        } else {
                            Context context = playerRecommendVideoCardView.getContext();
                            context.getClass();
                            String book_id2 = hallBookBean2.getBook_id();
                            String str3 = book_id2 == null ? "" : book_id2;
                            int book_type = hallBookBean2.getBook_type();
                            StartPlay start_play = hallBookBean2.getStart_play();
                            com.newleaf.app.android.victor.common.a.f(context, str3, book_type, (start_play == null || (chapter_id = start_play.getChapter_id()) == null) ? "" : chapter_id, null, "", false, 90014, strJ, null, null, null, hallBookBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536853848);
                        }
                        return Unit.a;
                    case 2:
                        int i9 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 3:
                        int i10 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 4:
                        int i11 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    default:
                        return PlayerRecommendVideoCardView.u(playerRecommendVideoCardView, hallBookBean2);
                }
            }
        }, getMBinding().F);
        goa.n(new Function0(this) { // from class: ty7
            public final /* synthetic */ PlayerRecommendVideoCardView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String chapter_id;
                int i6 = i3;
                HallBookBean hallBookBean2 = hallBookBean;
                PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 1:
                        int i8 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.k("play_click");
                        playerRecommendVideoCardView.c();
                        String strJ = ji1.j(-1, 90014, -1);
                        if (hallBookBean2.getBook_type() != 2) {
                            Observable<Object> observable = LiveEventBus.get("book_switch");
                            String book_id = hallBookBean2.getBook_id();
                            observable.post(new SwitchBookBean(book_id == null ? "" : book_id, null, 0L, 90014, strJ, hallBookBean2.getReport(), 6, null));
                        } else {
                            Context context = playerRecommendVideoCardView.getContext();
                            context.getClass();
                            String book_id2 = hallBookBean2.getBook_id();
                            String str3 = book_id2 == null ? "" : book_id2;
                            int book_type = hallBookBean2.getBook_type();
                            StartPlay start_play = hallBookBean2.getStart_play();
                            com.newleaf.app.android.victor.common.a.f(context, str3, book_type, (start_play == null || (chapter_id = start_play.getChapter_id()) == null) ? "" : chapter_id, null, "", false, 90014, strJ, null, null, null, hallBookBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536853848);
                        }
                        return Unit.a;
                    case 2:
                        int i9 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 3:
                        int i10 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 4:
                        int i11 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    default:
                        return PlayerRecommendVideoCardView.u(playerRecommendVideoCardView, hallBookBean2);
                }
            }
        }, getMBinding().u);
        AppCompatTextView appCompatTextView = getMBinding().C;
        String special_desc = hallBookBean.getSpecial_desc();
        appCompatTextView.setText(special_desc != null ? special_desc : "");
        AppCompatTextView appCompatTextView2 = getMBinding().C;
        appCompatTextView2.getClass();
        w34.g(appCompatTextView2);
        final int i6 = 4;
        goa.n(new Function0(this) { // from class: ty7
            public final /* synthetic */ PlayerRecommendVideoCardView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String chapter_id;
                int i7 = i6;
                HallBookBean hallBookBean2 = hallBookBean;
                PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
                switch (i7) {
                    case 0:
                        int i8 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 1:
                        int i9 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.k("play_click");
                        playerRecommendVideoCardView.c();
                        String strJ = ji1.j(-1, 90014, -1);
                        if (hallBookBean2.getBook_type() != 2) {
                            Observable<Object> observable = LiveEventBus.get("book_switch");
                            String book_id = hallBookBean2.getBook_id();
                            observable.post(new SwitchBookBean(book_id == null ? "" : book_id, null, 0L, 90014, strJ, hallBookBean2.getReport(), 6, null));
                        } else {
                            Context context = playerRecommendVideoCardView.getContext();
                            context.getClass();
                            String book_id2 = hallBookBean2.getBook_id();
                            String str3 = book_id2 == null ? "" : book_id2;
                            int book_type = hallBookBean2.getBook_type();
                            StartPlay start_play = hallBookBean2.getStart_play();
                            com.newleaf.app.android.victor.common.a.f(context, str3, book_type, (start_play == null || (chapter_id = start_play.getChapter_id()) == null) ? "" : chapter_id, null, "", false, 90014, strJ, null, null, null, hallBookBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536853848);
                        }
                        return Unit.a;
                    case 2:
                        int i10 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 3:
                        int i11 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 4:
                        int i12 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    default:
                        return PlayerRecommendVideoCardView.u(playerRecommendVideoCardView, hallBookBean2);
                }
            }
        }, getMBinding().C);
        List<Cast> cast = hallBookBean.getCast();
        Cast cast2 = cast != null ? (Cast) CollectionsKt.firstOrNull(cast) : null;
        if (cast2 != null) {
            getMBinding().D.setText(cast2.getActor_name());
            TextView textView2 = getMBinding().D;
            textView2.getClass();
            lb0.Z(textView2, cast2.getActor_pic(), goa.e(16.0f));
            TextView textView3 = getMBinding().D;
            textView3.getClass();
            textView3.setVisibility(0);
            final int i7 = 5;
            goa.n(new Function0(this) { // from class: ty7
                public final /* synthetic */ PlayerRecommendVideoCardView b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String chapter_id;
                    int i8 = i7;
                    HallBookBean hallBookBean2 = hallBookBean;
                    PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
                    switch (i8) {
                        case 0:
                            int i9 = PlayerRecommendVideoCardView.A;
                            playerRecommendVideoCardView.C(hallBookBean2);
                            return Unit.a;
                        case 1:
                            int i10 = PlayerRecommendVideoCardView.A;
                            playerRecommendVideoCardView.k("play_click");
                            playerRecommendVideoCardView.c();
                            String strJ = ji1.j(-1, 90014, -1);
                            if (hallBookBean2.getBook_type() != 2) {
                                Observable<Object> observable = LiveEventBus.get("book_switch");
                                String book_id = hallBookBean2.getBook_id();
                                observable.post(new SwitchBookBean(book_id == null ? "" : book_id, null, 0L, 90014, strJ, hallBookBean2.getReport(), 6, null));
                            } else {
                                Context context = playerRecommendVideoCardView.getContext();
                                context.getClass();
                                String book_id2 = hallBookBean2.getBook_id();
                                String str3 = book_id2 == null ? "" : book_id2;
                                int book_type = hallBookBean2.getBook_type();
                                StartPlay start_play = hallBookBean2.getStart_play();
                                com.newleaf.app.android.victor.common.a.f(context, str3, book_type, (start_play == null || (chapter_id = start_play.getChapter_id()) == null) ? "" : chapter_id, null, "", false, 90014, strJ, null, null, null, hallBookBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536853848);
                            }
                            return Unit.a;
                        case 2:
                            int i11 = PlayerRecommendVideoCardView.A;
                            playerRecommendVideoCardView.C(hallBookBean2);
                            return Unit.a;
                        case 3:
                            int i12 = PlayerRecommendVideoCardView.A;
                            playerRecommendVideoCardView.C(hallBookBean2);
                            return Unit.a;
                        case 4:
                            int i13 = PlayerRecommendVideoCardView.A;
                            playerRecommendVideoCardView.C(hallBookBean2);
                            return Unit.a;
                        default:
                            return PlayerRecommendVideoCardView.u(playerRecommendVideoCardView, hallBookBean2);
                    }
                }
            }, getMBinding().D);
        } else {
            TextView textView4 = getMBinding().D;
            textView4.getClass();
            textView4.setVisibility(8);
            getMBinding().D.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            getMBinding().D.setOnClickListener(null);
        }
        List<TagBean> tag_list = hallBookBean.getTag_list();
        TagBean tagBean = tag_list != null ? (TagBean) CollectionsKt.firstOrNull(tag_list) : null;
        if (tagBean != null) {
            getMBinding().E.setText(tagBean.getTagName());
            TextView textView5 = getMBinding().E;
            textView5.getClass();
            textView5.setVisibility(0);
            goa.n(new ft6(this, 9, hallBookBean, tagBean), getMBinding().E);
        } else {
            TextView textView6 = getMBinding().E;
            textView6.getClass();
            textView6.setVisibility(8);
            getMBinding().E.setOnClickListener(null);
        }
        Set set = x94.a;
        String book_pic = hallBookBean.getBook_pic();
        RoundImageView roundImageView = getMBinding().s;
        roundImageView.getClass();
        x94.g(book_pic, roundImageView, numValueOf, numValueOf, null, new Pair(Integer.valueOf(z69.a(33.0f)), Integer.valueOf(z69.a(44.0f))), false, false, false, null, 8144);
        goa.n(new Function0(this) { // from class: ty7
            public final /* synthetic */ PlayerRecommendVideoCardView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String chapter_id;
                int i8 = i4;
                HallBookBean hallBookBean2 = hallBookBean;
                PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
                switch (i8) {
                    case 0:
                        int i9 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 1:
                        int i10 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.k("play_click");
                        playerRecommendVideoCardView.c();
                        String strJ = ji1.j(-1, 90014, -1);
                        if (hallBookBean2.getBook_type() != 2) {
                            Observable<Object> observable = LiveEventBus.get("book_switch");
                            String book_id = hallBookBean2.getBook_id();
                            observable.post(new SwitchBookBean(book_id == null ? "" : book_id, null, 0L, 90014, strJ, hallBookBean2.getReport(), 6, null));
                        } else {
                            Context context = playerRecommendVideoCardView.getContext();
                            context.getClass();
                            String book_id2 = hallBookBean2.getBook_id();
                            String str3 = book_id2 == null ? "" : book_id2;
                            int book_type = hallBookBean2.getBook_type();
                            StartPlay start_play = hallBookBean2.getStart_play();
                            com.newleaf.app.android.victor.common.a.f(context, str3, book_type, (start_play == null || (chapter_id = start_play.getChapter_id()) == null) ? "" : chapter_id, null, "", false, 90014, strJ, null, null, null, hallBookBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536853848);
                        }
                        return Unit.a;
                    case 2:
                        int i11 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 3:
                        int i12 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 4:
                        int i13 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    default:
                        return PlayerRecommendVideoCardView.u(playerRecommendVideoCardView, hallBookBean2);
                }
            }
        }, getMBinding().s);
        setCollect(hallBookBean.getIs_collect());
        AppCompatActivity activity2 = getActivity();
        if (activity2 != null) {
            goa.n(new ft6(hallBookBean, i2, activity2, this), getMBinding().w);
        }
        LinearLayout linearLayout = getMBinding().x;
        linearLayout.getClass();
        final int i8 = 1;
        jr0.L(new Function0(this) { // from class: ty7
            public final /* synthetic */ PlayerRecommendVideoCardView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String chapter_id;
                int i9 = i8;
                HallBookBean hallBookBean2 = hallBookBean;
                PlayerRecommendVideoCardView playerRecommendVideoCardView = this.b;
                switch (i9) {
                    case 0:
                        int i10 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 1:
                        int i11 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.k("play_click");
                        playerRecommendVideoCardView.c();
                        String strJ = ji1.j(-1, 90014, -1);
                        if (hallBookBean2.getBook_type() != 2) {
                            Observable<Object> observable = LiveEventBus.get("book_switch");
                            String book_id = hallBookBean2.getBook_id();
                            observable.post(new SwitchBookBean(book_id == null ? "" : book_id, null, 0L, 90014, strJ, hallBookBean2.getReport(), 6, null));
                        } else {
                            Context context = playerRecommendVideoCardView.getContext();
                            context.getClass();
                            String book_id2 = hallBookBean2.getBook_id();
                            String str3 = book_id2 == null ? "" : book_id2;
                            int book_type = hallBookBean2.getBook_type();
                            StartPlay start_play = hallBookBean2.getStart_play();
                            com.newleaf.app.android.victor.common.a.f(context, str3, book_type, (start_play == null || (chapter_id = start_play.getChapter_id()) == null) ? "" : chapter_id, null, "", false, 90014, strJ, null, null, null, hallBookBean2.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536853848);
                        }
                        return Unit.a;
                    case 2:
                        int i12 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 3:
                        int i13 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    case 4:
                        int i14 = PlayerRecommendVideoCardView.A;
                        playerRecommendVideoCardView.C(hallBookBean2);
                        return Unit.a;
                    default:
                        return PlayerRecommendVideoCardView.u(playerRecommendVideoCardView, hallBookBean2);
                }
            }
        }, linearLayout);
        if (isAttachedToWindow()) {
            addOnAttachStateChangeListener(new jg0(this, i5, this));
        } else {
            z(this);
        }
    }

    @Nullable
    public final HallBookBean getItem() {
        return this.item;
    }

    @Nullable
    public final String getPlayerUrl() {
        return this.playerUrl;
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    @Nullable
    public String getReportStoryId() {
        HallBookBean hallBookBean = this.item;
        if (hallBookBean != null) {
            return hallBookBean.getBook_id();
        }
        return null;
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void h() {
        LinearLayout linearLayout = getMBinding().v;
        linearLayout.getClass();
        goa.s(linearLayout);
        ImageView imageView = getMBinding().A.q;
        imageView.getClass();
        goa.s(imageView);
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void i() {
        super.i();
        getPlayerManager().o();
        s();
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void j() {
        super.j();
        if (this.item != null) {
            getPlayerManager().s();
            j72 j72Var = getMBinding().t;
            j72Var.getClass();
            p(j72Var);
        }
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView
    public final void o() {
        super.o();
        B();
        if (this.item != null) {
            E();
            j72 j72Var = getMBinding().t;
            j72Var.getClass();
            p(j72Var);
            return;
        }
        d videoCardManager = getVideoCardManager();
        if (videoCardManager != null) {
            videoCardManager.E(getCacheData(), new fe(this, 9), new uy7(this, 2));
        }
    }

    @Override // com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (this.z) {
            LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).removeObserver(this.v);
            LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).removeObserver(this.w);
            this.z = false;
        }
        super.onDetachedFromWindow();
    }

    public final void setItem(@Nullable HallBookBean hallBookBean) {
        this.item = hallBookBean;
    }

    public final void setPlayerUrl(@Nullable String str) {
        this.playerUrl = str;
    }
}
