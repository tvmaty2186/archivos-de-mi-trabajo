package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.sdk.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class v2 {
    protected c a;
    protected boolean b;
    protected SpannedString c;
    protected SpannedString d;
    protected String e;
    protected String f;
    protected int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f679i;
    protected int j;
    protected int k;
    protected int l;
    protected boolean m;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum c {
        SECTION(0),
        SECTION_CENTERED(1),
        SIMPLE(2),
        DETAIL(3),
        RIGHT_DETAIL(4),
        COUNT(5);

        private final int a;

        c(int i2) {
            this.a = i2;
        }

        public int b() {
            if (this == SECTION) {
                return R.layout.mediation_debugger_list_section;
            }
            if (this == SECTION_CENTERED) {
                return R.layout.mediation_debugger_list_section_centered;
            }
            if (this == SIMPLE) {
                return android.R.layout.simple_list_item_1;
            }
            return this == DETAIL ? R.layout.applovin_debugger_list_item_detail : R.layout.mediation_debugger_list_item_right_detail;
        }

        public int c() {
            return this.a;
        }
    }

    private v2(b bVar) {
        this.g = 0;
        this.f678h = 0;
        this.f679i = -16777216;
        this.j = -16777216;
        this.k = 0;
        this.l = 0;
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.f678h = bVar.f680h;
        this.f679i = bVar.f681i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
        this.m = bVar.m;
    }

    public static b a() {
        return a(c.RIGHT_DETAIL);
    }

    public static int n() {
        return c.COUNT.c();
    }

    public String b() {
        return this.f;
    }

    public String c() {
        return this.e;
    }

    public int d() {
        return this.f678h;
    }

    public int e() {
        return this.l;
    }

    public SpannedString f() {
        return this.d;
    }

    public int g() {
        return this.j;
    }

    public int h() {
        return this.g;
    }

    public int i() {
        return this.k;
    }

    public int j() {
        return this.a.b();
    }

    public SpannedString k() {
        return this.c;
    }

    public int l() {
        return this.f679i;
    }

    public int m() {
        return this.a.c();
    }

    public boolean o() {
        return this.b;
    }

    public boolean p() {
        return this.m;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class b {
        final c a;
        boolean b;
        SpannedString c;
        SpannedString d;
        String e;
        String f;
        int g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f680h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f681i = -16777216;
        int j = -16777216;
        int k = 0;
        int l = 0;
        boolean m;

        public b(c cVar) {
            this.a = cVar;
        }

        public v2 a() {
            int i2;
            if (this.b && (i2 = this.f680h) != 0 && i2 != R.drawable.applovin_ic_disclosure_arrow) {
                this.f681i = -16776961;
            }
            return new v2(this);
        }

        public b b(SpannedString spannedString) {
            this.c = spannedString;
            return this;
        }

        public b c(String str) {
            return a(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        public b d(String str) {
            return b(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        public b b(String str) {
            this.e = str;
            return this;
        }

        public b b(int i2) {
            this.l = i2;
            return this;
        }

        public b b(boolean z) {
            this.m = z;
            return this;
        }

        public b c(int i2) {
            this.j = i2;
            return this;
        }

        public b d(int i2) {
            this.f681i = i2;
            return this;
        }

        public b a(SpannedString spannedString) {
            this.d = spannedString;
            return this;
        }

        public b a(String str) {
            this.f = str;
            return this;
        }

        public b a(int i2) {
            this.f680h = i2;
            return this;
        }

        public b a(Context context) {
            this.f680h = R.drawable.applovin_ic_disclosure_arrow;
            this.l = context.getColor(R.color.applovin_sdk_disclosureButtonColor);
            return this;
        }

        public b a(boolean z) {
            this.b = z;
            return this;
        }
    }

    public static b a(c cVar) {
        return new b(cVar);
    }

    public v2(c cVar) {
        this.g = 0;
        this.f678h = 0;
        this.f679i = -16777216;
        this.j = -16777216;
        this.k = 0;
        this.l = 0;
        this.a = cVar;
    }
}
