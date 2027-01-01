package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import java.io.FileInputStream;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qy8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ RewardGuideDialog c;

    public /* synthetic */ qy8(View view, RewardGuideDialog rewardGuideDialog, int i2) {
        this.a = i2;
        this.b = view;
        this.c = rewardGuideDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        RewardGuideDialog rewardGuideDialog = this.c;
        switch (i2) {
            case 0:
                boolean zY = xxa.a.Y();
                Rect rectK = rewardGuideDialog.K(rewardGuideDialog.k);
                Rect rectK2 = rewardGuideDialog.K(rewardGuideDialog.l);
                Rect rectK3 = rewardGuideDialog.K(rewardGuideDialog.m);
                ((im2) rewardGuideDialog.o()).s.setRewardTableIconLocation(rectK2);
                ((im2) rewardGuideDialog.o()).s.setRewardTableLocation(rectK);
                ((im2) rewardGuideDialog.o()).s.setShouldClearRewardTableArea(!zY);
                int width = ((im2) rewardGuideDialog.o()).d.getWidth();
                Integer numValueOf = Integer.valueOf(width);
                if (width <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : z69.i();
                Rect rectT = jr0.T(iIntValue, rectK);
                Rect rectT2 = jr0.T(iIntValue, rectK2);
                Rect rectT3 = jr0.T(iIntValue, rectK3);
                int measuredHeight = (rectT2.top - ((im2) rewardGuideDialog.o()).q.getMeasuredHeight()) - goa.e(8.0f);
                TextView textView = (TextView) ((im2) rewardGuideDialog.o()).d.findViewById(R.id.tv_reward_tab_highlight);
                int i3 = 1;
                if (textView != null) {
                    boolean z = zY && !rectT3.isEmpty() && rewardGuideDialog.n.length() > 0;
                    textView.setVisibility(8);
                    if (z) {
                        textView.setText(rewardGuideDialog.n);
                        textView.setTextColor(pq1.getColor(textView.getContext(), R.color.rs_texticon_default_secondary));
                        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                        if (layoutParams2 != null) {
                            layoutParams2.width = rectT3.width();
                            layoutParams2.height = rectT3.height();
                            layoutParams2.setMarginStart(rectT3.left);
                            layoutParams2.topMargin = rectT3.top;
                            textView.setLayoutParams(layoutParams2);
                        }
                    }
                }
                ViewGroup.LayoutParams layoutParams3 = ((im2) rewardGuideDialog.o()).x.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                int i4 = 2;
                if (marginLayoutParams != null) {
                    int i5 = rectT.left;
                    if (zY) {
                        marginLayoutParams.setMarginStart(i5 - (((im2) rewardGuideDialog.o()).x.getMeasuredWidth() / 2));
                        marginLayoutParams.topMargin = measuredHeight - ((im2) rewardGuideDialog.o()).x.getMeasuredHeight();
                    } else {
                        marginLayoutParams.setMarginStart(i5 - goa.e(128.0f));
                        marginLayoutParams.topMargin = rectT.top - goa.e(107.0f);
                    }
                    ((im2) rewardGuideDialog.o()).x.setLayoutParams(marginLayoutParams);
                }
                ViewGroup.LayoutParams layoutParams4 = ((im2) rewardGuideDialog.o()).q.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginStart((zY ? rectT2.centerX() : rectT.centerX()) - (((im2) rewardGuideDialog.o()).q.getMeasuredWidth() / 2));
                    if (!zY) {
                        measuredHeight = rectT.top - goa.e(26.0f);
                    }
                    marginLayoutParams2.topMargin = measuredHeight;
                    ((im2) rewardGuideDialog.o()).q.setLayoutParams(marginLayoutParams2);
                }
                ViewGroup.LayoutParams layoutParams5 = ((im2) rewardGuideDialog.o()).u.getLayoutParams();
                FrameLayout.LayoutParams layoutParams6 = layoutParams5 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    if (zY) {
                        float fWidth = rectT2.width() / 48.0f;
                        int iC = m96.c(80.0f * fWidth);
                        layoutParams6.setMarginStart(m96.c(rectT2.left - (16.0f * fWidth)));
                        layoutParams6.topMargin = m96.c(rectT2.top - (fWidth * 32.0f));
                        layoutParams6.width = iC;
                        layoutParams6.height = iC;
                    } else {
                        Matrix matrix = new Matrix();
                        RectF rectF = new RectF(rectT2);
                        matrix.setScale(1.35f, 1.35f, rectF.centerX(), rectF.centerY());
                        matrix.mapRect(rectF);
                        layoutParams6.setMarginStart((int) rectF.left);
                        layoutParams6.topMargin = (int) rectF.top;
                        layoutParams6.width = (int) rectF.width();
                        layoutParams6.height = (int) rectF.height();
                    }
                    ((im2) rewardGuideDialog.o()).u.setLayoutParams(layoutParams6);
                }
                if (r32.z().booleanValue()) {
                    FrameLayout frameLayout = ((im2) rewardGuideDialog.o()).x;
                    frameLayout.getClass();
                    gf7.a(frameLayout, new qy8(frameLayout, rewardGuideDialog, i3));
                } else {
                    try {
                        if (rewardGuideDialog.f1953i.length() == 0) {
                            FrameLayout frameLayout2 = ((im2) rewardGuideDialog.o()).x;
                            frameLayout2.getClass();
                            gf7.a(frameLayout2, new qy8(frameLayout2, rewardGuideDialog, i4));
                        } else {
                            ((im2) rewardGuideDialog.o()).t.j();
                            ((im2) rewardGuideDialog.o()).t.l(new FileInputStream(rewardGuideDialog.f1953i), rewardGuideDialog.f1953i);
                            ((im2) rewardGuideDialog.o()).t.c(new ry8(rewardGuideDialog, i3));
                            ((im2) rewardGuideDialog.o()).t.i();
                        }
                    } catch (Exception unused) {
                        Function0 function0 = rewardGuideDialog.p;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        rewardGuideDialog.dismissAllowingStateLoss();
                        return;
                    }
                }
                break;
            case 1:
                RewardGuideDialog.I(rewardGuideDialog);
                RewardGuideDialog.F(rewardGuideDialog);
                Function0 function1 = rewardGuideDialog.p;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
            default:
                RewardGuideDialog.I(rewardGuideDialog);
                RewardGuideDialog.F(rewardGuideDialog);
                Function0 function2 = rewardGuideDialog.p;
                if (function2 != null) {
                    function2.invoke();
                }
                break;
        }
    }
}
