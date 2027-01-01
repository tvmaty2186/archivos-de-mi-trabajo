package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import android.content.Context;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.Condition;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractChapterProgress;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractOptionInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.PreCondition;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.util.g;
import defpackage.b46;
import defpackage.c35;
import defpackage.cd1;
import defpackage.d35;
import defpackage.do3;
import defpackage.gf8;
import defpackage.h63;
import defpackage.hya;
import defpackage.ij6;
import defpackage.ix1;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ps7;
import defpackage.qc9;
import defpackage.qy9;
import defpackage.rv;
import defpackage.uo4;
import defpackage.x05;
import defpackage.xxa;
import defpackage.ya1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public String F;
    public BookDetailSeries G;
    public List H;
    public int I;
    public boolean J;
    public boolean K;
    public final ObservableArrayList L;
    public long M;
    public long N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public UnlockModelBean R;
    public final mr6 S;
    public boolean T;
    public boolean U;
    public final ps7 V;
    public String W;
    public long X;
    public boolean Y;
    public String Z;
    public boolean a0;
    public boolean b0;
    public int c0;
    public int d0;
    public String e0;
    public final mr6 f0;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2100i;
    public CopyOnWriteArrayList j;
    public List k;
    public boolean l;
    public final mr6 m;
    public boolean n;
    public final Lazy o;
    public final ArrayList p;
    public long q;
    public InteractPlayletEntity r;
    public InteractEntity s;
    public InteractClipEntity t;
    public String u;
    public int v;
    public String w;
    public String x;
    public boolean y;
    public boolean z;

    public a() {
        mr6 mr6Var = new mr6();
        this.f2099h = mr6Var;
        this.f2100i = mr6Var;
        this.j = new CopyOnWriteArrayList();
        this.k = new ArrayList();
        this.m = new mr6(0);
        this.n = true;
        this.o = kotlin.a.b(new uo4(16));
        this.p = new ArrayList();
        this.w = "";
        this.x = "";
        this.A = -1;
        this.E = "";
        this.F = "";
        this.H = EmptyList.INSTANCE;
        this.L = new ObservableArrayList();
        this.R = new UnlockModelBean(false, false, 0, 0, false, 0, 0, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, 0, null, 0, 0, null, null, null, null, false, null, null, null, null, -1, 131071, null);
        Boolean bool = Boolean.FALSE;
        this.S = new mr6(bool);
        this.T = true;
        this.V = new ps7();
        this.W = "";
        this.Y = true;
        this.Z = "";
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = "";
        this.f0 = new mr6(bool);
    }

    public static /* synthetic */ void F(a aVar, String str, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        aVar.E(str, z, false);
    }

    public static void G(a aVar, String str, String str2, int i2, int i3, int i4) {
        InteractEntity interactEntity;
        InteractEntity interactEntity2;
        InteractPlayletEntity interactPlayletEntity;
        if ((i4 & 1) != 0 && ((interactPlayletEntity = aVar.r) == null || (str = interactPlayletEntity.getBook_id()) == null)) {
            str = "";
        }
        String str3 = str;
        int i5 = (i4 & 4) != 0 ? 0 : i2;
        int i6 = (i4 & 8) != 0 ? 0 : i3;
        boolean z = (i4 & 16) == 0;
        boolean z2 = (i4 & 32) == 0;
        boolean z3 = (i4 & 64) == 0;
        aVar.getClass();
        str3.getClass();
        str2.getClass();
        if (aVar.p.contains(str2)) {
            return;
        }
        InteractEntity interactEntity3 = aVar.s;
        if (str2.equals(interactEntity3 != null ? interactEntity3.getChapter_id() : null) && (((interactEntity = aVar.s) != null && !interactEntity.isRealServiceData()) || ((interactEntity2 = aVar.s) != null && interactEntity2.getIs_lock() == 1))) {
            aVar.b.setValue(101);
        }
        aVar.h("api/video/interactiveBook/getChapterContent", null, new InteractViewModel$loadEpisodeContent$1(str3, str2, i5, i6, z2, z3, aVar, z, null));
    }

    public static void M(a aVar, String str, String str2) {
        aVar.getClass();
        str.getClass();
        str2.getClass();
        aVar.h("api/video/interactiveBook/getChapterList", new c35(0), new InteractViewModel$refreshCatalogList$2(aVar, str, false, false, str2, 0, null));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x009d A[EDGE_INSN: B:100:0x009d->B:40:0x009d BREAK  A[LOOP:0: B:3:0x000b->B:39:0x0098], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    public static final ArrayList j(a aVar, String str) {
        InteractChapterProgress progress;
        Object obj;
        InteractCatalogBean interactCatalogBean;
        CopyOnWriteArrayList copyOnWriteArrayList = aVar.j;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InteractCatalogBean interactCatalogBean2 = (InteractCatalogBean) it.next();
            if (interactCatalogBean2.getProgress() == null) {
                if (!arrayList.isEmpty()) {
                    break;
                }
            } else {
                InteractChapterProgress progress2 = interactCatalogBean2.getProgress();
                String clip_id = progress2 != null ? progress2.getClip_id() : null;
                if (clip_id == null || clip_id.length() == 0 || interactCatalogBean2.is_lock() == 1) {
                    if (!arrayList.isEmpty()) {
                        break;
                        break;
                    }
                }
            }
            InteractEntity interactEntityD = x05.d(interactCatalogBean2, str);
            String chapter_id = interactCatalogBean2.getChapter_id();
            InteractEntity interactEntity = aVar.s;
            if (Intrinsics.b(chapter_id, interactEntity != null ? interactEntity.getChapter_id() : null)) {
                String chapter_id2 = interactCatalogBean2.getChapter_id();
                if (chapter_id2 == null) {
                    chapter_id2 = "";
                }
                interactEntityD.setChapter_id(chapter_id2);
                interactEntityD.setVideo_pic(interactCatalogBean2.getVideo_pic());
                interactEntityD.setSerial_number(interactCatalogBean2.getSerial_number());
                InteractEntity interactEntity2 = aVar.s;
                if (!ji1.s(interactEntity2 != null ? interactEntity2.getClipEntitys() : null)) {
                    List<InteractClipEntity> clipEntitys = interactEntityD.getClipEntitys();
                    InteractEntity interactEntity3 = aVar.s;
                    List<InteractClipEntity> clipEntitys2 = interactEntity3 != null ? interactEntity3.getClipEntitys() : null;
                    clipEntitys2.getClass();
                    clipEntitys.addAll(clipEntitys2);
                }
            }
            arrayList.add(interactEntityD);
        }
        if (arrayList.isEmpty() && (interactCatalogBean = (InteractCatalogBean) CollectionsKt.firstOrNull(copyOnWriteArrayList)) != null) {
            arrayList.add(x05.d(interactCatalogBean, str));
        }
        loop1: while (true) {
            boolean z = false;
            for (InteractCatalogBean interactCatalogBean3 : aVar.j) {
                if ((interactCatalogBean3.getProgress() != null && interactCatalogBean3.is_lock() != 1) || !z) {
                    if (aVar.s != null) {
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    Object obj2 = arrayList.get(i2);
                                    i2++;
                                    String chapter_id3 = ((InteractEntity) obj2).getChapter_id();
                                    InteractEntity interactEntity4 = aVar.s;
                                    if (Intrinsics.b(chapter_id3, interactEntity4 != null ? interactEntity4.getChapter_id() : null)) {
                                    }
                                }
                            }
                        }
                    }
                    progress = interactCatalogBean3.getProgress();
                    if (progress == null && progress.is_finish() == 1 && interactCatalogBean3.is_lock() != 1) {
                        z = true;
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(x05.d(interactCatalogBean3, str));
                    break;
                }
                int size2 = arrayList.size();
                int i3 = 0;
                do {
                    if (i3 >= size2) {
                        arrayList.add(x05.d(interactCatalogBean3, str));
                        break;
                    }
                    obj = arrayList.get(i3);
                    i3++;
                } while (!Intrinsics.b(((InteractEntity) obj).getChapter_id(), interactCatalogBean3.getChapter_id()));
                if (aVar.s == null) {
                    break loop1;
                }
                if (!arrayList.isEmpty()) {
                    int size3 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList.get(i4);
                        i4++;
                        String chapter_id4 = ((InteractEntity) obj3).getChapter_id();
                        InteractEntity interactEntity5 = aVar.s;
                        if (Intrinsics.b(chapter_id4, interactEntity5 != null ? interactEntity5.getChapter_id() : null)) {
                            break loop1;
                        }
                    }
                }
                progress = interactCatalogBean3.getProgress();
                if (progress == null) {
                }
            }
            break loop1;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    public static final void k(a aVar, BookDetailSeries bookDetailSeries, List list) {
        String id;
        boolean z = false;
        if (bookDetailSeries != null) {
            aVar.getClass();
            List<BookDetailSeriesItem> list2 = bookDetailSeries.getList();
            if (list2 != null && (!list2.isEmpty())) {
                z = true;
            }
        }
        aVar.G = bookDetailSeries;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        aVar.H = list;
        String str = "";
        if (z) {
            id = bookDetailSeries != null ? bookDetailSeries.getId() : null;
            if (id == null) {
                id = "";
            }
        } else {
            id = "";
        }
        aVar.E = id;
        if (z) {
            String season_name = bookDetailSeries != null ? bookDetailSeries.getSeason_name() : null;
            if (season_name != null) {
                str = season_name;
            }
        }
        aVar.F = str;
        aVar.D = z;
        qc9.a.d(aVar.E);
    }

    public static InteractClipEntity q(InteractEntity interactEntity, String str) {
        Object next;
        interactEntity.getClass();
        str.getClass();
        Iterator<T> it = interactEntity.getClipEntitys().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((InteractClipEntity) next).getClip_id(), str));
        InteractClipEntity interactClipEntity = (InteractClipEntity) next;
        return interactClipEntity == null ? (InteractClipEntity) CollectionsKt.R(0, interactEntity.getClipEntitys()) : interactClipEntity;
    }

    public static /* synthetic */ void w(a aVar, String str, boolean z, Function1 function1, int i2) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        aVar.v(str, z2, false, function1, null);
    }

    public static /* synthetic */ void y(a aVar, long j, int i2) {
        Boolean bool = Boolean.TRUE;
        if ((i2 & 2) != 0) {
            bool = null;
        }
        aVar.x(j, bool, null);
    }

    public final boolean A() {
        InteractChapterProgress progress;
        InteractEntity interactEntity = this.s;
        return (interactEntity == null || (progress = interactEntity.getProgress()) == null || progress.is_finish() != 1) ? false : true;
    }

    public final boolean B() {
        InteractClipEntity interactClipEntity;
        try {
            InteractPlayletEntity interactPlayletEntity = this.r;
            return interactPlayletEntity != null && interactPlayletEntity.getLimit_free_status() == 1 && (interactClipEntity = this.t) != null && interactClipEntity.getLimit_free_status() == 2;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean C() {
        InteractEntity interactEntity;
        UserInfoDetail user_info;
        Account account;
        UserInfoDetail user_info2;
        Account account2;
        try {
            InteractPlayletEntity interactPlayletEntity = this.r;
            if (interactPlayletEntity == null || interactPlayletEntity.getVip_status() != 1 || (interactEntity = this.s) == null || interactEntity.getVip_status() != 2) {
                return false;
            }
            l lVar = xxa.a;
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

    public final void D(String str, CacheBookEntity cacheBookEntity) {
        str.getClass();
        h(null, new h63(13, this, str), new InteractViewModel$loadData$2(str, this, cacheBookEntity, null));
    }

    public final void E(String str, boolean z, boolean z2) {
        str.getClass();
        if (z) {
            this.b.setValue(1);
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = z2;
        w(this, str, false, null, 30);
        h("api/video/book/getBookDetailV2", new d35(this, 0), new InteractViewModel$loadDetailAndCatalogue$2(this, str, ref$BooleanRef, null));
    }

    public final void H(int i2, boolean z) {
        Object next;
        if (i2 < t().size()) {
            InteractEntity interactEntity = (InteractEntity) t().get(i2);
            if (this.p.contains(interactEntity.getChapter_id())) {
                return;
            }
            String chapter_id = interactEntity.getChapter_id();
            Iterator it = t().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((InteractEntity) next).getChapter_id(), chapter_id));
            InteractEntity interactEntity2 = (InteractEntity) next;
            if (!(interactEntity2 != null ? interactEntity2.isRealServiceData() : false) || z) {
                String book_id = interactEntity.getBook_id();
                String chapter_id2 = interactEntity.getChapter_id();
                Integer num = (Integer) this.m.getValue();
                G(this, book_id, chapter_id2, 0, num != null ? num.intValue() : 0, 112);
            }
        }
    }

    public final boolean I() {
        InteractEntity interactEntity = this.s;
        interactEntity.getClass();
        int iS = s(interactEntity.getChapter_id()) - 1;
        if (iS < 0) {
            return false;
        }
        return (C() || B()) && ((InteractEntity) t().get(iS)).is_unlock_by_self() == 1;
    }

    public final boolean J() {
        InteractPlayletEntity interactPlayletEntity;
        InteractEntity interactEntity;
        if (this.O) {
            return false;
        }
        InteractClipEntity interactClipEntity = this.t;
        return ((interactClipEntity != null && interactClipEntity.getLimit_free_status() == 1 && (interactEntity = this.s) != null && interactEntity.isRealServiceData()) || ((interactPlayletEntity = this.r) != null && interactPlayletEntity.getLimit_free_status() == 1)) && this.B;
    }

    public final void K(InteractClipEntity interactClipEntity, String str) {
        Object next;
        interactClipEntity.getClass();
        if (x05.b(interactClipEntity)) {
            List<InteractOptionInfo> options = interactClipEntity.getOptions();
            options.getClass();
            String strI = do3.i(interactClipEntity.getChapter_id(), str);
            Iterator it = this.k.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    this.k.add(strI);
                    break;
                }
                Object next2 = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                String str2 = (String) next2;
                Iterator<T> it2 = options.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.b(str2, interactClipEntity.getChapter_id() + ((InteractOptionInfo) next).getTarget()));
                if (((InteractOptionInfo) next) != null) {
                    this.k.set(i2, strI);
                    break;
                }
                i2 = i3;
            }
            g gVar = g.a;
            InteractPlayletEntity interactPlayletEntity = this.r;
            String book_id = interactPlayletEntity != null ? interactPlayletEntity.getBook_id() : null;
            Lazy lazy = qy9.a;
            if (book_id == null) {
                book_id = "";
            }
            g.Z(book_id, this.k);
        }
    }

    public final void L(int i2) {
        InteractEntity interactEntity;
        InteractPlayletEntity interactPlayletEntity = this.r;
        if (interactPlayletEntity == null || (interactEntity = (InteractEntity) gf8.z(i2, t())) == null) {
            return;
        }
        h(null, null, new InteractViewModel$recordHistoricalProgress$1$1$1(interactEntity, i2, interactPlayletEntity, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0032, code lost:
    
        if (r5.length() != 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N(java.lang.Integer r12, java.lang.Integer r13) {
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
            com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity r5 = r11.s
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
            com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity r5 = r11.s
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
            d35 r0 = new d35
            r0.<init>(r11, r2)
            com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$reportAdFinish$2 r5 = new com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$reportAdFinish$2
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
            if (r0 != 0) goto L7d
            r9.o()
            com.google.firebase.crashlytics.FirebaseCrashlytics r11 = defpackage.ap3.c()
            if (r11 == 0) goto L7d
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            java.lang.String r13 = "stop reportAdFinish, because advId is null"
            r12.<init>(r13)
            r11.recordException(r12)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.interackPlayer.viewmodel.a.N(java.lang.Integer, java.lang.Integer):void");
    }

    public final void O(InteractClipEntity interactClipEntity) {
        this.t = interactClipEntity;
        if (interactClipEntity != null) {
            lt8.a.f2314i = new ix1(interactClipEntity.getSerial_number(), interactClipEntity.getBook_id(), interactClipEntity.getChapter_id(), interactClipEntity.getT_book_id(), interactClipEntity.getClip_id(), this.w);
        }
    }

    public final void P() {
        h("api/video/book/startRead", null, new InteractViewModel$startRead$1(this, null));
    }

    public final void l(InteractCatalogBean interactCatalogBean) {
        String book_id;
        interactCatalogBean.getClass();
        mr6 mr6Var = this.f2099h;
        List list = (List) mr6Var.getValue();
        ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
        InteractPlayletEntity interactPlayletEntity = this.r;
        if (interactPlayletEntity == null || (book_id = interactPlayletEntity.getBook_id()) == null) {
            book_id = "";
        }
        arrayList.add(x05.d(interactCatalogBean, book_id));
        mr6Var.setValue(arrayList);
    }

    public final boolean m(PreCondition preCondition) {
        List<String> watched_clip;
        List<String> watched_clip2;
        preCondition.getClass();
        Condition and_condition = preCondition.getAnd_condition();
        if (and_condition != null && (watched_clip2 = and_condition.getWatched_clip()) != null) {
            Iterator<T> it = watched_clip2.iterator();
            while (it.hasNext()) {
                if (!this.k.contains((String) it.next())) {
                    return false;
                }
            }
        }
        Condition or_condition = preCondition.getOr_condition();
        if (or_condition != null && (watched_clip = or_condition.getWatched_clip()) != null) {
            Iterator<T> it2 = watched_clip.iterator();
            while (it2.hasNext()) {
                if (this.k.contains((String) it2.next())) {
                    break;
                }
            }
        }
        return true;
    }

    public final void n(Context context) {
        InteractPlayletEntity interactPlayletEntity;
        InteractEntity interactEntity = this.s;
        if (interactEntity == null || (interactPlayletEntity = this.r) == null) {
            return;
        }
        if (interactPlayletEntity.getIsInstanceEntity()) {
            interactPlayletEntity = null;
        }
        if (interactPlayletEntity != null) {
            com.newleaf.app.android.victor.notification.a.b(context, interactPlayletEntity, interactEntity, 2, this.w);
        }
    }

    public final void o() {
        AdvUnlockEntity advUnlock;
        InteractEntity interactEntity = this.s;
        if (((interactEntity == null || (advUnlock = interactEntity.getAdvUnlock()) == null) ? 0 : advUnlock.getRequire_watch()) >= 1) {
            LiveEventBus.get("refresh_ad_num").post("");
        } else {
            LiveEventBus.get("ad_watch_finish").post("");
        }
    }

    public final void p(String str, String str2, StartPlay startPlay, String str3) {
        str.getClass();
        long jZ = xxa.a.z();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String chapter_id = startPlay != null ? startPlay.getChapter_id() : null;
        StringBuilder sb = new StringBuilder("directPlay  uid=");
        sb.append(jZ);
        sb.append(" bookId=");
        sb.append(str);
        ij6.y(sb, jCurrentTimeMillis, " time= ", " startPlay =");
        sb.append(chapter_id);
        rv.S("interact_player", sb.toString());
        ya1 ya1VarL = hya.L(this);
        pa2 pa2Var = ow2.a;
        ki1.C(ya1VarL, b46.a, null, new InteractViewModel$directPlay$1(str3, this, str, startPlay, str2, null), 2);
    }

    public final int r(String str) {
        int i2 = 0;
        for (Object obj : this.j) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            if (Intrinsics.b(((InteractCatalogBean) obj).getChapter_id(), str)) {
                return i2;
            }
            i2 = i3;
        }
        return 0;
    }

    public final int s(String str) {
        str.getClass();
        int i2 = 0;
        for (Object obj : t()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            if (Intrinsics.b(((InteractEntity) obj).getChapter_id(), str)) {
                return i2;
            }
            i2 = i3;
        }
        return -1;
    }

    public final List t() {
        List list = (List) this.f2099h.getValue();
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final int u(String str) {
        int i2 = 0;
        for (Object obj : t()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            InteractEntity interactEntity = (InteractEntity) obj;
            if (Intrinsics.b(interactEntity.getChapter_id(), str)) {
                return interactEntity.getSerial_number();
            }
            i2 = i3;
        }
        return 1;
    }

    public final void v(String str, boolean z, boolean z2, Function1 function1, Function0 function0) {
        str.getClass();
        if (this.U) {
            return;
        }
        h("api/video/book/getPayModeV2", new h63(14, this, function1), new InteractViewModel$getUnLockModel$2(this, str, z, function0, function1, null));
    }

    public final void x(long j, Boolean bool, Function0 function0) {
        InteractEntity interactEntity = this.s;
        InteractClipEntity interactClipEntity = this.t;
        if (interactEntity == null || interactClipEntity == null) {
            return;
        }
        Lazy lazy = c.a;
        c.c(null, null, new InteractViewModel$interactiveBookSyncProgress$1(function0, null), new InteractViewModel$interactiveBookSyncProgress$2(interactClipEntity, interactEntity, j, bool, this, function0, null));
    }

    public final boolean z() {
        InteractPlayletEntity interactPlayletEntity = this.r;
        return interactPlayletEntity != null && interactPlayletEntity.getAdult_content_remind() == 0;
    }
}
