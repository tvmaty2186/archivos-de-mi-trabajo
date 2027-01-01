package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import io.bidmachine.media3.ui.PlayerControlView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m01 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m01(sd9 sd9Var, td9 td9Var) {
        this.a = 5;
        this.b = sd9Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int height;
        int height2;
        boolean z;
        int height3;
        int height4;
        int i10;
        Function1 function1;
        int i11 = this.a;
        int i12 = 2;
        int i13 = 1;
        Object obj = this.b;
        switch (i11) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                if (i2 != i6 || i3 != i7 || i4 != i8 || i5 != i9) {
                    view.post(new z4(carouselLayoutManager, 28));
                }
                break;
            case 1:
                EpisodeVoteChannelFragment episodeVoteChannelFragment = (EpisodeVoteChannelFragment) obj;
                ((oz3) episodeVoteChannelFragment.k()).C.post(new qo2(episodeVoteChannelFragment, 10));
                break;
            case 2:
                PlayerControlView playerControlView = (PlayerControlView) obj;
                int i14 = playerControlView.l;
                PopupWindow popupWindow = playerControlView.k;
                int i15 = i5 - i3;
                int i16 = i9 - i7;
                if ((i4 - i2 != i8 - i6 || i15 != i16) && popupWindow.isShowing()) {
                    playerControlView.q();
                    popupWindow.update(view, (playerControlView.getWidth() - popupWindow.getWidth()) - i14, (-popupWindow.getHeight()) - i14, -1, -1);
                }
                break;
            case 3:
                nx7 nx7Var = (nx7) obj;
                PlayerControlView playerControlView2 = (PlayerControlView) nx7Var.x;
                int width = (playerControlView2.getWidth() - playerControlView2.getPaddingLeft()) - playerControlView2.getPaddingRight();
                int height5 = (playerControlView2.getHeight() - playerControlView2.getPaddingBottom()) - playerControlView2.getPaddingTop();
                ViewGroup viewGroup = nx7Var.c;
                int iC = nx7.c(viewGroup) - (viewGroup != null ? viewGroup.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
                if (viewGroup == null) {
                    height = 0;
                } else {
                    height = viewGroup.getHeight();
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        height += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    }
                }
                int paddingBottom = height - (viewGroup != null ? viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() : 0);
                int iMax = Math.max(iC, nx7.c(nx7Var.k) + nx7.c(nx7Var.f3765i));
                ViewGroup viewGroup2 = nx7Var.d;
                if (viewGroup2 == null) {
                    height2 = 0;
                } else {
                    height2 = viewGroup2.getHeight();
                    ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        height2 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                    }
                }
                boolean z2 = width <= iMax || height5 <= (height2 * 2) + paddingBottom;
                if (nx7Var.u != z2) {
                    nx7Var.u = z2;
                    view.post(new jx7(nx7Var, i13));
                }
                z = i4 - i2 != i8 - i6;
                if (!nx7Var.u && z) {
                    view.post(new jx7(nx7Var, i12));
                    break;
                }
                break;
            case 4:
                kp5 kp5Var = (kp5) obj;
                int i17 = i4 - i2;
                if (i17 > 0 && i17 != i8 - i6) {
                    View view2 = kp5Var.E;
                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                    layoutParams3.width = i17;
                    layoutParams3.height = i17;
                    view2.setLayoutParams(layoutParams3);
                    break;
                }
                break;
            case 5:
                sd9 sd9Var = (sd9) obj;
                boolean z3 = sd9Var.f4123i;
                sd9Var.f4123i = false;
                td9.c(sd9Var, z3);
                break;
            case 6:
                StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) obj;
                int i18 = styledPlayerControlView.l;
                PopupWindow popupWindow2 = styledPlayerControlView.k;
                int i19 = i5 - i3;
                int i20 = i9 - i7;
                if ((i4 - i2 != i8 - i6 || i19 != i20) && popupWindow2.isShowing()) {
                    styledPlayerControlView.p();
                    popupWindow2.update(view, (styledPlayerControlView.getWidth() - popupWindow2.getWidth()) - i18, (-popupWindow2.getHeight()) - i18, -1, -1);
                }
                break;
            case 7:
                nx7 nx7Var2 = (nx7) obj;
                StyledPlayerControlView styledPlayerControlView2 = (StyledPlayerControlView) nx7Var2.x;
                int width2 = (styledPlayerControlView2.getWidth() - styledPlayerControlView2.getPaddingLeft()) - styledPlayerControlView2.getPaddingRight();
                int height6 = (styledPlayerControlView2.getHeight() - styledPlayerControlView2.getPaddingBottom()) - styledPlayerControlView2.getPaddingTop();
                ViewGroup viewGroup3 = nx7Var2.c;
                int iD = nx7.d(viewGroup3) - (viewGroup3 != null ? viewGroup3.getPaddingRight() + viewGroup3.getPaddingLeft() : 0);
                if (viewGroup3 == null) {
                    height3 = 0;
                } else {
                    height3 = viewGroup3.getHeight();
                    ViewGroup.LayoutParams layoutParams4 = viewGroup3.getLayoutParams();
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        height3 += marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                    }
                }
                int paddingBottom2 = height3 - (viewGroup3 != null ? viewGroup3.getPaddingBottom() + viewGroup3.getPaddingTop() : 0);
                int iMax2 = Math.max(iD, nx7.d(nx7Var2.k) + nx7.d(nx7Var2.f3765i));
                ViewGroup viewGroup4 = nx7Var2.d;
                if (viewGroup4 == null) {
                    height4 = 0;
                } else {
                    height4 = viewGroup4.getHeight();
                    ViewGroup.LayoutParams layoutParams5 = viewGroup4.getLayoutParams();
                    if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        height4 += marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin;
                    }
                }
                boolean z4 = width2 <= iMax2 || height6 <= (height4 * 2) + paddingBottom2;
                if (nx7Var2.u != z4) {
                    nx7Var2.u = z4;
                    view.post(new c0a(nx7Var2, 1));
                }
                z = i4 - i2 != i8 - i6;
                if (!nx7Var2.u && z) {
                    view.post(new c0a(nx7Var2, 2));
                    break;
                }
                break;
            case 8:
                UgcSelectedPanelView ugcSelectedPanelView = (UgcSelectedPanelView) obj;
                if (ugcSelectedPanelView.x && !ugcSelectedPanelView.y && (i10 = i5 - i3) != i9 - i7 && (function1 = ugcSelectedPanelView.onPanelHeightChanged) != null) {
                    function1.invoke(Integer.valueOf(i10));
                    break;
                }
                break;
            case 9:
                ((c5b) obj).c();
                break;
            default:
                ((k5b) obj).W();
                break;
        }
    }

    public /* synthetic */ m01(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
