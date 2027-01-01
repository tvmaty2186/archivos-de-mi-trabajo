package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.subtitle.SubTitleBase;
import com.appsflyer.AdRevenueScheme;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.player.realPlayer.c;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class hd0 implements qq4 {
    public final Context a;
    public final dz7 b;
    public wi c;
    public fd0 d;
    public String e;
    public boolean f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VttSubtitleView f2930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f2931i;
    public boolean j;
    public boolean k;

    public hd0(Context context, dz7 dz7Var) {
        context.getClass();
        this.a = context;
        this.b = dz7Var;
        this.g = String.valueOf(hashCode());
        this.j = true;
    }

    public final void b(int i2, int i3, int i4, int i5) {
        VttSubtitleView vttSubtitleView;
        wi wiVar = this.c;
        SubTitleBase.VideoDimensions videoDimensionsWhenRenderChanged = SubTitleBase.getVideoDimensionsWhenRenderChanged(i2, i3, i4, i5, (wiVar != null ? wiVar.f3751i : null) == ReelScaleMode.SCALE_ASPECT_FILL ? IPlayer.ScaleMode.SCALE_ASPECT_FILL : IPlayer.ScaleMode.SCALE_ASPECT_FIT);
        videoDimensionsWhenRenderChanged.getClass();
        VttSubtitleView vttSubtitleView2 = this.f2930h;
        if (vttSubtitleView2 != null) {
            vttSubtitleView2.setVideoRenderSize(videoDimensionsWhenRenderChanged.videoDisplayWidth, videoDimensionsWhenRenderChanged.videoDisplayHeight);
        }
        if (this.k || (vttSubtitleView = this.f2930h) == null) {
            return;
        }
        vttSubtitleView.post(new z4(this, 20));
    }

    public final void c(String str, ei1 ei1Var, PlayInfo playInfo, String str2, Integer num, boolean z) {
        boolean z2;
        ei1Var.getClass();
        wi wiVar = this.c;
        if ((wiVar != null ? wiVar.G : null) != null) {
            q(playInfo, str2, num, z);
            ij6.x("holder BeforeStart setURl=", str, ",holder=", this.g, "PlayView");
        } else {
            d(ei1Var);
            q(playInfo, str2, num, z);
            ij6.x("holder BeforeStart bind_setURl=", str, ",holder=", this.g, "PlayView");
        }
        wi wiVar2 = this.c;
        if ((wiVar2 != null ? wiVar2.H : null) == null) {
            if (wiVar2 == null || !wiVar2.b()) {
                wi wiVar3 = this.c;
                Integer numValueOf = wiVar3 != null ? Integer.valueOf(wiVar3.p()) : null;
                if (numValueOf != null && numValueOf.intValue() == 0 && !(z2 = this.f) && !z2) {
                    ImageView imageView = this.b.w;
                    imageView.getClass();
                    if (imageView.getVisibility() == 0) {
                        wi wiVar4 = this.c;
                        int i2 = 0;
                        if (!(wiVar4 != null ? Intrinsics.b(wiVar4.H, Boolean.TRUE) : false)) {
                            WeakReference weakReference = new WeakReference(this);
                            e();
                            fd0 fd0Var = new fd0(weakReference, (k5b) this, i2);
                            this.d = fd0Var;
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.postDelayed(fd0Var, 1500L);
                            }
                        }
                    }
                }
            }
            ij6.x("holder BeforeStart prepare=", str, ",holder=", this.g, "PlayView");
        }
    }

    public final void d(ei1 ei1Var) {
        wi wiVar;
        ei1Var.getClass();
        wi wiVar2 = this.c;
        if ((wiVar2 == null || !wiVar2.b()) && (wiVar = this.c) != null) {
            wiVar.g(ei1Var);
        }
    }

    public final void e() {
        fd0 fd0Var = this.d;
        if (fd0Var != null) {
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler != null) {
                mainHandler.removeCallbacks(fd0Var);
            }
            this.d = null;
        }
    }

    public final void f() {
        if (this.f2930h == null) {
            rv.C("PlayView", "[Subtitle] holder=" + this.g + " view null before changeVttSubTitle");
        }
        wi wiVar = this.c;
        int iL = wiVar != null ? wiVar.l() : 0;
        wi wiVar2 = this.c;
        int iK = wiVar2 != null ? wiVar2.k() : 0;
        wi wiVar3 = this.c;
        if (wiVar3 != null) {
            TextureView textureViewA = wiVar3.a();
            if (this.b.N == null) {
                return;
            }
            int measuredWidth = textureViewA.getMeasuredWidth();
            Integer numValueOf = Integer.valueOf(measuredWidth);
            if (measuredWidth <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : textureViewA.getWidth();
            int measuredHeight = textureViewA.getMeasuredHeight();
            Integer numValueOf2 = Integer.valueOf(measuredHeight);
            if (measuredHeight <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : textureViewA.getHeight();
            if (textureViewA.isLaidOut() && !textureViewA.isLayoutRequested() && iIntValue > 0 && iIntValue2 > 0) {
                if (iIntValue <= 0 || iIntValue2 <= 0) {
                    return;
                }
                b(iL, iK, iIntValue, iIntValue2);
                return;
            }
            if (!textureViewA.isLaidOut() || textureViewA.isLayoutRequested()) {
                textureViewA.addOnLayoutChangeListener(new gd0(textureViewA, this, iL, iK));
                return;
            }
            int measuredWidth2 = textureViewA.getMeasuredWidth();
            Integer numValueOf3 = Integer.valueOf(measuredWidth2);
            if (measuredWidth2 <= 0) {
                numValueOf3 = null;
            }
            int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : textureViewA.getWidth();
            int measuredHeight2 = textureViewA.getMeasuredHeight();
            Integer numValueOf4 = measuredHeight2 > 0 ? Integer.valueOf(measuredHeight2) : null;
            int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : textureViewA.getHeight();
            if (iIntValue3 <= 0 || iIntValue4 <= 0) {
                return;
            }
            b(iL, iK, iIntValue3, iIntValue4);
        }
    }

    public final void g(Boolean bool, boolean z) {
        oq8 oq8Var;
        oq8 oq8Var2;
        if (z) {
            if (bool.equals(Boolean.TRUE)) {
                AtomicReference atomicReference = yi.b;
                AtomicInteger atomicInteger = yi.e;
                AtomicReference atomicReference2 = yi.a;
                wi wiVar = (wi) atomicReference2.getAndSet(null);
                if (wiVar == null) {
                    if (!((Boolean) atomicReference.get()).booleanValue()) {
                        wiVar = null;
                        break;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    while (true) {
                        if (System.currentTimeMillis() - jCurrentTimeMillis < 150 && ((Boolean) atomicReference.get()).booleanValue()) {
                            try {
                                Thread.sleep(10L);
                                wi wiVar2 = (wi) atomicReference2.getAndSet(null);
                                if (wiVar2 != null) {
                                    atomicInteger.incrementAndGet();
                                    wiVar = wiVar2;
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                wiVar = null;
                                break;
                            }
                        }
                        wiVar = null;
                        break;
                    }
                }
                atomicInteger.incrementAndGet();
                this.c = wiVar;
            } else {
                yi.a();
            }
        }
        wi wiVar3 = this.c;
        Context context = this.a;
        if (wiVar3 == null) {
            wi wiVar4 = new wi(context);
            wiVar4.c(Controller.COMMON);
            this.c = wiVar4;
        }
        wi wiVar5 = this.c;
        if (wiVar5 != null) {
            context.getClass();
            wiVar5.o = context;
        }
        wi wiVar6 = this.c;
        TextureView textureViewM = wiVar6 != null ? wiVar6.m() : null;
        if (textureViewM != null) {
            this.b.V.addView(textureViewM, new FrameLayout.LayoutParams(-1, -1, 17));
        }
        wi wiVar7 = this.c;
        if (wiVar7 != null) {
            wiVar7.r = new ab6((k5b) this, 6);
        }
        if (wiVar7 != null) {
            wiVar7.s = new gz6((k5b) this, 5);
        }
        int i2 = 8;
        if (wiVar7 != null) {
            wiVar7.t = new oz6((k5b) this, i2);
        }
        if (wiVar7 != null) {
            wiVar7.u = new wt9((k5b) this, 9);
        }
        this.j = true;
        rv.S("PlayView", "[Subtitle] initView holder=" + this.g);
        this.f2931i = new c(context, Controller.COMMON);
        this.f2930h = new VttSubtitleView(context, this.f2931i);
        wi wiVar8 = this.c;
        if (wiVar8 != null) {
            wiVar8.v = new opb((k5b) this, i2);
        }
        if (wiVar8 == null || !wiVar8.b()) {
            return;
        }
        wi wiVar9 = this.c;
        int i3 = 0;
        int i4 = (wiVar9 == null || (oq8Var2 = wiVar9.m) == null) ? 0 : oq8Var2.c;
        if (wiVar9 != null && (oq8Var = wiVar9.m) != null) {
            i3 = oq8Var.d;
        }
        if (i4 == 0 || i3 == 0) {
            return;
        }
        f();
    }

    public final String h() {
        String str;
        wi wiVar = this.c;
        if (wiVar == null || (str = wiVar.d) == null) {
            return null;
        }
        return StringsKt.k0(str, "_", "");
    }

    public final oq8 i() {
        oq8 oq8Var;
        wi wiVar = this.c;
        if (wiVar == null || (oq8Var = wiVar.m) == null) {
            return null;
        }
        return oq8.a(oq8Var);
    }

    public final int j() {
        wi wiVar = this.c;
        if (wiVar != null) {
            return wiVar.p;
        }
        return -1;
    }

    public final boolean k() {
        wi wiVar = this.c;
        return wiVar != null && wiVar.p == 5;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    public final void l() {
        Pair pair;
        Set set = x94.a;
        String str = this.e;
        ImageView imageView = this.b.w;
        imageView.getClass();
        wi wiVar = this.c;
        Integer numValueOf = wiVar != null ? Integer.valueOf(wiVar.m.g) : null;
        if (numValueOf == null || numValueOf.intValue() == 0) {
            UserSysConfigInfo userSysConfigInfoT = k.k.t();
            numValueOf = userSysConfigInfoT != null ? Integer.valueOf(userSysConfigInfoT.getDefaultDpi()) : null;
        }
        Pair pair2 = (Pair) rq8.a.get(numValueOf);
        if (pair2 == null) {
            pair2 = new Pair(720, 1280);
        }
        wi wiVar2 = this.c;
        if (wiVar2 != null) {
            oq8 oq8Var = wiVar2.m;
            if (oq8Var.e > oq8Var.f) {
                pair = new Pair(pair2.getSecond(), pair2.getFirst());
            } else {
                pair = pair2;
            }
        } else {
            pair = pair2;
        }
        x94.j(str, imageView, null, null, pair, 988);
    }

    public final void m(Float f, Long l, boolean z) {
        wi wiVar = this.c;
        if (wiVar == null || !wiVar.b()) {
            SystemClock.elapsedRealtime();
            wi wiVar2 = this.c;
            if (wiVar2 != null) {
                if (l != null) {
                    wiVar2.w(l.longValue());
                }
                if (f != null) {
                    wiVar2.A(f.floatValue());
                }
                wiVar2.f3750h = z;
            }
        }
    }

    public final boolean n(String str) {
        ij6.x("[Player] playback pause holder=", this.g, ",source=", str, "PlayView");
        wi wiVar = this.c;
        if (wiVar != null) {
            return wiVar.o();
        }
        return false;
    }

    public final void o(long j) {
        wi wiVar = this.c;
        if (wiVar != null) {
            wiVar.t(j);
        }
    }

    public final void p(String str) {
        MediaInfo mediaInfo;
        List<TrackInfo> trackInfos;
        String str2;
        xp4 xp4Var;
        str.getClass();
        wi wiVar = this.c;
        if (wiVar != null) {
            oq8 oq8Var = wiVar.m;
            if (!wiVar.D) {
                rv.C("PlayerCore", "switch subtitle not allow " + wiVar.e + "  logic check ");
                aa4 aa4Var = tt8.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("uuidKey", wiVar.d);
                linkedHashMap.put("bindPosition", Integer.valueOf(wiVar.B));
                linkedHashMap.put("cs", Long.valueOf(oq8Var.a));
                Object obj = wiVar.H;
                if (obj == null) {
                    obj = "";
                }
                linkedHashMap.put(NotificationCompat.CATEGORY_STATUS, obj);
                linkedHashMap.put(AdRevenueScheme.COUNTRY, str);
                Unit unit = Unit.a;
                aa4Var.m("m_performance_event", "rs_player", linkedHashMap);
            }
            if (str.equals("off")) {
                long j = wiVar.O;
                if (j != 0 && (xp4Var = wiVar.v) != null) {
                    xp4Var.n(j);
                }
                wiVar.O = 0L;
                wiVar.Q = 0L;
                wiVar.P = 0;
                wiVar.R = false;
                oq8Var.getClass();
                oq8Var.q = "off";
                cq4 cq4Var = wiVar.q;
                if (cq4Var != null) {
                    cq4Var.x("off", wiVar.d);
                }
                ij6.x("switchSubtitleLanguage off su  ", str, ",", wiVar.e, "PlayerCore");
            } else {
                wiVar.R = true;
                AliPlayer aliPlayer = wiVar.G;
                TrackInfo trackInfoCurrentTrack = aliPlayer != null ? aliPlayer.currentTrack(TrackInfo.Type.TYPE_SUBTITLE) : null;
                if (str.equals((trackInfoCurrentTrack == null || (str2 = trackInfoCurrentTrack.vodDefinition) == null) ? null : StringsKt.x0(StringsKt.p0(str2, " ")).toString())) {
                    oq8Var.getClass();
                    oq8Var.q = str;
                    cq4 cq4Var2 = wiVar.q;
                    if (cq4Var2 != null) {
                        cq4Var2.x(str, wiVar.d);
                    }
                    ij6.x("switchSubtitleLanguage sample su ", str, ",", wiVar.e, "PlayerCore");
                } else {
                    AliPlayer aliPlayer2 = wiVar.G;
                    if (aliPlayer2 != null && (mediaInfo = aliPlayer2.getMediaInfo()) != null && (trackInfos = mediaInfo.getTrackInfos()) != null) {
                        for (TrackInfo trackInfo : trackInfos) {
                            if (trackInfo.getType() == TrackInfo.Type.TYPE_SUBTITLE) {
                                String str3 = trackInfo.vodDefinition;
                                if (Intrinsics.b(str3 != null ? StringsKt.x0(StringsKt.p0(str3, " ")).toString() : null, str)) {
                                    AliPlayer aliPlayer3 = wiVar.G;
                                    if (aliPlayer3 != null) {
                                        aliPlayer3.selectTrack(trackInfo.index);
                                    }
                                    wiVar.T.put(Integer.valueOf(trackInfo.index), str);
                                    ij6.x("switchSubtitleLanguage su ", str, ",", wiVar.e, "PlayerCore");
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            yz0.q("switchSubtitleLanguage error ", str, " ", wiVar.e, "PlayerCore");
        }
    }

    public final void q(PlayInfo playInfo, String str, Integer num, boolean z) {
        wi wiVar;
        String str2;
        List<PlayMapInfo> multiMap;
        String playURL;
        wi wiVar2 = this.c;
        if ((wiVar2 == null || !wiVar2.b()) && (wiVar = this.c) != null) {
            String str3 = wiVar.f;
            if (str3 == null || StringsKt.V(str3)) {
                String playURL2 = playInfo != null ? playInfo.getPlayURL() : null;
                if (playURL2 == null || playURL2.length() == 0) {
                    return;
                }
                if (z) {
                    BackupInfo backupInfo = playInfo.getBackupInfo();
                    String playURL3 = backupInfo != null ? backupInfo.getPlayURL() : null;
                    if (playURL3 != null && playURL3.length() != 0) {
                        BackupInfo backupInfo2 = playInfo.getBackupInfo();
                        if (backupInfo2 != null && (playURL = backupInfo2.getPlayURL()) != null) {
                            wiVar.u(playURL);
                        }
                        Pair pair = (Pair) rq8.a.get(540);
                        if (pair == null) {
                            pair = new Pair(540, 960);
                        }
                        int iIntValue = ((Number) pair.getFirst()).intValue();
                        int iIntValue2 = ((Number) pair.getSecond()).intValue();
                        Integer multiBit = playInfo.getMultiBit();
                        wiVar.d(0, 540, 540, iIntValue, iIntValue2, multiBit != null ? multiBit.intValue() : -24, str, true);
                        return;
                    }
                }
                Integer multiBit2 = playInfo.getMultiBit();
                if ((multiBit2 != null ? multiBit2.intValue() : 0) < 1 || (multiMap = playInfo.getMultiMap()) == null || multiMap.isEmpty()) {
                    String playURL4 = playInfo.getPlayURL();
                    if (playURL4 != null) {
                        str2 = playURL4.length() > 0 ? playURL4 : null;
                        if (str2 != null) {
                            wiVar.u(str2);
                        }
                    }
                    int dpi = playInfo.getDpi();
                    int dpi2 = playInfo.getDpi();
                    int dpi3 = playInfo.getDpi();
                    Integer multiBit3 = playInfo.getMultiBit();
                    wiVar.d(dpi, 0, dpi2, dpi3, 0, multiBit3 != null ? multiBit3.intValue() : -23, str, false);
                    return;
                }
                String playURL5 = playInfo.getPlayURL();
                if (playURL5 != null) {
                    str2 = playURL5.length() > 0 ? playURL5 : null;
                    if (str2 != null) {
                        wiVar.u(str2);
                    }
                }
                if (num == null || num.intValue() == 0) {
                    PlayMapInfo currentMapInfo = playInfo.getCurrentMapInfo();
                    int dpi4 = currentMapInfo != null ? currentMapInfo.getDpi() : 270;
                    PlayMapInfo currentMapInfo2 = playInfo.getCurrentMapInfo();
                    int dpi5 = currentMapInfo2 != null ? currentMapInfo2.getDpi() : 270;
                    PlayMapInfo currentMapInfo3 = playInfo.getCurrentMapInfo();
                    int width = currentMapInfo3 != null ? currentMapInfo3.getWidth() : 0;
                    PlayMapInfo currentMapInfo4 = playInfo.getCurrentMapInfo();
                    int height = currentMapInfo4 != null ? currentMapInfo4.getHeight() : 0;
                    Integer multiBit4 = playInfo.getMultiBit();
                    wiVar.d(0, dpi4, dpi5, width, height, multiBit4 != null ? multiBit4.intValue() : -21, str, false);
                    return;
                }
                int iIntValue3 = num.intValue();
                PlayMapInfo currentMapInfo5 = playInfo.getCurrentMapInfo();
                int dpi6 = currentMapInfo5 != null ? currentMapInfo5.getDpi() : 180;
                PlayMapInfo currentMapInfo6 = playInfo.getCurrentMapInfo();
                int dpi7 = currentMapInfo6 != null ? currentMapInfo6.getDpi() : 180;
                PlayMapInfo currentMapInfo7 = playInfo.getCurrentMapInfo();
                int width2 = currentMapInfo7 != null ? currentMapInfo7.getWidth() : 0;
                PlayMapInfo currentMapInfo8 = playInfo.getCurrentMapInfo();
                int height2 = currentMapInfo8 != null ? currentMapInfo8.getHeight() : 0;
                Integer multiBit5 = playInfo.getMultiBit();
                wiVar.d(iIntValue3, dpi6, dpi7, width2, height2, multiBit5 != null ? multiBit5.intValue() : -22, str, false);
            }
        }
    }

    public final void r() {
        wi wiVar = this.c;
        if (wiVar != null) {
            try {
                AliPlayer aliPlayer = wiVar.G;
                TrackInfo trackInfoCurrentTrack = aliPlayer != null ? aliPlayer.currentTrack(TrackInfo.Type.TYPE_VIDEO) : null;
                if (trackInfoCurrentTrack == null || trackInfoCurrentTrack.videoWidth == 0) {
                    return;
                }
                rv.S("PlayerCore", "autoSwitchVideoQuality reel begin");
                AliPlayer aliPlayer2 = wiVar.G;
                if (aliPlayer2 != null) {
                    aliPlayer2.selectTrack(-1);
                }
                cq4 cq4Var = wiVar.q;
                if (cq4Var != null) {
                    cq4Var.l(trackInfoCurrentTrack.videoWidth, trackInfoCurrentTrack.videoHeight, wiVar.d);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void s(int i2) {
        MediaInfo mediaInfo;
        List<TrackInfo> trackInfos;
        int i3;
        wi wiVar = this.c;
        if (wiVar != null) {
            try {
                AliPlayer aliPlayer = wiVar.G;
                if (aliPlayer == null || (mediaInfo = aliPlayer.getMediaInfo()) == null || (trackInfos = mediaInfo.getTrackInfos()) == null) {
                    return;
                }
                for (TrackInfo trackInfo : trackInfos) {
                    if (trackInfo.videoWidth == i2) {
                        AliPlayer aliPlayer2 = wiVar.G;
                        TrackInfo trackInfoCurrentTrack = aliPlayer2 != null ? aliPlayer2.currentTrack(TrackInfo.Type.TYPE_VIDEO) : null;
                        if (trackInfoCurrentTrack == null || (i3 = trackInfoCurrentTrack.videoWidth) == 0) {
                            return;
                        }
                        if (i2 == i3) {
                            rv.S("PlayerCore", "switchVideoQuality already in use " + i2);
                            cq4 cq4Var = wiVar.q;
                            if (cq4Var != null) {
                                cq4Var.l(trackInfoCurrentTrack.videoWidth, trackInfoCurrentTrack.videoHeight, wiVar.d);
                            }
                        }
                        AliPlayer aliPlayer3 = wiVar.G;
                        if (aliPlayer3 != null) {
                            aliPlayer3.selectTrack(trackInfo.index);
                            return;
                        }
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void t(ei1 ei1Var) {
        ei1Var.getClass();
        wi wiVar = this.c;
        if (wiVar == null || !wiVar.b()) {
            wi wiVar2 = this.c;
            if (wiVar2 != null) {
                wiVar2.B(ei1Var, false);
            }
        } else {
            wi wiVar3 = this.c;
            if (wiVar3 != null) {
                wiVar3.B(yi.c(), false);
            }
            wi wiVar4 = this.c;
            if (wiVar4 != null) {
                wiVar4.c(Controller.COMMON);
            }
            yi.a();
        }
        wi wiVar5 = this.c;
        if (wiVar5 != null) {
            wiVar5.h();
        }
        VttSubtitleView vttSubtitleView = this.f2930h;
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
        this.f = false;
        this.e = null;
        this.b.w.setImageDrawable(null);
        e();
    }

    public final void u(ei1 ei1Var) {
        wi wiVar = this.c;
        if (wiVar == null || !wiVar.b()) {
            wi wiVar2 = this.c;
            if (wiVar2 != null) {
                wiVar2.B(ei1Var, false);
                return;
            }
            return;
        }
        wi wiVar3 = this.c;
        if (wiVar3 != null) {
            wiVar3.B(yi.c(), false);
        }
        wi wiVar4 = this.c;
        if (wiVar4 != null) {
            wiVar4.c(Controller.COMMON);
        }
        yi.a();
    }

    public final void v() {
        if (!this.f) {
            this.f = true;
            e();
            ImageView imageView = this.b.w;
            imageView.getClass();
            if (imageView.getVisibility() == 0) {
                wi wiVar = this.c;
                if ((wiVar != null ? Intrinsics.b(wiVar.H, Boolean.TRUE) : false) || this.e == null) {
                    return;
                }
                l();
            }
        }
    }
}
