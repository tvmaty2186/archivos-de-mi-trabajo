package io.bidmachine;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.OS;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.b7c;
import defpackage.d5c;
import defpackage.en4;
import defpackage.ez9;
import defpackage.fh5;
import defpackage.i7c;
import defpackage.lb0;
import defpackage.m7c;
import defpackage.p6c;
import defpackage.rya;
import defpackage.shb;
import defpackage.tm3;
import defpackage.v6c;
import defpackage.vc;
import defpackage.w6c;
import defpackage.x20;
import defpackage.y0c;
import io.bidmachine.protobuf.InitRequest;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v implements Runnable {
    public final /* synthetic */ w6c a;

    public v(w6c w6cVar) {
        this.a = w6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<en4> list;
        String[] list2;
        en4 en4Var;
        en4 en4Var2;
        String strE;
        ApiRequest.Builder builder = new ApiRequest.Builder();
        w6c w6cVar = this.a;
        LinkedList linkedList = w6cVar.f;
        if (linkedList.isEmpty()) {
            linkedList.addAll(w6cVar.e);
        }
        ApiRequest.Builder dataBinder = builder.url((String) linkedList.poll()).setDataBinder(new ApiRequest.ApiInitDataBinder());
        t tVarC = t.c();
        Context context = w6cVar.a;
        b7c b7cVarD = tVarC.d(context);
        io.bidmachine.internal.j jVar = b7cVarD.f322h;
        TargetingParams targetingParams = tVarC.u;
        InitRequest.Builder builderNewBuilder = InitRequest.newBuilder();
        MaskedSignals.Builder builderNewBuilder2 = MaskedSignals.newBuilder();
        io.bidmachine.internal.k kVar = b7cVarD.f;
        builderNewBuilder.setBmIfv(tVarC.e(context));
        kVar.c(new shb(w6cVar, 29, builderNewBuilder, tVarC), new vc(w6cVar, builderNewBuilder, builderNewBuilder2, jVar, tVarC, 14), new p6c(builderNewBuilder, 2));
        String packageName = context.getPackageName();
        if (packageName != null) {
            builderNewBuilder.setBundle(packageName);
        }
        builderNewBuilder.setSellerId(w6cVar.b);
        builderNewBuilder.setOs(OS.OS_ANDROID);
        builderNewBuilder.setOsv(Build.VERSION.RELEASE);
        String strF = rya.f(context);
        if (strF != null) {
            builderNewBuilder.setAppVer(strF);
        }
        builderNewBuilder.setSdk(BidMachine.NAME);
        builderNewBuilder.setSdkver("3.8.0");
        builderNewBuilder.setSessionId(b7cVarD.a);
        DeviceInfo deviceInfoObtain = DeviceInfo.obtain(context);
        int i2 = 0;
        kVar.d(new d5c(26, deviceInfoObtain, builderNewBuilder), new v6c(deviceInfoObtain, i2, builderNewBuilder2, jVar));
        builderNewBuilder.setMake(deviceInfoObtain.getManufacturer());
        builderNewBuilder.setDeviceType(DeviceInfoKt.toProtobufDeviceType(deviceInfoObtain.getDeviceType()));
        ConnectionType connectionTypeR = x20.r(context);
        builderNewBuilder.setContype(connectionTypeR);
        builderNewBuilder.setContext(RequestDataRetriever.createContext(w6cVar.a, tVarC, b7cVarD, targetingParams, builderNewBuilder2, connectionTypeR, null));
        PlatformData platformData = PlatformData.get(context);
        InitRequest.AndroidPlatformData.Builder builderNewBuilder3 = InitRequest.AndroidPlatformData.newBuilder();
        Integer minSdkVersion = platformData.getMinSdkVersion();
        Objects.requireNonNull(builderNewBuilder3);
        if (minSdkVersion != null) {
            builderNewBuilder3.setMinApiLevel(minSdkVersion.intValue());
        }
        String str = platformData.kotlinVersion;
        if (str != null) {
            builderNewBuilder3.setKotlinVersion(str);
        }
        fh5 fh5Var = w6cVar.f4458i;
        long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
        fh5Var.getClass();
        try {
            File file = new File(fh5Var.a.getFilesDir(), "bm/quality/startup");
            file.mkdirs();
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList = new ArrayList();
                int length = fileArrListFiles.length;
                int i3 = 0;
                while (i3 < length) {
                    File file2 = fileArrListFiles[i3];
                    String name = file2.getName();
                    name.getClass();
                    File[] fileArr = fileArrListFiles;
                    int iT = StringsKt.T(name, ".", 0, false, 6);
                    if (iT >= 1) {
                        String name2 = file2.getName();
                        name2.getClass();
                        Long lW0 = StringsKt.w0(ez9.K(iT, name2));
                        if (lW0 != null && lW0.longValue() > jCurrentTimeMillis) {
                            arrayList.add(file2);
                        }
                    }
                    i3++;
                    fileArrListFiles = fileArr;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    File file3 = (File) obj;
                    file3.getClass();
                    try {
                        strE = tm3.e(file3, Charsets.UTF_8);
                    } catch (Throwable unused) {
                        strE = null;
                    }
                    if (strE != null) {
                        arrayList2.add(strE);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList2.get(i5);
                    i5++;
                    try {
                        JSONObject jSONObject = new JSONObject((String) obj2);
                        try {
                            en4Var2 = new en4(jSONObject.getLong("startInitTime"), jSONObject.getLong("initDuration"), jSONObject.getBoolean("finished"));
                        } catch (Throwable unused2) {
                            en4Var2 = null;
                        }
                        en4Var = en4Var2;
                    } catch (Throwable unused3) {
                        en4Var = null;
                    }
                    if (en4Var != null) {
                        arrayList3.add(en4Var);
                    }
                }
                list = arrayList3;
            } else {
                list = EmptyList.INSTANCE;
            }
        } catch (Throwable unused4) {
            list = null;
        }
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        for (en4 en4Var3 : list) {
            builderNewBuilder3.addContentProviderStartupMetrics(InitRequest.AndroidPlatformData.ContentProviderStartupMetrics.newBuilder().setStartInitTime(lb0.M(en4Var3.a)).setInitDuration(en4Var3.b).setInitCompleted(en4Var3.c).build());
        }
        builderNewBuilder.setAndroid(builderNewBuilder3.build());
        Struct.Builder builderNewBuilder4 = Struct.newBuilder();
        Value.Builder builderNewBuilder5 = Value.newBuilder();
        ListValue.Builder builderNewBuilder6 = ListValue.newBuilder();
        ConcurrentHashMap concurrentHashMap = i7c.a;
        if (concurrentHashMap.isEmpty() && concurrentHashMap.isEmpty()) {
            try {
                AssetManager assets = context.getAssets();
                if (assets != null && (list2 = assets.list("bm_networks")) != null) {
                    int length2 = list2.length;
                    while (i2 < length2) {
                        i7c.a(assets, list2[i2]);
                        i2++;
                    }
                }
            } catch (Exception unused5) {
            }
        }
        for (m7c m7cVar : concurrentHashMap.values()) {
            builderNewBuilder6.addValues(w6c.a(m7cVar.a, m7cVar.d, m7cVar.b));
        }
        builderNewBuilder6.addValues(w6c.a(CampaignEx.JSON_KEY_MRAID, "3.8.0", "3.8.0.1"));
        builderNewBuilder6.addValues(w6c.a("vast", "3.8.0", "3.8.0.1"));
        builderNewBuilder6.addValues(w6c.a("nast", "1.0", "3.8.0.1"));
        builderNewBuilder6.addValues(w6c.a("adaptive_rendering", "3.8.0", "3.8.0.1"));
        builderNewBuilder4.putFields("networks_info", builderNewBuilder5.setListValue(builderNewBuilder6).build());
        builderNewBuilder.setExt(builderNewBuilder4.build());
        dataBinder.setRequestData(builderNewBuilder.build()).setCallback(new y0c(this)).request();
    }
}
