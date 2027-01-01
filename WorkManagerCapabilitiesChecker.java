package com.unity3d.ads.core.domain.capability;

import android.content.ComponentName;
import android.content.Context;
import defpackage.px8;
import defpackage.y02;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/unity3d/ads/core/domain/capability/WorkManagerCapabilitiesChecker;", "Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;", "context", "Landroid/content/Context;", "isClassPresent", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "invoke", "", "Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Android$Capability;", "isStartupProviderRegistered", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkManagerCapabilitiesChecker implements CapabilitiesChecker {
    private static final int NO_MATCH_FLAGS = 0;

    @NotNull
    public static final String STARTUP_PROVIDER_CLASS = "androidx.startup.InitializationProvider";

    @NotNull
    public static final String WORK_DATABASE_IMPL = "androidx.work.impl.WorkDatabase_Impl";

    @NotNull
    public static final String WORK_MANAGER = "androidx.work.WorkManager";

    @NotNull
    private final Context context;

    @NotNull
    private final Function1<String, Boolean> isClassPresent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.capability.WorkManagerCapabilitiesChecker$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, CapabilitiesCheckerKt.class, "isClassResolvable", "isClassResolvable(Ljava/lang/String;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String str) {
            str.getClass();
            return Boolean.valueOf(CapabilitiesCheckerKt.isClassResolvable(str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkManagerCapabilitiesChecker(@NotNull Context context, @NotNull Function1<? super String, Boolean> function1) {
        context.getClass();
        function1.getClass();
        this.context = context;
        this.isClassPresent = function1;
    }

    private final boolean isStartupProviderRegistered() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(this.context.getPackageManager().getProviderInfo(new ComponentName(this.context.getPackageName(), STARTUP_PROVIDER_CLASS), 0));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return Result.m813isSuccessimpl(objH);
    }

    @Override // com.unity3d.ads.core.domain.capability.CapabilitiesChecker
    @NotNull
    public List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> invoke() {
        ListBuilder listBuilderA = a.a();
        if (((Boolean) this.isClassPresent.invoke(WORK_MANAGER)).booleanValue()) {
            listBuilderA.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_WORK_MANAGER);
        }
        if (((Boolean) this.isClassPresent.invoke(WORK_DATABASE_IMPL)).booleanValue()) {
            listBuilderA.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_WORK_MANAGER_DATABASE_IMPL);
        }
        if (isStartupProviderRegistered()) {
            listBuilderA.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_ANDROIDX_STARTUP_PROVIDER);
        }
        return listBuilderA.build();
    }

    public /* synthetic */ WorkManagerCapabilitiesChecker(Context context, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? AnonymousClass1.INSTANCE : function1);
    }
}
