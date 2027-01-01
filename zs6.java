package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zs6 extends AnimatorListenerAdapter {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ float b;
    public final /* synthetic */ MyListBooksEditView c;

    public zs6(RecyclerView recyclerView, float f, MyListBooksEditView myListBooksEditView) {
        this.a = recyclerView;
        this.b = f;
        this.c = myListBooksEditView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        this.a.setAlpha(this.b);
        MyListBooksEditView myListBooksEditView = this.c;
        myListBooksEditView.setTranslationY(0.0f);
        myListBooksEditView.z = null;
    }
}
