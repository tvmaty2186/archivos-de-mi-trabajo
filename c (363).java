package com.mbridge.msdk.splash.common;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class c {
    private String a;
    private String b;
    private CampaignEx c;
    private String d;
    private boolean e;
    private int f;
    private int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1462i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;

    public c(a aVar) {
        this.g = 0;
        this.f1461h = 1;
        this.f1462i = 0;
        this.j = 0;
        this.k = 10;
        this.l = 5;
        this.m = 1;
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.f1461h = aVar.f1463h;
        this.f1462i = aVar.f1464i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
        this.n = aVar.n;
        this.m = aVar.m;
    }

    public int a() {
        return this.f1462i;
    }

    public CampaignEx b() {
        return this.c;
    }

    public int c() {
        return this.g;
    }

    public int d() {
        return this.f;
    }

    public int e() {
        return this.m;
    }

    public int f() {
        return this.f1461h;
    }

    public int g() {
        return this.n;
    }

    public String h() {
        return this.a;
    }

    public int i() {
        return this.j;
    }

    public int j() {
        return this.k;
    }

    public int k() {
        return this.l;
    }

    public String l() {
        return this.b;
    }

    public boolean m() {
        return this.e;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class a {
        private String a;
        private String b;
        private CampaignEx c;
        private String d;
        private boolean e;
        private int f;
        private int g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1463h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1464i = 0;
        private int j = 0;
        private int k = 10;
        private int l = 5;
        private int m = 1;
        private int n;

        public c a() {
            return new c(this);
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a c(int i2) {
            this.f = i2;
            return this;
        }

        public a d(int i2) {
            this.m = i2;
            return this;
        }

        public a e(int i2) {
            this.f1463h = i2;
            return this;
        }

        public a f(int i2) {
            this.n = i2;
            return this;
        }

        public a g(int i2) {
            this.j = i2;
            return this;
        }

        public a h(int i2) {
            this.k = i2;
            return this;
        }

        public a i(int i2) {
            this.l = i2;
            return this;
        }

        public a b(int i2) {
            this.g = i2;
            return this;
        }

        public a a(String str) {
            this.a = str;
            return this;
        }

        public a a(CampaignEx campaignEx) {
            this.c = campaignEx;
            return this;
        }

        public a a(boolean z) {
            this.e = z;
            return this;
        }

        public a a(int i2) {
            this.f1464i = i2;
            return this;
        }
    }
}
