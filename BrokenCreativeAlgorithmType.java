package io.bidmachine.rendering.model;

import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ns0;
import defpackage.ul5;
import defpackage.x20;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lio/bidmachine/rendering/model/BrokenCreativeAlgorithmType;", "", "Lul5;", "", TJKeyValueStorageKt.KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "Companion", "ns0", "ColorHistogram", "BrightnessVariance", "EdgeDetection", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum BrokenCreativeAlgorithmType implements ul5 {
    ColorHistogram("color_histogram"),
    BrightnessVariance("brightness_variance"),
    EdgeDetection("edge_detection");


    @NotNull
    public static final ns0 Companion = new ns0();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String key;

    BrokenCreativeAlgorithmType(String str) {
        this.key = str;
    }

    @Nullable
    public static final BrokenCreativeAlgorithmType get(@Nullable String str) {
        Companion.getClass();
        return (BrokenCreativeAlgorithmType) x20.l(values(), str);
    }

    @Override // defpackage.ul5
    @NotNull
    /* JADX INFO: renamed from: getKey, reason: from getter */
    public String getCom.tapjoy.TJKeyValueStorageKt.KEY java.lang.String() {
        return this.key;
    }
}
