package defpackage;

import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.q;
import com.facebook.react.views.scroll.ReactHorizontalScrollView;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.scroll.ScrollEventType;
import com.newleaf.app.android.victor.view.AutoPollRecyclerViewV2;
import com.newleaf.app.android.victor.view.BannerRecyclerView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t50 implements Runnable {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public final Object d;

    public t50(AutoPollRecyclerViewV2 autoPollRecyclerViewV2, int i2) {
        this.a = 0;
        this.b = i2;
        this.d = new WeakReference(autoPollRecyclerViewV2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.d;
        switch (i2) {
            case 0:
                AutoPollRecyclerViewV2 autoPollRecyclerViewV2 = (AutoPollRecyclerViewV2) ((WeakReference) obj).get();
                if (autoPollRecyclerViewV2 != null && autoPollRecyclerViewV2.c && autoPollRecyclerViewV2.d) {
                    if (autoPollRecyclerViewV2.computeHorizontalScrollOffset() + autoPollRecyclerViewV2.computeHorizontalScrollExtent() >= autoPollRecyclerViewV2.computeHorizontalScrollRange()) {
                        this.c = true;
                    } else if (autoPollRecyclerViewV2.computeHorizontalScrollOffset() == 0) {
                        this.c = false;
                    }
                    boolean z = this.c;
                    int i3 = this.b;
                    if (z) {
                        i3 = -i3;
                    }
                    autoPollRecyclerViewV2.smoothScrollBy(i3, 0, new LinearInterpolator(), (int) autoPollRecyclerViewV2.getAnimInterval());
                    autoPollRecyclerViewV2.postDelayed(autoPollRecyclerViewV2.a, autoPollRecyclerViewV2.getAnimInterval());
                }
                break;
            case 1:
                BannerRecyclerView bannerRecyclerView = (BannerRecyclerView) obj;
                int iFindFirstCompletelyVisibleItemPosition = bannerRecyclerView.f2340h.findFirstCompletelyVisibleItemPosition();
                if (iFindFirstCompletelyVisibleItemPosition == this.b) {
                    int i4 = iFindFirstCompletelyVisibleItemPosition + 1;
                    q adapter = bannerRecyclerView.getAdapter();
                    int itemCount = adapter != null ? adapter.getItemCount() : 0;
                    if (iFindFirstCompletelyVisibleItemPosition != -1 && i4 < itemCount && !this.c && bannerRecyclerView.getScrollState() == 0) {
                        bannerRecyclerView.smoothScrollToPosition(i4);
                        break;
                    }
                }
                break;
            case 2:
                ReactHorizontalScrollView reactHorizontalScrollView = (ReactHorizontalScrollView) obj;
                if (!reactHorizontalScrollView.f944i) {
                    vk8.p(reactHorizontalScrollView);
                    int i5 = this.b + 1;
                    this.b = i5;
                    if (i5 < 3) {
                        if (reactHorizontalScrollView.m && !this.c) {
                            this.c = true;
                            reactHorizontalScrollView.j(0);
                        }
                        reactHorizontalScrollView.postOnAnimationDelayed(this, 20L);
                    } else {
                        reactHorizontalScrollView.n = null;
                        if (reactHorizontalScrollView.q) {
                            vk8.c(reactHorizontalScrollView, ScrollEventType.MOMENTUM_END, 0.0f, 0.0f);
                        }
                        vk8.i(reactHorizontalScrollView);
                    }
                } else {
                    reactHorizontalScrollView.f944i = false;
                    this.b = 0;
                    reactHorizontalScrollView.postOnAnimationDelayed(this, 20L);
                }
                break;
            default:
                ReactScrollView reactScrollView = (ReactScrollView) obj;
                if (!reactScrollView.f945h) {
                    vk8.p(reactScrollView);
                    int i6 = this.b + 1;
                    this.b = i6;
                    if (i6 < 3) {
                        if (reactScrollView.l && !this.c) {
                            this.c = true;
                            reactScrollView.i(0);
                        }
                        reactScrollView.postOnAnimationDelayed(this, 20L);
                    } else {
                        reactScrollView.m = null;
                        if (reactScrollView.p) {
                            vk8.c(reactScrollView, ScrollEventType.MOMENTUM_END, 0.0f, 0.0f);
                        }
                        vk8.i(reactScrollView);
                    }
                } else {
                    reactScrollView.f945h = false;
                    this.b = 0;
                    reactScrollView.postOnAnimationDelayed(this, 20L);
                }
                break;
        }
    }

    public /* synthetic */ t50(FrameLayout frameLayout, int i2) {
        this.a = i2;
        this.d = frameLayout;
        this.c = false;
        this.b = 0;
    }

    public t50(BannerRecyclerView bannerRecyclerView, int i2) {
        this.a = 1;
        this.d = bannerRecyclerView;
        this.b = i2;
    }
}
