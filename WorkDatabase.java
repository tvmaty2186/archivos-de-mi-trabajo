package androidx.work.impl;

import android.content.Context;
import androidx.room.RoomDatabase;
import defpackage.cf2;
import defpackage.fvb;
import defpackage.lvb;
import defpackage.oub;
import defpackage.p5a;
import defpackage.q48;
import defpackage.ta1;
import defpackage.xub;
import defpackage.zub;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Companion", "oub", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class WorkDatabase extends RoomDatabase {

    @NotNull
    public static final oub Companion = new oub();

    @NotNull
    public static final WorkDatabase create(@NotNull Context context, @NotNull Executor executor, @NotNull ta1 ta1Var, boolean z) {
        Companion.getClass();
        return oub.a(context, executor, ta1Var, z);
    }

    public abstract cf2 dependencyDao();

    public abstract q48 preferenceDao();

    public abstract p5a systemIdInfoDao();

    public abstract xub workNameDao();

    public abstract zub workProgressDao();

    public abstract fvb workSpecDao();

    public abstract lvb workTagDao();
}
