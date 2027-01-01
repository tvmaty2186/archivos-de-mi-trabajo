package defpackage;

import com.crazymaple.reelshort.comic.view.ComicImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class bh1 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ eh1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh1(eh1 eh1Var, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_comic_pre_image);
        this.a = eh1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ag1 ag1Var) {
        holder.getClass();
        ag1Var.getClass();
        super.onBindViewHolder(holder, ag1Var);
        ComicImageView comicImageView = ((j75) holder.getDataBinding()).q;
        comicImageView.getClass();
        ConcurrentHashMap concurrentHashMap = sg1.a;
        pz pzVar = new pz();
        pzVar.a = comicImageView;
        pzVar.b = ag1Var;
        sg1.f(ag1Var, comicImageView, null, pzVar);
    }
}
