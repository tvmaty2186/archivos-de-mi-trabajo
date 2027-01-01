package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$State;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.AiContentTag;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayerPlaylistInfo;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.realPlayer.c;
import com.newleaf.app.android.victor.player.view.CleanScreenButton;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.LandControlView;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.ExpandTextView;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k5b extends hd0 {
    public final dz7 l;
    public EpisodeEntity m;
    public h n;
    public NewPlayerPanelView o;
    public LandControlView p;
    public l5b q;
    public SameCastDialog r;
    public String s;
    public ValueAnimator t;
    public boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5b(Context context, dz7 dz7Var) {
        super(context, dz7Var);
        context.getClass();
        this.l = dz7Var;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    public final void A(h hVar) {
        PlayletEntity playletEntity;
        List<TagBean> tag_list;
        List<Cast> cast;
        AiContentTag ai_tag;
        if (hVar == null || (playletEntity = hVar.E) == null) {
            return;
        }
        boolean isInstanceEntity = playletEntity.getIsInstanceEntity();
        dz7 dz7Var = this.l;
        if (isInstanceEntity) {
            ConstraintLayout constraintLayout = dz7Var.r.x;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            LinearLayout linearLayout = dz7Var.r.y;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            return;
        }
        if (hVar.d0()) {
            Object value = hVar.E1.getValue();
            value.getClass();
            T(hVar, !((Boolean) value).booleanValue(), false);
        } else {
            NewPlayerPanelView newPlayerPanelView = this.o;
            if (newPlayerPanelView == null || !goa.k(newPlayerPanelView)) {
                ConstraintLayout constraintLayout2 = dz7Var.r.x;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(0);
                LinearLayout linearLayout2 = dz7Var.r.y;
                linearLayout2.getClass();
                linearLayout2.setVisibility(0);
            }
        }
        boolean z = xxa.a.X() && (ai_tag = playletEntity.getAi_tag()) != null && ai_tag.getEnabled();
        qw4 qw4Var = dz7Var.r;
        qw4 qw4Var2 = dz7Var.r;
        AppCompatTextView appCompatTextView = qw4Var.B;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(z ? 0 : 8);
        qw4Var2.K.setText(playletEntity.getBook_title());
        qw4Var2.D.setRealWidth(z69.i() - z69.a(112.0f));
        ExpandTextView expandTextView = qw4Var2.D;
        expandTextView.getClass();
        w34.g(expandTextView);
        qw4Var2.D.setContentText(playletEntity.getSpecial_desc());
        LandingPageRecBook landingPageRecBook = hVar.S1;
        TagBean tagBean = null;
        if (TextUtils.isEmpty(landingPageRecBook != null ? landingPageRecBook.getSubtitle() : null)) {
            LinearLayout linearLayout3 = qw4Var2.z;
            linearLayout3.getClass();
            linearLayout3.setVisibility(8);
        } else {
            LandingPageRecBook landingPageRecBook2 = hVar.S1;
            if (Intrinsics.b(landingPageRecBook2 != null ? landingPageRecBook2.getBookId() : null, playletEntity.getBook_id()) && hVar.e1 == 0) {
                LinearLayout linearLayout4 = qw4Var2.z;
                linearLayout4.getClass();
                linearLayout4.setVisibility(0);
                AppCompatTextView appCompatTextView2 = qw4Var2.F;
                LandingPageRecBook landingPageRecBook3 = hVar.S1;
                appCompatTextView2.setText(landingPageRecBook3 != null ? landingPageRecBook3.getSubtitle() : null);
                Set set = x94.a;
                LandingPageRecBook landingPageRecBook4 = hVar.S1;
                String buttonUrl = landingPageRecBook4 != null ? landingPageRecBook4.getButtonUrl() : null;
                ImageView imageView = qw4Var2.s;
                imageView.getClass();
                x94.g(buttonUrl, imageView, Integer.valueOf(R.drawable.icon_hot_gray), null, null, null, false, false, false, null, 8184);
            } else {
                LinearLayout linearLayout5 = qw4Var2.z;
                linearLayout5.getClass();
                linearLayout5.setVisibility(8);
            }
        }
        int i2 = hVar.e1;
        if (i2 == 1) {
            qw4Var2.O.setVisibility(hVar.w(null) ? 8 : 0);
            qw4Var2.E.setText(R.string.free_trial);
        } else if (i2 == 2) {
            qw4Var2.O.setVisibility(hVar.w(null) ? 8 : 0);
            qw4Var2.E.setText(R.string.trial_end);
        } else {
            qw4Var2.O.setVisibility(4);
        }
        if (k.k.q()) {
            qw4Var2.O.setVisibility(4);
        }
        TextView textView = qw4Var2.I;
        PlayletEntity playletEntity2 = hVar.E;
        Cast cast2 = (playletEntity2 == null || (cast = playletEntity2.getCast()) == null) ? null : (Cast) CollectionsKt.firstOrNull(cast);
        if (cast2 == null) {
            textView.getClass();
            textView.setVisibility(8);
        } else {
            textView.getClass();
            textView.setVisibility(0);
            qw4Var2.I.setText(cast2.getActor_name());
            lb0.Z(textView, cast2.getActor_pic(), goa.e(16.0f));
        }
        TextView textView2 = qw4Var2.J;
        PlayletEntity playletEntity3 = hVar.E;
        if (playletEntity3 != null && (tag_list = playletEntity3.getTag_list()) != null) {
            tagBean = (TagBean) CollectionsKt.firstOrNull(tag_list);
        }
        if (tagBean == null) {
            textView2.getClass();
            textView2.setVisibility(8);
        } else {
            textView2.getClass();
            textView2.setVisibility(0);
            textView2.setText(tagBean.getTagName());
        }
    }

    public final void B() {
        dz7 dz7Var = this.l;
        ImageView.ScaleType scaleType = dz7Var.w.getScaleType();
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
        if (scaleType != scaleType2) {
            dz7Var.w.setScaleType(scaleType2);
        }
    }

    public final void C() {
        float aspectRatio;
        EpisodeEntity episodeEntity = this.m;
        if (episodeEntity == null || episodeEntity.getScreen_mode() != 0) {
            return;
        }
        h hVar = this.n;
        if (hVar != null && hVar.b0()) {
            M();
            return;
        }
        wi wiVar = this.c;
        int iL = wiVar != null ? wiVar.l() : 0;
        wi wiVar2 = this.c;
        int iK = wiVar2 != null ? wiVar2.k() : 0;
        if (iL == 0 || iK == 0) {
            EpisodeEntity episodeEntity2 = this.m;
            aspectRatio = episodeEntity2 != null ? episodeEntity2.getAspectRatio() : 0.0f;
        } else {
            aspectRatio = iL / iK;
        }
        N(aspectRatio, false);
    }

    public final void D() {
        dz7 dz7Var = this.l;
        ImageView.ScaleType scaleType = dz7Var.w.getScaleType();
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.FIT_CENTER;
        if (scaleType != scaleType2) {
            dz7Var.w.setScaleType(scaleType2);
        }
    }

    public final void E(EpisodeEntity episodeEntity) {
        episodeEntity.getClass();
        dz7 dz7Var = this.l;
        TextView textView = dz7Var.r.G;
        textView.getClass();
        w34.r(textView);
        dz7Var.r.G.setText(mq5.r(episodeEntity.getLike_count()));
        if (episodeEntity.getIs_like() == 1) {
            dz7Var.r.t.setImageResource(R.drawable.icon_item_video_like2);
            dz7Var.r.t.setContentDescription(ji1.o(R.string.description_dislike));
        } else {
            dz7Var.r.t.setImageResource(R.drawable.icon_item_video_like_none);
            dz7Var.r.t.setContentDescription(ji1.o(R.string.description_like));
        }
    }

    public final void F() {
        x();
        dz7 dz7Var = this.l;
        dz7Var.v.j();
        dz7Var.v.d();
        qw4 qw4Var = dz7Var.r;
        qw4Var.w.j();
        qw4Var.w.d();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = qw4Var.r.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = qw4Var.t.animate();
        if (viewPropertyAnimatorAnimate2 != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = qw4Var.x.animate();
        if (viewPropertyAnimatorAnimate3 != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate4 = qw4Var.y.animate();
        if (viewPropertyAnimatorAnimate4 != null) {
            viewPropertyAnimatorAnimate4.cancel();
        }
        qw4Var.r.clearAnimation();
        qw4Var.t.clearAnimation();
    }

    public final void G() {
        ViewGroup.LayoutParams layoutParams;
        dz7 dz7Var = this.l;
        View view = dz7Var.r.d;
        view.getClass();
        goa.i(view);
        ConstraintLayout constraintLayout = dz7Var.x;
        constraintLayout.getClass();
        goa.i(constraintLayout);
        FrameLayout frameLayout = dz7Var.B;
        frameLayout.getClass();
        u8b.r(0, frameLayout);
        SeekBar seekBar = dz7Var.K;
        seekBar.getClass();
        goa.j(seekBar);
        Space space = dz7Var.M;
        space.getClass();
        goa.u(-goa.e(4.0f), space);
        EpisodeEntity episodeEntity = this.m;
        if (episodeEntity != null && episodeEntity.getScreen_mode() == 0) {
            TextureView textureViewJ = J();
            if (textureViewJ == null || (layoutParams = textureViewJ.getLayoutParams()) == null) {
                return;
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = 17;
                layoutParams2.topMargin = 0;
            }
            TextureView textureViewJ2 = J();
            if (textureViewJ2 != null) {
                textureViewJ2.setLayoutParams(layoutParams);
            }
        }
        this.k = true;
    }

    public final void H() {
        h hVar;
        h hVar2 = this.n;
        Context context = this.a;
        dz7 dz7Var = this.l;
        if (hVar2 != null && hVar2.d0() && ((hVar = this.n) == null || !hVar.b0())) {
            if (u8b.o(context)) {
                View view = dz7Var.r.d;
                view.getClass();
                goa.i(view);
            } else {
                View view2 = dz7Var.r.d;
                view2.getClass();
                goa.s(view2);
            }
        }
        if (!u8b.o(context)) {
            ConstraintLayout constraintLayout = dz7Var.x;
            constraintLayout.getClass();
            goa.s(constraintLayout);
            FrameLayout frameLayout = dz7Var.B;
            frameLayout.getClass();
            u8b.r(goa.e(16.0f), frameLayout);
            SeekBar seekBar = dz7Var.K;
            seekBar.getClass();
            goa.s(seekBar);
            Space space = dz7Var.M;
            space.getClass();
            goa.u(0, space);
        }
        C();
        this.k = false;
    }

    public final LandControlView I(boolean z) {
        LandControlView landControlView;
        if (this.p == null && z) {
            ViewStub viewStub = (ViewStub) this.l.E.a;
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            LandControlView landControlView2 = viewInflate instanceof LandControlView ? (LandControlView) viewInflate : null;
            this.p = landControlView2;
            if (landControlView2 != null) {
                landControlView2.i();
            }
            final LandControlView landControlView3 = this.p;
            final int i2 = 1;
            if (landControlView3 != null) {
                landControlView3.k = this.n;
                landControlView3.j = this;
                gx7 gx7Var = landControlView3.f2244i;
                ImageView imageView = gx7Var.q;
                TextView textView = gx7Var.G;
                final int i3 = 0;
                imageView.setOnClickListener(new View.OnClickListener() { // from class: mn5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i3;
                        LandControlView landControlView4 = landControlView3;
                        switch (i4) {
                            case 0:
                                int i5 = LandControlView.l;
                                Context context = landControlView4.getContext();
                                context.getClass();
                                ((EpisodePlayerActivity) context).M();
                                break;
                            default:
                                Function0 function0 = landControlView4.doubleClickListener;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                break;
                        }
                    }
                });
                gx7Var.t.setOnClickListener(new View.OnClickListener() { // from class: mn5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i2;
                        LandControlView landControlView4 = landControlView3;
                        switch (i4) {
                            case 0:
                                int i5 = LandControlView.l;
                                Context context = landControlView4.getContext();
                                context.getClass();
                                ((EpisodePlayerActivity) context).M();
                                break;
                            default:
                                Function0 function0 = landControlView4.doubleClickListener;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                break;
                        }
                    }
                });
                gx7Var.B.setOnSeekBarChangeListener(new pn5(landControlView3, i3));
                goa.n(new Function0() { // from class: nn5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        mr6 mr6Var;
                        int i4 = i3;
                        LandControlView landControlView4 = landControlView3;
                        switch (i4) {
                            case 0:
                                h hVar = landControlView4.k;
                                if ((hVar == null || (mr6Var = hVar.b0) == null) ? false : Intrinsics.b(mr6Var.getValue(), Boolean.TRUE)) {
                                    Function0 function0 = landControlView4.onClickCatalog;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    landControlView4.n(false, false, false);
                                }
                                return Unit.a;
                            case 1:
                                return LandControlView.a(landControlView4);
                            case 2:
                                return LandControlView.b(landControlView4);
                            case 3:
                                int i5 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                            default:
                                int i6 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                        }
                    }
                }, gx7Var.w);
                Function0 function0 = new Function0() { // from class: nn5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        mr6 mr6Var;
                        int i4 = i2;
                        LandControlView landControlView4 = landControlView3;
                        switch (i4) {
                            case 0:
                                h hVar = landControlView4.k;
                                if ((hVar == null || (mr6Var = hVar.b0) == null) ? false : Intrinsics.b(mr6Var.getValue(), Boolean.TRUE)) {
                                    Function0 function1 = landControlView4.onClickCatalog;
                                    if (function1 != null) {
                                        function1.invoke();
                                    }
                                    landControlView4.n(false, false, false);
                                }
                                return Unit.a;
                            case 1:
                                return LandControlView.a(landControlView4);
                            case 2:
                                return LandControlView.b(landControlView4);
                            case 3:
                                int i5 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                            default:
                                int i6 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                        }
                    }
                };
                ImageView imageView2 = gx7Var.s;
                imageView2.getClass();
                jr0.L(function0, imageView2);
                AppCompatTextView appCompatTextView = gx7Var.F;
                appCompatTextView.getClass();
                jr0.L(function0, appCompatTextView);
                final int i4 = 2;
                Function0 function1 = new Function0() { // from class: nn5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        mr6 mr6Var;
                        int i5 = i4;
                        LandControlView landControlView4 = landControlView3;
                        switch (i5) {
                            case 0:
                                h hVar = landControlView4.k;
                                if ((hVar == null || (mr6Var = hVar.b0) == null) ? false : Intrinsics.b(mr6Var.getValue(), Boolean.TRUE)) {
                                    Function0 function2 = landControlView4.onClickCatalog;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    landControlView4.n(false, false, false);
                                }
                                return Unit.a;
                            case 1:
                                return LandControlView.a(landControlView4);
                            case 2:
                                return LandControlView.b(landControlView4);
                            case 3:
                                int i6 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                            default:
                                int i7 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                        }
                    }
                };
                ImageView imageView3 = gx7Var.r;
                imageView3.getClass();
                jr0.L(function1, imageView3);
                AppCompatTextView appCompatTextView2 = gx7Var.D;
                appCompatTextView2.getClass();
                jr0.L(function1, appCompatTextView2);
                h hVar = landControlView3.k;
                textView.setText((hVar != null ? Float.valueOf(hVar.Y0) : 1) + "x");
                final int i5 = 3;
                goa.n(new Function0() { // from class: nn5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        mr6 mr6Var;
                        int i6 = i5;
                        LandControlView landControlView4 = landControlView3;
                        switch (i6) {
                            case 0:
                                h hVar2 = landControlView4.k;
                                if ((hVar2 == null || (mr6Var = hVar2.b0) == null) ? false : Intrinsics.b(mr6Var.getValue(), Boolean.TRUE)) {
                                    Function0 function2 = landControlView4.onClickCatalog;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    landControlView4.n(false, false, false);
                                }
                                return Unit.a;
                            case 1:
                                return LandControlView.a(landControlView4);
                            case 2:
                                return LandControlView.b(landControlView4);
                            case 3:
                                int i7 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                            default:
                                int i8 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                        }
                    }
                }, textView);
                final int i6 = 4;
                goa.n(new Function0() { // from class: nn5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        mr6 mr6Var;
                        int i7 = i6;
                        LandControlView landControlView4 = landControlView3;
                        switch (i7) {
                            case 0:
                                h hVar2 = landControlView4.k;
                                if ((hVar2 == null || (mr6Var = hVar2.b0) == null) ? false : Intrinsics.b(mr6Var.getValue(), Boolean.TRUE)) {
                                    Function0 function2 = landControlView4.onClickCatalog;
                                    if (function2 != null) {
                                        function2.invoke();
                                    }
                                    landControlView4.n(false, false, false);
                                }
                                return Unit.a;
                            case 1:
                                return LandControlView.a(landControlView4);
                            case 2:
                                return LandControlView.b(landControlView4);
                            case 3:
                                int i8 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                            default:
                                int i9 = LandControlView.l;
                                landControlView4.h();
                                return Unit.a;
                        }
                    }
                }, gx7Var.v);
            }
            EpisodeEntity episodeEntity = this.m;
            if (episodeEntity != null && (landControlView = this.p) != null) {
                landControlView.d(episodeEntity, true);
            }
        }
        return this.p;
    }

    public final TextureView J() {
        View childAt = this.l.V.getChildAt(0);
        if (childAt instanceof TextureView) {
            return (TextureView) childAt;
        }
        return null;
    }

    public final void K() {
        h hVar;
        mr6 mr6Var;
        mr6 mr6Var2;
        Boolean bool;
        h hVar2 = this.n;
        dz7 dz7Var = this.l;
        if (hVar2 == null || !hVar2.d0() || ((hVar = this.n) != null && hVar.b0())) {
            CleanScreenButton cleanScreenButton = dz7Var.q;
            cleanScreenButton.getClass();
            cleanScreenButton.setVisibility(8);
            return;
        }
        CleanScreenButton cleanScreenButton2 = dz7Var.q;
        cleanScreenButton2.getClass();
        cleanScreenButton2.setVisibility(0);
        h hVar3 = this.n;
        dz7Var.q.setCheck((hVar3 == null || (mr6Var2 = hVar3.E1) == null || (bool = (Boolean) mr6Var2.getValue()) == null) ? false : bool.booleanValue());
        h hVar4 = this.n;
        T(hVar4, (hVar4 == null || (mr6Var = hVar4.E1) == null) ? false : Intrinsics.b(mr6Var.getValue(), Boolean.FALSE), false);
    }

    public final void L(String str) {
        x19 x19VarG0;
        EpisodeEntity episodeEntity;
        h hVar = this.n;
        if (hVar == null) {
            return;
        }
        if ((str.equals("show") && hVar.l) || (x19VarG0 = hVar.G0()) == null || (episodeEntity = this.m) == null || !Intrinsics.b(episodeEntity.getBook_id(), x19VarG0.b)) {
            return;
        }
        String chapter_id = episodeEntity.getChapter_id();
        EpisodeEntity episodeEntity2 = hVar.F;
        if (Intrinsics.b(chapter_id, episodeEntity2 != null ? episodeEntity2.getChapter_id() : null)) {
            if (str.equals("show")) {
                Context context = this.a;
                EpisodePlayerActivity episodePlayerActivity = context instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) context : null;
                if (episodePlayerActivity == null || !episodePlayerActivity.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                    return;
                }
                dz7 dz7Var = this.l;
                if (!dz7Var.I.isShown() || !dz7Var.I.getGlobalVisibleRect(new Rect())) {
                    return;
                } else {
                    hVar.l = true;
                }
            }
            lt8.a.I("m_custom_event", "watchon_tv_click", b.g(new Pair("_action", str), new Pair("_story_id", episodeEntity.getBook_id()), new Pair("_chap_id", episodeEntity.getChapter_id()), new Pair("_chap_order_id", Integer.valueOf(episodeEntity.getSerial_number()))));
        }
    }

    public final void M() {
        ViewGroup.LayoutParams layoutParams;
        TextureView textureViewJ = J();
        if (textureViewJ == null || (layoutParams = textureViewJ.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = -1;
        layoutParams.height = -1;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 17;
            layoutParams2.topMargin = 0;
        }
        TextureView textureViewJ2 = J();
        if (textureViewJ2 != null) {
            textureViewJ2.setLayoutParams(layoutParams);
        }
        dz7 dz7Var = this.l;
        dz7Var.w.setLayoutParams(layoutParams);
        TextView textView = dz7Var.L;
        textView.getClass();
        textView.setVisibility(8);
        FrameLayout frameLayout = dz7Var.B;
        frameLayout.getClass();
        u8b.r(0, frameLayout);
        View view = dz7Var.r.d;
        view.getClass();
        view.setVisibility(8);
        ConstraintLayout constraintLayout = dz7Var.x;
        constraintLayout.getClass();
        constraintLayout.setVisibility(8);
        SeekBar seekBar = dz7Var.K;
        seekBar.getClass();
        seekBar.setVisibility(8);
        dz7Var.N.setLayoutParams(layoutParams);
        h hVar = this.n;
        boolean zB0 = hVar != null ? hVar.b0() : false;
        c cVar = this.f2931i;
        if (cVar != null) {
            cVar.e = zB0;
        }
    }

    public final void N(float f, boolean z) {
        TextureView textureViewJ;
        ViewGroup.LayoutParams layoutParams;
        NewPlayerPanelView newPlayerPanelView;
        oq7 oq7Var;
        h hVar = this.n;
        if (hVar != null && (oq7Var = hVar.w1) != null) {
            AtomicBoolean atomicBoolean = oq7.o;
            if (oq7Var.e(null)) {
                return;
            }
        }
        h hVar2 = this.n;
        boolean zB0 = hVar2 != null ? hVar2.b0() : false;
        c cVar = this.f2931i;
        if (cVar != null) {
            cVar.e = zB0;
        }
        EpisodeEntity episodeEntity = this.m;
        Context context = this.a;
        dz7 dz7Var = this.l;
        if (episodeEntity != null && episodeEntity.getScreen_mode() == 0) {
            int iJ = j();
            if (((6 <= iJ && iJ < 9) || j() == -1) && (((newPlayerPanelView = this.o) == null || !goa.k(newPlayerPanelView)) && z)) {
                if (u8b.o(context)) {
                    View view = dz7Var.r.d;
                    view.getClass();
                    view.setVisibility(8);
                } else {
                    View view2 = dz7Var.r.d;
                    view2.getClass();
                    view2.setVisibility(0);
                }
            }
            K();
            NewPlayerPanelView newPlayerPanelView2 = this.o;
            if (newPlayerPanelView2 == null || !goa.k(newPlayerPanelView2)) {
                U();
            }
            if (f == 0.0f || (textureViewJ = J()) == null || (layoutParams = textureViewJ.getLayoutParams()) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = dz7Var.L.getLayoutParams();
            layoutParams.width = z69.i();
            layoutParams.height = (int) (z69.i() / f);
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams3.gravity = 16;
                layoutParams3.topMargin = -goa.e(16.0f);
            }
            TextureView textureViewJ2 = J();
            if (textureViewJ2 != null) {
                textureViewJ2.setLayoutParams(layoutParams);
            }
            dz7Var.w.setLayoutParams(layoutParams);
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = goa.e(16.0f) + (layoutParams.height / 2);
            }
            dz7Var.L.setLayoutParams(layoutParams2);
            dz7Var.N.setLayoutParams(layoutParams);
        } else if (context.getResources().getConfiguration().orientation != 1) {
            ((AppCompatActivity) context).setRequestedOrientation(1);
        }
        if (u8b.o(context)) {
            ConstraintLayout constraintLayout = dz7Var.x;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            SeekBar seekBar = dz7Var.K;
            seekBar.getClass();
            seekBar.setVisibility(8);
            FrameLayout frameLayout = dz7Var.B;
            frameLayout.getClass();
            u8b.r(0, frameLayout);
            return;
        }
        ConstraintLayout constraintLayout2 = dz7Var.x;
        constraintLayout2.getClass();
        constraintLayout2.setVisibility(0);
        SeekBar seekBar2 = dz7Var.K;
        seekBar2.getClass();
        seekBar2.setVisibility(0);
        FrameLayout frameLayout2 = dz7Var.B;
        frameLayout2.getClass();
        u8b.r(goa.e(16.0f), frameLayout2);
    }

    public final void O(int i2, boolean z) {
        dz7 dz7Var = this.l;
        ViewGroup.LayoutParams layoutParams = dz7Var.F.getLayoutParams();
        layoutParams.getClass();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        int i3 = z ? 0 : -1;
        if (((ViewGroup.MarginLayoutParams) layoutParams2).width == i2 && layoutParams2.v == i3 && !layoutParams2.W) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = i2;
        layoutParams2.v = i3;
        layoutParams2.W = false;
        layoutParams2.E = 0.0f;
        dz7Var.F.setLayoutParams(layoutParams2);
        W();
    }

    public final void P(h hVar, EpisodeEntity episodeEntity) {
        episodeEntity.getClass();
        dz7 dz7Var = this.l;
        dz7Var.K.setEnabled(episodeEntity.getIs_lock() != 1 || (hVar != null && hVar.w(episodeEntity)));
        SeekBar seekBar = dz7Var.K;
        Integer numValueOf = Integer.valueOf((int) episodeEntity.getDuration());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        seekBar.setMax(numValueOf != null ? numValueOf.intValue() : 1);
    }

    public final void Q(boolean z) {
        VttSubtitleView vttSubtitleView;
        int i2 = z ? 0 : 4;
        if (!z && (vttSubtitleView = this.f2930h) != null) {
            vttSubtitleView.clearAll();
        }
        dz7 dz7Var = this.l;
        RelativeLayout relativeLayout = dz7Var.N;
        if (relativeLayout.getVisibility() != i2) {
            relativeLayout.setVisibility(i2);
        }
        RelativeLayout relativeLayout2 = dz7Var.N;
        relativeLayout2.getClass();
        rv.S("PlayCommon", "[Adapter] SubtitleView=" + (relativeLayout2.getVisibility() == 0) + " " + (this.f2930h == null));
    }

    public final boolean R() {
        NewPlayerPanelView newPlayerPanelView = this.o;
        return newPlayerPanelView != null && newPlayerPanelView.isShown() && newPlayerPanelView.l;
    }

    public final void S() {
        EpisodeEntity episodeEntity;
        this.u = false;
        dz7 dz7Var = this.l;
        ConstraintLayout constraintLayout = dz7Var.y;
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        h hVar = this.n;
        if (hVar != null && (episodeEntity = this.m) != null) {
            w(hVar, episodeEntity);
        }
        TextView textView = dz7Var.L;
        if (Intrinsics.b(textView.getTag(), "gone")) {
            textView.setTag("");
            textView.getContext().getClass();
            Lazy lazy = u8b.a;
            if (z69.i() < goa.f(600) || Build.VERSION.SDK_INT <= 35) {
                textView.setVisibility(0);
            }
        }
    }

    public final void T(h hVar, boolean z, boolean z2) {
        PlayletEntity playletEntity;
        if (hVar == null || (playletEntity = hVar.E) == null) {
            return;
        }
        h hVar2 = this.n;
        dz7 dz7Var = this.l;
        if ((hVar2 == null || !hVar2.b0()) && !u8b.o(this.a)) {
            View view = dz7Var.r.d;
            view.getClass();
            view.setVisibility(0);
        }
        if (!z) {
            if (z2) {
                ConstraintLayout constraintLayout = dz7Var.r.x;
                constraintLayout.getClass();
                u8b.g(constraintLayout);
                LinearLayout linearLayout = dz7Var.r.y;
                linearLayout.getClass();
                u8b.g(linearLayout);
                return;
            }
            ConstraintLayout constraintLayout2 = dz7Var.r.x;
            constraintLayout2.getClass();
            constraintLayout2.setVisibility(8);
            LinearLayout linearLayout2 = dz7Var.r.y;
            linearLayout2.getClass();
            linearLayout2.setVisibility(8);
            return;
        }
        if (playletEntity.getIsInstanceEntity()) {
            ConstraintLayout constraintLayout3 = dz7Var.r.x;
            constraintLayout3.getClass();
            constraintLayout3.setVisibility(8);
            LinearLayout linearLayout3 = dz7Var.r.y;
            linearLayout3.getClass();
            linearLayout3.setVisibility(8);
            return;
        }
        if (z2) {
            ConstraintLayout constraintLayout4 = dz7Var.r.x;
            constraintLayout4.getClass();
            u8b.u(constraintLayout4);
            LinearLayout linearLayout4 = dz7Var.r.y;
            linearLayout4.getClass();
            u8b.u(linearLayout4);
            return;
        }
        ConstraintLayout constraintLayout5 = dz7Var.r.x;
        constraintLayout5.getClass();
        constraintLayout5.setVisibility(0);
        LinearLayout linearLayout5 = dz7Var.r.y;
        linearLayout5.getClass();
        linearLayout5.setVisibility(0);
    }

    public final void U() {
        if (k.k.r().getHorizontal_screen_switch()) {
            Lazy lazy = u8b.a;
            this.a.getClass();
            if (z69.i() >= goa.f(600) && Build.VERSION.SDK_INT > 35) {
                try {
                    if (!"samsung".equalsIgnoreCase(Build.MANUFACTURER) && !"samsung".equalsIgnoreCase(Build.BRAND)) {
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            TextView textView = this.l.L;
            textView.getClass();
            textView.setVisibility(0);
        }
    }

    public final void V() {
        dz7 dz7Var = this.l;
        TextView textView = dz7Var.P;
        LinearLayout linearLayout = dz7Var.z;
        textView.getClass();
        if (textView.getVisibility() == 0) {
            h5b h5bVar = new h5b(this, 3);
            if (linearLayout.getWidth() > 0) {
                h5bVar.invoke();
            } else {
                linearLayout.post(new rz9(h5bVar, 19));
            }
        }
    }

    public final void W() {
        int iIntValue;
        int iIntValue2;
        dz7 dz7Var = this.l;
        LinearLayout linearLayout = dz7Var.F;
        linearLayout.getClass();
        TextView textView = dz7Var.T;
        textView.getClass();
        int width = dz7Var.A.getWidth();
        if (width <= 0 || textView.getVisibility() != 0) {
            return;
        }
        Integer numValueOf = Integer.valueOf(linearLayout.getLayoutParams().width);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null && (iIntValue2 = numValueOf.intValue()) <= width) {
            width = iIntValue2;
        }
        int paddingRight = linearLayout.getPaddingRight() + linearLayout.getPaddingLeft();
        ImageView imageView = dz7Var.u;
        imageView.getClass();
        TextView textView2 = dz7Var.R;
        textView2.getClass();
        TextView textView3 = dz7Var.S;
        textView3.getClass();
        for (View view : cd1.i(imageView, textView, textView2, textView3)) {
            if (view.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                paddingRight += (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0) + (marginLayoutParams != null ? marginLayoutParams.rightMargin : 0);
                if (view != textView) {
                    if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        iIntValue = textView4.getCompoundPaddingRight() + textView4.getCompoundPaddingLeft() + ((int) Math.ceil(textView4.getPaint().measureText(textView4.getText().toString())));
                    } else {
                        Integer numValueOf2 = Integer.valueOf(view.getLayoutParams().width);
                        if (numValueOf2.intValue() < 0) {
                            numValueOf2 = null;
                        }
                        iIntValue = numValueOf2 != null ? numValueOf2.intValue() : view.getMeasuredWidth();
                    }
                    paddingRight += iIntValue;
                }
            }
        }
        int i2 = width - paddingRight;
        int i3 = i2 >= 0 ? i2 : 0;
        if (textView.getMaxWidth() != i3) {
            textView.setMaxWidth(i3);
        }
    }

    @Override // defpackage.qq4
    public final a6b a() {
        return this.l;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x017a  */
    public final void w(h hVar, EpisodeEntity episodeEntity) {
        int i2;
        int chapter_count;
        CharSequence text;
        String strO;
        String strConcat;
        BookDetailSeries bookDetailSeries;
        String season_short_name;
        String string;
        if (!Intrinsics.b(this.s, episodeEntity.getBook_id()) || this.u) {
            x();
            PlayerPlaylistInfo playerPlaylistInfo = (PlayerPlaylistInfo) hVar.g.getValue();
            x19 x19VarG0 = hVar.G0();
            dz7 dz7Var = this.l;
            boolean z = (x19VarG0 == null || this.u || !(dz7Var.d.getContext() instanceof EpisodePlayerActivity)) ? false : true;
            boolean z2 = playerPlaylistInfo != null && xxa.a.h0();
            boolean z3 = z || z2;
            boolean z4 = z3 && (dz7Var.d.getContext() instanceof EpisodePlayerActivity) && !this.u;
            ConstraintLayout constraintLayout = dz7Var.A;
            TextView textView = dz7Var.S;
            TextView textView2 = dz7Var.P;
            ConstraintLayout constraintLayout2 = dz7Var.y;
            TextView textView3 = dz7Var.T;
            constraintLayout.getClass();
            constraintLayout.setVisibility(z4 ? 0 : 8);
            constraintLayout2.getClass();
            constraintLayout2.setVisibility((z4 || this.u) ? 8 : 0);
            ConstraintLayout constraintLayout3 = dz7Var.I;
            constraintLayout3.getClass();
            constraintLayout3.setVisibility(z ? 0 : 8);
            ImageView imageView = dz7Var.J;
            Integer numValueOf = x19VarG0 != null ? Integer.valueOf(x19VarG0.d) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                i2 = 2131232360;
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                i2 = R.drawable.rstv_player_coin;
            } else {
                i2 = (numValueOf != null && numValueOf.intValue() == 3) ? R.drawable.rstv_player_gems : 0;
            }
            imageView.setImageResource(i2);
            ConstraintLayout constraintLayout4 = dz7Var.G;
            constraintLayout4.getClass();
            constraintLayout4.setVisibility((z || !z2) ? 8 : 0);
            if (!z4) {
                if (this.u) {
                    return;
                }
                constraintLayout2.post(new rz9(this, 18));
                return;
            }
            if (z3) {
                LinearLayout linearLayout = dz7Var.F;
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                layoutParams.getClass();
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
                chapter_count = 0;
                layoutParams2.v = 0;
                layoutParams2.W = true;
                layoutParams2.E = 0.0f;
                linearLayout.setLayoutParams(layoutParams2);
            } else {
                chapter_count = 0;
            }
            dz7Var.t.setScaleX(ji1.x() ? -1.0f : 1.0f);
            TextView textView4 = dz7Var.U;
            Context context = dz7Var.d.getContext();
            String title = playerPlaylistInfo != null ? playerPlaylistInfo.getTitle() : null;
            String str = "";
            if (title == null) {
                title = "";
            }
            textView4.setText(context.getString(R.string.player_playlist_title_format, title));
            TextView textView5 = dz7Var.Q;
            String strValueOf = playerPlaylistInfo != null ? String.valueOf(playerPlaylistInfo.getBookCount()) : null;
            if (strValueOf == null) {
                strValueOf = "";
            }
            textView5.setText(strValueOf);
            if (!z3 || (bookDetailSeries = hVar.f0) == null || (season_short_name = bookDetailSeries.getSeason_short_name()) == null || (string = StringsKt.x0(season_short_name).toString()) == null) {
                text = textView2.getText();
            } else {
                text = string.length() > 0 ? string : null;
                if (text == null) {
                    text = textView2.getText();
                }
            }
            textView3.setText(text);
            textView3.getClass();
            CharSequence text2 = textView3.getText();
            textView3.setVisibility((text2 == null || StringsKt.V(text2)) ? 8 : chapter_count);
            TextView textView6 = dz7Var.R;
            if (episodeEntity.getVideo_type() == 1) {
                Locale locale = Locale.ENGLISH;
                String strO2 = ji1.o(R.string.ep_d);
                strO2.getClass();
                strO = String.format(locale, strO2, Arrays.copyOf(new Object[]{Integer.valueOf(episodeEntity.getSerial_number())}, 1));
            } else {
                strO = ji1.o(R.string.trailer);
            }
            textView6.setText(strO);
            PlayletEntity playletEntity = hVar.E;
            int i3 = (playletEntity == null || playletEntity.getIsInstanceEntity() || (episodeEntity.getVideo_type() != 1 && hVar.t.size() == 1)) ? chapter_count : 1;
            textView.getClass();
            textView.setVisibility(i3 != 0 ? chapter_count : 8);
            if (i3 != 0) {
                CatalogBean catalogBean = (CatalogBean) CollectionsKt.W(hVar.t);
                if (catalogBean != null) {
                    chapter_count = catalogBean.getSerial_number();
                } else {
                    PlayletEntity playletEntity2 = hVar.E;
                    if (playletEntity2 != null) {
                        chapter_count = playletEntity2.getChapter_count();
                    }
                }
                if (z3) {
                    strConcat = dv9.h("/", chapter_count);
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    String strO3 = ji1.o(R.string.ep_d);
                    strO3.getClass();
                    strConcat = "/".concat(String.format(locale2, strO3, Arrays.copyOf(new Object[]{Integer.valueOf(chapter_count)}, 1)));
                }
                str = strConcat;
            }
            textView.setText(str);
            W();
        }
    }

    public final void x() {
        this.s = null;
        dz7 dz7Var = this.l;
        dz7Var.I.animate().withEndAction(null).cancel();
        dz7Var.I.setAlpha(1.0f);
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.t;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.t;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.t = null;
        O(-2, false);
    }

    public final void y(h hVar, EpisodeEntity episodeEntity) {
        PlayletEntity playletEntity;
        String sort_name;
        episodeEntity.getClass();
        if (hVar == null || (playletEntity = hVar.E) == null) {
            return;
        }
        BookDetailSeries bookDetailSeries = hVar.f0;
        String string = (bookDetailSeries == null || (sort_name = bookDetailSeries.getSort_name()) == null) ? null : StringsKt.x0(sort_name).toString();
        if (string == null) {
            string = "";
        }
        dz7 dz7Var = this.l;
        TextView textView = dz7Var.P;
        TextView textView2 = dz7Var.O;
        textView.setText(string);
        TextView textView3 = dz7Var.P;
        textView3.getClass();
        textView3.setVisibility(string.length() > 0 ? 0 : 8);
        textView2.getClass();
        textView2.getClass();
        w34.k(textView2, new ln5(episodeEntity, playletEntity, hVar, 1));
        V();
        w(hVar, episodeEntity);
    }

    public final void z(h hVar) {
        hVar.getClass();
        PlayletEntity playletEntity = hVar.E;
        if (playletEntity == null) {
            return;
        }
        dz7 dz7Var = this.l;
        TextView textView = dz7Var.r.C;
        textView.getClass();
        w34.r(textView);
        dz7Var.r.C.setText(mq5.r(playletEntity.getCollect_count()));
        if (playletEntity.is_collect() == 1) {
            dz7Var.r.r.setImageResource(R.drawable.icon_item_video_collect_40);
            dz7Var.r.r.setContentDescription(ji1.o(R.string.description_un_collect));
        } else {
            dz7Var.r.r.setImageResource(R.drawable.icon_item_video_collect_none_40);
            dz7Var.r.r.setContentDescription(ji1.o(R.string.description_collect));
        }
    }
}
