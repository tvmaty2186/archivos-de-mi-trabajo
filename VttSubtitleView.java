package com.cicada.player.utils.webVtt;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.cicada.player.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class VttSubtitleView extends RelativeLayout {
    private static final String TAG = "VttSubtitleView";
    private WebVttResolver mVttResolver;
    private List<VttTextView> mVttSubtitleView;
    private int videoHeight;
    private int videoWidth;

    public VttSubtitleView(Context context) {
        super(context);
        this.mVttSubtitleView = new ArrayList();
        this.videoWidth = 0;
        this.videoHeight = 0;
        init(context);
    }

    private void init(Context context) {
        this.mVttResolver = new WebVttResolver(context);
    }

    private void initWithResolver(WebVttResolver webVttResolver) {
        this.mVttResolver = webVttResolver;
    }

    public void clearAll() {
        Iterator<VttTextView> it = this.mVttSubtitleView.iterator();
        while (it.hasNext()) {
            this.mVttResolver.dismiss(it.next());
        }
        this.mVttSubtitleView.clear();
        removeAllViews();
    }

    public void destroy() {
        WebVttResolver webVttResolver = this.mVttResolver;
        if (webVttResolver != null) {
            webVttResolver.destroy();
        }
    }

    public synchronized void dismiss(long j) {
        try {
            ArrayList arrayList = new ArrayList();
            for (VttTextView vttTextView : this.mVttSubtitleView) {
                if (vttTextView.getSubtitleId().longValue() == j) {
                    String str = TAG;
                    Logger.d(str, "dismiss subtitle removeView begin: " + j);
                    removeView(vttTextView);
                    Logger.d(str, "dismiss subtitle removeView finished: " + j);
                    this.mVttResolver.dismiss(vttTextView);
                    arrayList.add(vttTextView);
                }
            }
            this.mVttSubtitleView.removeAll(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setFontTypeMap(Map<String, Typeface> map) {
        this.mVttResolver.setFontTypeMap(map);
    }

    public synchronized void setVideoRenderSize(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams;
        try {
            if (this.videoWidth != i2 || this.videoHeight != i3) {
                this.videoWidth = i2;
                this.videoHeight = i3;
                ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                if (layoutParams2 != null) {
                    if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                        layoutParams3.width = this.videoWidth;
                        layoutParams3.height = this.videoHeight;
                        layoutParams = layoutParams3;
                    } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams2;
                        layoutParams4.width = this.videoWidth;
                        layoutParams4.height = this.videoHeight;
                        layoutParams = layoutParams4;
                    } else {
                        layoutParams2.width = this.videoWidth;
                        layoutParams2.height = this.videoHeight;
                        layoutParams = layoutParams2;
                    }
                    setLayoutParams(layoutParams);
                }
                this.mVttResolver.setVideoDisplaySize(this.videoWidth, this.videoHeight);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.mVttSubtitleView);
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    VttTextView vttTextView = (VttTextView) obj;
                    Long subtitleId = vttTextView.getSubtitleId();
                    long jLongValue = subtitleId.longValue();
                    String content = vttTextView.getContent();
                    dismiss(jLongValue);
                    show(subtitleId, content);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setVttHeader(String str) {
        this.mVttResolver.setVttHeader(str);
    }

    public synchronized void show(Long l, String str) {
        try {
            VttTextView vttDialogue = this.mVttResolver.setVttDialogue(str);
            if (vttDialogue != null) {
                vttDialogue.setSubtitleId(l);
                String str2 = TAG;
                Logger.d(str2, "show subtitle addView begin: " + str + " id: " + l);
                addView(vttDialogue);
                Logger.d(str2, "show subtitle addView finished: " + str + " id: " + l);
                this.mVttSubtitleView.add(vttDialogue);
            }
            invalidate();
            Logger.d(TAG, "show subtitle invalidate: " + str + " id: " + l);
        } catch (Throwable th) {
            throw th;
        }
    }

    public VttSubtitleView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mVttSubtitleView = new ArrayList();
        this.videoWidth = 0;
        this.videoHeight = 0;
        init(context);
    }

    public VttSubtitleView(Context context, WebVttResolver webVttResolver) {
        super(context);
        this.mVttSubtitleView = new ArrayList();
        this.videoWidth = 0;
        this.videoHeight = 0;
        initWithResolver(webVttResolver);
    }

    public VttSubtitleView(Context context, WebVttResolver webVttResolver, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mVttSubtitleView = new ArrayList();
        this.videoWidth = 0;
        this.videoHeight = 0;
        initWithResolver(webVttResolver);
    }
}
