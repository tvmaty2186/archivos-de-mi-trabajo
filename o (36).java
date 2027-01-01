package com.moloco.sdk.internal.publisher;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdErrorKt;
import defpackage.abc;
import defpackage.b46;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mqb;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.qub;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.x20;
import defpackage.yt9;
import defpackage.yz0;
import java.io.ByteArrayInputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.GZIPInputStream;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o implements AdLoad {
    public final Function1 a;
    public final String b;
    public final Function1 c;
    public final com.moloco.sdk.internal.ortb.d d;
    public final c0 e;
    public final AdFormatType f;
    public final com.moloco.sdk.internal.services.i g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.acm.recorder.b f1677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f1678i;
    public final uq1 j;
    public boolean k;
    public String l;
    public com.moloco.sdk.internal.ortb.model.d0 m;
    public final com.moloco.sdk.acm.i n;
    public yt9 o;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.Base64GzippedBidProcessor$process$2", f = "BidProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
        public int a;
        public final /* synthetic */ c0 b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c0 c0Var, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = c0Var;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            String string = null;
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.debug$default(molocoLogger, "Base64GzippedBidProcessor", "Starting bid response pre-process with base64 decode and gunzip", false, 4, null);
            c0 c0Var = this.b;
            String str = this.c;
            c0Var.getClass();
            try {
                byte[] bArrDecode = Base64.decode(str, 0);
                bArrDecode.getClass();
                MolocoLogger.debug$default(molocoLogger, "Base64GzippedBidProcessor", "Base64 decoded bidresponse: " + bArrDecode, false, 4, null);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                StringBuilder sb = new StringBuilder();
                byte[] bArr = new byte[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
                while (true) {
                    try {
                        try {
                            int i2 = gZIPInputStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            sb.append(new String(bArr, 0, i2, Charsets.UTF_8));
                        } catch (Exception unused) {
                            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "Base64GzippedBidProcessor", "Failed to unzip bidresponse, perhaps a non-gzipped response", null, false, 12, null);
                            byteArrayInputStream.close();
                            gZIPInputStream.close();
                        }
                    } catch (Throwable th) {
                        byteArrayInputStream.close();
                        gZIPInputStream.close();
                        throw th;
                    }
                }
                byteArrayInputStream.close();
                gZIPInputStream.close();
                string = sb.toString();
            } catch (Exception unused2) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "Base64GzippedBidProcessor", "Failed to base64 decode bidresponse, perhpas a non-base64 encoded response", null, false, 12, null);
            }
            MolocoLogger.debug$default(molocoLogger, "Base64GzippedBidProcessor", jl5.h("Processed bidresponse: ", string), false, 4, null);
            return string;
        }
    }

    public o(uq1 uq1Var, Function1 function1, String str, Function1 function2, com.moloco.sdk.internal.ortb.d dVar, c0 c0Var, AdFormatType adFormatType, com.moloco.sdk.internal.services.i iVar, com.moloco.sdk.acm.recorder.b bVar, Function0 function0) {
        str.getClass();
        dVar.getClass();
        adFormatType.getClass();
        iVar.getClass();
        bVar.getClass();
        this.a = function1;
        this.b = str;
        this.c = function2;
        this.d = dVar;
        this.e = c0Var;
        this.f = adFormatType;
        this.g = iVar;
        this.f1677h = bVar;
        this.f1678i = function0;
        pa2 pa2Var = ow2.a;
        this.j = abc.G(uq1Var, b46.a);
        this.n = ((com.moloco.sdk.acm.recorder.c) bVar).c(com.moloco.sdk.internal.client_metrics_data.e.LoadAd.c());
    }

    public static final com.moloco.sdk.internal.ortb.model.z a(o oVar, com.moloco.sdk.internal.ortb.model.d0 d0Var) {
        List list;
        com.moloco.sdk.internal.ortb.model.k kVar;
        List list2;
        oVar.getClass();
        if (d0Var == null || (list = d0Var.a) == null || (kVar = (com.moloco.sdk.internal.ortb.model.k) list.get(0)) == null || (list2 = kVar.a) == null) {
            return null;
        }
        return (com.moloco.sdk.internal.ortb.model.z) list2.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(o oVar, String str, ContinuationImpl continuationImpl) throws Throwable {
        d.c cVar;
        oVar.getClass();
        if (continuationImpl instanceof d.c) {
            cVar = (d.c) continuationImpl;
            int i2 = cVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new d.c(oVar, continuationImpl);
            }
        } else {
            cVar = new d.c(oVar, continuationImpl);
        }
        Object objS = cVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cVar.d;
        if (i3 == 0) {
            kotlin.b.b(objS);
            c0 c0Var = oVar.e;
            cVar.a = str;
            cVar.d = 1;
            objS = ki1.S(ow2.a, new b(c0Var, str, null), cVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) cVar.a;
            kotlin.b.b(objS);
        }
        String str2 = (String) objS;
        return str2 != null ? str2 : str;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final boolean isLoaded() {
        return this.k;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final void load(String str, AdLoad.Listener listener) {
        PackageInfo packageInfoC;
        Object objM806constructorimpl;
        str.getClass();
        com.moloco.sdk.internal.services.i iVar = this.g;
        Context context = iVar.a;
        boolean z = mqb.a;
        if (Build.VERSION.SDK_INT >= 26) {
            packageInfoC = x20.s();
        } else {
            try {
                packageInfoC = mqb.c();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfoC = null;
            }
        }
        if (packageInfoC == null) {
            try {
                String str2 = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
                packageInfoC = str2 == null ? null : context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }
        if (packageInfoC == null) {
            iVar.a("no_package");
            px8 px8Var = Result.Companion;
            objM806constructorimpl = qub.d(new Exception("No current WebView package exists"));
        } else {
            try {
                int applicationEnabledSetting = context.getPackageManager().getApplicationEnabledSetting(packageInfoC.packageName);
                if (applicationEnabledSetting == 2) {
                    iVar.a("disabled_by_system");
                    px8 px8Var2 = Result.Companion;
                    objM806constructorimpl = qub.d(new Exception("WebView component is disabled by system"));
                } else if (applicationEnabledSetting == 3) {
                    iVar.a("disabled_by_user");
                    px8 px8Var3 = Result.Companion;
                    objM806constructorimpl = qub.d(new Exception("WebView component is disabled by user"));
                } else if (applicationEnabledSetting != 4) {
                    px8 px8Var4 = Result.Companion;
                    objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                } else {
                    iVar.a("disabled_until_used");
                    px8 px8Var5 = Result.Companion;
                    objM806constructorimpl = qub.d(new Exception("WebView component is disabled until used"));
                }
            } catch (IllegalArgumentException e) {
                iVar.a("unknown_package");
                px8 px8Var6 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(e));
            }
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
        if (thM809exceptionOrNullimpl != null) {
            MolocoLogger.INSTANCE.error("AdLoad", yz0.i(thM809exceptionOrNullimpl, new StringBuilder("WebView Error: ")), thM809exceptionOrNullimpl, true);
            if (listener != null) {
                listener.onAdLoadFailed(MolocoAdErrorKt.createAdErrorInfo(this.b, MolocoAdError.ErrorType.AD_LOAD_WEBVIEW_FAILED));
                return;
            }
            return;
        }
        com.moloco.sdk.service_locator.h.b().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "AdLoadImpl", "load() called with bidResponseJson: ".concat(str), false, 4, null);
        ((AtomicLong) this.n.a.a).set(System.currentTimeMillis());
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.LoadAdAttempt.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
        String lowerCase = this.f.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        dVar.a(strC, lowerCase);
        ((com.moloco.sdk.acm.recorder.c) this.f1677h).a(dVar);
        ki1.C(this.j, null, null, new d.b(this, str, listener, jCurrentTimeMillis, null), 3);
    }
}
