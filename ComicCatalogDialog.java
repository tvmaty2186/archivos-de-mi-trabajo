package com.crazymaple.reelshort.comic.catalog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.b;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.dd0;
import defpackage.dv9;
import defpackage.ebb;
import defpackage.ef1;
import defpackage.fbb;
import defpackage.ff1;
import defpackage.fh4;
import defpackage.goa;
import defpackage.mj2;
import defpackage.qh;
import defpackage.rv;
import defpackage.sr5;
import defpackage.wq8;
import defpackage.ya;
import defpackage.yz0;
import defpackage.zab;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/reelshort/comic/catalog/ComicCatalogDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lmj2;", "<init>", "()V", "yzb", "gf1", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicCatalogDialog extends BaseBottomDialog<mj2> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BookInfoEntity f795i;
    public final zab m;
    public final zab n;
    public final Lazy o;
    public View p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f794h = Integer.valueOf(CatalogOpenType.DETAIL.getValue());
    public String j = "";
    public String k = "";
    public int l = 1;

    public ComicCatalogDialog() {
        final ff1 ff1Var = new ff1(this, 3);
        final Lazy lazyA = a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) ff1Var.invoke();
            }
        });
        final Function0 function0 = null;
        this.m = new zab(wq8.a(com.crazymaple.reelshort.comic.bookdetails.viewmodel.a.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                bbb defaultViewModelProviderFactory;
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return (fh4Var == null || (defaultViewModelProviderFactory = fh4Var.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                if (function1 != null && (cw1Var = (cw1) function1.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        });
        this.n = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.o = a.b(new ff1(this, 4));
        this.e = false;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        LoadFailView loadFailView;
        LoadFailView loadFailView2;
        LoadFailView loadFailView3;
        int i2 = 0;
        v(false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("book_id");
            if (string == null) {
                string = "";
            }
            this.j = string;
            this.k = arguments.getString("t_book_id");
            this.f794h = Integer.valueOf(arguments.getInt("entry_type", CatalogOpenType.DETAIL.getValue()));
        }
        m(false);
        int i3 = 2;
        rv.Y(this, new ef1(this, i3));
        mj2 mj2Var = (mj2) this.c;
        int i4 = 1;
        if (mj2Var != null && (loadFailView3 = mj2Var.t) != null) {
            loadFailView3.setAsyncBackground(true);
        }
        mj2 mj2Var2 = (mj2) this.c;
        if (mj2Var2 != null && (loadFailView2 = mj2Var2.t) != null) {
            loadFailView2.setEmptyErrorMsg(getString(R.string.data_is_empty));
        }
        mj2 mj2Var3 = (mj2) this.c;
        if (mj2Var3 != null && (loadFailView = mj2Var3.t) != null) {
            loadFailView.setOnClickRefresh(new ff1(this, i3));
        }
        mj2 mj2Var4 = (mj2) this.c;
        if (mj2Var4 != null) {
            XSlidingTabLayout2 xSlidingTabLayout2 = mj2Var4.u;
            xSlidingTabLayout2.setSnapOnTabClick(true);
            xSlidingTabLayout2.g(mj2Var4.B, null, null);
            View view = mj2Var4.d;
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new qh(this, 5));
            } else {
                u();
            }
            goa.n(new ff1(this, i2), mj2Var4.s);
            goa.n(new ff1(this, i4), mj2Var4.y);
        }
        z();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_comic_catalog_layout;
    }

    public final dd0 y() {
        try {
            Integer num = this.f794h;
            int value = CatalogOpenType.DETAIL.getValue();
            if (num != null && num.intValue() == value) {
                return (com.crazymaple.reelshort.comic.bookdetails.viewmodel.a) this.m.getValue();
            }
            int value2 = CatalogOpenType.READ.getValue();
            if (num != null && num.intValue() == value2) {
                return (c) this.n.getValue();
            }
            return null;
        } catch (Exception e) {
            yz0.n(e, "ComicCatalogDialog   getViewMode error=", "ComicCatalogDialog");
            return null;
        }
    }

    public final void z() {
        Object next;
        Object next2;
        LoadFailView loadFailView;
        String str = this.j;
        dd0 dd0VarY = y();
        String strD = dd0VarY != null ? dd0VarY.D() : null;
        dd0 dd0VarY2 = y();
        String strC = dd0VarY2 != null ? dd0VarY2.C() : null;
        StringBuilder sbO = dv9.o("ComicCatalogDialog  requestNetDatacurBookId=", str, "  volumeId=", strD, "  ChapterId=");
        sbO.append(strC);
        rv.S("ComicCatalogDialog", sbO.toString());
        mj2 mj2Var = (mj2) this.c;
        if (mj2Var != null && (loadFailView = mj2Var.t) != null) {
            loadFailView.k();
        }
        com.crazymaple.reelshort.common.catalogmanager.a aVar = (com.crazymaple.reelshort.common.catalogmanager.a) this.o.getValue();
        sr5 sr5VarA = b.a(this);
        String str2 = this.j;
        dd0 dd0VarY3 = y();
        String strD2 = dd0VarY3 != null ? dd0VarY3.D() : null;
        dd0 dd0VarY4 = y();
        String strC2 = dd0VarY4 != null ? dd0VarY4.C() : null;
        int iIntValue = 0;
        ef1 ef1Var = new ef1(this, iIntValue);
        ef1 ef1Var2 = new ef1(this, 1);
        aVar.getClass();
        str2.getClass();
        if (!str2.equals((String) aVar.a)) {
            ef1Var.invoke(new Throwable("bookId not match"));
            return;
        }
        HashMap map = aVar.d;
        if (strC2 != null) {
            try {
                if (strC2.length() > 0) {
                    if (strD2 != null && strD2.length() > 0) {
                        HashMap map2 = (HashMap) map.get(strD2);
                        if (map2 != null) {
                            for (Map.Entry entry : map2.entrySet()) {
                                Iterator it = ((Iterable) entry.getValue()).iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                } while (!strC2.equals(((BookCatalog) next2).getChapterId()));
                                if (((BookCatalog) next2) != null) {
                                    iIntValue = ((Number) entry.getKey()).intValue();
                                    break;
                                }
                            }
                        }
                    } else {
                        Iterator it2 = map.entrySet().iterator();
                        loop2: while (it2.hasNext()) {
                            for (Map.Entry entry2 : ((Map) ((Map.Entry) it2.next()).getValue()).entrySet()) {
                                Iterator it3 = ((Iterable) entry2.getValue()).iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it3.next();
                                } while (!strC2.equals(((BookCatalog) next).getChapterId()));
                                if (((BookCatalog) next) != null) {
                                    iIntValue = ((Number) entry2.getKey()).intValue();
                                    break loop2;
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                yz0.n(e, "NovelCatalogManagerImpl findPageIndexById error ", aVar.c);
            }
        }
        BookInfoEntity bookInfoEntity = (BookInfoEntity) aVar.b;
        if (bookInfoEntity == null || iIntValue <= 0) {
            aVar.C(sr5VarA, str2, strD2, strC2, null, 50, ef1Var, new ya(ef1Var2, 4));
        } else {
            bookInfoEntity.setCurrentPage(iIntValue);
            ef1Var2.invoke((BookInfoEntity) aVar.b);
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
