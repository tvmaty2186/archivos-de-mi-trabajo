package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Transition;
import com.google.android.material.navigation.NavigationView;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class l13 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public l13(View view, Map map) {
        this.a = 8;
        view.getClass();
        map.getClass();
        this.b = map;
        this.c = new WeakReference(view);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 6:
                ((jdb) obj).b();
                break;
            case 7:
            default:
                super.onAnimationCancel(animator);
                break;
            case 8:
                animator.getClass();
                Map map = (Map) obj;
                WeakReference weakReference = (WeakReference) this.c;
                View view = (View) weakReference.get();
                if (view != null) {
                    map.remove(view);
                    weakReference.clear();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        RecyclerView recyclerView;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                DrawerLayout drawerLayout = (DrawerLayout) obj2;
                drawerLayout.c((NavigationView) obj, false);
                drawerLayout.setScrimColor(-1728053248);
                break;
            case 1:
                ((t71) obj2).setCircularRevealOverlayDrawable(null);
                break;
            case 2:
            default:
                super.onAnimationEnd(animator);
                break;
            case 3:
                animator.getClass();
                ((ViewPropertyAnimator) obj2).setListener(null);
                MyListEditView myListEditView = (MyListEditView) obj;
                myListEditView.setVisibility(4);
                myListEditView.setTranslationY(0.0f);
                ibb ibbVar = myListEditView.s;
                if (ibbVar != null && (recyclerView = ibbVar.q) != null) {
                    recyclerView.scrollToPosition(0);
                }
                myListEditView.t();
                break;
            case 4:
                animator.getClass();
                ((ViewPropertyAnimator) obj2).setListener(null);
                ((View) obj).setAlpha(1.0f);
                break;
            case 5:
                ((uy) obj2).remove(animator);
                ((Transition) obj).n.remove(animator);
                break;
            case 6:
                ((jdb) obj2).c();
                break;
            case 7:
                xsb xsbVar = (xsb) obj2;
                xsbVar.a.d(1.0f);
                ssb.e((View) obj, xsbVar);
                break;
            case 8:
                animator.getClass();
                Map map = (Map) obj2;
                WeakReference weakReference = (WeakReference) obj;
                View view = (View) weakReference.get();
                if (view != null) {
                    map.remove(view);
                    weakReference.clear();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 1:
                ((t71) obj2).setCircularRevealOverlayDrawable((Drawable) obj);
                break;
            case 2:
                animator.getClass();
                View view = (View) ((WeakReference) obj2).get();
                if (view != null) {
                    view.setBackground((Drawable) obj);
                    break;
                }
                break;
            case 3:
            case 4:
            default:
                super.onAnimationStart(animator);
                break;
            case 5:
                ((Transition) obj).n.add(animator);
                break;
            case 6:
                ((jdb) obj2).a();
                break;
        }
    }

    public /* synthetic */ l13(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public l13(Transition transition, uy uyVar) {
        this.a = 5;
        this.c = transition;
        this.b = uyVar;
    }
}
