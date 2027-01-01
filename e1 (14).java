package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import com.applovin.sdk.AppLovinSdkUtils;
import defpackage.iub;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class e1 extends w2 {
    private com.applovin.impl.sdk.l e;
    private List f;
    private final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f536h;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum a {
        RECENT_ADS,
        COUNT
    }

    public e1(Context context) {
        super(context);
        this.g = new AtomicBoolean();
        this.f536h = new ArrayList();
    }

    public void a(List list, com.applovin.impl.sdk.l lVar) {
        Activity activityW0;
        this.e = lVar;
        this.f = list;
        if (!(this.a instanceof Activity) && (activityW0 = lVar.w0()) != null) {
            this.a = activityW0;
        }
        if (list != null && this.g.compareAndSet(false, true)) {
            this.f536h = a(this.f);
        }
        AppLovinSdkUtils.runOnUiThread(new iub(this, 17));
    }

    @Override // com.applovin.impl.w2
    public int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.w2
    public List c(int i2) {
        return this.f536h;
    }

    @Override // com.applovin.impl.w2
    public int d(int i2) {
        return this.f536h.size();
    }

    @Override // com.applovin.impl.w2
    public v2 e(int i2) {
        return new a5("RECENT ADS");
    }

    public boolean f() {
        return this.f536h.size() == 0;
    }

    public void g() {
        this.g.compareAndSet(true, false);
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.g.get() + "}";
    }

    public List d() {
        return this.f;
    }

    public com.applovin.impl.sdk.l e() {
        return this.e;
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new q1((r1) it.next(), this.a));
        }
        return arrayList;
    }
}
