package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.comic.read.adapter.ComicListAdapter$PayloadType;
import com.crazymaple.reelshort.comic.utils.ComicViewType;
import com.crazymaple.reelshort.comic.view.ComicImageView;
import com.newleaf.app.android.victor.R;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class zf1 extends yt5 {
    public final ds5 j;
    public final c k;
    public final boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf1(ds5 ds5Var, c cVar, boolean z) {
        super(new tf1(0));
        ds5Var.getClass();
        cVar.getClass();
        this.j = ds5Var;
        this.k = cVar;
        this.l = z;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemViewType(int i2) {
        return ((ed0) a(i2)).f().getCode();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2, List list) {
        fh1 fh1Var = (fh1) c0Var;
        fh1Var.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(fh1Var, i2, list);
            return;
        }
        ed0 ed0Var = (ed0) a(i2);
        for (Object obj : list) {
            if (obj instanceof ComicListAdapter$PayloadType) {
                int i3 = yf1.$EnumSwitchMapping$0[((ComicListAdapter$PayloadType) obj).ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                l2c.g();
                                return;
                            } else if (ed0Var instanceof wg1) {
                                eh1 eh1Var = fh1Var instanceof eh1 ? (eh1) fh1Var : null;
                                if (eh1Var != null) {
                                    eh1Var.i((wg1) ed0Var, false);
                                }
                            }
                        } else if (ed0Var instanceof wg1) {
                            eh1 eh1Var2 = fh1Var instanceof eh1 ? (eh1) fh1Var : null;
                            if (eh1Var2 != null) {
                                eh1Var2.g();
                            }
                        }
                    } else if (ed0Var instanceof ag1) {
                        wf1 wf1Var = fh1Var instanceof wf1 ? (wf1) fh1Var : null;
                        if (wf1Var != null) {
                            wf1Var.f((ag1) ed0Var);
                        }
                    }
                } else if (ed0Var instanceof ag1) {
                    wf1 wf1Var2 = fh1Var instanceof wf1 ? (wf1) fh1Var : null;
                    if (wf1Var2 != null) {
                        ag1 ag1Var = (ag1) ed0Var;
                        ConcurrentHashMap concurrentHashMap = sg1.a;
                        ComicImageView comicImageView = wf1Var2.c.q;
                        comicImageView.getClass();
                        sg1.f(ag1Var, comicImageView, null, new j8c(wf1Var2, ag1Var, false));
                    }
                }
            } else {
                super.onBindViewHolder(fh1Var, i2, list);
            }
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        if (i2 == ComicViewType.UNLOCK_PANEL.getCode()) {
            k75 k75Var = (k75) z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_comic_unlock_panel, viewGroup, false);
            k75Var.getClass();
            return new eh1(this.j, k75Var, this.k, this.l);
        }
        j75 j75Var = (j75) z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_comic_pre_image, viewGroup, false);
        int i3 = z69.i();
        View view = j75Var.d;
        view.getClass();
        u8b.a(view, Integer.valueOf(i3), Integer.valueOf(i3));
        return new wf1(j75Var, this);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewAttachedToWindow(c0 c0Var) {
        fh1 fh1Var = (fh1) c0Var;
        fh1Var.getClass();
        super.onViewAttachedToWindow(fh1Var);
        fh1Var.c();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewDetachedFromWindow(c0 c0Var) {
        fh1 fh1Var = (fh1) c0Var;
        fh1Var.getClass();
        super.onViewDetachedFromWindow(fh1Var);
        fh1Var.d();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        fh1 fh1Var = (fh1) c0Var;
        fh1Var.getClass();
        ed0 ed0Var = (ed0) a(i2);
        ed0Var.getClass();
        fh1Var.a(ed0Var);
    }
}
