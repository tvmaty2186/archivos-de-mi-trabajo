package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class sya {
    protected final zb dj;
    protected String lud;
    protected String sya;
    protected final Activity ycx;
    protected final tn zb;

    public sya(Activity activity, tn tnVar, zb zbVar) {
        this.ycx = activity;
        this.zb = tnVar;
        if (tnVar != null) {
            this.sya = av.dv(tnVar);
        }
        if (activity != null) {
            this.lud = String.valueOf(activity.hashCode());
        }
        this.dj = zbVar;
    }

    public boolean dj() {
        return false;
    }

    public fby ea() {
        return null;
    }

    public abstract int fby();

    public abstract int jc();

    public boolean lud() {
        return true;
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.top.sya ok();

    public abstract void pmi();

    public fby ry() {
        return null;
    }

    public abstract List<tn> syc();

    public abstract void uh();

    public lud xkz() {
        return null;
    }

    public abstract void ycx(int i2);

    public abstract boolean ycx(fby fbyVar, int i2);

    public abstract void zb(fby fbyVar, int i2);

    public void ycx(float f) {
    }

    public void zb(Activity activity) {
    }

    public void ycx(int i2, int i3) {
    }

    public void ycx(Activity activity) {
    }

    public void ycx(Bundle bundle) {
    }

    public void ycx(View view) {
    }

    public void ycx(View view, boolean z) {
    }

    public void ycx(fby fbyVar) {
    }

    public void ycx(fby fbyVar, fby fbyVar2, zb.lud ludVar) {
    }

    public void ycx(fby fbyVar, zb.lud ludVar) {
    }

    public void ycx(fby fbyVar, boolean z) {
    }

    public void ycx(fby fbyVar, boolean z, boolean z2, boolean z3, int i2) {
    }

    public void ycx(ycx ycxVar, boolean z) {
    }

    public void ycx(Map<String, Object> map, fby fbyVar, float f, float f2) {
    }

    public void ycx(boolean z) {
    }

    public void dy() {
    }

    public void jw() {
    }

    public void lt() {
    }

    public void sya() {
    }

    public void ul() {
    }

    public void wie() {
    }

    public void ycx() {
    }

    public void zb() {
    }
}
