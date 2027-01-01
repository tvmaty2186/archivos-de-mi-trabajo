package com.cicada.player.utils.ass;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class AssSubtitleView extends RelativeLayout {
    private AssResolver mAssResolver;
    private List<AssTextView> mAssSubtitleView;
    private int videoHeight;
    private int videoWidth;

    public AssSubtitleView(Context context) {
        super(context);
        this.mAssSubtitleView = new ArrayList();
        this.videoWidth = 0;
        this.videoHeight = 0;
        init(context);
    }

    private void init(Context context) {
        this.mAssResolver = new AssResolver(context);
    }

    public void destroy() {
        AssResolver assResolver = this.mAssResolver;
        if (assResolver != null) {
            assResolver.destroy();
        }
    }

    public synchronized void dismiss(long j) {
        try {
            ArrayList arrayList = new ArrayList();
            for (AssTextView assTextView : this.mAssSubtitleView) {
                if (assTextView.getSubtitleId().longValue() == j) {
                    removeView(assTextView);
                    this.mAssResolver.dismiss(assTextView);
                    arrayList.add(assTextView);
                }
            }
            this.mAssSubtitleView.removeAll(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setAssHeader(String str) {
        this.mAssResolver.setAssHeaders(str);
    }

    public void setFontTypeFace(Map<String, Typeface> map) {
        this.mAssResolver.setFontTypeMap(map);
    }

    public synchronized void setVideoRenderSize(int i2, int i3) {
        try {
            if (this.videoWidth != i2 || this.videoHeight != i3) {
                this.videoWidth = i2;
                this.videoHeight = i3;
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = this.videoWidth;
                    layoutParams.height = this.videoHeight;
                    setLayoutParams(layoutParams);
                }
                this.mAssResolver.setVideoDisplaySize(this.videoWidth, this.videoHeight);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.mAssSubtitleView);
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    AssTextView assTextView = (AssTextView) obj;
                    long jLongValue = assTextView.getSubtitleId().longValue();
                    String content = assTextView.getContent();
                    dismiss(jLongValue);
                    show(jLongValue, content);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void show(long j, String str) {
        try {
            AssTextView assDialog = this.mAssResolver.setAssDialog(str);
            if (assDialog != null) {
                assDialog.setSubtitleId(Long.valueOf(j));
                addView(assDialog);
                this.mAssSubtitleView.add(assDialog);
            }
            invalidate();
        } catch (Throwable th) {
            throw th;
        }
    }

    public AssSubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAssSubtitleView = new ArrayList();
        this.videoWidth = 0;
        this.videoHeight = 0;
        init(context);
    }

    public AssSubtitleView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mAssSubtitleView = new ArrayList();
        this.videoWidth = 0;
        this.videoHeight = 0;
        init(context);
    }
}
