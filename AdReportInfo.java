package com.newleaf.app.android.victor.ad;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010=\u001a\u00020>R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u001a\u0010(\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u0012R\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001e\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u00109\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\t¨\u0006?"}, d2 = {"Lcom/newleaf/app/android/victor/ad/AdReportInfo;", "Ljava/io/Serializable;", "<init>", "()V", "changeAmount", "", "getChangeAmount", "()I", "setChangeAmount", "(I)V", RequestParameters.SUBRESOURCE_LOCATION, "getLocation", "setLocation", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "getAdUnitId", "()Ljava/lang/String;", "setAdUnitId", "(Ljava/lang/String;)V", "storyId", "getStoryId", "setStoryId", "chapterId", "getChapterId", "setChapterId", "chapOrder", "getChapOrder", "setChapOrder", "tBookId", "getTBookId", "setTBookId", "errInfo", "getErrInfo", "setErrInfo", "duration", "getDuration", "setDuration", "adName", "getAdName", "setAdName", "mapleAdId", "getMapleAdId", "setMapleAdId", "adPositionId", "getAdPositionId", "setAdPositionId", "playTraceId", "getPlayTraceId", "setPlayTraceId", "bookType", "getBookType", "setBookType", "adType", "getAdType", "()Ljava/lang/Integer;", "setAdType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "convertFree", "getConvertFree", "setConvertFree", "isVideoBook", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdReportInfo implements Serializable {

    @Nullable
    private Integer adType;
    private int changeAmount;
    private int chapOrder;
    private int convertFree;
    private int duration;
    private int location;

    @Nullable
    private String adUnitId = "";

    @NotNull
    private String storyId = "";

    @NotNull
    private String chapterId = "";

    @NotNull
    private String tBookId = "";

    @Nullable
    private String errInfo = "";

    @NotNull
    private String adName = AppLovinMediationProvider.ADMOB;

    @NotNull
    private String mapleAdId = "";
    private int adPositionId = -3;

    @Nullable
    private String playTraceId = "";
    private int bookType = 1;

    @NotNull
    public final String getAdName() {
        return this.adName;
    }

    public final int getAdPositionId() {
        return this.adPositionId;
    }

    @Nullable
    public final Integer getAdType() {
        return this.adType;
    }

    @Nullable
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    public final int getBookType() {
        return this.bookType;
    }

    public final int getChangeAmount() {
        return this.changeAmount;
    }

    public final int getChapOrder() {
        return this.chapOrder;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    public final int getConvertFree() {
        return this.convertFree;
    }

    public final int getDuration() {
        return this.duration;
    }

    @Nullable
    public final String getErrInfo() {
        return this.errInfo;
    }

    public final int getLocation() {
        return this.location;
    }

    @NotNull
    public final String getMapleAdId() {
        return this.mapleAdId;
    }

    @Nullable
    public final String getPlayTraceId() {
        return this.playTraceId;
    }

    @NotNull
    public final String getStoryId() {
        return this.storyId;
    }

    @NotNull
    public final String getTBookId() {
        return this.tBookId;
    }

    public final boolean isVideoBook() {
        int i2 = this.bookType;
        return i2 == 1 || i2 == 2 || i2 == 0;
    }

    public final void setAdName(@NotNull String str) {
        str.getClass();
        this.adName = str;
    }

    public final void setAdPositionId(int i2) {
        this.adPositionId = i2;
    }

    public final void setAdType(@Nullable Integer num) {
        this.adType = num;
    }

    public final void setAdUnitId(@Nullable String str) {
        this.adUnitId = str;
    }

    public final void setBookType(int i2) {
        this.bookType = i2;
    }

    public final void setChangeAmount(int i2) {
        this.changeAmount = i2;
    }

    public final void setChapOrder(int i2) {
        this.chapOrder = i2;
    }

    public final void setChapterId(@NotNull String str) {
        str.getClass();
        this.chapterId = str;
    }

    public final void setConvertFree(int i2) {
        this.convertFree = i2;
    }

    public final void setDuration(int i2) {
        this.duration = i2;
    }

    public final void setErrInfo(@Nullable String str) {
        this.errInfo = str;
    }

    public final void setLocation(int i2) {
        this.location = i2;
    }

    public final void setMapleAdId(@NotNull String str) {
        str.getClass();
        this.mapleAdId = str;
    }

    public final void setPlayTraceId(@Nullable String str) {
        this.playTraceId = str;
    }

    public final void setStoryId(@NotNull String str) {
        str.getClass();
        this.storyId = str;
    }

    public final void setTBookId(@NotNull String str) {
        str.getClass();
        this.tBookId = str;
    }
}
