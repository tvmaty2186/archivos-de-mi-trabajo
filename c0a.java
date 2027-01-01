package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c0a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ nx7 b;

    public /* synthetic */ c0a(nx7 nx7Var, int i2) {
        this.a = i2;
        this.b = nx7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        nx7 nx7Var = this.b;
        switch (i2) {
            case 0:
                nx7Var.n();
                break;
            case 1:
                View view = nx7Var.j;
                ViewGroup viewGroup = nx7Var.e;
                if (viewGroup != null) {
                    viewGroup.setVisibility(nx7Var.u ? 0 : 4);
                }
                if (view != null) {
                    int dimensionPixelSize = ((StyledPlayerControlView) nx7Var.x).getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (nx7Var.u) {
                            dimensionPixelSize = 0;
                        }
                        marginLayoutParams.bottomMargin = dimensionPixelSize;
                        view.setLayoutParams(marginLayoutParams);
                    }
                    if (view instanceof DefaultTimeBar) {
                        DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                        Rect rect = defaultTimeBar.a;
                        ValueAnimator valueAnimator = defaultTimeBar.E;
                        if (nx7Var.u) {
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            defaultTimeBar.G = true;
                            defaultTimeBar.F = 0.0f;
                            defaultTimeBar.invalidate(rect);
                        } else {
                            int i3 = nx7Var.t;
                            if (i3 == 1) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                defaultTimeBar.G = false;
                                defaultTimeBar.F = 0.0f;
                                defaultTimeBar.invalidate(rect);
                            } else if (i3 != 3) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                defaultTimeBar.G = false;
                                defaultTimeBar.F = 1.0f;
                                defaultTimeBar.invalidate(rect);
                            }
                        }
                    }
                }
                ArrayList arrayList = nx7Var.s;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    View view2 = (View) obj;
                    view2.setVisibility((nx7Var.u && nx7.m(view2)) ? 4 : 0);
                }
                break;
            case 2:
                ValueAnimator valueAnimator2 = nx7Var.r;
                View view3 = nx7Var.k;
                StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) nx7Var.x;
                ViewGroup viewGroup2 = nx7Var.g;
                ViewGroup viewGroup3 = nx7Var.f;
                if (viewGroup3 != null && viewGroup2 != null) {
                    int width = (styledPlayerControlView.getWidth() - styledPlayerControlView.getPaddingLeft()) - styledPlayerControlView.getPaddingRight();
                    while (viewGroup2.getChildCount() > 1) {
                        int childCount = viewGroup2.getChildCount() - 2;
                        View childAt = viewGroup2.getChildAt(childCount);
                        viewGroup2.removeViewAt(childCount);
                        viewGroup3.addView(childAt, 0);
                    }
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    int iD = nx7.d(nx7Var.f3765i);
                    int childCount2 = viewGroup3.getChildCount() - 1;
                    for (int i5 = 0; i5 < childCount2; i5++) {
                        iD += nx7.d(viewGroup3.getChildAt(i5));
                    }
                    if (iD > width) {
                        if (view3 != null) {
                            view3.setVisibility(0);
                            iD += nx7.d(view3);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (int i6 = 0; i6 < childCount2; i6++) {
                            View childAt2 = viewGroup3.getChildAt(i6);
                            iD -= nx7.d(childAt2);
                            arrayList2.add(childAt2);
                            if (iD <= width) {
                                break;
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            viewGroup3.removeViews(0, arrayList2.size());
                            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                                viewGroup2.addView((View) arrayList2.get(i7), viewGroup2.getChildCount() - 1);
                            }
                        }
                        break;
                    } else {
                        ViewGroup viewGroup4 = nx7Var.f3764h;
                        if (viewGroup4 != null && viewGroup4.getVisibility() == 0 && !valueAnimator2.isStarted()) {
                            nx7Var.q.cancel();
                            valueAnimator2.start();
                            break;
                        }
                    }
                }
                break;
            case 3:
                nx7Var.n.start();
                break;
            case 4:
                nx7Var.m.start();
                break;
            case 5:
                nx7Var.l.start();
                nx7Var.g((c0a) nx7Var.A, 2000L);
                break;
            default:
                nx7Var.k(2);
                break;
        }
    }
}
