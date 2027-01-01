package com.newleaf.app.android.victor.bean;

import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001c\u0010#\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\u001a\u0010&\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\tR\u001c\u0010-\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR\u001c\u00100\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\tR:\u00103\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000205\u0018\u000104j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000205\u0018\u0001`6X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0007\"\u0004\b=\u0010\tR\u001c\u0010>\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0007\"\u0004\b@\u0010\tR\u001e\u0010A\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\bB\u0010\u001c\"\u0004\bC\u0010\u001eR\u001e\u0010D\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\bE\u0010\u001c\"\u0004\bF\u0010\u001eR\u001e\u0010G\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\bH\u0010\u001c\"\u0004\bI\u0010\u001eR\u001a\u0010J\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010'\"\u0004\bL\u0010)R\u001a\u0010M\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010'\"\u0004\bO\u0010)R\u001e\u0010P\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\bQ\u0010\u001c\"\u0004\bR\u0010\u001e¨\u0006S"}, d2 = {"Lcom/newleaf/app/android/victor/bean/ReportBean;", "Ljava/io/Serializable;", "<init>", "()V", "sceneName", "", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "pageName", "getPageName", "setPageName", "orderSrc", "getOrderSrc", "setOrderSrc", "bookId", "getBookId", "setBookId", "tBookId", "getTBookId", "setTBookId", "chapterId", "getChapterId", "setChapterId", "chapterOrderId", "", "getChapterOrderId", "()Ljava/lang/Integer;", "setChapterOrderId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "clipId", "getClipId", "setClipId", "clickClipId", "getClickClipId", "setClickClipId", "isQuickBuy", "()I", "setQuickBuy", "(I)V", "traceId", "getTraceId", "setTraceId", "playTraceId", "getPlayTraceId", "setPlayTraceId", "reportInfo", "getReportInfo", "setReportInfo", "additionalInfo", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getAdditionalInfo", "()Ljava/util/HashMap;", "setAdditionalInfo", "(Ljava/util/HashMap;)V", "prePage", "getPrePage", "setPrePage", "popPosition", "getPopPosition", "setPopPosition", "unlockFlow", "getUnlockFlow", "setUnlockFlow", "payMode", "getPayMode", "setPayMode", "screenType", "getScreenType", "setScreenType", "uiStyle", "getUiStyle", "setUiStyle", "thirdPayUiStyle", "getThirdPayUiStyle", "setThirdPayUiStyle", "purchaseScene", "getPurchaseScene", "setPurchaseScene", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReportBean implements Serializable {

    @Nullable
    private HashMap<String, Object> additionalInfo;
    private int isQuickBuy;
    private int thirdPayUiStyle;

    @Nullable
    private String sceneName = "";

    @Nullable
    private String pageName = "";

    @Nullable
    private String orderSrc = "";

    @Nullable
    private String bookId = "";

    @Nullable
    private String tBookId = "";

    @Nullable
    private String chapterId = "";

    @Nullable
    private Integer chapterOrderId = 0;

    @Nullable
    private String clipId = "";

    @Nullable
    private String clickClipId = "";

    @Nullable
    private String traceId = "";

    @Nullable
    private String playTraceId = "";

    @Nullable
    private String reportInfo = "";

    @Nullable
    private String prePage = "";

    @Nullable
    private String popPosition = "";

    @Nullable
    private Integer unlockFlow = -1;

    @Nullable
    private Integer payMode = -1;

    @Nullable
    private Integer screenType = 1;
    private int uiStyle = -1;

    @Nullable
    private Integer purchaseScene = 0;

    @Nullable
    public final HashMap<String, Object> getAdditionalInfo() {
        return this.additionalInfo;
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    @Nullable
    public final Integer getChapterOrderId() {
        return this.chapterOrderId;
    }

    @Nullable
    public final String getClickClipId() {
        return this.clickClipId;
    }

    @Nullable
    public final String getClipId() {
        return this.clipId;
    }

    @Nullable
    public final String getOrderSrc() {
        return this.orderSrc;
    }

    @Nullable
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    public final Integer getPayMode() {
        return this.payMode;
    }

    @Nullable
    public final String getPlayTraceId() {
        return this.playTraceId;
    }

    @Nullable
    public final String getPopPosition() {
        return this.popPosition;
    }

    @Nullable
    public final String getPrePage() {
        return this.prePage;
    }

    @Nullable
    public final Integer getPurchaseScene() {
        return this.purchaseScene;
    }

    @Nullable
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @Nullable
    public final String getSceneName() {
        return this.sceneName;
    }

    @Nullable
    public final Integer getScreenType() {
        return this.screenType;
    }

    @Nullable
    public final String getTBookId() {
        return this.tBookId;
    }

    public final int getThirdPayUiStyle() {
        return this.thirdPayUiStyle;
    }

    @Nullable
    public final String getTraceId() {
        return this.traceId;
    }

    public final int getUiStyle() {
        return this.uiStyle;
    }

    @Nullable
    public final Integer getUnlockFlow() {
        return this.unlockFlow;
    }

    /* JADX INFO: renamed from: isQuickBuy, reason: from getter */
    public final int getIsQuickBuy() {
        return this.isQuickBuy;
    }

    public final void setAdditionalInfo(@Nullable HashMap<String, Object> map) {
        this.additionalInfo = map;
    }

    public final void setBookId(@Nullable String str) {
        this.bookId = str;
    }

    public final void setChapterId(@Nullable String str) {
        this.chapterId = str;
    }

    public final void setChapterOrderId(@Nullable Integer num) {
        this.chapterOrderId = num;
    }

    public final void setClickClipId(@Nullable String str) {
        this.clickClipId = str;
    }

    public final void setClipId(@Nullable String str) {
        this.clipId = str;
    }

    public final void setOrderSrc(@Nullable String str) {
        this.orderSrc = str;
    }

    public final void setPageName(@Nullable String str) {
        this.pageName = str;
    }

    public final void setPayMode(@Nullable Integer num) {
        this.payMode = num;
    }

    public final void setPlayTraceId(@Nullable String str) {
        this.playTraceId = str;
    }

    public final void setPopPosition(@Nullable String str) {
        this.popPosition = str;
    }

    public final void setPrePage(@Nullable String str) {
        this.prePage = str;
    }

    public final void setPurchaseScene(@Nullable Integer num) {
        this.purchaseScene = num;
    }

    public final void setQuickBuy(int i2) {
        this.isQuickBuy = i2;
    }

    public final void setReportInfo(@Nullable String str) {
        this.reportInfo = str;
    }

    public final void setSceneName(@Nullable String str) {
        this.sceneName = str;
    }

    public final void setScreenType(@Nullable Integer num) {
        this.screenType = num;
    }

    public final void setTBookId(@Nullable String str) {
        this.tBookId = str;
    }

    public final void setThirdPayUiStyle(int i2) {
        this.thirdPayUiStyle = i2;
    }

    public final void setTraceId(@Nullable String str) {
        this.traceId = str;
    }

    public final void setUiStyle(int i2) {
        this.uiStyle = i2;
    }

    public final void setUnlockFlow(@Nullable Integer num) {
        this.unlockFlow = num;
    }
}
