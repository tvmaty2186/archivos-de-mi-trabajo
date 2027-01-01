package defpackage;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager2.widget.ViewPager2;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.BookVolumeEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ef1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicCatalogDialog b;

    public /* synthetic */ ef1(ComicCatalogDialog comicCatalogDialog, int i2) {
        this.a = i2;
        this.b = comicCatalogDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LoadFailView loadFailView;
        LoadFailView loadFailView2;
        int i2;
        ImageView imageView;
        AppCompatTextView appCompatTextView;
        LinearLayout linearLayout;
        geb gebVar;
        ViewStub viewStub;
        LoadFailView loadFailView3;
        int i3 = this.a;
        ComicCatalogDialog comicCatalogDialog = this.b;
        switch (i3) {
            case 0:
                ((Throwable) obj).getClass();
                mj2 mj2Var = (mj2) comicCatalogDialog.c;
                if (mj2Var != null && (loadFailView = mj2Var.t) != null) {
                    loadFailView.j(true);
                }
                break;
            case 1:
                BookInfoEntity bookInfoEntity = (BookInfoEntity) obj;
                comicCatalogDialog.f795i = bookInfoEntity;
                comicCatalogDialog.l = bookInfoEntity != null ? bookInfoEntity.getCurrentPage() : 1;
                List<BookVolumeEntity> volumeList = bookInfoEntity != null ? bookInfoEntity.getVolumeList() : null;
                if (volumeList == null || volumeList.isEmpty()) {
                    mj2 mj2Var2 = (mj2) comicCatalogDialog.c;
                    if (mj2Var2 != null && (loadFailView2 = mj2Var2.t) != null) {
                        loadFailView2.h();
                    }
                } else {
                    mj2 mj2Var3 = (mj2) comicCatalogDialog.c;
                    if (mj2Var3 != null && (loadFailView3 = mj2Var3.t) != null) {
                        loadFailView3.f();
                    }
                    List<BookVolumeEntity> volumeList2 = bookInfoEntity.getVolumeList();
                    mj2 mj2Var4 = (mj2) comicCatalogDialog.c;
                    if (mj2Var4 != null) {
                        Group group = mj2Var4.q;
                        ViewPager2 viewPager2 = mj2Var4.B;
                        Integer num = comicCatalogDialog.f794h;
                        int value = CatalogOpenType.DETAIL.getValue();
                        if (num != null && num.intValue() == value) {
                            group.getClass();
                            group.setVisibility(8);
                        } else {
                            f6c.A(mj2Var4.r, bookInfoEntity.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, false, Integer.valueOf(goa.e(54.0f)), 6136);
                            TextView textView = mj2Var4.v;
                            String book_title = bookInfoEntity.getBook_title();
                            if (book_title == null) {
                                book_title = "";
                            }
                            textView.setText(book_title);
                            mj2Var4.w.setText(bookInfoEntity.getUpdateStatusDesc());
                            group.getClass();
                            group.setVisibility(0);
                        }
                        BookInfoEntity bookInfoEntity2 = comicCatalogDialog.f795i;
                        String vipOffDiscountText = bookInfoEntity2 != null ? bookInfoEntity2.getVipOffDiscountText() : null;
                        if (vipOffDiscountText == null || vipOffDiscountText.length() <= 0) {
                            View view = comicCatalogDialog.p;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                        } else {
                            mj2 mj2Var5 = (mj2) comicCatalogDialog.c;
                            View viewInflate = (mj2Var5 == null || (gebVar = mj2Var5.A) == null || (viewStub = (ViewStub) gebVar.a) == null) ? null : viewStub.inflate();
                            comicCatalogDialog.p = viewInflate;
                            if (viewInflate != null) {
                                ofb ofbVar = (ofb) z02.a(viewInflate);
                                if (ofbVar != null && (linearLayout = ofbVar.s) != null) {
                                    u8b.r(goa.e(4.0f), linearLayout);
                                }
                                if (ofbVar != null && (appCompatTextView = ofbVar.r) != null) {
                                    appCompatTextView.setText(vipOffDiscountText);
                                }
                                if (ofbVar != null && (imageView = ofbVar.q) != null) {
                                    BookInfoEntity bookInfoEntity3 = comicCatalogDialog.f795i;
                                    f6c.A(imageView, bookInfoEntity3 != null ? bookInfoEntity3.getIconPic() : null, Integer.valueOf(R.drawable.icon_bell), null, null, new Pair(Integer.valueOf(z69.a(24.0f)), Integer.valueOf(z69.a(24.0f))), false, null, 8120);
                                }
                            }
                        }
                        if (volumeList2 != null) {
                            try {
                                Iterator<BookVolumeEntity> it = volumeList2.iterator();
                                i2 = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        i2 = -1;
                                        break;
                                    }
                                    String volumeId = it.next().getVolumeId();
                                    dd0 dd0VarY = comicCatalogDialog.y();
                                    if (Intrinsics.b(volumeId, dd0VarY != null ? dd0VarY.D() : null)) {
                                        break;
                                    }
                                    i2++;
                                }
                            } catch (Exception e) {
                                yz0.n(e, "ComicCatalogDialog   getCurVolumeIndex error=", "ComicCatalogDialog");
                                i2 = 0;
                            }
                        } else {
                            i2 = 0;
                        }
                        List<BookVolumeEntity> list = volumeList2;
                        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            String volumeName = ((BookVolumeEntity) it2.next()).getVolumeName();
                            if (volumeName == null) {
                                volumeName = "";
                            }
                            arrayList.add(volumeName);
                        }
                        mj2Var4.u.f(i2, arrayList);
                        viewPager2.setAdapter(new gf1(comicCatalogDialog, comicCatalogDialog, volumeList2));
                        viewPager2.setOffscreenPageLimit(1);
                        viewPager2.d(i2, false);
                        int size = arrayList.size();
                        int currentItem = viewPager2.getCurrentItem();
                        StringBuilder sbM = jl5.m(i2, size, "ComicCatalogDialog  updateUicurIndex=", "  tabs size=", "  currentItem=");
                        sbM.append(currentItem);
                        rv.S("ComicCatalogDialog", sbM.toString());
                    }
                }
                break;
            default:
                ((v69) obj).getClass();
                comicCatalogDialog.m(true);
                break;
        }
        return Unit.a;
    }
}
