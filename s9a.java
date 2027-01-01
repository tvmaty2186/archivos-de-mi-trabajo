package defpackage;

import com.google.common.collect.ImmutableSet;
import com.tiktok.util.TTConst;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class s9a {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final ImmutableSet e = ImmutableSet.of(TTConst.TRACK_TYPE_AUTO, "none");
    public static final ImmutableSet f = ImmutableSet.of("dot", "sesame", "circle");
    public static final ImmutableSet g = ImmutableSet.of("filled", "open");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ImmutableSet f4105h = ImmutableSet.of("after", "before", "outside");
    public final int a;
    public final int b;
    public final int c;

    public s9a(int i2, int i3, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }
}
