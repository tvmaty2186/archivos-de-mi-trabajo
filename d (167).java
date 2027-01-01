package com.newleaf.app.android.victor.player.ad;

import android.media.MediaPlayer;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.crazymaple.common.base.AppConfig;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.interackPlayer.bgm.a;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.ad.d;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.h;
import defpackage.do3;
import defpackage.dv9;
import defpackage.e94;
import defpackage.fe;
import defpackage.gf8;
import defpackage.j2b;
import defpackage.js1;
import defpackage.k23;
import defpackage.l7a;
import defpackage.li1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.ohb;
import defpackage.px8;
import defpackage.qc4;
import defpackage.qp;
import defpackage.qpa;
import defpackage.qv0;
import defpackage.rq8;
import defpackage.rv;
import defpackage.t3b;
import defpackage.tka;
import defpackage.u3b;
import defpackage.uv7;
import defpackage.uy7;
import defpackage.v3b;
import defpackage.w3b;
import defpackage.xxa;
import defpackage.y02;
import defpackage.ya;
import defpackage.yt9;
import defpackage.yy8;
import defpackage.yz0;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final h a;
    public VideoCardConfig c;
    public String d;
    public String e;
    public AppCompatActivity g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2167h;
    public uv7 k;
    public boolean m;
    public BaseVideoCardView n;
    public String o;
    public String p;
    public String q;
    public com.newleaf.app.android.victor.interackPlayer.bgm.a r;
    public boolean s;
    public yt9 t;
    public volatile RealCall u;
    public BaseVideoCardView v;
    public volatile String w;
    public volatile long x;
    public boolean y;
    public final Lazy b = kotlin.a.b(new tka(15));
    public final Lazy f = kotlin.a.b(new tka(16));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.sync.a f2168i = rv.a();
    public final kotlinx.coroutines.sync.a j = rv.a();
    public final Lazy l = kotlin.a.b(new tka(17));

    public d(h hVar) {
        this.a = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x010c A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #2 {all -> 0x0113, blocks: (B:58:0x0104, B:59:0x0106, B:61:0x010c, B:67:0x0119, B:69:0x0120, B:70:0x0125, B:73:0x0130, B:75:0x0134, B:77:0x013a, B:80:0x0142, B:81:0x015b, B:82:0x015c, B:88:0x0171, B:90:0x0175, B:92:0x017b, B:93:0x017f, B:94:0x0197, B:43:0x00ab, B:45:0x00b1, B:54:0x00d5, B:95:0x0198, B:98:0x01a3), top: B:113:0x00ab, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c A[Catch: all -> 0x0113, TryCatch #2 {all -> 0x0113, blocks: (B:58:0x0104, B:59:0x0106, B:61:0x010c, B:67:0x0119, B:69:0x0120, B:70:0x0125, B:73:0x0130, B:75:0x0134, B:77:0x013a, B:80:0x0142, B:81:0x015b, B:82:0x015c, B:88:0x0171, B:90:0x0175, B:92:0x017b, B:93:0x017f, B:94:0x0197, B:43:0x00ab, B:45:0x00b1, B:54:0x00d5, B:95:0x0198, B:98:0x01a3), top: B:113:0x00ab, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0175 A[Catch: all -> 0x0113, TryCatch #2 {all -> 0x0113, blocks: (B:58:0x0104, B:59:0x0106, B:61:0x010c, B:67:0x0119, B:69:0x0120, B:70:0x0125, B:73:0x0130, B:75:0x0134, B:77:0x013a, B:80:0x0142, B:81:0x015b, B:82:0x015c, B:88:0x0171, B:90:0x0175, B:92:0x017b, B:93:0x017f, B:94:0x0197, B:43:0x00ab, B:45:0x00b1, B:54:0x00d5, B:95:0x0198, B:98:0x01a3), top: B:113:0x00ab, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x017b A[Catch: all -> 0x0113, TryCatch #2 {all -> 0x0113, blocks: (B:58:0x0104, B:59:0x0106, B:61:0x010c, B:67:0x0119, B:69:0x0120, B:70:0x0125, B:73:0x0130, B:75:0x0134, B:77:0x013a, B:80:0x0142, B:81:0x015b, B:82:0x015c, B:88:0x0171, B:90:0x0175, B:92:0x017b, B:93:0x017f, B:94:0x0197, B:43:0x00ab, B:45:0x00b1, B:54:0x00d5, B:95:0x0198, B:98:0x01a3), top: B:113:0x00ab, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x017f A[Catch: all -> 0x0113, TryCatch #2 {all -> 0x0113, blocks: (B:58:0x0104, B:59:0x0106, B:61:0x010c, B:67:0x0119, B:69:0x0120, B:70:0x0125, B:73:0x0130, B:75:0x0134, B:77:0x013a, B:80:0x0142, B:81:0x015b, B:82:0x015c, B:88:0x0171, B:90:0x0175, B:92:0x017b, B:93:0x017f, B:94:0x0197, B:43:0x00ab, B:45:0x00b1, B:54:0x00d5, B:95:0x0198, B:98:0x01a3), top: B:113:0x00ab, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0197 A[Catch: all -> 0x0113, TryCatch #2 {all -> 0x0113, blocks: (B:58:0x0104, B:59:0x0106, B:61:0x010c, B:67:0x0119, B:69:0x0120, B:70:0x0125, B:73:0x0130, B:75:0x0134, B:77:0x013a, B:80:0x0142, B:81:0x015b, B:82:0x015c, B:88:0x0171, B:90:0x0175, B:92:0x017b, B:93:0x017f, B:94:0x0197, B:43:0x00ab, B:45:0x00b1, B:54:0x00d5, B:95:0x0198, B:98:0x01a3), top: B:113:0x00ab, inners: #0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(d dVar, String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        VideoCardManager$checkPreloadCardData$1 videoCardManager$checkPreloadCardData$1;
        Object obj;
        String str3;
        String str4;
        v3b v3bVarM;
        String str5;
        AppCompatActivity appCompatActivity;
        AppCompatActivity appCompatActivity2;
        Object obj2;
        v3b v3bVar;
        Unit unit;
        Object obj3;
        BaseResp baseResp;
        kotlinx.coroutines.sync.a aVar = dVar.f2168i;
        if (continuationImpl instanceof VideoCardManager$checkPreloadCardData$1) {
            videoCardManager$checkPreloadCardData$1 = (VideoCardManager$checkPreloadCardData$1) continuationImpl;
            int i2 = videoCardManager$checkPreloadCardData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                videoCardManager$checkPreloadCardData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                videoCardManager$checkPreloadCardData$1 = new VideoCardManager$checkPreloadCardData$1(dVar, continuationImpl);
            }
        } else {
            videoCardManager$checkPreloadCardData$1 = new VideoCardManager$checkPreloadCardData$1(dVar, continuationImpl);
        }
        Object objP1 = videoCardManager$checkPreloadCardData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = videoCardManager$checkPreloadCardData$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(objP1);
                videoCardManager$checkPreloadCardData$1.L$0 = str;
                str3 = str2;
                videoCardManager$checkPreloadCardData$1.L$1 = str3;
                videoCardManager$checkPreloadCardData$1.label = 1;
                if (aVar.a(videoCardManager$checkPreloadCardData$1) != coroutine_suspended) {
                    str4 = str;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                str3 = (String) videoCardManager$checkPreloadCardData$1.L$1;
                str4 = (String) videoCardManager$checkPreloadCardData$1.L$0;
                kotlin.b.b(objP1);
            } else {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v3bVar = (v3b) videoCardManager$checkPreloadCardData$1.L$4;
                appCompatActivity = (AppCompatActivity) videoCardManager$checkPreloadCardData$1.L$2;
                str5 = (String) videoCardManager$checkPreloadCardData$1.L$0;
                try {
                    kotlin.b.b(objP1);
                    str4 = str5;
                    v3bVarM = v3bVar;
                    appCompatActivity2 = appCompatActivity;
                } catch (Exception e) {
                    e = e;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    if (dVar.t(str5)) {
                        unit = Unit.a;
                        obj3 = null;
                    } else {
                        rv.C("VideoCardManager", e.toString());
                        dVar.d(appCompatActivity, v3bVar.a, v3bVar.b, null, true);
                        unit = Unit.a;
                        obj3 = null;
                    }
                    aVar.b(obj3);
                    return unit;
                }
            }
            try {
                baseResp = (BaseResp) objP1;
                if (dVar.t(str4)) {
                    Unit unit2 = Unit.a;
                    aVar.b(null);
                    return unit2;
                }
                if (baseResp == null && baseResp.isResponceOk()) {
                    try {
                        dVar.d(appCompatActivity2, v3bVarM.a, v3bVarM.b, (VideoCardData) baseResp.data, false);
                    } catch (Exception e2) {
                        if (e2 instanceof CancellationException) {
                            throw e2;
                        }
                        if (dVar.t(str4)) {
                            unit = Unit.a;
                            obj3 = null;
                            aVar.b(obj3);
                            return unit;
                        }
                        rv.C("VideoCardManager", "checkPreloadCardData build view error=" + e2);
                        dVar.d(appCompatActivity2, v3bVarM.a, v3bVarM.b, null, false);
                    }
                } else {
                    dVar.d(appCompatActivity2, v3bVarM.a, v3bVarM.b, null, false);
                }
                obj2 = null;
                aVar.b(obj2);
                return Unit.a;
            } catch (Exception e3) {
                e = e3;
                appCompatActivity = appCompatActivity2;
                str5 = str4;
                v3bVar = v3bVarM;
                if (e instanceof CancellationException) {
                    throw e;
                }
                if (dVar.t(str5)) {
                    unit = Unit.a;
                    obj3 = null;
                } else {
                    rv.C("VideoCardManager", e.toString());
                    dVar.d(appCompatActivity, v3bVar.a, v3bVar.b, null, true);
                    unit = Unit.a;
                    obj3 = null;
                }
                aVar.b(obj3);
                return unit;
            }
            if (dVar.t(str4)) {
                Unit unit3 = Unit.a;
                aVar.b(null);
                return unit3;
            }
            AppCompatActivity appCompatActivity3 = dVar.g;
            if (appCompatActivity3 == null) {
                Unit unit4 = Unit.a;
                aVar.b(null);
                return unit4;
            }
            if (appCompatActivity3.isFinishing() || appCompatActivity3.isDestroyed()) {
                obj = null;
                try {
                    Unit unit5 = Unit.a;
                    aVar.b(null);
                    return unit5;
                } catch (Throwable th) {
                    th = th;
                    aVar.b(obj);
                    throw th;
                }
            }
            VideoCardConfig videoCardConfig = dVar.c;
            if (videoCardConfig != null) {
                try {
                    v3bVarM = dVar.m();
                    if (v3bVarM != null) {
                        u3b u3bVar = (u3b) dVar.p().get(v3bVarM.a);
                        if (u3bVar != null && (!u3bVar.a().isEmpty() || u3bVar.f != null)) {
                            Unit unit6 = Unit.a;
                            aVar.b(null);
                            return unit6;
                        }
                        try {
                            n3b n3bVarC = qp.c();
                            String card_id = v3bVarM.b.getCard_id();
                            videoCardManager$checkPreloadCardData$1.L$0 = str4;
                            videoCardManager$checkPreloadCardData$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            videoCardManager$checkPreloadCardData$1.L$2 = appCompatActivity3;
                            videoCardManager$checkPreloadCardData$1.L$3 = SpillingKt.nullOutSpilledVariable(videoCardConfig);
                            videoCardManager$checkPreloadCardData$1.L$4 = v3bVarM;
                            videoCardManager$checkPreloadCardData$1.L$5 = SpillingKt.nullOutSpilledVariable(u3bVar);
                            videoCardManager$checkPreloadCardData$1.I$0 = 0;
                            videoCardManager$checkPreloadCardData$1.label = 2;
                            objP1 = n3bVarC.P1(str4, card_id, str3, videoCardManager$checkPreloadCardData$1);
                            if (objP1 != coroutine_suspended) {
                                appCompatActivity2 = appCompatActivity3;
                                baseResp = (BaseResp) objP1;
                                if (dVar.t(str4)) {
                                    Unit unit7 = Unit.a;
                                    aVar.b(null);
                                    return unit7;
                                }
                                if (baseResp == null) {
                                    dVar.d(appCompatActivity2, v3bVarM.a, v3bVarM.b, null, false);
                                } else {
                                    dVar.d(appCompatActivity2, v3bVarM.a, v3bVarM.b, null, false);
                                }
                            }
                            return coroutine_suspended;
                        } catch (Exception e4) {
                            e = e4;
                            str5 = str4;
                            appCompatActivity = appCompatActivity3;
                            v3bVar = v3bVarM;
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            if (dVar.t(str5)) {
                                unit = Unit.a;
                                obj3 = null;
                            } else {
                                rv.C("VideoCardManager", e.toString());
                                dVar.d(appCompatActivity, v3bVar.a, v3bVar.b, null, true);
                                unit = Unit.a;
                                obj3 = null;
                            }
                            aVar.b(obj3);
                            return unit;
                        }
                    }
                    if (!dVar.n().isEmpty()) {
                        dVar.n().clear();
                    }
                    obj2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    obj = null;
                    aVar.b(obj);
                    throw th;
                }
            } else {
                obj2 = null;
            }
            aVar.b(obj2);
            return Unit.a;
        } catch (Throwable th3) {
            th = th3;
            obj = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
    
        if (r15 == r2) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(com.newleaf.app.android.victor.player.ad.d r11, java.lang.String r12, long r13, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            kotlinx.coroutines.sync.a r0 = r11.j
            boolean r1 = r15 instanceof com.newleaf.app.android.victor.player.ad.VideoCardManager$getOrDownloadCardAudioFile$1
            if (r1 == 0) goto L15
            r1 = r15
            com.newleaf.app.android.victor.player.ad.VideoCardManager$getOrDownloadCardAudioFile$1 r1 = (com.newleaf.app.android.victor.player.ad.VideoCardManager$getOrDownloadCardAudioFile$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.newleaf.app.android.victor.player.ad.VideoCardManager$getOrDownloadCardAudioFile$1 r1 = new com.newleaf.app.android.victor.player.ad.VideoCardManager$getOrDownloadCardAudioFile$1
            r1.<init>(r11, r15)
        L1a:
            java.lang.Object r15 = r1.result
            java.lang.Object r2 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            r6 = 2
            r7 = 1
            r8 = 0
            if (r3 == 0) goto L49
            if (r3 == r7) goto L3f
            if (r3 != r6) goto L39
            java.lang.Object r11 = r1.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.b.b(r15)     // Catch: java.lang.Throwable -> L36
            goto La5
        L36:
            r11 = move-exception
            goto La9
        L39:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r8
        L3f:
            long r13 = r1.J$0
            java.lang.Object r12 = r1.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.b.b(r15)
            goto L70
        L49:
            kotlin.b.b(r15)
            java.io.File r15 = c(r12)
            boolean r3 = r15.exists()
            if (r3 == 0) goto L5f
            long r9 = r15.length()
            int r3 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r3 <= 0) goto L5f
            goto L60
        L5f:
            r15 = r8
        L60:
            if (r15 == 0) goto L63
            return r15
        L63:
            r1.L$0 = r12
            r1.J$0 = r13
            r1.label = r7
            java.lang.Object r15 = r0.a(r1)
            if (r15 != r2) goto L70
            goto La4
        L70:
            java.io.File r15 = c(r12)     // Catch: java.lang.Throwable -> L36
            boolean r3 = r15.exists()     // Catch: java.lang.Throwable -> L36
            if (r3 == 0) goto L83
            long r9 = r15.length()     // Catch: java.lang.Throwable -> L36
            int r3 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r3 <= 0) goto L83
            goto L84
        L83:
            r15 = r8
        L84:
            if (r15 == 0) goto L8a
            r0.b(r8)
            return r15
        L8a:
            boolean r15 = r11.s(r13, r12)     // Catch: java.lang.Throwable -> L36
            if (r15 != 0) goto L94
            r0.b(r8)
            return r8
        L94:
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Throwable -> L36
            r1.L$0 = r15     // Catch: java.lang.Throwable -> L36
            r1.J$0 = r13     // Catch: java.lang.Throwable -> L36
            r1.label = r6     // Catch: java.lang.Throwable -> L36
            java.io.File r15 = r11.i(r12, r13, r1)     // Catch: java.lang.Throwable -> L36
            if (r15 != r2) goto La5
        La4:
            return r2
        La5:
            r0.b(r8)
            return r15
        La9:
            r0.b(r8)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.ad.d.b(com.newleaf.app.android.victor.player.ad.d, java.lang.String, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    public static File c(String str) {
        Object objH;
        String strC = e94.C(str);
        String str2 = null;
        if (strC.length() <= 0) {
            strC = null;
        }
        if (strC == null) {
            strC = String.valueOf(str.hashCode());
        }
        try {
            px8 px8Var = Result.Companion;
            String lastPathSegment = Uri.parse(str).getLastPathSegment();
            objH = Result.m806constructorimpl(lastPathSegment != null ? StringsKt.n0('.', lastPathSegment, "") : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        String str3 = (String) objH;
        if (str3 == null) {
            str2 = "mp3";
        } else {
            int length = str3.length();
            if (1 <= length && length < 9) {
                int i2 = 0;
                while (true) {
                    if (i2 >= str3.length()) {
                        str2 = str3;
                        break;
                    }
                    if (!Character.isLetterOrDigit(str3.charAt(i2))) {
                        break;
                    }
                    i2++;
                }
            }
            if (str2 == null) {
                str2 = "mp3";
            }
        }
        return new File(new File(AppConfig.INSTANCE.getApplication().getCacheDir(), "multifunction_card_audio"), js1.i(strC, ".", str2));
    }

    public static String o(HallBookBean hallBookBean) {
        StartPlay start_play;
        String play_info;
        List listA;
        PlayInfo playInfo;
        if (hallBookBean == null || (start_play = hallBookBean.getStart_play()) == null || (play_info = start_play.getPlay_info()) == null || (listA = rq8.a(play_info)) == null || (playInfo = (PlayInfo) CollectionsKt.R(0, listA)) == null) {
            return null;
        }
        return playInfo.getPlayURL();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0049 A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:5:0x0007, B:7:0x0011, B:9:0x0017, B:11:0x001d, B:16:0x002c, B:18:0x0032, B:19:0x0036, B:21:0x003d, B:28:0x004e, B:30:0x0054, B:37:0x0065, B:39:0x006b, B:46:0x007c, B:48:0x0082, B:55:0x0093, B:54:0x008e, B:45:0x0077, B:36:0x0060, B:27:0x0049, B:60:0x00a1, B:62:0x00a7, B:64:0x00ad, B:66:0x00b3, B:68:0x00b9, B:70:0x00bf, B:72:0x00c5), top: B:78:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060 A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:5:0x0007, B:7:0x0011, B:9:0x0017, B:11:0x001d, B:16:0x002c, B:18:0x0032, B:19:0x0036, B:21:0x003d, B:28:0x004e, B:30:0x0054, B:37:0x0065, B:39:0x006b, B:46:0x007c, B:48:0x0082, B:55:0x0093, B:54:0x008e, B:45:0x0077, B:36:0x0060, B:27:0x0049, B:60:0x00a1, B:62:0x00a7, B:64:0x00ad, B:66:0x00b3, B:68:0x00b9, B:70:0x00bf, B:72:0x00c5), top: B:78:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0077 A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:5:0x0007, B:7:0x0011, B:9:0x0017, B:11:0x001d, B:16:0x002c, B:18:0x0032, B:19:0x0036, B:21:0x003d, B:28:0x004e, B:30:0x0054, B:37:0x0065, B:39:0x006b, B:46:0x007c, B:48:0x0082, B:55:0x0093, B:54:0x008e, B:45:0x0077, B:36:0x0060, B:27:0x0049, B:60:0x00a1, B:62:0x00a7, B:64:0x00ad, B:66:0x00b3, B:68:0x00b9, B:70:0x00bf, B:72:0x00c5), top: B:78:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x008e A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:5:0x0007, B:7:0x0011, B:9:0x0017, B:11:0x001d, B:16:0x002c, B:18:0x0032, B:19:0x0036, B:21:0x003d, B:28:0x004e, B:30:0x0054, B:37:0x0065, B:39:0x006b, B:46:0x007c, B:48:0x0082, B:55:0x0093, B:54:0x008e, B:45:0x0077, B:36:0x0060, B:27:0x0049, B:60:0x00a1, B:62:0x00a7, B:64:0x00ad, B:66:0x00b3, B:68:0x00b9, B:70:0x00bf, B:72:0x00c5), top: B:78:0x0007 }] */
    public static VipSubscribeVideoCardContent v(JsonObject jsonObject) {
        String normal_background_img;
        String button_background_img;
        String button_text;
        JsonElement cardData;
        JsonObject asJsonObject;
        if (jsonObject != null) {
            try {
                Gson gson = qc4.a;
                VipSubscribeVideoCardContent vipSubscribeVideoCardContent = (VipSubscribeVideoCardContent) gson.fromJson((JsonElement) jsonObject, VipSubscribeVideoCardContent.class);
                VipSubscribeVideoCardContent vipSubscribeVideoCardContent2 = (vipSubscribeVideoCardContent == null || (cardData = vipSubscribeVideoCardContent.getCardData()) == null || (asJsonObject = cardData.getAsJsonObject()) == null) ? null : (VipSubscribeVideoCardContent) gson.fromJson((JsonElement) asJsonObject, VipSubscribeVideoCardContent.class);
                if (vipSubscribeVideoCardContent2 != null) {
                    VipSkuDetail product = vipSubscribeVideoCardContent2.getProduct();
                    if (product == null) {
                        product = vipSubscribeVideoCardContent.getProduct();
                    }
                    VipSkuDetail vipSkuDetail = product;
                    String normal_background_img2 = vipSubscribeVideoCardContent2.getNormal_background_img();
                    if (normal_background_img2 == null) {
                        normal_background_img2 = vipSubscribeVideoCardContent.getNormal_background_img();
                    } else {
                        if (normal_background_img2.length() <= 0) {
                            normal_background_img2 = null;
                        }
                        if (normal_background_img2 == null) {
                            normal_background_img2 = vipSubscribeVideoCardContent.getNormal_background_img();
                        }
                    }
                    String str = normal_background_img2;
                    String button_background_img2 = vipSubscribeVideoCardContent2.getButton_background_img();
                    if (button_background_img2 == null) {
                        button_background_img2 = vipSubscribeVideoCardContent.getButton_background_img();
                    } else {
                        if (button_background_img2.length() <= 0) {
                            button_background_img2 = null;
                        }
                        if (button_background_img2 == null) {
                            button_background_img2 = vipSubscribeVideoCardContent.getButton_background_img();
                        }
                    }
                    String str2 = button_background_img2;
                    String button_text2 = vipSubscribeVideoCardContent2.getButton_text();
                    if (button_text2 == null) {
                        button_text2 = vipSubscribeVideoCardContent.getButton_text();
                    } else {
                        if (button_text2.length() <= 0) {
                            button_text2 = null;
                        }
                        if (button_text2 == null) {
                            button_text2 = vipSubscribeVideoCardContent.getButton_text();
                        }
                    }
                    String str3 = button_text2;
                    String button_text_color = vipSubscribeVideoCardContent2.getButton_text_color();
                    if (button_text_color == null) {
                        button_text_color = vipSubscribeVideoCardContent.getButton_text_color();
                    } else {
                        if (button_text_color.length() <= 0) {
                            button_text_color = null;
                        }
                        if (button_text_color == null) {
                            button_text_color = vipSubscribeVideoCardContent.getButton_text_color();
                        }
                    }
                    VipSubscribeVideoCardContent vipSubscribeVideoCardContentCopy$default = VipSubscribeVideoCardContent.copy$default(vipSubscribeVideoCardContent2, vipSkuDetail, str, str2, str3, button_text_color, null, 32, null);
                    if (vipSubscribeVideoCardContentCopy$default != null) {
                        vipSubscribeVideoCardContent = vipSubscribeVideoCardContentCopy$default;
                    }
                }
                if (vipSubscribeVideoCardContent != null && (((normal_background_img = vipSubscribeVideoCardContent.getNormal_background_img()) != null && normal_background_img.length() != 0) || (((button_background_img = vipSubscribeVideoCardContent.getButton_background_img()) != null && button_background_img.length() != 0) || (((button_text = vipSubscribeVideoCardContent.getButton_text()) != null && button_text.length() != 0) || vipSubscribeVideoCardContent.getProduct() != null)))) {
                    return vipSubscribeVideoCardContent;
                }
            } catch (Exception e) {
                yz0.n(e, "parseVipSubscribeVideoCardContent error=", "VideoCardManager");
                return null;
            }
        }
        return null;
    }

    public final void A() {
        try {
            com.newleaf.app.android.victor.interackPlayer.bgm.a aVar = this.r;
            if (aVar != null) {
                aVar.setOnPreparedListener(null);
            }
            com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = this.r;
            if (aVar2 != null) {
                aVar2.setOnErrorListener(null);
            }
            com.newleaf.app.android.victor.interackPlayer.bgm.a aVar3 = this.r;
            if (aVar3 != null) {
                aVar3.release();
            }
        } catch (Exception e) {
            yz0.n(e, "card audio bgm release error=", "VideoCardManager");
        }
        this.r = null;
        this.q = null;
        this.s = false;
    }

    public final void B(EpisodeEntity episodeEntity) {
        u3b u3bVar;
        if (episodeEntity.getIsShowAd() && (u3bVar = (u3b) p().get(episodeEntity.getNativeAdId())) != null) {
            BaseVideoCardView baseVideoCardView = u3bVar.f;
            if (baseVideoCardView != null && !baseVideoCardView.k) {
                baseVideoCardView.k("swipe_up");
            }
            BaseVideoCardView baseVideoCardView2 = u3bVar.f;
            if (baseVideoCardView2 != null) {
                baseVideoCardView2.d();
            }
            u3bVar.f = null;
            if (u3bVar.a().isEmpty()) {
                p().remove(episodeEntity.getNativeAdId());
            }
            x(l());
        }
    }

    public final void C() {
        try {
            com.newleaf.app.android.victor.interackPlayer.bgm.a aVar = this.r;
            if (aVar == null || aVar.isPlaying()) {
                return;
            }
            aVar.start();
        } catch (Exception e) {
            yz0.n(e, "card audio bgm start error=", "VideoCardManager");
        }
    }

    public final void D(u3b u3bVar, ya yaVar, li1 li1Var) {
        String strK = k();
        if (u3bVar == null || strK == null || strK.length() == 0) {
            li1Var.invoke();
            return;
        }
        this.a.h(null, new l7a(li1Var, 11), new VideoCardManager$tryAgainCommonData$2(u3bVar, strK, this, yaVar, null));
    }

    public final void E(u3b u3bVar, fe feVar, uy7 uy7Var) {
        String strK = k();
        if (u3bVar == null || strK == null || strK.length() == 0) {
            uy7Var.invoke();
            return;
        }
        this.a.h(null, new l7a(uy7Var, 12), new VideoCardManager$tryAgainRecommendData$2(u3bVar, this, strK, feVar, null));
    }

    public final void F(u3b u3bVar, ya yaVar, yy8 yy8Var) {
        String strK = k();
        if (u3bVar == null || strK == null || strK.length() == 0) {
            yy8Var.invoke();
            return;
        }
        this.a.h(null, new l7a(yy8Var, 9), new VideoCardManager$tryAgainRewardData$2(u3bVar, strK, this, yaVar, null));
    }

    public final void G(u3b u3bVar, qpa qpaVar, ohb ohbVar) {
        String strK = k();
        if (u3bVar == null || strK == null || strK.length() == 0) {
            ohbVar.invoke();
            return;
        }
        this.a.h(null, new l7a(ohbVar, 10), new VideoCardManager$tryAgainVipSubscribeData$2(this, u3bVar, strK, qpaVar, null));
    }

    public final void d(AppCompatActivity appCompatActivity, String str, VideoCardConfigItem videoCardConfigItem, VideoCardData videoCardData, boolean z) {
        int component_type = videoCardConfigItem.getComponent_type();
        if (component_type == 1) {
            Map mapP = p();
            u3b u3bVar = new u3b(videoCardData, videoCardConfigItem, z);
            JsonObject card_data = videoCardData != null ? videoCardData.getCard_data() : null;
            if (card_data != null) {
                CommonVideoCardData commonVideoCardData = (CommonVideoCardData) qc4.a.fromJson((JsonElement) card_data, CommonVideoCardData.class);
                if (commonVideoCardData != null) {
                    CommonVideoCardView commonVideoCardView = new CommonVideoCardView(appCompatActivity, null);
                    commonVideoCardView.setCacheData(u3bVar);
                    commonVideoCardView.setVideoCardManager(this);
                    commonVideoCardView.setItem(commonVideoCardData);
                    commonVideoCardView.setCountdownValue(videoCardData.getRequest_delay_seconds());
                    u3bVar.a().add(commonVideoCardView);
                }
            } else {
                CommonVideoCardView commonVideoCardView2 = new CommonVideoCardView(appCompatActivity, null);
                commonVideoCardView2.setCacheData(u3bVar);
                commonVideoCardView2.setVideoCardManager(this);
                u3bVar.a().add(commonVideoCardView2);
            }
            mapP.put(str, u3bVar);
        } else if (component_type == 2) {
            Map mapP2 = p();
            u3b u3bVar2 = new u3b(videoCardData, videoCardConfigItem, z);
            VipSubscribeVideoCardContent vipSubscribeVideoCardContentV = v(videoCardData != null ? videoCardData.getCard_data() : null);
            VipSubscribeVideoCardView vipSubscribeVideoCardView = new VipSubscribeVideoCardView(appCompatActivity, null);
            vipSubscribeVideoCardView.setCacheData(u3bVar2);
            vipSubscribeVideoCardView.setVideoCardManager(this);
            vipSubscribeVideoCardView.setItem(vipSubscribeVideoCardContentV);
            vipSubscribeVideoCardView.setCountdownValue(videoCardData != null ? videoCardData.getRequest_delay_seconds() : vipSubscribeVideoCardView.getCountdownValue());
            u3bVar2.a().add(vipSubscribeVideoCardView);
            mapP2.put(str, u3bVar2);
        } else if (component_type == 4) {
            Map mapP3 = p();
            u3b u3bVar3 = new u3b(videoCardData, videoCardConfigItem, z);
            JsonObject card_data2 = videoCardData != null ? videoCardData.getCard_data() : null;
            if (card_data2 != null) {
                RewardVideoCardContent rewardVideoCardContent = (RewardVideoCardContent) qc4.a.fromJson((JsonElement) card_data2, RewardVideoCardContent.class);
                if (rewardVideoCardContent != null) {
                    RewardVideoCardView rewardVideoCardView = new RewardVideoCardView(appCompatActivity, null);
                    rewardVideoCardView.setCacheData(u3bVar3);
                    rewardVideoCardView.setVideoCardManager(this);
                    rewardVideoCardView.setItem(rewardVideoCardContent);
                    rewardVideoCardView.setCountdownValue(videoCardData.getRequest_delay_seconds());
                    u3bVar3.a().add(rewardVideoCardView);
                }
            } else {
                RewardVideoCardView rewardVideoCardView2 = new RewardVideoCardView(appCompatActivity, null);
                rewardVideoCardView2.setCacheData(u3bVar3);
                rewardVideoCardView2.setVideoCardManager(this);
                u3bVar3.a().add(rewardVideoCardView2);
            }
            mapP3.put(str, u3bVar3);
        } else if (component_type == 5) {
            Map mapP4 = p();
            u3b u3bVar4 = new u3b(videoCardData, videoCardConfigItem, z);
            JsonObject card_data3 = videoCardData != null ? videoCardData.getCard_data() : null;
            if (card_data3 != null) {
                List<HallBookBean> book_list = ((RecommendVideoCardData) qc4.a.fromJson((JsonElement) card_data3, RecommendVideoCardData.class)).getBook_list();
                if (book_list != null) {
                    Iterator<T> it = book_list.iterator();
                    while (it.hasNext()) {
                        h(appCompatActivity, (HallBookBean) it.next(), u3bVar4, videoCardData.getRequest_delay_seconds());
                    }
                }
            } else {
                PlayerRecommendVideoCardView playerRecommendVideoCardView = new PlayerRecommendVideoCardView(appCompatActivity, null);
                playerRecommendVideoCardView.setCacheData(u3bVar4);
                playerRecommendVideoCardView.setVideoCardManager(this);
                u3bVar4.a().add(playerRecommendVideoCardView);
            }
            mapP4.put(str, u3bVar4);
        }
        u3b u3bVar5 = (u3b) p().get(str);
        if (u3bVar5 == null) {
            videoCardConfigItem.getComponent_type();
            r(str, videoCardConfigItem, null);
            x(l());
        } else if (u3bVar5.a().isEmpty()) {
            r(str, videoCardConfigItem, u3bVar5);
            x(l());
        }
    }

    public final void e() {
        for (Map.Entry entry : p().entrySet()) {
            Iterator it = ((u3b) entry.getValue()).a().iterator();
            while (it.hasNext()) {
                ((BaseVideoCardView) it.next()).d();
            }
            ((u3b) entry.getValue()).a().clear();
            BaseVideoCardView baseVideoCardView = ((u3b) entry.getValue()).f;
            if (baseVideoCardView != null) {
                baseVideoCardView.d();
            }
            ((u3b) entry.getValue()).f = null;
        }
        p().clear();
        n().clear();
        ((LinkedHashSet) this.f.getValue()).clear();
    }

    public final void f(String str) {
        Object objH;
        if (str == null || str.length() == 0) {
            return;
        }
        if (Intrinsics.b(this.p, str) || Intrinsics.b(this.q, str)) {
            if (Intrinsics.b(this.p, str)) {
                this.p = null;
            }
            try {
                px8 px8Var = Result.Companion;
                File file = new File(str);
                if (!file.exists()) {
                    file = null;
                }
                objH = Result.m806constructorimpl(file != null ? Boolean.valueOf(file.delete()) : null);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                rv.C("VideoCardManager", "delete card audio cache error=" + thM809exceptionOrNullimpl);
            }
        }
    }

    public final void g(long j, String str) {
        if (s(j, str)) {
            this.v = null;
            this.w = null;
        }
    }

    public final void h(AppCompatActivity appCompatActivity, HallBookBean hallBookBean, u3b u3bVar, int i2) {
        PlayerRecommendVideoCardView playerRecommendVideoCardView = new PlayerRecommendVideoCardView(appCompatActivity, null);
        String strO = o(hallBookBean);
        playerRecommendVideoCardView.setCacheData(u3bVar);
        playerRecommendVideoCardView.setVideoCardManager(this);
        playerRecommendVideoCardView.setItem(hallBookBean);
        playerRecommendVideoCardView.setPlayerUrl(strO);
        playerRecommendVideoCardView.setCountdownValue(i2);
        u3bVar.a().add(playerRecommendVideoCardView);
    }

    /* JADX INFO: Removed unreachable split cross block B:214:0x0243 */
    /* JADX WARN: Code duplicated, block: B:108:0x018e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0195  */
    /* JADX WARN: Code duplicated, block: B:113:0x019d  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:170:0x0219  */
    /* JADX WARN: Code duplicated, block: B:171:0x021b A[Catch: all -> 0x009f, TryCatch #17 {all -> 0x009f, blocks: (B:23:0x0092, B:26:0x0099, B:27:0x009e, B:32:0x00a8, B:34:0x00ae, B:42:0x00c4, B:47:0x00ea, B:168:0x0212, B:171:0x021b, B:182:0x0244, B:183:0x0249, B:173:0x0222, B:175:0x0228, B:184:0x024a, B:60:0x0107, B:71:0x0126, B:73:0x012b, B:76:0x0133, B:77:0x0138, B:78:0x0139, B:80:0x013f, B:165:0x020d, B:166:0x0210), top: B:218:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0222 A[Catch: all -> 0x009f, TryCatch #17 {all -> 0x009f, blocks: (B:23:0x0092, B:26:0x0099, B:27:0x009e, B:32:0x00a8, B:34:0x00ae, B:42:0x00c4, B:47:0x00ea, B:168:0x0212, B:171:0x021b, B:182:0x0244, B:183:0x0249, B:173:0x0222, B:175:0x0228, B:184:0x024a, B:60:0x0107, B:71:0x0126, B:73:0x012b, B:76:0x0133, B:77:0x0138, B:78:0x0139, B:80:0x013f, B:165:0x020d, B:166:0x0210), top: B:218:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0239  */
    /* JADX WARN: Code duplicated, block: B:180:0x0240  */
    /* JADX WARN: Code duplicated, block: B:184:0x024a A[Catch: all -> 0x009f, TRY_LEAVE, TryCatch #17 {all -> 0x009f, blocks: (B:23:0x0092, B:26:0x0099, B:27:0x009e, B:32:0x00a8, B:34:0x00ae, B:42:0x00c4, B:47:0x00ea, B:168:0x0212, B:171:0x021b, B:182:0x0244, B:183:0x0249, B:173:0x0222, B:175:0x0228, B:184:0x024a, B:60:0x0107, B:71:0x0126, B:73:0x012b, B:76:0x0133, B:77:0x0138, B:78:0x0139, B:80:0x013f, B:165:0x020d, B:166:0x0210), top: B:218:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae A[Catch: all -> 0x009f, Exception -> 0x00a2, TRY_LEAVE, TryCatch #14 {Exception -> 0x00a2, blocks: (B:23:0x0092, B:26:0x0099, B:27:0x009e, B:32:0x00a8, B:34:0x00ae, B:42:0x00c4), top: B:218:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4 A[Catch: all -> 0x009f, Exception -> 0x00a2, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x00a2, blocks: (B:23:0x0092, B:26:0x0099, B:27:0x009e, B:32:0x00a8, B:34:0x00ae, B:42:0x00c4), top: B:218:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0 A[Catch: all -> 0x00fb, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x00fb, blocks: (B:46:0x00d0, B:59:0x0104), top: B:199:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104 A[Catch: all -> 0x00fb, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x00fb, blocks: (B:46:0x00d0, B:59:0x0104), top: B:199:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0114 A[Catch: all -> 0x01eb, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x01eb, blocks: (B:57:0x0100, B:66:0x0114, B:70:0x0123), top: B:202:0x0100 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x013f A[Catch: all -> 0x009f, Exception -> 0x00f7, TRY_LEAVE, TryCatch #4 {Exception -> 0x00f7, blocks: (B:47:0x00ea, B:60:0x0107, B:71:0x0126, B:73:0x012b, B:76:0x0133, B:77:0x0138, B:78:0x0139, B:80:0x013f), top: B:199:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0144  */
    /* JADX WARN: Code duplicated, block: B:86:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x014f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0157  */
    /* JADX WARN: Code duplicated, block: B:93:0x0163  */
    /* JADX WARN: Code duplicated, block: B:95:0x0167  */
    /* JADX WARN: Code duplicated, block: B:97:0x016d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0173  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bb, code lost:
    
        if (r17.u == r11) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
    
        r17.u = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c0, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f4, code lost:
    
        if (r17.u == r11) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0111, code lost:
    
        if (r17.u == r11) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0149, code lost:
    
        if (r17.u == r11) goto L39;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00d0, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.File i(java.lang.String r18, long r19, kotlin.coroutines.Continuation r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.ad.d.i(java.lang.String, long, kotlin.coroutines.Continuation):java.io.File");
    }

    public final void j() {
        String strK = k();
        if (strK == null) {
            return;
        }
        if ((this.c == null || !Intrinsics.b(this.d, strK)) && !Intrinsics.b(this.e, strK)) {
            String strL = l();
            if (k.k.q()) {
                return;
            }
            if ((this.c == null || !Intrinsics.b(this.d, strK)) && !Intrinsics.b(this.e, strK)) {
                this.e = strK;
                this.a.h(null, new t3b(0, strK, this), new VideoCardManager$getVideoCardConfig$6(strK, this, strL, null));
            }
        }
    }

    public final String k() {
        PlayletEntity playletEntity = this.a.E;
        if (playletEntity != null) {
            return playletEntity.getBook_id();
        }
        return null;
    }

    public final String l() {
        EpisodeEntity episodeEntityK = this.a.K();
        if (episodeEntityK != null) {
            return episodeEntityK.getChapter_id();
        }
        return null;
    }

    public final v3b m() {
        VideoCardConfig videoCardConfig;
        List<VideoCardConfigItem> card_list;
        Object next;
        VideoCardConfig videoCardConfig2 = this.c;
        if (videoCardConfig2 == null || videoCardConfig2.getTrigger_type() == 1 || (videoCardConfig = this.c) == null || !Intrinsics.b(this.d, k()) || videoCardConfig.getTrigger_type() != 2) {
            return null;
        }
        VideoCardDeliveryRules delivery_rules = videoCardConfig.getDelivery_rules();
        if ((delivery_rules != null ? delivery_rules.getFrequency() : 0) <= 0 || (card_list = videoCardConfig2.getCard_list()) == null) {
            return null;
        }
        k23 k23Var = new k23(card_list.iterator());
        while (true) {
            if (!k23Var.b.hasNext()) {
                next = null;
                break;
            }
            next = k23Var.next();
            IndexedValue indexedValue = (IndexedValue) next;
            Object obj = indexedValue.b;
            if (!((LinkedHashSet) this.f.getValue()).contains(do3.e(indexedValue.a, ((VideoCardConfigItem) obj).getCard_id(), "_"))) {
                VideoCardConfigItem videoCardConfigItem = (VideoCardConfigItem) obj;
                if (!videoCardConfigItem.getHasInsert() && (videoCardConfigItem.getComponent_type() != 2 || !xxa.a.p0())) {
                    break;
                }
            }
        }
        IndexedValue indexedValue2 = (IndexedValue) next;
        if (indexedValue2 == null) {
            return null;
        }
        VideoCardConfigItem videoCardConfigItem2 = (VideoCardConfigItem) indexedValue2.b;
        return new v3b(do3.e(indexedValue2.a, videoCardConfigItem2.getCard_id(), "_"), videoCardConfigItem2);
    }

    public final LinkedHashMap n() {
        return (LinkedHashMap) this.l.getValue();
    }

    public final Map p() {
        return (Map) this.b.getValue();
    }

    public final EpisodeEntity q(int i2) {
        h hVar = this.a;
        EpisodeEntity episodeEntity = (EpisodeEntity) gf8.z(i2, hVar.P());
        if (episodeEntity != null && episodeEntity.getViewType() == 0) {
            return episodeEntity;
        }
        EpisodeEntity episodeEntity2 = hVar.F;
        if (episodeEntity == null && episodeEntity2 != null && episodeEntity2.getViewType() == 0) {
            return episodeEntity2;
        }
        if (episodeEntity == null) {
            return null;
        }
        episodeEntity.getViewType();
        return null;
    }

    public final void r(String str, VideoCardConfigItem videoCardConfigItem, u3b u3bVar) {
        videoCardConfigItem.setHasInsert(true);
        ((LinkedHashSet) this.f.getValue()).add(str);
        if (u3bVar != null) {
            u3bVar.e = 0;
            Iterator it = u3bVar.a().iterator();
            while (it.hasNext()) {
                ((BaseVideoCardView) it.next()).d();
            }
            u3bVar.a().clear();
            BaseVideoCardView baseVideoCardView = u3bVar.f;
            if (baseVideoCardView != null) {
                baseVideoCardView.d();
            }
            u3bVar.f = null;
        }
        p().remove(str);
    }

    public final boolean s(long j, String str) {
        return this.x == j && Intrinsics.b(this.w, str);
    }

    public final boolean t(String str) {
        return !Intrinsics.b(str, k());
    }

    public final void u(BaseVideoCardView baseVideoCardView) {
        if (baseVideoCardView instanceof PlayerRecommendVideoCardView) {
            z(null);
            return;
        }
        String multifunction_card_audio_url = k.k.r().getMultifunction_card_audio_url();
        if (multifunction_card_audio_url == null) {
            multifunction_card_audio_url = "";
        }
        String str = multifunction_card_audio_url.length() > 0 ? multifunction_card_audio_url : null;
        if (str == null) {
            z(null);
            return;
        }
        if (this.n != baseVideoCardView || !Intrinsics.b(this.o, str)) {
            z(null);
        }
        this.n = baseVideoCardView;
        this.o = str;
        this.y = false;
        String str2 = this.p;
        if (str2 != null) {
            w(baseVideoCardView, str, str2);
            return;
        }
        if (this.v == baseVideoCardView && Intrinsics.b(this.w, str)) {
            return;
        }
        this.x++;
        long j = this.x;
        this.v = baseVideoCardView;
        this.w = str;
        String str3 = str;
        this.t = this.a.h(null, new qv0(2, j, this, str3), new VideoCardManager$onVideoCardViewShow$3(this, str3, j, null));
    }

    public final void w(final BaseVideoCardView baseVideoCardView, final String str, final String str2) {
        if (this.n == baseVideoCardView && Intrinsics.b(this.o, str) && !this.y && baseVideoCardView.isAttachedToWindow()) {
            if (this.r != null && Intrinsics.b(this.q, str2)) {
                if (this.s) {
                    C();
                    return;
                }
                return;
            }
            A();
            final long j = this.x;
            this.q = str2;
            this.s = false;
            final com.newleaf.app.android.victor.interackPlayer.bgm.a aVar = new com.newleaf.app.android.victor.interackPlayer.bgm.a();
            aVar.setLooping(true);
            aVar.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: q3b
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    d dVar = this.a;
                    long j2 = j;
                    BaseVideoCardView baseVideoCardView2 = baseVideoCardView;
                    String str3 = str;
                    a aVar2 = aVar;
                    String str4 = str2;
                    if (dVar.x == j2 && dVar.n == baseVideoCardView2 && Intrinsics.b(dVar.o, str3) && dVar.r == aVar2 && Intrinsics.b(dVar.q, str4) && baseVideoCardView2.isAttachedToWindow()) {
                        dVar.s = true;
                        if (dVar.y) {
                            return;
                        }
                        dVar.C();
                    }
                }
            });
            aVar.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: r3b
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
                    rv.C("VideoCardManager", "card audio bgm error what=" + i2 + ", extra=" + i3);
                    d dVar = this.a;
                    if (dVar.r != aVar) {
                        return true;
                    }
                    String str3 = dVar.q;
                    String str4 = str2;
                    if (!Intrinsics.b(str3, str4)) {
                        return true;
                    }
                    dVar.f(str4);
                    dVar.A();
                    return true;
                }
            });
            this.r = aVar;
            try {
                str2.getClass();
                aVar.setDataSource(str2);
                aVar.prepareAsync();
            } catch (Exception e) {
                rv.C("VideoCardManager", "card audio bgm setData error=" + e);
                f(str2);
                A();
            }
        }
    }

    public final void x(String str) {
        this.a.h(null, null, new VideoCardManager$preloadNextCardData$1(this, str, null));
    }

    public final void y(int i2, VideoCardDeliveryRules videoCardDeliveryRules) {
        EpisodeEntity episodeEntityQ = q(i2);
        if (episodeEntityQ == null) {
            return;
        }
        int serial_number = episodeEntityQ.getSerial_number();
        Integer numValueOf = videoCardDeliveryRules != null ? Integer.valueOf(videoCardDeliveryRules.getPaid_start()) : null;
        if (numValueOf == null || serial_number <= 0 || serial_number >= numValueOf.intValue()) {
            String chapter_id = episodeEntityQ.getChapter_id();
            if (chapter_id.length() == 0) {
                chapter_id = dv9.h("serial_", episodeEntityQ.getSerial_number());
            }
            if (n().containsKey(chapter_id)) {
                return;
            }
            n().put(chapter_id, new w3b(episodeEntityQ.getChapter_id(), serial_number));
            n().size();
        }
    }

    public final void z(BaseVideoCardView baseVideoCardView) {
        if (baseVideoCardView == null || this.n == baseVideoCardView) {
            this.x++;
            RealCall realCall = this.u;
            if (realCall != null) {
                realCall.cancel();
            }
            this.u = null;
            yt9 yt9Var = this.t;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            this.t = null;
            A();
            this.n = null;
            this.o = null;
            this.p = null;
            this.v = null;
            this.w = null;
            this.y = false;
        }
    }
}
