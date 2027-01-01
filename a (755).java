package com.mbridge.msdk.config.dynamic.baseview.touch;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f1278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1279i;
    private float j;
    private float k;
    private int l;
    private int m;
    private int n;
    private View o;
    private final List<C0219a> p = new ArrayList();
    private int q = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.config.dynamic.baseview.touch.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0219a {
        public final int a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public final int g;

        public C0219a(int i2, float f, float f2, float f3, float f4, float f5, int i3) {
            this.a = i2;
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = f5;
            this.g = i3;
        }
    }

    private void a(HashMap<String, Object> map) {
        map.put("event_name", "touch");
        map.put("event_time", String.valueOf(System.currentTimeMillis()));
        map.put("down_time", String.valueOf(this.g));
    }

    private void b(HashMap<String, Object> map) {
        ArrayList arrayList = new ArrayList();
        for (C0219a c0219a : this.p) {
            HashMap map2 = new HashMap();
            map2.put("x", String.valueOf(c0219a.b));
            map2.put("y", String.valueOf(c0219a.c));
            map2.put("pressure", String.valueOf(c0219a.d));
            map2.put(TJAdUnitConstants.String.SIZE, String.valueOf(c0219a.e));
            map2.put("id", Integer.valueOf(c0219a.a));
            arrayList.add(map2);
        }
        map.put("points", arrayList);
    }

    private void c(HashMap<String, Object> map) {
        map.put("down_x", Float.valueOf(this.a));
        map.put("down_y", Float.valueOf(this.b));
        map.put("down_time", Long.valueOf(this.g));
        map.put("up_x", Float.valueOf(this.e));
        map.put("up_y", Float.valueOf(this.f));
        map.put("up_time", Long.valueOf(this.f1278h));
    }

    private void d(HashMap<String, Object> map) {
        View view = this.o;
        if (view != null) {
            map.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLASS_NAME, view.getClass().getSimpleName());
            String strB = b(this.o);
            map.put("resource_id", strB);
            String strA = a(this.o);
            map.put("content_desc", strA);
            map.put("view_format", this.o.getClass().getSimpleName() + SubSlotAdStatusManager.SPLIT_S + strB + "(" + strA + ")");
        }
    }

    private void g(MotionEvent motionEvent) {
        this.p.clear();
        if (Build.VERSION.SDK_INT < 29) {
            this.q = 1;
            this.p.add(new C0219a(motionEvent.getPointerId(0), motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getPressure(), motionEvent.getSize(), motionEvent.getOrientation(), motionEvent.getToolType(motionEvent.getActionIndex())));
        } else {
            this.q = motionEvent.getPointerCount();
            for (int i2 = 0; i2 < this.q; i2++) {
                this.p.add(new C0219a(motionEvent.getPointerId(i2), motionEvent.getRawX(i2), motionEvent.getRawY(i2), motionEvent.getPressure(i2), motionEvent.getSize(i2), motionEvent.getOrientation(i2), motionEvent.getToolType(i2)));
            }
        }
    }

    private void h(MotionEvent motionEvent) {
        this.f1279i = motionEvent.getPressure();
        this.j = motionEvent.getSize();
        this.k = motionEvent.getOrientation();
        this.l = motionEvent.getToolType(motionEvent.getActionIndex());
    }

    public void e(MotionEvent motionEvent) {
        this.c = a(motionEvent);
        this.d = b(motionEvent);
        h(motionEvent);
        g(motionEvent);
    }

    public void f(MotionEvent motionEvent) {
        this.e = a(motionEvent);
        this.f = b(motionEvent);
        this.f1278h = System.currentTimeMillis();
        h(motionEvent);
        g(motionEvent);
    }

    public HashMap<String, Object> a() {
        HashMap<String, Object> map = new HashMap<>();
        a(map);
        b(map);
        d(map);
        c(map);
        return map;
    }

    private float a(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT >= 29) {
            return motionEvent.getRawX(motionEvent.getActionIndex());
        }
        return motionEvent.getRawX();
    }

    private String a(View view) {
        CharSequence contentDescription = view.getContentDescription();
        return contentDescription != null ? contentDescription.toString() : "";
    }

    public void c(View view) {
        this.o = view;
        this.m = view.getWidth();
        this.n = view.getHeight();
    }

    public void c(MotionEvent motionEvent) {
        g(motionEvent);
    }

    public void c() {
        this.f = 0.0f;
        this.e = 0.0f;
        this.d = 0.0f;
        this.c = 0.0f;
        this.b = 0.0f;
        this.a = 0.0f;
        this.f1278h = 0L;
        this.g = 0L;
        this.k = 0.0f;
        this.j = 0.0f;
        this.f1279i = 0.0f;
        this.l = 0;
        this.n = 0;
        this.m = 0;
        this.o = null;
        this.q = 0;
        this.p.clear();
    }

    public void d(MotionEvent motionEvent) {
        this.a = a(motionEvent);
        this.b = b(motionEvent);
        this.g = System.currentTimeMillis();
        h(motionEvent);
        g(motionEvent);
    }

    private float b(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT >= 29) {
            return motionEvent.getRawY(motionEvent.getActionIndex());
        }
        return motionEvent.getRawY();
    }

    private String b(View view) {
        if (view.getId() != -1) {
            try {
                return view.getResources().getResourceEntryName(view.getId());
            } catch (Exception unused) {
                return String.valueOf(view.getId());
            }
        }
        return "";
    }

    public C0219a b() {
        if (this.p.isEmpty()) {
            return null;
        }
        return this.p.get(0);
    }
}
