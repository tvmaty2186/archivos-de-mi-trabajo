package coil.network;

import android.graphics.Bitmap;
import defpackage.cg6;
import defpackage.fx8;
import defpackage.gha;
import defpackage.hn8;
import defpackage.i;
import defpackage.in8;
import defpackage.lx0;
import defpackage.xz8;
import defpackage.yh4;
import defpackage.zh4;
import java.io.EOFException;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final Lazy a;
    public final Lazy b;
    public final long c;
    public final long d;
    public final boolean e;
    public final zh4 f;

    public a(in8 in8Var) throws EOFException {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = kotlin.a.a(lazyThreadSafetyMode, new Function0<lx0>() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final lx0 invoke() {
                lx0 lx0Var = lx0.n;
                return xz8.H(this.this$0.f);
            }
        });
        this.b = kotlin.a.a(lazyThreadSafetyMode, new Function0<cg6>() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final cg6 invoke() {
                String strC = this.this$0.f.c("Content-Type");
                if (strC != null) {
                    Pattern pattern = cg6.e;
                    try {
                        return xz8.E(strC);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                return null;
            }
        });
        this.c = Long.parseLong(in8Var.readUtf8LineStrict(Long.MAX_VALUE));
        this.d = Long.parseLong(in8Var.readUtf8LineStrict(Long.MAX_VALUE));
        this.e = Integer.parseInt(in8Var.readUtf8LineStrict(Long.MAX_VALUE)) > 0;
        int i2 = Integer.parseInt(in8Var.readUtf8LineStrict(Long.MAX_VALUE));
        yh4 yh4Var = new yh4();
        for (int i3 = 0; i3 < i2; i3++) {
            String utf8LineStrict = in8Var.readUtf8LineStrict(Long.MAX_VALUE);
            Bitmap.Config[] configArr = i.a;
            int iS = StringsKt.S(utf8LineStrict, ':', 0, 6);
            if (iS == -1) {
                gha.i("Unexpected header: ".concat(utf8LineStrict));
                throw null;
            }
            yh4Var.d(StringsKt.x0(utf8LineStrict.substring(0, iS)).toString(), utf8LineStrict.substring(iS + 1));
        }
        this.f = yh4Var.e();
    }

    public final void a(hn8 hn8Var) {
        hn8Var.writeDecimalLong(this.c);
        hn8Var.writeByte(10);
        hn8Var.writeDecimalLong(this.d);
        hn8Var.writeByte(10);
        hn8Var.writeDecimalLong(this.e ? 1L : 0L);
        hn8Var.writeByte(10);
        zh4 zh4Var = this.f;
        hn8Var.writeDecimalLong(zh4Var.size());
        hn8Var.writeByte(10);
        int size = zh4Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            hn8Var.writeUtf8(zh4Var.e(i2));
            hn8Var.writeUtf8(": ");
            hn8Var.writeUtf8(zh4Var.l(i2));
            hn8Var.writeByte(10);
        }
    }

    public a(fx8 fx8Var) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = kotlin.a.a(lazyThreadSafetyMode, new Function0<lx0>() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final lx0 invoke() {
                lx0 lx0Var = lx0.n;
                return xz8.H(this.this$0.f);
            }
        });
        this.b = kotlin.a.a(lazyThreadSafetyMode, new Function0<cg6>() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final cg6 invoke() {
                String strC = this.this$0.f.c("Content-Type");
                if (strC != null) {
                    Pattern pattern = cg6.e;
                    try {
                        return xz8.E(strC);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                return null;
            }
        });
        this.c = fx8Var.k;
        this.d = fx8Var.l;
        this.e = fx8Var.e != null;
        this.f = fx8Var.f;
    }
}
