package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.search.g;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ys6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ys6(g gVar, float f, float f2, Rect rect) {
        this.d = gVar;
        this.b = f;
        this.c = f2;
        this.e = rect;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        Object obj = this.e;
        float f = this.c;
        float f2 = this.b;
        Object obj2 = this.d;
        switch (i2) {
            case 0:
                int i3 = MyListBooksEditView.C;
                float fFloatValue = 1.0f - ((Float) ij6.g(valueAnimator)).floatValue();
                ((MyListBooksEditView) obj2).setTranslationY(f2 * fFloatValue);
                ((RecyclerView) obj).setAlpha(f * fFloatValue);
                break;
            default:
                Rect rect = (Rect) obj;
                float fA = ho.a(f2, f, valueAnimator.getAnimatedFraction());
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = ((g) obj2).c;
                clippableRoundedCornerLayout.getClass();
                clippableRoundedCornerLayout.a(rect.left, rect.top, rect.right, rect.bottom, fA);
                break;
        }
    }

    public /* synthetic */ ys6(MyListBooksEditView myListBooksEditView, float f, RecyclerView recyclerView, float f2) {
        this.d = myListBooksEditView;
        this.b = f;
        this.e = recyclerView;
        this.c = f2;
    }
}
