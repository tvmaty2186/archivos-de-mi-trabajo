package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class SearchHistoryEntity extends BaseBean {

    @NonNull
    private String searchKey;
    private Long searchTimeMs;
    private String userId;

    public SearchHistoryEntity(String str, Long l, String str2) {
        this.searchKey = str;
        this.searchTimeMs = l;
        this.userId = str2;
    }

    public String getSearchKey() {
        return this.searchKey;
    }

    public Long getSearchTimeMs() {
        return this.searchTimeMs;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setSearchKey(String str) {
        this.searchKey = str;
    }

    public void setSearchTimeMs(Long l) {
        this.searchTimeMs = l;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public SearchHistoryEntity() {
    }
}
