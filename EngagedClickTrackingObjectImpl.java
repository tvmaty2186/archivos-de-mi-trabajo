package io.bidmachine;

import com.explorestack.protobuf.Value;
import defpackage.g93;
import defpackage.ora;
import defpackage.t76;
import defpackage.ve;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lio/bidmachine/EngagedClickTrackingObjectImpl;", "Lora;", "unifiedAdCallback", "<init>", "(Lora;)V", "Lg93;", "engagedClickReport", "", "reportEngagedClick", "(Lg93;)V", "Lora;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EngagedClickTrackingObjectImpl {

    @NotNull
    private final ora unifiedAdCallback;

    public EngagedClickTrackingObjectImpl(@NotNull ora oraVar) {
        oraVar.getClass();
        this.unifiedAdCallback = oraVar;
    }

    public void reportEngagedClick(@NotNull g93 engagedClickReport) {
        engagedClickReport.getClass();
        Value contextValue = EngagedClickTrackingObjectImplKt.toContextValue(engagedClickReport);
        if (contextValue == null) {
            return;
        }
        ora oraVar = this.unifiedAdCallback;
        Map<String, ? extends Object> mapC = t76.c(new Pair("engaged_click_context", contextValue));
        ve veVar = (ve) oraVar;
        veVar.getClass();
        mapC.getClass();
        ((AdProcessCallback) veVar.b).onEngagedClick(mapC);
    }
}
