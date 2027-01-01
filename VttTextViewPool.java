package com.cicada.player.utils.webVtt;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class VttTextViewPool {
    private Context mContext;
    private List<VttTextView> idelTextViewList = new ArrayList();
    private List<VttTextView> busyTextViewList = new ArrayList();

    public VttTextViewPool(Context context) {
        this.mContext = context;
    }

    public VttTextView obtain() {
        VttTextView vttTextView;
        if (this.idelTextViewList.isEmpty()) {
            vttTextView = new VttTextView(this.mContext);
        } else {
            vttTextView = this.idelTextViewList.get(0);
            this.idelTextViewList.remove(vttTextView);
        }
        this.busyTextViewList.add(vttTextView);
        return vttTextView;
    }

    public void recycle(VttTextView vttTextView) {
        if (vttTextView == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) vttTextView.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(vttTextView);
        }
        vttTextView.setText("");
        this.busyTextViewList.remove(vttTextView);
        this.idelTextViewList.add(vttTextView);
    }
}
