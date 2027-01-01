package com.newleaf.app.android.victor.cmsrn.bridge.report;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsTrackModuleSpec;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tapjoy.TJAdUnitConstants;
import defpackage.c35;
import defpackage.ix1;
import defpackage.ix6;
import defpackage.j2b;
import defpackage.jx6;
import defpackage.ks6;
import defpackage.kx6;
import defpackage.lt8;
import defpackage.oya;
import defpackage.px8;
import defpackage.qc4;
import defpackage.y02;
import defpackage.zy5;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f`\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/report/NativeTrackModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsTrackModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lcom/facebook/react/bridge/ReadableMap;", "Lix6;", "toReportParams", "(Lcom/facebook/react/bridge/ReadableMap;)Lix6;", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "propertiesForPerformance", "(Lix6;)Ljava/util/LinkedHashMap;", TJAdUnitConstants.String.BEACON_PARAMS, "", "trackEvent", "(Lcom/facebook/react/bridge/ReadableMap;)V", "trackPerformance", "Lcom/facebook/react/bridge/WritableMap;", "getReportParams", "()Lcom/facebook/react/bridge/WritableMap;", "Lkx6;", "reporter", "Lkx6;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeTrackModule extends NativeCmsTrackModuleSpec {

    @NotNull
    private final kx6 reporter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeTrackModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        new c35(21);
        new ks6(this, 6);
        this.reporter = new kx6();
    }

    private final LinkedHashMap<String, Object> propertiesForPerformance(ix6 ix6Var) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reporter$lambda$0(ix6 ix6Var) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reporter$lambda$1(NativeTrackModule nativeTrackModule, ix6 ix6Var) {
        throw null;
    }

    private final ix6 toReportParams(ReadableMap readableMap) {
        Object objH;
        JsonObject jsonObjectQ = oya.d.q(readableMap);
        if (jsonObjectQ != null) {
            try {
                px8 px8Var = Result.Companion;
                if (qc4.a.fromJson((JsonElement) jsonObjectQ, jx6.class) != null) {
                    throw new ClassCastException();
                }
                objH = Result.m806constructorimpl(null);
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                if (objH != null) {
                    j2b.c();
                    return null;
                }
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
        }
        return null;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsTrackModuleSpec
    @Nullable
    public WritableMap getReportParams() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        c cVar = lt8.a;
        writableMapCreateMap.putString("pageName", cVar.a);
        writableMapCreateMap.putString("sceneName", cVar.c);
        writableMapCreateMap.putString("prePageName", cVar.b);
        ix1 ix1Var = cVar.f2314i;
        String str = ix1Var != null ? ix1Var.a : null;
        if (str == null) {
            str = "";
        }
        writableMapCreateMap.putString("bookId", str);
        ix1 ix1Var2 = cVar.f2314i;
        String str2 = ix1Var2 != null ? ix1Var2.d : null;
        if (str2 == null) {
            str2 = "";
        }
        writableMapCreateMap.putString("tBookId", str2);
        ix1 ix1Var3 = cVar.f2314i;
        String str3 = ix1Var3 != null ? ix1Var3.e : null;
        if (str3 == null) {
            str3 = "";
        }
        writableMapCreateMap.putString("chapId", str3);
        ix1 ix1Var4 = cVar.f2314i;
        String str4 = ix1Var4 != null ? ix1Var4.b : null;
        if (str4 == null) {
            str4 = "";
        }
        writableMapCreateMap.putString("chapOrderId", str4);
        ix1 ix1Var5 = cVar.f2314i;
        String str5 = ix1Var5 != null ? ix1Var5.e : null;
        if (str5 == null) {
            str5 = "";
        }
        writableMapCreateMap.putString("clipId", str5);
        ix1 ix1Var6 = cVar.f2314i;
        String str6 = ix1Var6 != null ? ix1Var6.f : null;
        writableMapCreateMap.putString("playTraceId", str6 != null ? str6 : "");
        return writableMapCreateMap;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsTrackModuleSpec
    public void trackEvent(@Nullable ReadableMap params) {
        Objects.toString(params);
        zy5 zy5Var = zy5.a;
        toReportParams(params);
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsTrackModuleSpec
    public void trackPerformance(@Nullable ReadableMap params) {
        Objects.toString(params);
        zy5 zy5Var = zy5.a;
        toReportParams(params);
    }
}
