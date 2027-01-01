package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class FilterWord {
    private List<FilterWord> dj;
    private boolean sya;
    private String ycx;
    private String zb;

    public FilterWord(String str, String str2) {
        this.ycx = str;
        this.zb = str2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.dj == null) {
            this.dj = new ArrayList();
        }
        this.dj.add(filterWord);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof FilterWord)) {
            return false;
        }
        FilterWord filterWord = (FilterWord) obj;
        return filterWord.getId().equals(getId()) && filterWord.getName().equals(getName());
    }

    public String getId() {
        return this.ycx;
    }

    public boolean getIsSelected() {
        return this.sya;
    }

    public String getName() {
        return this.zb;
    }

    public List<FilterWord> getOptions() {
        return this.dj;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.dj;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.ycx) || TextUtils.isEmpty(this.zb)) ? false : true;
    }

    public void setId(String str) {
        this.ycx = str;
    }

    public void setIsSelected(boolean z) {
        this.sya = z;
    }

    public void setName(String str) {
        this.zb = str;
    }

    public FilterWord() {
    }
}
