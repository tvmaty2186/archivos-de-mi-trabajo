package com.mbridge.msdk.click.retry;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static int k = 0;
    public static int l = 1;
    private final String a;
    private int b;
    private final HashSet<String> c = new HashSet<>();
    private final long d = System.currentTimeMillis();
    private CampaignEx e;
    private String f;
    private int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1195i;
    private int j;

    public b(String str, String str2) {
        this.a = str;
        a(str2);
    }

    public void a(String str) {
        this.b++;
        this.c.add(str);
    }

    public void b(boolean z) {
        this.f1195i = z;
    }

    public long c() {
        return this.d;
    }

    public int d() {
        return this.j;
    }

    public int e() {
        return this.b;
    }

    public String f() {
        return this.f;
    }

    public String g() {
        return this.a;
    }

    public int h() {
        return this.g;
    }

    public boolean i() {
        return this.f1194h;
    }

    public boolean j() {
        return this.f1195i;
    }

    public void b(int i2) {
        this.g = i2;
    }

    public void b(String str) {
        this.f = str;
    }

    public HashSet<String> b() {
        return this.c;
    }

    public void a(int i2) {
        this.j = i2;
    }

    public CampaignEx a() {
        return this.e;
    }

    public void a(CampaignEx campaignEx) {
        this.e = campaignEx;
    }

    public void a(boolean z) {
        this.f1194h = z;
    }
}
