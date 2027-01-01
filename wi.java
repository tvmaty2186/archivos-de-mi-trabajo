package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.IPlayer;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.source.UrlSource;
import com.aliyun.thumbnail.ThumbnailHelper;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.util.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wi extends nq8 {
    public final Context F;
    public AliPlayer G;
    public Boolean H;
    public String I;
    public ThumbnailHelper J;
    public volatile Boolean K;
    public Surface L;
    public boolean M;
    public final ArrayList N;
    public long O;
    public int P;
    public long Q;
    public boolean R;
    public boolean S;
    public final HashMap T;

    public wi(Context context) {
        context.getClass();
        this.d = "";
        this.e = "";
        this.f3750h = true;
        this.f3751i = ReelScaleMode.SCALE_ASPECT_FILL;
        this.m = new oq8();
        this.n = Controller.UNKNOWN;
        this.p = -1;
        this.B = -1;
        this.C = true;
        this.F = context;
        this.N = new ArrayList();
        this.R = true;
        this.a = new TextureView(context);
        a().setSurfaceTextureListener(new si(this, 0));
        this.b = new mi(this);
        rv.S("PlayerCore", "create this=" + hashCode() + " " + AppConfig.INSTANCE.getInitAliPlayerSDK());
        this.T = new HashMap();
    }

    public final void A(float f) {
        oq8 oq8Var = this.m;
        if (oq8Var.b == f) {
            return;
        }
        oq8Var.b = f;
        AliPlayer aliPlayer = this.G;
        if (aliPlayer != null) {
            aliPlayer.setSpeed(f);
        }
        int iHashCode = hashCode();
        AliPlayer aliPlayer2 = this.G;
        int iHashCode2 = aliPlayer2 != null ? aliPlayer2.hashCode() : 0;
        rv.S("PlayerCore", "switchSpeed=" + f + ",t=" + iHashCode + ",p=" + iHashCode2 + ",u=" + this.e);
    }

    public final void B(ei1 ei1Var, boolean z) {
        int playerStatus;
        Float fValueOf;
        String currentVps;
        n();
        if (!this.D) {
            oq8 oq8Var = this.m;
            AliPlayer aliPlayer = this.G;
            if (aliPlayer == null || (currentVps = aliPlayer.getCurrentVps()) == null) {
                currentVps = "";
            }
            oq8Var.getClass();
            oq8Var.w = currentVps;
        }
        cq4 cq4Var = this.q;
        boolean z2 = false;
        if (cq4Var != null) {
            String str = this.d;
            AliPlayer aliPlayer2 = this.G;
            Long lValueOf = aliPlayer2 != null ? Long.valueOf(aliPlayer2.getPlayedDuration()) : null;
            Long lValueOf2 = Long.valueOf(this.j);
            int i2 = this.p;
            Boolean bool = this.H;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.b(bool, bool2)) {
                fValueOf = Float.valueOf(-1.0f);
            } else {
                AliPlayer aliPlayer3 = this.G;
                Object option = aliPlayer3 != null ? aliPlayer3.getOption(IPlayer.Option.DownloadBitrate) : null;
                fValueOf = option instanceof Float ? (Float) option : null;
            }
            if (!Intrinsics.b(this.H, bool2) && this.G != null && !Intrinsics.b(this.d, "")) {
                String str2 = this.f;
            }
            boolean z3 = this.z;
            AliPlayer aliPlayer4 = this.G;
            long duration = aliPlayer4 != null ? aliPlayer4.getDuration() : 0L;
            int i3 = this.P;
            AliPlayer aliPlayer5 = this.G;
            TrackInfo trackInfoCurrentTrack = aliPlayer5 != null ? aliPlayer5.currentTrack(TrackInfo.Type.TYPE_VIDEO) : null;
            cq4Var.G(str, lValueOf, lValueOf2, i2, fValueOf, z3, duration, i3, trackInfoCurrentTrack != null ? trackInfoCurrentTrack.videoBitrate / 1000 : 0, this.m);
        }
        if (this.G == null || Intrinsics.b(this.d, "")) {
            return;
        }
        int iHashCode = hashCode();
        AliPlayer aliPlayer6 = this.G;
        int iHashCode2 = aliPlayer6 != null ? aliPlayer6.hashCode() : 0;
        String str3 = this.e;
        boolean z4 = this.z;
        boolean zB = b();
        StringBuilder sbM = jl5.m(iHashCode, iHashCode2, "unbind,t=", ",p=", ",u=");
        dv9.y(sbM, str3, ",", z4, ",isInitHead=");
        sbM.append(zB);
        rv.S("PlayerCore", sbM.toString());
        AliPlayer aliPlayer7 = this.G;
        if (aliPlayer7 != null) {
            aliPlayer7.setOnPreparedListener(null);
            aliPlayer7.setOnTrackChangedListener(null);
            aliPlayer7.setOnInfoListener(null);
            aliPlayer7.setOnRenderingStartListener(null);
            aliPlayer7.setOnCompletionListener(null);
            aliPlayer7.setOnStateChangedListener(null);
            aliPlayer7.setOnSubtitleDisplayListener(null);
        }
        if (ei1Var != null) {
            String str4 = this.d;
            if (z && !this.S) {
                z2 = true;
            }
            str4.getClass();
            synchronized (ei1Var.a) {
                try {
                    AliPlayer aliPlayer8 = (AliPlayer) ei1Var.a.remove(str4);
                    if (aliPlayer8 != null) {
                        mi miVar = (mi) ei1Var.b.remove(Integer.valueOf(aliPlayer8.hashCode()));
                        if (!z2 || !pq8.b() || bxb.f389h != null || (playerStatus = aliPlayer8.getPlayerStatus()) < 2 || playerStatus == 7 || playerStatus == 5) {
                            String str5 = "RECYCLE";
                            if (miVar != null) {
                                miVar.a(aliPlayer8.hashCode());
                            }
                            bxb.g--;
                            ExecutorService executorService = bxb.d;
                            if (executorService != null) {
                                executorService.execute(new z4(aliPlayer8, str5));
                            }
                        } else {
                            if (miVar != null) {
                                miVar.a(aliPlayer8.hashCode());
                            }
                            bxb.g--;
                            aliPlayer8.setUserData(str4);
                            aliPlayer8.setSurface(null);
                            aliPlayer8.pause();
                            bxb.f389h = aliPlayer8;
                        }
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        r();
        rv.S("PlayerCore", "memInfo " + js5.b());
    }

    public final int g(ei1 ei1Var) {
        AliPlayer aliPlayer;
        AliPlayer aliPlayerCreateAliPlayer;
        Context context;
        if (Intrinsics.b(this.d, "") || this.n == Controller.UNKNOWN) {
            rv.C("PlayerCore", "bindVideoPlayer error uuidKey " + this.e + " " + this.n + "}");
            return -2;
        }
        AppConfig appConfig = AppConfig.INSTANCE;
        int initAliPlayerSDK = appConfig.getInitAliPlayerSDK();
        String str = this.e;
        if (initAliPlayerSDK != 2) {
            rv.C("PlayerCore", "Error bindVideoPlayer not init " + str + " " + this.n + "}");
            aa4 aa4Var = tt8.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("AliYunNot", 0);
            linkedHashMap.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(appConfig.getInitAliPlayerSDK()));
            linkedHashMap.put("uuidKey", this.d);
            linkedHashMap.put("currentController", this.n);
            linkedHashMap.put("bindPosition", Integer.valueOf(this.B));
            linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis()));
            Unit unit = Unit.a;
            aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
            return -3;
        }
        rv.S("PlayerCore", "bindVideoPlayer u=" + str + ",mode=" + this.f3751i + ",loop=" + this.c + ",st=" + this.g + " " + hashCode());
        r();
        if (ei1Var != null) {
            String str2 = this.d;
            mi miVar = this.b;
            if (miVar == null) {
                Intrinsics.h("playerReleaseListener");
                throw null;
            }
            str2.getClass();
            synchronized (ei1Var.a) {
                Object obj = ei1Var.a.get(str2);
                LinkedHashMap linkedHashMap2 = ei1Var.a;
                if (obj != null) {
                    linkedHashMap2.remove(str2);
                    ei1Var.a.put(str2, obj);
                    aliPlayer = (AliPlayer) obj;
                } else {
                    if (linkedHashMap2.size() == 3) {
                        AliPlayer aliPlayer2 = (AliPlayer) ei1Var.a.remove((String) ei1Var.a.keySet().iterator().next());
                        if (aliPlayer2 != null) {
                            String str3 = "GC";
                            mi miVar2 = (mi) ei1Var.b.remove(Integer.valueOf(aliPlayer2.hashCode()));
                            if (miVar2 != null) {
                                miVar2.a(aliPlayer2.hashCode());
                            }
                            bxb.g--;
                            ExecutorService executorService = bxb.d;
                            if (executorService != null) {
                                executorService.execute(new z4(aliPlayer2, str3));
                            }
                        }
                        rv.C("PlayerCore", "[Pool_Common] Pool already full " + ei1Var.c);
                    }
                    if (!pq8.b() || (aliPlayerCreateAliPlayer = bxb.f389h) == null) {
                        aliPlayerCreateAliPlayer = null;
                    } else if (Intrinsics.b(aliPlayerCreateAliPlayer.getUserData(), str2)) {
                        bxb.f389h = null;
                        bxb.g++;
                    } else {
                        AliPlayer aliPlayer3 = bxb.f389h;
                        if (aliPlayer3 != null) {
                            String str4 = "GC";
                            bxb.g--;
                            ExecutorService executorService2 = bxb.d;
                            if (executorService2 != null) {
                                executorService2.execute(new z4(aliPlayer3, str4));
                            }
                        }
                        bxb.f389h = null;
                        aliPlayerCreateAliPlayer = null;
                    }
                    if (aliPlayerCreateAliPlayer == null) {
                        Objects.toString(ei1Var.c);
                        WeakReference weakReference = bxb.e;
                        if (weakReference == null || (context = (Context) weakReference.get()) == null) {
                            aliPlayerCreateAliPlayer = null;
                        } else {
                            aliPlayerCreateAliPlayer = AliPlayerFactory.createAliPlayer(context);
                            aliPlayerCreateAliPlayer.setOption(2, !ox7.b() ? 1 : 0);
                            aliPlayerCreateAliPlayer.setTraceId(String.valueOf(xxa.a.z()));
                            bxb.g++;
                        }
                    }
                    aliPlayer = aliPlayerCreateAliPlayer;
                    if (aliPlayer == null) {
                        aliPlayer = null;
                    } else {
                        ei1Var.a.put(str2, aliPlayer);
                        ei1Var.b.put(Integer.valueOf(aliPlayer.hashCode()), miVar);
                    }
                }
            }
        } else {
            aliPlayer = null;
        }
        this.G = aliPlayer;
        if (aliPlayer == null) {
            dv9.v("bindVideoPlayer fail u=", this.e, "PlayerCore");
            return -3;
        }
        if (Intrinsics.b(aliPlayer.getUserData(), this.d)) {
            this.m.y = true;
            dv9.v("bindVideoPlayer from reuse u=", this.e, "PlayerCore");
        }
        this.m.a = System.currentTimeMillis();
        this.m.s = this.n.ordinal();
        AliPlayer aliPlayer4 = this.G;
        if (aliPlayer4 != null) {
            aliPlayer4.setOnPreparedListener(new li(this));
        }
        AliPlayer aliPlayer5 = this.G;
        if (aliPlayer5 != null) {
            aliPlayer5.setOnTrackChangedListener(new pi(this));
        }
        AliPlayer aliPlayer6 = this.G;
        if (aliPlayer6 != null) {
            aliPlayer6.setOnRenderingStartListener(new li(this));
        }
        AliPlayer aliPlayer7 = this.G;
        if (aliPlayer7 != null) {
            aliPlayer7.setOnInfoListener(new li(this));
        }
        AliPlayer aliPlayer8 = this.G;
        if (aliPlayer8 != null) {
            aliPlayer8.setOnErrorListener(new li(this));
        }
        AliPlayer aliPlayer9 = this.G;
        if (aliPlayer9 != null) {
            aliPlayer9.setOnCompletionListener(new li(this));
        }
        AliPlayer aliPlayer10 = this.G;
        if (aliPlayer10 != null) {
            aliPlayer10.setOnLoadingStatusListener(new qi(this));
        }
        AliPlayer aliPlayer11 = this.G;
        if (aliPlayer11 != null) {
            aliPlayer11.setOnStateChangedListener(new li(this));
        }
        AliPlayer aliPlayer12 = this.G;
        if (aliPlayer12 != null) {
            aliPlayer12.setOnAVNotSyncStatusListener(new ri(this));
        }
        AliPlayer aliPlayer13 = this.G;
        if (aliPlayer13 != null) {
            aliPlayer13.setOnSeekCompleteListener(new li(this));
        }
        AliPlayer aliPlayer14 = this.G;
        if (aliPlayer14 != null) {
            aliPlayer14.setOnVideoSizeChangedListener(new li(this));
        }
        AliPlayer aliPlayer15 = this.G;
        if (aliPlayer15 != null) {
            aliPlayer15.setOnTrackReadyListener(new li(this));
        }
        AliPlayer aliPlayer16 = this.G;
        if (aliPlayer16 != null) {
            aliPlayer16.setOnSubtitleDisplayListener(new oi(this));
        }
        AliPlayer aliPlayer17 = this.G;
        if (aliPlayer17 != null) {
            PlayerConfig config = aliPlayer17.getConfig();
            if (config != null) {
                config.mNetworkRetryCount = 1000;
                config.mNetworkTimeout = 5000;
                config.mStartBufferDuration = 100;
                config.mSelectTrackBufferMode = 1;
                config.mClearFrameWhenStop = true;
                config.mPositionTimerIntervalMs = 300;
                config.mMaxBufferDuration = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
                config.mMaxAllowedAbrVideoPixelNumber = 921600;
            } else {
                config = null;
            }
            aliPlayer17.setConfig(config);
        }
        this.C = false;
        if (!this.M) {
            x(null);
        }
        return 0;
    }

    public final void h() {
        Surface surface = this.L;
        if (surface != null) {
            surface.release();
        }
        this.L = null;
        this.d = "";
    }

    public final void i() {
        AliPlayer aliPlayer;
        String str;
        oq8 oq8Var = this.m;
        if (this.y && this.x) {
            String str2 = "";
            if (Intrinsics.b(this.d, "")) {
                return;
            }
            dv9.v("startPlayer callBack,u=", this.e, "PlayerCore");
            this.x = false;
            this.y = false;
            AliPlayer aliPlayer2 = this.G;
            oq8Var.c = aliPlayer2 != null ? aliPlayer2.getVideoWidth() : 0;
            AliPlayer aliPlayer3 = this.G;
            oq8Var.d = aliPlayer3 != null ? aliPlayer3.getVideoHeight() : 0;
            TextureView textureViewA = a();
            cq4 cq4Var = this.q;
            if (cq4Var != null) {
                cq4Var.B(textureViewA, this.B, this.d, oq8Var);
            }
            yp4 yp4Var = this.s;
            if (yp4Var != null) {
                yp4Var.k(oq8Var.c, oq8Var.d);
            }
            Pair pair = this.E;
            if (pair != null) {
                int iIntValue = ((Number) pair.component1()).intValue();
                String str3 = (String) pair.component2();
                rv.S("PlayerCore", "send cached header InStarted,trackIndex=" + iIntValue + ",u=" + this.e);
                xp4 xp4Var = this.v;
                if (xp4Var != null) {
                    String str4 = (String) this.T.get(Integer.valueOf(iIntValue));
                    if (str4 == null) {
                        str4 = oq8Var.q;
                    }
                    xp4Var.E(iIntValue, str3, str4);
                }
                this.E = null;
            }
            this.D = true;
            if (ox7.b != 0) {
                ox7.b = 0;
                g gVar = g.a;
                if (g.T()) {
                    g58 g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var.h(0, "player_oom_count_");
                }
                rv.S("PlayerDeviceBlacklist", "updateProcessOOMCount 0");
            }
            if (pq8.f == null) {
                g gVar2 = g.a;
                if (g.T() && (str = g.e) != null) {
                    str2 = str;
                }
                pq8.f = Boolean.valueOf(str2.length() > 0);
            }
            if (Intrinsics.b(pq8.f, Boolean.TRUE) || (aliPlayer = this.G) == null) {
                return;
            }
            aliPlayer.setOnRenderFrameCallback(new vi(this));
        }
    }

    public final void j() {
        TrackInfo trackInfoCurrentTrack;
        oq8 oq8Var = this.m;
        Boolean bool = this.H;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.b(bool, bool2) || Intrinsics.b(this.d, "") || this.C) {
            return;
        }
        this.H = bool2;
        int i2 = oq8Var.k;
        if (i2 != 0 || oq8Var.e == 0) {
            rv.S("PlayerCore", "Manual mode quaType=" + i2 + "  " + oq8Var.e);
        } else {
            if (pq8.a == null) {
                boolean z = false;
                if (xxa.a.c0()) {
                    UserSysConfigInfo userSysConfigInfoT = k.k.t();
                    Integer numValueOf = userSysConfigInfoT != null ? Integer.valueOf(userSysConfigInfoT.getDefaultDpi()) : null;
                    if ((numValueOf != null ? numValueOf.intValue() : 0) >= 720) {
                        z = true;
                    }
                }
                pq8.a = Boolean.valueOf(z);
            }
            if (Intrinsics.b(pq8.a, bool2)) {
                rv.S("PlayerCore", "Auto mode true  dpi=" + oq8Var.e + ",u=" + this.e);
                AliPlayer aliPlayer = this.G;
                if (aliPlayer != null) {
                    aliPlayer.selectTrack(-1);
                }
            } else {
                AliPlayer aliPlayer2 = this.G;
                if (aliPlayer2 != null && (trackInfoCurrentTrack = aliPlayer2.currentTrack(TrackInfo.Type.TYPE_VIDEO)) != null) {
                    AliPlayer aliPlayer3 = this.G;
                    if (aliPlayer3 != null) {
                        aliPlayer3.selectTrack(trackInfoCurrentTrack.index);
                    }
                    int i3 = trackInfoCurrentTrack.videoWidth;
                    int i4 = trackInfoCurrentTrack.videoHeight;
                    int i5 = trackInfoCurrentTrack.index;
                    String str = oq8Var.f3833h;
                    String str2 = this.e;
                    StringBuilder sbM = jl5.m(i3, i4, "Auto mode false current,w=", ",h=", ",i=");
                    y02.p(i5, ",defLang=", str, ",", sbM);
                    sbM.append(str2);
                    rv.S("PlayerCore", sbM.toString());
                }
            }
        }
        if (oq8Var.f3834i == 2 && oq8Var.g == 540) {
            int i6 = oq8Var.c;
            int i7 = oq8Var.d;
            double d = i6 * i7;
            int i8 = oq8Var.f;
            int i9 = oq8Var.e;
            if (d > ((double) (i8 * i9)) * 1.1d) {
                oq8Var.x = true;
                String str3 = this.e;
                StringBuilder sbM2 = jl5.m(i6, i7, "default resolution is lowest but not lowest bitrate,w*h=", Marker.ANY_MARKER, " defaultw*h=");
                dv9.r(i9, i8, Marker.ANY_MARKER, ",u=", sbM2);
                sbM2.append(str3);
                rv.C("PlayerCore", sbM2.toString());
            }
        }
        if (!this.A) {
            AliPlayer aliPlayer4 = this.G;
            if (!Intrinsics.b(aliPlayer4 != null ? aliPlayer4.getUserData() : null, CampaignEx.JSON_NATIVE_VIDEO_PAUSE)) {
                cq4 cq4Var = this.q;
                if (cq4Var != null) {
                    cq4Var.K(this.d);
                    return;
                }
                return;
            }
        }
        AliPlayer aliPlayer5 = this.G;
        if (aliPlayer5 != null) {
            aliPlayer5.pause();
        }
        this.p = 7;
        cq4 cq4Var2 = this.q;
        if (cq4Var2 != null) {
            cq4Var2.s(7, this.d);
        }
        dv9.v("Manual pause ", this.e, "PlayerCore");
    }

    public final int k() {
        AliPlayer aliPlayer = this.G;
        TrackInfo trackInfoCurrentTrack = aliPlayer != null ? aliPlayer.currentTrack(TrackInfo.Type.TYPE_VIDEO) : null;
        int i2 = trackInfoCurrentTrack != null ? trackInfoCurrentTrack.videoHeight : 0;
        if (i2 != 0) {
            return i2;
        }
        AliPlayer aliPlayer2 = this.G;
        if (aliPlayer2 != null) {
            return aliPlayer2.getVideoHeight();
        }
        return 0;
    }

    public final int l() {
        AliPlayer aliPlayer = this.G;
        TrackInfo trackInfoCurrentTrack = aliPlayer != null ? aliPlayer.currentTrack(TrackInfo.Type.TYPE_VIDEO) : null;
        int i2 = trackInfoCurrentTrack != null ? trackInfoCurrentTrack.videoWidth : 0;
        if (i2 != 0) {
            return i2;
        }
        AliPlayer aliPlayer2 = this.G;
        if (aliPlayer2 != null) {
            return aliPlayer2.getVideoWidth();
        }
        return 0;
    }

    public final TextureView m() {
        if (a().getParent() != null) {
            ViewParent parent = a().getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(a());
        }
        return a();
    }

    public final void n() {
        Object objH;
        Triple triple;
        String string;
        Object next;
        oq8 oq8Var = this.m;
        if (pq8.c()) {
            AliPlayer aliPlayer = this.G;
            String propertyString = aliPlayer != null ? aliPlayer.getPropertyString(IPlayer.PropertyKey.CONNECT_INFO) : null;
            if (propertyString == null || StringsKt.V(propertyString)) {
                return;
            }
            if (StringsKt.V(propertyString)) {
                triple = new Triple(0, "", "");
            } else {
                try {
                    px8 px8Var = Result.Companion;
                    JSONObject jSONObject = new JSONObject(propertyString);
                    int iB = m96.b(jSONObject.optDouble("openCost", 0.0d));
                    String strOptString = jSONObject.optString("ip");
                    String strOptString2 = jSONObject.optString("cdnVia");
                    strOptString2.getClass();
                    if (StringsKt.V(strOptString2)) {
                        string = "";
                    } else {
                        String strJ0 = StringsKt.j0('(', strOptString2, "");
                        string = StringsKt.x0(StringsKt.q0(')', strJ0, strJ0)).toString();
                    }
                    AliPlayer aliPlayer2 = this.G;
                    String propertyString2 = aliPlayer2 != null ? aliPlayer2.getPropertyString(IPlayer.PropertyKey.RESPONSE_INFO) : null;
                    if (string.length() == 0 && propertyString2 != null && !StringsKt.V(propertyString2)) {
                        JSONObject jSONObjectOptJSONObject = new JSONArray(propertyString2).optJSONObject(0);
                        String strOptString3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("response") : null;
                        if (strOptString3 == null) {
                            strOptString3 = "";
                        }
                        jt5 jt5Var = new jt5(strOptString3);
                        do {
                            if (!jt5Var.hasNext()) {
                                next = null;
                                break;
                            }
                            next = jt5Var.next();
                        } while (!d.y((String) next, "x-cdn-prov:", true));
                        String str = (String) next;
                        String string2 = str != null ? StringsKt.x0(StringsKt.k0(str, ":", str)).toString() : null;
                        string = string2 == null ? "" : string2;
                    }
                    objH = Result.m806constructorimpl(new Triple(Integer.valueOf(iB), strOptString, string));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Triple triple2 = new Triple(0, "", "");
                if (Result.m812isFailureimpl(objH)) {
                    objH = triple2;
                }
                triple = (Triple) objH;
            }
            int iIntValue = ((Number) triple.component1()).intValue();
            String str2 = (String) triple.component2();
            String str3 = (String) triple.component3();
            oq8Var.getClass();
            str3.getClass();
            oq8Var.t = str3;
            oq8Var.u = iIntValue;
            str2.getClass();
            oq8Var.v = str2;
        }
    }

    public final boolean o() {
        if (this.G == null || Intrinsics.b(this.d, "") || this.C) {
            rv.C("PlayerCore", "pausePlay,error t=" + hashCode() + ",u=" + this.e);
            return false;
        }
        this.A = true;
        if (!Intrinsics.b(this.H, Boolean.TRUE)) {
            int iHashCode = hashCode();
            AliPlayer aliPlayer = this.G;
            int iHashCode2 = aliPlayer != null ? aliPlayer.hashCode() : 0;
            String str = this.e;
            int i2 = this.p;
            Boolean bool = this.H;
            StringBuilder sbM = jl5.m(iHashCode, iHashCode2, "pausePlay,error t=", ",p=", ",u=");
            yz0.l(i2, str, ",s=", ",", sbM);
            sbM.append(bool);
            rv.C("PlayerCore", sbM.toString());
            return false;
        }
        if (this.p != 7) {
            this.p = 6;
            cq4 cq4Var = this.q;
            if (cq4Var != null) {
                cq4Var.s(6, this.d);
            }
        }
        AliPlayer aliPlayer2 = this.G;
        if (aliPlayer2 != null) {
            aliPlayer2.pause();
        }
        rv.S("PlayerCore", "pausePlay,u=" + this.e + ",s=" + this.p);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0117  */
    public final int p() {
        AliPlayer aliPlayer;
        AliPlayer aliPlayer2;
        Integer num = 0;
        String str = this.f;
        if (str == null || str.length() == 0) {
            int iHashCode = hashCode();
            AliPlayer aliPlayer3 = this.G;
            int iHashCode2 = aliPlayer3 != null ? aliPlayer3.hashCode() : 0;
            String str2 = this.e;
            StringBuilder sbM = jl5.m(iHashCode, iHashCode2, "prepare error URL_NULL this=", ",v=", ",u=");
            sbM.append(str2);
            rv.C("PlayerCore", sbM.toString());
            num = -1;
        } else if (this.G == null || Intrinsics.b(this.d, "") || this.C) {
            int iHashCode3 = hashCode();
            AliPlayer aliPlayer4 = this.G;
            int iHashCode4 = aliPlayer4 != null ? aliPlayer4.hashCode() : 0;
            String str3 = this.e;
            StringBuilder sbM2 = jl5.m(iHashCode3, iHashCode4, "prepare error videoPlayer null this=", ",v=", ",u=");
            sbM2.append(str3);
            rv.C("PlayerCore", sbM2.toString());
            num = -2;
        } else {
            Boolean bool = this.H;
            if (bool != null) {
                int i2 = this.p;
                int iHashCode5 = hashCode();
                AliPlayer aliPlayer5 = this.G;
                int iHashCode6 = aliPlayer5 != null ? aliPlayer5.hashCode() : 0;
                String str4 = this.e;
                StringBuilder sb = new StringBuilder("prepareVideoPlayer again ");
                sb.append(bool);
                sb.append(",s=");
                sb.append(i2);
                sb.append(" t=");
                dv9.r(iHashCode5, iHashCode6, ",v=", ",u=", sb);
                sb.append(str4);
                rv.C("PlayerCore", sb.toString());
            } else if (pq8.b()) {
                AliPlayer aliPlayer6 = this.G;
                Integer numValueOf = aliPlayer6 != null ? Integer.valueOf(aliPlayer6.getPlayerStatus()) : null;
                if ((numValueOf != null && numValueOf.intValue() == 2) || ((numValueOf != null && numValueOf.intValue() == 3) || ((numValueOf != null && numValueOf.intValue() == 4) || (numValueOf != null && numValueOf.intValue() == 6)))) {
                    int iHashCode7 = hashCode();
                    AliPlayer aliPlayer7 = this.G;
                    Integer numValueOf2 = aliPlayer7 != null ? Integer.valueOf(aliPlayer7.hashCode()) : null;
                    rv.C("PlayerCore", "prepareVideoPlayer already prepared or started s=" + numValueOf + " t=" + iHashCode7 + ",v=" + numValueOf2 + ",u=" + this.e);
                    this.y = true;
                    this.H = Boolean.TRUE;
                    IPlayer.ScaleMode scaleMode = this.f3751i == ReelScaleMode.SCALE_ASPECT_FILL ? IPlayer.ScaleMode.SCALE_ASPECT_FILL : IPlayer.ScaleMode.SCALE_ASPECT_FIT;
                    AliPlayer aliPlayer8 = this.G;
                    if ((aliPlayer8 != null ? aliPlayer8.getScaleMode() : null) != scaleMode && (aliPlayer2 = this.G) != null) {
                        aliPlayer2.setScaleMode(scaleMode);
                    }
                    if (numValueOf != null && numValueOf.intValue() == 6 && (aliPlayer = this.G) != null) {
                        aliPlayer.seekTo(0L, IPlayer.SeekMode.Inaccurate);
                    }
                } else {
                    num = null;
                }
            } else {
                num = null;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        this.H = Boolean.FALSE;
        oq8 oq8Var = this.m;
        int i3 = oq8Var.k;
        int i4 = oq8Var.e;
        int i5 = oq8Var.f;
        int i6 = oq8Var.g;
        String str5 = oq8Var.f3833h;
        int i7 = oq8Var.f3834i;
        int i8 = oq8Var.s;
        StringBuilder sbM3 = jl5.m(i3, i4, "setDefaultBandWidth QType=", ",defPixel=", Marker.ANY_MARKER);
        dv9.r(i5, i6, ",defDPi=", ",defLang=", sbM3);
        yz0.l(i7, str5, ",defType=", "*_", sbM3);
        sbM3.append(i8);
        rv.S("PlayerCore", sbM3.toString());
        if (oq8Var.f3834i == 2 && oq8Var.g == 540) {
            AliPlayer aliPlayer9 = this.G;
            if (aliPlayer9 != null) {
                aliPlayer9.setDefaultBandWidth(0);
            }
        } else {
            AliPlayer aliPlayer10 = this.G;
            if (aliPlayer10 != null) {
                aliPlayer10.setDefaultResolution(oq8Var.e * oq8Var.f);
            }
        }
        String strS = oq8Var.f3833h;
        if (strS == null || strS.length() == 0) {
            strS = null;
        }
        if (strS == null) {
            strS = r32.s();
        }
        oq8Var.f3833h = strS;
        String str6 = (strS.length() <= 0 || strS.equals("off")) ? null : strS;
        if (str6 != null) {
            if (d.y(str6, "zh", true)) {
                str6 = "zh";
            }
            AliPlayer aliPlayer11 = this.G;
            if (aliPlayer11 != null) {
                aliPlayer11.setDefaultSubtitleLanguage(str6);
            }
        }
        String str7 = oq8Var.f3833h;
        str7.getClass();
        oq8Var.q = str7;
        this.R = !Intrinsics.b(oq8Var.f3833h, "off");
        UrlSource urlSource = new UrlSource();
        urlSource.setUri(this.f);
        AliPlayer aliPlayer12 = this.G;
        if (aliPlayer12 != null) {
            aliPlayer12.setDataSource(urlSource);
            aliPlayer12.setScaleMode(this.f3751i == ReelScaleMode.SCALE_ASPECT_FILL ? IPlayer.ScaleMode.SCALE_ASPECT_FILL : IPlayer.ScaleMode.SCALE_ASPECT_FIT);
            aliPlayer12.setLoop(this.c);
            aliPlayer12.setSpeed(oq8Var.b);
        }
        long j = this.g;
        if (j > 0) {
            IPlayer.SeekMode seekMode = this.f3750h ? IPlayer.SeekMode.Accurate : IPlayer.SeekMode.Inaccurate;
            AliPlayer aliPlayer13 = this.G;
            if (aliPlayer13 != null) {
                aliPlayer13.setStartTime(j, seekMode);
            }
            rv.S("PlayerCore", "before prepare, seekMode=" + seekMode);
        }
        this.p = 1;
        AliPlayer aliPlayer14 = this.G;
        if (aliPlayer14 != null) {
            aliPlayer14.prepare();
        }
        long j2 = this.g;
        int iHashCode8 = hashCode();
        AliPlayer aliPlayer15 = this.G;
        int iHashCode9 = aliPlayer15 != null ? aliPlayer15.hashCode() : 0;
        rv.S("PlayerCore", "Preparing,sT=" + j2 + " t=" + iHashCode8 + ",v=" + iHashCode9 + ",u=" + this.e);
        return 0;
    }

    public final void q(long j) {
        ThumbnailHelper thumbnailHelper;
        if (this.J == null) {
            rv.S("PlayerCore", "requestBitmapByPosition mThumbnailHelper init again");
            if (ox7.b()) {
                rv.C("PlayerCore", "Black device  not prepared thumb");
            } else if (Intrinsics.b(this.H, Boolean.TRUE)) {
                if (this.K != null) {
                    rv.C("PlayerCore", "prepareThumbnail already not need");
                } else {
                    int iC = js5.c();
                    if (iC > 0) {
                        rv.C("PlayerCore", "prepareThumbnail error low memory " + iC);
                    } else {
                        String str = this.I;
                        if (str != null && !d.q(str, "", false)) {
                            this.K = Boolean.FALSE;
                            rv.S("PlayerCore", "prepareThumbnail");
                            ThumbnailHelper thumbnailHelper2 = new ThumbnailHelper(this.I);
                            this.J = thumbnailHelper2;
                            thumbnailHelper2.setOnPrepareListener(new ti(this));
                            ThumbnailHelper thumbnailHelper3 = this.J;
                            if (thumbnailHelper3 != null) {
                                thumbnailHelper3.prepare();
                            }
                            ThumbnailHelper thumbnailHelper4 = this.J;
                            if (thumbnailHelper4 != null) {
                                thumbnailHelper4.setOnThumbnailGetListener(new ui(this));
                            }
                        }
                    }
                }
            }
            ThumbnailHelper thumbnailHelper5 = this.J;
            if (thumbnailHelper5 != null) {
                thumbnailHelper5.requestBitmapAtPosition(j);
            }
        }
        if (!Intrinsics.b(this.K, Boolean.TRUE) || (thumbnailHelper = this.J) == null) {
            return;
        }
        thumbnailHelper.requestBitmapAtPosition(j);
    }

    public final void r() {
        rv.S("PlayerCore", "clear resetInternalPlayParam");
        this.p = -1;
        this.j = 0L;
        this.A = false;
        this.f = null;
        this.z = false;
        this.G = null;
        this.H = null;
        this.x = false;
        this.y = false;
        this.m.a = -2L;
        this.I = null;
        this.J = null;
        this.K = null;
        oq8 oq8Var = this.m;
        oq8Var.p = Integer.MIN_VALUE;
        oq8Var.q = "";
        oq8Var.y = false;
        oq8Var.x = false;
        this.f3750h = true;
        this.C = true;
        this.D = false;
        this.l = 0L;
        this.E = null;
        this.O = 0L;
        this.P = 0;
        this.Q = 0L;
        this.T.clear();
        this.S = false;
        this.M = false;
    }

    public final void s() {
        String str = this.e;
        int i2 = this.p;
        AliPlayer aliPlayer = this.G;
        String userData = aliPlayer != null ? aliPlayer.getUserData() : null;
        StringBuilder sbL = v10.l(i2, "resumePlay,u=", str, ",s=", " ");
        sbL.append(userData);
        rv.S("PlayerCore", sbL.toString());
        int i3 = this.p;
        if (i3 == 10 || i3 == -1 || this.C) {
            rv.C("PlayerCore", "current status error");
            return;
        }
        this.A = false;
        AliPlayer aliPlayer2 = this.G;
        if (aliPlayer2 != null) {
            aliPlayer2.setUserData("");
        }
        if (this.p != 5) {
            this.p = 4;
            cq4 cq4Var = this.q;
            if (cq4Var != null) {
                cq4Var.s(4, this.d);
            }
        }
        Context context = this.F;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        qr5 lifecycle = appCompatActivity != null ? appCompatActivity.getLifecycle() : null;
        if (lifecycle != null) {
            x20.M(context, lifecycle);
        }
        AliPlayer aliPlayer3 = this.G;
        if (aliPlayer3 != null) {
            aliPlayer3.start();
        }
    }

    public final void t(long j) {
        this.w = true;
        AliPlayer aliPlayer = this.G;
        if (aliPlayer != null) {
            aliPlayer.seekTo(j, IPlayer.SeekMode.Accurate);
        }
        long j2 = this.j;
        StringBuilder sbR = ij6.r(j, "start seekTo dest=", ",cur=");
        sbR.append(j2);
        rv.S("PlayerCore", sbR.toString());
    }

    public final void u(String str) {
        str.getClass();
        this.f = str;
        if (str.length() == 0) {
            int iHashCode = hashCode();
            AliPlayer aliPlayer = this.G;
            int iHashCode2 = aliPlayer != null ? aliPlayer.hashCode() : 0;
            String str2 = this.e;
            StringBuilder sbM = jl5.m(iHashCode, iHashCode2, "setPlaySource error URL_NULL this=", ",v=", ",u=");
            sbM.append(str2);
            rv.C("PlayerCore", sbM.toString());
        }
    }

    public final void v(ReelScaleMode reelScaleMode) {
        reelScaleMode.getClass();
        if (this.f3751i != reelScaleMode) {
            reelScaleMode.getClass();
            this.f3751i = reelScaleMode;
        }
    }

    public final void w(long j) {
        this.g = j;
        rv.S("PlayerCore", "setStartPlayTime mStartTime = " + j + " u=" + this.e);
    }

    public final void x(Surface surface) {
        int iHashCode;
        AliPlayer aliPlayer = this.G;
        if (aliPlayer != null) {
            if (surface != null) {
                int iHashCode2 = surface.hashCode();
                AliPlayer aliPlayer2 = this.G;
                iHashCode = aliPlayer2 != null ? aliPlayer2.hashCode() : 0;
                String str = this.e;
                StringBuilder sbM = jl5.m(iHashCode2, iHashCode, "updateSurface ", " ", " ");
                sbM.append(str);
                rv.S("PlayerCore", sbM.toString());
                AliPlayer aliPlayer3 = this.G;
                if (aliPlayer3 != null) {
                    aliPlayer3.setSurface(surface);
                }
                this.M = true;
                return;
            }
            Surface surface2 = this.L;
            if (surface2 != null) {
                aliPlayer.setSurface(surface2);
                this.M = true;
                Surface surface3 = this.L;
                int iHashCode3 = surface3 != null ? surface3.hashCode() : 0;
                AliPlayer aliPlayer4 = this.G;
                iHashCode = aliPlayer4 != null ? aliPlayer4.hashCode() : 0;
                String str2 = this.e;
                StringBuilder sbM2 = jl5.m(iHashCode3, iHashCode, "updateSurface ", " ", " ");
                sbM2.append(str2);
                rv.S("PlayerCore", sbM2.toString());
            }
        }
    }

    public final int y(long j, MovePlayer movePlayer) {
        movePlayer.getClass();
        String str = this.f;
        if (str == null || this.G == null || this.C) {
            rv.C("PlayerCore", "startPlay trigger error " + str + "," + this.G);
            return -1;
        }
        this.w = false;
        if (j > 0) {
            long j2 = this.g;
            if (j != j2) {
                StringBuilder sbR = ij6.r(j2, "start position conflict ", ",");
                sbR.append(j);
                rv.C("PlayerCore", sbR.toString());
                this.g = j;
                AliPlayer aliPlayer = this.G;
                if (aliPlayer != null) {
                    aliPlayer.setStartTime(j, this.f3750h ? IPlayer.SeekMode.Accurate : IPlayer.SeekMode.Inaccurate);
                }
            }
        }
        Boolean bool = this.H;
        if (bool == null) {
            rv.C("PlayerCore", "startPlay with prepare first " + this.p + "," + bool);
            p();
        }
        if (this.p != 5) {
            this.p = 4;
            cq4 cq4Var = this.q;
            if (cq4Var != null) {
                cq4Var.s(4, this.d);
            }
        }
        if (Intrinsics.b(this.H, Boolean.TRUE)) {
            Context context = this.F;
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            qr5 lifecycle = appCompatActivity != null ? appCompatActivity.getLifecycle() : null;
            if (lifecycle != null) {
                x20.M(context, lifecycle);
            }
            AliPlayer aliPlayer2 = this.G;
            if (aliPlayer2 != null) {
                aliPlayer2.start();
            }
        } else {
            rv.S("PlayerCore", "start player need again " + this.H);
        }
        this.z = true;
        this.A = false;
        AliPlayer aliPlayer3 = this.G;
        if (aliPlayer3 != null) {
            aliPlayer3.setUserData("");
        }
        dv9.v("startPlay, uuid: ", this.e, "PlayerCore");
        return 0;
    }

    public final int z() {
        if (this.G == null) {
            int iHashCode = hashCode();
            AliPlayer aliPlayer = this.G;
            int iHashCode2 = aliPlayer != null ? aliPlayer.hashCode() : 0;
            String str = this.e;
            StringBuilder sbM = jl5.m(iHashCode, iHashCode2, "Warning stopPlay,error t=", ",p=", ",u=");
            sbM.append(str);
            rv.C("PlayerCore", sbM.toString());
            return 0;
        }
        int i2 = this.p;
        if (i2 != -1 && i2 != 10) {
            rv.S("PlayerCore", "stopPlay su,uuid=" + this.e);
            return o() ? 0 : -1;
        }
        rv.S("PlayerCore", "stopPlay su u=" + this.e + ",s=" + i2);
        return 0;
    }
}
