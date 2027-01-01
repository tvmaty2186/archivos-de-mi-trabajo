package com.bytedance.adsdk.ugeno.ycx;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends AnimatorListenerAdapter {
    private Context dj;
    private String fby;
    private zb jw;
    private int lt = 1;
    private int lud;
    private ValueAnimator sya;
    private com.bytedance.adsdk.ugeno.ycx.ycx.ycx ul;
    private com.bytedance.adsdk.ugeno.zb.sya ycx;
    private sya zb;

    public ycx(Context context, com.bytedance.adsdk.ugeno.zb.sya syaVar, sya syaVar2) {
        this.ycx = syaVar;
        this.zb = syaVar2;
        this.dj = context;
    }

    public ValueAnimator dj() {
        com.bytedance.adsdk.ugeno.ycx.zb.ycx syaVar;
        sya syaVar2 = this.zb;
        if (syaVar2 == null || this.ycx == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> mapZb = syaVar2.zb();
        ArrayList arrayList = new ArrayList();
        if (mapZb != null && !mapZb.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : mapZb.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String strSya = lud.ycx(key).sya();
                    strSya.getClass();
                    switch (strSya) {
                        case "int":
                            syaVar = new com.bytedance.adsdk.ugeno.ycx.zb.sya(this.dj, this.ycx, key, entry.getValue());
                            break;
                        case "float":
                            syaVar = new com.bytedance.adsdk.ugeno.ycx.zb.zb(this.dj, this.ycx, key, entry.getValue());
                            break;
                        case "point":
                            syaVar = new com.bytedance.adsdk.ugeno.ycx.zb.dj(this.dj, this.ycx, key, entry.getValue());
                            break;
                        default:
                            syaVar = null;
                            break;
                    }
                    if (syaVar != null) {
                        arrayList.addAll(syaVar.lud());
                    }
                }
            }
        }
        JSONObject jSONObjectYcx = this.zb.ycx();
        if (jSONObjectYcx != null) {
            com.bytedance.adsdk.ugeno.ycx.ycx.ycx ycxVarYcx = com.bytedance.adsdk.ugeno.ycx.ycx.ycx.C0054ycx.ycx(this.ycx, jSONObjectYcx);
            this.ul = ycxVarYcx;
            if (ycxVarYcx != null) {
                arrayList.addAll(ycxVarYcx.sya());
            }
        }
        final View viewEa = this.ycx.ea();
        if (viewEa == null) {
            return null;
        }
        final sya.ycx ycxVarUl = this.zb.ul();
        if (ycxVarUl != null) {
            viewEa.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.ycx.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    int width = viewEa.getWidth();
                    int height = viewEa.getHeight();
                    viewEa.setPivotX(dj.ycx(ycxVarUl.ycx, width));
                    viewEa.setPivotY(dj.ycx(ycxVarUl.zb, height));
                }
            });
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewEa, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.lud = dj.ycx(this.zb.dj());
        objectAnimatorOfPropertyValuesHolder.setDuration(this.zb.sya());
        int i2 = this.lud;
        if (i2 != Integer.MIN_VALUE) {
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(i2);
        }
        this.lt = this.zb.jc();
        this.fby = this.zb.jw();
        objectAnimatorOfPropertyValuesHolder.setStartDelay(this.zb.lt());
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(dj.ycx(this.zb.lud()));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(dj.zb(this.zb.fby()));
        objectAnimatorOfPropertyValuesHolder.addListener(this);
        this.sya = objectAnimatorOfPropertyValuesHolder;
        return objectAnimatorOfPropertyValuesHolder;
    }

    public String lud() {
        return this.fby;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        zb zbVar = this.jw;
        if (zbVar != null) {
            zbVar.zb();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        zb zbVar = this.jw;
        if (zbVar != null) {
            zbVar.ycx();
        }
    }

    public void sya() {
        ValueAnimator valueAnimator = this.sya;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void ycx() {
        ValueAnimator valueAnimator = this.sya;
        if (valueAnimator == null || this.lt == 0 || this.lud == Integer.MIN_VALUE) {
            return;
        }
        valueAnimator.start();
    }

    public void zb() {
        ValueAnimator valueAnimator = this.sya;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public void zb(Canvas canvas) {
        com.bytedance.adsdk.ugeno.ycx.ycx.ycx ycxVar = this.ul;
        if (ycxVar != null) {
            ycxVar.zb(canvas);
        }
    }

    public void ycx(zb zbVar) {
        this.jw = zbVar;
    }

    public void ycx(Canvas canvas) {
        com.bytedance.adsdk.ugeno.ycx.ycx.ycx ycxVar = this.ul;
        if (ycxVar != null) {
            ycxVar.ycx(canvas);
        }
    }

    public void ycx(int i2, int i3) {
        com.bytedance.adsdk.ugeno.ycx.ycx.ycx ycxVar = this.ul;
        if (ycxVar != null) {
            ycxVar.ycx(i2, i3);
        }
    }
}
