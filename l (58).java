package com.newleaf.app.android.victor.player.view;

import android.app.Activity;
import android.content.Context;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.VoteEntrance;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.player.view.l;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.a35;
import defpackage.cq4;
import defpackage.do3;
import defpackage.dv9;
import defpackage.dz7;
import defpackage.ei1;
import defpackage.g5b;
import defpackage.gf;
import defpackage.goa;
import defpackage.h5b;
import defpackage.hr1;
import defpackage.i2b;
import defpackage.i5b;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.k5b;
import defpackage.l5b;
import defpackage.l7a;
import defpackage.m01;
import defpackage.mb;
import defpackage.mq5;
import defpackage.ny7;
import defpackage.oq7;
import defpackage.oq8;
import defpackage.p3b;
import defpackage.p57;
import defpackage.qq4;
import defpackage.qw4;
import defpackage.qy9;
import defpackage.rv;
import defpackage.s2b;
import defpackage.tf1;
import defpackage.tm;
import defpackage.tv7;
import defpackage.u3b;
import defpackage.u8b;
import defpackage.uv7;
import defpackage.w34;
import defpackage.wi;
import defpackage.xxa;
import defpackage.yi;
import defpackage.yt5;
import defpackage.z02;
import defpackage.z25;
import defpackage.z69;
import defpackage.zk;
import defpackage.zu6;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l extends yt5 {
    public boolean A;
    public float B;
    public boolean C;
    public long D;
    public boolean E;
    public int F;
    public int G;
    public final GestureDetector H;
    public final Context j;
    public final h k;
    public final int l;
    public final cq4 m;
    public final int n;
    public final tv7 o;
    public final tv7 p;
    public final tv7 q;
    public final tv7 r;
    public final tv7 s;
    public final tv7 t;
    public final tv7 u;
    public final uv7 v;
    public final tv7 w;
    public final tv7 x;
    public final tv7 y;
    public final tv7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, h hVar, int i2, cq4 cq4Var, int i3, tv7 tv7Var, tv7 tv7Var2, tv7 tv7Var3, tv7 tv7Var4, tv7 tv7Var5, tv7 tv7Var6, tv7 tv7Var7, uv7 uv7Var, tv7 tv7Var8, tv7 tv7Var9, tv7 tv7Var10, tv7 tv7Var11) {
        super(new tf1(1));
        context.getClass();
        hVar.getClass();
        cq4Var.getClass();
        this.j = context;
        this.k = hVar;
        this.l = i2;
        this.m = cq4Var;
        this.n = i3;
        this.o = tv7Var;
        this.p = tv7Var2;
        this.q = tv7Var3;
        this.r = tv7Var4;
        this.s = tv7Var5;
        this.t = tv7Var6;
        this.u = tv7Var7;
        this.v = uv7Var;
        this.w = tv7Var8;
        this.x = tv7Var9;
        this.y = tv7Var10;
        this.z = tv7Var11;
        this.F = -2;
        this.G = 1;
        this.H = new GestureDetector(context, new z25(this, 2));
    }

    public final void c(k5b k5bVar, boolean z, EpisodeEntity episodeEntity) {
        dz7 dz7Var = k5bVar.l;
        if (z) {
            TextView textView = dz7Var.r.C;
            textView.getClass();
            w34.r(textView);
            TextView textView2 = dz7Var.r.C;
            PlayletEntity playletEntity = this.k.E;
            textView2.setText(String.valueOf(mq5.r(playletEntity != null ? playletEntity.getCollect_count() : 0L)));
        } else {
            TextView textView3 = dz7Var.r.G;
            textView3.getClass();
            w34.r(textView3);
            dz7Var.r.G.setText(String.valueOf(mq5.r(episodeEntity.getLike_count())));
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(dz7Var.d.getContext(), R.anim.baner_text_anim_click_in);
        animationLoadAnimation.setDuration(120L);
        animationLoadAnimation.setAnimationListener(new hr1(new g5b(k5bVar, z, this, episodeEntity), 2));
        if (z) {
            dz7Var.r.r.startAnimation(animationLoadAnimation);
        } else {
            dz7Var.r.t.startAnimation(animationLoadAnimation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(k5b k5bVar) {
        EpisodeEntity episodeEntity;
        l5b l5bVar = k5bVar.q;
        int bindingAdapterPosition = l5bVar != null ? l5bVar.getBindingAdapterPosition() : -1;
        if (bindingAdapterPosition != -1) {
            try {
                episodeEntity = (EpisodeEntity) a(bindingAdapterPosition);
            } catch (Exception unused) {
                episodeEntity = 0;
            }
            if (episodeEntity == 0) {
                return;
            }
            h hVar = this.k;
            PlayletEntity playletEntity = hVar.E;
            ?? r10 = (playletEntity == null || playletEntity.is_collect() != 0) ? 0 : 1;
            if (episodeEntity.getIs_collect() != r10) {
                episodeEntity.set_collect(r10);
                int collect_count = episodeEntity.getCollect_count() + (r10 != 0 ? 1 : -1);
                if (collect_count < 0) {
                    collect_count = 0;
                }
                episodeEntity.setCollect_count(collect_count);
            }
            PlayletEntity playletEntity2 = hVar.E;
            if (playletEntity2 != 0 && playletEntity2.is_collect() != r10) {
                playletEntity2.set_collect(r10);
                int collect_count2 = playletEntity2.getCollect_count() + (r10 != 0 ? 1 : -1);
                if (collect_count2 < 0) {
                    collect_count2 = 0;
                }
                playletEntity2.setCollect_count(collect_count2);
            }
            if (r10 != 0) {
                i2b.b();
            }
            c(k5bVar, true, episodeEntity);
            CollectBookEntity collectBookEntity = new CollectBookEntity();
            CollectRepository companion = CollectRepository.INSTANCE.getInstance();
            String book_id = episodeEntity.getBook_id();
            Lazy lazy = qy9.a;
            if (book_id == null) {
                book_id = "";
            }
            collectBookEntity.setKey(companion.getKey(book_id));
            collectBookEntity.setBookId(episodeEntity.getBook_id());
            collectBookEntity.setBookType(episodeEntity.getBook_type());
            collectBookEntity.setTBookId(episodeEntity.getT_book_id());
            collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
            PlayletEntity playletEntity3 = hVar.E;
            collectBookEntity.setBookTitle(playletEntity3 != null ? playletEntity3.getBook_title() : null);
            PlayletEntity playletEntity4 = hVar.E;
            collectBookEntity.setBookPic(playletEntity4 != null ? playletEntity4.getBook_pic() : null);
            collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
            collectBookEntity.setIsSyncNetwork(false);
            String chapter_id = episodeEntity.getChapter_id();
            int serial_number = episodeEntity.getSerial_number();
            Context context = k5bVar.l.d.getContext();
            context.getClass();
            net.a.b(collectBookEntity, r10, chapter_id, serial_number, "chap_play_scene", "player", (AppCompatActivity) context, 0, episodeEntity.getVideo_type(), "player_tool", hVar.R0, hVar.x1, 640);
        }
    }

    public final void e(k5b k5bVar) {
        EpisodeEntity episodeEntity;
        l5b l5bVar = k5bVar.q;
        int bindingAdapterPosition = l5bVar != null ? l5bVar.getBindingAdapterPosition() : -1;
        if (bindingAdapterPosition != -1) {
            try {
                episodeEntity = (EpisodeEntity) a(bindingAdapterPosition);
            } catch (Exception unused) {
                episodeEntity = null;
            }
            if (episodeEntity == null) {
                return;
            }
            boolean z = episodeEntity.getIs_like() == 0;
            if (z) {
                episodeEntity.set_like(1);
                episodeEntity.setLike_count(episodeEntity.getLike_count() + 1);
                i2b.b();
            } else {
                episodeEntity.set_like(0);
                episodeEntity.setLike_count(episodeEntity.getLike_count() - 1);
            }
            c(k5bVar, false, episodeEntity);
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, z ? "api/video/chapter/like" : "api/video/chapter/unlike", new VideoMultipleAdapter2$clickLike$1(z, episodeEntity, k5bVar, null), new VideoMultipleAdapter2$clickLike$2(z, episodeEntity, this, null));
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemViewType(int i2) {
        return ((EpisodeEntity) a(i2)).getViewType();
    }

    /* JADX WARN: Code duplicated, block: B:131:0x02f8  */
    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        BaseVideoCardView baseVideoCardView;
        VoteEntrance vote_entrance;
        String chapter_id;
        String book_id;
        VoteEntrance vote_entrance2;
        l5b l5bVar = (l5b) c0Var;
        l5bVar.getClass();
        qq4 qq4Var = l5bVar.c;
        boolean z = qq4Var instanceof k5b;
        h hVar = this.k;
        if (!z) {
            if (qq4Var instanceof gf) {
                boolean z2 = this.A;
                EpisodeEntity episodeEntity = (EpisodeEntity) a(i2);
                FrameLayout frameLayout = ((gf) qq4Var).a.q;
                hVar.getClass();
                if (episodeEntity == null) {
                    return;
                }
                frameLayout.removeAllViews();
                com.newleaf.app.android.victor.player.ad.c cVarI = hVar.W().i();
                String nativeAdId = episodeEntity.getNativeAdId();
                frameLayout.getClass();
                cVarI.getClass();
                nativeAdId.getClass();
                zu6 zu6Var = (zu6) cVarI.d().get(nativeAdId);
                if (zu6Var != null) {
                    zu6Var.e = frameLayout;
                }
                gf.b(z2, episodeEntity, hVar);
                return;
            }
            if (qq4Var instanceof p3b) {
                p3b p3bVar = (p3b) qq4Var;
                EpisodeEntity episodeEntity2 = (EpisodeEntity) a(i2);
                FrameLayout frameLayout2 = p3bVar.a.q;
                hVar.getClass();
                if (episodeEntity2 == null) {
                    return;
                }
                if (!Intrinsics.b(p3bVar.b, episodeEntity2.getNativeAdId())) {
                    frameLayout2.removeAllViews();
                    p3bVar.b = episodeEntity2.getNativeAdId();
                }
                com.newleaf.app.android.victor.player.ad.d dVarJ = hVar.W().j();
                String nativeAdId2 = episodeEntity2.getNativeAdId();
                dVarJ.getClass();
                nativeAdId2.getClass();
                u3b u3bVar = (u3b) dVarJ.p().get(nativeAdId2);
                if (u3bVar != null) {
                    baseVideoCardView = u3bVar.f;
                    if (baseVideoCardView == null) {
                        if (u3bVar.a().isEmpty()) {
                            baseVideoCardView = null;
                        } else {
                            baseVideoCardView = (BaseVideoCardView) u3bVar.a().remove(0);
                            u3bVar.f = baseVideoCardView;
                        }
                    }
                } else {
                    baseVideoCardView = null;
                }
                if (baseVideoCardView == null || Intrinsics.b(baseVideoCardView.getParent(), frameLayout2)) {
                    return;
                }
                ViewParent parent = baseVideoCardView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(baseVideoCardView);
                }
                frameLayout2.removeAllViews();
                frameLayout2.addView(baseVideoCardView);
                return;
            }
            return;
        }
        k5b k5bVar = (k5b) qq4Var;
        dz7 dz7Var = k5bVar.l;
        StringBuilder sb = new StringBuilder("[Adapter] changeLayout onBindViewHolder viewStrategy = ");
        int i3 = this.l;
        sb.append(i3);
        sb.append(",position = ");
        sb.append(i2);
        rv.S("PlayCommon", sb.toString());
        if (i3 == 1) {
            oq7 oq7Var = hVar.w1;
            AtomicBoolean atomicBoolean = oq7.o;
            if (oq7Var.e(null)) {
                k5bVar.D();
            } else {
                k5bVar.B();
            }
        }
        EpisodeEntity episodeEntity3 = (EpisodeEntity) a(i2);
        episodeEntity3.getClass();
        hVar.getClass();
        k5bVar.n = hVar;
        k5bVar.m = episodeEntity3;
        if (hVar.b0() && k5bVar.p == null) {
            k5bVar.I(true);
        }
        View view = dz7Var.d;
        FrameLayout frameLayout3 = dz7Var.B;
        SeekBar seekBar = dz7Var.K;
        LoadFailView loadFailView = dz7Var.C;
        view.setTag(Integer.valueOf(i2));
        oq7 oq7Var2 = hVar.w1;
        AtomicBoolean atomicBoolean2 = oq7.o;
        if (oq7Var2.e(null)) {
            k5bVar.G();
        } else {
            k5bVar.H();
        }
        wi wiVar = k5bVar.c;
        if (wiVar != null) {
            wiVar.q = this.m;
        }
        k5bVar.P(hVar, episodeEntity3);
        episodeEntity3.getVideo_pic().getClass();
        dz7Var.w.setVisibility(0);
        k5bVar.e = episodeEntity3.getVideo_pic();
        k5bVar.g = do3.e(k5bVar.hashCode(), i2 + "_" + episodeEntity3.getChapter_id(), "_");
        if (episodeEntity3.getStartPlayDuration() > 0) {
            dz7Var.w.setVisibility(8);
        }
        if (this.F >= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.D;
            this.D = jCurrentTimeMillis;
            this.E = 200 <= j && j < 901;
        }
        if ((i2 == this.n && episodeEntity3.getStartPlayDuration() <= 0) || this.E || hVar.c1) {
            k5bVar.v();
            hVar.c1 = false;
        }
        LottieAnimationView lottieAnimationView = dz7Var.v;
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(8);
        k5bVar.A(hVar);
        k5bVar.y(hVar, episodeEntity3);
        k5bVar.E(episodeEntity3);
        k5bVar.z(hVar);
        LandControlView landControlViewI = k5bVar.I(false);
        if (landControlViewI != null) {
            landControlViewI.setOnClickCatalog(this.w);
        }
        LandControlView landControlViewI2 = k5bVar.I(false);
        if (landControlViewI2 != null) {
            landControlViewI2.setOnClickSpeed(this.x);
        }
        LandControlView landControlViewI3 = k5bVar.I(false);
        if (landControlViewI3 != null) {
            landControlViewI3.setShowUnlockPanel(this.p);
        }
        LandControlView landControlViewI4 = k5bVar.I(false);
        if (landControlViewI4 != null) {
            landControlViewI4.setDoubleClickListener(this.q);
        }
        LandControlView landControlViewI5 = k5bVar.I(false);
        if (landControlViewI5 != null) {
            landControlViewI5.setGetPlayerControl(this.t);
        }
        loadFailView.setDark(true);
        loadFailView.f();
        k5bVar.K();
        PlayletEntity playletEntity = hVar.E;
        VoteEntrance vote_entrance3 = playletEntity != null ? playletEntity.getVote_entrance() : null;
        qw4 qw4Var = dz7Var.r;
        if (vote_entrance3 != null) {
            LottieAnimationView lottieAnimationView2 = qw4Var.w;
            TextView textView = qw4Var.L;
            lottieAnimationView2.getClass();
            lottieAnimationView2.setVisibility(0);
            textView.getClass();
            textView.setVisibility(0);
            w34.r(textView);
            PlayletEntity playletEntity2 = hVar.E;
            textView.setText(mq5.r((playletEntity2 == null || (vote_entrance2 = playletEntity2.getVote_entrance()) == null) ? 0 : vote_entrance2.getVote_number()));
            Lazy lazy = s2b.a;
            boolean zBooleanValue = s2b.k().a("book_vote_entrance_first_show", true).booleanValue();
            if (zBooleanValue) {
                s2b.k().g("book_vote_entrance_first_show", false);
            }
            LottieAnimationView lottieAnimationView3 = qw4Var.w;
            if (zBooleanValue) {
                lottieAnimationView3.i();
            } else {
                lottieAnimationView3.setImageResource(R.drawable.icon_vote);
            }
            if (!hVar.b2) {
                hVar.b2 = true;
                EpisodeEntity episodeEntity4 = hVar.F;
                String str = (episodeEntity4 == null || (book_id = episodeEntity4.getBook_id()) == null) ? "" : book_id;
                EpisodeEntity episodeEntity5 = hVar.F;
                String str2 = (episodeEntity5 == null || (chapter_id = episodeEntity5.getChapter_id()) == null) ? "" : chapter_id;
                EpisodeEntity episodeEntity6 = hVar.F;
                int serial_number = episodeEntity6 != null ? episodeEntity6.getSerial_number() : 0;
                PlayletEntity playletEntity3 = hVar.E;
                p57.p("show", "chap_play_scene", "player", str, str2, serial_number, (playletEntity3 == null || (vote_entrance = playletEntity3.getVote_entrance()) == null) ? 0 : vote_entrance.getVote_number(), 0, 0, 0, 0, null, null, null, 0, 32640);
            }
        } else {
            LottieAnimationView lottieAnimationView4 = qw4Var.w;
            lottieAnimationView4.getClass();
            lottieAnimationView4.setVisibility(8);
            TextView textView2 = qw4Var.L;
            textView2.getClass();
            textView2.setVisibility(8);
        }
        boolean zO = u8b.o(this.j);
        ConstraintLayout constraintLayout = dz7Var.x;
        if (zO) {
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            seekBar.getClass();
            seekBar.setVisibility(8);
            frameLayout3.getClass();
            u8b.r(0, frameLayout3);
            return;
        }
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        seekBar.getClass();
        seekBar.setVisibility(0);
        frameLayout3.getClass();
        u8b.r(goa.e(16.0f), frameLayout3);
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Activity activity;
        wi wiVar;
        boolean zB;
        viewGroup.getClass();
        Context context = this.j;
        final int i3 = 1;
        if (i2 == 1) {
            ny7 ny7Var = (ny7) z02.c(LayoutInflater.from(context), R.layout.player_native_ad_item_layout, viewGroup, false);
            ny7Var.d.setPadding(0, z69.b, 0, 0);
            return new l5b(new gf(ny7Var));
        }
        final int i4 = 2;
        if (i2 == 2) {
            ny7 ny7Var2 = (ny7) z02.c(LayoutInflater.from(context), R.layout.player_native_ad_item_layout, viewGroup, false);
            ny7Var2.getClass();
            return new l5b(new p3b(ny7Var2));
        }
        dz7 dz7Var = (dz7) z02.c(LayoutInflater.from(context), R.layout.player_video_item2, viewGroup, false);
        h hVar = this.k;
        boolean zD0 = hVar.d0();
        oq7 oq7Var = hVar.w1;
        final int i5 = 8;
        if (zD0 && !hVar.b0()) {
            View view = dz7Var.r.d;
            view.getClass();
            view.setVisibility(0);
            ImageView imageView = dz7Var.r.v;
            imageView.getClass();
            imageView.setVisibility(8);
        }
        dz7Var.d.setOnTouchListener(new tm(this, i5));
        View view2 = dz7Var.D.d;
        view2.getClass();
        view2.setVisibility(8);
        k5b k5bVar = new k5b(context, dz7Var);
        if (this.F == -2) {
            int itemCount = getItemCount();
            int i6 = this.n;
            if (i6 < 0 || i6 >= itemCount) {
                zB = false;
            } else {
                String str = (String) yi.c.get();
                EpisodeEntity episodeEntity = (EpisodeEntity) a(i6);
                zB = Intrinsics.b(str, episodeEntity != null ? episodeEntity.getEntityUUID() : null);
            }
            k5bVar.g(Boolean.valueOf(zB), true);
        } else {
            k5bVar.g(Boolean.FALSE, false);
        }
        l5b l5bVar = new l5b(k5bVar);
        k5bVar.q = l5bVar;
        dz7 dz7Var2 = k5bVar.l;
        qw4 qw4Var = dz7Var2.r;
        LoadFailView loadFailView = dz7Var2.C;
        ConstraintLayout constraintLayout = dz7Var2.A;
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i3;
                l lVar = this.b;
                switch (i7) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, qw4Var.u);
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i4;
                l lVar = this.b;
                switch (i7) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, qw4Var.H);
        final int i7 = 3;
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                l lVar = this.b;
                switch (i8) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, qw4Var.O);
        final int i8 = 4;
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                l lVar = this.b;
                switch (i9) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, qw4Var.K);
        final int i9 = 5;
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                l lVar = this.b;
                switch (i10) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, qw4Var.D);
        final int i10 = 6;
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                l lVar = this.b;
                switch (i11) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, dz7Var2.y);
        final int i11 = 7;
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                l lVar = this.b;
                switch (i12) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, dz7Var2.F);
        goa.n(new i5b(k5bVar, this), dz7Var2.I);
        goa.n(new h5b(k5bVar, i4), dz7Var2.H);
        constraintLayout.getClass();
        mb mbVar = new mb(k5bVar, i3);
        final int i12 = 10;
        constraintLayout.addOnAttachStateChangeListener(new zk(mbVar, 10));
        if (constraintLayout.isAttachedToWindow()) {
            constraintLayout.getViewTreeObserver().addOnPreDrawListener(mbVar);
        }
        constraintLayout.addOnLayoutChangeListener(new m01(k5bVar, i12));
        goa.n(new h5b(k5bVar, i3), dz7Var2.G);
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i5;
                l lVar = this.b;
                switch (i13) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, qw4Var.w);
        final int i13 = 9;
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                l lVar = this.b;
                switch (i14) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, qw4Var.L);
        goa.n(new i5b(this, k5bVar, i9), qw4Var.t);
        goa.n(new i5b(this, k5bVar, i10), qw4Var.G);
        goa.n(new i5b(this, k5bVar, i11), qw4Var.r);
        goa.n(new i5b(this, k5bVar, i5), qw4Var.C);
        ImageView imageView2 = dz7Var2.w;
        imageView2.getClass();
        jr0.L(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i12;
                l lVar = this.b;
                switch (i14) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, imageView2);
        final int i14 = 11;
        loadFailView.setOnclickAction(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i15 = i14;
                l lVar = this.b;
                switch (i15) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        });
        loadFailView.setOnClickRefresh(new i5b(this, k5bVar, 0));
        TextView textView = dz7Var2.L;
        textView.getClass();
        jr0.L(new i5b(this, k5bVar, i3), textView);
        goa.n(new i5b(this, k5bVar, 2), qw4Var.I);
        goa.n(new i5b(this, k5bVar, 3), qw4Var.J);
        dz7Var2.q.setOnCheckClickListener(new l7a(k5bVar, 17));
        dz7Var2.K.setOnSeekBarChangeListener(new a35(2, this, k5bVar));
        TextView textView2 = qw4Var.M;
        textView2.getClass();
        textView2.setVisibility(8);
        final int i15 = 0;
        goa.n(new Function0(this) { // from class: f5b
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i16 = i15;
                l lVar = this.b;
                switch (i16) {
                    case 0:
                        lVar.q.invoke();
                        break;
                    case 1:
                        lVar.u.invoke();
                        break;
                    case 2:
                        lVar.u.invoke();
                        break;
                    case 3:
                        lVar.y.invoke();
                        break;
                    case 4:
                        lVar.v.invoke("title");
                        break;
                    case 5:
                        lVar.v.invoke("intro");
                        break;
                    case 6:
                        lVar.w.invoke();
                        break;
                    case 7:
                        lVar.w.invoke();
                        break;
                    case 8:
                        lVar.z.invoke();
                        break;
                    case 9:
                        lVar.z.invoke();
                        break;
                    case 10:
                        lVar.o.invoke();
                        break;
                    default:
                        lVar.o.invoke();
                        break;
                }
                return Unit.a;
            }
        }, qw4Var.v);
        int i16 = this.l;
        if (i16 == 1) {
            AtomicBoolean atomicBoolean = oq7.o;
            activity = null;
            if (oq7Var.e(null)) {
                k5bVar.D();
            } else {
                k5bVar.B();
            }
        } else {
            activity = null;
        }
        AtomicBoolean atomicBoolean2 = oq7.o;
        if (oq7Var.e(activity)) {
            k5bVar.G();
        } else {
            k5bVar.H();
        }
        if (i16 == 1) {
            wi wiVar2 = k5bVar.c;
            if (wiVar2 != null) {
                wiVar2.v(ReelScaleMode.SCALE_ASPECT_FILL);
                return l5bVar;
            }
        } else if (i16 == 0 && (wiVar = k5bVar.c) != null) {
            wiVar.v(ReelScaleMode.SCALE_ASPECT_FIT);
        }
        return l5bVar;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewAttachedToWindow(c0 c0Var) {
        EpisodeEntity episodeEntity;
        int i2;
        boolean z;
        wi wiVar;
        oq8 oq8Var;
        oq8 oq8Var2;
        l5b l5bVar = (l5b) c0Var;
        l5bVar.getClass();
        super.onViewAttachedToWindow(l5bVar);
        k5b k5bVarA = l5bVar.a();
        if (k5bVarA == null) {
            return;
        }
        int bindingAdapterPosition = l5bVar.getBindingAdapterPosition();
        try {
            episodeEntity = (EpisodeEntity) a(bindingAdapterPosition);
        } catch (Exception unused) {
            episodeEntity = null;
        }
        EpisodeEntity episodeEntity2 = episodeEntity;
        if (episodeEntity2 != null) {
            int i3 = bindingAdapterPosition - this.F;
            if (i3 > 0) {
                i2 = 1;
            } else {
                i2 = i3 < 0 ? -1 : 0;
            }
            boolean z2 = bindingAdapterPosition == this.n || Math.abs(i3) >= 2 || this.k.Z(episodeEntity2.getChapter_id());
            Object tag = k5bVarA.l.d.getTag();
            int i4 = this.k.z;
            String str = k5bVarA.g;
            StringBuilder sb = new StringBuilder("[Adapter] Attached begin_");
            sb.append(tag);
            sb.append(",isNeedPreRendering=");
            sb.append(z2);
            sb.append(",diff=");
            dv9.r(i3, i4, ",cState=", ",", sb);
            sb.append(str);
            rv.S("PlayCommon", sb.toString());
            k5bVarA.e = episodeEntity2.getVideo_pic();
            if (this.G != i2) {
                k5bVarA.v();
            }
            if (this.F < 0) {
                z = this.k.T1;
            } else {
                k5bVarA.l.K.setProgress(((episodeEntity2.getStartPlayDuration() / 1000) / 5) * 5);
                z = false;
            }
            String entityUUID = episodeEntity2.getEntityUUID();
            wi wiVar2 = k5bVarA.c;
            if (wiVar2 != null && wiVar2.b()) {
                wi wiVar3 = k5bVarA.c;
                if (wiVar3 != null) {
                    String str2 = wiVar3.d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    wiVar3.e(bindingAdapterPosition, str2);
                    if (wiVar3.y) {
                        dz7 dz7Var = k5bVarA.l;
                        dz7Var.C.f();
                        dz7Var.w.setVisibility(8);
                        k5bVarA.e();
                    }
                }
            } else if (entityUUID != null && (wiVar = k5bVarA.c) != null) {
                wiVar.e(bindingAdapterPosition, entityUUID);
            }
            if (!com.newleaf.app.android.victor.manager.k.k.r().getDev43_delay_player() || z2) {
                wi wiVar4 = k5bVarA.c;
                if (wiVar4 != null && (oq8Var = wiVar4.m) != null) {
                    oq8Var.z = false;
                }
                k5bVarA.d(this.k.G1);
                rv.S("PlayCommon", "[Adapter] 正常初始化播放器");
            } else {
                wi wiVar5 = k5bVarA.c;
                if (wiVar5 != null && (oq8Var2 = wiVar5.m) != null) {
                    oq8Var2.z = true;
                }
                rv.S("PlayCommon", "[Adapter] 延迟初始化播放器");
            }
            k5bVarA.m(Float.valueOf(this.k.Y0), Long.valueOf(episodeEntity2.getStartPlayDuration()), z);
            if (z2) {
                h hVar = this.k;
                ei1 ei1Var = hVar.G1;
                PlayInfo playInfoH = hVar.H1.h(episodeEntity2.getChapter_id());
                h hVar2 = this.k;
                k5bVarA.c("Attatch.needPrepare", ei1Var, playInfoH, hVar2.Z0, hVar2.W0, hVar2.j1);
            }
            if (k5bVarA.f2930h != null) {
                k5bVarA.l.N.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(13);
                k5bVarA.l.N.addView(k5bVarA.f2930h, layoutParams);
                com.newleaf.app.android.victor.player.realPlayer.c cVar = k5bVarA.f2931i;
                if (cVar != null) {
                    cVar.d = episodeEntity2.getScreen_mode();
                }
                com.newleaf.app.android.victor.player.realPlayer.c cVar2 = k5bVarA.f2931i;
                if (cVar2 != null) {
                    cVar2.e = this.k.b0();
                }
            }
            this.G = i2;
            this.F = bindingAdapterPosition;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewDetachedFromWindow(c0 c0Var) {
        l5b l5bVar = (l5b) c0Var;
        l5bVar.getClass();
        super.onViewDetachedFromWindow(l5bVar);
        k5b k5bVarA = l5bVar.a();
        if (k5bVarA == null) {
            return;
        }
        View view = k5bVarA.l.r.d;
        view.getClass();
        goa.i(view);
        LandControlView landControlViewI = k5bVarA.I(false);
        if (landControlViewI != null) {
            landControlViewI.i();
        }
        k5bVarA.t(this.k.G1);
        k5bVarA.F();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewRecycled(c0 c0Var) {
        l5b l5bVar = (l5b) c0Var;
        l5bVar.getClass();
        super.onViewRecycled(l5bVar);
        qq4 qq4Var = l5bVar.c;
        if (qq4Var instanceof k5b) {
            ((k5b) qq4Var).F();
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2, List list) {
        VoteEntrance vote_entrance;
        String chapter_id;
        String book_id;
        VoteEntrance vote_entrance2;
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        float aspectRatio;
        EpisodeEntity episodeEntity3;
        l5b l5bVar = (l5b) c0Var;
        l5bVar.getClass();
        qq4 qq4Var = l5bVar.c;
        list.getClass();
        boolean zS = ji1.s(list);
        h hVar = this.k;
        if (zS) {
            super.onBindViewHolder(l5bVar, i2, list);
        } else {
            boolean zContains = list.contains("orientation_update_ui");
            Context context = this.j;
            int vote_number = 0;
            if (zContains) {
                if (qq4Var instanceof k5b) {
                    k5b k5bVar = (k5b) qq4Var;
                    if (u8b.o(context)) {
                        k5bVar.M();
                        LandControlView landControlViewI = k5bVar.I(true);
                        if (landControlViewI != null) {
                            landControlViewI.setOnClickCatalog(this.w);
                        }
                        LandControlView landControlViewI2 = k5bVar.I(true);
                        if (landControlViewI2 != null) {
                            landControlViewI2.setOnClickSpeed(this.x);
                        }
                        LandControlView landControlViewI3 = k5bVar.I(true);
                        if (landControlViewI3 != null) {
                            landControlViewI3.setShowUnlockPanel(this.p);
                        }
                        LandControlView landControlViewI4 = k5bVar.I(true);
                        if (landControlViewI4 != null) {
                            landControlViewI4.setDoubleClickListener(this.q);
                        }
                        LandControlView landControlViewI5 = k5bVar.I(true);
                        if (landControlViewI5 != null) {
                            landControlViewI5.setGetPlayerControl(this.t);
                        }
                    } else {
                        wi wiVar = k5bVar.c;
                        if ((wiVar != null ? wiVar.l() : 0) != 0) {
                            wi wiVar2 = k5bVar.c;
                            if ((wiVar2 != null ? wiVar2.k() : 0) != 0) {
                                wi wiVar3 = k5bVar.c;
                                float fL = wiVar3 != null ? wiVar3.l() : 0;
                                wi wiVar4 = k5bVar.c;
                                k5bVar.N(fL / (wiVar4 != null ? wiVar4.k() : 0), true);
                            } else {
                                episodeEntity2 = k5bVar.m;
                                if (episodeEntity2 != null) {
                                    aspectRatio = episodeEntity2.getAspectRatio();
                                } else {
                                    aspectRatio = 0.0f;
                                }
                                k5bVar.N(aspectRatio, true);
                            }
                        } else {
                            episodeEntity2 = k5bVar.m;
                            if (episodeEntity2 != null) {
                                aspectRatio = episodeEntity2.getAspectRatio();
                            } else {
                                aspectRatio = 0.0f;
                            }
                            k5bVar.N(aspectRatio, true);
                        }
                    }
                } else if (qq4Var instanceof gf) {
                    boolean z = this.A;
                    try {
                        episodeEntity = (EpisodeEntity) a(i2);
                    } catch (Exception unused) {
                        episodeEntity = null;
                    }
                    gf.b(z, episodeEntity, hVar);
                }
            } else if (list.contains("vote_entrance_is_show") && (qq4Var instanceof k5b)) {
                PlayletEntity playletEntity = hVar.E;
                if ((playletEntity != null ? playletEntity.getVote_entrance() : null) != null) {
                    if (hVar.d0()) {
                        if (u8b.o(context)) {
                            View view = ((k5b) qq4Var).l.r.d;
                            view.getClass();
                            view.setVisibility(0);
                        } else {
                            View view2 = ((k5b) qq4Var).l.r.d;
                            view2.getClass();
                            view2.setVisibility(8);
                        }
                        ImageView imageView = ((k5b) qq4Var).l.r.v;
                        imageView.getClass();
                        imageView.setVisibility(8);
                    }
                    qw4 qw4Var = ((k5b) qq4Var).l.r;
                    LottieAnimationView lottieAnimationView = qw4Var.w;
                    TextView textView = qw4Var.L;
                    lottieAnimationView.getClass();
                    lottieAnimationView.setVisibility(0);
                    textView.getClass();
                    textView.setVisibility(0);
                    w34.r(textView);
                    PlayletEntity playletEntity2 = hVar.E;
                    textView.setText(mq5.r((playletEntity2 == null || (vote_entrance2 = playletEntity2.getVote_entrance()) == null) ? 0 : vote_entrance2.getVote_number()));
                    Lazy lazy = s2b.a;
                    boolean zBooleanValue = s2b.k().a("book_vote_entrance_first_show", true).booleanValue();
                    if (zBooleanValue) {
                        s2b.k().g("book_vote_entrance_first_show", false);
                    }
                    LottieAnimationView lottieAnimationView2 = qw4Var.w;
                    if (zBooleanValue) {
                        lottieAnimationView2.i();
                    } else {
                        lottieAnimationView2.setImageResource(R.drawable.icon_vote);
                    }
                    if (!hVar.b2) {
                        hVar.b2 = true;
                        EpisodeEntity episodeEntity4 = hVar.F;
                        String str = (episodeEntity4 == null || (book_id = episodeEntity4.getBook_id()) == null) ? "" : book_id;
                        EpisodeEntity episodeEntity5 = hVar.F;
                        String str2 = (episodeEntity5 == null || (chapter_id = episodeEntity5.getChapter_id()) == null) ? "" : chapter_id;
                        EpisodeEntity episodeEntity6 = hVar.F;
                        int serial_number = episodeEntity6 != null ? episodeEntity6.getSerial_number() : 0;
                        PlayletEntity playletEntity3 = hVar.E;
                        if (playletEntity3 != null && (vote_entrance = playletEntity3.getVote_entrance()) != null) {
                            vote_number = vote_entrance.getVote_number();
                        }
                        p57.p("show", "chap_play_scene", "player", str, str2, serial_number, vote_number, 0, 0, 0, 0, null, null, null, 0, 32640);
                    }
                } else {
                    qw4 qw4Var2 = ((k5b) qq4Var).l.r;
                    LottieAnimationView lottieAnimationView3 = qw4Var2.w;
                    lottieAnimationView3.getClass();
                    lottieAnimationView3.setVisibility(8);
                    TextView textView2 = qw4Var2.L;
                    textView2.getClass();
                    textView2.setVisibility(8);
                }
            }
        }
        if (list.contains("playlist_info")) {
            k5b k5bVar2 = qq4Var instanceof k5b ? (k5b) qq4Var : null;
            if (k5bVar2 == null || (episodeEntity3 = k5bVar2.m) == null) {
                return;
            }
            k5bVar2.y(hVar, episodeEntity3);
        }
    }
}
