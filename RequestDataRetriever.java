package io.bidmachine;

import android.content.SharedPreferences;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.Context;
import defpackage.b7c;
import defpackage.gf8;
import defpackage.lb0;
import io.bidmachine.protobuf.sdk.App;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/bidmachine/RequestDataRetriever;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/bidmachine/t;", "bidMachineImpl", "Lb7c;", "privacyContext", "Lio/bidmachine/TargetingParams;", "targetingParams", "Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;", "maskedSignalsBuilder", "Lcom/explorestack/protobuf/adcom/ConnectionType;", "connectionType", "Lio/bidmachine/AdsType;", "adsType", "Lcom/explorestack/protobuf/adcom/Context;", "createContext", "(Landroid/content/Context;Lio/bidmachine/t;Lb7c;Lio/bidmachine/TargetingParams;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lcom/explorestack/protobuf/adcom/ConnectionType;Lio/bidmachine/AdsType;)Lcom/explorestack/protobuf/adcom/Context;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RequestDataRetriever {

    @NotNull
    public static final RequestDataRetriever INSTANCE = new RequestDataRetriever();

    private RequestDataRetriever() {
    }

    @NotNull
    public static final Context createContext(@NotNull android.content.Context context, @NotNull t bidMachineImpl, @NotNull b7c privacyContext, @NotNull TargetingParams targetingParams, @NotNull MaskedSignals.Builder maskedSignalsBuilder, @Nullable ConnectionType connectionType, @Nullable AdsType adsType) {
        context.getClass();
        bidMachineImpl.getClass();
        privacyContext.getClass();
        targetingParams.getClass();
        maskedSignalsBuilder.getClass();
        io.bidmachine.internal.k kVar = privacyContext.f;
        io.bidmachine.internal.j jVar = privacyContext.f322h;
        Context.Builder builderNewBuilder = Context.newBuilder();
        builderNewBuilder.getClass();
        Context.App.Builder builderNewBuilder2 = Context.App.newBuilder();
        builderNewBuilder2.getClass();
        Publisher publisher = bidMachineImpl.v;
        if (publisher != null) {
            publisher.build(builderNewBuilder2);
        }
        bidMachineImpl.f3268h.build(context, builderNewBuilder2);
        TargetingParams.Data data = targetingParams.getData();
        String storeUrl = data.getStoreUrl();
        if (storeUrl != null) {
            builderNewBuilder2.setStoreurl(storeUrl);
        }
        builderNewBuilder2.setPaid(Intrinsics.b(data.isPaid(), Boolean.TRUE));
        App.Builder builderNewBuilder3 = App.newBuilder();
        builderNewBuilder3.getClass();
        TargetingParams.Data data2 = targetingParams.getData();
        String storeCategory = data2.getStoreCategory();
        if (storeCategory != null) {
            builderNewBuilder3.setStorecat(storeCategory);
        }
        List<String> storeSubCategories = data2.getStoreSubCategories();
        if (storeSubCategories != null) {
            Iterator<T> it = storeSubCategories.iterator();
            while (it.hasNext()) {
                builderNewBuilder3.addStoresubcat((String) it.next());
            }
        }
        String framework = data2.getFramework();
        if (framework != null) {
            builderNewBuilder3.setFmwname(framework);
        }
        bidMachineImpl.r.fill(builderNewBuilder3);
        long j = bidMachineImpl.z;
        if (j == 0) {
            SharedPreferences sharedPreferencesA = gf8.a(context);
            long jG = gf8.G(sharedPreferencesA, "first_app_launch_ms", 0L);
            if (jG == 0) {
                jG = System.currentTimeMillis();
                gf8.K(sharedPreferencesA, "first_app_launch_ms", Long.valueOf(jG));
            }
            j = jG;
            bidMachineImpl.z = j;
        }
        if (j > 0) {
            builderNewBuilder3.setFirstLaunchTime(lb0.M(j));
        }
        long jG2 = gf8.G(gf8.a(context), "sdk_install_time", 0L);
        if (jG2 > 0) {
            builderNewBuilder3.setSdkInstallTime(lb0.M(jG2));
        }
        builderNewBuilder2.addExtProto(Any.pack(builderNewBuilder3.build()));
        builderNewBuilder.setApp(builderNewBuilder2);
        BlockedParams blockedParams = targetingParams.getBlockedParams();
        if (blockedParams != null) {
            Context.Restrictions.Builder builderNewBuilder4 = Context.Restrictions.newBuilder();
            blockedParams.build(builderNewBuilder4);
            builderNewBuilder.setRestrictions(builderNewBuilder4);
        }
        Context.User.Builder builderNewBuilder5 = Context.User.newBuilder();
        builderNewBuilder5.getClass();
        io.bidmachine.internal.b.b(targetingParams, builderNewBuilder5, maskedSignalsBuilder, kVar, jVar);
        bidMachineImpl.j.build(context, builderNewBuilder5, privacyContext.a, adsType);
        builderNewBuilder.setUser(builderNewBuilder5);
        bidMachineImpl.f3269i.build(context, builderNewBuilder, kVar, maskedSignalsBuilder, jVar, connectionType);
        Context.Regs.Builder builderNewBuilder6 = Context.Regs.newBuilder();
        builderNewBuilder6.getClass();
        RequestDataRetrieverKt.fill(builderNewBuilder6, privacyContext, maskedSignalsBuilder);
        builderNewBuilder.setRegs(builderNewBuilder6);
        Context contextBuild = builderNewBuilder.build();
        contextBuild.getClass();
        return contextBuild;
    }
}
