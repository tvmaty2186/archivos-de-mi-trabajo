package com.newleaf.app.android.victor.player.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.c0;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;
import com.newleaf.app.android.victor.hall.bean.AiContentTag;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.PlayBackReport$CommonParameter;
import com.newleaf.app.android.victor.player.PlayBackStatistics$PopupTypes;
import com.newleaf.app.android.victor.player.bean.CoinsExperience;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.unity3d.ads.BuildConfig;
import defpackage.do3;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.dy7;
import defpackage.ev7;
import defpackage.g4b;
import defpackage.g58;
import defpackage.gd7;
import defpackage.hv7;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.jr0;
import defpackage.js1;
import defpackage.k5b;
import defpackage.ki1;
import defpackage.kl4;
import defpackage.l5b;
import defpackage.lt8;
import defpackage.nc1;
import defpackage.oq7;
import defpackage.oq8;
import defpackage.p57;
import defpackage.ps7;
import defpackage.pw4;
import defpackage.px8;
import defpackage.r55;
import defpackage.rp4;
import defpackage.rv;
import defpackage.tt8;
import defpackage.wi;
import defpackage.xxa;
import defpackage.xz8;
import defpackage.y02;
import defpackage.ya;
import defpackage.yt9;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public final Context a;
    public final h b;
    public final dy7 c;
    public final PlayerContainerView2 d;
    public PlayerMoreDialog e;
    public PlayerSpeedLandDialog f;
    public PlayerQualityDialog g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SubscribeVipDialog f2200i;
    public PlayerSubtitleDialog j;
    public HDExperienceBottomHintDialog k;
    public nc1 l;
    public PlayerSpeedRateDialog m;
    public int n;
    public long o;
    public yt9 p;
    public yt9 q;
    public View r;
    public yt9 s;
    public boolean t;
    public boolean u;
    public boolean v;

    public a(Context context, h hVar, dy7 dy7Var, PlayerContainerView2 playerContainerView2) {
        this.a = context;
        this.b = hVar;
        this.c = dy7Var;
        this.d = playerContainerView2;
    }

    public static final void a(a aVar, String str) {
        oq8 t;
        int i2;
        PlayBackStatistics$PopupTypes playBackStatistics$PopupTypes;
        h hVar = aVar.b;
        if (hVar != null) {
            PlayerContainerView2 playerContainerView2 = aVar.d;
            EpisodeEntity episodeEntity = hVar.F;
            if (episodeEntity == null || (t = playerContainerView2.getT()) == null) {
                return;
            }
            String chapter_id = episodeEntity.getChapter_id();
            long j = hVar.u1;
            StringBuilder sbO = dv9.o("[Fallback] player_fallback,value=", str, ",chapterId=", chapter_id, ",sessionId=");
            sbO.append(j);
            rv.S("PlayView", sbO.toString());
            String t_book_id = episodeEntity.getT_book_id();
            String str2 = t_book_id == null ? "" : t_book_id;
            String chapter_id2 = episodeEntity.getChapter_id();
            String str3 = chapter_id2 == null ? "" : chapter_id2;
            int serial_number = episodeEntity.getSerial_number();
            long j2 = hVar.u1;
            if (j2 <= 0) {
                j2 = 1000000003;
            }
            ps7 ps7Var = hVar.v1;
            int screen_mode = episodeEntity.getScreen_mode();
            String str4 = hVar.Z0;
            String str5 = str4 == null ? "" : str4;
            int i3 = t.k;
            if (i3 == 0) {
                i3 = t.l;
            }
            if (i3 != 360) {
                i2 = 540;
                if (i3 != 480) {
                    if (i3 == 540) {
                        i2 = 960;
                    } else if (i3 == 720) {
                        i2 = 1280;
                    } else if (i3 == 1080) {
                        i2 = 1920;
                    } else if (i3 != 1440) {
                        i2 = i3 != 2160 ? 0 : 3840;
                    } else {
                        i2 = 2560;
                    }
                }
            } else {
                i2 = 640;
            }
            long j3 = j2;
            int i4 = screen_mode == 1 ? i3 : i2;
            if (screen_mode == 1) {
                i3 = i2;
            }
            long j4 = ps7Var != null ? ps7Var.o / 1000 : 0L;
            Integer numValueOf = null;
            String str6 = ps7Var != null ? ps7Var.s : null;
            String str7 = str6 == null ? "" : str6;
            int i5 = (ps7Var == null || !ps7Var.l) ? 0 : 1;
            int i6 = ps7Var != null ? ps7Var.m : -1;
            String str8 = ps7Var != null ? ps7Var.n : BuildConfig.FLAVOR;
            int i7 = ps7Var != null ? ps7Var.p : 1;
            if (ps7Var != null && (playBackStatistics$PopupTypes = ps7Var.r) != null) {
                numValueOf = Integer.valueOf(playBackStatistics$PopupTypes.ordinal());
            }
            LinkedHashMap linkedHashMapF = p57.f(new PlayBackReport$CommonParameter(str2, str3, serial_number, Long.valueOf(j3), i4, i3, j4, 3, i5, i6, "", 0L, str8, i7, numValueOf, Integer.valueOf(t.f3834i), str5, null, str7, null, 0, null, t.y, t.z, 3801088, null));
            linkedHashMapF.put("_action", "player_fallback");
            linkedHashMapF.put("fallback_value", str);
            tt8.a.m("m_performance_event", "play_stat", linkedHashMapF);
        }
    }

    public static final void b(a aVar) {
        dy7 dy7Var = aVar.c;
        if (dy7Var == null) {
            return;
        }
        KoLevelTagView koLevelTagView = dy7Var.C;
        ViewGroup.LayoutParams layoutParams = koLevelTagView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.width = -1;
        layoutParams2.leftMargin = 0;
        layoutParams2.setMarginStart(0);
        layoutParams2.topMargin = z69.a(44.0f);
        layoutParams2.addRule(10, 0);
        layoutParams2.addRule(3, R.id.title_space);
        koLevelTagView.setLayoutParams(layoutParams2);
    }

    public final void c() {
        HDExperienceBottomHintDialog hDExperienceBottomHintDialog = this.k;
        if (hDExperienceBottomHintDialog == null || !hDExperienceBottomHintDialog.isAdded()) {
            return;
        }
        boolean z = false;
        h hVar = this.b;
        if (hVar != null && hVar.b0()) {
            z = true;
        }
        hDExperienceBottomHintDialog.k = z;
        if (!hDExperienceBottomHintDialog.isAdded() || hDExperienceBottomHintDialog.getView() == null) {
            return;
        }
        hDExperienceBottomHintDialog.F();
    }

    public final void d(int i2, int i3) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.h(null, null, new PlayerContainerDialog$doPlaybackFallbackStrategy$1(this, i2, i3, null));
        }
    }

    public final void e() {
        View view;
        if (this.c == null || (view = this.r) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.width = -1;
        layoutParams2.leftMargin = 0;
        layoutParams2.setMarginStart(0);
        layoutParams2.topMargin = z69.a(44.0f);
        layoutParams2.addRule(10, 0);
        layoutParams2.addRule(3, R.id.title_space);
        view.setLayoutParams(layoutParams2);
    }

    public final void f() {
        PlayerMoreDialog playerMoreDialog = this.e;
        if (playerMoreDialog != null && playerMoreDialog.isAdded()) {
            playerMoreDialog.dismissAllowingStateLoss();
        }
        PlayerSpeedLandDialog playerSpeedLandDialog = this.f;
        if (playerSpeedLandDialog != null && playerSpeedLandDialog.isAdded()) {
            playerSpeedLandDialog.dismissAllowingStateLoss();
        }
        PlayerQualityDialog playerQualityDialog = this.g;
        if (playerQualityDialog != null && playerQualityDialog.isAdded()) {
            playerQualityDialog.dismissAllowingStateLoss();
        }
        SubscribeVipDialog subscribeVipDialog = this.f2200i;
        if (subscribeVipDialog != null && subscribeVipDialog.isAdded()) {
            subscribeVipDialog.dismissAllowingStateLoss();
        }
        PlayerSpeedRateDialog playerSpeedRateDialog = this.m;
        if (playerSpeedRateDialog != null && playerSpeedRateDialog.isAdded()) {
            playerSpeedRateDialog.dismissAllowingStateLoss();
        }
        PlayerSubtitleDialog playerSubtitleDialog = this.j;
        if (playerSubtitleDialog != null && playerSubtitleDialog.isAdded()) {
            playerSubtitleDialog.dismissAllowingStateLoss();
        }
        HDExperienceBottomHintDialog hDExperienceBottomHintDialog = this.k;
        if (hDExperienceBottomHintDialog != null && hDExperienceBottomHintDialog.isAdded()) {
            hDExperienceBottomHintDialog.dismissAllowingStateLoss();
        }
        nc1 nc1Var = this.l;
        if (nc1Var != null) {
            nc1Var.dismiss();
        }
        this.f2199h = false;
        this.n = 0;
        this.o = 0L;
    }

    public final void g() {
        dy7 dy7Var = this.c;
        if (dy7Var == null) {
            return;
        }
        pw4 pw4Var = dy7Var.r;
        ViewGroup.LayoutParams layoutParams = pw4Var.q.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.width = -1;
        layoutParams2.leftMargin = 0;
        layoutParams2.setMarginStart(0);
        layoutParams2.topMargin = z69.a(44.0f);
        layoutParams2.addRule(10, 0);
        layoutParams2.addRule(3, R.id.title_space);
        pw4Var.q.setLayoutParams(layoutParams2);
        rv.S("PlayView", "[LevelTag] resetNormalLevelTagAnchor use default layout, topMargin=" + layoutParams2.topMargin + ", currentPosition=" + Integer.valueOf(this.d.getMCurrentPosition()));
    }

    public final Rect h() {
        k5b k5bVarA;
        Rect rectB;
        float fFloatValue;
        h hVar = this.b;
        if (hVar != null) {
            float f = hVar.b0() ? 0.15f : 0.03f;
            dy7 dy7Var = this.c;
            if (dy7Var != null) {
                c0 c0VarFindViewHolderForLayoutPosition = dy7Var.w.findViewHolderForLayoutPosition(this.d.getMCurrentPosition());
                l5b l5bVar = c0VarFindViewHolderForLayoutPosition instanceof l5b ? (l5b) c0VarFindViewHolderForLayoutPosition : null;
                if (l5bVar != null && (k5bVarA = l5bVar.a()) != null) {
                    RelativeLayout relativeLayout = dy7Var.s;
                    relativeLayout.getClass();
                    EpisodeEntity episodeEntity = hVar.F;
                    Float fValueOf = episodeEntity != null ? Float.valueOf(episodeEntity.getAspectRatio()) : null;
                    wi wiVar = k5bVarA.c;
                    if (wiVar != null) {
                        TextureView textureViewA = wiVar.a();
                        float f2 = 0.0f;
                        if (Intrinsics.a(0.0f, fValueOf) || fValueOf == null) {
                            wi wiVar2 = k5bVarA.c;
                            int iL = wiVar2 != null ? wiVar2.l() : 0;
                            wi wiVar3 = k5bVarA.c;
                            int iK = wiVar3 != null ? wiVar3.k() : 0;
                            if (iL > 0 && iK > 0) {
                                f2 = iL / iK;
                            }
                            fFloatValue = f2;
                        } else {
                            fFloatValue = fValueOf.floatValue();
                        }
                        wi wiVar4 = k5bVarA.c;
                        rectB = g4b.b(relativeLayout, textureViewA, fFloatValue, wiVar4 != null ? wiVar4.f3751i : null);
                    } else {
                        rectB = null;
                    }
                    if (rectB != null) {
                        int iHeight = (int) (rectB.height() * f);
                        return new Rect(rectB.left, rectB.top + (iHeight >= 0 ? iHeight : 0), rectB.right, rectB.bottom);
                    }
                }
            }
        }
        return null;
    }

    public final boolean i() {
        Integer numValueOf;
        int screen_mode;
        h hVar = this.b;
        if (hVar == null) {
            return false;
        }
        EpisodeEntity episodeEntity = hVar.F;
        if (episodeEntity == null) {
            PlayletEntity playletEntity = hVar.E;
            if (playletEntity != null) {
                screen_mode = playletEntity.getScreen_mode();
            } else {
                numValueOf = null;
            }
            return numValueOf == null || numValueOf.intValue() != 1;
        }
        screen_mode = episodeEntity.getScreen_mode();
        numValueOf = Integer.valueOf(screen_mode);
        if (numValueOf == null) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00e6 A[Catch: all -> 0x012d, TryCatch #0 {all -> 0x012d, blocks: (B:3:0x0004, B:10:0x0010, B:12:0x0017, B:14:0x001d, B:16:0x0021, B:18:0x0027, B:22:0x0034, B:24:0x003a, B:28:0x0044, B:30:0x004b, B:32:0x0055, B:34:0x0074, B:36:0x007c, B:38:0x0082, B:39:0x0084, B:41:0x008b, B:42:0x0090, B:44:0x0094, B:46:0x009a, B:48:0x00a1, B:55:0x00ba, B:58:0x00c2, B:60:0x00c6, B:61:0x00c9, B:63:0x00d4, B:64:0x00e1, B:80:0x0129, B:49:0x00a5, B:51:0x00a9, B:54:0x00b0, B:65:0x00e6, B:67:0x0101, B:68:0x0104, B:72:0x010e, B:74:0x0115, B:75:0x011a, B:77:0x011e, B:79:0x0124), top: B:85:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0101 A[Catch: all -> 0x012d, TryCatch #0 {all -> 0x012d, blocks: (B:3:0x0004, B:10:0x0010, B:12:0x0017, B:14:0x001d, B:16:0x0021, B:18:0x0027, B:22:0x0034, B:24:0x003a, B:28:0x0044, B:30:0x004b, B:32:0x0055, B:34:0x0074, B:36:0x007c, B:38:0x0082, B:39:0x0084, B:41:0x008b, B:42:0x0090, B:44:0x0094, B:46:0x009a, B:48:0x00a1, B:55:0x00ba, B:58:0x00c2, B:60:0x00c6, B:61:0x00c9, B:63:0x00d4, B:64:0x00e1, B:80:0x0129, B:49:0x00a5, B:51:0x00a9, B:54:0x00b0, B:65:0x00e6, B:67:0x0101, B:68:0x0104, B:72:0x010e, B:74:0x0115, B:75:0x011a, B:77:0x011e, B:79:0x0124), top: B:85:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x010e A[Catch: all -> 0x012d, TRY_ENTER, TryCatch #0 {all -> 0x012d, blocks: (B:3:0x0004, B:10:0x0010, B:12:0x0017, B:14:0x001d, B:16:0x0021, B:18:0x0027, B:22:0x0034, B:24:0x003a, B:28:0x0044, B:30:0x004b, B:32:0x0055, B:34:0x0074, B:36:0x007c, B:38:0x0082, B:39:0x0084, B:41:0x008b, B:42:0x0090, B:44:0x0094, B:46:0x009a, B:48:0x00a1, B:55:0x00ba, B:58:0x00c2, B:60:0x00c6, B:61:0x00c9, B:63:0x00d4, B:64:0x00e1, B:80:0x0129, B:49:0x00a5, B:51:0x00a9, B:54:0x00b0, B:65:0x00e6, B:67:0x0101, B:68:0x0104, B:72:0x010e, B:74:0x0115, B:75:0x011a, B:77:0x011e, B:79:0x0124), top: B:85:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0115 A[Catch: all -> 0x012d, TryCatch #0 {all -> 0x012d, blocks: (B:3:0x0004, B:10:0x0010, B:12:0x0017, B:14:0x001d, B:16:0x0021, B:18:0x0027, B:22:0x0034, B:24:0x003a, B:28:0x0044, B:30:0x004b, B:32:0x0055, B:34:0x0074, B:36:0x007c, B:38:0x0082, B:39:0x0084, B:41:0x008b, B:42:0x0090, B:44:0x0094, B:46:0x009a, B:48:0x00a1, B:55:0x00ba, B:58:0x00c2, B:60:0x00c6, B:61:0x00c9, B:63:0x00d4, B:64:0x00e1, B:80:0x0129, B:49:0x00a5, B:51:0x00a9, B:54:0x00b0, B:65:0x00e6, B:67:0x0101, B:68:0x0104, B:72:0x010e, B:74:0x0115, B:75:0x011a, B:77:0x011e, B:79:0x0124), top: B:85:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x011e A[Catch: all -> 0x012d, TryCatch #0 {all -> 0x012d, blocks: (B:3:0x0004, B:10:0x0010, B:12:0x0017, B:14:0x001d, B:16:0x0021, B:18:0x0027, B:22:0x0034, B:24:0x003a, B:28:0x0044, B:30:0x004b, B:32:0x0055, B:34:0x0074, B:36:0x007c, B:38:0x0082, B:39:0x0084, B:41:0x008b, B:42:0x0090, B:44:0x0094, B:46:0x009a, B:48:0x00a1, B:55:0x00ba, B:58:0x00c2, B:60:0x00c6, B:61:0x00c9, B:63:0x00d4, B:64:0x00e1, B:80:0x0129, B:49:0x00a5, B:51:0x00a9, B:54:0x00b0, B:65:0x00e6, B:67:0x0101, B:68:0x0104, B:72:0x010e, B:74:0x0115, B:75:0x011a, B:77:0x011e, B:79:0x0124), top: B:85:0x0004 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x00e6, please report this as an issue */
    public final void j(boolean z, boolean z2) {
        h hVar;
        yt9 yt9Var;
        View view;
        View view2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        try {
            px8 px8Var = Result.Companion;
            dy7 dy7Var = this.c;
            if (dy7Var == null || (hVar = this.b) == null) {
                return;
            }
            ArrayList arrayList = hVar.K0;
            PlayletEntity playletEntity = hVar.E;
            Object objB = null;
            objB = null;
            objB = null;
            String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
            PlayletEntity playletEntity2 = hVar.E;
            AiContentTag ai_tag = playletEntity2 != null ? playletEntity2.getAi_tag() : null;
            if (xxa.a.X() || book_id == null || book_id.length() <= 0 || arrayList.contains(book_id) || !z || ai_tag == null) {
                rv.S("PlayView", "[LevelTag][AI] showAiLevelTag hide,show=" + z + ",isHideAnim=" + z2);
                yt9Var = this.q;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                this.q = null;
                this.v = false;
                view = this.r;
                if (!z2) {
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    view2 = this.r;
                    if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
                        viewPropertyAnimatorAnimate.cancel();
                        objB = Unit.a;
                    }
                } else if (view != null) {
                    objB = jr0.b(view);
                }
            } else {
                int i2 = 1;
                if (ai_tag.getEnabled()) {
                    oq7 oq7Var = hVar.w1;
                    AtomicBoolean atomicBoolean = oq7.o;
                    if (oq7Var.e(null)) {
                        rv.S("PlayView", "[LevelTag][AI] showAiLevelTag hide,show=" + z + ",isHideAnim=" + z2);
                        yt9Var = this.q;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        this.q = null;
                        this.v = false;
                        view = this.r;
                        if (!z2) {
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            view2 = this.r;
                            if (view2 != null) {
                                viewPropertyAnimatorAnimate.cancel();
                                objB = Unit.a;
                            }
                        } else if (view != null) {
                            objB = jr0.b(view);
                        }
                    } else {
                        rv.S("PlayView", "[LevelTag][AI] showAiLevelTag start,bookId=" + book_id + ",duration=" + ai_tag.getDisplayDuration());
                        if (this.r == null) {
                            ViewStub viewStub = (ViewStub) dy7Var.I.a;
                            this.r = viewStub != null ? viewStub.inflate() : null;
                        }
                        arrayList.add(book_id);
                        View view3 = this.r;
                        if (view3 != null) {
                            view3.setAlpha(1.0f);
                        }
                        PlayletEntity playletEntity3 = hVar.E;
                        if (playletEntity3 == null || playletEntity3.getScreen_mode() != 1) {
                            View view4 = this.r;
                            if (view4 != null) {
                                view4.setVisibility(4);
                            }
                            if (dy7Var != null) {
                                dy7Var.s.post(new hv7(this, i2));
                            }
                        } else {
                            e();
                            View view5 = this.r;
                            if (view5 != null) {
                                view5.setVisibility(0);
                            }
                        }
                        int displayDuration = ai_tag.getDisplayDuration();
                        if (displayDuration < 3) {
                            displayDuration = 3;
                        }
                        yt9 yt9Var2 = this.q;
                        if (yt9Var2 != null) {
                            yt9Var2.h(null);
                        }
                        View view6 = dy7Var.d;
                        view6.getClass();
                        ds5 ds5VarD = xz8.D(view6);
                        this.q = ds5VarD != null ? ki1.C(b.a(ds5VarD), null, null, new PlayerContainerDialog$showAiLevelTag$1$1(displayDuration, this, null), 3) : null;
                        objB = Unit.a;
                    }
                } else {
                    rv.S("PlayView", "[LevelTag][AI] showAiLevelTag hide,show=" + z + ",isHideAnim=" + z2);
                    yt9Var = this.q;
                    if (yt9Var != null) {
                        yt9Var.h(null);
                    }
                    this.q = null;
                    this.v = false;
                    view = this.r;
                    if (!z2) {
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        view2 = this.r;
                        if (view2 != null) {
                            viewPropertyAnimatorAnimate.cancel();
                            objB = Unit.a;
                        }
                    } else if (view != null) {
                        objB = jr0.b(view);
                    }
                }
            }
            Result.m806constructorimpl(objB);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void k(CoinsExperience coinsExperience) {
        h hVar = this.b;
        if (hVar == null || k.k.q() || hVar.b0()) {
            return;
        }
        oq7 oq7Var = hVar.w1;
        AtomicBoolean atomicBoolean = oq7.o;
        nc1 nc1Var = null;
        if (oq7Var.e(null)) {
            return;
        }
        if (hVar.v1.l && hVar.I == 90003) {
            return;
        }
        g gVar = g.a;
        String strI = do3.i(xxa.a.A(), "#user_coins_experience_look_enable");
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var.b(0, strI).intValue() == 0) {
            Context context = this.a;
            if (context != null) {
                nc1Var = new nc1(context, coinsExperience);
                nc1Var.j = new r55(28, this, nc1Var);
            }
            this.l = nc1Var;
            if (nc1Var != null) {
                nc1Var.show();
            }
            rp4.a(this.d, "PlayerContainerDialog.showCoinsExperienceDialog", 6);
            g.j0(1);
        }
    }

    public final void l() {
        h hVar;
        String chapter_id;
        String book_id;
        if (xxa.a.p0() || (hVar = this.b) == null) {
            return;
        }
        if (hVar.b0()) {
            hVar.g1 = 1;
            return;
        }
        oq7 oq7Var = hVar.w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            hVar.g1 = 0;
            return;
        }
        if (hVar.g1 == 1) {
            return;
        }
        f();
        c cVar = lt8.a;
        EpisodeEntity episodeEntity = hVar.F;
        String str = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
        EpisodeEntity episodeEntity2 = hVar.F;
        String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        EpisodeEntity episodeEntity3 = hVar.F;
        cVar.C0("trial_end_show", "video_clarity_trial", str, episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0, str2, this.d.getReportVideoRealQuality(), hVar.R0);
        hVar.g1 = 1;
        this.n = 2;
        EpisodeEntity episodeEntity4 = hVar.F;
        if ((episodeEntity4 != null ? episodeEntity4.getLottery_prop() : null) != null) {
            return;
        }
        Context context = this.a;
        context.getClass();
        String strO = ji1.o(R.string.hd_switch_end);
        strO.getClass();
        this.k = kl4.w((AppCompatActivity) context, strO, 2, false, new ev7(this, 4), new gd7(8), null, 200);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009a A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:7:0x0010, B:10:0x0018, B:12:0x0022, B:14:0x0026, B:41:0x00ba, B:17:0x0031, B:19:0x0035, B:21:0x003b, B:23:0x0059, B:25:0x0060, B:30:0x0078, B:32:0x007c, B:33:0x007f, B:35:0x008a, B:36:0x0097, B:26:0x0067, B:29:0x006e, B:37:0x009a, B:39:0x00ad, B:40:0x00b0), top: B:47:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:7:0x0010, B:10:0x0018, B:12:0x0022, B:14:0x0026, B:41:0x00ba, B:17:0x0031, B:19:0x0035, B:21:0x003b, B:23:0x0059, B:25:0x0060, B:30:0x0078, B:32:0x007c, B:33:0x007f, B:35:0x008a, B:36:0x0097, B:26:0x0067, B:29:0x006e, B:37:0x009a, B:39:0x00ad, B:40:0x00b0), top: B:47:0x0010 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x009a, please report this as an issue */
    public final void m(boolean z) {
        Object objH;
        yt9 yt9Var;
        PlayletEntity playletEntity;
        KoreanRating korean_rating;
        dy7 dy7Var = this.c;
        if (dy7Var == null) {
            return;
        }
        KoLevelTagView koLevelTagView = dy7Var.C;
        h hVar = this.b;
        if (hVar != null) {
            try {
                px8 px8Var = Result.Companion;
                if (z) {
                    oq7 oq7Var = hVar.w1;
                    AtomicBoolean atomicBoolean = oq7.o;
                    if (oq7Var.e(null) || hVar.J0) {
                        rv.S("PlayView", "[LevelTag][Ko] showKoLevelTag hide,show=" + z);
                        yt9Var = this.s;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        this.u = false;
                        koLevelTagView.getClass();
                        koLevelTagView.setVisibility(8);
                    } else {
                        koLevelTagView.getClass();
                        if (koLevelTagView.getVisibility() != 0 && (playletEntity = hVar.E) != null && (korean_rating = playletEntity.getKorean_rating()) != null) {
                            rv.S("PlayView", "[LevelTag][Ko] showKoLevelTag start,gradeShowSecond=" + korean_rating.getGradeShowSecond());
                            koLevelTagView.getClass();
                            koLevelTagView.r(korean_rating, false);
                            PlayletEntity playletEntity2 = hVar.E;
                            int i2 = 3;
                            if (playletEntity2 == null || playletEntity2.getScreen_mode() != 1) {
                                koLevelTagView.setVisibility(4);
                                if (dy7Var != null) {
                                    dy7Var.s.post(new hv7(this, i2));
                                }
                            } else {
                                koLevelTagView.getClass();
                                koLevelTagView.setVisibility(0);
                            }
                            yt9 yt9Var2 = this.s;
                            if (yt9Var2 != null) {
                                yt9Var2.h(null);
                            }
                            View view = dy7Var.d;
                            view.getClass();
                            ds5 ds5VarD = xz8.D(view);
                            this.s = ds5VarD != null ? ki1.C(b.a(ds5VarD), null, null, new PlayerContainerDialog$showKoLevelTag$1$1$1$1(korean_rating, this, null), 3) : null;
                        }
                    }
                } else {
                    rv.S("PlayView", "[LevelTag][Ko] showKoLevelTag hide,show=" + z);
                    yt9Var = this.s;
                    if (yt9Var != null) {
                        yt9Var.h(null);
                    }
                    this.u = false;
                    koLevelTagView.getClass();
                    koLevelTagView.setVisibility(8);
                }
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result.m805boximpl(objH);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc A[Catch: Exception -> 0x0177, TryCatch #0 {Exception -> 0x0177, blocks: (B:8:0x000e, B:11:0x001b, B:13:0x0027, B:15:0x002b, B:17:0x0031, B:19:0x0039, B:21:0x0043, B:23:0x005f, B:25:0x0065, B:28:0x006f, B:30:0x0083, B:32:0x0089, B:34:0x008f, B:36:0x009a, B:38:0x00a0, B:40:0x00a9, B:43:0x00b9, B:45:0x00bd, B:46:0x00c1, B:51:0x00d0, B:64:0x0149, B:66:0x014d, B:67:0x0150, B:69:0x0159, B:70:0x0167, B:54:0x00fc, B:47:0x00c6, B:49:0x00ca, B:55:0x0107, B:57:0x010b, B:58:0x010f, B:63:0x011e, B:59:0x0114, B:61:0x0118, B:39:0x00a4, B:72:0x016a, B:74:0x016e, B:75:0x0171), top: B:80:0x000e }] */
    public final void n(boolean z) {
        dy7 dy7Var;
        String str;
        Integer numValueOf;
        int screen_mode;
        Integer numValueOf2;
        int screen_mode2;
        List<String> grade_tag;
        h hVar = this.b;
        if (hVar == null || (dy7Var = this.c) == null) {
            return;
        }
        try {
            View view = dy7Var.d;
            pw4 pw4Var = dy7Var.r;
            if (!hVar.I0 && z && k.k.r().getPlayer_grade_switch()) {
                PlayletEntity playletEntity = hVar.E;
                if (!ji1.s(playletEntity != null ? playletEntity.getGrade_tag() : null)) {
                    oq7 oq7Var = hVar.w1;
                    AtomicBoolean atomicBoolean = oq7.o;
                    if (!oq7Var.e(null)) {
                        int i2 = 0;
                        pw4Var.q.setVisibility(0);
                        AppCompatTextView appCompatTextView = pw4Var.r;
                        Locale locale = Locale.ENGLISH;
                        String string = view.getContext().getString(R.string.rated);
                        string.getClass();
                        PlayletEntity playletEntity2 = hVar.E;
                        if (playletEntity2 == null || (grade_tag = playletEntity2.getGrade_tag()) == null || (str = grade_tag.get(0)) == null) {
                            str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                        }
                        appCompatTextView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{str}, 1)));
                        PlayletEntity playletEntity3 = hVar.E;
                        if (TextUtils.isEmpty(playletEntity3 != null ? playletEntity3.getGrade_content() : null)) {
                            pw4Var.s.setVisibility(8);
                        } else {
                            pw4Var.s.setVisibility(0);
                            AppCompatTextView appCompatTextView2 = pw4Var.s;
                            PlayletEntity playletEntity4 = hVar.E;
                            appCompatTextView2.setText(playletEntity4 != null ? playletEntity4.getGrade_content() : null);
                        }
                        boolean zI = i();
                        int i3 = hVar.F1;
                        PlayerContainerView2 playerContainerView2 = this.d;
                        if (zI) {
                            EpisodeEntity episodeEntity = hVar.F;
                            if (episodeEntity != null) {
                                screen_mode2 = episodeEntity.getScreen_mode();
                            } else {
                                PlayletEntity playletEntity5 = hVar.E;
                                if (playletEntity5 != null) {
                                    screen_mode2 = playletEntity5.getScreen_mode();
                                } else {
                                    numValueOf2 = null;
                                }
                                rv.S("PlayView", "[LevelTag] showTag normalLevelTag prepare anchor, orientation=" + i3 + ", screenMode=" + numValueOf2 + ", currentPosition=" + Integer.valueOf(playerContainerView2.getMCurrentPosition()));
                                pw4Var.q.setVisibility(4);
                                if (dy7Var == null) {
                                    dy7Var.s.post(new hv7(this, i2));
                                }
                            }
                            numValueOf2 = Integer.valueOf(screen_mode2);
                            rv.S("PlayView", "[LevelTag] showTag normalLevelTag prepare anchor, orientation=" + i3 + ", screenMode=" + numValueOf2 + ", currentPosition=" + Integer.valueOf(playerContainerView2.getMCurrentPosition()));
                            pw4Var.q.setVisibility(4);
                            if (dy7Var == null) {
                                dy7Var.s.post(new hv7(this, i2));
                            }
                        } else {
                            EpisodeEntity episodeEntity2 = hVar.F;
                            if (episodeEntity2 != null) {
                                screen_mode = episodeEntity2.getScreen_mode();
                            } else {
                                PlayletEntity playletEntity6 = hVar.E;
                                if (playletEntity6 != null) {
                                    screen_mode = playletEntity6.getScreen_mode();
                                } else {
                                    numValueOf = null;
                                }
                                rv.S("PlayView", "[LevelTag] showTag normalLevelTag use default layout, orientation=" + i3 + ", screenMode=" + numValueOf + ", currentPosition=" + Integer.valueOf(playerContainerView2.getMCurrentPosition()));
                                g();
                                pw4Var.q.setVisibility(0);
                            }
                            numValueOf = Integer.valueOf(screen_mode);
                            rv.S("PlayView", "[LevelTag] showTag normalLevelTag use default layout, orientation=" + i3 + ", screenMode=" + numValueOf + ", currentPosition=" + Integer.valueOf(playerContainerView2.getMCurrentPosition()));
                            g();
                            pw4Var.q.setVisibility(0);
                        }
                        yt9 yt9Var = this.p;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        view.getClass();
                        ds5 ds5VarD = xz8.D(view);
                        this.p = ds5VarD != null ? ki1.C(b.a(ds5VarD), null, null, new PlayerContainerDialog$showTag$1$1(this, null), 3) : null;
                        return;
                    }
                }
            }
            yt9 yt9Var2 = this.p;
            if (yt9Var2 != null) {
                yt9Var2.h(null);
            }
            pw4Var.q.setVisibility(8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void o() {
        h hVar = this.b;
        if (hVar == null) {
            return;
        }
        f();
        rp4.a(this.d, "PlayerContainerDialog.showVipSubscribeVipDialog", 6);
        this.f2199h = true;
        Context context = this.a;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            com.newleaf.app.android.victor.dialog.vip.a.b(appCompatActivity, hVar, new ya(this, 24));
        }
    }

    public final boolean p() {
        View view;
        Rect rectH;
        dy7 dy7Var = this.c;
        if (dy7Var == null || (view = this.r) == null || view.getVisibility() == 8 || (rectH = h()) == null) {
            return false;
        }
        g4b.a(view, rectH, dy7Var.x.d.getBottom());
        return true;
    }

    public final boolean q() {
        Rect rectH;
        dy7 dy7Var = this.c;
        if (dy7Var == null) {
            return false;
        }
        KoLevelTagView koLevelTagView = dy7Var.C;
        if (koLevelTagView.getVisibility() == 8 || (rectH = h()) == null) {
            return false;
        }
        koLevelTagView.getClass();
        g4b.a(koLevelTagView, rectH, dy7Var.x.d.getBottom());
        return true;
    }

    public final boolean r() {
        PlayletEntity playletEntity;
        int screen_mode;
        EpisodeEntity episodeEntity;
        dy7 dy7Var = this.c;
        if (dy7Var != null) {
            pw4 pw4Var = dy7Var.r;
            if (!i() || pw4Var.q.getVisibility() == 8) {
                boolean zI = i();
                int visibility = pw4Var.q.getVisibility();
                h hVar = this.b;
                Integer numValueOf = null;
                Integer numValueOf2 = hVar != null ? Integer.valueOf(hVar.F1) : null;
                if (hVar == null || (episodeEntity = hVar.F) == null) {
                    if (hVar != null && (playletEntity = hVar.E) != null) {
                        screen_mode = playletEntity.getScreen_mode();
                    }
                    rv.S("PlayView", "[LevelTag] updateNormalLevelTagAnchor skipped, needAnchor=" + zI + ", tagVisibility=" + visibility + ", orientation=" + numValueOf2 + ", screenMode=" + numValueOf);
                    return false;
                }
                screen_mode = episodeEntity.getScreen_mode();
                numValueOf = Integer.valueOf(screen_mode);
                rv.S("PlayView", "[LevelTag] updateNormalLevelTagAnchor skipped, needAnchor=" + zI + ", tagVisibility=" + visibility + ", orientation=" + numValueOf2 + ", screenMode=" + numValueOf);
                return false;
            }
            Rect rectH = h();
            PlayerContainerView2 playerContainerView2 = this.d;
            if (rectH == null) {
                rv.S("PlayView", "[LevelTag] resolveLevelTagDisplayRectForNormal failed, use same strategy as ko but rect=null");
            } else {
                int i2 = rectH.left;
                int i3 = rectH.top;
                int i4 = rectH.right;
                int i5 = rectH.bottom;
                Integer numValueOf3 = Integer.valueOf(playerContainerView2.getMCurrentPosition());
                StringBuilder sbM = jl5.m(i2, i3, "[LevelTag] resolveLevelTagDisplayRectForNormal success, use ko strategy, adjustedRect=(", ",", ",");
                dv9.r(i4, i5, ",", "), currentPosition=", sbM);
                sbM.append(numValueOf3);
                rv.S("PlayView", sbM.toString());
            }
            if (rectH != null) {
                ConstraintLayout constraintLayout = pw4Var.q;
                constraintLayout.getClass();
                g4b.a(constraintLayout, rectH, dy7Var.x.d.getBottom());
                int i6 = rectH.left;
                int i7 = rectH.top;
                int i8 = rectH.right;
                int i9 = rectH.bottom;
                Integer numValueOf4 = Integer.valueOf(playerContainerView2.getMCurrentPosition());
                StringBuilder sbM2 = jl5.m(i6, i7, "[LevelTag] updateNormalLevelTagAnchor success, rect=(", ",", ",");
                dv9.r(i8, i9, ",", "), currentPosition=", sbM2);
                sbM2.append(numValueOf4);
                rv.S("PlayView", sbM2.toString());
                return true;
            }
        }
        return false;
    }
}
