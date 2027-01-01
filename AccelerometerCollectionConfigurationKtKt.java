package gatewayprotocol.v1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lkotlin/Function1;", "Lgatewayprotocol/v1/AccelerometerCollectionConfigurationKt$Dsl;", "", "block", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$AccelerometerCollectionConfiguration;", "-initializeaccelerometerCollectionConfiguration", "(Lkotlin/jvm/functions/Function1;)Lgatewayprotocol/v1/NativeConfigurationOuterClass$AccelerometerCollectionConfiguration;", "accelerometerCollectionConfiguration", "copy", "(Lgatewayprotocol/v1/NativeConfigurationOuterClass$AccelerometerCollectionConfiguration;Lkotlin/jvm/functions/Function1;)Lgatewayprotocol/v1/NativeConfigurationOuterClass$AccelerometerCollectionConfiguration;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccelerometerCollectionConfigurationKtKt {
    @NotNull
    /* JADX INFO: renamed from: -initializeaccelerometerCollectionConfiguration, reason: not valid java name */
    public static final NativeConfigurationOuterClass.AccelerometerCollectionConfiguration m578initializeaccelerometerCollectionConfiguration(@NotNull Function1<? super AccelerometerCollectionConfigurationKt.Dsl, Unit> function1) {
        function1.getClass();
        AccelerometerCollectionConfigurationKt.Dsl.Companion companion = AccelerometerCollectionConfigurationKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.AccelerometerCollectionConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.AccelerometerCollectionConfiguration.newBuilder();
        builderNewBuilder.getClass();
        AccelerometerCollectionConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @NotNull
    public static final NativeConfigurationOuterClass.AccelerometerCollectionConfiguration copy(@NotNull NativeConfigurationOuterClass.AccelerometerCollectionConfiguration accelerometerCollectionConfiguration, @NotNull Function1<? super AccelerometerCollectionConfigurationKt.Dsl, Unit> function1) {
        accelerometerCollectionConfiguration.getClass();
        function1.getClass();
        AccelerometerCollectionConfigurationKt.Dsl.Companion companion = AccelerometerCollectionConfigurationKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.AccelerometerCollectionConfiguration.Builder builder = accelerometerCollectionConfiguration.toBuilder();
        builder.getClass();
        AccelerometerCollectionConfigurationKt.Dsl dsl_create = companion._create(builder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
