package com.cicada.player.utils.webVtt;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class WebVttDialogue {
    public String mContent;
    public String mIdentifier;
    public List<SplitInfo> mSplitInfos = new ArrayList();
    public VttCueSetting mCueSettings = new VttCueSetting();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SplitInfo {
        public String content;
        public int index;
        public String pseudoClass;
        public List<String> styleIds = new ArrayList();

        public String toString() {
            StringBuilder sb = new StringBuilder("SplitInfo { index: ");
            sb.append(this.index);
            sb.append(", content: '");
            sb.append(this.content);
            sb.append("', styleIds: [");
            List<String> list = this.styleIds;
            if (list != null && !list.isEmpty()) {
                for (int i2 = 0; i2 < this.styleIds.size(); i2++) {
                    sb.append("'");
                    sb.append(this.styleIds.get(i2));
                    sb.append("'");
                }
            }
            return sb.toString();
        }
    }

    public void setCueSetting(Object obj) {
        this.mCueSettings = (VttCueSetting) obj;
    }

    public void setSplitInfos(Object obj) {
        this.mSplitInfos = (List) obj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WebVttDialogue { mContent: '");
        sb.append(this.mContent);
        sb.append("', mIdentifier: '");
        sb.append(this.mIdentifier);
        sb.append("', mCueSettings: ");
        VttCueSetting vttCueSetting = this.mCueSettings;
        sb.append(vttCueSetting == null ? "null" : vttCueSetting.toString());
        sb.append(", mSplitInfos: [");
        List<SplitInfo> list = this.mSplitInfos;
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < this.mSplitInfos.size(); i2++) {
                sb.append(this.mSplitInfos.get(i2).toString());
                if (i2 < this.mSplitInfos.size() - 1) {
                    sb.append(", ");
                }
            }
        }
        sb.append("] }");
        return sb.toString();
    }
}
