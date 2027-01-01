package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.read.adpter.NovelListAdapter$PayloadType;
import com.crazymaple.reelshort.novel.utils.NovelViewType;
import com.newleaf.app.android.victor.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class y97 extends yt5 {
    public final ds5 j;
    public final c k;
    public final boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y97(ds5 ds5Var, c cVar, boolean z) {
        super(new tf1(3));
        ds5Var.getClass();
        cVar.getClass();
        this.j = ds5Var;
        this.k = cVar;
        this.l = z;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemViewType(int i2) {
        return ((tf0) a(i2)).f().getCode();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2, List list) {
        sa7 sa7Var = (sa7) c0Var;
        sa7Var.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(sa7Var, i2, list);
            return;
        }
        tf0 tf0Var = (tf0) a(i2);
        for (Object obj : list) {
            if (obj instanceof NovelListAdapter$PayloadType) {
                int i3 = x97.$EnumSwitchMapping$0[((NovelListAdapter$PayloadType) obj).ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                l2c.g();
                                return;
                            } else if (tf0Var instanceof ka7) {
                                ra7 ra7Var = sa7Var instanceof ra7 ? (ra7) sa7Var : null;
                                if (ra7Var != null) {
                                    ra7Var.h((ka7) tf0Var, false);
                                }
                            }
                        } else if (tf0Var instanceof fa7) {
                            ga7 ga7Var = sa7Var instanceof ga7 ? (ga7) sa7Var : null;
                            if (ga7Var != null) {
                                wb5 wb5Var = ga7Var.c;
                                wb5Var.r.setTextColor(nba.b());
                                wb5Var.q.setTextColor(nba.b());
                            }
                        } else if (tf0Var instanceof ka7) {
                            ra7 ra7Var2 = sa7Var instanceof ra7 ? (ra7) sa7Var : null;
                            if (ra7Var2 != null) {
                                xb5 xb5Var = ra7Var2.d;
                                xb5Var.u.setTextColor(nba.b());
                                xb5Var.t.setTextColor(nba.b());
                            }
                        }
                    } else if (tf0Var instanceof ka7) {
                        ra7 ra7Var3 = sa7Var instanceof ra7 ? (ra7) sa7Var : null;
                        if (ra7Var3 != null) {
                            ra7Var3.e();
                        }
                    }
                } else if (tf0Var instanceof fa7) {
                    ga7 ga7Var2 = sa7Var instanceof ga7 ? (ga7) sa7Var : null;
                    if (ga7Var2 != null) {
                        ga7Var2.d((fa7) tf0Var);
                    }
                } else if (tf0Var instanceof ka7) {
                    ra7 ra7Var4 = sa7Var instanceof ra7 ? (ra7) sa7Var : null;
                    if (ra7Var4 != null) {
                        ra7Var4.g((ka7) tf0Var);
                    }
                }
            } else {
                super.onBindViewHolder(sa7Var, i2, list);
            }
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        if (i2 != NovelViewType.UNLOCK_PANEL.getCode()) {
            wb5 wb5Var = (wb5) z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_novel_pre_text, viewGroup, false);
            wb5Var.getClass();
            return new ga7(wb5Var);
        }
        xb5 xb5Var = (xb5) z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_novel_unlock_panel, viewGroup, false);
        xb5Var.getClass();
        return new ra7(this.j, xb5Var, this.k, this.l);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewAttachedToWindow(c0 c0Var) {
        sa7 sa7Var = (sa7) c0Var;
        sa7Var.getClass();
        super.onViewAttachedToWindow(sa7Var);
        sa7Var.b();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewDetachedFromWindow(c0 c0Var) {
        sa7 sa7Var = (sa7) c0Var;
        sa7Var.getClass();
        super.onViewDetachedFromWindow(sa7Var);
        sa7Var.c();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        sa7 sa7Var = (sa7) c0Var;
        sa7Var.getClass();
        tf0 tf0Var = (tf0) a(i2);
        tf0Var.getClass();
        sa7Var.a(tf0Var);
    }
}
