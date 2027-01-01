package defpackage;

import android.app.Activity;
import android.app.Fragment;
import com.bumptech.glide.a;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class nv8 extends Fragment {
    public final c8 a;
    public final ph6 b;
    public final HashSet c;
    public mv8 d;
    public nv8 e;
    public Fragment f;

    public nv8() {
        c8 c8Var = new c8();
        this.b = new ph6(this, 15);
        this.c = new HashSet();
        this.a = c8Var;
    }

    public final void a(Activity activity) {
        nv8 nv8Var = this.e;
        if (nv8Var != null) {
            nv8Var.c.remove(this);
            this.e = null;
        }
        pv8 pv8Var = a.b(activity).e;
        pv8Var.getClass();
        nv8 nv8VarG = pv8Var.g(activity.getFragmentManager(), null);
        this.e = nv8VarG;
        if (equals(nv8VarG)) {
            return;
        }
        this.e.c.add(this);
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.a.a();
        nv8 nv8Var = this.e;
        if (nv8Var != null) {
            nv8Var.c.remove(this);
            this.e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        nv8 nv8Var = this.e;
        if (nv8Var != null) {
            nv8Var.c.remove(this);
            this.e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.a.b();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.a.c();
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.f;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
