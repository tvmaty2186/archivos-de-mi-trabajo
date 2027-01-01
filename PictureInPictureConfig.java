package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PictureInPictureConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", "type", "", "day", "<init>", "(ZII)V", "getEnable", "()Z", "getType", "()I", "getDay", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PictureInPictureConfig extends BaseBean {
    private final int day;
    private final boolean enable;
    private final int type;

    public PictureInPictureConfig(boolean z, int i2, int i3) {
        this.enable = z;
        this.type = i2;
        this.day = i3;
    }

    public static /* synthetic */ PictureInPictureConfig copy$default(PictureInPictureConfig pictureInPictureConfig, boolean z, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = pictureInPictureConfig.enable;
        }
        if ((i4 & 2) != 0) {
            i2 = pictureInPictureConfig.type;
        }
        if ((i4 & 4) != 0) {
            i3 = pictureInPictureConfig.day;
        }
        return pictureInPictureConfig.copy(z, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    @NotNull
    public final PictureInPictureConfig copy(boolean enable, int type, int day) {
        return new PictureInPictureConfig(enable, type, day);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PictureInPictureConfig)) {
            return false;
        }
        PictureInPictureConfig pictureInPictureConfig = (PictureInPictureConfig) other;
        return this.enable == pictureInPictureConfig.enable && this.type == pictureInPictureConfig.type && this.day == pictureInPictureConfig.day;
    }

    public final int getDay() {
        return this.day;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.day) + ij6.d(this.type, Boolean.hashCode(this.enable) * 31, 31);
    }

    @NotNull
    public String toString() {
        boolean z = this.enable;
        int i2 = this.type;
        int i3 = this.day;
        StringBuilder sb = new StringBuilder("PictureInPictureConfig(enable=");
        sb.append(z);
        sb.append(", type=");
        sb.append(i2);
        sb.append(", day=");
        return js1.k(sb, ")", i3);
    }
}
