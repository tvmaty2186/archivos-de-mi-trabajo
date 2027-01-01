package com.bytedance.sdk.component.adexpress.dynamic.animation.ycx;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jc extends dj {
    private ycx dj;
    private float lt;
    private float lud;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx {
        private View zb;

        public ycx(View view) {
            this.zb = view;
        }

        public void ycx(int i2) {
            if (!"top".equals(jc.this.zb.ycx())) {
                ViewGroup.LayoutParams layoutParams = this.zb.getLayoutParams();
                layoutParams.height = i2;
                this.zb.setLayoutParams(layoutParams);
                this.zb.requestLayout();
                return;
            }
            if (jc.this.sya instanceof ViewGroup) {
                for (int i3 = 0; i3 < ((ViewGroup) jc.this.sya).getChildCount(); i3++) {
                    ((ViewGroup) jc.this.sya).getChildAt(i3).setTranslationY(i2 - jc.this.lud);
                }
            }
            jc jcVar = jc.this;
            jcVar.sya.setTranslationY(jcVar.lud - i2);
        }
    }

    public jc(View view, com.bytedance.sdk.component.adexpress.dynamic.dj.ycx ycxVar) {
        super(view, ycxVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ycx.dj
    public List<ObjectAnimator> ycx() {
        int i2;
        String str;
        View view = this.sya;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lud)) {
            this.sya = (View) this.sya.getParent();
        }
        this.sya.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.sya, "alpha", 0.0f, 1.0f).setDuration((int) (this.zb.jc() * 1000.0d));
        this.dj = new ycx(this.sya);
        final int i3 = this.sya.getLayoutParams().height;
        this.lud = i3;
        this.lt = this.sya.getLayoutParams().width;
        if (TtmlNode.LEFT.equals(this.zb.ycx()) || TtmlNode.RIGHT.equals(this.zb.ycx())) {
            i2 = (int) this.lt;
            str = TJAdUnitConstants.String.WIDTH;
        } else {
            str = TJAdUnitConstants.String.HEIGHT;
            i2 = i3;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.dj, str, 0, i2).setDuration((int) (this.zb.jc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ycx(duration));
        arrayList.add(ycx(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.ycx.jc.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                jc.this.dj.ycx(i3);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return arrayList;
    }
}
