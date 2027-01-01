package com.newleaf.app.android.victor.view;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import defpackage.fz1;
import defpackage.wt4;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c extends fz1 {
    public final /* synthetic */ SeriesCombineCoverImageViewV2 d;
    public final /* synthetic */ wt4 e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(SeriesCombineCoverImageViewV2 seriesCombineCoverImageViewV2, wt4 wt4Var, int i2) {
        super(0);
        this.d = seriesCombineCoverImageViewV2;
        this.e = wt4Var;
        this.f = i2;
    }

    @Override // defpackage.q7a
    public final void b(Drawable drawable) {
        int i2;
        SeriesCombineCoverImageViewV2 seriesCombineCoverImageViewV2 = this.d;
        ArrayList arrayList = seriesCombineCoverImageViewV2.k;
        wt4 wt4Var = seriesCombineCoverImageViewV2.m;
        wt4 wt4Var2 = this.e;
        if (wt4Var != wt4Var2 || wt4Var2.a != seriesCombineCoverImageViewV2.n || wt4Var2.f || (i2 = this.f) < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.set(i2, null);
        wt4Var2.d.remove(Integer.valueOf(i2));
        seriesCombineCoverImageViewV2.o = ImageLoadState.EMPTY;
        seriesCombineCoverImageViewV2.invalidate();
    }

    @Override // defpackage.q7a
    public final void e(Object obj) {
        int i2;
        Bitmap bitmap = (Bitmap) obj;
        SeriesCombineCoverImageViewV2 seriesCombineCoverImageViewV2 = this.d;
        ArrayList arrayList = seriesCombineCoverImageViewV2.k;
        if (seriesCombineCoverImageViewV2.isAttachedToWindow()) {
            wt4 wt4Var = seriesCombineCoverImageViewV2.m;
            wt4 wt4Var2 = this.e;
            if (wt4Var != wt4Var2 || wt4Var2.a != seriesCombineCoverImageViewV2.n || wt4Var2.f || (i2 = this.f) < 0 || i2 >= arrayList.size()) {
                return;
            }
            if (bitmap.isRecycled()) {
                seriesCombineCoverImageViewV2.b(wt4Var2, i2);
                return;
            }
            arrayList.set(i2, bitmap);
            seriesCombineCoverImageViewV2.c(wt4Var2, i2);
            seriesCombineCoverImageViewV2.invalidate();
        }
    }

    @Override // defpackage.fz1, defpackage.q7a
    public final void i(Drawable drawable) {
        int i2 = SeriesCombineCoverImageViewV2.p;
        this.d.b(this.e, this.f);
    }
}
