package com.newleaf.app.android.victor.profile.ugcPlayList.select;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.b;
import defpackage.mr6;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.newleaf.app.android.victor.base.mvvm.a {
    public int g;
    public boolean l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2306h = new ObservableArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2307i = new mr6();
    public final mr6 j = new mr6();
    public String k = "";
    public String m = "";

    public static final void j(b bVar, List list, String str, boolean z) {
        bVar.k = str;
        ObservableArrayList observableArrayList = bVar.f2306h;
        if (z) {
            observableArrayList.setNewData(list);
        } else {
            observableArrayList.addAll(list);
        }
        bVar.f2307i.setValue((z && observableArrayList.isEmpty()) ? UIStatus.STATE_EMPTY_DATA : UIStatus.STATE_HIDE_LOADING);
        bVar.j.setValue(!list.isEmpty() && list.size() % 24 == 0 && bVar.k.length() > 0 ? UIStatus.STATE_ENABLE_LOADMORE : UIStatus.STATE_CLOSE_LOADMORE);
        bVar.l = false;
    }

    public final void k(final boolean z) {
        if (this.l) {
            return;
        }
        this.l = true;
        if (z && this.f2306h.isEmpty()) {
            this.f2307i.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        if (this.g == 1) {
            final int i2 = 0;
            h("api/video/book/myHistory", new Function1(this) { // from class: xqa
                public final /* synthetic */ b b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = i2;
                    boolean z2 = z;
                    b bVar = this.b;
                    ErrException errException = (ErrException) obj;
                    switch (i3) {
                        case 0:
                            errException.getClass();
                            bVar.l = false;
                            bVar.f2307i.setValue((z2 && bVar.f2306h.isEmpty()) ? UIStatus.STATE_REQUEST_ERROR : UIStatus.STATE_LOAD_MORE_ERROR);
                            break;
                        default:
                            errException.getClass();
                            bVar.l = false;
                            bVar.f2307i.setValue((z2 && bVar.f2306h.isEmpty()) ? UIStatus.STATE_REQUEST_ERROR : UIStatus.STATE_LOAD_MORE_ERROR);
                            break;
                    }
                    return Unit.a;
                }
            }, new UgcSelectSeriesViewModel$loadHistoryData$2(z, this, null));
        } else {
            final int i3 = 1;
            h("api/video/book/myList", new Function1(this) { // from class: xqa
                public final /* synthetic */ b b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i3;
                    boolean z2 = z;
                    b bVar = this.b;
                    ErrException errException = (ErrException) obj;
                    switch (i4) {
                        case 0:
                            errException.getClass();
                            bVar.l = false;
                            bVar.f2307i.setValue((z2 && bVar.f2306h.isEmpty()) ? UIStatus.STATE_REQUEST_ERROR : UIStatus.STATE_LOAD_MORE_ERROR);
                            break;
                        default:
                            errException.getClass();
                            bVar.l = false;
                            bVar.f2307i.setValue((z2 && bVar.f2306h.isEmpty()) ? UIStatus.STATE_REQUEST_ERROR : UIStatus.STATE_LOAD_MORE_ERROR);
                            break;
                    }
                    return Unit.a;
                }
            }, new UgcSelectSeriesViewModel$loadSavedData$2(z, this, null));
        }
    }
}
