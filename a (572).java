package com.crazymaple.reelshort.common.catalogmanager;

import android.util.LruCache;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.BookVolumeEntity;
import com.newleaf.app.android.victor.util.c;
import defpackage.d11;
import defpackage.ds5;
import defpackage.jl5;
import defpackage.le1;
import defpackage.rv;
import defpackage.sr5;
import defpackage.u44;
import defpackage.x3;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends x3 implements LifecycleEventObserver {
    public final String c;
    public final HashMap d;
    public final ArrayList e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str) {
        super(str);
        str.getClass();
        LruCache lruCache = d11.a;
        this.c = "CatalogManager";
        this.d = new HashMap();
        this.e = new ArrayList();
    }

    public static BookVolumeEntity B(BookInfoEntity bookInfoEntity, String str) {
        Object obj = null;
        if (str == null || str.length() == 0) {
            List<BookVolumeEntity> volumeList = bookInfoEntity.getVolumeList();
            if (volumeList != null) {
                return (BookVolumeEntity) CollectionsKt.R(0, volumeList);
            }
        } else {
            List<BookVolumeEntity> volumeList2 = bookInfoEntity.getVolumeList();
            if (volumeList2 != null) {
                for (Object obj2 : volumeList2) {
                    if (str.equals(((BookVolumeEntity) obj2).getVolumeId())) {
                        obj = obj2;
                        break;
                    }
                }
                return (BookVolumeEntity) obj;
            }
        }
        return null;
    }

    public final BookCatalog A(String str) {
        Object next;
        str.getClass();
        try {
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Map) ((Map.Entry) it.next()).getValue()).entrySet().iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((Iterable) ((Map.Entry) it2.next()).getValue()).iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                    } while (!str.equals(((BookCatalog) next).getChapterId()));
                    BookCatalog bookCatalog = (BookCatalog) next;
                    if (bookCatalog != null) {
                        return bookCatalog;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            yz0.n(e, "ComicCatalogManagerImpl  findChapterById error ", this.c);
            return null;
        }
    }

    public final void C(sr5 sr5Var, String str, String str2, String str3, Integer num, Integer num2, Function1 function1, Function2 function2) {
        Lazy lazy = c.a;
        c.c(sr5Var, "api/ms/comic/reading/chapter_list", new ComicCatalogManagerImpl$getCatalogByNet$1(function1, this, null), new ComicCatalogManagerImpl$getCatalogByNet$2(str, str2, str3, num, num2, this, function2, null));
    }

    public final void D(sr5 sr5Var, String str, String str2, Integer num, Integer num2, Function1 function1, u44 u44Var) {
        HashMap map;
        str.getClass();
        if (!str.equals((String) this.a)) {
            function1.invoke(new Throwable("bookId not match"));
            return;
        }
        List list = null;
        if (str2 != null && str2.length() > 0 && (map = (HashMap) this.d.get(str2)) != null) {
            list = (List) map.getOrDefault(Integer.valueOf(num.intValue()), null);
        }
        if (list != null) {
            if (!list.isEmpty()) {
                BookInfoEntity bookInfoEntity = (BookInfoEntity) this.b;
                boolean z = false;
                if (bookInfoEntity != null) {
                    int iIntValue = num.intValue();
                    BookVolumeEntity bookVolumeEntityB = B(bookInfoEntity, str2);
                    z = iIntValue >= (bookVolumeEntityB != null ? bookVolumeEntityB.getTotalPages() : 0);
                }
                u44Var.invoke(Integer.valueOf(num.intValue()), list, Boolean.valueOf(z));
                return;
            }
        }
        C(sr5Var, str, str2, null, num, num2, function1, new le1(u44Var, num, this, str2, 1));
    }

    public final void E() {
        ArrayList arrayList = this.e;
        try {
            this.b = null;
            this.d.clear();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((ds5) obj).getLifecycle().c(this);
            }
            arrayList.clear();
        } catch (Exception e) {
            e.printStackTrace();
            yz0.n(e, "ComicCatalogManagerImpl  reset error ", this.c);
        }
    }

    public final void F(String str) {
        str.getClass();
        try {
            Lazy lazy = c.a;
            c.c(null, null, new ComicCatalogManagerImpl$updateChapterReadStatus$1(this, null), new ComicCatalogManagerImpl$updateChapterReadStatus$2(this, str, 1, null));
        } catch (Exception e) {
            yz0.n(e, "ComicCatalogManagerImpl updateChapterReadStatus error ", this.c);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            ds5Var.getLifecycle().c(this);
            ArrayList arrayList = this.e;
            arrayList.remove(ds5Var);
            if (arrayList.isEmpty()) {
                this.d.clear();
                LruCache lruCache = d11.a;
                d11.b((String) this.a);
            }
            int size = arrayList.size();
            int size2 = d11.b.size();
            int size3 = d11.a.size();
            StringBuilder sbM = jl5.m(size, size2, "ComicCatalogManagerImpl  onStateChanged ON_DESTROY  mLifecycles size=", "  comic size=", "  novel size=");
            sbM.append(size3);
            rv.S(this.c, sbM.toString());
        }
    }
}
