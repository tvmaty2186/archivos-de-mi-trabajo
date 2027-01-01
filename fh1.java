package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c0;
import com.bumptech.glide.a;
import com.newleaf.app.android.victor.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fh1 extends c0 {
    public static void b(ag1 ag1Var, View view) {
        float fH;
        ag1Var.getClass();
        view.getClass();
        if (ag1Var.f63i || ag1Var.f62h) {
            int i2 = z69.i();
            if (i2 < 1) {
                i2 = 1;
            }
            float f = i2;
            float fH2 = ag1Var.h() * f;
            float fE = goa.e(60.0f);
            fH = fH2 < fE ? fE / f : ag1Var.h();
        } else {
            fH = ag1Var.h();
        }
        if (Intrinsics.b(view.getTag(R.id.comic_key_tag_image_rate_value), Float.valueOf(fH))) {
            return;
        }
        if (fH > 0.0f) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                int i3 = z69.i();
                layoutParams = new ViewGroup.LayoutParams(i3, m96.c(i3 * fH));
            } else {
                int i4 = z69.i();
                layoutParams.width = i4;
                layoutParams.height = m96.c(i4 * fH);
            }
            view.setLayoutParams(layoutParams);
        }
        view.setTag(R.id.comic_key_tag_image_rate_value, Float.valueOf(fH));
    }

    public static void e(ImageView imageView) {
        imageView.getClass();
        try {
            ((wu8) a.d(imageView.getContext()).p(Integer.valueOf(R.drawable.bg_comic_pre)).i()).M(imageView);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public abstract void a(ed0 ed0Var);

    public abstract void c();

    public abstract void d();
}
