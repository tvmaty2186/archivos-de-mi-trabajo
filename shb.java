package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.applovin.impl.a1;
import com.applovin.impl.c3;
import com.applovin.impl.g1;
import com.applovin.impl.h1;
import com.applovin.impl.h2;
import com.applovin.impl.i2;
import com.applovin.impl.k4;
import com.applovin.impl.mediation.h;
import com.applovin.impl.q7;
import com.applovin.impl.r8;
import com.applovin.impl.w0;
import com.applovin.sdk.AppLovinPostbackListener;
import com.appsflyer.internal.AFa1tSDK;
import com.appsflyer.internal.AFd1uSDK;
import com.appsflyer.internal.AFi1aSDK;
import com.appsflyer.internal.AFj1sSDK;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.facebook.login.NativeAppLoginMethodHandler;
import com.mbridge.msdk.config.dynamic.binddata.wrapper.d;
import com.mbridge.msdk.config.manager.a;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;
import com.moloco.sdk.publisher.MolocoAdError;
import com.vungle.ads.internal.downloader.e;
import com.vungle.ads.internal.downloader.i;
import com.vungle.ads.internal.downloader.l;
import com.vungle.ads.internal.load.k;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.network.o;
import io.bidmachine.protobuf.InitRequest;
import io.bidmachine.rendering.internal.repository.b;
import io.bidmachine.rendering.internal.view.f;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.t;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class shb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ shb(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vyb aVar;
        switch (this.a) {
            case 0:
                lg5 lg5Var = (lg5) this.b;
                String str = (String) this.c;
                Function2 function2 = (Function2) this.d;
                View view = lg5Var.B;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ConstraintLayout constraintLayout = lg5Var.q;
                layoutParams.height = constraintLayout.getHeight();
                view.setLayoutParams(layoutParams);
                view.setTag(str);
                function2.invoke(view, Integer.valueOf(constraintLayout.getWidth()));
                break;
            case 1:
                py5 py5Var = (py5) this.b;
                ((w78) py5Var.b).h((mu9) this.c, (rl7) this.d);
                break;
            case 2:
                ((a) this.b).a((Context) this.d, (String) this.c);
                break;
            case 3:
                ((d) this.b).a((String) this.c, this.d);
                break;
            case 4:
                uyb uybVar = (uyb) this.b;
                String str2 = (String) this.c;
                wwa wwaVar = (wwa) this.d;
                try {
                    Context context = uybVar.f3234i;
                    context.getClass();
                    if (Intrinsics.b(str2, "exo")) {
                        mq5.b("PlayerFactory", "Create player (ExoPlayerImpl)", false, new Object[0]);
                        aVar = new wyb(context);
                    } else {
                        mq5.b("PlayerFactory", "Create player (MediaPlayerImpl)", false, new Object[0]);
                        aVar = new io.bidmachine.rendering.internal.adform.video.player.media.a(context);
                    }
                    aVar.f4429h = new iqb(uybVar, 1);
                    VideoMeasurer videoMeasurer = uybVar.x;
                    if (videoMeasurer != null) {
                        videoMeasurer.onViewCreated(aVar.u());
                    }
                    uybVar.y = aVar;
                    if (!uybVar.f.l) {
                        uybVar.z = wwaVar;
                        uybVar.g.c(uybVar);
                    } else {
                        ((b) uybVar.e).m(wwaVar, uybVar.d, new qza(uybVar));
                    }
                } catch (Throwable th) {
                    mq5.h(th);
                    uybVar.E(new eb3(th));
                    return;
                }
                break;
            case 5:
                ((com.applovin.impl.adview.a) this.b).a((String) this.c, (String) this.d);
                break;
            case 6:
                ((a1) this.b).a((w0) this.c, (Activity) this.d);
                break;
            case 7:
                ((com.applovin.impl.sdk.network.b) this.b).b((com.applovin.impl.sdk.network.d) this.c, (AppLovinPostbackListener) this.d);
                break;
            case 8:
                ((AFa1tSDK) this.b).e_((Context) this.c, (Intent) this.d);
                break;
            case 9:
                AFd1uSDK.getRevenue((AFd1uSDK) this.b, (Throwable) this.d, (String) this.c);
                break;
            case 10:
                ((AFj1sSDK) this.b).getMonetizationNetwork((AFi1aSDK) this.c, (Runnable) this.d);
                break;
            case 11:
                CustomTabLoginMethodHandler.onCustomTabComplete$lambda$0((CustomTabLoginMethodHandler) this.b, (LoginClient.Request) this.c, (Bundle) this.d);
                break;
            case 12:
                NativeAppLoginMethodHandler.processSuccessResponse$lambda$0((NativeAppLoginMethodHandler) this.b, (LoginClient.Request) this.c, (Bundle) this.d);
                break;
            case 13:
                ((MolocoUnityLoadCallback) this.b).onAdLoadFailed((String) this.c, ((MolocoAdError.AdCreateError) this.d).toString());
                break;
            case 14:
                ((MolocoUnityLoadCallback) this.b).onAdLoadFailed((String) this.c, ((MolocoAdError) this.d).toString());
                break;
            case 15:
                ((com.applovin.impl.sdk.d) this.b).a((com.applovin.impl.sdk.ad.b) this.c, (com.applovin.impl.sdk.d.b) this.d);
                break;
            case 16:
                f fVar = (f) this.b;
                ao aoVar = (ao) this.c;
                Function0 function0 = (Function0) this.d;
                int i2 = f.e;
                r3c r3cVar = fVar.d;
                if (r3cVar != null) {
                    ((io.bidmachine.rendering.internal.controller.a) r3cVar).e(aoVar, function0);
                }
                break;
            case 17:
                ((g1) this.b).b((h1) this.c, (dz1) this.d);
                break;
            case 18:
                ((g1) this.b).a((List) this.c, (dz1) this.d);
                break;
            case 19:
                ((h) this.b).a((String) this.c, (Runnable) this.d);
                break;
            case 20:
                ((h) this.b).a((c3) this.c, (Runnable) this.d);
                break;
            case 21:
                i.a((i) this.b, (l) this.c, (e) this.d);
                break;
            case 22:
                ((i2) this.b).b((h2) this.c, (List) this.d);
                break;
            case 23:
                k.a((com.vungle.ads.internal.load.l) this.b, (j3) this.c, (o) this.d);
                break;
            case 24:
                ((k4) this.b).a((View) this.c, (List) this.d);
                break;
            case 25:
                ((k4) this.b).a((String) this.c, (Runnable) this.d);
                break;
            case 26:
                ((com.applovin.impl.sdk.o) this.b).a((Long) this.c, this.d);
                break;
            case 27:
                q7.a((com.applovin.impl.sdk.l) this.b, (String) this.c, (com.applovin.impl.sdk.ad.b) this.d);
                break;
            case 28:
                ((r8) this.b).b((com.applovin.impl.sdk.network.e) this.c, (AppLovinPostbackListener) this.d);
                break;
            default:
                w6c w6cVar = (w6c) this.b;
                InitRequest.Builder builder = (InitRequest.Builder) this.c;
                t tVar = (t) this.d;
                ih.b(w6cVar.a);
                builder.setIfa(ih.a(w6cVar.a));
                String str3 = (String) tVar.n.a;
                if (!TextUtils.isEmpty(str3)) {
                    builder.setIfv(str3);
                }
                break;
        }
    }

    public /* synthetic */ shb(Object obj, String str, int i2, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.d = obj2;
        this.c = str;
    }
}
