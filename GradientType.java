package io.bidmachine.rendering.model;

import com.tapjoy.TJKeyValueStorageKt;
import defpackage.l2c;
import defpackage.nb4;
import defpackage.ob4;
import defpackage.ul5;
import defpackage.x20;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lio/bidmachine/rendering/model/GradientType;", "", "Lul5;", "", TJKeyValueStorageKt.KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "", "toDrawableGradientType", "()I", "a", "Ljava/lang/String;", "Companion", "nb4", "Linear", "Radial", "Bilinear", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum GradientType implements ul5 {
    Linear("linear"),
    Radial("radial"),
    Bilinear("bilinear");


    @NotNull
    public static final nb4 Companion = new nb4();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String key;

    GradientType(String str) {
        this.key = str;
    }

    @Nullable
    public static final GradientType get(@Nullable String str) {
        Companion.getClass();
        return (GradientType) x20.l(values(), str);
    }

    @Override // defpackage.ul5
    @NotNull
    /* JADX INFO: renamed from: getKey, reason: from getter */
    public String getCom.tapjoy.TJKeyValueStorageKt.KEY java.lang.String() {
        return this.key;
    }

    public final int toDrawableGradientType() {
        int i2 = ob4.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 3;
        }
        l2c.g();
        return 0;
    }
}
