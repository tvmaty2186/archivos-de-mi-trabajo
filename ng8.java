package defpackage;

import com.google.protobuf.MessageLite;
import com.google.protobuf.ProtoSyntax;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ng8 implements cj6 {
    public final MessageLite a;
    public final String b;
    public final Object[] c;
    public final int d;

    public ng8(MessageLite messageLite, String str, Object[] objArr) {
        this.a = messageLite;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        int i4 = 1;
        while (true) {
            int i5 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.d = i2 | (cCharAt2 << i3);
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i4 = i5;
            }
        }
    }

    @Override // defpackage.cj6
    public final boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // defpackage.cj6
    public final MessageLite b() {
        return this.a;
    }

    @Override // defpackage.cj6
    public final ProtoSyntax getSyntax() {
        int i2 = this.d;
        if ((i2 & 1) != 0) {
            return ProtoSyntax.PROTO2;
        }
        return (i2 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }
}
