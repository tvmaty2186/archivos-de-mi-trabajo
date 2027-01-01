package com.newleaf.app.android.victor.deeplink;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.hall.LandingPageActivity;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.bean.DefaultBook;
import com.newleaf.app.android.victor.hall.bean.LandingPageInfo;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a52;
import defpackage.ap3;
import defpackage.b46;
import defpackage.b52;
import defpackage.ba1;
import defpackage.bq7;
import defpackage.c52;
import defpackage.dv9;
import defpackage.ij3;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.lb0;
import defpackage.ls1;
import defpackage.lt8;
import defpackage.mf9;
import defpackage.mg;
import defpackage.mq5;
import defpackage.ofa;
import defpackage.ol4;
import defpackage.os6;
import defpackage.ow2;
import defpackage.ox;
import defpackage.pa2;
import defpackage.ps6;
import defpackage.qc4;
import defpackage.ql4;
import defpackage.rv;
import defpackage.s42;
import defpackage.sa2;
import defpackage.v57;
import defpackage.x42;
import defpackage.xxa;
import defpackage.y42;
import defpackage.yz0;
import defpackage.z42;
import defpackage.z69;
import defpackage.zy5;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b I = c52.a;
    public boolean A;
    public boolean D;
    public boolean E;
    public x42 F;
    public boolean G;
    public String H;
    public s42 b;
    public s42 c;
    public s42 d;
    public AppLinkDetail e;
    public AppLinkDetail f;
    public AppLinkDetail g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AppLinkDetail f1946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s42 f1947i;
    public s42 j;
    public SimpleBookInfo k;
    public boolean r;
    public boolean s;
    public LandingPageInfo t;
    public LandingPageRecBook u;
    public boolean w;
    public final String a = yz0.h("--", b.class.getSimpleName(), "--");
    public final Lazy l = kotlin.a.b(new ba1(26));
    public final Lazy m = kotlin.a.b(new ba1(27));
    public final Lazy n = kotlin.a.b(new ba1(28));
    public final Lazy o = kotlin.a.b(new ba1(29));
    public final Lazy p = kotlin.a.b(new b52(0));
    public final Lazy q = kotlin.a.b(new b52(1));
    public final Lazy v = kotlin.a.b(new b52(2));
    public final Lazy x = kotlin.a.b(new b52(3));
    public long y = -1;
    public boolean z = true;
    public long B = -1;
    public String C = "";

    public static final void a(b bVar, String str, int i2) {
        if (bVar.b != null) {
            ij3.a(bVar.i(), "unexecuted", i2, null, 4);
            return;
        }
        if (bVar.d != null) {
            bVar.F(i2, "unexecuted");
            return;
        }
        if (bVar.e != null) {
            a.a(bVar.h(), "unexecuted", 1, qc4.a.toJson(bVar.e), str, 0L, i2, 16);
            return;
        }
        if (bVar.f1946h != null) {
            f.a(bVar.k(), "unexecuted", null, 0L, Integer.valueOf(i2), 6);
            return;
        }
        if (bVar.c != null) {
            ox.b(bVar.g(), "unexecuted", null, i2, 2);
            return;
        }
        s42 s42Var = bVar.f1947i;
        if (s42Var != null) {
            bVar.C(s42Var, "unexecuted", i2);
            return;
        }
        if (bVar.f != null) {
            a.a(bVar.h(), "unexecuted", 2, qc4.a.toJson(bVar.f), str, 0L, i2, 16);
        } else if (bVar.g != null) {
            d.d(bVar.j(), "unexecuted", null, Integer.valueOf(i2), 2);
        } else if (bVar.j != null) {
            bVar.B(i2, "unexecuted");
        }
    }

    public static boolean u(s42 s42Var) {
        int iF = s42Var.f();
        return iF == 1 || iF == 2 || iF == 3 || iF == 4;
    }

    public static boolean v(AppLinkDetail appLinkDetail) {
        int book_type = appLinkDetail.getBook_type();
        return book_type == 1 || book_type == 2 || book_type == 3 || book_type == 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlin.coroutines.Continuation, ws1] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.newleaf.app.android.victor.bean.SimpleBookInfo] */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
        	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
        */
    public final void A(java.lang.String r31) {
        /*
            Method dump skipped, instruction units count: 912
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.deeplink.b.A(java.lang.String):void");
    }

    public final void B(int i2, String str) {
        s42 s42Var = this.j;
        if (s42Var != null) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String strK = s42Var.k();
            if (strK == null) {
                strK = "";
            }
            String strA = s42Var.a();
            String strM = s42Var.m();
            if (strM == null) {
                strM = "";
            }
            String strI = s42Var.i();
            if (strI == null) {
                strI = "";
            }
            String strL = s42Var.l();
            com.newleaf.app.android.victor.report.kissreport.c.o(cVar, str, strK, strA, strM, strI, strL == null ? "" : strL, 0L, i2, this.z, 128);
        }
    }

    public final void C(s42 s42Var, String str, int i2) {
        String strK;
        String strM;
        String strI;
        String strL;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        if (s42Var == null || (strK = s42Var.k()) == null) {
            strK = "";
        }
        String strA = s42Var != null ? s42Var.a() : "";
        if (s42Var == null || (strM = s42Var.m()) == null) {
            strM = "";
        }
        if (s42Var == null || (strI = s42Var.i()) == null) {
            strI = "";
        }
        if (s42Var == null || (strL = s42Var.l()) == null) {
            strL = "";
        }
        cVar.n(str, strK, strA, strM, strI, strL, 0, s42Var != null ? s42Var.j() : -1L, i2, this.z);
    }

    public final void D() {
        if (this.f1947i != null) {
            k.k.getClass();
            boolean zK = k.k();
            s42 s42Var = this.f1947i;
            if (zK) {
                C(s42Var, "unexecuted", 1);
            } else {
                C(s42Var, "unexecuted", 4);
            }
        }
    }

    public final void E() {
        if (this.b != null) {
            ij3.a(i(), CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, 0, null, 6);
        } else if (this.d != null) {
            F(-1, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
        } else if (this.e != null) {
            a.a(h(), CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, 1, qc4.a.toJson(this.e), null, 0L, 0, 56);
        } else if (this.f1946h != null) {
            f.a(k(), CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null, 0L, null, 14);
        } else {
            s42 s42Var = this.c;
            if (s42Var != null) {
                if (s42Var.r()) {
                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                    s42 s42Var2 = this.c;
                    com.newleaf.app.android.victor.report.kissreport.c.m1(cVar, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, s42Var2 != null ? s42Var2.l() : null, this.z);
                }
                ox.b(g(), CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null, 0, 6);
            } else {
                s42 s42Var3 = this.f1947i;
                if (s42Var3 != null) {
                    C(s42Var3, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, -1);
                } else if (this.f != null) {
                    a aVarH = h();
                    a.a(aVarH, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, 2, aVarH.b, null, 0L, 0, 56);
                    aVarH.b = null;
                } else if (this.g != null) {
                    j().b();
                } else if (this.j != null) {
                    B(-1, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                }
            }
        }
        G();
    }

    public final void F(int i2, String str) {
        s42 s42Var = this.d;
        if (s42Var != null) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String strK = s42Var.k();
            if (strK == null) {
                strK = "";
            }
            String strA = s42Var.a();
            String strM = s42Var.m();
            if (strM == null) {
                strM = "";
            }
            String strI = s42Var.i();
            if (strI == null) {
                strI = "";
            }
            String strL = s42Var.l();
            com.newleaf.app.android.victor.report.kissreport.c.o(cVar, str, strK, strA, strM, strI, strL == null ? "" : strL, 0L, i2, this.z, 128);
        }
    }

    public final void G() {
        this.w = false;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.t = null;
        this.f1947i = null;
        this.j = null;
        this.C = "";
        this.D = false;
        this.E = false;
        this.F = null;
        com.newleaf.app.android.victor.fcm.b.b = null;
    }

    public final void H() {
        this.b = null;
        this.d = null;
        this.c = null;
        this.f = null;
        this.g = null;
        this.e = null;
        this.f1947i = null;
        this.j = null;
        this.f1946h = null;
    }

    public final void I(String str) {
        str.getClass();
        this.C = str;
    }

    public final void J(s42 s42Var) {
        s42Var.getClass();
        String strK = s42Var.k();
        if (strK != null) {
            int iHashCode = strK.hashCode();
            if (iHashCode == -907987547) {
                if (strK.equals("scheme")) {
                    this.d = s42Var;
                    h hVar = h.a;
                    h.c();
                    return;
                }
                return;
            }
            if (iHashCode == 3109) {
                if (strK.equals("af")) {
                    this.c = s42Var;
                    h hVar2 = h.a;
                    h.c();
                    return;
                }
                return;
            }
            if (iHashCode == 3260 && strK.equals("fb")) {
                this.b = s42Var;
                h hVar3 = h.a;
                h.c();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    public final boolean b(Uri uri) {
        s42 s42VarY;
        String strM;
        String strI;
        Boolean boolValueOf;
        int i2 = 0;
        if (uri != null) {
            try {
                String string = uri.toString();
                string.getClass();
                if (TextUtils.isEmpty(string) || !kotlin.text.d.y(string, "cmsvictor", false)) {
                    if (kotlin.text.d.y(string, "https", false) && Intrinsics.b(uri.getLastPathSegment(), "applink")) {
                        s42VarY = y(uri);
                    } else {
                        s42VarY = null;
                    }
                } else if (!Intrinsics.b(uri.getQueryParameter("is_web"), "1") && StringsKt.M(string, "af_deeplink", false)) {
                    s42VarY = null;
                } else {
                    s42VarY = z(uri, "scheme", false);
                }
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String str = "";
                if (s42VarY == null || (strM = s42VarY.m()) == null) {
                    strM = "";
                }
                if (s42VarY != null && (strI = s42VarY.i()) != null) {
                    str = strI;
                }
                com.newleaf.app.android.victor.report.kissreport.c.o(cVar, "schema_data", "scheme", "normal", strM, str, string, 0L, 0, this.z, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null) {
                    firebaseCrashlyticsC.recordException(new Throwable(dv9.g(uri, "uri = "), e));
                }
                s42VarY = null;
            }
        } else {
            s42VarY = null;
        }
        if (s42VarY == null) {
            return false;
        }
        String string2 = uri.toString();
        string2.getClass();
        if (!TextUtils.isEmpty(string2) && kotlin.text.d.y(string2, "cmsvictor", false)) {
            this.d = s42VarY;
            h hVar = h.a;
            h.c();
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            boolValueOf = mainHandler != null ? Boolean.valueOf(mainHandler.post(new z42(this, 2))) : null;
        } else if (kotlin.text.d.y(string2, "https", false) && Intrinsics.b(uri.getLastPathSegment(), "applink")) {
            if (s42VarY.n().equals("1") && Intrinsics.b(s42VarY.p(), "1001")) {
                ((g) this.q.getValue()).b(s42VarY.m(), s42VarY, new y42(this, i2));
            } else {
                this.j = s42VarY;
                h hVar2 = h.a;
                h.c();
                Handler mainHandler2 = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler2 != null) {
                    mainHandler2.post(new z42(this, i2));
                }
            }
            boolValueOf = Boolean.TRUE;
        } else {
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final boolean c() {
        rv.S(this.a, "start dealLandingPage landingRecPageInfo是否有数据" + (this.u == null) + "  landingPageInfo是否有数据" + (this.t == null));
        LandingPageRecBook landingPageRecBook = this.u;
        if (landingPageRecBook != null && landingPageRecBook.isValueValid()) {
            DefaultBook recBook = landingPageRecBook.getRecBook();
            recBook.getClass();
            landingPageRecBook.setBookId(recBook.getBook_id());
            rv.S("dealLandingPage", "跳转到播放器 dealLandingPage");
            this.G = true;
            Activity activityD = os6.a.d();
            activityD.getClass();
            DefaultBook recBook2 = landingPageRecBook.getRecBook();
            recBook2.getClass();
            String book_id = recBook2.getBook_id();
            DefaultBook recBook3 = landingPageRecBook.getRecBook();
            recBook3.getClass();
            int book_type = recBook3.getBook_type();
            DefaultBook recBook4 = landingPageRecBook.getRecBook();
            recBook4.getClass();
            String chapter_id = recBook4.getChapter_id();
            String strJ = ji1.j(-1, 10015, -1);
            DefaultBook recBook5 = landingPageRecBook.getRecBook();
            String report = recBook5 != null ? recBook5.getReport() : null;
            DefaultBook recBook6 = landingPageRecBook.getRecBook();
            com.newleaf.app.android.victor.common.a.f(activityD, book_id, book_type, chapter_id, null, "landing_page", false, 10015, strJ, recBook6 != null ? recBook6.getStart_play() : null, null, null, report, false, 0, 0, null, null, landingPageRecBook, null, null, false, false, 532658520);
            landingPageRecBook.setRecBook(null);
            return true;
        }
        LandingPageInfo landingPageInfo = this.t;
        if (landingPageInfo != null) {
            l lVar = xxa.a;
            if (Intrinsics.b(lVar.o(), "defaultBook") && landingPageInfo.isDefaultValid()) {
                this.G = true;
                rv.S("dealLandingPage", "deeplink 跳转到播放器 dealLandingPage default");
                Activity activityD2 = os6.a.d();
                activityD2.getClass();
                DefaultBook default_book = landingPageInfo.getDefault_book();
                default_book.getClass();
                String book_id2 = default_book.getBook_id();
                DefaultBook default_book2 = landingPageInfo.getDefault_book();
                default_book2.getClass();
                int book_type2 = default_book2.getBook_type();
                DefaultBook default_book3 = landingPageInfo.getDefault_book();
                default_book3.getClass();
                com.newleaf.app.android.victor.common.a.f(activityD2, book_id2, book_type2, default_book3.getChapter_id(), null, "landing_page", false, 10008, ji1.j(-1, 10008, -1), null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536870232);
                return true;
            }
            if (Intrinsics.b(lVar.o(), "landingPage") && landingPageInfo.hasBookList()) {
                rv.S("dealLandingPage", "deeplink B组仅落地landing page+退出推荐弹窗");
                int i2 = LandingPageActivity.N;
                Activity activityD3 = os6.a.d();
                activityD3.getClass();
                LandingPageInfo landingPageInfo2 = this.t;
                landingPageInfo2.getClass();
                lb0.J(activityD3, landingPageInfo2);
                return true;
            }
            if (Intrinsics.b(lVar.o(), "all")) {
                if (!landingPageInfo.isDefaultValid() || landingPageInfo.hasBookList()) {
                    if (!landingPageInfo.hasBookList()) {
                        return false;
                    }
                    rv.S("dealLandingPage", "C组落地默认作品+（landing page+退出推荐）跳转落地页，有推荐列表");
                    int i3 = LandingPageActivity.N;
                    Activity activityD4 = os6.a.d();
                    activityD4.getClass();
                    LandingPageInfo landingPageInfo3 = this.t;
                    landingPageInfo3.getClass();
                    lb0.J(activityD4, landingPageInfo3);
                    return true;
                }
                this.G = true;
                rv.S("dealLandingPage", "C组落地默认作品+（landing page+退出推荐） 只有默认书籍没有书籍列表，跳转播放器");
                Activity activityD5 = os6.a.d();
                activityD5.getClass();
                DefaultBook default_book4 = landingPageInfo.getDefault_book();
                default_book4.getClass();
                String book_id3 = default_book4.getBook_id();
                DefaultBook default_book5 = landingPageInfo.getDefault_book();
                default_book5.getClass();
                int book_type3 = default_book5.getBook_type();
                DefaultBook default_book6 = landingPageInfo.getDefault_book();
                default_book6.getClass();
                com.newleaf.app.android.victor.common.a.f(activityD5, book_id3, book_type3, default_book6.getChapter_id(), null, "landing_page", false, 10008, ji1.j(-1, 10008, -1), null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536870232);
                return true;
            }
            if (Intrinsics.b(lVar.o(), "foryou")) {
                rv.S("dealLandingPage", "分到D组不做处理，由MainFragment判断跳转到foryou");
                this.w = true;
                return false;
            }
        }
        this.t = null;
        return false;
    }

    public final boolean d() {
        Throwable th;
        boolean z = true;
        try {
            bq7.a(true);
            try {
                if (this.b != null) {
                    D();
                    B(1, "unexecuted");
                    n(this.b);
                } else if (this.d != null) {
                    D();
                    B(1, "unexecuted");
                    n(this.d);
                } else if (this.e != null) {
                    D();
                    B(1, "unexecuted");
                    AppLinkDetail appLinkDetail = this.e;
                    appLinkDetail.getClass();
                    r(appLinkDetail);
                } else if (this.f1946h != null) {
                    D();
                    B(1, "unexecuted");
                    AppLinkDetail appLinkDetail2 = this.f1946h;
                    appLinkDetail2.getClass();
                    t(appLinkDetail2);
                } else if (this.c != null) {
                    D();
                    B(1, "unexecuted");
                    n(this.c);
                } else if (this.f1947i != null) {
                    k.k.getClass();
                    if (k.k()) {
                        B(1, "unexecuted");
                        q(this.f1947i);
                    } else {
                        C(this.f1947i, "unexecuted", 4);
                        z = false;
                    }
                } else if (this.f != null) {
                    D();
                    B(1, "unexecuted");
                    AppLinkDetail appLinkDetail3 = this.f;
                    appLinkDetail3.getClass();
                    w(appLinkDetail3);
                } else if (this.g != null) {
                    D();
                    B(1, "unexecuted");
                    AppLinkDetail appLinkDetail4 = this.g;
                    appLinkDetail4.getClass();
                    s(appLinkDetail4);
                } else {
                    s42 s42Var = this.j;
                    if (s42Var != null) {
                        p(s42Var);
                    } else {
                        z = false;
                    }
                }
                this.r = z;
                return z;
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                jl5.t("--  deepLinkActionDeal  mDeepLinkParams  error = ", th.getMessage(), this.a);
                return z;
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    public final void e(int i2) {
        try {
            if (this.b != null) {
                ij3.a(i(), "unexecuted", i2, null, 4);
                return;
            }
            if (this.d != null) {
                F(i2, "unexecuted");
                return;
            }
            if (this.e != null) {
                a.a(h(), "unexecuted", 1, qc4.a.toJson(this.e), null, 0L, i2, 24);
                return;
            }
            if (this.f1946h != null) {
                f fVarK = k();
                AppLinkDetail appLinkDetail = this.f1946h;
                f.a(fVarK, "unexecuted", appLinkDetail != null ? appLinkDetail.getLinkInfo() : null, 0L, Integer.valueOf(i2), 4);
                return;
            }
            if (this.c != null) {
                ox.b(g(), "unexecuted", null, i2, 2);
                return;
            }
            if (this.f1947i != null) {
                k.k.getClass();
                C(this.f1947i, "unexecuted", k.k() ? i2 : 4);
                return;
            }
            if (this.f != null) {
                a.a(h(), "unexecuted", 2, qc4.a.toJson(this.f), null, 0L, i2, 24);
                return;
            }
            if (this.g != null) {
                d dVarJ = j();
                AppLinkDetail appLinkDetail2 = this.g;
                dVarJ.c(Integer.valueOf(i2), "unexecuted", appLinkDetail2 != null ? appLinkDetail2.getLinkInfo() : null);
            } else if (this.j != null) {
                B(i2, "unexecuted");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void f(Context context) {
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        if (com.newleaf.app.android.victor.util.g.R()) {
            j().a();
            k().b();
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new DeeplinkManager$firstDeeplinkInvoke$1(this, null));
        }
    }

    public final ox g() {
        return (ox) this.l.getValue();
    }

    public final a h() {
        return (a) this.n.getValue();
    }

    public final ij3 i() {
        return (ij3) this.m.getValue();
    }

    public final d j() {
        return (d) this.o.getValue();
    }

    public final f k() {
        return (f) this.p.getValue();
    }

    public final void l(int i2) {
        a aVarH = h();
        aVarH.getClass();
        HashMap map = new HashMap();
        map.put("resolution", z69.i() + Marker.ANY_MARKER + z69.f());
        map.put("MODEL", Build.MODEL);
        map.put("BRAND", Build.BRAND);
        map.put("CPU_ABI", Build.CPU_ABI);
        map.put("DEVICE", Build.DEVICE);
        map.put("DISPLAY", Build.DISPLAY);
        map.put("HOST", Build.HOST);
        map.put("MANUFACTURER", Build.MANUFACTURER);
        map.put("PRODUCT", Build.PRODUCT);
        map.put("TAGS", Build.TAGS);
        map.put(CredentialProviderBaseController.TYPE_TAG, Build.TYPE);
        map.put("USER", Build.USER);
        map.put("osType", "Android");
        map.put("osVersion", Build.VERSION.RELEASE);
        String json = qc4.a.toJson(map);
        json.getClass();
        a.a(aVarH, "start", 0, null, null, 0L, 0, 60);
        SystemClock.elapsedRealtime();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/comm/apLink/receive", new CustomDeepLinkHandler$receive$1$1(aVarH, null), new CustomDeepLinkHandler$receive$1$2(json, i2, aVarH, null));
    }

    public final boolean m() {
        String str = this.a;
        try {
            Activity activityD = os6.a.d();
            rv.S(str, "--isPlayScene current activity is ".concat(activityD.getClass().getSimpleName()));
            if ((activityD instanceof EpisodePlayerActivity) || (activityD instanceof InteractPlayerActivity) || (activityD instanceof NovelActivity) || (activityD instanceof ComicActivity)) {
                if (!((BaseVMActivity) activityD).isFinishing() && !((BaseVMActivity) activityD).isDestroyed()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            rv.S(str, "--isPlayScene error=" + e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:95:0x0169 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:4:0x0019, B:6:0x001f, B:10:0x002c, B:13:0x0036, B:15:0x003e, B:19:0x004a, B:23:0x0051, B:26:0x005b, B:28:0x0063, B:32:0x006d, B:34:0x0071, B:37:0x007b, B:39:0x0083, B:41:0x008f, B:44:0x0099, B:46:0x00a1, B:48:0x00ac, B:51:0x00b6, B:53:0x00be, B:54:0x00cb, B:56:0x00cf, B:59:0x00d9, B:61:0x00e5, B:65:0x00f4, B:69:0x00fd, B:73:0x0106, B:75:0x0128, B:74:0x0114, B:77:0x012c, B:80:0x0136, B:83:0x0144, B:85:0x014a, B:87:0x0151, B:90:0x0159, B:92:0x015f, B:94:0x0165, B:108:0x01a4, B:95:0x0169, B:99:0x017e, B:100:0x0182, B:102:0x0186, B:103:0x018c, B:107:0x01a1, B:110:0x01a8, B:113:0x01b2, B:115:0x01b8, B:117:0x0209, B:120:0x0211, B:127:0x022d, B:121:0x0219, B:123:0x021d, B:124:0x0221, B:126:0x0225, B:129:0x0231, B:132:0x023a, B:134:0x0241), top: B:138:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x017d  */
    public final void n(s42 s42Var) {
        String str;
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "deeplink jumpActionDeal params==>" + s42Var);
        if (s42Var != null) {
            try {
                String strP = s42Var.p();
                if (strP != null) {
                    String str2 = "";
                    switch (strP.hashCode()) {
                        case 1507423:
                            if (strP.equals("1000")) {
                                E();
                                H();
                                return;
                            }
                            break;
                        case 1507424:
                            if (strP.equals("1001")) {
                                if (u(s42Var)) {
                                    this.G = true;
                                    Activity activityD = os6.a.d();
                                    activityD.getClass();
                                    com.newleaf.app.android.victor.common.a.f(activityD, s42Var.m(), s42Var.f(), s42Var.i(), 0L, "deeplink", true, 90003, ji1.j(1, 90003, 1), null, s42Var.e(), null, null, false, 0, 0, null, null, null, null, null, false, false, 536867840);
                                    E();
                                    return;
                                }
                                if (this.b != null) {
                                    ij3.a(i(), "unexecuted", 12, null, 4);
                                } else if (this.d != null) {
                                    F(12, "unexecuted");
                                } else if (this.c != null) {
                                    ox.b(g(), "unexecuted", null, 12, 2);
                                }
                                H();
                                return;
                            }
                            break;
                        case 1507425:
                            if (strP.equals("1002")) {
                                ps6 ps6Var = os6.a;
                                Activity activityD2 = ps6Var.d();
                                String str3 = "discover";
                                if (activityD2 instanceof MainActivity) {
                                    if (ps6Var.i()) {
                                        MainFragment mainFragment = ((MainActivity) activityD2).A;
                                        if (mainFragment != null ? mainFragment.E() : false) {
                                            MainFragment mainFragment2 = ((MainActivity) activityD2).A;
                                            BaseEarnRewardsFragment baseEarnRewardsFragmentL = mainFragment2 != null ? mainFragment2.L() : null;
                                            if (baseEarnRewardsFragmentL != null) {
                                                baseEarnRewardsFragmentL.v();
                                            }
                                        } else {
                                            int i2 = EarnRewardsActivity.H;
                                            Activity activityD3 = ps6Var.d();
                                            activityD3.getClass();
                                            str = lt8.a.a;
                                            if (str.length() == 0) {
                                                str3 = str;
                                            }
                                            mf9.m(activityD3, str3, null, 28);
                                        }
                                    } else {
                                        int i3 = EarnRewardsActivity.H;
                                        Activity activityD4 = ps6Var.d();
                                        activityD4.getClass();
                                        str = lt8.a.a;
                                        if (str.length() == 0) {
                                            str3 = str;
                                        }
                                        mf9.m(activityD4, str3, null, 28);
                                    }
                                } else if (activityD2 instanceof EarnRewardsActivity) {
                                    ((EarnRewardsActivity) activityD2).H();
                                } else {
                                    int i4 = EarnRewardsActivity.H;
                                    Activity activityD5 = ps6Var.d();
                                    activityD5.getClass();
                                    String str4 = lt8.a.a;
                                    if (str4.length() != 0) {
                                        str3 = str4;
                                    }
                                    mf9.m(activityD5, str3, null, 28);
                                }
                                E();
                                return;
                            }
                            break;
                        case 1507426:
                            if (strP.equals("1003")) {
                                if (Intrinsics.b(s42Var.o(), "nw")) {
                                    Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
                                    com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
                                    String strB = s42Var.b();
                                    String str5 = strB == null ? "" : strB;
                                    String strC = s42Var.c();
                                    String str6 = strC == null ? "" : strC;
                                    String strD = s42Var.d();
                                    com.newleaf.app.android.victor.webReward.b.m(bVarP, str5, str6, strD == null ? "" : strD, "deeplink", new ls1(6), 16);
                                } else {
                                    int i5 = WebActivity.R;
                                    Activity activityD6 = os6.a.d();
                                    activityD6.getClass();
                                    ofa.B(activityD6, new a52(s42Var, 3));
                                }
                                E();
                                return;
                            }
                            break;
                        case 1507428:
                            if (strP.equals("1005")) {
                                Activity activityD7 = os6.a.d();
                                if (activityD7 != null) {
                                    int i6 = StoreActivity.E;
                                    ql4.F(activityD7, "deeplink", null, 0, null, null, 60);
                                }
                                E();
                                return;
                            }
                            break;
                        case 1507429:
                            if (strP.equals("1006")) {
                                Activity activityD8 = os6.a.d();
                                if (activityD8 != null) {
                                    int i7 = EpisodeVoteActivity.E;
                                    sa2.G(activityD8, new a52(s42Var, 4));
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1507430:
                            if (strP.equals("1007")) {
                                Activity activityD9 = os6.a.d();
                                if (activityD9 != null) {
                                    int i8 = EpisodeVoteActivity.E;
                                    sa2.G(activityD9, new a52(s42Var, 5));
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1507431:
                            if (strP.equals("1008")) {
                                Activity activityD10 = os6.a.d();
                                if (activityD10 != null) {
                                    int i9 = RedeemCodeActivity.H;
                                    String strH = s42Var.h();
                                    if (strH != null) {
                                        str2 = strH;
                                    }
                                    mq5.N(activityD10, str2);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1507432:
                            if (strP.equals("1009")) {
                                Activity activityD11 = os6.a.d();
                                if (activityD11 != null) {
                                    int i10 = PlantGrassSeriesDetailActivity.G;
                                    String strG = s42Var.g();
                                    if (strG != null) {
                                        str2 = strG;
                                    }
                                    ol4.B(activityD11, "deeplink", 0, str2);
                                    return;
                                }
                                return;
                            }
                            break;
                    }
                }
                H();
            } catch (Exception e) {
                com.newleaf.app.android.victor.report.kissreport.c.o(lt8.a, "error", null, null, null, null, e.toString(), 0L, 0, this.z, 478);
            }
        }
    }

    public final void o() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        pa2 pa2Var = ow2.a;
        com.newleaf.app.android.victor.util.c.b(b46.a, new DeeplinkManager$jumpActionV2$1(this, null), new DeeplinkManager$jumpActionV2$2(this, null), 1);
    }

    public final void p(s42 s42Var) {
        Activity activityD;
        Activity activityD2;
        Activity activityD3;
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "deeplink jumpAppLinkActionDeal params==>" + s42Var);
        if (s42Var != null) {
            try {
                String strP = s42Var.p();
                if (strP != null) {
                    String str = "";
                    switch (strP.hashCode()) {
                        case 1507423:
                            if (strP.equals("1000")) {
                                B(-1, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                                H();
                            }
                            break;
                        case 1507424:
                            if (strP.equals("1001")) {
                                if (!u(s42Var)) {
                                    B(12, "unexecuted");
                                    H();
                                } else {
                                    this.G = true;
                                    Activity activityD4 = os6.a.d();
                                    activityD4.getClass();
                                    com.newleaf.app.android.victor.common.a.f(activityD4, s42Var.m(), s42Var.f(), s42Var.i(), 0L, "deeplink", true, 90003, ji1.j(1, 90003, 1), null, s42Var.e(), null, null, false, 0, 0, null, null, null, null, null, false, false, 536867840);
                                    E();
                                }
                            }
                            break;
                        case 1507426:
                            if (strP.equals("1003")) {
                                if (Intrinsics.b(s42Var.o(), "nw")) {
                                    Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
                                    com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
                                    String strB = s42Var.b();
                                    String str2 = strB == null ? "" : strB;
                                    String strC = s42Var.c();
                                    String str3 = strC == null ? "" : strC;
                                    String strD = s42Var.d();
                                    com.newleaf.app.android.victor.webReward.b.m(bVarP, str2, str3, strD == null ? "" : strD, "deeplink", new ls1(5), 16);
                                } else {
                                    int i2 = WebActivity.R;
                                    Activity activityD5 = os6.a.d();
                                    activityD5.getClass();
                                    ofa.B(activityD5, new a52(s42Var, 0));
                                }
                                E();
                            }
                            break;
                        case 1507427:
                            if (strP.equals("1004")) {
                                Activity activityD6 = os6.a.d();
                                if (activityD6 != null) {
                                    ql4.D(activityD6, "deeplink", null, null, null, null, null, 0, "app_store_dlink", null, 1532);
                                }
                                E();
                            }
                            break;
                        case 1507428:
                            if (strP.equals("1005")) {
                                Activity activityD7 = os6.a.d();
                                if (activityD7 != null) {
                                    int i3 = StoreActivity.E;
                                    ql4.F(activityD7, "deeplink", null, 0, null, "app_store_dlink", 28);
                                }
                                E();
                            }
                            break;
                        case 1507429:
                            if (strP.equals("1006") && (activityD = os6.a.d()) != null) {
                                int i4 = EpisodeVoteActivity.E;
                                sa2.G(activityD, new a52(s42Var, 1));
                            }
                            break;
                        case 1507430:
                            if (strP.equals("1007") && (activityD2 = os6.a.d()) != null) {
                                int i5 = EpisodeVoteActivity.E;
                                sa2.G(activityD2, new a52(s42Var, 2));
                            }
                            break;
                        case 1507432:
                            if (strP.equals("1009") && (activityD3 = os6.a.d()) != null) {
                                int i6 = PlantGrassSeriesDetailActivity.G;
                                String strG = s42Var.g();
                                if (strG != null) {
                                    str = strG;
                                }
                                ol4.B(activityD3, "deeplink", 0, str);
                            }
                            break;
                    }
                }
            } catch (Exception e) {
                com.newleaf.app.android.victor.report.kissreport.c.o(lt8.a, "error", null, null, null, null, e.toString(), 0L, 0, this.z, 478);
            }
        }
    }

    public final void q(s42 s42Var) {
        if (s42Var != null) {
            try {
                String strP = s42Var.p();
                if (Intrinsics.b(strP, "1000")) {
                    C(s42Var, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, -1);
                    H();
                    return;
                }
                if (Intrinsics.b(strP, "1001")) {
                    if (!u(s42Var)) {
                        C(s42Var, "unexecuted", 12);
                        H();
                        return;
                    }
                    this.G = true;
                    Activity activityD = os6.a.d();
                    activityD.getClass();
                    com.newleaf.app.android.victor.common.a.f(activityD, s42Var.m(), s42Var.f(), s42Var.i(), 0L, "deeplink", true, 90003, ji1.j(1, 90003, 1), null, s42Var.e(), null, null, false, 0, 0, null, null, null, null, null, false, false, 536867840);
                    E();
                }
            } catch (Exception e) {
                com.newleaf.app.android.victor.report.kissreport.c.o(lt8.a, "error", null, null, null, null, e.toString(), 0L, 0, this.z, 478);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(AppLinkDetail appLinkDetail) {
        b bVar;
        try {
            Integer pushType = appLinkDetail.getPushType();
            if (pushType != null && pushType.intValue() == 1) {
                a.a(h(), CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, 1, qc4.a.toJson(appLinkDetail), null, 0L, 0, 56);
                H();
                return;
            }
            if (pushType != null && pushType.intValue() == 2) {
                boolean zV = v(appLinkDetail);
                try {
                    if (!zV) {
                        a.a(h(), "unexecuted", 1, qc4.a.toJson(appLinkDetail), null, 0L, 12, 24);
                        H();
                        return;
                    }
                    this.G = true;
                    Activity activityD = os6.a.d();
                    activityD.getClass();
                    com.newleaf.app.android.victor.common.a.f(activityD, appLinkDetail.getBookId(), appLinkDetail.getBook_type(), appLinkDetail.getChapterId(), 0L, "deeplink", true, 90003, ji1.j(1, 90003, 1), null, appLinkDetail.getAd_type(), null, null, false, 0, 0, null, null, null, null, null, false, false, 536867840);
                    E();
                } catch (Exception e) {
                    e = e;
                    bVar = zV;
                    a.a(bVar.h(), "error", 1, null, e.toString(), 0L, 0, 52);
                }
            }
        } catch (Exception e2) {
            e = e2;
            bVar = this;
        }
    }

    public final void s(AppLinkDetail appLinkDetail) {
        l lVar = xxa.a;
        rv.S(this.a, "directLandingPage = " + lVar.K() + "  landing_type= " + appLinkDetail.getLanding_type());
        if (lVar.K() || appLinkDetail.getLanding_type() == 2) {
            c();
            return;
        }
        try {
            Integer pushType = appLinkDetail.getPushType();
            if (pushType != null && pushType.intValue() == 1) {
                d.d(j(), CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, appLinkDetail.getLinkInfo(), null, 4);
                H();
                return;
            }
            if (pushType != null && pushType.intValue() == 2) {
                if (!v(appLinkDetail)) {
                    j().c(12, "unexecuted", appLinkDetail.getLinkInfo());
                    H();
                    return;
                }
                this.G = true;
                Activity activityD = os6.a.d();
                activityD.getClass();
                com.newleaf.app.android.victor.common.a.f(activityD, appLinkDetail.getBookId(), appLinkDetail.getBook_type(), appLinkDetail.getChapterId(), 0L, "deeplink", true, 90003, ji1.j(1, 90003, 1), null, appLinkDetail.getAd_type(), null, null, false, 0, 0, null, null, null, null, null, false, false, 536867840);
                E();
            }
        } catch (Exception e) {
            d.d(j(), "error", "Google DDL error = " + e, null, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final void t(AppLinkDetail appLinkDetail) {
        b bVar;
        try {
            Integer pushType = appLinkDetail.getPushType();
            if (pushType != null && pushType.intValue() == 1) {
                f.a(k(), CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, appLinkDetail.getLinkInfo(), 0L, null, 12);
                H();
                return;
            }
            if (pushType == null) {
                return;
            }
            bVar = 2;
            if (pushType.intValue() == 2) {
                try {
                    if (!v(appLinkDetail)) {
                        f.a(k(), "unexecuted", appLinkDetail.getLinkInfo(), 0L, 12, 4);
                        H();
                        return;
                    }
                    this.G = true;
                    Activity activityD = os6.a.d();
                    activityD.getClass();
                    com.newleaf.app.android.victor.common.a.f(activityD, appLinkDetail.getBookId(), appLinkDetail.getBook_type(), appLinkDetail.getChapterId(), 0L, "deeplink", true, 90003, ji1.j(1, 90003, 1), null, appLinkDetail.getAd_type(), null, null, false, 0, 0, null, null, null, null, null, false, false, 536867840);
                    E();
                } catch (Exception e) {
                    e = e;
                    d.d(bVar.j(), "error", "Google DDL error = " + e, null, 4);
                }
            }
        } catch (Exception e2) {
            e = e2;
            bVar = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(AppLinkDetail appLinkDetail) {
        b bVar;
        try {
            Integer pushType = appLinkDetail.getPushType();
            if (pushType != null && pushType.intValue() == 1) {
                a.a(h(), CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, 2, qc4.a.toJson(appLinkDetail), null, 0L, 0, 56);
                H();
                return;
            }
            if (pushType != null && pushType.intValue() == 2) {
                boolean zV = v(appLinkDetail);
                try {
                    if (!zV) {
                        a.a(h(), "unexecuted", 2, qc4.a.toJson(appLinkDetail), null, 0L, 12, 24);
                        H();
                        return;
                    }
                    this.G = true;
                    Activity activityD = os6.a.d();
                    activityD.getClass();
                    com.newleaf.app.android.victor.common.a.f(activityD, appLinkDetail.getBookId(), appLinkDetail.getBook_type(), appLinkDetail.getChapterId(), 0L, "deeplink", true, 90003, ji1.j(1, 90003, 1), appLinkDetail.getStart_play(), appLinkDetail.getAd_type(), null, null, false, 0, 0, null, null, null, null, null, false, false, 536866816);
                    E();
                } catch (Exception e) {
                    e = e;
                    bVar = zV;
                    a.a(bVar.h(), "error", 0, null, e.toString(), 0L, 0, 52);
                }
            }
        } catch (Exception e2) {
            e = e2;
            bVar = this;
        }
    }

    public final void x() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new DeeplinkManager$landingPageInvoke$1(this, null));
    }

    public final s42 y(Uri uri) {
        String str;
        if (uri == null) {
            return null;
        }
        try {
            Uri uri2 = Uri.parse(URLDecoder.decode(uri.toString(), "utf-8"));
            String string = uri2.toString();
            string.getClass();
            if (!kotlin.text.d.y(string, "https", false)) {
                return null;
            }
            String queryParameter = uri2.getQueryParameter("type");
            String queryParameter2 = uri2.getQueryParameter("fromType");
            if (queryParameter2 == null) {
                queryParameter2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            String queryParameter3 = uri2.getQueryParameter("parm1");
            String queryParameter4 = uri2.getQueryParameter("book_type");
            if (queryParameter4 == null) {
                queryParameter4 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            String queryParameter5 = uri2.getQueryParameter(AppsFlyerProperties.CHANNEL);
            String queryParameter6 = uri2.getQueryParameter("linkChannel");
            String queryParameter7 = uri2.getQueryParameter("contentType");
            String queryParameter8 = uri2.getQueryParameter("chapterId");
            String queryParameter9 = uri2.getQueryParameter("ad_type");
            String str2 = queryParameter9 == null ? "" : queryParameter9;
            String queryParameter10 = uri2.getQueryParameter("purpose");
            String str3 = queryParameter10 == null ? MBridgeConstans.ENDCARD_URL_TYPE_PL : queryParameter10;
            String queryParameter11 = uri2.getQueryParameter("tag");
            String str4 = queryParameter11 == null ? "" : queryParameter11;
            String queryParameter12 = uri2.getQueryParameter("activityId");
            String str5 = queryParameter12 == null ? "" : queryParameter12;
            String queryParameter13 = uri2.getQueryParameter("activityVersion");
            String str6 = queryParameter13 == null ? "" : queryParameter13;
            String queryParameter14 = uri2.getQueryParameter("cdkey");
            String str7 = queryParameter14 == null ? "" : queryParameter14;
            String queryParameter15 = uri2.getQueryParameter("business_id");
            String str8 = queryParameter15 == null ? "" : queryParameter15;
            String queryParameter16 = uri2.getQueryParameter("jump_param");
            String str9 = queryParameter16 == null ? "" : queryParameter16;
            try {
                String queryParameter17 = uri2.getQueryParameter("activityUrl");
                if (queryParameter17 == null) {
                    queryParameter17 = "";
                }
                byte[] bArrDecode = Base64.decode(queryParameter17, 2);
                bArrDecode.getClass();
                str = new String(bArrDecode, Charsets.UTF_8);
            } catch (Exception unused) {
                str = "";
            }
            String queryParameter18 = uri2.getQueryParameter("vote_id");
            return new s42(queryParameter, Integer.parseInt(queryParameter2), queryParameter3, Integer.parseInt(queryParameter4), queryParameter8, queryParameter5, queryParameter7, uri2.toString(), queryParameter6, false, str, str2, str3, str4, str5, str6, null, queryParameter18 == null ? "" : queryParameter18, str9, str7, str8, 135168);
        } catch (Exception e) {
            com.newleaf.app.android.victor.report.kissreport.c.o(lt8.a, "error", null, null, null, null, "appLink uri= " + uri + "  exception= " + e, 0L, 0, this.z, 478);
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler == null) {
                return null;
            }
            mainHandler.post(new mg(e, 1));
            return null;
        }
    }

    public final s42 z(Uri uri, String str, boolean z) {
        if (uri == null) {
            return null;
        }
        try {
            String string = uri.toString();
            string.getClass();
            if (!kotlin.text.d.y(string, "cmsvictor", false)) {
                return null;
            }
            String queryParameter = uri.getQueryParameter("type");
            String queryParameter2 = uri.getQueryParameter("fromType");
            if (queryParameter2 == null) {
                queryParameter2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            String queryParameter3 = uri.getQueryParameter("parm1");
            String queryParameter4 = uri.getQueryParameter("book_type");
            if (queryParameter4 == null) {
                queryParameter4 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            String queryParameter5 = uri.getQueryParameter(AppsFlyerProperties.CHANNEL);
            String queryParameter6 = uri.getQueryParameter("contentType");
            String queryParameter7 = uri.getQueryParameter("chapterId");
            String queryParameter8 = uri.getQueryParameter("ad_type");
            String strDecode = "";
            String str2 = queryParameter8 == null ? "" : queryParameter8;
            String queryParameter9 = uri.getQueryParameter("purpose");
            String str3 = queryParameter9 == null ? MBridgeConstans.ENDCARD_URL_TYPE_PL : queryParameter9;
            String queryParameter10 = uri.getQueryParameter("tag");
            String str4 = queryParameter10 == null ? "" : queryParameter10;
            String queryParameter11 = uri.getQueryParameter("activityId");
            String str5 = queryParameter11 == null ? "" : queryParameter11;
            String queryParameter12 = uri.getQueryParameter("activityVersion");
            String str6 = queryParameter12 == null ? "" : queryParameter12;
            String queryParameter13 = uri.getQueryParameter("h5_identifier");
            String str7 = queryParameter13 == null ? "" : queryParameter13;
            String queryParameter14 = uri.getQueryParameter("vote_id");
            String str8 = queryParameter14 == null ? "" : queryParameter14;
            String queryParameter15 = uri.getQueryParameter("cdkey");
            String str9 = queryParameter15 == null ? "" : queryParameter15;
            String queryParameter16 = uri.getQueryParameter("business_id");
            String str10 = queryParameter16 == null ? "" : queryParameter16;
            this.H = uri.getQueryParameter("recall_param");
            String queryParameter17 = uri.getQueryParameter("jump_param");
            String str11 = queryParameter17 == null ? "" : queryParameter17;
            try {
                strDecode = URLDecoder.decode(uri.getQueryParameter("activityUrl"), C.UTF8_NAME);
            } catch (Exception unused) {
            }
            return new s42(queryParameter, Integer.parseInt(queryParameter2), queryParameter3, Integer.parseInt(queryParameter4), queryParameter7, queryParameter5, queryParameter6, uri.toString(), str, z, strDecode, str2, str3, str4, str5, str6, str7, str8, str11, str9, str10, 4096);
        } catch (Exception e) {
            com.newleaf.app.android.victor.report.kissreport.c.o(lt8.a, "error", null, null, null, null, "uri= " + uri + "  exception= " + e, 0L, 0, this.z, 478);
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler == null) {
                return null;
            }
            mainHandler.post(new mg(e, 2));
            return null;
        }
    }
}
