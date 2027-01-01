package defpackage;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;
import io.bidmachine.media3.ui.PlayerControlView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class vw7 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vw7(int i2, Function0 function0) {
        this.a = 2;
        this.b = i2;
        this.c = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        int i3 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                ww7 ww7Var = (ww7) obj;
                PlayerControlView playerControlView = (PlayerControlView) ww7Var.m;
                if (i3 != ww7Var.l) {
                    playerControlView.setPlaybackSpeed(ww7Var.k[i3]);
                }
                playerControlView.k.dismiss();
                break;
            case 1:
                ww7 ww7Var2 = (ww7) obj;
                StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) ww7Var2.m;
                if (i3 != ww7Var2.l) {
                    styledPlayerControlView.setPlaybackSpeed(ww7Var2.k[i3]);
                }
                styledPlayerControlView.k.dismiss();
                break;
            case 2:
                Function0 function0 = (Function0) obj;
                if (!ji1.u(i3)) {
                    function0.invoke();
                }
                break;
            case 3:
                XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) obj;
                if (xSlidingTabLayout2.d.indexOfChild(view) != -1 && xSlidingTabLayout2.b0) {
                    ViewPager2 viewPager2 = xSlidingTabLayout2.b;
                    if (viewPager2 == null) {
                        af7 af7Var = xSlidingTabLayout2.k0;
                        if (af7Var != null) {
                            af7Var.q(i3);
                        }
                    } else {
                        int currentItem = viewPager2.getCurrentItem();
                        af7 af7Var2 = xSlidingTabLayout2.k0;
                        if (currentItem != i3) {
                            if (af7Var2 != null) {
                                af7Var2.q(i3);
                            }
                            boolean z = xSlidingTabLayout2.W;
                            ViewPager2 viewPager3 = xSlidingTabLayout2.b;
                            if (!z) {
                                viewPager3.getClass();
                                viewPager3.setCurrentItem(i3);
                            } else {
                                viewPager3.getClass();
                                viewPager3.d(i3, false);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                XSlidingTabLayout3 xSlidingTabLayout3 = (XSlidingTabLayout3) obj;
                if (xSlidingTabLayout3.d.indexOfChild(view) != -1 && xSlidingTabLayout3.V) {
                    ViewPager2 viewPager4 = xSlidingTabLayout3.b;
                    if (viewPager4 == null) {
                        af7 af7Var3 = xSlidingTabLayout3.W;
                        if (af7Var3 != null) {
                            af7Var3.q(i3);
                        }
                    } else {
                        int currentItem2 = viewPager4.getCurrentItem();
                        af7 af7Var4 = xSlidingTabLayout3.W;
                        if (currentItem2 != i3) {
                            if (af7Var4 != null) {
                                af7Var4.q(i3);
                            }
                            boolean z2 = xSlidingTabLayout3.T;
                            ViewPager2 viewPager5 = xSlidingTabLayout3.b;
                            if (!z2) {
                                if (viewPager5 != null) {
                                    viewPager5.setCurrentItem(i3);
                                }
                            } else if (viewPager5 != null) {
                                viewPager5.d(i3, false);
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vw7(Object obj, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
    }
}
