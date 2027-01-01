package defpackage;

import com.tiktok.appevents.contents.TTContentsEventConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class x40 implements qb7 {
    public static final x40 a = new x40();
    public static final vk3 b = vk3.a("filename");
    public static final vk3 c = vk3.a(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS);

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        hu1 hu1Var = (hu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, hu1Var.b());
        rb7Var.g(c, hu1Var.a());
    }
}
