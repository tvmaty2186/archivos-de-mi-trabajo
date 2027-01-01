package com.newleaf.app.android.victor.ad;

import com.mbridge.msdk.MBridgeConstans;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/ad/PurchaseFailReportInfo;", "Ljava/io/Serializable;", "<init>", "()V", "sceneName", "", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "pageName", "getPageName", "setPageName", "bookId", "getBookId", "setBookId", "chapterId", "getChapterId", "setChapterId", "chapterOrderId", "", "getChapterOrderId", "()Ljava/lang/Integer;", "setChapterOrderId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "skuPayType", "getSkuPayType", "()I", "setSkuPayType", "(I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PurchaseFailReportInfo implements Serializable {

    @Nullable
    private String sceneName = "";

    @Nullable
    private String pageName = "";

    @Nullable
    private String bookId = "";

    @Nullable
    private String chapterId = "";

    @Nullable
    private Integer chapterOrderId = 1;
    private int skuPayType = 11;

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
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    public final String getSceneName() {
        return this.sceneName;
    }

    public final int getSkuPayType() {
        return this.skuPayType;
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

    public final void setPageName(@Nullable String str) {
        this.pageName = str;
    }

    public final void setSceneName(@Nullable String str) {
        this.sceneName = str;
    }

    public final void setSkuPayType(int i2) {
        this.skuPayType = i2;
    }
}
