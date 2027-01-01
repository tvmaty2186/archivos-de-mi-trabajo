package io.bidmachine;

import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import defpackage.g93;
import defpackage.jr0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006\"\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lg93;", "Lcom/explorestack/protobuf/Value;", "toContextValue", "(Lg93;)Lcom/explorestack/protobuf/Value;", "", "KEY_ENGAGED_CLICK_CONTEXT", "Ljava/lang/String;", "KEY_ACTION", "KEY_CREATIVE_PROFILE", "KEY_PROFILE_SOURCE", "KEY_DIFF_SCORE", "KEY_AMBIENT_DIFF", "KEY_INTERACTION_DURATION_MS", "bidmachine-android-sdk_ba_3_8_0"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class EngagedClickTrackingObjectImplKt {

    @NotNull
    private static final String KEY_ACTION = "action";

    @NotNull
    private static final String KEY_AMBIENT_DIFF = "ambient_diff";

    @NotNull
    private static final String KEY_CREATIVE_PROFILE = "creative_profile";

    @NotNull
    private static final String KEY_DIFF_SCORE = "diff_score";

    @NotNull
    private static final String KEY_ENGAGED_CLICK_CONTEXT = "engaged_click_context";

    @NotNull
    private static final String KEY_INTERACTION_DURATION_MS = "interaction_duration_ms";

    @NotNull
    private static final String KEY_PROFILE_SOURCE = "profile_source";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Value toContextValue(g93 g93Var) {
        try {
            Struct.Builder builderNewBuilder = Struct.newBuilder();
            builderNewBuilder.getClass();
            jr0.H(builderNewBuilder, "action", g93Var.a.getValue());
            jr0.H(builderNewBuilder, KEY_CREATIVE_PROFILE, g93Var.b.getValue());
            jr0.H(builderNewBuilder, KEY_PROFILE_SOURCE, g93Var.c.getValue());
            jr0.G(builderNewBuilder, KEY_INTERACTION_DURATION_MS, Long.valueOf(g93Var.f));
            Double d = g93Var.d;
            if (d != null) {
                jr0.G(builderNewBuilder, KEY_DIFF_SCORE, Double.valueOf(d.doubleValue()));
            }
            Double d2 = g93Var.e;
            if (d2 != null) {
                jr0.G(builderNewBuilder, KEY_AMBIENT_DIFF, Double.valueOf(d2.doubleValue()));
            }
            Value.Builder structValue = Value.newBuilder().setStructValue(builderNewBuilder);
            structValue.getClass();
            Value valueBuild = structValue.build();
            valueBuild.getClass();
            return valueBuild;
        } catch (Throwable unused) {
            return null;
        }
    }
}
