package defpackage;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a09 implements b09 {

    @NotNull
    private final String identityHash;

    @NotNull
    private final String legacyIdentityHash;
    private final int version;

    public a09(int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.version = i2;
        this.identityHash = str;
        this.legacyIdentityHash = str2;
    }

    public abstract void createAllTables(g29 g29Var);

    public abstract void dropAllTables(g29 g29Var);

    @NotNull
    public final String getIdentityHash() {
        return this.identityHash;
    }

    @NotNull
    public final String getLegacyIdentityHash() {
        return this.legacyIdentityHash;
    }

    public final int getVersion() {
        return this.version;
    }

    public abstract void onCreate(g29 g29Var);

    public abstract void onOpen(g29 g29Var);

    public abstract void onPostMigrate(g29 g29Var);

    public abstract void onPreMigrate(g29 g29Var);

    public abstract zz8 onValidateSchema(g29 g29Var);
}
