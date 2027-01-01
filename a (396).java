package com.newleaf.app.android.victor.hall.foryou.manage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.aliyun.loader.MediaLoaderV2;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.WatchFullInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.ForyouCacheEntity;
import com.newleaf.app.android.victor.database.ForyouCacheRepository;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.foryou.adapter.BaseForYouVideoListAdapter$NotifyType;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.view.RecyclerViewAtForYou;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.PreloadResult;
import com.newleaf.app.android.victor.player.view.PagerLayoutWithCacheManager;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.cd1;
import defpackage.cq4;
import defpackage.deb;
import defpackage.dv9;
import defpackage.e5b;
import defpackage.ei1;
import defpackage.f6c;
import defpackage.goa;
import defpackage.h63;
import defpackage.he0;
import defpackage.hw3;
import defpackage.j8c;
import defpackage.je0;
import defpackage.ji1;
import defpackage.js1;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.lw3;
import defpackage.mr6;
import defpackage.nk2;
import defpackage.oq8;
import defpackage.p57;
import defpackage.pq8;
import defpackage.ps7;
import defpackage.ql4;
import defpackage.qr5;
import defpackage.qw3;
import defpackage.qy9;
import defpackage.rf5;
import defpackage.rv;
import defpackage.rw3;
import defpackage.sw3;
import defpackage.u36;
import defpackage.wd0;
import defpackage.wi;
import defpackage.z69;
import io.bidmachine.protobuf.EventTypeExtended;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends he0 implements cq4 {
    public static final List O = kotlin.collections.a.b(1);
    public static final List P = cd1.i(2, 3, 4);
    public static long Q;
    public int A;
    public long B;
    public Integer C;
    public final LinkedHashMap D;
    public int E;
    public List F;
    public int G;
    public String H;
    public Integer I;
    public final LinkedHashSet J;
    public final AtomicBoolean K;
    public volatile boolean L;
    public volatile boolean M;
    public final sw3 N;
    public final com.newleaf.app.android.victor.hall.foryou.viewmodel.a k;
    public Lifecycle$Event l;
    public int m;
    public int n;
    public int o;
    public PagerLayoutWithCacheManager p;
    public e5b q;
    public boolean r;
    public boolean s;
    public boolean t;
    public final Handler u;
    public final lw3 v;
    public final LoadFailView w;
    public final AtomicBoolean x;
    public final c y;
    public oq8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ForYouNewFragment forYouNewFragment, RecyclerViewAtForYou recyclerViewAtForYou, qr5 qr5Var, f fVar, com.newleaf.app.android.victor.hall.foryou.viewmodel.a aVar) {
        ObservableArrayList observableArrayList;
        super(forYouNewFragment, recyclerViewAtForYou, qr5Var, fVar);
        recyclerViewAtForYou.getClass();
        qr5Var.getClass();
        this.k = aVar;
        this.l = Lifecycle$Event.ON_ANY;
        this.n = -1;
        this.o = -1;
        this.u = new Handler(Looper.getMainLooper());
        this.v = new lw3(this, 1);
        FragmentActivity fragmentActivityRequireActivity = forYouNewFragment.requireActivity();
        fragmentActivityRequireActivity.getClass();
        LoadFailView loadFailView = new LoadFailView(fragmentActivityRequireActivity, null, true, 2, null);
        loadFailView.setId(R.id.for_you_loading_view_id);
        this.w = loadFailView;
        int i2 = 0;
        this.x = new AtomicBoolean(false);
        this.y = new c("for_you");
        this.A = -1;
        this.B = Long.MAX_VALUE;
        this.D = new LinkedHashMap();
        this.F = EmptyList.INSTANCE;
        this.G = -1;
        this.J = new LinkedHashSet();
        this.K = new AtomicBoolean(false);
        sw3 sw3Var = new sw3(this, 0);
        this.N = sw3Var;
        q("init");
        v layoutManager = recyclerViewAtForYou.getLayoutManager();
        this.p = layoutManager instanceof PagerLayoutWithCacheManager ? (PagerLayoutWithCacheManager) layoutManager : null;
        q adapter = recyclerViewAtForYou.getAdapter();
        e5b e5bVar = adapter instanceof e5b ? (e5b) adapter : null;
        this.q = e5bVar;
        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = this.p;
        if (pagerLayoutWithCacheManager != null) {
            pagerLayoutWithCacheManager.b = new rw3(this);
        }
        if (e5bVar != null && (observableArrayList = e5bVar.j) != null) {
            observableArrayList.addOnListChangedCallback(sw3Var);
        }
        ps7 ps7Var = fVar.p;
        ps7Var.l = true;
        ps7Var.m = 10001;
        qr5Var.a(new qw3(i2, this, fVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(a aVar, ObservableArrayList observableArrayList, int i2, int i3) {
        int i4 = i3 + i2;
        while (i2 < i4) {
            PlayInfo playInfo = ((HallBookBean) observableArrayList.get(i2)).getPlayInfo();
            if (playInfo != null) {
                f6c.P(playInfo, null);
                aVar.d.r.a(i2, playInfo);
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(a aVar, ObservableArrayList observableArrayList) {
        HallBookBean hallBookBean;
        PlayInfo playInfo;
        String playURL;
        aVar.M = false;
        aVar.e(0);
        aVar.d.q.a();
        aVar.d.r.f();
        aVar.q("resetList");
        aVar.J.clear();
        aVar.o = Integer.MIN_VALUE;
        e5b e5bVar = aVar.q;
        if (!(e5bVar instanceof e5b)) {
            e5bVar = null;
        }
        if (e5bVar != null) {
            e5bVar.o = -2;
            e5bVar.p = false;
        }
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            PlayInfo playInfo2 = ((HallBookBean) t).getPlayInfo();
            if (playInfo2 != null) {
                f6c.P(playInfo2, null);
                aVar.d.r.a(i2, playInfo2);
            }
            i2 = i4;
        }
        if (!StringsKt.V(aVar.d.p.s) || (hallBookBean = (HallBookBean) CollectionsKt.R(0, observableArrayList)) == null || (playInfo = hallBookBean.getPlayInfo()) == null || (playURL = playInfo.getPlayURL()) == null) {
            return;
        }
        ps7 ps7Var = aVar.d.p;
        ps7Var.getClass();
        String strK0 = StringsKt.k0(playURL, "//", "");
        ps7Var.s = StringsKt.q0('.', strK0, strK0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    public static String h(HallBookBean hallBookBean, int i2, int i3) {
        String str;
        String id;
        String string;
        SeriesCombineInfo playList = hallBookBean.getPlayList();
        if (playList == null || (id = playList.getId()) == null || (string = StringsKt.x0(id).toString()) == null) {
            str = "-1";
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                str = "-1";
            } else {
                str = string;
            }
        }
        return ji1.l("-1", "-1", "-1", 1, str, false, i2, i3);
    }

    public static int r(HallBookBean hallBookBean) {
        int forYouPlayReportShelfId = hallBookBean.getForYouPlayReportShelfId();
        Integer numValueOf = Integer.valueOf(forYouPlayReportShelfId);
        if (forYouPlayReportShelfId <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 10001;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0297  */
    public final void A(int i2, MovePlayer movePlayer) {
        String id;
        int dpi;
        Integer numValueOf;
        oq8 oq8Var;
        oq8 oq8Var2;
        oq8 oq8Var3;
        Integer multiBit;
        oq8 oq8Var4;
        int iE;
        movePlayer.getClass();
        f fVar = this.d;
        ps7 ps7Var = fVar.p;
        rv.S("PlayForYou", "startPlay b sessionId=" + fVar.u + ",mLastPosition=" + this.m + ",mCurPosition=" + i2);
        HallBookBean hallBookBeanF = f(i2);
        if (hallBookBeanF == null) {
            rv.C("PlayForYou", "startPlayer current item null position=" + i2);
            return;
        }
        this.m = i2;
        int item_type = hallBookBeanF.getItem_type();
        lw3 lw3Var = this.v;
        Handler handler = this.u;
        if (item_type == 9) {
            fVar.t = i2;
            this.A = 7;
            handler.removeCallbacks(lw3Var);
            rv.S("PlayForYou", "startPlayer skip preference card position=" + i2 + ",itemType=" + hallBookBeanF.getItem_type());
            return;
        }
        je0 je0VarG = g();
        if (je0VarG == null) {
            rv.C("PlayForYou", "startPlayer getCurrentViewHolder() returned null " + i2);
            return;
        }
        wi wiVar = je0VarG.e;
        if (this.l != Lifecycle$Event.ON_RESUME) {
            rv.C("PlayForYou", "startPlay error in ON_RESUME");
            return;
        }
        fVar.t = i2;
        je0VarG.n();
        if (!this.e) {
            HashMap map = nk2.a;
            if (!nk2.a(TabType.FOR_YOU).e) {
                if (wiVar != null ? wiVar.z : false) {
                    if (wiVar != null) {
                        wiVar.y(0L, MovePlayer.MOVE_TO);
                    }
                    rv.C("PlayForYou", "startPlayer with already starting " + i2 + " " + je0VarG.d());
                    return;
                }
                ps7Var.v = je0VarG.d();
                if (wiVar != null) {
                    wiVar.y(0L, MovePlayer.MOVE_TO);
                }
                handler.removeCallbacks(lw3Var);
                handler.postDelayed(lw3Var, 800L);
                this.r = false;
                ps7Var.j();
                HallBookBean hallBookBeanF2 = f(this.m);
                if (hallBookBeanF2 != null) {
                    if (hallBookBeanF2.getVideo_type() != 5) {
                        ForyouCacheEntity foryouCacheEntity = new ForyouCacheEntity();
                        String video_id = hallBookBeanF2.getVideo_id();
                        if (video_id == null) {
                            video_id = "";
                        }
                        foryouCacheEntity.videoId = video_id;
                        foryouCacheEntity.showTime = System.currentTimeMillis() / 1000;
                        ForyouCacheRepository.INSTANCE.getInstance().insert(foryouCacheEntity);
                    }
                    j8c j8cVarI = i(this.m);
                    if (j8cVarI != null) {
                        rf5 rf5Var = (rf5) j8cVarI.b;
                        ConstraintLayout constraintLayout = rf5Var != null ? rf5Var.q.u : null;
                        if (constraintLayout != null) {
                            constraintLayout.setVisibility(0);
                        }
                        AdvertPopBean advert_pop = hallBookBeanF2.getAdvert_pop();
                        if (advert_pop != null) {
                            FrameLayout frameLayout = rf5Var != null ? rf5Var.v : null;
                            if (frameLayout != null) {
                                AdvertPopBean advert_pop2 = hallBookBeanF2.getAdvert_pop();
                                if (rf5Var != null) {
                                    View view = ((com.newleaf.app.android.victor.hall.foryou.adapterMul.a) j8cVarI.a).q().j;
                                    int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
                                    iE = measuredHeight == 0 ? goa.e(140.0f) : measuredHeight + goa.e(76.0f);
                                } else {
                                    iE = 0;
                                }
                                this.y.b(frameLayout, advert_pop2, iE, new h63(6, j8cVarI, this), new wd0(j8cVarI, advert_pop, this, hallBookBeanF2));
                            }
                        }
                    }
                    int i3 = this.m;
                    long j = fVar.u;
                    List<String> vtt_lang = hallBookBeanF2.getVtt_lang();
                    String str = vtt_lang != null ? (String) CollectionsKt.R(0, vtt_lang) : null;
                    String book_id = hallBookBeanF2.getBook_id();
                    String chapter_id = hallBookBeanF2.getChapter_id();
                    int serial_number = hallBookBeanF2.getSerial_number();
                    StringBuilder sb = new StringBuilder("start su=");
                    sb.append(i3);
                    sb.append(",sessionId=");
                    sb.append(j);
                    dv9.x(sb, ",vttLang=", str, ",book_id=", book_id);
                    sb.append(",chapId=");
                    sb.append(chapter_id);
                    sb.append(",serialId=");
                    sb.append(serial_number);
                    rv.S("PlayForYou", sb.toString());
                }
                boolean z = false;
                this.x.set(false);
                Long lValueOf = (wiVar == null || (oq8Var4 = wiVar.m) == null) ? null : Long.valueOf(oq8Var4.a);
                long jLongValue = lValueOf != null ? lValueOf.longValue() : 1000000002L;
                fVar.u = jLongValue;
                ps7Var.B = jLongValue;
                if (jLongValue < 0) {
                    rv.C("PlayForYou", "startPlayer getChapSessionId() returned invalid value " + i2 + " " + jLongValue);
                    return;
                }
                HallBookBean hallBookBeanF3 = f(this.m);
                if (hallBookBeanF3 != null) {
                    ps7Var.o(this.m, this.n);
                    ps7Var.o = hallBookBeanF3.getStartPlayPosition();
                    if (!ps7Var.x) {
                        String t_book_id = hallBookBeanF3.getT_book_id();
                        Lazy lazy = qy9.a;
                        String str2 = t_book_id == null ? "" : t_book_id;
                        String chapter_id2 = hallBookBeanF3.getChapter_id();
                        String str3 = chapter_id2 == null ? "" : chapter_id2;
                        int i4 = this.m;
                        long j2 = fVar.u;
                        ps7 ps7Var2 = fVar.p;
                        PlayInfo playInfo = hallBookBeanF3.getPlayInfo();
                        if (((playInfo == null || (multiBit = playInfo.getMultiBit()) == null) ? 0 : multiBit.intValue()) >= 1) {
                            PlayInfo playInfo2 = hallBookBeanF3.getPlayInfo();
                            if (playInfo2 != null) {
                                dpi = playInfo2.getMultiDpi();
                                numValueOf = Integer.valueOf(dpi);
                            } else {
                                numValueOf = null;
                            }
                        } else {
                            PlayInfo playInfo3 = hallBookBeanF3.getPlayInfo();
                            if (playInfo3 != null) {
                                dpi = playInfo3.getDpi();
                                numValueOf = Integer.valueOf(dpi);
                            } else {
                                numValueOf = null;
                            }
                        }
                        int screen_mode = hallBookBeanF3.getScreen_mode();
                        Integer numValueOf2 = (wiVar == null || (oq8Var3 = wiVar.m) == null) ? null : Integer.valueOf(oq8Var3.f3834i);
                        if (wiVar != null && (oq8Var2 = wiVar.m) != null) {
                            z = oq8Var2.y;
                        }
                        boolean z2 = z;
                        String str4 = (wiVar == null || (oq8Var = wiVar.m) == null) ? null : oq8Var.f3833h;
                        p57.s(str2, str3, i4, j2, 2, numValueOf, screen_mode, ps7Var2, numValueOf2, str4 == null ? "" : str4, null, z2, false, null, null, 29696);
                        ps7Var.x = true;
                    }
                }
                n("begin");
                HallBookBean hallBookBeanF4 = f(i2);
                if (hallBookBeanF4 == null || !hallBookBeanF4.getIsForYouPlayListCardCandidate()) {
                    return;
                }
                SeriesCombineInfo playList = hallBookBeanF4.getPlayList();
                String string = (playList == null || (id = playList.getId()) == null) ? null : StringsKt.x0(id).toString();
                String str5 = string == null ? "" : string;
                if (str5.length() == 0) {
                    return;
                }
                if (this.J.add(i2 + SubSlotAdStatusManager.SPLIT_S + str5)) {
                    SeriesCombineInfo playList2 = hallBookBeanF4.getPlayList();
                    ql4.K("show", 4, 0, 0, 10018, "for_you", str5, playList2 != null ? playList2.getAuditStatus() : -1, "main_play_scene", EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE, null);
                    return;
                }
                return;
            }
        }
        int iD = je0VarG.d();
        if (iD == 4 || iD == 5) {
            k("ForYouPlayerManage2.startPlayer.dialogShowing");
        }
        handler.removeCallbacks(lw3Var);
        HashMap map2 = nk2.a;
        rv.C("PlayForYou", "startPlay blocked by dialog hasDialogShowing=" + nk2.a(TabType.FOR_YOU).e);
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    @Override // defpackage.cq4
    public final void B(TextureView textureView, int i2, String str, oq8 oq8Var) {
        oq8 oq8Var2;
        int i3;
        int i4;
        String str2;
        Integer taskResult;
        Integer num;
        String str3;
        String str4;
        LottieAnimationView lottieAnimationViewR;
        str.getClass();
        oq8Var.getClass();
        this.d.p.e();
        this.u.removeCallbacks(this.v);
        j8c j8cVarI = i(this.m);
        if (j8cVarI != null && (lottieAnimationViewR = j8cVarI.r()) != null) {
            lottieAnimationViewR.d();
            lottieAnimationViewR.setVisibility(8);
        }
        j8c j8cVarI2 = i(i2);
        if (j8cVarI2 != null) {
            hw3 hw3Var = this.f2934h;
            if (hw3Var != null) {
                hw3Var.invoke(Integer.valueOf(i2));
            }
            ImageView imageViewQ = j8cVarI2.q();
            if (imageViewQ != null) {
                imageViewQ.setVisibility(8);
            }
        }
        AtomicBoolean atomicBoolean = this.K;
        if (atomicBoolean.compareAndSet(false, true)) {
            WeakReference weakReference = u36.a;
            if (!u36.b(2)) {
                atomicBoolean.set(false);
            }
        }
        this.z = oq8.a(oq8Var);
        HallBookBean hallBookBeanF = f(this.m);
        if (hallBookBeanF != null) {
            if (this.d.p.y) {
                oq8Var2 = oq8Var;
                i3 = 1;
                i4 = 2;
            } else {
                String t_book_id = hallBookBeanF.getT_book_id();
                Lazy lazy = qy9.a;
                if (t_book_id == null) {
                    t_book_id = "";
                }
                String chapter_id = hallBookBeanF.getChapter_id();
                if (chapter_id == null) {
                    chapter_id = "";
                    str3 = chapter_id;
                } else {
                    str3 = "";
                }
                int i5 = this.m;
                long j = this.d.u;
                hallBookBeanF.getDuration();
                ps7 ps7Var = this.d.p;
                oq8 oq8Var3 = this.z;
                Integer numValueOf = oq8Var3 != null ? Integer.valueOf(oq8Var3.f3834i) : null;
                oq8 oq8Var4 = this.z;
                if (oq8Var4 == null || (str4 = oq8Var4.f3833h) == null) {
                    str4 = str3;
                }
                i4 = 2;
                i3 = 1;
                oq8Var2 = oq8Var;
                p57.t(t_book_id, chapter_id, i5, j, 2, ps7Var, oq8Var2, numValueOf, str4, (PreloadResult) this.d.r.e.get(Integer.valueOf(this.m)), null, null, 6144);
                this.d.p.y = true;
            }
            this.B = ((hallBookBeanF.getDuration() * 2) / 3) * 1000;
        } else {
            oq8Var2 = oq8Var;
            i3 = 1;
            i4 = 2;
        }
        f fVar = this.d;
        rv.S("PlayForYou", "nextPreLoadAndPrepare po=" + this.m + ",ne=" + this.n);
        int i6 = this.n;
        if (i6 != this.m) {
            js1.q(i6, "prepare next=", "PlayForYou");
            c0 c0VarFindViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(this.n);
            je0 je0Var = c0VarFindViewHolderForAdapterPosition instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition : null;
            if (je0Var != null) {
                je0Var.h();
            }
        }
        if (pq8.d() && pq8.d()) {
            PreloadResult preloadResult = (PreloadResult) fVar.r.e.get(Integer.valueOf(this.m));
            if (preloadResult != null && (taskResult = preloadResult.getTaskResult()) != null) {
                int iIntValue = taskResult.intValue();
                if (cd1.i(Integer.valueOf(i3), -1, Integer.valueOf(i4)).contains(taskResult) && (this.G != this.m || !Intrinsics.b(this.H, preloadResult.getTaskID()) || (num = this.I) == null || num.intValue() != iIntValue)) {
                    this.G = this.m;
                    this.H = preloadResult.getTaskID();
                    this.I = taskResult;
                    if (iIntValue == -1) {
                        this.E = 0;
                        d("taskResult=" + iIntValue, O);
                    } else if (iIntValue == i3) {
                        int i7 = i4;
                        int i8 = this.E + i3;
                        this.E = i8;
                        if (i8 >= i7) {
                            d("success-streak=" + i8, P);
                        }
                    } else if (iIntValue == i4) {
                        this.E = 0;
                        d("taskResult=" + iIntValue, O);
                    }
                }
            }
        }
        fVar.r.j(this.m);
        int i9 = this.m;
        f fVar2 = this.d;
        if (fVar2.p.v == 3) {
            str2 = "preRender";
        } else {
            str2 = oq8Var2.o > 0 ? "preLoad" : "no";
        }
        long j2 = fVar2.u;
        boolean z = this.M;
        long j3 = oq8Var2.o;
        StringBuilder sbN = dv9.n(i9, "start cur=", ",msg=", str2, ",sid=");
        sbN.append(j2);
        sbN.append(" ***");
        sbN.append(z);
        sbN.append(" ");
        sbN.append(j3);
        rv.S("PlayForYou", sbN.toString());
    }

    @Override // defpackage.cq4
    public final void C(int i2, String str) {
        LottieAnimationView lottieAnimationViewR;
        str.getClass();
        this.d.p.c();
        j8c j8cVarI = i(this.m);
        if (j8cVarI == null || (lottieAnimationViewR = j8cVarI.r()) == null) {
            return;
        }
        lottieAnimationViewR.d();
        lottieAnimationViewR.setVisibility(8);
    }

    public final void D() {
        je0 je0VarG = g();
        if (je0VarG != null) {
            je0VarG.g("ForYouPlayerManage2.stopPlay");
        }
        this.L = false;
        dv9.s(this.d.u, "stopPlay su sessionId=", "PlayForYou");
    }

    public final void E(boolean z) {
        j8c j8cVarI = i(this.m);
        if (j8cVarI == null) {
            return;
        }
        rf5 rf5Var = (rf5) j8cVarI.b;
        ConstraintLayout constraintLayout = rf5Var != null ? rf5Var.u : null;
        if (constraintLayout == null) {
            return;
        }
        RelativeLayout relativeLayout = rf5Var != null ? rf5Var.y : null;
        if (relativeLayout == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.D;
        if (!z) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                ((View) entry.getKey()).setVisibility(((Number) entry.getValue()).intValue());
            }
            linkedHashMap.clear();
            return;
        }
        linkedHashMap.clear();
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            if (Intrinsics.b(childAt, relativeLayout)) {
                childAt.setVisibility(0);
            } else {
                linkedHashMap.put(childAt, Integer.valueOf(childAt.getVisibility()));
                childAt.setVisibility(4);
            }
        }
    }

    @Override // defpackage.cq4
    public final void F(int i2, long j, String str) {
        LottieAnimationView lottieAnimationViewR;
        str.getClass();
        ps7 ps7Var = this.d.p;
        ps7Var.b(i2);
        ps7Var.p(i2);
        j8c j8cVarI = i(this.m);
        if (j8cVarI == null || (lottieAnimationViewR = j8cVarI.r()) == null) {
            return;
        }
        lottieAnimationViewR.setVisibility(0);
        lottieAnimationViewR.i();
    }

    @Override // defpackage.cq4
    public final void G(String str, Long l, Long l2, int i2, Float f, boolean z, long j, int i3, int i4, oq8 oq8Var) {
        ps7 ps7Var;
        f fVar = this.d;
        ps7 ps7Var2 = fVar.p;
        str.getClass();
        oq8Var.getClass();
        HallBookBean hallBookBeanF = f(this.m);
        if (hallBookBeanF == null || ps7Var2.B != oq8Var.a) {
            return;
        }
        rv.S("PlayForYou", "onUnbind u=" + str + ",s=" + i2);
        if (ps7Var2.z) {
            ps7Var = ps7Var2;
        } else {
            String t_book_id = hallBookBeanF.getT_book_id();
            Lazy lazy = qy9.a;
            if (t_book_id == null) {
                t_book_id = "";
            }
            String chapter_id = hallBookBeanF.getChapter_id();
            p57.q(t_book_id, chapter_id != null ? chapter_id : "", this.m, fVar.u, 2, i4, Long.valueOf(hallBookBeanF.getDuration()), l, l2, fVar.p, oq8Var, Integer.valueOf(i2), f, Integer.valueOf(oq8Var.f3834i), oq8Var.f3833h, i3, null, null, 196608);
            ps7Var = ps7Var2;
            ps7Var.z = true;
        }
        ps7Var.l = false;
    }

    @Override // defpackage.cq4
    public final void H(int i2, String str, String str2, oq8 oq8Var) {
        str.getClass();
        str2.getClass();
        oq8Var.getClass();
        rv.C("PlayForYou", "onError : " + i2 + " - " + str);
        f fVar = this.d;
        ps7 ps7Var = fVar.p;
        if (ps7Var.A) {
            return;
        }
        ps7Var.A = true;
        try {
            HallBookBean hallBookBeanF = f(this.m);
            if (hallBookBeanF != null) {
                ps7Var.k = i2;
                String t_book_id = hallBookBeanF.getT_book_id();
                Lazy lazy = qy9.a;
                String str3 = "";
                if (t_book_id == null) {
                    t_book_id = "";
                }
                String chapter_id = hallBookBeanF.getChapter_id();
                if (chapter_id != null) {
                    str3 = chapter_id;
                }
                int i3 = this.m;
                long j = fVar.u;
                if (j <= 0) {
                    j = 1000000001;
                }
                long duration = hallBookBeanF.getDuration();
                p57.r(t_book_id, str3, i3, j, 2, String.valueOf(i2), str, Long.valueOf(duration), fVar.p, oq8Var, hallBookBeanF.getScreen_mode());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void I(int i2) {
        ImageView imageViewQ;
        ImageView imageViewQ2;
        j8c j8cVarI = i(this.m);
        if (j8cVarI != null) {
            LoadFailView loadFailView = this.w;
            if (i2 == 6 || i2 == 7) {
                if (loadFailView.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() != LoadFailView.Status.NONE || (imageViewQ = j8cVarI.q()) == null) {
                    return;
                }
                imageViewQ.setVisibility(0);
                return;
            }
            if (i2 != 9 && i2 != 10) {
                ImageView imageViewQ3 = j8cVarI.q();
                if (imageViewQ3 != null) {
                    imageViewQ3.setVisibility(8);
                    return;
                }
                return;
            }
            if (loadFailView.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == LoadFailView.Status.NONE && (imageViewQ2 = j8cVarI.q()) != null) {
                imageViewQ2.setVisibility(0);
            }
            rf5 rf5Var = (rf5) j8cVarI.b;
            ImageView imageView = rf5Var != null ? rf5Var.s : null;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
    }

    @Override // defpackage.cq4
    public final void K(String str) {
        str.getClass();
        if (!j(str)) {
            rv.S("PlayForYou", "*** onPrepared=su back  ".concat(str));
        } else {
            rv.S("PlayForYou", "*** onPrepared=su start ".concat(str));
            A(this.m, MovePlayer.MOVE_TO);
        }
    }

    @Override // defpackage.cq4
    public final void L(String str) {
        str.getClass();
        boolean zJ = j(str);
        int i2 = this.m;
        if (!zJ) {
            rv.S("PlayForYou", "videoStartRendering back: " + i2 + "," + str);
            return;
        }
        js1.q(i2, "videoStartRendering: ", "PlayForYou");
        if (this.l == Lifecycle$Event.ON_RESUME) {
            HashMap map = nk2.a;
            if (!nk2.a(TabType.FOR_YOU).e) {
                return;
            }
        }
        k("ForYouPlayerManage2.videoStartRendering.lifecycleOrDialog");
    }

    @Override // defpackage.cq4
    public final void N(InfoBean infoBean, String str) {
        StartPlay start_play;
        String play_info;
        AdvertPopBean advert_pop;
        f fVar = this.d;
        mr6 mr6Var = fVar.s;
        str.getClass();
        if (j(str) && infoBean.getCode() == InfoCode.CurrentPosition) {
            long extraValue = infoBean.getExtraValue();
            Q = extraValue;
            hw3 hw3Var = this.f2935i;
            if (hw3Var != null) {
                hw3Var.invoke(Long.valueOf(extraValue));
            }
            HallBookBean hallBookBeanF = f(this.m);
            RecyclerView recyclerView = this.b;
            if (hallBookBeanF != null) {
                AdvertPopBean advert_pop2 = hallBookBeanF.getAdvert_pop();
                long pop_up_second = ((long) (advert_pop2 != null ? advert_pop2.getPop_up_second() : -1)) * 1000;
                if (pop_up_second < 0) {
                    k kVar = k.k;
                    WatchFullInfo foryou_player_guide_switch = kVar.r().getForyou_player_guide_switch();
                    if (foryou_player_guide_switch != null && foryou_player_guide_switch.getEnable() && hallBookBeanF.getVideo_type() != 5 && hallBookBeanF.getPlayedTime() > 0) {
                        long j = Q;
                        WatchFullInfo foryou_player_guide_switch2 = kVar.r().getForyou_player_guide_switch();
                        foryou_player_guide_switch2.getClass();
                        if (j > foryou_player_guide_switch2.getWatch_full_seconds() * 1000 && !hallBookBeanF.isShowDrama()) {
                            hallBookBeanF.setShowDrama(true);
                            q adapter = recyclerView.getAdapter();
                            adapter.getClass();
                            ((e5b) adapter).notifyItemChanged(this.m, BaseForYouVideoListAdapter$NotifyType.SHOW_DRAMA);
                            lt8.a.o1(Integer.valueOf(hallBookBeanF.getSerial_number()), hallBookBeanF.getBook_id(), hallBookBeanF.getChapter_id(), "show");
                        }
                    }
                } else if (Q >= pop_up_second && this.x.compareAndSet(false, true) && (advert_pop = hallBookBeanF.getAdvert_pop()) != null) {
                    this.y.c(advert_pop, hallBookBeanF.getChapter_id(), new kp2(this, 26));
                }
                hallBookBeanF.setPlayedTime(Q);
            }
            long extraValue2 = infoBean.getExtraValue();
            Number number = (Long) mr6Var.getValue();
            if (number == null) {
                number = 0;
            }
            if (!(number instanceof Long) || extraValue2 != number.longValue()) {
                c0 c0VarFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(this.m);
                if (c0VarFindViewHolderForLayoutPosition instanceof com.newleaf.app.android.victor.hall.foryou.adapterMul.a) {
                    com.newleaf.app.android.victor.hall.foryou.adapterMul.a aVar = (com.newleaf.app.android.victor.hall.foryou.adapterMul.a) c0VarFindViewHolderForLayoutPosition;
                    if (!aVar.s) {
                        aVar.m.w.setProgress((int) (extraValue2 / 1000));
                    }
                }
                mr6Var.setValue(Long.valueOf(extraValue2));
            }
            if (Q >= this.B) {
                this.B = Long.MAX_VALUE;
                HallBookBean hallBookBean = (HallBookBean) CollectionsKt.R(this.m, fVar.f2054i);
                if (hallBookBean == null || (start_play = hallBookBean.getStart_play()) == null || (play_info = start_play.getPlay_info()) == null) {
                    return;
                }
                MediaLoaderV2 mediaLoaderV2 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                com.newleaf.app.android.victor.player.realPlayer.a.c(hallBookBean.getChapter_id(), play_info);
            }
        }
    }

    @Override // defpackage.cq4
    public final void a(int i2, String str) {
        str.getClass();
        if (i2 == this.m) {
            js1.q(i2, "cur po=", "PlayForYou");
        } else {
            this.n = i2;
            js1.q(i2, "next po=", "PlayForYou");
        }
    }

    public final void d(String str, List list) {
        if (Intrinsics.b(this.F, list)) {
            return;
        }
        this.F = list;
        com.newleaf.app.android.victor.player.realPlayer.b bVar = this.d.r;
        bVar.getClass();
        list.getClass();
        if (!list.isEmpty()) {
            bVar.f = list;
        }
        rv.S("PlayForYou", "dynamic preload window change to=" + list + ", reason=" + str);
    }

    public final void e(int i2) {
        je0 je0Var;
        int i3;
        ei1 ei1Var = this.d.q;
        RecyclerView recyclerView = this.b;
        if (i2 != 0) {
            if (i2 != 1 || (i3 = this.n) == this.m || i3 == -1) {
                return;
            }
            c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i3);
            je0Var = c0VarFindViewHolderForAdapterPosition instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition : null;
            if (je0Var != null) {
                je0Var.m(ei1Var);
                return;
            }
            return;
        }
        c0 c0VarFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(this.m);
        je0 je0Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition2 : null;
        if (je0Var2 != null) {
            je0Var2.m(ei1Var);
        }
        int i4 = this.n;
        if (i4 == this.m || i4 == -1) {
            return;
        }
        c0 c0VarFindViewHolderForAdapterPosition3 = recyclerView.findViewHolderForAdapterPosition(i4);
        je0Var = c0VarFindViewHolderForAdapterPosition3 instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition3 : null;
        if (je0Var != null) {
            je0Var.m(ei1Var);
        }
    }

    public final HallBookBean f(int i2) {
        ObservableArrayList observableArrayList;
        e5b e5bVar = this.q;
        if (e5bVar == null || (observableArrayList = e5bVar.j) == null) {
            return null;
        }
        return (HallBookBean) CollectionsKt.R(i2, observableArrayList);
    }

    public final je0 g() {
        int i2 = this.m;
        RecyclerView recyclerView = this.b;
        c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
        if (c0VarFindViewHolderForAdapterPosition == null) {
            PagerLayoutWithCacheManager pagerLayoutWithCacheManager = this.p;
            Integer numValueOf = pagerLayoutWithCacheManager != null ? Integer.valueOf(pagerLayoutWithCacheManager.findFirstVisibleItemPosition()) : null;
            c0VarFindViewHolderForAdapterPosition = numValueOf != null ? recyclerView.findViewHolderForLayoutPosition(numValueOf.intValue()) : null;
        }
        if (c0VarFindViewHolderForAdapterPosition instanceof je0) {
            return (je0) c0VarFindViewHolderForAdapterPosition;
        }
        return null;
    }

    public final j8c i(int i2) {
        c0 c0VarFindViewHolderForLayoutPosition = this.b.findViewHolderForLayoutPosition(i2);
        if (!(c0VarFindViewHolderForLayoutPosition instanceof com.newleaf.app.android.victor.hall.foryou.adapterMul.a)) {
            return null;
        }
        com.newleaf.app.android.victor.hall.foryou.adapterMul.a aVar = (com.newleaf.app.android.victor.hall.foryou.adapterMul.a) c0VarFindViewHolderForLayoutPosition;
        j8c j8cVar = new j8c();
        j8cVar.a = aVar;
        j8cVar.b = aVar.d;
        return j8cVar;
    }

    public final boolean j(String str) {
        HallBookBean hallBookBean = (HallBookBean) CollectionsKt.R(this.m, this.d.f2054i);
        return Intrinsics.b(str, hallBookBean != null ? hallBookBean.getForYouEntityUUID(this.m) : null);
    }

    public final void k(String str) {
        rv.S("PlayForYou", "pausePlay source=" + str + " sessionId=" + this.d.u);
        je0 je0VarG = g();
        if (je0VarG != null) {
            je0VarG.g(str);
            o("pause_on");
            I(je0VarG.d());
        }
        this.r = false;
    }

    public final void m(int i2, String str) {
        HallBookBean hallBookBeanF = f(this.m);
        if (hallBookBeanF != null) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String strD = ji1.D(hallBookBeanF);
            String book_id = hallBookBeanF.getBook_id();
            String str2 = book_id == null ? "" : book_id;
            String chapter_id = hallBookBeanF.getChapter_id();
            String str3 = chapter_id == null ? "" : chapter_id;
            int serial_number = hallBookBeanF.getSerial_number();
            String video_id = hallBookBeanF.getVideo_id();
            String str4 = video_id == null ? "" : video_id;
            int video_type = hallBookBeanF.getVideo_type();
            AdvertPopBean advert_pop = hallBookBeanF.getAdvert_pop();
            com.newleaf.app.android.victor.report.kissreport.c.w(cVar, str, "main_play_scene", "for_you", strD, str2, str3, serial_number, str4, video_type, advert_pop != null ? advert_pop.getPop_up_second() : 0, i2, 0, null, null, null, null, null, null, this.a, 260096);
        }
    }

    public final void n(String str) {
        String str2;
        ObservableArrayList observableArrayList;
        ObservableArrayList observableArrayList2;
        f fVar = this.d;
        ps7 ps7Var = fVar.p;
        HallBookBean hallBookBeanF = f(this.m);
        if (hallBookBeanF != null) {
            if (str.equals("pause_off")) {
                ps7Var.m();
            }
            int iR = r(hallBookBeanF);
            long j = Q;
            if (str.equals("begin")) {
                j = ps7Var.o;
            }
            float duration = ((j / 1000.0f) * 100.0f) / hallBookBeanF.getDuration();
            float f = duration <= 100.0f ? duration : 100.0f;
            ps7Var.w = true;
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            com.newleaf.app.android.victor.hall.foryou.viewmodel.a aVar = this.k;
            if (aVar == null || (str2 = aVar.f) == null) {
                str2 = "";
            }
            String book_id = hallBookBeanF.getBook_id();
            Lazy lazy = qy9.a;
            if (book_id == null) {
                book_id = "";
            }
            String chapter_id = hallBookBeanF.getChapter_id();
            if (chapter_id == null) {
                chapter_id = "";
            }
            int serial_number = hallBookBeanF.getSerial_number();
            long j2 = j;
            String str3 = book_id;
            String str4 = chapter_id;
            long duration2 = hallBookBeanF.getDuration();
            String video_id = hallBookBeanF.getVideo_id();
            if (video_id == null) {
                video_id = "";
            }
            int i2 = (int) f;
            int video_type = hallBookBeanF.getVideo_type();
            String t_book_id = hallBookBeanF.getT_book_id();
            String str5 = t_book_id != null ? t_book_id : "";
            int i3 = this.m;
            e5b e5bVar = this.q;
            int size = 0;
            String strH = h(hallBookBeanF, r(hallBookBeanF), i3 == ((e5bVar == null || (observableArrayList2 = e5bVar.j) == null) ? 0 : observableArrayList2.size()) + (-1) ? -1 : this.m + 1);
            boolean z = hallBookBeanF.getBook_type() == 2;
            int i4 = this.m;
            e5b e5bVar2 = this.q;
            if (e5bVar2 != null && (observableArrayList = e5bVar2.j) != null) {
                size = observableArrayList.size();
            }
            com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_start", "main_play_scene", "for_you", str2, str3, str4, serial_number, 0L, 1, duration2, video_id, str, i2, iR, video_type, str5, i4 != size + (-1) ? this.m + 1 : -1, hallBookBeanF.getVideo_level(), null, null, strH, null, null, null, z, null, 0L, null, null, null, hallBookBeanF.getRecall_level(), hallBookBeanF.getRank_level(), null, 0, null, null, null, null, String.valueOf(fVar.u), hallBookBeanF.getReport(), null, null, 0, Long.valueOf(j2 / 1000), 0, 0, 0, null, ps7Var.i(), null, 2111569920, 388734);
        }
    }

    public final void o(String str) {
        String str2;
        ObservableArrayList observableArrayList;
        ObservableArrayList observableArrayList2;
        f fVar = this.d;
        ps7 ps7Var = fVar.p;
        HallBookBean hallBookBeanF = f(this.m);
        if (hallBookBeanF == null || !ps7Var.w) {
            return;
        }
        int iR = r(hallBookBeanF);
        long j = Q;
        float duration = ((j / 1000.0f) * 100.0f) / hallBookBeanF.getDuration();
        float f = duration <= 100.0f ? duration : 100.0f;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        com.newleaf.app.android.victor.hall.foryou.viewmodel.a aVar = this.k;
        if (aVar == null || (str2 = aVar.f) == null) {
            str2 = "";
        }
        String book_id = hallBookBeanF.getBook_id();
        Lazy lazy = qy9.a;
        if (book_id == null) {
            book_id = "";
        }
        String chapter_id = hallBookBeanF.getChapter_id();
        if (chapter_id == null) {
            chapter_id = "";
        }
        int serial_number = hallBookBeanF.getSerial_number();
        long jH = ps7Var.h(Long.MAX_VALUE);
        long duration2 = hallBookBeanF.getDuration();
        String video_id = hallBookBeanF.getVideo_id();
        String str3 = video_id == null ? "" : video_id;
        int i2 = (int) f;
        int video_type = hallBookBeanF.getVideo_type();
        String t_book_id = hallBookBeanF.getT_book_id();
        String str4 = t_book_id == null ? "" : t_book_id;
        int i3 = this.m;
        e5b e5bVar = this.q;
        String strH = h(hallBookBeanF, r(hallBookBeanF), i3 == ((e5bVar == null || (observableArrayList2 = e5bVar.j) == null) ? 0 : observableArrayList2.size()) + (-1) ? -1 : this.m + 1);
        boolean z = hallBookBeanF.getBook_type() == 2;
        int i4 = this.m;
        e5b e5bVar2 = this.q;
        com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_end", "main_play_scene", "for_you", str2, book_id, chapter_id, serial_number, jH, 1, duration2, str3, str, i2, iR, video_type, str4, i4 != ((e5bVar2 == null || (observableArrayList = e5bVar2.j) == null) ? 0 : observableArrayList.size()) + (-1) ? this.m + 1 : -1, hallBookBeanF.getVideo_level(), null, null, strH, null, null, null, z, null, 0L, null, null, null, hallBookBeanF.getRecall_level(), hallBookBeanF.getRank_level(), null, 0, null, null, null, null, String.valueOf(fVar.u), hallBookBeanF.getReport(), null, null, 0, Long.valueOf(j / 1000), 0, 0, 0, null, ps7Var.i(), null, 2111569920, 388734);
        ps7Var.w = false;
    }

    @Override // defpackage.cq4
    public final void p(Bitmap bitmap, String str) {
        bitmap.getClass();
        str.getClass();
        c0 c0VarFindViewHolderForLayoutPosition = this.b.findViewHolderForLayoutPosition(this.m);
        if (c0VarFindViewHolderForLayoutPosition instanceof com.newleaf.app.android.victor.hall.foryou.adapterMul.a) {
            com.newleaf.app.android.victor.hall.foryou.adapterMul.a aVar = (com.newleaf.app.android.victor.hall.foryou.adapterMul.a) c0VarFindViewHolderForLayoutPosition;
            deb debVar = (deb) aVar.t.getValue();
            if (debVar != null) {
                RoundImageView roundImageView = debVar.q;
                if (bitmap.getWidth() <= bitmap.getHeight()) {
                    ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
                    layoutParams.width = z69.a(81.0f);
                    layoutParams.height = z69.a(144.0f);
                } else {
                    ViewGroup.LayoutParams layoutParams2 = roundImageView.getLayoutParams();
                    layoutParams2.width = z69.a(144.0f);
                    layoutParams2.height = z69.a(81.0f);
                }
                if (aVar.s) {
                    roundImageView.getClass();
                    if (!goa.k(roundImageView)) {
                        roundImageView.setVisibility(0);
                    }
                }
                if (aVar.s) {
                    roundImageView.setImageBitmap(bitmap);
                }
            }
        }
    }

    public final void q(String str) {
        this.E = 0;
        this.G = -1;
        this.H = null;
        this.I = null;
        if (pq8.d()) {
            d("reset-".concat(str), O);
        } else {
            d("feature-disabled-".concat(str), cd1.i(2, 3));
        }
    }

    @Override // defpackage.cq4
    public final void s(int i2, String str) {
        str.getClass();
        if (j(str)) {
            this.A = i2;
            js1.q(i2, "currentPlayerState=", "PlayForYou");
        }
    }

    @Override // defpackage.cq4
    public final void t(String str) {
        LottieAnimationView lottieAnimationViewR;
        str.getClass();
        this.d.p.b(3);
        this.d.p.p(3);
        j8c j8cVarI = i(this.m);
        if (j8cVarI != null && (lottieAnimationViewR = j8cVarI.r()) != null) {
            lottieAnimationViewR.setVisibility(0);
            lottieAnimationViewR.i();
        }
        this.L = true;
        this.d.h(null, null, new ForYouPlayerManage2$doPlaybackFallbackStrategy$1(this, null));
    }

    @Override // defpackage.cq4
    public final void u(String str) {
        str.getClass();
        this.r = true;
        f fVar = this.d;
        dv9.s(fVar.u, "complete cId=", "PlayForYou");
        o(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
        HallBookBean hallBookBeanF = f(this.m);
        if (hallBookBeanF == null || hallBookBeanF.getVideo_type() != 5) {
            fVar.r.c();
            this.s = true;
            HallBookBean hallBookBeanF2 = f(this.m);
            if (hallBookBeanF2 != null) {
                je0 je0VarG = g();
                String str2 = je0VarG != null ? je0VarG.f3402h : null;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str2;
                if (str3.length() > 0) {
                    lt8.a.e0(1, Integer.valueOf(hallBookBeanF2.getSerial_number()), "jump_player", "main_play_scene", "for_you", hallBookBeanF2.getBook_id(), hallBookBeanF2.getChapter_id(), str3, "foryou");
                }
                com.newleaf.app.android.victor.common.a.g(this.a, hallBookBeanF2, -1L, 10003, h(hallBookBeanF2, 10003, this.m + 1));
            }
            LiveEventBus.get(EventBusConfigKt.EVENT_FORYOU_COMPLETE_JUMP_PLAYER).post(Boolean.TRUE);
        }
    }

    public final void v(boolean z) {
        LottieAnimationView lottieAnimationViewR;
        if (this.p != null) {
            rv.C("PlayForYou", "resumeAllPlayerPossible and loading cur=" + this.m);
            this.C = null;
            j8c j8cVarI = i(this.m);
            if (j8cVarI != null && (lottieAnimationViewR = j8cVarI.r()) != null) {
                lottieAnimationViewR.setVisibility(0);
                lottieAnimationViewR.i();
            }
            c0 c0VarFindViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(this.m);
            je0 je0Var = c0VarFindViewHolderForAdapterPosition instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition : null;
            int i2 = 5;
            if (je0Var != null) {
                je0Var.a(this.d.q);
                HallBookBean hallBookBeanF = f(this.m);
                if (hallBookBeanF != null) {
                    String forYouEntityUUID = hallBookBeanF.getForYouEntityUUID(this.m);
                    PlayInfo playInfo = hallBookBeanF.getPlayInfo();
                    List<String> vtt_lang = hallBookBeanF.getVtt_lang();
                    String str = vtt_lang != null ? (String) CollectionsKt.R(0, vtt_lang) : null;
                    long j = Q;
                    String str2 = str;
                    int screen_mode = hallBookBeanF.getScreen_mode();
                    boolean z2 = hallBookBeanF.getVideo_type() == 5;
                    String thumbnail_url = hallBookBeanF.getThumbnail_url();
                    if (thumbnail_url == null) {
                        thumbnail_url = "";
                    }
                    je0Var.f(forYouEntityUUID, playInfo, str2, j, screen_mode, z2, thumbnail_url, this.M, hallBookBeanF.getAspectRatio());
                }
                wi wiVar = je0Var.e;
                if (wiVar != null) {
                    wiVar.f3750h = false;
                }
                je0Var.h();
                je0Var.k();
                if (z) {
                    je0Var.g("ForYouPlayerManage2.resumeAllPlayerPossible.isPause");
                }
            } else {
                i2 = 5;
            }
            int i3 = this.n;
            if (i3 != this.m) {
                c0 c0VarFindViewHolderForAdapterPosition2 = this.b.findViewHolderForAdapterPosition(i3);
                je0 je0Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition2 : null;
                if (je0Var2 != null) {
                    rv.C("PlayForYou", "resumeAllPlayerPossible next= " + this.n);
                    je0Var2.a(this.d.q);
                    HallBookBean hallBookBeanF2 = f(this.n);
                    if (hallBookBeanF2 != null) {
                        String forYouEntityUUID2 = hallBookBeanF2.getForYouEntityUUID(this.m);
                        PlayInfo playInfo2 = hallBookBeanF2.getPlayInfo();
                        List<String> vtt_lang2 = hallBookBeanF2.getVtt_lang();
                        String str3 = vtt_lang2 != null ? (String) CollectionsKt.R(0, vtt_lang2) : null;
                        long j2 = Q;
                        int screen_mode2 = hallBookBeanF2.getScreen_mode();
                        boolean z3 = hallBookBeanF2.getVideo_type() == i2;
                        String thumbnail_url2 = hallBookBeanF2.getThumbnail_url();
                        je0Var2.f(forYouEntityUUID2, playInfo2, str3, j2, screen_mode2, z3, thumbnail_url2 == null ? "" : thumbnail_url2, this.M, hallBookBeanF2.getAspectRatio());
                    }
                    wi wiVar2 = je0Var2.e;
                    if (wiVar2 != null) {
                        wiVar2.f3750h = false;
                    }
                    je0Var2.k();
                }
            }
        }
    }

    public final void w() {
        qr5 qr5Var = this.c;
        Lifecycle$State lifecycle$StateB = qr5Var.b();
        Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
        f fVar = this.d;
        if (lifecycle$StateB == lifecycle$State) {
            HashMap map = nk2.a;
            if (!nk2.a(TabType.FOR_YOU).e) {
                je0 je0VarG = g();
                if (je0VarG != null) {
                    boolean z = this.r;
                    Integer num = this.C;
                    if (z) {
                        if (num != null && num.intValue() == 0) {
                            Q = 0L;
                            v(false);
                        } else {
                            je0VarG.j(0L, false);
                            je0VarG.i();
                            Integer num2 = this.C;
                            if (num2 != null && num2.intValue() == 1) {
                                z();
                            }
                        }
                        dv9.s(fVar.u, "resumePlay seekTo0 sessionId=", "PlayForYou");
                    } else {
                        if (num != null && num.intValue() == 0) {
                            v(false);
                        } else {
                            wi wiVar = je0VarG.e;
                            if (wiVar != null ? wiVar.z : false) {
                                je0VarG.i();
                            } else {
                                A(this.m, MovePlayer.MOVE_TO);
                            }
                            Integer num3 = this.C;
                            if (num3 != null && num3.intValue() == 1) {
                                z();
                            }
                        }
                        if (cd1.i(4, 5).contains(Integer.valueOf(je0VarG.d()))) {
                            dv9.s(fVar.u, "resumePlay 49549sessionId=", "PlayForYou");
                            n("pause_off");
                        }
                        rv.S("PlayForYou", "resumePlay sessionId=" + fVar.u + " ," + je0VarG.d() + " ");
                    }
                    I(je0VarG.d());
                    return;
                }
                return;
            }
        }
        HashMap map2 = nk2.a;
        rv.S("PlayForYou", "resumePlay error hasDialogShowing=" + nk2.a(TabType.FOR_YOU).e + ",currentState=" + qr5Var.b() + ",sessionId=" + fVar.u);
    }

    @Override // defpackage.cq4
    public final void x(String str, String str2) {
        str.getClass();
        str2.getClass();
        HallBookBean hallBookBeanF = f(this.m);
        rv.S("PlayForYou", "onSubtitleChanged.subtitleLang=" + str + " " + (hallBookBeanF != null ? hallBookBeanF.getVtt_lang() : null));
        if (j(str2)) {
            c0 c0VarFindViewHolderForLayoutPosition = this.b.findViewHolderForLayoutPosition(this.m);
            if (c0VarFindViewHolderForLayoutPosition instanceof com.newleaf.app.android.victor.hall.foryou.adapterMul.a) {
                if (str.length() > 0) {
                    RelativeLayout relativeLayout = ((com.newleaf.app.android.victor.hall.foryou.adapterMul.a) c0VarFindViewHolderForLayoutPosition).m.y;
                    if (relativeLayout.getVisibility() != 0) {
                        relativeLayout.setVisibility(0);
                        return;
                    }
                    return;
                }
                RelativeLayout relativeLayout2 = ((com.newleaf.app.android.victor.hall.foryou.adapterMul.a) c0VarFindViewHolderForLayoutPosition).m.y;
                if (relativeLayout2.getVisibility() != 4) {
                    relativeLayout2.setVisibility(4);
                }
            }
        }
    }

    @Override // defpackage.cq4
    public final void y(String str) {
        LottieAnimationView lottieAnimationViewR;
        str.getClass();
        this.d.p.c();
        j8c j8cVarI = i(this.m);
        if (j8cVarI != null && (lottieAnimationViewR = j8cVarI.r()) != null) {
            lottieAnimationViewR.d();
            lottieAnimationViewR.setVisibility(8);
        }
        this.L = false;
    }

    public final void z() {
        if (this.p != null) {
            rv.C("PlayForYou", "resumeRenderPlayerPossible and loading cur=" + this.m);
            this.C = null;
            int i2 = this.n;
            if (i2 != this.m) {
                c0 c0VarFindViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(i2);
                je0 je0Var = c0VarFindViewHolderForAdapterPosition instanceof je0 ? (je0) c0VarFindViewHolderForAdapterPosition : null;
                if (je0Var != null) {
                    rv.C("PlayForYou", "resumeRenderPlayerPossible next= " + this.n);
                    je0Var.a(this.d.q);
                    HallBookBean hallBookBeanF = f(this.n);
                    if (hallBookBeanF != null) {
                        String forYouEntityUUID = hallBookBeanF.getForYouEntityUUID(this.m);
                        PlayInfo playInfo = hallBookBeanF.getPlayInfo();
                        List<String> vtt_lang = hallBookBeanF.getVtt_lang();
                        String str = vtt_lang != null ? (String) CollectionsKt.R(0, vtt_lang) : null;
                        long j = Q;
                        int screen_mode = hallBookBeanF.getScreen_mode();
                        boolean z = hallBookBeanF.getVideo_type() == 5;
                        String thumbnail_url = hallBookBeanF.getThumbnail_url();
                        if (thumbnail_url == null) {
                            thumbnail_url = "";
                        }
                        je0Var.f(forYouEntityUUID, playInfo, str, j, screen_mode, z, thumbnail_url, this.M, hallBookBeanF.getAspectRatio());
                    }
                    wi wiVar = je0Var.e;
                    if (wiVar != null) {
                        wiVar.f3750h = false;
                    }
                    je0Var.k();
                    je0Var.h();
                }
            }
        }
    }
}
