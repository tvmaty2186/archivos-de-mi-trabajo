package defpackage;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.aliyun.loader.MediaLoaderV2;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.player.bean.PreLoadBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.player.realPlayer.a;
import com.newleaf.app.android.victor.player.realPlayer.b;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jo8 implements cq4 {
    public final Context a;
    public final RecyclerView b;
    public final qr5 c;
    public final boolean d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3414i;
    public long j;
    public long k;
    public long l;
    public boolean m;
    public final wi n;
    public final b o;
    public final ei1 p;
    public final PlayerExitRecommendLayoutManager q;
    public final np0 r;
    public final fj7 s;
    public ve3 t;

    /* JADX WARN: Multi-variable type inference failed */
    public jo8(Context context, RecyclerView recyclerView, qr5 qr5Var, boolean z) {
        wi wiVar;
        np0 np0Var;
        ObservableArrayList observableArrayList;
        PlayInfo playInfoE;
        recyclerView.getClass();
        qr5Var.getClass();
        this.a = context;
        this.b = recyclerView;
        this.c = qr5Var;
        this.d = z;
        this.f3413h = goa.e(247.0f);
        this.f3414i = Long.MAX_VALUE;
        if (z) {
            wiVar = new wi(context);
            wiVar.o = context;
            wiVar.q = this;
            wiVar.c(Controller.RECOMMEND);
            wiVar.e(-1, "RecommendBook");
        } else {
            wiVar = null;
        }
        this.n = wiVar;
        b bVar = new b();
        List listI = cd1.i(-1, 1);
        listI.getClass();
        if (!listI.isEmpty()) {
            bVar.f = listI;
        }
        this.o = bVar;
        this.p = new ei1(Controller.RECOMMEND);
        fj7 fj7Var = new fj7(this, 4);
        this.s = fj7Var;
        v layoutManager = recyclerView.getLayoutManager();
        this.q = layoutManager instanceof PlayerExitRecommendLayoutManager ? (PlayerExitRecommendLayoutManager) layoutManager : null;
        q adapter = recyclerView.getAdapter();
        this.r = adapter instanceof np0 ? (np0) adapter : null;
        recyclerView.addOnChildAttachStateChangeListener(fj7Var);
        PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = this.q;
        int i2 = 0;
        if (playerExitRecommendLayoutManager != null) {
            playerExitRecommendLayoutManager.B = new io8(this, i2);
        }
        bVar.f();
        PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager2 = this.q;
        if (playerExitRecommendLayoutManager2 != null) {
            playerExitRecommendLayoutManager2.E = false;
        }
        if (z && (np0Var = this.r) != null && (observableArrayList = np0Var.f3743i) != null) {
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
                if (jx6.g(recommendBook) && (playInfoE = e(recommendBook.getPreLoad())) != null) {
                    bVar.a(i2, playInfoE);
                }
                i2 = i4;
            }
        }
        this.c.a(new wc(this, 7));
    }

    public static final void b(jo8 jo8Var) {
        RecyclerView recyclerView = jo8Var.b;
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            c0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i2));
            mp0 mp0Var = childViewHolder instanceof mp0 ? (mp0) childViewHolder : null;
            if (mp0Var != null) {
                mp0Var.c.setVisibility(0);
                mp0Var.d.setVisibility(0);
                View view = mp0Var.itemView;
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = jo8Var.q;
                view.setAlpha(Intrinsics.b(playerExitRecommendLayoutManager != null ? playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager) : null, mp0Var.itemView) ? 1.0f : 0.3f);
            }
        }
    }

    public static RecommendBook d(jo8 jo8Var) {
        ObservableArrayList observableArrayList;
        int i2 = jo8Var.e;
        np0 np0Var = jo8Var.r;
        if (np0Var == null || (observableArrayList = np0Var.f3743i) == null) {
            return null;
        }
        return (RecommendBook) CollectionsKt.R(i2, observableArrayList);
    }

    public static PlayInfo e(PreLoadBean preLoadBean) {
        Object next;
        PlayInfo playInfo = null;
        Object obj = null;
        playInfo = null;
        playInfo = null;
        Object obj2 = null;
        playInfo = null;
        playInfo = null;
        if (preLoadBean != null) {
            List<PlayInfo> decodeInfo = preLoadBean.getDecodeInfo();
            if (r32.z().booleanValue()) {
                if (decodeInfo != null && (!decodeInfo.isEmpty())) {
                    List<PlayInfo> list = decodeInfo;
                    Iterator<T> it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.b(((PlayInfo) next).getEncode(), "H264"));
                    PlayInfo playInfo2 = (PlayInfo) next;
                    if (playInfo2 != null) {
                        return playInfo2;
                    }
                    for (Object obj3 : list) {
                        if (((PlayInfo) obj3).getDpi() == 540) {
                            obj = obj3;
                            break;
                        }
                    }
                    PlayInfo playInfo3 = (PlayInfo) obj;
                    return playInfo3 == null ? (PlayInfo) CollectionsKt.firstOrNull(decodeInfo) : playInfo3;
                }
            } else if (decodeInfo != null && (!decodeInfo.isEmpty())) {
                for (Object obj4 : decodeInfo) {
                    if (((PlayInfo) obj4).getDpi() == 540) {
                        obj2 = obj4;
                        break;
                    }
                }
                playInfo = (PlayInfo) obj2;
                if (playInfo == null) {
                    return (PlayInfo) CollectionsKt.firstOrNull(decodeInfo);
                }
            }
        }
        return playInfo;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    public static void h(jo8 jo8Var, int i2) {
        String playURL;
        Integer multiBit;
        mp0 mp0Var;
        Pair pair;
        View viewFindSnapView;
        ObservableArrayList observableArrayList;
        MovePlayer movePlayer = MovePlayer.MOVE_TO;
        wi wiVar = jo8Var.n;
        movePlayer.getClass();
        if (jo8Var.d) {
            np0 np0Var = jo8Var.r;
            RecommendBook recommendBook = (np0Var == null || (observableArrayList = np0Var.f3743i) == null) ? null : (RecommendBook) CollectionsKt.R(i2, observableArrayList);
            if (!jx6.g(recommendBook)) {
                i(jo8Var);
                return;
            }
            PlayInfo playInfoG = jo8Var.o.g(i2);
            if (playInfoG == null) {
                playInfoG = e(recommendBook != null ? recommendBook.getPreLoad() : null);
            }
            PlayInfo playInfo = playInfoG;
            String playURL2 = playInfo != null ? playInfo.getPlayURL() : null;
            if (playURL2 == null || playURL2.length() == 0) {
                i(jo8Var);
                return;
            }
            i(jo8Var);
            if (wiVar != null) {
                wiVar.g(jo8Var.p);
            }
            if (recommendBook == null || recommendBook.getScreen_mode() != 1) {
                if (wiVar != null) {
                    wiVar.v(ReelScaleMode.SCALE_ASPECT_FIT);
                }
            } else if (wiVar != null) {
                wiVar.v(ReelScaleMode.SCALE_ASPECT_FILL);
            }
            int iIntValue = 0;
            if (wiVar != null) {
                TextureView textureViewM = wiVar.m();
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = jo8Var.q;
                if (playerExitRecommendLayoutManager == null || (viewFindSnapView = playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager)) == null) {
                    mp0Var = null;
                } else {
                    c0 childViewHolder = jo8Var.b.getChildViewHolder(viewFindSnapView);
                    if (childViewHolder instanceof mp0) {
                        mp0Var = (mp0) childViewHolder;
                    } else {
                        mp0Var = null;
                    }
                }
                if (mp0Var != null) {
                    textureViewM.setOutlineProvider(new n09(z69.a(8.0f)));
                    textureViewM.setClipToOutline(true);
                    if (textureViewM.getParent() instanceof ViewGroup) {
                        ViewParent parent = textureViewM.getParent();
                        parent.getClass();
                        ((ViewGroup) parent).removeView(textureViewM);
                    }
                    if (z69.c || u8b.o(jo8Var.a)) {
                        int iMin = Math.min((z69.i() * 3) / 7, goa.e(300.0f));
                        pair = new Pair(Integer.valueOf(iMin), Integer.valueOf((int) (((double) iMin) * 1.33d)));
                    } else {
                        pair = new Pair(Integer.valueOf(goa.e(247.0f)), Integer.valueOf(goa.e(330.0f)));
                    }
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                    layoutParams.t = 0;
                    layoutParams.v = 0;
                    layoutParams.f198i = 0;
                    layoutParams.l = 0;
                    mp0Var.e.addView(textureViewM, 1, layoutParams);
                }
            }
            if (wiVar != null) {
                wiVar.x(null);
            }
            int dpi = playInfo != null ? playInfo.getDpi() : 540;
            if (wiVar != null) {
                if (playInfo != null && (multiBit = playInfo.getMultiBit()) != null) {
                    iIntValue = multiBit.intValue();
                }
                wiVar.d(dpi, 0, 0, 0, 0, iIntValue, null, false);
            }
            if (playInfo != null && (playURL = playInfo.getPlayURL()) != null) {
                String str = playURL.length() > 0 ? playURL : null;
                if (str != null && wiVar != null) {
                    wiVar.u(str);
                }
            }
            if (wiVar != null) {
                wiVar.p();
            }
            jo8Var.e = i2;
            jo8Var.k = 0L;
            jo8Var.l = System.currentTimeMillis();
            if (wiVar != null) {
                wiVar.y(0L, movePlayer);
            }
            RecommendBook recommendBookD = d(jo8Var);
            if (recommendBookD == null || recommendBookD.getPreLoad().getVideo_id().length() <= 0) {
                return;
            }
            jo8Var.f(recommendBookD, "begin");
        }
    }

    public static void i(jo8 jo8Var) {
        if (jo8Var.d) {
            wi wiVar = jo8Var.n;
            if (wiVar == null || wiVar.p != 10) {
                if (wiVar != null) {
                    wiVar.B(jo8Var.p, false);
                }
                RecommendBook recommendBookD = d(jo8Var);
                if (recommendBookD != null) {
                    jo8Var.g(recommendBookD, "other");
                }
            }
        }
    }

    @Override // defpackage.cq4
    public final void B(TextureView textureView, int i2, String str, oq8 oq8Var) {
        long duration;
        str.getClass();
        oq8Var.getClass();
        if (this.d) {
            this.o.j(this.e);
            wi wiVar = this.n;
            if (wiVar != null) {
                AliPlayer aliPlayer = wiVar.G;
                duration = aliPlayer != null ? aliPlayer.getDuration() : 0L;
            } else {
                duration = 10000;
            }
            this.f3414i = duration / 5;
        }
    }

    @Override // defpackage.cq4
    public final void H(int i2, String str, String str2, oq8 oq8Var) {
        str.getClass();
        str2.getClass();
        oq8Var.getClass();
        if (this.d) {
            rv.C("RecommendPlayerManagerBook", "onError : " + i2 + " - " + str);
        }
    }

    @Override // defpackage.cq4
    public final void K(String str) {
        wi wiVar;
        str.getClass();
        if (this.d && (wiVar = this.n) != null) {
            nq8.f(wiVar, this.e, MovePlayer.MOVE_TO, 2);
        }
    }

    @Override // defpackage.cq4
    public final void L(String str) {
        View viewFindSnapView;
        str.getClass();
        if (this.d) {
            mp0 mp0Var = null;
            PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = this.q;
            if (playerExitRecommendLayoutManager != null && (viewFindSnapView = playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager)) != null) {
                c0 childViewHolder = this.b.getChildViewHolder(viewFindSnapView);
                if (childViewHolder instanceof mp0) {
                    mp0Var = (mp0) childViewHolder;
                }
            }
            if (mp0Var == null) {
                return;
            }
            mp0Var.c.setVisibility(8);
            mp0Var.d.setVisibility(8);
        }
    }

    @Override // defpackage.cq4
    public final void N(InfoBean infoBean, String str) {
        StartPlay start_play;
        String play_info;
        str.getClass();
        if (this.d && infoBean.getCode() == InfoCode.CurrentPosition) {
            this.k = infoBean.getExtraValue();
            if (infoBean.getExtraValue() >= this.f3414i) {
                this.f3414i = Long.MAX_VALUE;
                RecommendBook recommendBookD = d(this);
                if (recommendBookD == null || (start_play = recommendBookD.getStart_play()) == null || (play_info = start_play.getPlay_info()) == null) {
                    return;
                }
                MediaLoaderV2 mediaLoaderV2 = a.a;
                a.c(recommendBookD.getBook_id(), play_info);
            }
        }
    }

    public final void c() {
        this.t = null;
        this.b.removeOnChildAttachStateChangeListener(this.s);
        boolean z = this.d;
        ei1 ei1Var = this.p;
        if (z) {
            i(this);
            wi wiVar = this.n;
            if (wiVar != null) {
                wiVar.B(ei1Var, false);
            }
            if (wiVar != null) {
                wiVar.h();
            }
        }
        this.o.f();
        ei1Var.a();
    }

    public final void f(RecommendBook recommendBook, String str) {
        this.j = System.currentTimeMillis();
        this.m = true;
        c.B0(lt8.a, "play_start", "chap_play_scene", "novel_reader", "novel_reader", recommendBook.getBook_id(), recommendBook.getPreLoad().getChapter_id(), recommendBook.getPreLoad().getSerial_number(), 0L, 1, recommendBook.getPreLoad().getDuration(), recommendBook.getPreLoad().getVideo_id(), str, 0, 40001, 0, recommendBook.getT_book_id(), 0, 0, null, 0, null, null, null, null, false, null, 0L, null, null, null, recommendBook.getRecallLevel(), recommendBook.getRankLevel(), null, 0, null, null, null, recommendBook.isManual(), String.valueOf(this.l), recommendBook.getReport(), null, null, 0, Long.valueOf(this.k / 1000), 0, 0, 0, null, 0, null, 2145845248, 519742);
    }

    public final void g(RecommendBook recommendBook, String str) {
        if (this.m) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.j) / 1000;
            c.B0(lt8.a, "play_end", "chap_play_scene", "novel_reader", "novel_reader", recommendBook.getBook_id(), recommendBook.getPreLoad().getChapter_id(), recommendBook.getPreLoad().getSerial_number(), jCurrentTimeMillis < 1 ? 1L : jCurrentTimeMillis, 1, recommendBook.getPreLoad().getDuration(), recommendBook.getPreLoad().getVideo_id(), str, 0, 40001, 0, recommendBook.getT_book_id(), 0, 0, null, 0, null, null, null, null, false, null, 0L, null, null, null, recommendBook.getRecallLevel(), recommendBook.getRankLevel(), null, 0, null, null, null, recommendBook.isManual(), String.valueOf(this.l), recommendBook.getReport(), null, null, 0, Long.valueOf(this.k / 1000), 0, 0, 0, null, 0, null, 2145845248, 519742);
            this.m = false;
        }
    }

    @Override // defpackage.cq4
    public final void u(String str) {
        str.getClass();
        if (this.d) {
            RecommendBook recommendBookD = d(this);
            if (recommendBookD != null) {
                g(recommendBookD, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
            }
            ve3 ve3Var = this.t;
            if (ve3Var != null) {
                ve3Var.invoke();
            }
        }
    }
}
