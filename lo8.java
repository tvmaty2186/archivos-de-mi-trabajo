package defpackage;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$Event;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.aliyun.loader.MediaLoaderV2;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.subtitle.SubTitleBase;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.player.bean.PreLoadBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.player.realPlayer.a;
import com.newleaf.app.android.victor.player.realPlayer.b;
import com.newleaf.app.android.victor.player.realPlayer.c;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lo8 implements cq4 {
    public final Context a;
    public final RecyclerView b;
    public final qr5 c;
    public int d;
    public int e;
    public final wi f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final VttSubtitleView f3582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f3583i;
    public final ei1 j;
    public PlayerExitRecommendLayoutManager k;
    public final no8 l;
    public xe3 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public final ps7 r;
    public long s;
    public int t;
    public int u;
    public long v;

    public lo8(Context context, RecyclerViewAtViewPager2 recyclerViewAtViewPager2, qr5 qr5Var) {
        ObservableArrayList observableArrayList;
        recyclerViewAtViewPager2.getClass();
        qr5Var.getClass();
        this.a = context;
        this.b = recyclerViewAtViewPager2;
        this.c = qr5Var;
        nr5 nr5Var = Lifecycle$Event.Companion;
        wi wiVar = new wi(context);
        wiVar.o = context;
        this.f = wiVar;
        b bVar = new b();
        int i2 = 1;
        List listI = cd1.i(-1, 1);
        listI.getClass();
        if (!listI.isEmpty()) {
            bVar.f = listI;
        }
        this.f3583i = bVar;
        Controller controller = Controller.RECOMMEND;
        this.j = new ei1(controller);
        this.r = new ps7();
        this.u = goa.e(247.0f);
        this.v = Long.MAX_VALUE;
        wiVar.q = this;
        wiVar.n = controller;
        c cVar = new c(context, controller);
        this.g = cVar;
        this.f3582h = new VttSubtitleView(context, cVar);
        v layoutManager = recyclerViewAtViewPager2.getLayoutManager();
        this.k = layoutManager instanceof PlayerExitRecommendLayoutManager ? (PlayerExitRecommendLayoutManager) layoutManager : null;
        q adapter = recyclerViewAtViewPager2.getAdapter();
        no8 no8Var = adapter instanceof no8 ? (no8) adapter : null;
        this.l = no8Var;
        PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = this.k;
        if (playerExitRecommendLayoutManager != null) {
            playerExitRecommendLayoutManager.B = new io8(this, i2);
        }
        if (no8Var != null && (observableArrayList = no8Var.k) != null) {
            observableArrayList.addOnListChangedCallback(new sw3(this, 2));
        }
        qr5Var.a(new wc(this, 8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(lo8 lo8Var, ObservableArrayList observableArrayList, int i2, int i3) {
        int i4 = i3 + i2;
        while (i2 < i4) {
            RecommendBook recommendBook = (RecommendBook) observableArrayList.get(i2);
            PlayInfo playInfoG = g(recommendBook.getPreLoad(), recommendBook.getBook_id());
            if (playInfoG != null) {
                recommendBook.getBook_id();
                lo8Var.f3583i.a(i2, playInfoG);
            }
            i2++;
        }
    }

    public static final void c(lo8 lo8Var, int i2, int i3) {
        wi wiVar = lo8Var.f;
        VttSubtitleView vttSubtitleView = lo8Var.f3582h;
        if (vttSubtitleView == null) {
            return;
        }
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i2;
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = i3;
        if (ref$IntRef.element == 0 || i3 == 0) {
            ref$IntRef.element = wiVar != null ? wiVar.l() : 0;
            ref$IntRef2.element = wiVar != null ? wiVar.k() : 0;
        }
        if (wiVar != null) {
            TextureView textureViewA = wiVar.a();
            if (!textureViewA.isLaidOut() || textureViewA.isLayoutRequested()) {
                textureViewA.addOnLayoutChangeListener(new ie0(lo8Var, ref$IntRef, ref$IntRef2, 2));
                return;
            }
            SubTitleBase.VideoDimensions videoDimensionsWhenRenderChanged = SubTitleBase.getVideoDimensionsWhenRenderChanged(ref$IntRef.element, ref$IntRef2.element, wiVar.a().getMeasuredWidth(), wiVar.a().getMeasuredHeight(), wiVar.f3751i == ReelScaleMode.SCALE_ASPECT_FILL ? IPlayer.ScaleMode.SCALE_ASPECT_FILL : IPlayer.ScaleMode.SCALE_ASPECT_FIT);
            videoDimensionsWhenRenderChanged.getClass();
            vttSubtitleView.setVideoRenderSize(videoDimensionsWhenRenderChanged.videoDisplayWidth, videoDimensionsWhenRenderChanged.videoDisplayHeight);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(lo8 lo8Var, ObservableArrayList observableArrayList) {
        b bVar = lo8Var.f3583i;
        bVar.f();
        PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = lo8Var.k;
        int i2 = 0;
        if (playerExitRecommendLayoutManager != null) {
            playerExitRecommendLayoutManager.E = false;
        }
        int size = observableArrayList.size();
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            RecommendBook recommendBook = (RecommendBook) t;
            recommendBook.getBook_id();
            PlayInfo playInfoG = g(recommendBook.getPreLoad(), recommendBook.getBook_id());
            String playURL = playInfoG != null ? playInfoG.getPlayURL() : null;
            if (playURL != null && playURL.length() != 0 && playInfoG != null) {
                bVar.a(i2, playInfoG);
            }
            i2 = i4;
        }
    }

    public static final void e(lo8 lo8Var) {
        gc5 gc5Var;
        RecyclerView recyclerView = lo8Var.b;
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            c0 childViewHolder = recyclerView.getChildViewHolder(childAt);
            mo8 mo8Var = childViewHolder instanceof mo8 ? (mo8) childViewHolder : null;
            if (mo8Var != null && (gc5Var = mo8Var.c) != null) {
                View view = gc5Var.t;
                RoundImageView roundImageView = gc5Var.s;
                roundImageView.getClass();
                roundImageView.setVisibility(0);
                BookMarkView bookMarkView = gc5Var.q;
                bookMarkView.getClass();
                bookMarkView.setVisibility(0);
                view.getClass();
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = lo8Var.k;
                view.setVisibility(!Intrinsics.b(playerExitRecommendLayoutManager != null ? playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager) : null, childAt) ? 0 : 8);
                view.setAlpha(1.0f);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    public static PlayInfo g(PreLoadBean preLoadBean, String str) {
        ArrayList arrayList;
        PlayInfo playInfo;
        Object obj;
        Integer multiBit;
        List<PlayInfo> decodeInfo = preLoadBean.getDecodeInfo();
        if (decodeInfo != null) {
            arrayList = new ArrayList();
            for (Object obj2 : decodeInfo) {
                String playURL = ((PlayInfo) obj2).getPlayURL();
                if (playURL != null && !StringsKt.V(playURL)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            wd0 wd0Var = new wd0(str, 22, preLoadBean, decodeInfo);
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                wd0Var.invoke(linkedHashMap);
                tt8.a.m("m_performance_event", "exit_recommend_play_info_empty", linkedHashMap);
            } catch (Exception unused) {
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i2);
                i2++;
                multiBit = ((PlayInfo) obj).getMultiBit();
            } while ((multiBit != null ? multiBit.intValue() : 0) < 1);
            playInfo = (PlayInfo) obj;
            if (playInfo == null) {
                if (arrayList != null) {
                    playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList);
                } else {
                    playInfo = null;
                }
            }
        } else if (arrayList != null) {
            playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList);
        } else {
            playInfo = null;
        }
        if (playInfo != null) {
            f6c.P(playInfo, null);
        }
        return playInfo;
    }

    public static void m(lo8 lo8Var, int i2) {
        String video_id;
        String playURL;
        Integer multiBit;
        PlayMapInfo currentMapInfo;
        PlayMapInfo currentMapInfo2;
        PlayMapInfo currentMapInfo3;
        PlayMapInfo currentMapInfo4;
        PreLoadBean preLoad;
        List<String> vtt_lang;
        PreLoadBean preLoad2;
        MovePlayer movePlayer = MovePlayer.MOVE_TO;
        VttSubtitleView vttSubtitleView = lo8Var.f3582h;
        wi wiVar = lo8Var.f;
        int iIntValue = 0;
        if (wiVar == null || wiVar.p != 10) {
            lo8Var.n(false, false);
        }
        if (vttSubtitleView != null) {
            vttSubtitleView.setVideoRenderSize(0, 0);
            vttSubtitleView.clearAll();
            vttSubtitleView.destroy();
            if (vttSubtitleView.getParent() != null) {
                ViewParent parent = vttSubtitleView.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeView(vttSubtitleView);
            }
        }
        RecommendBook recommendBookF = lo8Var.f(i2);
        if (wiVar != null) {
            wiVar.e(lo8Var.e, js1.i(recommendBookF != null ? recommendBookF.getBook_id() : null, "_", (recommendBookF == null || (preLoad2 = recommendBookF.getPreLoad()) == null) ? null : preLoad2.getChapter_id()));
        }
        if (wiVar != null) {
            wiVar.g(lo8Var.j);
        }
        if (wiVar != null) {
            wiVar.v = new iy4(lo8Var);
        }
        if (wiVar != null) {
            wiVar.t = new gb6(lo8Var);
        }
        if (wiVar != null) {
            wiVar.u = new fo4(lo8Var);
        }
        if (wiVar != null) {
            wiVar.s = new si5(lo8Var, 15);
        }
        if (recommendBookF == null || recommendBookF.getScreen_mode() != 1) {
            if (wiVar != null) {
                wiVar.v(ReelScaleMode.SCALE_ASPECT_FIT);
            }
        } else if (wiVar != null) {
            wiVar.v(ReelScaleMode.SCALE_ASPECT_FILL);
        }
        RecommendBook recommendBookF2 = lo8Var.f(i2);
        String str = (recommendBookF2 == null || (preLoad = recommendBookF2.getPreLoad()) == null || (vtt_lang = preLoad.getVtt_lang()) == null) ? null : (String) CollectionsKt.R(0, vtt_lang);
        TextureView textureViewM = wiVar != null ? wiVar.m() : null;
        gc5 gc5VarI = lo8Var.i();
        if (gc5VarI != null) {
            RelativeLayout relativeLayout = gc5VarI.u;
            if (textureViewM != null) {
                textureViewM.setOutlineProvider(new n09(z69.a(8.0f)));
            }
            if (textureViewM != null) {
                textureViewM.setClipToOutline(true);
            }
            int iE = goa.e(247.0f);
            int iE2 = goa.e(330.0f);
            if (z69.c) {
                iE = (z69.i() * 3) / 7;
                if (iE > goa.e(300.0f)) {
                    iE = goa.e(300.0f);
                }
                iE2 = (int) (((double) iE) * 1.33d);
            }
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iE, iE2);
            layoutParams.t = 0;
            layoutParams.v = 0;
            layoutParams.f198i = 0;
            layoutParams.l = 0;
            gc5VarI.r.addView(textureViewM, 1, layoutParams);
            if (vttSubtitleView != null) {
                relativeLayout.setVisibility(0);
                new RelativeLayout.LayoutParams(-2, -2).addRule(13);
                relativeLayout.addView(vttSubtitleView, layoutParams);
                c cVar = lo8Var.g;
                if (cVar != null) {
                    RecommendBook recommendBookF3 = lo8Var.f(lo8Var.d);
                    cVar.d = recommendBookF3 != null ? recommendBookF3.getScreen_mode() : 1;
                }
            }
        }
        PlayInfo playInfoG = lo8Var.f3583i.g(i2);
        String playURL2 = playInfoG != null ? playInfoG.getPlayURL() : null;
        if (playURL2 == null || StringsKt.V(playURL2)) {
            rv.C("PlayCommon", "[Recommend] Recommend startPlay error, playInfo is null or PlayURL is empty, position=" + i2);
            lr7 lr7Var = new lr7(recommendBookF, lo8Var, i2, playInfoG, 2);
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                lr7Var.invoke(linkedHashMap);
                tt8.a.m("m_performance_event", "exit_recommend_start_play_url_empty", linkedHashMap);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (wiVar != null) {
            int dpi = 270;
            int dpi2 = (playInfoG == null || (currentMapInfo4 = playInfoG.getCurrentMapInfo()) == null) ? 270 : currentMapInfo4.getDpi();
            if (playInfoG != null && (currentMapInfo3 = playInfoG.getCurrentMapInfo()) != null) {
                dpi = currentMapInfo3.getDpi();
            }
            int width = (playInfoG == null || (currentMapInfo2 = playInfoG.getCurrentMapInfo()) == null) ? 0 : currentMapInfo2.getWidth();
            int height = (playInfoG == null || (currentMapInfo = playInfoG.getCurrentMapInfo()) == null) ? 0 : currentMapInfo.getHeight();
            if (playInfoG != null && (multiBit = playInfoG.getMultiBit()) != null) {
                iIntValue = multiBit.intValue();
            }
            wiVar.d(0, dpi2, dpi, width, height, iIntValue, str, false);
        }
        if (playInfoG != null && (playURL = playInfoG.getPlayURL()) != null) {
            String str2 = playURL.length() > 0 ? playURL : null;
            if (str2 != null && wiVar != null) {
                wiVar.u(str2);
            }
        }
        if (wiVar != null) {
            wiVar.p();
        }
        lo8Var.q = System.currentTimeMillis();
        lo8Var.d = i2;
        lo8Var.n = 0L;
        if (wiVar != null) {
            wiVar.y(0L, movePlayer);
        }
        RecommendBook recommendBookF4 = lo8Var.f(lo8Var.d);
        if (recommendBookF4 == null || (video_id = recommendBookF4.getPreLoad().getVideo_id()) == null || video_id.length() == 0) {
            return;
        }
        lo8Var.j(recommendBookF4, "begin");
    }

    @Override // defpackage.cq4
    public final void B(TextureView textureView, int i2, String str, oq8 oq8Var) {
        long duration;
        str.getClass();
        oq8Var.getClass();
        this.f3583i.j(this.d);
        wi wiVar = this.f;
        if (wiVar != null) {
            AliPlayer aliPlayer = wiVar.G;
            duration = aliPlayer != null ? aliPlayer.getDuration() : 0L;
        } else {
            duration = 10000;
        }
        this.v = duration / 5;
    }

    @Override // defpackage.cq4
    public final void C(int i2, String str) {
        str.getClass();
        this.s += System.currentTimeMillis() - this.p;
    }

    @Override // defpackage.cq4
    public final void F(int i2, long j, String str) {
        str.getClass();
        this.p = System.currentTimeMillis();
    }

    @Override // defpackage.cq4
    public final void H(int i2, String str, String str2, oq8 oq8Var) {
        str.getClass();
        str2.getClass();
        oq8Var.getClass();
        rv.C("PlayCommon", "[Recommend] onError : " + i2 + " - " + str);
        try {
            RecommendBook recommendBookF = f(this.d);
            if (recommendBookF != null) {
                String t_book_id = recommendBookF.getT_book_id();
                Lazy lazy = qy9.a;
                if (t_book_id == null) {
                    t_book_id = "";
                }
                String chapter_id = recommendBookF.getPreLoad().getChapter_id();
                if (chapter_id == null) {
                    chapter_id = "";
                }
                int serial_number = recommendBookF.getPreLoad().getSerial_number();
                long j = this.q;
                if (j <= 0) {
                    j = 1000000001;
                }
                String str3 = t_book_id;
                p57.r(str3, chapter_id, serial_number, j, 5, String.valueOf(i2), str, Long.valueOf(recommendBookF.getPreLoad().getDuration()), this.r, oq8Var, recommendBookF.getScreen_mode());
                com.newleaf.app.android.victor.report.kissreport.c.r(lt8.a, String.valueOf(i2), str, "", recommendBookF.getBook_id(), recommendBookF.getPreLoad().getChapter_id(), 96);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.cq4
    public final void K(String str) {
        str.getClass();
        wi wiVar = this.f;
        if (wiVar != null) {
            nq8.f(wiVar, this.d, MovePlayer.MOVE_TO, 2);
        }
    }

    @Override // defpackage.cq4
    public final void L(String str) {
        str.getClass();
        gc5 gc5VarI = i();
        if (gc5VarI == null) {
            return;
        }
        BookMarkView bookMarkView = gc5VarI.q;
        bookMarkView.getClass();
        bookMarkView.setVisibility(8);
        RoundImageView roundImageView = gc5VarI.s;
        roundImageView.getClass();
        roundImageView.setVisibility(8);
    }

    @Override // defpackage.cq4
    public final void N(InfoBean infoBean, String str) {
        StartPlay start_play;
        String play_info;
        str.getClass();
        if (infoBean.getCode() == InfoCode.CurrentPosition) {
            long extraValue = infoBean.getExtraValue();
            this.n = extraValue;
            if (extraValue >= this.v) {
                this.v = Long.MAX_VALUE;
                RecommendBook recommendBookF = f(this.d);
                if (recommendBookF == null || (start_play = recommendBookF.getStart_play()) == null || (play_info = start_play.getPlay_info()) == null || Intrinsics.b(recommendBookF.getPreLoad().getPlay_info(), play_info)) {
                    return;
                }
                MediaLoaderV2 mediaLoaderV2 = a.a;
                a.c(recommendBookF.getBook_id(), play_info);
            }
        }
    }

    public final RecommendBook f(int i2) {
        ObservableArrayList observableArrayList;
        no8 no8Var = this.l;
        if (no8Var == null || (observableArrayList = no8Var.k) == null) {
            return null;
        }
        return (RecommendBook) CollectionsKt.R(i2, observableArrayList);
    }

    public final gc5 h(int i2) {
        c0 c0VarFindViewHolderForLayoutPosition = this.b.findViewHolderForLayoutPosition(i2);
        mo8 mo8Var = c0VarFindViewHolderForLayoutPosition instanceof mo8 ? (mo8) c0VarFindViewHolderForLayoutPosition : null;
        if (mo8Var != null) {
            return mo8Var.c;
        }
        return null;
    }

    public final gc5 i() {
        View viewFindSnapView;
        PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = this.k;
        if (playerExitRecommendLayoutManager != null && (viewFindSnapView = playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager)) != null) {
            c0 childViewHolder = this.b.getChildViewHolder(viewFindSnapView);
            mo8 mo8Var = childViewHolder instanceof mo8 ? (mo8) childViewHolder : null;
            if (mo8Var != null) {
                return mo8Var.c;
            }
        }
        return null;
    }

    public final void j(RecommendBook recommendBook, String str) {
        this.o = System.currentTimeMillis();
        this.s = 0L;
        this.r.w = true;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String book_id = recommendBook.getBook_id();
        Lazy lazy = qy9.a;
        String str2 = book_id == null ? "" : book_id;
        String chapter_id = recommendBook.getPreLoad().getChapter_id();
        String str3 = chapter_id == null ? "" : chapter_id;
        int serial_number = recommendBook.getPreLoad().getSerial_number();
        long duration = recommendBook.getPreLoad().getDuration();
        String video_id = recommendBook.getPreLoad().getVideo_id();
        com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_start", "chap_play_scene", "player", "player", str2, str3, serial_number, 0L, 1, duration, video_id == null ? "" : video_id, str, 0, 40001, 0, recommendBook.getT_book_id(), 0, 0, null, 0, null, null, null, null, false, null, 0L, null, null, null, recommendBook.getRecallLevel(), recommendBook.getRankLevel(), null, 0, null, null, null, recommendBook.isManual(), String.valueOf(this.q), recommendBook.getReport(), null, null, 0, Long.valueOf(this.n / 1000), 0, 0, 0, null, 0, null, 2145845248, 519742);
    }

    public final void k(RecommendBook recommendBook, String str) {
        long jCurrentTimeMillis = ((System.currentTimeMillis() - this.o) - this.s) / 1000;
        long j = jCurrentTimeMillis < 1 ? 1L : jCurrentTimeMillis;
        ps7 ps7Var = this.r;
        if (ps7Var.w) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String book_id = recommendBook.getBook_id();
            Lazy lazy = qy9.a;
            String str2 = book_id == null ? "" : book_id;
            String chapter_id = recommendBook.getPreLoad().getChapter_id();
            String str3 = chapter_id == null ? "" : chapter_id;
            int serial_number = recommendBook.getPreLoad().getSerial_number();
            long duration = recommendBook.getPreLoad().getDuration();
            String video_id = recommendBook.getPreLoad().getVideo_id();
            com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_end", "chap_play_scene", "player", "player", str2, str3, serial_number, j, 1, duration, video_id == null ? "" : video_id, str, 0, 40001, 0, recommendBook.getT_book_id(), 0, 0, null, 0, null, null, null, null, false, null, 0L, null, null, null, recommendBook.getRecallLevel(), recommendBook.getRankLevel(), null, 0, null, null, null, recommendBook.isManual(), String.valueOf(this.q), recommendBook.getReport(), null, null, 0, Long.valueOf(this.n / 1000), 0, 0, 0, null, 0, null, 2145845248, 519742);
            ps7Var.w = false;
        }
    }

    public final void n(boolean z, boolean z2) {
        int i2;
        rv.S("PlayCommon", "[Recommend] RecommendPlayer begin stopPlay");
        wi wiVar = this.f;
        if (wiVar != null && (i2 = wiVar.p) == 10) {
            rv.S("PlayCommon", "[Recommend] RecommendPlayer already stopPlay " + Integer.valueOf(i2) + " con=" + wiVar.n);
            return;
        }
        if (wiVar != null) {
            wiVar.B(this.j, z2);
        }
        if (wiVar != null) {
            wiVar.h();
        }
        RecommendBook recommendBookF = f(this.d);
        if (recommendBookF != null) {
            k(recommendBookF, z ? CampaignEx.JSON_NATIVE_VIDEO_COMPLETE : "other");
        }
    }

    @Override // defpackage.cq4
    public final void s(int i2, String str) {
        str.getClass();
    }

    @Override // defpackage.cq4
    public final void u(String str) {
        str.getClass();
        xe3 xe3Var = this.m;
        if (xe3Var != null) {
            xe3Var.invoke();
        }
    }

    @Override // defpackage.cq4
    public final void x(String str, String str2) {
        str.getClass();
        str2.getClass();
        gc5 gc5VarI = i();
        if (gc5VarI != null) {
            int length = str.length();
            RelativeLayout relativeLayout = gc5VarI.u;
            if (length > 0) {
                relativeLayout.setVisibility(0);
            } else {
                relativeLayout.setVisibility(4);
            }
        }
    }
}
