package com.mbridge.msdk.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.widget.adchoice.LegacyAdChoiceView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MBAdChoice extends FrameLayout {
    private com.mbridge.msdk.widget.adchoice.a a;
    private com.mbridge.msdk.foundation.feedback.a b;

    public MBAdChoice(Context context) {
        super(context);
    }

    private boolean a() {
        return com.mbridge.msdk.config.manager.a.c().d() && com.mbridge.msdk.config.manager.a.c().a(42);
    }

    private com.mbridge.msdk.widget.adchoice.a b() {
        try {
            if (a()) {
                com.mbridge.msdk.nativex.view.a aVar = new com.mbridge.msdk.nativex.view.a();
                aVar.a(this);
                return aVar;
            }
        } catch (Throwable th) {
            q0.b("MBAdChoice", "resolveImpl component error: " + th.getMessage(), th);
        }
        LegacyAdChoiceView legacyAdChoiceView = new LegacyAdChoiceView(getContext());
        com.mbridge.msdk.foundation.feedback.a aVar2 = this.b;
        if (aVar2 != null) {
            legacyAdChoiceView.setFeedbackDialogEventListener(aVar2);
        }
        addView(legacyAdChoiceView, new FrameLayout.LayoutParams(-1, -1));
        return legacyAdChoiceView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.mbridge.msdk.widget.adchoice.a aVar = this.a;
        if (aVar instanceof com.mbridge.msdk.nativex.view.a) {
            ((com.mbridge.msdk.nativex.view.a) aVar).onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.mbridge.msdk.widget.adchoice.a aVar = this.a;
        if (aVar instanceof com.mbridge.msdk.nativex.view.a) {
            ((com.mbridge.msdk.nativex.view.a) aVar).onDetachedFromWindow();
        }
        this.b = null;
    }

    public void setCampaign(Campaign campaign) {
        if (this.a == null) {
            this.a = b();
        }
        this.a.setCampaign(campaign);
    }

    public void setFeedbackDialogEventListener(com.mbridge.msdk.foundation.feedback.a aVar) {
        this.b = aVar;
        com.mbridge.msdk.widget.adchoice.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.setFeedbackDialogEventListener(aVar);
        }
    }

    public void setLegacyCampaign(Campaign campaign) {
        if (this.a == null) {
            LegacyAdChoiceView legacyAdChoiceView = new LegacyAdChoiceView(getContext());
            com.mbridge.msdk.foundation.feedback.a aVar = this.b;
            if (aVar != null) {
                legacyAdChoiceView.setFeedbackDialogEventListener(aVar);
            }
            addView(legacyAdChoiceView, new FrameLayout.LayoutParams(-1, -1));
            this.a = legacyAdChoiceView;
        }
        this.a.setCampaign(campaign);
    }

    public MBAdChoice(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBAdChoice(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
