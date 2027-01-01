package com.crazymaple.reelshort.common.catalogmanager;

import android.util.LruCache;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.newleaf.app.android.victor.util.c;
import defpackage.d11;
import defpackage.ds5;
import defpackage.jl5;
import defpackage.rv;
import defpackage.sr5;
import defpackage.x3;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends x3 implements LifecycleEventObserver {
    public final String c;
    public final SparseArray d;
    public final ArrayList e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str) {
        super(str);
        str.getClass();
        LruCache lruCache = d11.a;
        this.c = "CatalogManager";
        this.d = new SparseArray();
        this.e = new ArrayList();
    }

    public final BookCatalog A(String str) {
        Object next;
        str.getClass();
        try {
            SparseArray sparseArray = this.d;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                sparseArray.keyAt(i2);
                Iterator it = ((List) sparseArray.valueAt(i2)).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!str.equals(((BookCatalog) next).getChapterId()));
                BookCatalog bookCatalog = (BookCatalog) next;
                if (bookCatalog != null) {
                    return bookCatalog;
                }
            }
            return null;
        } catch (Exception e) {
            yz0.n(e, "NovelCatalogManagerImpl findChapterById error ", this.c);
            return null;
        }
    }

    public final void B(sr5 sr5Var, String str, String str2, Integer num, Integer num2, Function1 function1, Function2 function2) {
        Lazy lazy = c.a;
        c.c(sr5Var, "api/ms/novel/reading/chapter_list", new NovelCatalogManagerImpl$getCatalogByNet$1(function1, this, num, null), new NovelCatalogManagerImpl$getCatalogByNet$2(str, str2, num, num2, this, function2, null));
    }

    public final void C() {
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
            yz0.n(e, "NovelCatalogManagerImpl reset error ", this.c);
        }
    }

    public final void D(String str) {
        str.getClass();
        try {
            Lazy lazy = c.a;
            c.c(null, null, new NovelCatalogManagerImpl$updateChapterReadStatus$1(this, null), new NovelCatalogManagerImpl$updateChapterReadStatus$2(this, str, 1, null));
        } catch (Exception e) {
            yz0.n(e, "NovelCatalogManagerImpl updateChapterReadStatus error ", this.c);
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
                d11.c((String) this.a);
            }
            int size = arrayList.size();
            int size2 = d11.b.size();
            int size3 = d11.a.size();
            StringBuilder sbM = jl5.m(size, size2, "NovelCatalogManagerImpl onStateChanged ON_DESTROY  mLifecycles size=", "  comic size=", "  novel size=");
            sbM.append(size3);
            rv.S(this.c, sbM.toString());
        }
    }
}
