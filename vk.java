package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.widget.NestedScrollView;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.view.DrawableLeftTextView;
import com.tapjoy.TJSplitWebView;
import com.vungle.ads.internal.ui.view.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class vk implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vk(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i2;
        int i3 = this.a;
        int iIntValue = 0;
        Object obj = this.b;
        switch (i3) {
            case 0:
                Class cls = AndroidComposeView.o0;
                ((AndroidComposeView) obj).u();
                break;
            case 1:
                os osVar = (os) obj;
                osVar.l = SystemClock.uptimeMillis();
                if (!osVar.k && osVar.f3842h > 0) {
                    osVar.k = osVar.c.postDelayed(osVar.m, 250L);
                    break;
                }
                break;
            case 2:
                ((BookDetailDialog) obj).x();
                break;
            case 3:
                ((ForYouChannelFragment) obj).x();
                break;
            case 4:
                nq5 nq5Var = (nq5) obj;
                Display defaultDisplay = nq5Var.a.getWindowManager().getDefaultDisplay();
                Point point = nq5Var.e;
                defaultDisplay.getRealSize(point);
                FrameLayout frameLayout = nq5Var.c;
                Rect rect = nq5Var.d;
                frameLayout.getWindowVisibleDisplayFrame(rect);
                int i4 = point.y;
                int i5 = i4 - rect.bottom;
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = (int) (i4 * 0.15f);
                Integer numValueOf = Integer.valueOf(i5);
                if (i5 <= i6) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                if (nq5Var.f != iIntValue) {
                    nq5Var.f = iIntValue;
                    nq5Var.b.invoke(Integer.valueOf(iIntValue));
                }
                break;
            case 5:
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) obj;
                if (!lotteryFloatingView.M && !lotteryFloatingView.O && lotteryFloatingView.getVisibility() == 0) {
                    lotteryFloatingView.m();
                    break;
                }
                break;
            case 6:
                ReportActivity reportActivity = (ReportActivity) obj;
                Rect rect2 = reportActivity.F;
                int[] iArr = reportActivity.E;
                if (!reportActivity.isFinishing() && !reportActivity.isDestroyed()) {
                    ((v9) reportActivity.C()).d.getWindowVisibleDisplayFrame(rect2);
                    ((v9) reportActivity.C()).d.getRootView().getLocationOnScreen(iArr);
                    int height = (((v9) reportActivity.C()).d.getRootView().getHeight() + iArr[1]) - rect2.bottom;
                    if (height < 0) {
                        height = 0;
                    }
                    boolean z = ((float) height) > ((float) ((v9) reportActivity.C()).d.getRootView().getHeight()) * 0.15f;
                    ((v9) reportActivity.C()).t.getLocationOnScreen(iArr);
                    int height2 = ((v9) reportActivity.C()).t.getHeight() + iArr[1];
                    if (z && (i2 = height2 - rect2.bottom) >= 0) {
                        iIntValue = i2;
                    }
                    int i7 = reportActivity.G + iIntValue;
                    if (((v9) reportActivity.C()).t.getPaddingBottom() != i7) {
                        NestedScrollView nestedScrollView = ((v9) reportActivity.C()).t;
                        nestedScrollView.getClass();
                        nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), nestedScrollView.getPaddingTop(), nestedScrollView.getPaddingRight(), i7);
                    }
                    if (z || (((v9) reportActivity.C()).d.findFocus() instanceof EditText)) {
                        reportActivity.N();
                    }
                    break;
                }
                break;
            case 7:
                ((SameCastDialog) obj).x();
                break;
            case 8:
                ((SameTagDialog) obj).x();
                break;
            case 9:
                ao1 ao1Var = (ao1) obj;
                Rect rect3 = new Rect();
                ((View) ao1Var.c).getWindowVisibleDisplayFrame(rect3);
                int iHeight = rect3.height();
                int iWidth = rect3.width();
                int i8 = ao1Var.b;
                if (i8 != 0 && iWidth != i8) {
                    ao1Var.b = iWidth;
                    ao1Var.a = iHeight;
                    break;
                } else {
                    ao1Var.b = iWidth;
                    int i9 = ao1Var.a;
                    if (i9 == 0) {
                        ao1Var.a = iHeight;
                        break;
                    } else if (i9 != iHeight) {
                        if (i9 - iHeight > 200) {
                            fo4 fo4Var = (fo4) ao1Var.d;
                            if (fo4Var != null) {
                                UgcPlaylistEditFragment ugcPlaylistEditFragment = (UgcPlaylistEditFragment) fo4Var.a;
                                if (ugcPlaylistEditFragment.isAdded() && ugcPlaylistEditFragment.q()) {
                                    ugcPlaylistEditFragment.l = true;
                                    Rect rect4 = new Rect();
                                    ((k24) ugcPlaylistEditFragment.k()).d.getWindowVisibleDisplayFrame(rect4);
                                    ugcPlaylistEditFragment.m = rect4.bottom;
                                    ((k24) ugcPlaylistEditFragment.k()).y.post(new gqa(ugcPlaylistEditFragment, 2));
                                    TextView textView = ((k24) ugcPlaylistEditFragment.k()).r;
                                    textView.getClass();
                                    textView.setVisibility(0);
                                    TextView textView2 = ((k24) ugcPlaylistEditFragment.k()).q;
                                    textView2.getClass();
                                    textView2.setVisibility(8);
                                    DrawableLeftTextView drawableLeftTextView = ((k24) ugcPlaylistEditFragment.k()).C;
                                    drawableLeftTextView.getClass();
                                    drawableLeftTextView.setVisibility(8);
                                    LinearLayout linearLayout = ((k24) ugcPlaylistEditFragment.k()).w;
                                    linearLayout.getClass();
                                    linearLayout.setVisibility(8);
                                    int[] iArr2 = new int[2];
                                    ((k24) ugcPlaylistEditFragment.k()).d.getLocationInWindow(iArr2);
                                    int height3 = ((k24) ugcPlaylistEditFragment.k()).d.getHeight() + iArr2[1];
                                    FrameLayout frameLayout2 = ((k24) ugcPlaylistEditFragment.k()).s;
                                    int i10 = ugcPlaylistEditFragment.m - height3;
                                    if (i10 > 0) {
                                        i10 = 0;
                                    }
                                    frameLayout2.setTranslationY(i10);
                                    FrameLayout frameLayout3 = ((k24) ugcPlaylistEditFragment.k()).s;
                                    frameLayout3.getClass();
                                    frameLayout3.setVisibility(0);
                                }
                            }
                            ao1Var.a = iHeight;
                        } else if (iHeight - i9 > 200) {
                            fo4 fo4Var2 = (fo4) ao1Var.d;
                            if (fo4Var2 != null) {
                                UgcPlaylistEditFragment ugcPlaylistEditFragment2 = (UgcPlaylistEditFragment) fo4Var2.a;
                                if (ugcPlaylistEditFragment2.isAdded() && ugcPlaylistEditFragment2.q()) {
                                    ugcPlaylistEditFragment2.F();
                                }
                            }
                            ao1Var.a = iHeight;
                        }
                        break;
                    }
                }
                break;
            case 10:
                ((TJSplitWebView) obj).a();
                break;
            default:
                d.a((d) obj);
                break;
        }
    }
}
