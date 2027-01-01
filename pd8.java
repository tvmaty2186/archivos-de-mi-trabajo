package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pd8 {
    public Integer a;
    public String b;
    public Integer c;
    public Integer d;
    public Integer e;
    public Integer f;
    public Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3874i;
    public Integer j;
    public Integer k;
    public String l;
    public String m;
    public String n;
    public String o;
    public Integer p;
    public List q;
    public String r;
    public String s;
    public Integer t;
    public String u;
    public boolean v;
    public boolean w;

    public final void a(List list) {
        list.getClass();
        this.q = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd8)) {
            return false;
        }
        pd8 pd8Var = (pd8) obj;
        return this.a.equals(pd8Var.a) && Intrinsics.b(this.b, pd8Var.b) && this.c.equals(pd8Var.c) && Intrinsics.b(this.d, pd8Var.d) && this.e.equals(pd8Var.e) && this.f.equals(pd8Var.f) && Intrinsics.b(this.g, pd8Var.g) && Intrinsics.b(this.f3873h, pd8Var.f3873h) && Intrinsics.b(this.f3874i, pd8Var.f3874i) && this.j.equals(pd8Var.j) && this.k.equals(pd8Var.k) && Intrinsics.b(this.l, pd8Var.l) && this.m.equals(pd8Var.m) && this.n.equals(pd8Var.n) && this.o.equals(pd8Var.o) && this.p.equals(pd8Var.p) && Intrinsics.b(this.q, pd8Var.q) && Intrinsics.b(this.r, pd8Var.r) && Intrinsics.b(this.s, pd8Var.s) && this.t.equals(pd8Var.t) && Intrinsics.b(this.u, pd8Var.u) && this.v == pd8Var.v && this.w == pd8Var.w;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Integer num = this.d;
        int iHashCode3 = (this.f.hashCode() + ((this.e.hashCode() + ((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f3873h;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f3874i;
        int iHashCode6 = (this.k.hashCode() + ((this.j.hashCode() + ((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31)) * 31;
        String str4 = this.l;
        int iA = dv9.a((this.p.hashCode() + y02.d(y02.d(y02.d((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.m), 31, this.n), 31, this.o)) * 31, 31, this.q);
        String str5 = this.r;
        int iHashCode7 = (iA + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s;
        int iHashCode8 = (this.t.hashCode() + ((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        String str7 = this.u;
        return Boolean.hashCode(this.w) + qub.a((iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31, 31, this.v);
    }

    public final String toString() {
        Integer num = this.a;
        String str = this.b;
        Integer num2 = this.c;
        Integer num3 = this.d;
        Integer num4 = this.e;
        Integer num5 = this.f;
        Integer num6 = this.g;
        String str2 = this.f3873h;
        String str3 = this.f3874i;
        Integer num7 = this.j;
        Integer num8 = this.k;
        String str4 = this.l;
        String str5 = this.m;
        String str6 = this.n;
        String str7 = this.o;
        Integer num9 = this.p;
        List list = this.q;
        String str8 = this.r;
        String str9 = this.s;
        Integer num10 = this.t;
        String str10 = this.u;
        boolean z = this.v;
        boolean z2 = this.w;
        StringBuilder sb = new StringBuilder("PvParam(storyPosition=");
        sb.append(num);
        sb.append(", storyId=");
        sb.append(str);
        sb.append(", storyMarkId=");
        k5c.u(sb, num2, ", shelfId=", num3, ", shelfPosition=");
        k5c.u(sb, num4, ", shelfChannelId=", num5, ", hallDataId=");
        sb.append(num6);
        sb.append(", sonTabId=");
        sb.append(str2);
        sb.append(", rankTabName=");
        sb.append(str3);
        sb.append(", rankTabTime=");
        sb.append(num7);
        sb.append(", enterType=");
        sb.append(num8);
        sb.append(", reportInfo=");
        sb.append(str4);
        sb.append(", storyValue=");
        dv9.x(sb, str5, ", picUrl=", str6, ", gifUrl=");
        sb.append(str7);
        sb.append(", storyRankOrder=");
        sb.append(num9);
        sb.append(", tagList=");
        sb.append(list);
        sb.append(", actorId=");
        sb.append(str8);
        sb.append(", actorName=");
        sb.append(str9);
        sb.append(", isSeries=");
        sb.append(num10);
        sb.append(", watchListId=");
        dv9.y(sb, str10, ", hasReport=", z, ", isNoResumed=");
        return js1.l(sb, z2, ")");
    }
}
