package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import android.view.TextureView;
import com.aliyun.player.AliListPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.newleaf.app.android.victor.bean.CdnInfo;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.report.entity.ReportCdnType;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class fy7 {
    public final Context a;
    public final TextureView b;
    public long f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2811h;
    public long k;
    public long l;
    public boolean p;
    public boolean t;
    public long u;
    public boolean v;
    public boolean w;
    public t4b x;
    public final SparseArray c = new SparseArray();
    public final ArrayList d = new ArrayList();
    public final float e = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2812i = 540;
    public int j = 540;
    public final HashMap m = new HashMap();
    public String n = "";
    public String o = Controller.UNKNOWN.toString();
    public int q = -99;
    public int r = 2;
    public boolean s = true;

    public fy7(Context context) {
        this.a = context;
        ej ejVar = (ej) this;
        rv.C("PlayerCore", "initAliPlayerSDK start = " + AppConfig.INSTANCE.getInitAliPlayerSDK() + ",p=" + ejVar.o);
        AliListPlayer aliListPlayerCreateAliListPlayer = AliPlayerFactory.createAliListPlayer(ejVar.a);
        aliListPlayerCreateAliListPlayer.getClass();
        ejVar.y = aliListPlayerCreateAliListPlayer;
        ejVar.k().setOption(2, 1);
        ejVar.k().setTraceId(String.valueOf(xxa.a.z()));
        AliListPlayer aliListPlayerK = ejVar.k();
        PlayerConfig config = ejVar.k().getConfig();
        config.mEnableHttp3 = false;
        config.mClearFrameWhenStop = false;
        config.mNetworkRetryCount = 1000;
        config.mNetworkTimeout = 5000;
        config.mStartBufferDuration = 100;
        config.mSelectTrackBufferMode = 1;
        config.mMaxBufferDuration = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        aliListPlayerK.setConfig(config);
        ejVar.k().setOnPreparedListener(new zi(ejVar));
        ejVar.k().setOnTrackChangedListener(new cj());
        ejVar.k().setOnRenderingStartListener(new zi(ejVar));
        ejVar.k().setOnInfoListener(new zi(ejVar));
        ejVar.k().setOnErrorListener(new zi(ejVar));
        ejVar.k().setOnTrackReadyListener(new zi(ejVar));
        ejVar.k().setOnCompletionListener(new zi(ejVar));
        ejVar.k().setOnLoadingStatusListener(new dj(ejVar));
        ejVar.k().setOnStateChangedListener(new zi(ejVar));
        ejVar.k().setOnAVNotSyncStatusListener(new bj(ejVar));
        ejVar.k().setOnSeekCompleteListener(new zi(ejVar));
        rv.S("PlayerCore", "initAliPlayerSDK end p=" + ejVar.o);
        ejVar.b = new TextureView(ejVar.a);
        ejVar.d().setSurfaceTextureListener(new si(ejVar, 1));
    }

    public static void f(ReportCdnType reportCdnType, String str, long j, Integer num) {
        reportCdnType.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        q21 q21Var = q21.a;
        if (xxa.a.d0()) {
            try {
                Uri uri = Uri.parse(str);
                aa4 aa4Var = tt8.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("cdn", uri.getScheme() + "://" + uri.getHost());
                linkedHashMap.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_SOURCE_URL, str);
                linkedHashMap.put("report_type", reportCdnType.getValue());
                linkedHashMap.put("_event_duration", Long.valueOf(j));
                if (num != null) {
                    linkedHashMap.put("_err_code", String.valueOf(num.intValue()));
                }
                Unit unit = Unit.a;
                aa4Var.m("m_custom_log", "cdn_dispatch_stat", linkedHashMap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (reportCdnType == ReportCdnType.FAIL) {
            q21 q21Var2 = q21.a;
            if (xxa.a.d0()) {
                try {
                    String host = Uri.parse(str).getHost();
                    CopyOnWriteArrayList copyOnWriteArrayList = q21.c;
                    CdnInfo cdnInfo = (CdnInfo) CollectionsKt.firstOrNull(copyOnWriteArrayList);
                    if (cdnInfo == null || !Intrinsics.b(host, cdnInfo.getHost())) {
                        return;
                    }
                    copyOnWriteArrayList.remove(cdnInfo);
                    copyOnWriteArrayList.add(cdnInfo);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract int c();

    public final TextureView d() {
        TextureView textureView = this.b;
        if (textureView != null) {
            return textureView;
        }
        Intrinsics.h("playerTextureView");
        throw null;
    }

    public abstract void e();

    public abstract void g();

    public abstract void h(long j);

    public abstract void i(ReelScaleMode reelScaleMode);

    public abstract void j();
}
