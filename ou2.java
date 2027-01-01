package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ou2 {
    public static final Lazy a = a.b(new nt2(5));
    public static final Lazy b = a.b(new nt2(6));
    public static final Lazy c = a.b(new nt2(7));
    public static final Lazy d = a.b(new nt2(8));

    public static final void a(TextView textView) {
        if (textView == null || ((Boolean) a.getValue()).booleanValue()) {
            return;
        }
        Object tag = textView.getTag(R.id.key_tag_hall_shadow_applied);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.b(tag, bool)) {
            return;
        }
        textView.setShadowLayer(1.0f, 0.0f, 1.0f, ((Number) b.getValue()).intValue());
        textView.setTag(R.id.key_tag_hall_shadow_applied, bool);
    }

    public static final void b(BookMarkView bookMarkView, BookMarkInfo bookMarkInfo) {
        if (bookMarkView != null) {
            bookMarkView.h(bookMarkInfo);
        }
    }

    public static final void c(ImageView imageView, int i2) {
        int i3;
        ea1 ea1Var;
        if (imageView != null) {
            if (i2 == 1) {
                i3 = R.drawable.icon_hall_rank_one;
            } else if (i2 != 2) {
                i3 = i2 != 3 ? R.drawable.icon_hall_rank_none : R.drawable.icon_hall_rank_three;
            } else {
                i3 = R.drawable.icon_hall_rank_two;
            }
            int i4 = i3;
            int i5 = (i4 * 31) + (ji1.x() ? 1 : 0);
            if (Intrinsics.b(imageView.getTag(R.id.key_tag_hall_rank_image_res), Integer.valueOf(i5))) {
                return;
            }
            if (((Boolean) a.getValue()).booleanValue()) {
                imageView.setImageResource(i4);
            } else {
                float dimension = imageView.getContext().getResources().getDimension(R.dimen.v_book_poster_image_radius);
                if (ji1.x()) {
                    Context context = imageView.getContext();
                    context.getClass();
                    ea1Var = new ea1(context, i4, 0.0f, 0.0f, dimension, 0.0f);
                } else {
                    Context context2 = imageView.getContext();
                    context2.getClass();
                    ea1Var = new ea1(context2, i4, 0.0f, 0.0f, 0.0f, dimension);
                }
                imageView.setImageDrawable(ea1Var);
            }
            imageView.setTag(R.id.key_tag_hall_rank_image_res, Integer.valueOf(i5));
        }
    }

    public static final void d(TextView textView, LibraryBookBean libraryBookBean) {
        if (textView == null || libraryBookBean == null) {
            return;
        }
        int i2 = 0;
        if (libraryBookBean.getDisplay_type() == 2) {
            w34.k(textView, new mu2(Math.max((int) Math.ceil(((double) libraryBookBean.getRead_sec()) / 60.0d), 1), Math.max((int) Math.ceil(((double) libraryBookBean.getDuration()) / 60.0d), 1), i2));
        } else {
            w34.k(textView, new nu2(libraryBookBean, i2));
        }
    }

    public static final void e(TextView textView, int i2) {
        if (textView != null) {
            textView.setTextSize(i2 > 3 ? 43.0f : 60.0f);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    int iA = ji1.x() ? -z69.a(1.0f) : z69.a(5.0f);
                    int iA2 = ji1.x() ? -z69.a(7.0f) : z69.a(3.0f);
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    if (i2 <= 3) {
                        iA = iA2;
                    }
                    layoutParams2.setMarginStart(iA);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = -(i2 > 3 ? z69.a(5.0f) : z69.a(10.0f));
                    textView.setLayoutParams(layoutParams);
                } else {
                    int i3 = i2 > 3 ? 0 : -z69.a(2.0f);
                    if (ji1.x()) {
                        i3 = 0;
                    }
                    ji1.x();
                    jr0.E(textView, i3, 0, 0, -z69.a(i2 <= 3 ? 12.0f : 7.0f));
                }
            }
            textView.setTypeface(Typeface.SANS_SERIF, 3);
            textView.setText(ji1.x() ? dv9.h(" ", i2) : dv9.f(i2, " "));
            if (((Boolean) a.getValue()).booleanValue()) {
                return;
            }
            Lazy lazy = d;
            int[] iArr = (int[]) lazy.getValue();
            int i4 = i2 - 1;
            int i5 = (i4 < 0 || i4 >= iArr.length) ? ((int[]) lazy.getValue())[3] : iArr[i4];
            if (Intrinsics.b(textView.getTag(R.id.key_tag_hall_rank_shadow_color), Integer.valueOf(i5))) {
                return;
            }
            textView.setShadowLayer(3.0f, 3.0f, 3.0f, i5);
            textView.setTag(R.id.key_tag_hall_rank_shadow_color, Integer.valueOf(i5));
        }
    }

    public static final void f(HallWatchHistoryProgress hallWatchHistoryProgress, int i2) {
        if (hallWatchHistoryProgress != null) {
            float f = i2 / 100.0f;
            if (f < 0.03d) {
                f = 0.03f;
            }
            hallWatchHistoryProgress.setProgress(f);
        }
    }
}
