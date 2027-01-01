package com.bytedance.adsdk.ugeno.jw;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zb {
    private final DataSetObservable ycx = new DataSetObservable();
    private DataSetObserver zb;

    public void sya() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.zb;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.ycx.notifyChanged();
    }

    public abstract int ycx();

    @Deprecated
    public Object ycx(View view, int i2) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    public abstract boolean ycx(View view, Object obj);

    public Parcelable zb() {
        return null;
    }

    public int ycx(Object obj) {
        return -1;
    }

    public Object ycx(ViewGroup viewGroup, int i2) {
        return ycx((View) viewGroup, i2);
    }

    public void ycx(ViewGroup viewGroup, int i2, Object obj) {
        ycx((View) viewGroup, i2, obj);
    }

    public float ycx(int i2) {
        return 1.0f;
    }

    @Deprecated
    public void ycx(View view, int i2, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void ycx(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.zb = dataSetObserver;
        }
    }
}
