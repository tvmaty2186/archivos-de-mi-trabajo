package defpackage;

import android.graphics.ImageDecoder;
import android.os.Bundle;
import android.view.View;
import com.crazymaple.apm.ApmScene;
import com.crazymaple.apm.SpanResult;
import com.crazymaple.eventtracking.EventTrackingLogger;
import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.client.CmImApiClient;
import com.crazymaple.im.client.CmImTokenRequestEventListener;
import com.crazymaple.im.client.CmImTokenRequestTiming;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.facebook.react.module.model.ReactModuleInfo;
import com.newleaf.app.android.victor.cmsrn.CmsBaseReactActivity;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAccountModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppInfoModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppStateModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsEventBusModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsLoadingModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsNetworkModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsPermissionModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsRouterModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsStorageModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsToastModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsTrackModuleSpec;
import java.io.EOFException;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealCall;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class zg0 implements ud7, q44, ClientLogger.Logger, mc3, EventTrackingLogger, qj8, ju0 {
    public final /* synthetic */ int a;

    public /* synthetic */ zg0(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ ImageDecoder.Source e(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    public static /* synthetic */ void g() throws EOFException {
        throw new EOFException();
    }

    public static /* synthetic */ void h(int i2, int i3) {
        throw new IllegalArgumentException("ByteString would be too long: " + i2 + ((Object) Marker.ANY_NON_NULL_MARKER) + i3);
    }

    public static /* synthetic */ void i(int i2, Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append((Object) "#read(byte[]) returned invalid result: ");
        sb.append(i2);
        sb.append((Object) "\nThe InputStream implementation is buggy.");
        throw new IllegalStateException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(int i2, String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i2));
    }

    public static /* synthetic */ void l(int i2, StringBuilder sb) {
        sb.append(i2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* synthetic */ void m(long j, Object obj) throws EOFException {
        throw new EOFException("\\n not found: limit=" + j + ((Object) " content=") + obj + (char) 8230);
    }

    public static /* synthetic */ void n(long j, String str) {
        throw new IllegalStateException((str + j).toString());
    }

    public static /* synthetic */ void o(Object obj) {
        throw new AssertionError(obj);
    }

    public static /* synthetic */ void p(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void q(String str, float f, Object obj, float f2) {
        throw new IllegalStateException(str + f + obj + f2 + ((Object) ")"));
    }

    public static /* synthetic */ void r(StringBuilder sb, long j) {
        sb.append(j);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void s(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void t(Throwable th) {
        throw new IllegalArgumentException(th);
    }

    public static /* synthetic */ void u(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void v(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void x(String str, String str2, String str3, Runnable runnable) {
        lk6 lk6VarD = mb1.d(str, new ub1(str2, 0, str3, ApmScene.PAGE));
        try {
            runnable.run();
            Unit unit = Unit.a;
        } finally {
            lk6VarD.a(SpanResult.SUCCESS, b.d());
        }
    }

    @Override // defpackage.mc3
    public nc3 a(RealCall realCall) {
        CmImApiClient.Companion companion = CmImApiClient.Companion;
        CmImTokenRequestTiming cmImTokenRequestTiming = (CmImTokenRequestTiming) CmImTokenRequestTiming.class.cast(realCall.request().e.get(CmImTokenRequestTiming.class));
        return cmImTokenRequestTiming != null ? new CmImTokenRequestEventListener(cmImTokenRequestTiming) : nc3.NONE;
    }

    @Override // defpackage.q44
    public Object apply(Object obj) {
        bi3 bi3Var = (bi3) obj;
        bi3Var.getClass();
        return bi3Var.getClass().getSimpleName();
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        return new qd1(bundle.getInt(Integer.toString(0, 36), -1), bundle.getInt(Integer.toString(1, 36), -1), bundle.getInt(Integer.toString(2, 36), -1), bundle.getByteArray(Integer.toString(3, 36)));
    }

    @Override // com.crazymaple.im.client.ClientLogger.Logger
    public void d(String str, String str2) {
        str.getClass();
        str2.getClass();
    }

    @Override // defpackage.qj8
    public Map k() {
        return b.h(new Pair(NativeCmsNetworkModuleSpec.NAME, new ReactModuleInfo(NativeCmsNetworkModuleSpec.NAME, NativeCmsNetworkModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsLoadingModuleSpec.NAME, new ReactModuleInfo(NativeCmsLoadingModuleSpec.NAME, NativeCmsLoadingModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsToastModuleSpec.NAME, new ReactModuleInfo(NativeCmsToastModuleSpec.NAME, NativeCmsToastModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsStorageModuleSpec.NAME, new ReactModuleInfo(NativeCmsStorageModuleSpec.NAME, NativeCmsStorageModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsAppStateModuleSpec.NAME, new ReactModuleInfo(NativeCmsAppStateModuleSpec.NAME, NativeCmsAppStateModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsEventBusModuleSpec.NAME, new ReactModuleInfo(NativeCmsEventBusModuleSpec.NAME, NativeCmsEventBusModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsTrackModuleSpec.NAME, new ReactModuleInfo(NativeCmsTrackModuleSpec.NAME, NativeCmsTrackModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsPermissionModuleSpec.NAME, new ReactModuleInfo(NativeCmsPermissionModuleSpec.NAME, NativeCmsPermissionModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsAppInfoModuleSpec.NAME, new ReactModuleInfo(NativeCmsAppInfoModuleSpec.NAME, NativeCmsAppInfoModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsAccountModuleSpec.NAME, new ReactModuleInfo(NativeCmsAccountModuleSpec.NAME, NativeCmsAccountModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsRouterModuleSpec.NAME, new ReactModuleInfo(NativeCmsRouterModuleSpec.NAME, NativeCmsRouterModuleSpec.NAME, false, false, false, true)), new Pair(NativeCmsSharedDataModuleSpec.NAME, new ReactModuleInfo(NativeCmsSharedDataModuleSpec.NAME, NativeCmsSharedDataModuleSpec.NAME, false, false, false, true)));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    @Override // com.crazymaple.eventtracking.EventTrackingLogger
    public void log(String str, Throwable th) {
        str.getClass();
        if (th != null) {
            StringBuilder sbS = ij6.s(str, " (");
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            } else {
                if (StringsKt.V(message)) {
                    message = null;
                }
                if (message == null) {
                    message = th.getClass().getSimpleName();
                }
            }
            str = ij6.i(')', message, sbS);
        }
        ClientLogger.d("CMS_IM_LOG_TRACKING", str);
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        switch (this.a) {
            case 1:
                view.getClass();
                wy4 wy4Var = z69.f4703h;
                goa.b(wy4Var != null ? wy4Var.d : 0, view);
                break;
            case 24:
                int i2 = CmsBaseReactActivity.A;
                view.getClass();
                wy4 wy4VarF = ktbVar.a.f(7);
                wy4VarF.getClass();
                z69.q(wy4VarF);
                view.setPadding(wy4VarF.a, 0, wy4VarF.c, wy4VarF.d);
                break;
            default:
                int i3 = ComicActivity.E;
                view.getClass();
                wy4 wy4VarF2 = ktbVar.a.f(7);
                wy4VarF2.getClass();
                z69.q(wy4VarF2);
                view.setPadding(wy4VarF2.a, 0, wy4VarF2.c, 0);
                break;
        }
        return ktbVar;
    }
}
