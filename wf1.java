package defpackage;

import android.view.View;
import com.crazymaple.reelshort.comic.view.ComicImageView;
import com.newleaf.app.android.victor.R;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wf1 extends fh1 {
    public final j75 c;
    public final zf1 d;

    /* JADX WARN: Illegal instructions before constructor call */
    public wf1(j75 j75Var, zf1 zf1Var) {
        View view = j75Var.d;
        view.getClass();
        super(view);
        this.c = j75Var;
        this.d = zf1Var;
    }

    @Override // defpackage.fh1
    public final void a(ed0 ed0Var) {
        if (ed0Var instanceof ag1) {
            j75 j75Var = this.c;
            ag1 ag1Var = (ag1) ed0Var;
            j75Var.d.setTag(R.id.comic_key_tag_load_id, ag1Var.d);
            f(ag1Var);
            ConcurrentHashMap concurrentHashMap = sg1.a;
            ComicImageView comicImageView = j75Var.q;
            comicImageView.getClass();
            sg1.f(ag1Var, comicImageView, null, new j8c(this, ag1Var, false));
            goa.n(new c0(27, ed0Var, this), j75Var.d);
        }
    }

    public final void f(ag1 ag1Var) {
        j75 j75Var = this.c;
        j75Var.q.setShowLoading(ag1Var.f63i);
        j75Var.q.setFail(ag1Var.f62h);
        View view = j75Var.d;
        view.getClass();
        fh1.b(ag1Var, view);
    }

    @Override // defpackage.fh1
    public final void c() {
    }

    @Override // defpackage.fh1
    public final void d() {
    }
}
