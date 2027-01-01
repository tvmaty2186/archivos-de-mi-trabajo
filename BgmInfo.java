package com.newleaf.app.android.victor.interackPlayer.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/BgmInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bgm_name", "", "frame_start", "", "frame_end", "volume", "", "url", "<init>", "(Ljava/lang/String;IIFLjava/lang/String;)V", "getBgm_name", "()Ljava/lang/String;", "getFrame_start", "()I", "getFrame_end", "getVolume", "()F", "getUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BgmInfo extends BaseBean {

    @Nullable
    private final String bgm_name;
    private final int frame_end;
    private final int frame_start;

    @Nullable
    private final String url;
    private final float volume;

    public BgmInfo(@Nullable String str, int i2, int i3, float f, @Nullable String str2) {
        this.bgm_name = str;
        this.frame_start = i2;
        this.frame_end = i3;
        this.volume = f;
        this.url = str2;
    }

    public static /* synthetic */ BgmInfo copy$default(BgmInfo bgmInfo, String str, int i2, int i3, float f, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = bgmInfo.bgm_name;
        }
        if ((i4 & 2) != 0) {
            i2 = bgmInfo.frame_start;
        }
        if ((i4 & 4) != 0) {
            i3 = bgmInfo.frame_end;
        }
        if ((i4 & 8) != 0) {
            f = bgmInfo.volume;
        }
        if ((i4 & 16) != 0) {
            str2 = bgmInfo.url;
        }
        String str3 = str2;
        int i5 = i3;
        return bgmInfo.copy(str, i2, i5, f, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBgm_name() {
        return this.bgm_name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFrame_start() {
        return this.frame_start;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFrame_end() {
        return this.frame_end;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getVolume() {
        return this.volume;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final BgmInfo copy(@Nullable String bgm_name, int frame_start, int frame_end, float volume, @Nullable String url) {
        return new BgmInfo(bgm_name, frame_start, frame_end, volume, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BgmInfo)) {
            return false;
        }
        BgmInfo bgmInfo = (BgmInfo) other;
        return Intrinsics.b(this.bgm_name, bgmInfo.bgm_name) && this.frame_start == bgmInfo.frame_start && this.frame_end == bgmInfo.frame_end && Float.compare(this.volume, bgmInfo.volume) == 0 && Intrinsics.b(this.url, bgmInfo.url);
    }

    @Nullable
    public final String getBgm_name() {
        return this.bgm_name;
    }

    public final int getFrame_end() {
        return this.frame_end;
    }

    public final int getFrame_start() {
        return this.frame_start;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final float getVolume() {
        return this.volume;
    }

    public int hashCode() {
        String str = this.bgm_name;
        int iA = js1.a(this.volume, ij6.d(this.frame_end, ij6.d(this.frame_start, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31);
        String str2 = this.url;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.bgm_name;
        int i2 = this.frame_start;
        int i3 = this.frame_end;
        float f = this.volume;
        String str2 = this.url;
        StringBuilder sbL = v10.l(i2, "BgmInfo(bgm_name=", str, ", frame_start=", ", frame_end=");
        sbL.append(i3);
        sbL.append(", volume=");
        sbL.append(f);
        sbL.append(", url=");
        return dv9.l(sbL, str2, ")");
    }
}
