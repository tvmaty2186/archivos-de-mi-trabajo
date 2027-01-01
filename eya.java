package defpackage;

import android.content.Intent;
import android.view.Display;
import android.view.View;
import androidx.activity.result.ActivityResult;
import com.applovin.impl.c3;
import com.applovin.impl.c4;
import com.applovin.impl.h6;
import com.applovin.impl.m5;
import com.applovin.impl.mediation.f;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.d;
import com.applovin.impl.sdk.e;
import com.applovin.impl.t2;
import com.applovin.impl.v0;
import com.applovin.impl.v7;
import com.applovin.impl.x4;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.shadow.okhttp3.Call;
import com.applovin.shadow.okhttp3.EventListener;
import com.applovin.shadow.okhttp3.internal.Util;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.mbridge.msdk.config.activity.backdispatcher.b;
import com.mbridge.msdk.config.component.info.provider.listener.a;
import com.mbridge.msdk.config.component.vc.VCCpt;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.profile.points.VipPointsHistoryActivity;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.tapjoy.TJCacheListener;
import com.tapjoy.TJPlacementRequestListener;
import com.tapjoy.internal.d1;
import com.vungle.ads.internal.platform.c;
import com.vungle.ads.internal.ui.l;
import com.vungle.ads.internal.ui.view.m;
import io.adjoe.core.net.c1;
import io.adjoe.core.net.fd;
import io.adjoe.core.net.g1;
import io.adjoe.core.net.g6;
import io.adjoe.core.net.s;
import io.adjoe.sdk.internal.o;
import io.bidmachine.NetworkConfig;
import io.bidmachine.TrackEventType;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.VideoPlayerActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eya implements EventListener.Factory, b, kq5, y9, ne7, xu8, OnCompleteListener, z3a, a, d54, OnSuccessListener, s, TJCacheListener, d.b, MaxAdapter.OnCompletionListener, x4.b, ud7, com.vungle.ads.internal.ui.view.b, c4.a, v0.c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eya(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // com.applovin.impl.x4.b
    public void a(boolean z, Object obj, Object obj2) {
        int i2 = this.a;
        Object obj3 = this.b;
        switch (i2) {
            case 20:
                ((h6) obj3).a(z, (t2) obj, (Exception) obj2);
                break;
            default:
                x4.a((x4.a) obj3, z, obj, obj2);
                break;
        }
    }

    @Override // defpackage.d54
    public Object apply(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 12:
                return com.applovin.impl.sdk.ad.b.a((c0c) obj2, (m5) obj);
            case 15:
                return ((c3) obj2).c((m5) obj);
            default:
                return ((v7) obj2).o((m5) obj);
        }
    }

    @Override // defpackage.xu8
    public void b(boolean z, ArrayList arrayList, ArrayList arrayList2) {
        com.newleaf.app.android.victor.common.vote.v2.a aVar = (com.newleaf.app.android.victor.common.vote.v2.a) this.b;
        if (z) {
            aVar.invoke();
        }
    }

    public void c(Display display) {
        p4b p4bVar = (p4b) this.b;
        p4bVar.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            p4bVar.f3856i = refreshRate;
            p4bVar.j = (refreshRate * 80) / 100;
        } else {
            hw6.u0();
            p4bVar.f3856i = C.TIME_UNSET;
            p4bVar.j = C.TIME_UNSET;
        }
    }

    @Override // com.applovin.shadow.okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return Util.asFactory$lambda$8((EventListener) this.b, call);
    }

    @Override // defpackage.z3a
    public Object execute() {
        pq pqVar = (pq) this.b;
        Iterator it = ((Iterable) ((m29) pqVar.b).i(new gx8(10))).iterator();
        while (it.hasNext()) {
            ((jw) pqVar.c).s((y90) it.next(), 1, false);
        }
        return null;
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 3:
                MediaView mediaView = VideoPlayerActivity.e;
                return "VideoPlayerActivity started, position: " + ((VideoPlayerActivity) obj).b;
            case 21:
                return "Dispatching event to server - " + ((TrackEventType) obj);
            default:
                return jl5.h("Load network from json config completed successfully: ", ((NetworkConfig) obj).getNetworkKey());
        }
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        VipPointsHistoryActivity vipPointsHistoryActivity = (VipPointsHistoryActivity) this.b;
        int i2 = VipPointsHistoryActivity.F;
        ((com.newleaf.app.android.victor.profile.points.a) vipPointsHistoryActivity.D()).j(false);
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        VipMainActivityV2 vipMainActivityV2 = (VipMainActivityV2) this.b;
        int i2 = VipMainActivityV2.W;
        ((ActivityResult) obj).getClass();
        ((com.newleaf.app.android.victor.vip.v2.a) vipMainActivityV2.D()).j(false);
    }

    @Override // com.tapjoy.TJCacheListener
    public void onCachingComplete(int i2) {
        d1.a((TJPlacementRequestListener) this.b, i2);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 7:
                jr0.h((Intent) obj);
                break;
            case 8:
                ((jub) obj).b.trySetResult(null);
                break;
            case 9:
                ((ScheduledFuture) obj).cancel(false);
                break;
            default:
                o.a((OnSuccessListener) obj, task);
                break;
        }
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener
    public void onCompletion(MaxAdapter.InitializationStatus initializationStatus, String str) {
        f.a((x4) this.b, initializationStatus, str);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 13:
                c.a((c) obj2, (AppSetIdInfo) obj);
                break;
            default:
                g6.a((io.adjoe.core.net.h6) obj2, (AppSetIdInfo) obj);
                break;
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        return l.a((l) this.b, view, ktbVar);
    }

    @Override // com.vungle.ads.internal.ui.view.b
    public void a(float f, float f2) {
        m.a((m) this.b, f, f2);
    }

    @Override // com.applovin.impl.c4.a
    public void a(int i2) {
        ((r5) this.b).a(i2);
    }

    @Override // com.applovin.impl.sdk.d.b
    public void a(d.a aVar) {
        ((e) this.b).c(aVar);
    }

    @Override // com.applovin.impl.v0.c
    public void a(v0.b bVar) {
        ((v0) this.b).a(bVar);
    }

    @Override // io.adjoe.core.net.s
    public void a(fd fdVar, g1 g1Var) {
        ((c1) this.b).a(fdVar, g1Var);
    }

    @Override // com.mbridge.msdk.config.component.info.provider.listener.a
    public void a(Map map) {
        ((com.mbridge.msdk.config.component.info.provider.a) this.b).b(map);
    }

    @Override // com.mbridge.msdk.config.activity.backdispatcher.b
    public void a() {
        ((VCCpt) this.b).j();
    }
}
