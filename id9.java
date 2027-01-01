package defpackage;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class id9 {
    public static final int[] a = {Color.rgb(151, 203, 255), Color.rgb(26, 96, 158), Color.rgb(5, 24, 43)};
    public static final int b = Color.rgb(26, 96, 158);

    public static final void a(FrameLayout frameLayout, float f) {
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new n09(f, 1));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014  */
    /* JADX WARN: Code duplicated, block: B:18:0x0028  */
    public static final List b(String str, String str2, String str3) {
        nd9 nd9Var;
        nd9 nd9Var2;
        nd9 nd9Var3 = null;
        if (str == null) {
            nd9Var = null;
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                nd9Var = new nd9(0, str);
            } else {
                nd9Var = null;
            }
        }
        if (str2 == null) {
            nd9Var2 = null;
        } else {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                nd9Var2 = new nd9(1, str2);
            } else {
                nd9Var2 = null;
            }
        }
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                nd9Var3 = new nd9(2, str3);
            }
        }
        ArrayList arrayListV = oz.v(new nd9[]{nd9Var, nd9Var2, nd9Var3});
        return arrayListV.size() < 2 ? EmptyList.INSTANCE : arrayListV;
    }

    public static final int c(float f, float f2) {
        int iC = m96.c(z69.b(f) * f2);
        if (iC < 1) {
            return 1;
        }
        return iC;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0093  */
    public static final List d(HallBookBean hallBookBean) {
        HallBookBean book_info;
        hallBookBean.getClass();
        List listL0 = CollectionsKt.l0(e(hallBookBean), 3);
        ArrayList arrayList = new ArrayList();
        Iterator it = listL0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            HallBookBean book_info2 = ((BookDetailSeriesItem) next).getBook_info();
            String book_pic = book_info2 != null ? book_info2.getBook_pic() : null;
            if (book_pic == null) {
                book_pic = "";
            }
            if (book_pic.length() > 0) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() == 2) {
            return arrayList;
        }
        HallBookSeries series = hallBookBean.getSeries();
        List list = series != null ? series.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        String book_id = hallBookBean.getBook_id();
        if (book_id.length() <= 0) {
            book_id = null;
        }
        if (book_id != null) {
            Iterator it2 = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i2 = -1;
                    break;
                }
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) it2.next();
                String book_id2 = bookDetailSeriesItem.getBook_id();
                if (book_id2 == null) {
                    book_info = bookDetailSeriesItem.getBook_info();
                    if (book_info != null) {
                        book_id2 = book_info.getBook_id();
                    } else {
                        book_id2 = null;
                    }
                } else {
                    if (book_id2.length() <= 0) {
                        book_id2 = null;
                    }
                    if (book_id2 == null) {
                        book_info = bookDetailSeriesItem.getBook_info();
                        if (book_info != null) {
                            book_id2 = book_info.getBook_id();
                        } else {
                            book_id2 = null;
                        }
                    }
                }
                if (Intrinsics.b(book_id2, book_id)) {
                    break;
                }
                i2++;
            }
            if (i2 > 0) {
                ArrayList arrayList2 = new ArrayList(list);
                arrayList2.add(0, (BookDetailSeriesItem) arrayList2.remove(i2));
                list = arrayList2;
            }
        }
        return CollectionsKt.l0(list, 1);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    public static final List e(HallBookBean hallBookBean) {
        int iMin;
        HallBookBean book_info;
        hallBookBean.getClass();
        HallBookSeries series = hallBookBean.getSeries();
        List<BookDetailSeriesItem> list = series != null ? series.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        String book_id = hallBookBean.getBook_id();
        if (book_id.length() <= 0) {
            book_id = null;
        }
        if (book_id == null) {
            return list;
        }
        Iterator<BookDetailSeriesItem> it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            BookDetailSeriesItem next = it.next();
            String book_id2 = next.getBook_id();
            if (book_id2 == null) {
                book_info = next.getBook_info();
                if (book_info != null) {
                    book_id2 = book_info.getBook_id();
                } else {
                    book_id2 = null;
                }
            } else {
                if (book_id2.length() <= 0) {
                    book_id2 = null;
                }
                if (book_id2 == null) {
                    book_info = next.getBook_info();
                    if (book_info != null) {
                        book_id2 = book_info.getBook_id();
                    } else {
                        book_id2 = null;
                    }
                }
            }
            if (Intrinsics.b(book_id2, book_id)) {
                break;
            }
            i2++;
        }
        if (i2 < 0 || i2 == (iMin = Math.min(2, list.size() - 1))) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(iMin, (BookDetailSeriesItem) arrayList.remove(i2));
        return arrayList;
    }

    public static final void f(int i2, View view) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (layoutParams.width == -1 && layoutParams.height == i2) {
            return;
        }
        layoutParams.width = -1;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }
}
