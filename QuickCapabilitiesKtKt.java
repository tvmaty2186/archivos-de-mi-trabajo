package gatewayprotocol.v1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\f\u001a+\u0010\b\u001a\u00020\r*\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\u000f\"\u0017\u0010\u0013\u001a\u0004\u0018\u00010\n*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\r*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"Lkotlin/Function1;", "Lgatewayprotocol/v1/QuickCapabilitiesKt$Dsl;", "", "block", "Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities;", "-initializequickCapabilities", "(Lkotlin/jvm/functions/Function1;)Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities;", "quickCapabilities", "copy", "(Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities;Lkotlin/jvm/functions/Function1;)Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities;", "Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Android;", "Lgatewayprotocol/v1/QuickCapabilitiesKt$AndroidKt$Dsl;", "(Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Android;Lkotlin/jvm/functions/Function1;)Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Android;", "Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Ios;", "Lgatewayprotocol/v1/QuickCapabilitiesKt$IosKt$Dsl;", "(Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Ios;Lkotlin/jvm/functions/Function1;)Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Ios;", "Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilitiesOrBuilder;", "getAndroidOrNull", "(Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilitiesOrBuilder;)Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Android;", "androidOrNull", "getIosOrNull", "(Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilitiesOrBuilder;)Lgatewayprotocol/v1/InitializationRequestOuterClass$QuickCapabilities$Ios;", "iosOrNull", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QuickCapabilitiesKtKt {
    @NotNull
    /* JADX INFO: renamed from: -initializequickCapabilities, reason: not valid java name */
    public static final InitializationRequestOuterClass.QuickCapabilities m641initializequickCapabilities(@NotNull Function1<? super QuickCapabilitiesKt.Dsl, Unit> function1) {
        function1.getClass();
        QuickCapabilitiesKt.Dsl.Companion companion = QuickCapabilitiesKt.Dsl.INSTANCE;
        InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
        builderNewBuilder.getClass();
        QuickCapabilitiesKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @NotNull
    public static final InitializationRequestOuterClass.QuickCapabilities copy(@NotNull InitializationRequestOuterClass.QuickCapabilities quickCapabilities, @NotNull Function1<? super QuickCapabilitiesKt.Dsl, Unit> function1) {
        quickCapabilities.getClass();
        function1.getClass();
        QuickCapabilitiesKt.Dsl.Companion companion = QuickCapabilitiesKt.Dsl.INSTANCE;
        InitializationRequestOuterClass.QuickCapabilities.Builder builder = quickCapabilities.toBuilder();
        builder.getClass();
        QuickCapabilitiesKt.Dsl dsl_create = companion._create(builder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final InitializationRequestOuterClass.QuickCapabilities.Android getAndroidOrNull(@NotNull InitializationRequestOuterClass.QuickCapabilitiesOrBuilder quickCapabilitiesOrBuilder) {
        quickCapabilitiesOrBuilder.getClass();
        if (quickCapabilitiesOrBuilder.hasAndroid()) {
            return quickCapabilitiesOrBuilder.getAndroid();
        }
        return null;
    }

    @Nullable
    public static final InitializationRequestOuterClass.QuickCapabilities.Ios getIosOrNull(@NotNull InitializationRequestOuterClass.QuickCapabilitiesOrBuilder quickCapabilitiesOrBuilder) {
        quickCapabilitiesOrBuilder.getClass();
        if (quickCapabilitiesOrBuilder.hasIos()) {
            return quickCapabilitiesOrBuilder.getIos();
        }
        return null;
    }

    @NotNull
    public static final InitializationRequestOuterClass.QuickCapabilities.Android copy(@NotNull InitializationRequestOuterClass.QuickCapabilities.Android android2, @NotNull Function1<? super QuickCapabilitiesKt.AndroidKt.Dsl, Unit> function1) {
        android2.getClass();
        function1.getClass();
        QuickCapabilitiesKt.AndroidKt.Dsl.Companion companion = QuickCapabilitiesKt.AndroidKt.Dsl.INSTANCE;
        InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder = android2.toBuilder();
        builder.getClass();
        QuickCapabilitiesKt.AndroidKt.Dsl dsl_create = companion._create(builder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @NotNull
    public static final InitializationRequestOuterClass.QuickCapabilities.Ios copy(@NotNull InitializationRequestOuterClass.QuickCapabilities.Ios ios, @NotNull Function1<? super QuickCapabilitiesKt.IosKt.Dsl, Unit> function1) {
        ios.getClass();
        function1.getClass();
        QuickCapabilitiesKt.IosKt.Dsl.Companion companion = QuickCapabilitiesKt.IosKt.Dsl.INSTANCE;
        InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder = ios.toBuilder();
        builder.getClass();
        QuickCapabilitiesKt.IosKt.Dsl dsl_create = companion._create(builder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
