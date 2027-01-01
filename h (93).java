package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.cms.ad.sdk.api.Const;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.DeeplinkRecommendJumpInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import com.newleaf.app.android.victor.bean.Preload;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.UrlTypeInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.VibEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.VibInfo;
import com.newleaf.app.android.victor.manager.PipManager$Status;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.DrainageBean;
import com.newleaf.app.android.victor.player.bean.DrainageBook;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.LotteryChapterProp;
import com.newleaf.app.android.victor.player.bean.PlayRetainBean;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.bean.UpgradeVipBean;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.view.h;
import defpackage.c94;
import defpackage.cd1;
import defpackage.cp3;
import defpackage.cta;
import defpackage.d0;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.ei1;
import defpackage.f47;
import defpackage.f6c;
import defpackage.g58;
import defpackage.gf8;
import defpackage.hya;
import defpackage.i2b;
import defpackage.ix1;
import defpackage.ji1;
import defpackage.jz7;
import defpackage.ki1;
import defpackage.kz7;
import defpackage.lh1;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.mz7;
import defpackage.n3b;
import defpackage.ofa;
import defpackage.oq7;
import defpackage.oz;
import defpackage.ps7;
import defpackage.qc4;
import defpackage.qc9;
import defpackage.r97;
import defpackage.rq8;
import defpackage.rv;
import defpackage.t76;
import defpackage.te6;
import defpackage.ts7;
import defpackage.wo4;
import defpackage.x19;
import defpackage.xh5;
import defpackage.xxa;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends com.newleaf.app.android.victor.base.mvvm.a {
    public static final mr6 h2 = new mr6(Boolean.FALSE);
    public boolean A;
    public yt9 A0;
    public long A1;
    public final Lazy B;
    public String B0;
    public String B1;
    public final ConcurrentHashMap C;
    public int C0;
    public final mr6 C1;
    public long D;
    public int D0;
    public Pair D1;
    public PlayletEntity E;
    public final Lazy E0;
    public final mr6 E1;
    public EpisodeEntity F;
    public boolean F0;
    public int F1;
    public AdvertPopBean G;
    public RecommendBean G0;
    public final ei1 G1;
    public String H;
    public boolean H0;
    public final com.newleaf.app.android.victor.player.realPlayer.b H1;
    public int I;
    public boolean I0;
    public final HashMap I1;
    public Integer J;
    public boolean J0;
    public volatile long J1;
    public String K;
    public final ArrayList K0;
    public final Lazy K1;
    public HashMap L;
    public boolean L0;
    public final Lazy L1;
    public String M;
    public final ObservableArrayList M0;
    public final Lazy M1;
    public boolean N;
    public String N0;
    public final mr6 N1;
    public boolean O;
    public long O0;
    public int O1;
    public boolean P;
    public long P0;
    public int P1;
    public boolean Q;
    public boolean Q0;
    public String Q1;
    public boolean R;
    public String R0;
    public String R1;
    public long S;
    public String S0;
    public LandingPageRecBook S1;
    public int T;
    public String T0;
    public boolean T1;
    public boolean U;
    public final HashMap U0;
    public final mr6 U1;
    public final LinkedHashSet V;
    public final ArrayList V0;
    public String V1;
    public boolean W;
    public Integer W0;
    public PlayRetainBean W1;
    public int X;
    public Integer X0;
    public VibInfo X1;
    public boolean Y;
    public float Y0;
    public boolean Y1;
    public boolean Z;
    public String Z0;
    public final LinkedHashMap Z1;
    public boolean a0;
    public final ArrayList a1;
    public final LinkedHashMap a2;
    public final mr6 b0;
    public volatile boolean b1;
    public boolean b2;
    public boolean c0;
    public boolean c1;
    public final LinkedHashMap c2;
    public String d0;
    public volatile boolean d1;
    public String d2;
    public String e0;
    public int e1;
    public String e2;
    public BookDetailSeries f0;
    public boolean f1;
    public DeeplinkRecommendJumpInfo f2;
    public List g0;
    public int g1;
    public final ConcurrentHashMap g2;
    public int h0;
    public boolean h1;
    public final mr6 i0;
    public String i1;
    public final mr6 j0;
    public volatile boolean j1;
    public long k;
    public final cp3 k0;
    public int k1;
    public boolean l;
    public final cp3 l0;
    public UnlockModelBean l1;
    public long m;
    public final mr6 m0;
    public UpgradeVipBean m1;
    public final mr6 n0;
    public boolean n1;
    public List o0;
    public boolean o1;
    public String p0;
    public boolean p1;
    public Pair q;
    public mz7 q0;
    public boolean q1;
    public final mr6 r;
    public volatile String r0;
    public boolean r1;
    public final mr6 s;
    public volatile String s0;
    public String s1;
    public CopyOnWriteArrayList t;
    public volatile String t0;
    public final mr6 t1;
    public final AtomicReference u;
    public volatile String u0;
    public long u1;
    public final ConcurrentHashMap.KeySetView v;
    public volatile int v0;
    public final ps7 v1;
    public boolean w;
    public volatile int w0;
    public final oq7 w1;
    public final mr6 x;
    public yt9 x0;
    public String x1;
    public boolean y;
    public yt9 y0;
    public boolean y1;
    public int z;
    public final LinkedHashSet z0;
    public final mr6 z1;
    public final mr6 g = new mr6(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2257h = new mr6(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final cp3 f2258i = new cp3(1);
    public final mr6 j = h2;
    public final LinkedHashSet n = new LinkedHashSet();
    public final mr6 o = new mr6();
    public final mr6 p = new mr6();

    public h() {
        mr6 mr6Var = new mr6();
        this.r = mr6Var;
        this.s = mr6Var;
        this.t = new CopyOnWriteArrayList();
        this.u = new AtomicReference(ConcurrentHashMap.newKeySet());
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        keySetViewNewKeySet.getClass();
        this.v = keySetViewNewKeySet;
        this.x = new mr6(0);
        this.y = true;
        this.z = -1;
        this.A = true;
        this.B = kotlin.a.b(new r97(19));
        this.C = new ConcurrentHashMap();
        this.K = "";
        this.M = "";
        this.V = new LinkedHashSet();
        this.X = -1;
        Boolean bool = Boolean.FALSE;
        this.b0 = new mr6(bool);
        this.d0 = "";
        this.e0 = "";
        EmptyList emptyList = EmptyList.INSTANCE;
        this.g0 = emptyList;
        mr6 mr6Var2 = new mr6(emptyList);
        this.i0 = mr6Var2;
        this.j0 = mr6Var2;
        cp3 cp3Var = new cp3(1);
        this.k0 = cp3Var;
        this.l0 = cp3Var;
        mr6 mr6Var3 = new mr6();
        this.m0 = mr6Var3;
        this.n0 = mr6Var3;
        this.o0 = emptyList;
        this.p0 = "";
        this.r0 = "";
        this.s0 = "";
        this.t0 = "";
        this.u0 = "";
        this.z0 = new LinkedHashSet();
        this.B0 = "";
        this.D0 = -1;
        this.E0 = kotlin.a.b(new r97(20));
        this.K0 = new ArrayList();
        this.M0 = new ObservableArrayList();
        this.N0 = "";
        this.R0 = "";
        this.S0 = "";
        this.T0 = "";
        this.U0 = new HashMap();
        this.V0 = new ArrayList();
        this.Y0 = 1.0f;
        this.a1 = new ArrayList();
        this.g1 = -1;
        this.l1 = new UnlockModelBean(false, false, 0, 0, false, 0, 0, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, 0, null, 0, 0, null, null, null, null, false, null, null, null, null, -1, 131071, null);
        this.r1 = true;
        this.s1 = "";
        this.t1 = new mr6();
        this.v1 = new ps7();
        oq7 oq7Var = new oq7();
        oq7Var.e = true;
        oq7Var.l = PipManager$Status.NONE;
        this.w1 = oq7Var;
        this.x1 = "";
        this.z1 = new mr6(0);
        this.B1 = "";
        this.C1 = new mr6();
        this.E1 = new mr6(bool);
        this.F1 = 1;
        this.G1 = new ei1(Controller.COMMON);
        this.H1 = new com.newleaf.app.android.victor.player.realPlayer.b();
        this.I1 = new HashMap();
        this.K1 = kotlin.a.b(new f47(this, 1));
        this.L1 = kotlin.a.b(new r97(21));
        this.M1 = kotlin.a.b(new r97(22));
        this.N1 = new mr6();
        this.O1 = -1;
        this.P1 = -1;
        this.Q1 = "";
        this.R1 = "";
        this.T1 = true;
        this.U1 = new mr6(bool);
        this.Z1 = new LinkedHashMap();
        this.a2 = new LinkedHashMap();
        this.c2 = new LinkedHashMap();
        this.g2 = new ConcurrentHashMap();
    }

    public static void C0(CatalogBean catalogBean, EpisodeEntity episodeEntity) {
        episodeEntity.set_lock(catalogBean.is_lock());
        episodeEntity.setVideo_id(catalogBean.getVideo_id());
        episodeEntity.setVideo_pic(catalogBean.getVideo_pic());
        episodeEntity.setVideo_type(catalogBean.getVideo_type());
        episodeEntity.setSerial_number(catalogBean.getSerial_number());
        episodeEntity.setPreviewTimeSec(catalogBean.getPreviewTimeSec());
        episodeEntity.setDuration(catalogBean.getDuration());
        episodeEntity.setScreen_mode(catalogBean.getScreen_mode());
        episodeEntity.setLike_count(catalogBean.getLike_count());
        episodeEntity.setAspectRatio(catalogBean.getAspectRatio());
        episodeEntity.setAd_vip_locked(catalogBean.getAd_vip_locked());
        episodeEntity.setVipSneakPeek(catalogBean.getVipSneakPeek());
        episodeEntity.setStatus(catalogBean.getStatus());
    }

    public static void V(h hVar, String str, boolean z, Function1 function1, Function0 function0, int i2, int i3) {
        boolean z2 = (i3 & 2) != 0 ? true : z;
        boolean z3 = (i3 & 4) == 0;
        Function1 function2 = (i3 & 8) != 0 ? null : function1;
        Function0 function3 = (i3 & 16) == 0 ? function0 : null;
        int i4 = (i3 & 32) != 0 ? hVar.w0 : i2;
        hVar.getClass();
        str.getClass();
        if (!hVar.n1 || z3) {
            hVar.h("api/video/book/getPayModeV2", new kz7(hVar, function2, 0), new PlayerViewModel$getUnLockModel$2(hVar, str, i4, z2, function3, function2, null));
        }
    }

    public static void g0(h hVar, String str, CacheBookEntity cacheBookEntity, String str2, int i2, int i3) {
        CacheBookEntity cacheBookEntity2 = (i3 & 2) != 0 ? null : cacheBookEntity;
        boolean z = (i3 & 4) == 0;
        if ((i3 & 8) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i3 & 16) != 0) {
            i2 = hVar.w0;
        }
        int i4 = i2;
        hVar.getClass();
        hVar.h(null, new lh1(hVar, i4, str, 9), new PlayerViewModel$loadData$2(cacheBookEntity2, hVar, i4, str, z, str3, null));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    public static void h0(final h hVar, final String str, boolean z, boolean z2, int i2, int i3) {
        boolean z3 = (i3 & 4) != 0 ? false : z2;
        int i4 = (i3 & 8) != 0 ? hVar.w0 : i2;
        hVar.getClass();
        str.getClass();
        String strA = xxa.a.A();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ts7 ts7Var = (ts7) hVar.p.getValue();
        if (Intrinsics.b(ts7Var != null ? ts7Var.a : null, str)) {
            ts7 ts7Var2 = (ts7) hVar.p.getValue();
            if (!Intrinsics.b(ts7Var2 != null ? ts7Var2.b : null, strA)) {
                hVar.p.setValue(new ts7(str, strA, null, jElapsedRealtime));
            }
        } else {
            hVar.p.setValue(new ts7(str, strA, null, jElapsedRealtime));
        }
        final boolean zB = Intrinsics.b(hVar.s0, str);
        boolean z4 = z3;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = z4 || zB;
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        final int i5 = i4;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        PlayletEntity playletEntity = hVar.E;
        if (!Intrinsics.b(playletEntity != null ? playletEntity.getBook_id() : null, str)) {
            hVar.f2257h.setValue(null);
            hVar.g.setValue(null);
            PlayletEntity playletEntity2 = hVar.E;
            String book_id = playletEntity2 != null ? playletEntity2.getBook_id() : null;
            if (book_id != null && book_id.length() != 0) {
                hVar.D("");
            }
            hVar.x0();
            hVar.B();
        }
        if (z) {
            hVar.b.setValue(1);
        }
        V(hVar, str, false, null, null, i5, 30);
        hVar.h("api/video/book/getBookDetailV2", new Function1() { // from class: lz7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                h hVar2 = this.a;
                int i6 = i5;
                String str2 = str;
                boolean z5 = zB;
                mr6 mr6Var = h.h2;
                ((ErrException) obj).getClass();
                if (!hVar2.a0(i6, "detail_error", str2) && (z5 || !Intrinsics.b(hVar2.b0.getValue(), Boolean.TRUE))) {
                    hVar2.b.setValue(-1);
                }
                hVar2.J1 = 0L;
                return Unit.a;
            }
        }, new PlayerViewModel$loadDetailAndCatalogue$2(hVar, str, i5, strA, jElapsedRealtime, ref$BooleanRef2, ref$BooleanRef, ref$ObjectRef, ref$ObjectRef3, ref$ObjectRef4, ref$ObjectRef2, zB, null));
    }

    public static void i0(h hVar, String str, String str2, int i2, int i3, cta ctaVar, int i4) {
        String str3;
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        String book_id;
        if ((i4 & 1) != 0) {
            PlayletEntity playletEntity = hVar.E;
            if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                book_id = "";
            }
            str3 = book_id;
        } else {
            str3 = str;
        }
        int i5 = (i4 & 4) != 0 ? 0 : i2;
        int i6 = (i4 & 8) != 0 ? 0 : i3;
        boolean z = (i4 & 16) == 0;
        boolean z2 = (i4 & 64) == 0;
        cta ctaVar2 = (i4 & 256) != 0 ? null : ctaVar;
        hVar.getClass();
        str3.getClass();
        str2.getClass();
        boolean z3 = z2;
        int i7 = i5;
        int i8 = hVar.v0;
        Integer num = (Integer) hVar.C.get(str2);
        if (num != null && num.intValue() == i8) {
            if (ctaVar2 != null) {
                ctaVar2.invoke();
                return;
            }
            return;
        }
        hVar.C.put(str2, Integer.valueOf(i8));
        boolean zB = Intrinsics.b(hVar.r0, str3);
        int i9 = hVar.C0;
        EpisodeEntity episodeEntity3 = hVar.F;
        if (str2.equals(episodeEntity3 != null ? episodeEntity3.getChapter_id() : null) && (((episodeEntity = hVar.F) != null && !episodeEntity.isRealServiceData()) || ((episodeEntity2 = hVar.F) != null && episodeEntity2.getIs_lock() == 1))) {
            hVar.b.setValue(101);
        }
        hVar.h("api/video/book/getChapterContent", null, new PlayerViewModel$loadEpisodeContent$1(i8, hVar, str2, str3, i7, i6, false, z3, false, zB, i9, z, ctaVar2, null));
    }

    public static final void j(h hVar, PlayletEntity playletEntity) {
        hVar.getClass();
        if (playletEntity != null) {
            if (playletEntity.is_preview() == 1 || playletEntity.getOnline_at() > 0) {
                NoticeSubscribeEntity noticeSubscribeEntity = new NoticeSubscribeEntity();
                noticeSubscribeEntity.setOnlineTimestamp(Long.valueOf(playletEntity.getOnline_at() * 1000));
                noticeSubscribeEntity.setBookName(playletEntity.getBook_title());
                noticeSubscribeEntity.setBookId(playletEntity.getBook_id());
                com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                noticeSubscribeEntity.setKey(lVar.z() + playletEntity.getBook_id());
                noticeSubscribeEntity.setBookTitle(playletEntity.getBook_title());
                noticeSubscribeEntity.setUserId(String.valueOf(lVar.z()));
                noticeSubscribeEntity.setRemindStatus(playletEntity.getSet_remind());
                noticeSubscribeEntity.setBookPic(playletEntity.getBook_pic());
                noticeSubscribeEntity.setBookType(playletEntity.getBook_type());
                Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
                NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(playletEntity.getBook_id());
                if (noticeSubscribeEntityC != null) {
                    noticeSubscribeEntity.setCouponStatus(noticeSubscribeEntityC.getCouponStatus());
                    noticeSubscribeEntity.setCouponsCount(noticeSubscribeEntityC.getCouponsCount());
                }
                ofa.s().a(noticeSubscribeEntity);
            }
        }
    }

    public static final void k(h hVar, String str) {
        synchronized (hVar) {
            if (Intrinsics.b(hVar.t0, str)) {
                hVar.t0 = "";
                hVar.u0 = "";
            }
        }
    }

    public static final void l(h hVar, HallBookBean hallBookBean, boolean z, long j) {
        String chapter_id;
        String video_pic;
        List<String> vtt_lang;
        String string;
        String chapter_id2;
        ConcurrentHashMap concurrentHashMap = hVar.g2;
        String book_id = hallBookBean.getBook_id();
        StartPlay start_play = hallBookBean.getStart_play();
        String chapter_id3 = start_play != null ? start_play.getChapter_id() : null;
        if (chapter_id3 == null) {
            chapter_id3 = "";
        }
        concurrentHashMap.put(book_id, chapter_id3);
        PlayletEntity playletEntity = hVar.E;
        if (playletEntity == null) {
            playletEntity = new PlayletEntity(hallBookBean.getBook_id(), 0, null, null, 14, null);
        }
        StartPlay start_play2 = hallBookBean.getStart_play();
        playletEntity.setAdult_content_remind(start_play2 != null ? start_play2.getAdult_content_remind() : 0);
        StartPlay start_play3 = hallBookBean.getStart_play();
        playletEntity.setAdult_content_remind_text((start_play3 == null || start_play3.getAdult_content_remind() != 2) ? com.newleaf.app.android.victor.manager.k.k.d() : com.newleaf.app.android.victor.manager.k.k.j());
        playletEntity.setScreen_mode(hallBookBean.getScreen_mode());
        playletEntity.setInstanceEntity(true);
        hVar.E = playletEntity;
        if (z) {
            EpisodeEntity episodeEntity = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
            episodeEntity.setBook_id(hallBookBean.getBook_id());
            episodeEntity.setChapter_id(hallBookBean.getChapter_id());
            episodeEntity.setPlay_info(hallBookBean.getPlay_info());
            episodeEntity.setVideo_pic(hallBookBean.getVideo_pic());
            episodeEntity.setDuration(hallBookBean.getDuration());
            episodeEntity.setStartPlayDuration((int) j);
            episodeEntity.setSerial_number(hallBookBean.getSerial_number());
            episodeEntity.setVtt_lang(hallBookBean.getVtt_lang());
            List<String> vtt_lang2 = hallBookBean.getVtt_lang();
            episodeEntity.setSubtitleLanguage(vtt_lang2 != null ? (String) CollectionsKt.R(0, vtt_lang2) : null);
            episodeEntity.setVideo_type(hallBookBean.getVideo_type());
            episodeEntity.setScreen_mode(hallBookBean.getScreen_mode());
            episodeEntity.setAspectRatio(hallBookBean.getAspectRatio());
            episodeEntity.setFirstLoad(true);
            hVar.y0(episodeEntity);
        } else if (hallBookBean.getStart_play() != null) {
            EpisodeEntity episodeEntity2 = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
            episodeEntity2.setBook_id(hallBookBean.getBook_id());
            StartPlay start_play4 = hallBookBean.getStart_play();
            if (start_play4 == null || (chapter_id = start_play4.getChapter_id()) == null) {
                chapter_id = "";
            }
            episodeEntity2.setChapter_id(chapter_id);
            StartPlay start_play5 = hallBookBean.getStart_play();
            episodeEntity2.setPlay_info(start_play5 != null ? start_play5.getPlay_info() : null);
            StartPlay start_play6 = hallBookBean.getStart_play();
            if (start_play6 == null || (video_pic = start_play6.getVideo_pic()) == null) {
                video_pic = "";
            }
            episodeEntity2.setVideo_pic(video_pic);
            StartPlay start_play7 = hallBookBean.getStart_play();
            episodeEntity2.setDuration(start_play7 != null ? start_play7.getDuration() : 1L);
            episodeEntity2.setStartPlayDuration((int) j);
            StartPlay start_play8 = hallBookBean.getStart_play();
            episodeEntity2.setSerial_number(start_play8 != null ? start_play8.getChapter_index() : 1);
            StartPlay start_play9 = hallBookBean.getStart_play();
            episodeEntity2.setVideo_type(start_play9 != null ? start_play9.getVideo_type() : 1);
            episodeEntity2.setScreen_mode(hallBookBean.getScreen_mode());
            StartPlay start_play10 = hallBookBean.getStart_play();
            episodeEntity2.setAspectRatio(start_play10 != null ? start_play10.getAspectRatio() : 1.78f);
            StartPlay start_play11 = hallBookBean.getStart_play();
            episodeEntity2.setShowPreRoll(start_play11 != null ? start_play11.getNeed_show_pre_roll() : false);
            StartPlay start_play12 = hallBookBean.getStart_play();
            episodeEntity2.setVtt_lang(start_play12 != null ? start_play12.getVtt_lang() : null);
            StartPlay start_play13 = hallBookBean.getStart_play();
            episodeEntity2.setSubtitleLanguage((start_play13 == null || (vtt_lang = start_play13.getVtt_lang()) == null) ? null : (String) CollectionsKt.R(0, vtt_lang));
            episodeEntity2.setFirstLoad(true);
            hVar.y0(episodeEntity2);
        }
        hVar.z0(hVar.F, "StartPlayForYou");
        String string2 = StringsKt.x0(hVar.S0).toString();
        if (string2.length() <= 0) {
            string2 = null;
        }
        if (string2 == null) {
            hVar.T0 = "";
        } else {
            List<SeriesCombineBookInfo> playListDisplayItems = hallBookBean.getPlayListDisplayItems();
            if (playListDisplayItems.isEmpty()) {
                SeriesCombineInfo playList = hallBookBean.getPlayList();
                playListDisplayItems = playList != null ? playList.getList() : null;
                if (playListDisplayItems == null) {
                    playListDisplayItems = EmptyList.INSTANCE;
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = playListDisplayItems.iterator();
            while (it.hasNext()) {
                String resolvedBookId = ((SeriesCombineBookInfo) it.next()).getResolvedBookId();
                if (resolvedBookId == null || (string = StringsKt.x0(resolvedBookId).toString()) == null || string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    arrayList.add(string);
                }
            }
            hVar.T0 = CollectionsKt.U(CollectionsKt.q0(CollectionsKt.s0(arrayList)), ",", null, null, null, 62);
        }
        if (hVar.F == null || (hallBookBean.getNext_chapter_locked() && !z)) {
            h0(hVar, hallBookBean.getBook_id(), true, false, 0, 12);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        EpisodeEntity episodeEntity3 = hVar.F;
        episodeEntity3.getClass();
        arrayList2.add(episodeEntity3);
        hVar.r.setValue(arrayList2);
        CopyOnWriteArrayList copyOnWriteArrayList = hVar.t;
        EpisodeEntity episodeEntity4 = hVar.F;
        copyOnWriteArrayList.add(new CatalogBean((episodeEntity4 == null || (chapter_id2 = episodeEntity4.getChapter_id()) == null) ? "" : chapter_id2, 0.0f, 0, 6, null));
        hVar.W = true;
        hVar.b.setValue(-2);
        h0(hVar, hallBookBean.getBook_id(), false, false, 0, 12);
    }

    public static final String m(h hVar, String str) {
        String str2;
        CacheBookEntity cacheBookEntityS = hVar.S(str);
        if (cacheBookEntityS != null && (str2 = cacheBookEntityS.chapterId) != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                return str2;
            }
        }
        String str3 = (String) hVar.g2.get(str);
        if (str3 == null || str3.length() <= 0) {
            return null;
        }
        return str3;
    }

    public static final n3b n(h hVar) {
        Object value = hVar.B.getValue();
        value.getClass();
        return (n3b) value;
    }

    public static final String o(h hVar) {
        hVar.getClass();
        if (!xxa.a.h0()) {
            return null;
        }
        String string = StringsKt.x0(hVar.S0).toString();
        if (string.length() > 0) {
            return string;
        }
        return null;
    }

    public static final void p(h hVar, List list) {
        Set setT0 = CollectionsKt.t0(hVar.v);
        if (setT0.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CatalogBean catalogBean = (CatalogBean) it.next();
            if (setT0.contains(catalogBean.getChapter_id())) {
                catalogBean.set_watched(1);
                catalogBean.set_recent_update(0);
            }
        }
    }

    public static final void q(h hVar, String str, String str2, StartPlay startPlay) {
        hVar.getClass();
        if (startPlay == null || TextUtils.isEmpty(startPlay.getPlay_info())) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = hVar.g2;
        String chapter_id = startPlay.getChapter_id();
        if (chapter_id == null) {
            chapter_id = "";
        }
        concurrentHashMap.put(str, chapter_id);
        String play_info = startPlay.getPlay_info();
        PlayletEntity playletEntity = new PlayletEntity(str, startPlay.getAdult_content_remind(), startPlay.getAdult_content_remind() == 2 ? com.newleaf.app.android.victor.manager.k.k.j() : com.newleaf.app.android.victor.manager.k.k.d(), null, 8, null);
        playletEntity.setInstanceEntity(true);
        playletEntity.setPreLoad(new Preload(str2 == null ? "" : str2, play_info, startPlay.getVideo_pic()));
        playletEntity.setScreen_mode(startPlay.getScreen_mode());
        hVar.E = playletEntity;
        EpisodeEntity episodeEntity = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
        episodeEntity.setBook_id(str);
        episodeEntity.setChapter_id(str2 == null ? "" : str2);
        episodeEntity.setPlay_info(play_info);
        episodeEntity.setVideo_pic(startPlay.getVideo_pic());
        episodeEntity.setDuration(startPlay.getDuration());
        episodeEntity.setSerial_number(startPlay.getChapter_index());
        episodeEntity.setScreen_mode(startPlay.getScreen_mode());
        episodeEntity.setAspectRatio(startPlay.getAspectRatio());
        episodeEntity.setShowPreRoll(startPlay.getNeed_show_pre_roll());
        episodeEntity.setVideo_type(startPlay.getVideo_type());
        episodeEntity.setVtt_lang(startPlay.getVtt_lang());
        List<String> vtt_lang = startPlay.getVtt_lang();
        episodeEntity.setSubtitleLanguage(vtt_lang != null ? (String) CollectionsKt.R(0, vtt_lang) : null);
        episodeEntity.setStartPlayDuration((int) hVar.A1);
        hVar.y0(episodeEntity);
        ArrayList arrayList = new ArrayList();
        EpisodeEntity episodeEntity2 = hVar.F;
        episodeEntity2.getClass();
        arrayList.add(episodeEntity2);
        hVar.r.setValue(arrayList);
        hVar.t.add(new CatalogBean(str2 == null ? "" : str2, 0.0f, 0, 6, null));
        hVar.W = true;
        hVar.z0(hVar.F, "startPlay");
        hVar.b.setValue(-2);
    }

    public static final void r(h hVar, List list) {
        CatalogBean catalogBean;
        hVar.getClass();
        if (list.isEmpty() || hVar.P().isEmpty()) {
            return;
        }
        List list2 = list;
        int iB = t76.b(dd1.o(list2, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (Object obj : list2) {
            linkedHashMap.put(((CatalogBean) obj).getChapter_id(), obj);
        }
        for (EpisodeEntity episodeEntity : hVar.P()) {
            CatalogBean catalogBean2 = (CatalogBean) linkedHashMap.get(episodeEntity.getChapter_id());
            if (catalogBean2 != null) {
                C0(catalogBean2, episodeEntity);
            }
        }
        EpisodeEntity episodeEntity2 = hVar.F;
        if (episodeEntity2 == null || (catalogBean = (CatalogBean) linkedHashMap.get(episodeEntity2.getChapter_id())) == null) {
            return;
        }
        C0(catalogBean, episodeEntity2);
    }

    public static final void s(h hVar, String str, List list) {
        synchronized (hVar) {
            try {
                PlayletEntity playletEntity = hVar.E;
                if (Intrinsics.b(playletEntity != null ? playletEntity.getBook_id() : null, str) && !Intrinsics.b(hVar.s0, str)) {
                    List list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (((CatalogBean) it.next()).isDurationCardFree()) {
                                hVar.r0 = str;
                                hVar.t0 = "";
                                hVar.u0 = "";
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void t(h hVar, BookDetailSeries bookDetailSeries, List list) {
        String id;
        String season_name;
        boolean z = false;
        if (bookDetailSeries != null) {
            hVar.getClass();
            List<BookDetailSeriesItem> list2 = bookDetailSeries.getList();
            if (list2 != null && (!list2.isEmpty())) {
                z = true;
            }
        }
        hVar.f0 = bookDetailSeries;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        hVar.g0 = list;
        String str = "";
        if (!z || (id = bookDetailSeries.getId()) == null) {
            id = "";
        }
        hVar.d0 = id;
        if (z && (season_name = bookDetailSeries.getSeason_name()) != null) {
            str = season_name;
        }
        hVar.e0 = str;
        hVar.c0 = z;
        qc9.a.d(hVar.d0);
    }

    public final void A(Context context) {
        PlayletEntity playletEntity;
        context.getClass();
        EpisodeEntity episodeEntity = this.F;
        if (episodeEntity == null || (playletEntity = this.E) == null) {
            return;
        }
        if (playletEntity.getIsInstanceEntity()) {
            playletEntity = null;
        }
        if (playletEntity != null) {
            com.newleaf.app.android.victor.notification.a.b(context, playletEntity, episodeEntity, 1, this.R0);
        }
    }

    public final void A0(long j) {
        VibEntity vib;
        List<VibInfo> list;
        EpisodeEntity episodeEntity = this.F;
        if (episodeEntity == null || (vib = episodeEntity.getVib()) == null || (list = vib.getList()) == null) {
            return;
        }
        for (VibInfo vibInfo : list) {
            int frame_start = vibInfo.getFrame_start() + AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
            if (j <= vibInfo.getFrame_start() + 200 && frame_start <= j) {
                if (Intrinsics.b(this.X1, vibInfo)) {
                    return;
                }
                this.X1 = vibInfo;
                i2b.f();
                return;
            }
        }
        this.X1 = null;
    }

    public final void B() {
        yt9 yt9Var = this.x0;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.x0 = null;
        yt9 yt9Var2 = this.y0;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        this.y0 = null;
        x();
        EmptyList emptyList = EmptyList.INSTANCE;
        this.o0 = emptyList;
        this.p0 = "";
        this.q0 = null;
        this.i0.setValue(emptyList);
    }

    public final DrainageBook B0(long j) {
        DrainageBean drainage;
        List<Integer> chapter_ids;
        DrainageBean drainage2;
        List<DrainageBook> drainage_books;
        List<DrainageBook> drainage_books2;
        List<DrainageBook> drainage_books3;
        PlayletEntity playletEntity = this.E;
        if (playletEntity != null) {
            DrainageBean drainage3 = playletEntity.getDrainage();
            if (!ji1.s(drainage3 != null ? drainage3.getChapter_ids() : null) && (drainage = playletEntity.getDrainage()) != null && (chapter_ids = drainage.getChapter_ids()) != null) {
                List<Integer> list = chapter_ids;
                EpisodeEntity episodeEntity = this.F;
                if (CollectionsKt.H(list, episodeEntity != null ? Integer.valueOf(episodeEntity.getSerial_number()) : null)) {
                    String str = this.M;
                    EpisodeEntity episodeEntity2 = this.F;
                    if (!StringsKt.M(str, String.valueOf(episodeEntity2 != null ? Integer.valueOf(episodeEntity2.getSerial_number()) : null), false)) {
                        long j2 = j / 1000;
                        DrainageBean drainage4 = playletEntity.getDrainage();
                        if (j2 >= (drainage4 != null ? drainage4.getStart_seconds() : 0)) {
                            StringBuffer stringBuffer = new StringBuffer(this.M);
                            EpisodeEntity episodeEntity3 = this.F;
                            stringBuffer.append((episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0) + ",");
                            String string = stringBuffer.toString();
                            string.getClass();
                            this.M = string;
                            if (this.L == null) {
                                this.L = new HashMap();
                            }
                            HashMap map = this.L;
                            if (map != null) {
                            }
                            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                            String json = qc4.a.toJson(this.L);
                            json.getClass();
                            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var.j("recommend_chapter_index", json);
                            DrainageBean drainage5 = playletEntity.getDrainage();
                            int size = (drainage5 == null || (drainage_books3 = drainage5.getDrainage_books()) == null) ? 0 : drainage_books3.size();
                            if (size == 1) {
                                DrainageBean drainage6 = playletEntity.getDrainage();
                                if (drainage6 != null && (drainage_books2 = drainage6.getDrainage_books()) != null) {
                                    return (DrainageBook) CollectionsKt.R(0, drainage_books2);
                                }
                            } else if (size > 1 && (drainage2 = playletEntity.getDrainage()) != null && (drainage_books = drainage2.getDrainage_books()) != null) {
                                return (DrainageBook) CollectionsKt.R(new Random().nextInt(size), drainage_books);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void C() {
        this.V0.clear();
    }

    public final synchronized void D(String str) {
        this.r0 = "";
        this.s0 = str;
        this.t0 = "";
        this.u0 = "";
        this.v0++;
        this.C.clear();
    }

    public final void D0() {
        int i2 = this.w0;
        String strA = xxa.a.A();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/book/getBookDetailV2", new PlayerViewModel$updateBookDetail$1(null), new PlayerViewModel$updateBookDetail$2(this, i2, strA, jElapsedRealtime, null));
    }

    public final void E() {
        String chapter_id;
        String book_id;
        EpisodeEntity episodeEntity = this.F;
        String str = "";
        if (episodeEntity == null || (chapter_id = episodeEntity.getChapter_id()) == null) {
            chapter_id = "";
        }
        if (chapter_id.equals(((CatalogBean) CollectionsKt.V(this.t)).getChapter_id())) {
            PlayletEntity playletEntity = this.E;
            if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                str = book_id;
            }
            if (this.Z1.get(str) != null || this.Y1) {
                return;
            }
            this.Y1 = true;
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, "/api/video/earn-reward/daily-task/finish-read/receive", new PlayerViewModel$completePlayReward$1(this, null), new PlayerViewModel$completePlayReward$2(this, null));
        }
    }

    public final void E0(String str) {
        PlayletEntity playletEntity = this.E;
        if (Intrinsics.b(playletEntity != null ? playletEntity.getBook_id() : null, str)) {
            yt9 yt9Var = this.x0;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            this.x0 = h("api/video/lottery-incentive/props", new d0(str, 10), new PlayerViewModel$updateCatalogPropsCache$2(this, str, null));
        }
    }

    public final void F() {
        AdvUnlockEntity advUnlock;
        EpisodeEntity episodeEntity = this.F;
        if (((episodeEntity == null || (advUnlock = episodeEntity.getAdvUnlock()) == null) ? 0 : advUnlock.getRequire_watch()) >= 1) {
            LiveEventBus.get("refresh_ad_num").post("");
        } else {
            LiveEventBus.get("ad_watch_finish").post("");
        }
    }

    public final void F0(AdChapterFreeConfig adChapterFreeConfig, AdChapterFreeConfig adChapterFreeConfig2) {
        I().setValue(adChapterFreeConfig);
        boolean zE = W().e().e();
        mr6 mr6VarH = H();
        if (zE) {
            adChapterFreeConfig2 = null;
        }
        mr6VarH.setValue(adChapterFreeConfig2);
        if (zE) {
            W().o("algorithm_insert_strategy", false);
        }
        q0();
    }

    public final void G(String str, String str2, StartPlay startPlay) {
        str.getClass();
        ConcurrentHashMap concurrentHashMap = this.g2;
        String chapter_id = startPlay != null ? startPlay.getChapter_id() : null;
        if (chapter_id == null) {
            chapter_id = "";
        }
        concurrentHashMap.put(str, chapter_id);
        h(null, null, new PlayerViewModel$directPlay$1(str, startPlay, this, this.w0, str2, null));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    public final x19 G0() {
        x19 x19Var = (x19) this.f2257h.getValue();
        if (x19Var == null) {
            x19Var = null;
        } else {
            String str = x19Var.b;
            long j = x19Var.a;
            if (j <= 0 || j != xxa.a.z() || StringsKt.V(str)) {
                x19Var = null;
            } else {
                PlayletEntity playletEntity = this.E;
                if (!str.equals(playletEntity != null ? playletEntity.getBook_id() : null) || StringsKt.V(x19Var.c)) {
                    x19Var = null;
                }
            }
        }
        if (x19Var == null || Intrinsics.b(h2.getValue(), Boolean.TRUE)) {
            return null;
        }
        return x19Var;
    }

    public final mr6 H() {
        return (mr6) this.M1.getValue();
    }

    public final mr6 I() {
        return (mr6) this.L1.getValue();
    }

    public final void J(Function0 function0, Function1 function1) {
        if (this.o1) {
            return;
        }
        this.o1 = true;
        h("api/video/store/vipUpgradeList", new kz7(this, function1, 1), new PlayerViewModel$getAdVipUpgradeData$2(this, function0, function1, null));
    }

    public final EpisodeEntity K() {
        EpisodeEntity episodeEntity = this.F;
        if (episodeEntity == null) {
            return null;
        }
        return episodeEntity.getViewType() != 0 ? W().c : episodeEntity;
    }

    public final EpisodeEntity L() {
        EpisodeEntity episodeEntity = this.F;
        if (episodeEntity == null) {
            return null;
        }
        return episodeEntity.getViewType() != 0 ? W().d : episodeEntity;
    }

    public final int M(String str) {
        str.getClass();
        int i2 = 0;
        for (Object obj : this.t) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            if (Intrinsics.b(((CatalogBean) obj).getChapter_id(), str)) {
                return i2;
            }
            i2 = i3;
        }
        return 0;
    }

    public final int N(String str) {
        str.getClass();
        int i2 = 0;
        for (Object obj : P()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            if (Intrinsics.b(((EpisodeEntity) obj).getChapter_id(), str)) {
                return i2;
            }
            i2 = i3;
        }
        return -1;
    }

    public final int O() {
        String chapter_id;
        EpisodeEntity episodeEntity = this.F;
        if (episodeEntity == null || (chapter_id = episodeEntity.getChapter_id()) == null) {
            chapter_id = "";
        }
        PlayInfo playInfoH = this.H1.h(chapter_id);
        if (playInfoH != null) {
            return playInfoH.getMultiDpi();
        }
        return 0;
    }

    public final List P() {
        List list = (List) this.r.getValue();
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final void Q() {
        String book_id;
        EpisodeEntity episodeEntity = this.F;
        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        CatalogBean catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(this.t));
        if (Intrinsics.b(chapter_id, catalogBean != null ? catalogBean.getChapter_id() : null)) {
            RecommendBean recommendBean = this.G0;
            if ((recommendBean != null ? recommendBean.getMiddleRecommend() : null) == null && Intrinsics.b(this.b0.getValue(), Boolean.TRUE)) {
                EpisodeEntity episodeEntity2 = this.F;
                if (episodeEntity2 == null || (book_id = episodeEntity2.getBook_id()) == null) {
                    book_id = "";
                }
                R(2, book_id);
            }
        }
    }

    public final void R(int i2, String str) {
        str.getClass();
        h("api/video/book/getPlayerRecommendV2", null, new PlayerViewModel$getRecommendData$1(this, str, i2, null));
    }

    public final CacheBookEntity S(String str) {
        str.getClass();
        List<CacheBookEntity> listQueryByBookId = CacheBookRepository.INSTANCE.getInstance().queryByBookId(str);
        if (listQueryByBookId.isEmpty()) {
            return null;
        }
        return listQueryByBookId.get(0);
    }

    public final int T(String str) {
        int i2 = 0;
        for (Object obj : P()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            EpisodeEntity episodeEntity = (EpisodeEntity) obj;
            if (Intrinsics.b(episodeEntity.getChapter_id(), str)) {
                return episodeEntity.getSerial_number();
            }
            i2 = i3;
        }
        return 1;
    }

    public final Integer U() {
        Integer num = this.W0;
        return (num != null && num.intValue() == 0) ? this.X0 : this.W0;
    }

    public final com.newleaf.app.android.victor.player.ad.e W() {
        return (com.newleaf.app.android.victor.player.ad.e) this.K1.getValue();
    }

    public final boolean X() {
        EpisodeEntity episodeEntity = this.F;
        long previewTimeSec = episodeEntity != null ? episodeEntity.getPreviewTimeSec() : 0;
        Long l = (Long) this.o.getValue();
        return previewTimeSec > (l != null ? l.longValue() : 0L) / 1000;
    }

    public final boolean Y() {
        PlayletEntity playletEntity = this.E;
        return playletEntity != null && playletEntity.getAdult_content_remind() == 0;
    }

    public final boolean Z(String str) {
        int i2;
        EpisodeEntity episodeEntity = this.F;
        return Intrinsics.b(episodeEntity != null ? episodeEntity.getChapter_id() : null, str) || (i2 = this.z) == 5 || i2 == 7;
    }

    public final boolean a0(int i2, String str, String str2) {
        if (i2 == this.w0) {
            return false;
        }
        int i3 = this.w0;
        StringBuilder sbO = dv9.o("过期请求丢弃 book callback stage=", str, " bookId=", str2, " gen=");
        sbO.append(i2);
        sbO.append(" cur=");
        sbO.append(i3);
        rv.S("PlayDate", sbO.toString());
        return true;
    }

    public final boolean b0() {
        return this.F1 == 2;
    }

    public final boolean c0() {
        EpisodeEntity episodeEntity;
        try {
            PlayletEntity playletEntity = this.E;
            return playletEntity != null && playletEntity.getLimit_free_status() == 1 && (episodeEntity = this.F) != null && episodeEntity.getLimit_free_status() == 2;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean d0() {
        if (xxa.a.s() != 1) {
            return false;
        }
        PlayletEntity playletEntity = this.E;
        return (playletEntity != null ? playletEntity.getVote_entrance() : null) != null;
    }

    public final boolean e0() {
        EpisodeEntity episodeEntity;
        try {
            PlayletEntity playletEntity = this.E;
            return playletEntity != null && playletEntity.getRent_status() == 1 && (episodeEntity = this.F) != null && episodeEntity.getRent_status() == 2;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean f0() {
        EpisodeEntity episodeEntity;
        UserInfoDetail user_info;
        Account account;
        UserInfoDetail user_info2;
        Account account2;
        try {
            PlayletEntity playletEntity = this.E;
            if (playletEntity == null || playletEntity.getVip_status() != 1 || (episodeEntity = this.F) == null || episodeEntity.getVip_status() != 2) {
                return false;
            }
            com.newleaf.app.android.victor.manager.l lVar = xxa.a;
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null && (user_info2 = userInfoB.getUser_info()) != null && (account2 = user_info2.getAccount()) != null) {
                account2.setSub_status(2);
            }
            UserInfo userInfoB2 = lVar.B();
            if (userInfoB2 != null && (user_info = userInfoB2.getUser_info()) != null && (account = user_info.getAccount()) != null) {
                account.setVip_status(2);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    public final void j0(int i2, boolean z) {
        Object next;
        if (i2 < 0 || i2 >= P().size()) {
            return;
        }
        EpisodeEntity episodeEntity = (EpisodeEntity) P().get(i2);
        if (episodeEntity.getViewType() != 0) {
            return;
        }
        if (!this.C.containsKey(episodeEntity.getChapter_id())) {
            String chapter_id = episodeEntity.getChapter_id();
            Iterator it = P().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((EpisodeEntity) next).getChapter_id(), chapter_id));
            EpisodeEntity episodeEntity2 = (EpisodeEntity) next;
            if (episodeEntity2 != null && episodeEntity2.isRealServiceData() && episodeEntity2.getIs_lock() != 1) {
                if (!z) {
                    return;
                }
            }
        } else if (!z) {
            return;
        }
        String book_id = episodeEntity.getBook_id();
        String chapter_id2 = episodeEntity.getChapter_id();
        Integer num = (Integer) this.x.getValue();
        i0(this, book_id, chapter_id2, 0, num != null ? num.intValue() : 0, null, 496);
    }

    public final boolean k0() {
        LotteryChapterProp lottery_prop;
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2 = this.F;
        String book_id = episodeEntity2 != null ? episodeEntity2.getBook_id() : null;
        if (book_id == null) {
            book_id = "";
        }
        EpisodeEntity episodeEntity3 = this.F;
        if ((episodeEntity3 != null && (lottery_prop = episodeEntity3.getLottery_prop()) != null && lottery_prop.getType() == 1 && ((episodeEntity = this.F) == null || episodeEntity.getIs_lock() != 1)) || Intrinsics.b(this.r0, book_id)) {
            return false;
        }
        EpisodeEntity episodeEntity4 = this.F;
        episodeEntity4.getClass();
        int iM = M(episodeEntity4.getChapter_id()) - 1;
        if (iM < 0 || this.t.isEmpty()) {
            return false;
        }
        CatalogBean catalogBean = (CatalogBean) gf8.z(iM, this.t);
        return c0() || e0() || f0() || (catalogBean != null && catalogBean.is_lock() == 1);
    }

    public final boolean l0(long j) {
        String chapter_id;
        String book_id;
        Number numberValueOf;
        RecommendData middleRecommend;
        String book_id2;
        EpisodeEntity episodeEntity = this.F;
        String str = "";
        if (episodeEntity == null || (chapter_id = episodeEntity.getChapter_id()) == null) {
            chapter_id = "";
        }
        if (chapter_id.equals(((CatalogBean) CollectionsKt.V(this.t)).getChapter_id())) {
            PlayletEntity playletEntity = this.E;
            if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                book_id = "";
            }
            if (!Intrinsics.b(this.a2.get(book_id), Boolean.TRUE)) {
                PlayletEntity playletEntity2 = this.E;
                if (playletEntity2 != null && (book_id2 = playletEntity2.getBook_id()) != null) {
                    str = book_id2;
                }
                if (this.Z1.get(str) != null) {
                    RecommendBean recommendBean = this.G0;
                    int trigger_seconds = (recommendBean == null || (middleRecommend = recommendBean.getMiddleRecommend()) == null) ? 0 : middleRecommend.getTrigger_seconds();
                    if (trigger_seconds > 0) {
                        int i2 = trigger_seconds - 6;
                        if (i2 < 0) {
                            i2 = 0;
                        }
                        numberValueOf = Integer.valueOf(i2);
                    } else {
                        EpisodeEntity episodeEntity2 = this.F;
                        long duration = (episodeEntity2 != null ? episodeEntity2.getDuration() : 0L) - 6;
                        numberValueOf = Long.valueOf(duration >= 0 ? duration : 0L);
                    }
                    if (j / 1000 > numberValueOf.intValue()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean m0() {
        PlayletEntity playletEntity;
        EpisodeEntity episodeEntity;
        if (this.Q0) {
            return false;
        }
        EpisodeEntity episodeEntity2 = this.F;
        return ((episodeEntity2 != null && episodeEntity2.getLimit_free_status() == 1 && (episodeEntity = this.F) != null && episodeEntity.isRealServiceData()) || ((playletEntity = this.E) != null && playletEntity.getLimit_free_status() == 1)) && this.Z;
    }

    public final boolean n0(long j) {
        RecommendData middleRecommend;
        RecommendData middleRecommend2;
        try {
            if (this.L0) {
                return false;
            }
            EpisodeEntity episodeEntity = this.F;
            episodeEntity.getClass();
            if (!Intrinsics.b(episodeEntity.getChapter_id(), ((CatalogBean) CollectionsKt.V(this.t)).getChapter_id())) {
                return false;
            }
            RecommendBean recommendBean = this.G0;
            Integer numValueOf = null;
            if (ji1.s((recommendBean == null || (middleRecommend2 = recommendBean.getMiddleRecommend()) == null) ? null : middleRecommend2.getBooks())) {
                return false;
            }
            long j2 = j / 1000;
            RecommendBean recommendBean2 = this.G0;
            if (recommendBean2 != null && (middleRecommend = recommendBean2.getMiddleRecommend()) != null) {
                numValueOf = Integer.valueOf(middleRecommend.getTrigger_seconds());
            }
            numValueOf.getClass();
            if (j2 <= numValueOf.intValue()) {
                return false;
            }
            PlayletEntity playletEntity = this.E;
            return playletEntity == null || playletEntity.is_preview() != 1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean o0() {
        EpisodeEntity episodeEntity;
        Lazy lazy = wo4.r;
        return te6.h0().a && (episodeEntity = this.F) != null && episodeEntity.getShowPreRoll();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    public final void p0(CatalogBean catalogBean, int i2) {
        PlayletEntity playletEntity;
        String book_id;
        mr6 mr6Var = this.r;
        List list = (List) mr6Var.getValue();
        ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
        if (arrayList.isEmpty()) {
            playletEntity = this.E;
            if (playletEntity != null || (book_id = playletEntity.getBook_id()) == null) {
                book_id = "";
            }
            arrayList.add(c94.F(catalogBean, book_id));
            mr6Var.setValue(arrayList);
        } else {
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList.get(i3);
                i3++;
                if (Intrinsics.b(((EpisodeEntity) obj).getChapter_id(), catalogBean.getChapter_id())) {
                }
            }
            playletEntity = this.E;
            if (playletEntity != null) {
                book_id = "";
            } else {
                book_id = "";
            }
            arrayList.add(c94.F(catalogBean, book_id));
            mr6Var.setValue(arrayList);
        }
        j0(i2, false);
    }

    public final void q0() {
        String str;
        String book_id;
        String str2 = "";
        if (W().e().e()) {
            if (xxa.a.I() == 1 || com.newleaf.app.android.victor.manager.k.k.q()) {
                return;
            }
            AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
            PlayletEntity playletEntity = this.E;
            String book_id2 = playletEntity != null ? playletEntity.getBook_id() : null;
            com.newleaf.app.android.victor.ad.cmsAd.c.l(book_id2 != null ? book_id2 : "", oz.Q(new Const.AdType[]{Const.AdType.INTERSTITIAL, Const.AdType.REWARD}));
            return;
        }
        AdChapterFreeConfig adChapterFreeConfig = (AdChapterFreeConfig) I().getValue();
        AdChapterFreeConfig adChapterFreeConfig2 = (AdChapterFreeConfig) H().getValue();
        PlayletEntity playletEntity2 = this.E;
        if (playletEntity2 != null && (book_id = playletEntity2.getBook_id()) != null) {
            str2 = book_id;
        }
        rv.S("PlayDate", "[CMSAd][PlayerPreload] 收到书籍详情更新 bookId=" + str2 + ", hasAdVipConfig=" + (I().getValue() != null) + ", hasChapterFreeConfig=" + (H().getValue() != null));
        com.newleaf.app.android.victor.manager.l lVar = xxa.a;
        if (adChapterFreeConfig != null && lVar.I() == 1 && lVar.F() == 2 && !lVar.m()) {
            str = "ad_vip";
        } else {
            if (adChapterFreeConfig2 == null || lVar.I() == 1) {
                rv.S("PlayDate", "[CMSAd][PlayerPreload] skip bookId=" + str2 + ", reason=no_available_config");
                return;
            }
            str = "ad_chapter_free_cfg";
            adChapterFreeConfig = adChapterFreeConfig2;
        }
        SetBuilder setBuilder = new SetBuilder();
        if (adChapterFreeConfig.getAd_type() == 2 || adChapterFreeConfig.getReplace_ad_type() == 2) {
            setBuilder.add(Const.AdType.NATIVE);
        }
        if (adChapterFreeConfig.getAd_type() == 3 || adChapterFreeConfig.getReplace_ad_type() == 3) {
            setBuilder.add(Const.AdType.INTERSTITIAL);
        }
        Set setBuild = setBuilder.build();
        int ad_type = adChapterFreeConfig.getAd_type();
        int replace_ad_type = adChapterFreeConfig.getReplace_ad_type();
        int display_position = adChapterFreeConfig.getDisplay_position();
        StringBuilder sbO = dv9.o("[CMSAd][PlayerPreload] select config bookId=", str2, ", source=", str, ", adType=");
        dv9.r(ad_type, replace_ad_type, ", replaceAdType=", ", displayPosition=", sbO);
        sbO.append(display_position);
        sbO.append(", mappedTypes=");
        sbO.append(setBuild);
        rv.S("PlayDate", sbO.toString());
        AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
        com.newleaf.app.android.victor.ad.cmsAd.c.l(str2, setBuild);
    }

    public final void r0(String str) {
        str.getClass();
        h("api/video/book/getChapterList", new d0(str, 12), new PlayerViewModel$refreshCatalogCacheAfterVipSubscribe$2(this, str, null));
    }

    public final void s0(int i2, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        if (z) {
            this.b.setValue(1);
        }
        h("api/video/book/getChapterList", new jz7(this, 2), new PlayerViewModel$refreshCatalogList$2(this, str, str2, false, z, i2, null));
    }

    public final void t0() {
        String book_id;
        PlayletEntity playletEntity = this.E;
        String str = null;
        if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null && book_id.length() > 0) {
            str = book_id;
        }
        if (str == null) {
            return;
        }
        E0(str);
    }

    public final void u(int i2, EpisodeEntity episodeEntity, boolean z) {
        String chapter_id;
        Object obj;
        Object obj2;
        Integer multiBit;
        if (episodeEntity == null || (chapter_id = episodeEntity.getChapter_id()) == null) {
            return;
        }
        if (chapter_id.length() <= 0) {
            chapter_id = null;
        }
        if (chapter_id == null) {
            return;
        }
        com.newleaf.app.android.victor.player.realPlayer.b bVar = this.H1;
        if (z || bVar.h(chapter_id) == null) {
            Map map = rq8.a;
            List listA = rq8.a(episodeEntity.getPlay_info());
            List list = listA;
            int i3 = 0;
            if (list == null || list.isEmpty()) {
                boolean zIsRealServiceData = episodeEntity.isRealServiceData();
                String play_info = episodeEntity.getPlay_info();
                Boolean boolValueOf = play_info != null ? Boolean.valueOf(play_info.length() > 0) : null;
                StringBuilder sbN = dv9.n(i2, "playUrl add failed decodeInfo nullOrEmpty, position=", ", chapter_id=", chapter_id, ", isForce=");
                sbN.append(z);
                sbN.append(", isRealServiceData=");
                sbN.append(zIsRealServiceData);
                sbN.append(", playInfo=");
                sbN.append(boolValueOf);
                rv.C("PlayDate", sbN.toString());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listA) {
                String playURL = ((PlayInfo) obj3).getPlayURL();
                if (playURL != null && !StringsKt.V(playURL)) {
                    arrayList.add(obj3);
                }
            }
            int size = arrayList.size();
            int i4 = 0;
            do {
                if (i4 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i4);
                    i4++;
                    multiBit = ((PlayInfo) obj).getMultiBit();
                }
            } while ((multiBit != null ? multiBit.intValue() : 0) < 1);
            PlayInfo playInfo = (PlayInfo) obj;
            if (playInfo == null && (playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList)) == null) {
                return;
            }
            if (this.W0 == null) {
                if (xxa.a.r().equals("1")) {
                    com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                    int iS = com.newleaf.app.android.victor.util.g.s();
                    this.W0 = Integer.valueOf(iS);
                    if (iS != 0) {
                        if (ofa.A(iS) && !ofa.w()) {
                            this.W0 = 720;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        List<PlayMapInfo> multiMap = playInfo.getMultiMap();
                        if (multiMap != null) {
                            Iterator<T> it = multiMap.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(Integer.valueOf(((PlayMapInfo) it.next()).getDpi()));
                            }
                        }
                        List listH0 = CollectionsKt.h0(arrayList2);
                        if (!listH0.isEmpty()) {
                            List list2 = listH0;
                            if (!CollectionsKt.H(list2, this.W0)) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : list2) {
                                    int iIntValue = ((Number) obj4).intValue();
                                    Integer num = this.W0;
                                    if (iIntValue < (num != null ? num.intValue() : 0)) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                Integer num2 = (Integer) CollectionsKt.X(arrayList3);
                                if (num2 == null) {
                                    num2 = (Integer) CollectionsKt.firstOrNull(listH0);
                                }
                                this.W0 = num2;
                            }
                        }
                    }
                } else {
                    this.W0 = 0;
                }
            }
            int size2 = arrayList.size();
            do {
                if (i3 >= size2) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = arrayList.get(i3);
                    i3++;
                }
            } while (!Intrinsics.b(((PlayInfo) obj2).getEncode(), "H264"));
            PlayInfo playInfo2 = (PlayInfo) obj2;
            if (playInfo2 != null) {
                playInfo.setBackupInfo(new BackupInfo(playInfo2.getPlayURL(), new UrlTypeInfo[]{f6c.w(playInfo), f6c.w(playInfo2)}));
            }
            f6c.P(playInfo, U());
            bVar.b(chapter_id, playInfo);
            bVar.a(i2, playInfo);
            if (this.X0 == null) {
                PlayMapInfo currentMapInfo = playInfo.getCurrentMapInfo();
                Integer numValueOf = currentMapInfo != null ? Integer.valueOf(currentMapInfo.getDpi()) : null;
                this.X0 = numValueOf;
                rv.S("PlayDate", "[LoadData] videoMode curVideoType=" + this.W0 + ",curAutoQuality=" + numValueOf);
            }
            ps7 ps7Var = this.v1;
            if (StringsKt.V(ps7Var.s)) {
                String playURL2 = playInfo.getPlayURL();
                if (playURL2 == null) {
                    playURL2 = "";
                }
                String strK0 = StringsKt.k0(playURL2, "//", "");
                ps7Var.s = StringsKt.q0('.', strK0, strK0);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0032, code lost:
    
        if (r5.length() != 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u0(java.lang.Integer r12, java.lang.Integer r13) {
        /*
            r11 = this;
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r2 = 1
            if (r13 != 0) goto L9
            goto L10
        L9:
            int r3 = r13.intValue()
            if (r3 != r2) goto L10
            r0 = r2
        L10:
            mr6 r3 = r11.b
            r4 = 0
            if (r0 == 0) goto L38
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r5 = r11.F
            if (r5 != 0) goto L1a
            goto L34
        L1a:
            int r6 = r5.getIs_lock()
            if (r6 != r2) goto L34
            com.newleaf.app.android.victor.player.bean.AdvUnlockEntity r5 = r5.getAdvUnlock()
            if (r5 == 0) goto L2b
            java.lang.String r5 = r5.getAdvId()
            goto L2c
        L2b:
            r5 = r4
        L2c:
            if (r5 == 0) goto L34
            int r5 = r5.length()
            if (r5 != 0) goto L38
        L34:
            r3.setValue(r1)
            return
        L38:
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r5 = r11.F
            if (r5 == 0) goto L46
            com.newleaf.app.android.victor.player.bean.AdvUnlockEntity r5 = r5.getAdvUnlock()
            if (r5 == 0) goto L46
            java.lang.String r4 = r5.getAdvId()
        L46:
            r6 = r4
            if (r6 == 0) goto L4f
            int r4 = r6.length()
            if (r4 != 0) goto L51
        L4f:
            r9 = r11
            goto L65
        L51:
            jz7 r0 = new jz7
            r0.<init>(r11, r2)
            com.newleaf.app.android.victor.player.view.PlayerViewModel$reportAdFinish$2 r5 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$reportAdFinish$2
            r10 = 0
            r9 = r11
            r7 = r12
            r8 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            java.lang.String r11 = "/api/video/video-ad/apiFinish"
            r9.h(r11, r0, r5)
            return
        L65:
            r3.setValue(r1)
            if (r0 != 0) goto L6d
            r9.F()
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.h.u0(java.lang.Integer, java.lang.Integer):void");
    }

    public final void v(PlayInfo playInfo) {
        List<PlayMapInfo> multiMap;
        List<PlayMapInfo> multiMap2;
        if (playInfo != null) {
            ArrayList arrayList = this.V0;
            arrayList.clear();
            HashMap map = this.U0;
            map.clear();
            Integer multiBit = playInfo.getMultiBit();
            if ((multiBit != null ? multiBit.intValue() : 0) < 1 || (multiMap = playInfo.getMultiMap()) == null || multiMap.isEmpty() || (multiMap2 = playInfo.getMultiMap()) == null) {
                return;
            }
            for (PlayMapInfo playMapInfo : multiMap2) {
                map.put(Integer.valueOf(playMapInfo.getWidth()), Integer.valueOf(playMapInfo.getDpi()));
                arrayList.add(Float.valueOf(playMapInfo.getDpi()));
            }
        }
    }

    public final void v0() {
        PlayletEntity playletEntity = this.E;
        if (playletEntity == null || TextUtils.isEmpty(playletEntity.getBook_id()) || !Y()) {
            return;
        }
        Long l = (Long) this.o.getValue();
        ki1.C(hya.L(this), null, null, new PlayerViewModel$reportHeartbeat$1(this, l != null ? l.longValue() / 1000 : 0L, xxa.a.z(), null), 3);
    }

    public final boolean w(EpisodeEntity episodeEntity) {
        if (episodeEntity == null) {
            episodeEntity = this.F;
        }
        return episodeEntity != null && episodeEntity.getIs_lock() == 1 && episodeEntity.getPreviewTimeSec() > 0;
    }

    public final void w0(boolean z) {
        Set setT0;
        PlayletEntity playletEntity = this.E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        if (book_id == null) {
            book_id = "";
        }
        String str = book_id;
        long jZ = xxa.a.z();
        if (str.length() != 0 && Y()) {
            AtomicReference atomicReference = this.u;
            if (z) {
                Object obj = atomicReference.get();
                obj.getClass();
                setT0 = CollectionsKt.t0((Iterable) obj);
            } else {
                Object andSet = atomicReference.getAndSet(ConcurrentHashMap.newKeySet());
                andSet.getClass();
                setT0 = CollectionsKt.t0((Iterable) andSet);
            }
            Set set = setT0;
            if (set.isEmpty()) {
                return;
            }
            h(null, null, new PlayerViewModel$reportUserRead$1(this, str, set, z, jZ, null));
        }
    }

    public final void x() {
        LinkedHashSet linkedHashSet = this.z0;
        List listQ0 = CollectionsKt.q0(linkedHashSet);
        linkedHashSet.clear();
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            ((xh5) it.next()).h(null);
        }
    }

    public final void x0() {
        x();
        yt9 yt9Var = this.A0;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.A0 = null;
        this.B0 = "";
        this.C0++;
        this.D0 = -1;
    }

    public final ArrayList y(String str, List list) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        List<CacheBookEntity> listQueryByBookId = CacheBookRepository.INSTANCE.getInstance().queryByBookId(str);
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            CatalogBean catalogBean = (CatalogBean) it.next();
            if (catalogBean.is_lock() == 1) {
                break;
            }
            EpisodeEntity episodeEntityF = c94.F(catalogBean, str);
            EpisodeEntity episodeEntityK = K();
            if (Intrinsics.b(catalogBean.getChapter_id(), episodeEntityK != null ? episodeEntityK.getChapter_id() : null)) {
                episodeEntityF = episodeEntityK.copyEntity();
            }
            if (episodeEntityF.getStartPlayDuration() == 0) {
                for (Object obj2 : listQueryByBookId) {
                    if (Intrinsics.b(((CacheBookEntity) obj2).chapterId, episodeEntityF.getChapter_id())) {
                        obj = obj2;
                        break;
                    }
                }
                CacheBookEntity cacheBookEntity = (CacheBookEntity) obj;
                episodeEntityF.setStartPlayDuration(cacheBookEntity != null ? (int) cacheBookEntity.playedTime : 0);
            }
            arrayList.add(episodeEntityF);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (Object obj3 : list2) {
            if (((CatalogBean) obj3).is_lock() == 1) {
                obj = obj3;
                break;
            }
        }
        CatalogBean catalogBean2 = (CatalogBean) obj;
        if (catalogBean2 != null) {
            arrayList2.add(c94.F(catalogBean2, str));
        }
        return arrayList2;
    }

    public final void y0(EpisodeEntity episodeEntity) {
        this.F = episodeEntity;
        yt9 yt9Var = com.newleaf.app.android.victor.common.e.a;
        com.newleaf.app.android.victor.common.e.e = episodeEntity;
        if (episodeEntity != null) {
            lt8.a.f2314i = new ix1(episodeEntity.getSerial_number(), episodeEntity.getBook_id(), episodeEntity.getChapter_id(), episodeEntity.getT_book_id(), "", this.R0);
        }
    }

    public final void z() {
        if (xxa.a.F() == 2) {
            J(null, null);
        }
    }

    public final int z0(EpisodeEntity episodeEntity, String str) {
        boolean zEquals = str.equals("reset");
        ArrayList arrayList = this.a1;
        if (zEquals) {
            this.Z0 = null;
            arrayList.clear();
            rv.C("PlayDate", "[Subtitle] reset source=".concat(str));
            return -1;
        }
        if (this.Z0 == null) {
            List<String> vtt_lang = episodeEntity != null ? episodeEntity.getVtt_lang() : null;
            List<String> list = vtt_lang;
            if (list != null && !list.isEmpty()) {
                arrayList.clear();
                arrayList.addAll(list);
                String subtitleLanguage = episodeEntity.getSubtitleLanguage();
                this.Z0 = subtitleLanguage;
                if (subtitleLanguage == null || subtitleLanguage.length() == 0) {
                    this.Z0 = vtt_lang.get(0);
                }
                rv.S("PlayDate", "[Subtitle] applied source=" + str + ",showList=" + arrayList + ",cur=" + this.Z0 + ",history=" + episodeEntity.getSubtitleLanguage());
                return 0;
            }
            rv.C("PlayDate", "[Subtitle] invalid source=" + str + ",vttLang=null");
        }
        return -1;
    }
}
