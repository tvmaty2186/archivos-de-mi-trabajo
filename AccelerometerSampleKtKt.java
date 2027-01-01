package gatewayprotocol.v1;

import com.google.protobuf.Timestamp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lkotlin/Function1;", "Lgatewayprotocol/v1/AccelerometerSampleKt$Dsl;", "", "block", "Lgatewayprotocol/v1/DynamicDeviceInfoOuterClass$AccelerometerSample;", "-initializeaccelerometerSample", "(Lkotlin/jvm/functions/Function1;)Lgatewayprotocol/v1/DynamicDeviceInfoOuterClass$AccelerometerSample;", "accelerometerSample", "copy", "(Lgatewayprotocol/v1/DynamicDeviceInfoOuterClass$AccelerometerSample;Lkotlin/jvm/functions/Function1;)Lgatewayprotocol/v1/DynamicDeviceInfoOuterClass$AccelerometerSample;", "Lgatewayprotocol/v1/DynamicDeviceInfoOuterClass$AccelerometerSampleOrBuilder;", "Lcom/google/protobuf/Timestamp;", "getClientTimestampOrNull", "(Lgatewayprotocol/v1/DynamicDeviceInfoOuterClass$AccelerometerSampleOrBuilder;)Lcom/google/protobuf/Timestamp;", "clientTimestampOrNull", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccelerometerSampleKtKt {
    @NotNull
    /* JADX INFO: renamed from: -initializeaccelerometerSample, reason: not valid java name */
    public static final DynamicDeviceInfoOuterClass.AccelerometerSample m579initializeaccelerometerSample(@NotNull Function1<? super AccelerometerSampleKt.Dsl, Unit> function1) {
        function1.getClass();
        AccelerometerSampleKt.Dsl.Companion companion = AccelerometerSampleKt.Dsl.INSTANCE;
        DynamicDeviceInfoOuterClass.AccelerometerSample.Builder builderNewBuilder = DynamicDeviceInfoOuterClass.AccelerometerSample.newBuilder();
        builderNewBuilder.getClass();
        AccelerometerSampleKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @NotNull
    public static final DynamicDeviceInfoOuterClass.AccelerometerSample copy(@NotNull DynamicDeviceInfoOuterClass.AccelerometerSample accelerometerSample, @NotNull Function1<? super AccelerometerSampleKt.Dsl, Unit> function1) {
        accelerometerSample.getClass();
        function1.getClass();
        AccelerometerSampleKt.Dsl.Companion companion = AccelerometerSampleKt.Dsl.INSTANCE;
        DynamicDeviceInfoOuterClass.AccelerometerSample.Builder builder = accelerometerSample.toBuilder();
        builder.getClass();
        AccelerometerSampleKt.Dsl dsl_create = companion._create(builder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Timestamp getClientTimestampOrNull(@NotNull DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder accelerometerSampleOrBuilder) {
        accelerometerSampleOrBuilder.getClass();
        if (accelerometerSampleOrBuilder.hasClientTimestamp()) {
            return accelerometerSampleOrBuilder.getClientTimestamp();
        }
        return null;
    }
}
