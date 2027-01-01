package io.adjoe.localization;

import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/adjoe/localization/LocalizationKey;", "", TJKeyValueStorageKt.KEY, "", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;)V", "getDefaultValue", "()Ljava/lang/String;", "getKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LocalizationKey {

    @NotNull
    private final String defaultValue;

    @NotNull
    private final String key;

    public LocalizationKey(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.key = str;
        this.defaultValue = str2;
    }

    public static /* synthetic */ LocalizationKey copy$default(LocalizationKey localizationKey, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = localizationKey.key;
        }
        if ((i2 & 2) != 0) {
            str2 = localizationKey.defaultValue;
        }
        return localizationKey.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefaultValue() {
        return this.defaultValue;
    }

    @NotNull
    public final LocalizationKey copy(@NotNull String key, @NotNull String defaultValue) {
        key.getClass();
        defaultValue.getClass();
        return new LocalizationKey(key, defaultValue);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalizationKey)) {
            return false;
        }
        LocalizationKey localizationKey = (LocalizationKey) other;
        return Intrinsics.b(this.key, localizationKey.key) && Intrinsics.b(this.defaultValue, localizationKey.defaultValue);
    }

    @NotNull
    public final String getDefaultValue() {
        return this.defaultValue;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final int hashCode() {
        return this.defaultValue.hashCode() + (this.key.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalizationKey(key=");
        sb.append(this.key);
        sb.append(", defaultValue=");
        return ij6.i(')', this.defaultValue, sb);
    }
}
