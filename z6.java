package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.b;
import androidx.appcompat.widget.d;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import java.util.ArrayList;
import razerdp.basepopup.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z6(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        b bVar;
        bi6 bi6Var;
        Activity activity;
        int i2 = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ActivityChooserView activityChooserView = (ActivityChooserView) obj;
                if (activityChooserView.b()) {
                    if (!activityChooserView.isShown()) {
                        activityChooserView.getListPopupWindow().dismiss();
                        break;
                    } else {
                        activityChooserView.getListPopupWindow().show();
                        y5 y5Var = activityChooserView.g;
                        if (y5Var != null && (bVar = y5Var.b) != null && (bi6Var = bVar.e) != null) {
                            bi6Var.I(bVar.c);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) obj;
                if (!appCompatSpinner.getInternalPopup().a()) {
                    appCompatSpinner.f.e(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 2:
                su suVar = (su) obj;
                AppCompatSpinner appCompatSpinner2 = suVar.G;
                if (appCompatSpinner2.isAttachedToWindow() && appCompatSpinner2.getGlobalVisibleRect(suVar.E)) {
                    suVar.p();
                    suVar.show();
                } else {
                    suVar.dismiss();
                }
                break;
            case 3:
                a aVar = (a) obj;
                aVar.a.f4031i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                aVar.a.f4031i.getWidth();
                aVar.a.f4031i.getHeight();
                if (!aVar.l) {
                    if (aVar.j == null) {
                        AnimationSet animationSetF = aVar.a.f();
                        aVar.j = animationSetF;
                        long duration = animationSetF.getDuration();
                        if (duration < 0) {
                            duration = 0;
                        }
                        aVar.r = duration;
                    }
                    if (aVar.j == null) {
                        aVar.a.getClass();
                    }
                }
                aVar.l = true;
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                aVar.i(messageObtain);
                Animation animation = aVar.j;
                if (animation != null) {
                    animation.cancel();
                    aVar.a.f4031i.startAnimation(aVar.j);
                }
                break;
            case 4:
                BookDetailDialog bookDetailDialog = (BookDetailDialog) obj;
                ((cj2) bookDetailDialog.o()).E.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ((cj2) bookDetailDialog.o()).A.postDelayed(new z4(bookDetailDialog, 25), 300L);
                break;
            case 5:
                v01 v01Var = (v01) obj;
                ArrayList arrayList = v01Var.f4329h;
                if (v01Var.a() && arrayList.size() > 0 && !((u01) arrayList.get(0)).a.y) {
                    View view = v01Var.o;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            ((u01) obj2).a.show();
                        }
                    } else {
                        v01Var.dismiss();
                    }
                    break;
                }
                break;
            case 6:
                XSlidingTabLayout2 xSlidingTabLayout2 = ((b04) obj).s;
                if (xSlidingTabLayout2.getWidth() == 0) {
                    xSlidingTabLayout2.getClass();
                    if (xSlidingTabLayout2.getVisibility() != 0) {
                        xSlidingTabLayout2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                } else {
                    xSlidingTabLayout2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                if (xSlidingTabLayout2.getWidth() <= z69.i() - goa.e(50.0f)) {
                    xSlidingTabLayout2.getClass();
                    goa.p(0, xSlidingTabLayout2);
                } else {
                    xSlidingTabLayout2.getClass();
                    goa.p(goa.e(50.0f), xSlidingTabLayout2);
                }
                break;
            case 7:
                ((ar4) obj).a();
                break;
            case 8:
                NavigationView navigationView = (NavigationView) obj;
                int[] iArr = navigationView.k;
                navigationView.getLocationOnScreen(iArr);
                boolean z2 = iArr[1] == 0;
                fy6 fy6Var = navigationView.f1045i;
                if (fy6Var.x != z2) {
                    fy6Var.x = z2;
                    int i4 = (fy6Var.b.getChildCount() <= 0 && fy6Var.x) ? fy6Var.z : 0;
                    NavigationMenuView navigationMenuView = fy6Var.a;
                    navigationMenuView.setPadding(0, i4, 0, navigationMenuView.getPaddingBottom());
                }
                navigationView.setDrawTopInsetForeground(z2 && navigationView.n);
                int i5 = iArr[0];
                navigationView.setDrawLeftInsetForeground(i5 == 0 || navigationView.getWidth() + i5 == 0);
                Context context = navigationView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    } else {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    Rect rectU = tv.u(activity);
                    navigationView.setDrawBottomInsetForeground((rectU.height() - navigationView.getHeight() == iArr[1]) && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) && navigationView.o);
                    if (rectU.width() != iArr[0] && rectU.width() - navigationView.getWidth() != iArr[0]) {
                        z = false;
                    }
                    navigationView.setDrawRightInsetForeground(z);
                }
                break;
            case 9:
                eu9 eu9Var = (eu9) obj;
                d dVar = eu9Var.f2718h;
                if (eu9Var.a() && !dVar.y) {
                    View view2 = eu9Var.m;
                    if (view2 != null && view2.isShown()) {
                        dVar.show();
                    } else {
                        eu9Var.dismiss();
                    }
                    break;
                }
                break;
            default:
                VipSubscribeVideoCardView vipSubscribeVideoCardView = (VipSubscribeVideoCardView) obj;
                vipSubscribeVideoCardView.getMBinding().x.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                vipSubscribeVideoCardView.J();
                break;
        }
    }
}
