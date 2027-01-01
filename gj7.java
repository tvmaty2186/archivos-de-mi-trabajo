package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import androidx.recyclerview.widget.v;
import androidx.recyclerview.widget.z;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gj7 extends l {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj7(Context context, ForYouNewFragment forYouNewFragment) {
        super(context);
        this.a = 3;
        this.b = forYouNewFragment;
    }

    private final void a(View view, wp8 wp8Var, z zVar) {
        hj7 hj7Var = (hj7) this.b;
        int[] iArrCalculateDistanceToFinalSnap = hj7Var.calculateDistanceToFinalSnap(hj7Var.mRecyclerView.getLayoutManager(), view);
        int i2 = iArrCalculateDistanceToFinalSnap[0];
        int i3 = iArrCalculateDistanceToFinalSnap[1];
        int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
        if (iCalculateTimeForDeceleration > 0) {
            zVar.b(i2, i3, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
        }
    }

    private final void b(View view, wp8 wp8Var, z zVar) {
        uo9 uo9Var = (uo9) this.b;
        RecyclerView recyclerView = uo9Var.mRecyclerView;
        if (recyclerView == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = uo9Var.calculateDistanceToFinalSnap(recyclerView.getLayoutManager(), view);
        int i2 = iArrCalculateDistanceToFinalSnap[0];
        int i3 = iArrCalculateDistanceToFinalSnap[1];
        int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
        if (iCalculateTimeForDeceleration > 0) {
            zVar.b(i2, i3, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
        }
    }

    @Override // androidx.recyclerview.widget.l
    public int calculateDxToMakeVisible(View view, int i2) {
        switch (this.a) {
            case 2:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.b;
                if (carouselLayoutManager.f == null || !carouselLayoutManager.z()) {
                    return 0;
                }
                int position = carouselLayoutManager.getPosition(view);
                return (int) (carouselLayoutManager.a - carouselLayoutManager.w(position, carouselLayoutManager.v(position)));
            default:
                return super.calculateDxToMakeVisible(view, i2);
        }
    }

    @Override // androidx.recyclerview.widget.l
    public int calculateDyToMakeVisible(View view, int i2) {
        switch (this.a) {
            case 2:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.b;
                if (carouselLayoutManager.f == null || carouselLayoutManager.z()) {
                    return 0;
                }
                int position = carouselLayoutManager.getPosition(view);
                return (int) (carouselLayoutManager.a - carouselLayoutManager.w(position, carouselLayoutManager.v(position)));
            default:
                return super.calculateDyToMakeVisible(view, i2);
        }
    }

    @Override // androidx.recyclerview.widget.l
    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        int i2;
        float f;
        int i3;
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                i2 = displayMetrics.densityDpi;
                return 100.0f / i2;
            case 1:
                i2 = displayMetrics.densityDpi;
                return 100.0f / i2;
            case 2:
            case 3:
            default:
                return super.calculateSpeedPerPixel(displayMetrics);
            case 4:
                f = ((sb4) obj).g;
                i3 = displayMetrics.densityDpi;
                return f / i3;
            case 5:
                i2 = displayMetrics.densityDpi;
                return 100.0f / i2;
            case 6:
                f = ((r2b) obj).e;
                i3 = displayMetrics != null ? displayMetrics.densityDpi : 0;
                return f / i3;
        }
    }

    @Override // androidx.recyclerview.widget.l
    public int calculateTimeForScrolling(int i2) {
        switch (this.a) {
            case 0:
                return Math.min(100, super.calculateTimeForScrolling(i2));
            case 5:
                return Math.min(300, super.calculateTimeForScrolling(i2));
            default:
                return super.calculateTimeForScrolling(i2);
        }
    }

    @Override // androidx.recyclerview.widget.a0
    public PointF computeScrollVectorForPosition(int i2) {
        switch (this.a) {
            case 2:
                return ((CarouselLayoutManager) this.b).computeScrollVectorForPosition(i2);
            default:
                return super.computeScrollVectorForPosition(i2);
        }
    }

    @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.a0
    public void onStop() {
        switch (this.a) {
            case 3:
                super.onStop();
                ForYouNewFragment.v((ForYouNewFragment) this.b);
                break;
            default:
                super.onStop();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.a0
    public void onTargetFound(View view, wp8 wp8Var, z zVar) {
        RecyclerView recyclerView;
        v layoutManager;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a(view, wp8Var, zVar);
                break;
            case 1:
                b(view, wp8Var, zVar);
                break;
            case 2:
            case 3:
            default:
                super.onTargetFound(view, wp8Var, zVar);
                break;
            case 4:
                sb4 sb4Var = (sb4) obj;
                RecyclerView recyclerView2 = sb4Var.l;
                if (recyclerView2 != null && recyclerView2.getLayoutManager() != null) {
                    int[] iArrCalculateDistanceToFinalSnap = sb4Var.calculateDistanceToFinalSnap(sb4Var.l.getLayoutManager(), view);
                    int i3 = iArrCalculateDistanceToFinalSnap[0];
                    int i4 = iArrCalculateDistanceToFinalSnap[1];
                    int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i3), Math.abs(i4)));
                    if (iCalculateTimeForDeceleration > 0) {
                        zVar.b(i3, i4, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
                    }
                    break;
                }
                break;
            case 5:
                pw9 pw9Var = (pw9) obj;
                int[] iArrCalculateDistanceToFinalSnap2 = pw9Var.calculateDistanceToFinalSnap(pw9Var.d.getLayoutManager(), view);
                int i5 = iArrCalculateDistanceToFinalSnap2[0];
                int i6 = iArrCalculateDistanceToFinalSnap2[1];
                int iCalculateTimeForDeceleration2 = calculateTimeForDeceleration(Math.max(Math.abs(i5), Math.abs(i6)));
                if (iCalculateTimeForDeceleration2 > 0) {
                    zVar.b(i5, i6, this.mDecelerateInterpolator, iCalculateTimeForDeceleration2);
                }
                break;
            case 6:
                view.getClass();
                wp8Var.getClass();
                zVar.getClass();
                r2b r2bVar = (r2b) obj;
                RecyclerView recyclerView3 = r2bVar.j;
                if ((recyclerView3 != null ? recyclerView3.getLayoutManager() : null) != null && (recyclerView = r2bVar.j) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                    int[] iArrCalculateDistanceToFinalSnap3 = r2bVar.calculateDistanceToFinalSnap(layoutManager, view);
                    int i7 = iArrCalculateDistanceToFinalSnap3[0];
                    int i8 = iArrCalculateDistanceToFinalSnap3[1];
                    int iCalculateTimeForDeceleration3 = calculateTimeForDeceleration(Math.max(Math.abs(i7), Math.abs(i8)));
                    if (iCalculateTimeForDeceleration3 > 0) {
                        zVar.b(i7, i8, this.mDecelerateInterpolator, iCalculateTimeForDeceleration3);
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gj7(int i2, Context context, Object obj) {
        super(context);
        this.a = i2;
        this.b = obj;
    }
}
