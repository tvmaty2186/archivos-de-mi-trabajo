package defpackage;

import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.impl.f1;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class jqa implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jqa(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        we5 we5Var;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                UgcPlaylistEditFragment ugcPlaylistEditFragment = (UgcPlaylistEditFragment) obj2;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) obj;
                if (motionEvent.getActionMasked() != 0 || ugcPlaylistEditFragment.w().s || (we5Var = ugcPlaylistEditFragment.j) == null) {
                    return false;
                }
                bqa bqaVar = we5Var.m;
                RecyclerView recyclerView = we5Var.q;
                int iF = bqaVar.f(recyclerView, holder);
                WeakHashMap weakHashMap = d7b.a;
                if ((te5.a(iF, recyclerView.getLayoutDirection()) & 16711680) == 0) {
                    Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
                    return false;
                }
                if (holder.itemView.getParent() != we5Var.q) {
                    Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
                    return false;
                }
                VelocityTracker velocityTracker = we5Var.s;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                we5Var.s = VelocityTracker.obtain();
                we5Var.f4486i = 0.0f;
                we5Var.f4485h = 0.0f;
                we5Var.m(holder, 2);
                return false;
            default:
                return ((f1) obj2).a((FrameLayout) obj, view, motionEvent);
        }
    }
}
