package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.AutoPollRecyclerViewV2;
import com.newleaf.app.android.victor.view.VerticalRollingView;
import com.newleaf.app.android.victor.view.VerticalScrollSearchView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fdb implements a6b {
    public final View a;
    public final ImageView b;
    public final ImageView c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final ViewGroup g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f2762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f2763i;
    public final View j;
    public final View k;

    public fdb(VerticalScrollSearchView verticalScrollSearchView, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, VerticalRollingView verticalRollingView, TextView textView, TextView textView2, View view) {
        this.a = verticalScrollSearchView;
        this.g = frameLayout;
        this.b = imageView;
        this.c = imageView2;
        this.f2762h = imageView3;
        this.f2763i = imageView4;
        this.d = linearLayout;
        this.j = verticalRollingView;
        this.e = textView;
        this.f = textView2;
        this.k = view;
    }

    public static fdb a(LayoutInflater layoutInflater, VerticalScrollSearchView verticalScrollSearchView) {
        if (verticalScrollSearchView == null) {
            j2b.o("parent");
            return null;
        }
        layoutInflater.inflate(R.layout.view_vertical_scoller_search_layout, verticalScrollSearchView);
        int i2 = R.id.fl_search_box;
        FrameLayout frameLayout = (FrameLayout) qhc.z(R.id.fl_search_box, verticalScrollSearchView);
        if (frameLayout != null) {
            i2 = R.id.iv_filter;
            ImageView imageView = (ImageView) qhc.z(R.id.iv_filter, verticalScrollSearchView);
            if (imageView != null) {
                i2 = R.id.iv_logo;
                ImageView imageView2 = (ImageView) qhc.z(R.id.iv_logo, verticalScrollSearchView);
                if (imageView2 != null) {
                    i2 = R.id.iv_search;
                    ImageView imageView3 = (ImageView) qhc.z(R.id.iv_search, verticalScrollSearchView);
                    if (imageView3 != null) {
                        i2 = R.id.iv_vip_entry;
                        ImageView imageView4 = (ImageView) qhc.z(R.id.iv_vip_entry, verticalScrollSearchView);
                        if (imageView4 != null) {
                            i2 = R.id.ll_search;
                            LinearLayout linearLayout = (LinearLayout) qhc.z(R.id.ll_search, verticalScrollSearchView);
                            if (linearLayout != null) {
                                i2 = R.id.tv_banner;
                                VerticalRollingView verticalRollingView = (VerticalRollingView) qhc.z(R.id.tv_banner, verticalScrollSearchView);
                                if (verticalRollingView != null) {
                                    i2 = R.id.tv_hint;
                                    TextView textView = (TextView) qhc.z(R.id.tv_hint, verticalScrollSearchView);
                                    if (textView != null) {
                                        i2 = R.id.tv_vip_discount;
                                        TextView textView2 = (TextView) qhc.z(R.id.tv_vip_discount, verticalScrollSearchView);
                                        if (textView2 != null) {
                                            i2 = R.id.v_line;
                                            View viewZ = qhc.z(R.id.v_line, verticalScrollSearchView);
                                            if (viewZ != null) {
                                                return new fdb(verticalScrollSearchView, frameLayout, imageView, imageView2, imageView3, imageView4, linearLayout, verticalRollingView, textView, textView2, viewZ);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        j2b.o("Missing required view with ID: ".concat(verticalScrollSearchView.getResources().getResourceName(i2)));
        return null;
    }

    public fdb(ConstraintLayout constraintLayout, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, AutoPollRecyclerViewV2 autoPollRecyclerViewV2, TextView textView, TextView textView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, LinearLayout linearLayout2, LinearLayout linearLayout3, View view) {
        this.d = linearLayout;
        this.b = imageView;
        this.c = imageView2;
        this.f2763i = autoPollRecyclerViewV2;
        this.e = textView;
        this.f = textView2;
        this.j = appCompatTextView;
        this.k = appCompatTextView2;
        this.g = linearLayout2;
        this.f2762h = linearLayout3;
        this.a = view;
    }
}
