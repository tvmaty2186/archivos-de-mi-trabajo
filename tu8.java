package defpackage;

import java.io.File;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tu8 {

    @NotNull
    public static final su8 Companion = new su8();

    @ff2
    @NotNull
    public static final tu8 create(@Nullable cg6 cg6Var, @NotNull byte[] bArr) {
        su8 su8Var = Companion;
        su8Var.getClass();
        bArr.getClass();
        return su8.c(su8Var, cg6Var, bArr, 0, 12);
    }

    public abstract long contentLength();

    public abstract cg6 contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(kt0 kt0Var);

    @ff2
    @NotNull
    public static final tu8 create(@Nullable cg6 cg6Var, @NotNull File file) {
        Companion.getClass();
        file.getClass();
        return new qu8(cg6Var, file, 0);
    }

    @ff2
    @NotNull
    public static final tu8 create(@Nullable cg6 cg6Var, @NotNull byte[] bArr, int i2) {
        su8 su8Var = Companion;
        su8Var.getClass();
        bArr.getClass();
        return su8.c(su8Var, cg6Var, bArr, i2, 8);
    }

    @NotNull
    public static final tu8 create(@NotNull String str, @Nullable cg6 cg6Var) {
        Companion.getClass();
        return su8.b(str, cg6Var);
    }

    @NotNull
    public static final tu8 create(@NotNull byte[] bArr) {
        su8 su8Var = Companion;
        su8Var.getClass();
        bArr.getClass();
        return su8.d(su8Var, bArr, null, 0, 7);
    }

    @NotNull
    public static final tu8 create(@NotNull byte[] bArr, @Nullable cg6 cg6Var) {
        su8 su8Var = Companion;
        su8Var.getClass();
        bArr.getClass();
        return su8.d(su8Var, bArr, cg6Var, 0, 6);
    }

    @NotNull
    public static final tu8 create(@NotNull byte[] bArr, @Nullable cg6 cg6Var, int i2) {
        su8 su8Var = Companion;
        su8Var.getClass();
        bArr.getClass();
        return su8.d(su8Var, bArr, cg6Var, i2, 4);
    }

    @NotNull
    public static final tu8 create(@NotNull byte[] bArr, @Nullable cg6 cg6Var, int i2, int i3) {
        Companion.getClass();
        return su8.a(cg6Var, bArr, i2, i3);
    }

    @ff2
    @NotNull
    public static final tu8 create(@Nullable cg6 cg6Var, @NotNull ByteString byteString) {
        Companion.getClass();
        byteString.getClass();
        return new qu8(cg6Var, byteString, 1);
    }

    @NotNull
    public static final tu8 create(@NotNull ByteString byteString, @Nullable cg6 cg6Var) {
        Companion.getClass();
        byteString.getClass();
        return new qu8(cg6Var, byteString, 1);
    }

    @NotNull
    public static final tu8 create(@NotNull File file, @Nullable cg6 cg6Var) {
        Companion.getClass();
        file.getClass();
        return new qu8(cg6Var, file, 0);
    }

    @ff2
    @NotNull
    public static final tu8 create(@Nullable cg6 cg6Var, @NotNull String str) {
        Companion.getClass();
        str.getClass();
        return su8.b(str, cg6Var);
    }

    @ff2
    @NotNull
    public static final tu8 create(@Nullable cg6 cg6Var, @NotNull byte[] bArr, int i2, int i3) {
        Companion.getClass();
        bArr.getClass();
        return su8.a(cg6Var, bArr, i2, i3);
    }
}
