package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import com.crazymaple.reelshort.common.bean.BookVolumeEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gf1 extends q2b {
    public final List r;
    public final /* synthetic */ ComicCatalogDialog s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf1(ComicCatalogDialog comicCatalogDialog, Fragment fragment, List list) {
        super(fragment);
        list.getClass();
        this.s = comicCatalogDialog;
        this.r = list;
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        String volumeId;
        BookVolumeEntity bookVolumeEntity = (BookVolumeEntity) CollectionsKt.R(i2, this.r);
        if (bookVolumeEntity == null || (volumeId = bookVolumeEntity.getVolumeId()) == null) {
            volumeId = "";
        }
        try {
            ComicCatalogFragment comicCatalogFragment = new ComicCatalogFragment();
            ComicCatalogDialog comicCatalogDialog = this.s;
            Bundle bundle = new Bundle();
            bundle.putString("book_id", comicCatalogDialog.j);
            bundle.putString("t_book_id", comicCatalogDialog.k);
            bundle.putString("volume_id", volumeId);
            Integer num = comicCatalogDialog.f794h;
            bundle.putInt("entry_type", num != null ? num.intValue() : CatalogOpenType.DETAIL.getValue());
            dd0 dd0VarY = comicCatalogDialog.y();
            bundle.putInt("first_page_index", volumeId.equals(dd0VarY != null ? dd0VarY.D() : null) ? comicCatalogDialog.l : 1);
            comicCatalogFragment.setArguments(bundle);
            return comicCatalogFragment;
        } catch (Exception e) {
            e.fillInStackTrace();
            return new Fragment();
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.r.size();
    }
}
