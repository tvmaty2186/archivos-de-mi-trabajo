package com.facebook.imageformat;

import android.app.ActivityManager;
import android.os.Build;
import android.util.Base64;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.l;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.c0;
import com.moloco.sdk.internal.o0;
import com.moloco.sdk.internal.ortb.model.H;
import com.moloco.sdk.internal.ortb.model.f;
import com.moloco.sdk.internal.ortb.model.m;
import com.moloco.sdk.internal.ortb.model.u;
import com.moloco.sdk.internal.ortb.model.w;
import com.moloco.sdk.internal.r;
import com.moloco.sdk.internal.services.bidtoken.i;
import com.moloco.sdk.internal.services.bidtoken.k;
import com.moloco.sdk.internal.services.bidtoken.n;
import com.moloco.sdk.internal.services.bidtoken.o;
import com.moloco.sdk.internal.services.bidtoken.p;
import com.moloco.sdk.internal.services.bidtoken.providers.v;
import com.moloco.sdk.internal.services.bidtoken.providers.x;
import com.moloco.sdk.internal.services.bidtoken.q;
import com.moloco.sdk.internal.services.g;
import com.moloco.sdk.internal.t;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityPlugin;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.privacy.InternalMolocoPrivacySettingsImpl;
import com.moloco.sdk.service_locator.h;
import com.moloco.sdk.service_locator.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0;
import defpackage.abc;
import defpackage.apa;
import defpackage.b46;
import defpackage.cd1;
import defpackage.dpa;
import defpackage.fj5;
import defpackage.j2a;
import defpackage.ju1;
import defpackage.mq5;
import defpackage.n38;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.rv;
import defpackage.u82;
import defpackage.ws1;
import defpackage.y02;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientJvmKt;
import java.lang.annotation.Annotation;
import java.util.Locale;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ d(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objH;
        int i2 = 4;
        int i3 = 0;
        switch (this.a) {
            case 0:
                return new e();
            case 1:
                BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
                return new n38(12);
            case 2:
                HttpClient httpClient = com.moloco.sdk.acm.http.a.a;
                if (httpClient == null) {
                    Intrinsics.h("httpClient");
                    throw null;
                }
                String str = com.moloco.sdk.acm.http.a.b;
                if (str != null) {
                    return new com.moloco.sdk.acm.http.e(httpClient, str);
                }
                Intrinsics.h("apiUrl");
                throw null;
            case 3:
                return HttpClientJvmKt.a(new com.moloco.sdk.acm.http.b(0));
            case 4:
                try {
                    px8 px8Var = Result.Companion;
                    pa2 pa2Var = ow2.a;
                    objH = Result.m806constructorimpl(abc.b(b46.a));
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Result.m809exceptionOrNullimpl(objH);
                return (ws1) (Result.m812isFailureimpl(objH) ? null : objH);
            case 5:
                return new o0(j.b());
            case 6:
                long j = r.c;
                apa apaVar = dpa.b;
                w wVar = w.End;
                H h2 = H.Top;
                m mVar = new m(wVar, h2, j);
                return new com.moloco.sdk.internal.ortb.model.d(mVar, mVar, new f(w.Center, H.Bottom, j), new com.moloco.sdk.internal.ortb.model.b(w.Start, h2, j), new u());
            case 7:
                return new t(j.b());
            case 8:
                return new com.moloco.sdk.internal.ortb.d((fj5) c0.a.getValue());
            case 9:
                return ju1.q("com.moloco.sdk.internal.ortb.model.VerticalAlignment", H.values(), new String[]{"top", TtmlNode.CENTER, "bottom"}, new Annotation[][]{null, null, null});
            case 10:
                return ju1.q("com.moloco.sdk.internal.ortb.model.HorizontalAlignment", w.values(), new String[]{"start", TtmlNode.CENTER, TtmlNode.END, TtmlNode.LEFT, TtmlNode.RIGHT}, new Annotation[][]{null, null, null, null, null});
            case 11:
                return new i0(new d(13), null, null);
            case 12:
                return new i0(new d(14), new d(15), new d(16));
            case 13:
                return Unit.a;
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return mq5.a(new com.moloco.sdk.acm.http.b(i2));
            case 18:
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ServerBidTokenService", "Creating BidTokenService instance", null, false, 12, null);
                HttpClient httpClientA = HttpClientJvmKt.a(new com.moloco.sdk.internal.http.a(com.moloco.sdk.service_locator.e.a().a(), com.moloco.sdk.service_locator.e.b().a(), i3));
                i iVar = new i();
                String language = Locale.getDefault().getLanguage();
                language.getClass();
                Build.VERSION.RELEASE.getClass();
                String str2 = Build.MANUFACTURER;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = Build.MODEL;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = Build.HARDWARE;
                com.moloco.sdk.internal.services.bidtoken.c cVar = new com.moloco.sdk.internal.services.bidtoken.c(httpClientA, iVar, new com.moloco.sdk.internal.services.bidtoken.f(language, str2, str3, str4 != null ? str4 : ""));
                j2a j2aVarB = rv.b();
                pa2 pa2Var2 = ow2.a;
                return new com.moloco.sdk.internal.services.bidtoken.r(cVar, abc.b(kotlin.coroutines.f.plus(j2aVarB, u82.b)), new q(new l(15), new g()));
            case 19:
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "BidTokenService", "Creating BidTokenService instance", null, false, 12, null);
                com.moloco.sdk.internal.services.bidtoken.r rVar = (com.moloco.sdk.internal.services.bidtoken.r) com.moloco.sdk.internal.services.bidtoken.a.a.getValue();
                g gVarB = h.b();
                com.moloco.sdk.internal.services.q qVarB = com.moloco.sdk.service_locator.e.b();
                Lazy lazy = com.moloco.sdk.service_locator.e.d;
                n nVar = new n(qVarB, (com.moloco.sdk.internal.services.f) lazy.getValue());
                com.moloco.sdk.internal.publisher.nativead.f fVar = new com.moloco.sdk.internal.publisher.nativead.f();
                v vVar = new v();
                vVar.a = Moloco.isInitialized();
                return new k(rVar, new o(gVarB, nVar, fVar, new com.moloco.sdk.internal.services.bidtoken.providers.l(cd1.i(vVar, new com.moloco.sdk.internal.services.bidtoken.providers.u(new p(new InternalMolocoPrivacySettingsImpl(com.moloco.sdk.internal.publisher.w.b(null)))), new com.moloco.sdk.internal.services.bidtoken.providers.r((ActivityManager) h.e.getValue()), new com.moloco.sdk.internal.services.bidtoken.providers.e(com.moloco.sdk.internal.publisher.w.b(null)), new com.moloco.sdk.internal.services.bidtoken.providers.t((com.moloco.sdk.internal.services.c) j.b.getValue()), new com.moloco.sdk.internal.services.bidtoken.providers.i((com.moloco.sdk.internal.services.v) com.moloco.sdk.service_locator.e.f.getValue()), new com.moloco.sdk.internal.services.bidtoken.providers.c((com.moloco.sdk.internal.services.n) h.c.getValue()), new com.moloco.sdk.internal.services.bidtoken.providers.n(com.moloco.sdk.service_locator.e.b(), (com.moloco.sdk.internal.services.f) lazy.getValue()), new com.moloco.sdk.internal.services.bidtoken.providers.g((com.moloco.sdk.internal.services.u) com.moloco.sdk.service_locator.e.c.getValue()), new com.moloco.sdk.internal.services.bidtoken.providers.b((com.moloco.sdk.internal.services.k) com.moloco.sdk.service_locator.e.g.getValue()), new com.moloco.sdk.internal.services.bidtoken.providers.p(new d(20)), new x(com.moloco.sdk.internal.publisher.w.b(null))))));
            case 20:
                return ((com.moloco.sdk.internal.ilrd.g) com.moloco.sdk.service_locator.b.e.getValue()).b;
            case 21:
                byte[] bArrDecode = Base64.decode(new byte[]{85, 108, 78, 66}, 0);
                bArrDecode.getClass();
                return kotlin.text.d.l(bArrDecode);
            case 22:
                return kotlin.text.d.l(new byte[]{82, 83, 65, 47, 69, 67, 66, 47, 79, 65, 69, 80, 87, 105, 116, 104, 83, 72, 65, 45, 50, 53, 54, 65, 110, 100, 77, 71, 70, 49, 80, 97, 100, 100, 105, 110, 103});
            case 23:
                return kotlin.text.d.l(new byte[]{65, 69, 83});
            case 24:
                byte[] bArrDecode2 = Base64.decode(new byte[]{81, 85, 86, 84, 76, 48, 100, 68, 84, 83, 57, 79, 98, 49, 66, 104, 90, 71, 82, 112, 98, 109, 99, 61}, 0);
                bArrDecode2.getClass();
                return kotlin.text.d.l(bArrDecode2);
            case 25:
                return new IvParameterSpec(Base64.decode(BuildConfig.MOLOCO_SDK_BIDTOKEN_SALT, 0));
            case 26:
                return MolocoUnityPlugin.context_delegate$lambda$0();
            case 27:
                return MolocoUnityPlugin.adManager_delegate$lambda$1();
            case 28:
                return Moloco.initializationHandler_delegate$lambda$7();
            default:
                return Moloco.bidTokenHandler_delegate$lambda$8();
        }
    }
}
