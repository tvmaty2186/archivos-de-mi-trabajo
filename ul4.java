package defpackage;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ul4 extends bh2 {
    public String m;
    public String n;
    public String o;
    public wl4 p;
    public int q;
    public int r;
    public boolean s;
    public HashMap t;

    public ul4(String str, String str2, String str3, ah2 ah2Var, Object obj) {
        this.a = str;
        this.m = str2;
        this.n = str3;
        this.f350i = ah2Var;
        this.f349h = obj;
        this.j = false;
        this.q = 30000;
        this.r = 65536;
        this.s = false;
    }

    public ul4(String str, String str2, b72 b72Var, JSONObject jSONObject) {
        this.a = str;
        this.m = str2;
        this.f350i = b72Var;
        this.f349h = jSONObject;
        this.j = false;
        this.q = 30000;
        this.r = 65536;
        this.s = false;
    }
}
