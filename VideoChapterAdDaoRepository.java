package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.unity3d.services.core.fid.Constants;
import defpackage.px8;
import defpackage.tka;
import defpackage.xxa;
import defpackage.yz0;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/database/VideoChapterAdDaoRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "insertOrReplace", "", "entity", "Lcom/newleaf/app/android/victor/database/VideoChapterAdEntity;", "queryWithId", "chapterId", "", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VideoChapterAdDaoRepository {

    @NotNull
    private static final String TAG = "CMS";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy instance$delegate = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new tka(19));

    private VideoChapterAdDaoRepository() {
    }

    private final VictorRoomDao getDao() {
        VictorRoomDatabase database;
        DatabaseHelper databaseHelper = DatabaseHelper.getInstance();
        if (databaseHelper == null || (database = databaseHelper.getDatabase()) == null) {
            return null;
        }
        return database.victorDao();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoChapterAdDaoRepository instance_delegate$lambda$0() {
        return new VideoChapterAdDaoRepository();
    }

    public final long insertOrReplace(@NotNull VideoChapterAdEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                return dao.upsertVideoChapterAd(entity);
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    @Nullable
    public final VideoChapterAdEntity queryWithId(@NotNull String chapterId) {
        chapterId.getClass();
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            String str = xxa.a.z() + chapterId;
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                VideoChapterAdEntity videoChapterAdEntityFindVideoChapterAd = dao.findVideoChapterAd(str);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("VideoChapterAd", "VideoChapterAdDaoRepository.queryWithId", "findVideoChapterAd", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return videoChapterAdEntityFindVideoChapterAd;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return videoChapterAdEntityFindVideoChapterAd;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime3 < 30) {
                        throw th3;
                    }
                    try {
                        px8 px8Var3 = Result.Companion;
                        String name2 = Thread.currentThread().getName();
                        name2.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("VideoChapterAd", "VideoChapterAdDaoRepository.queryWithId", "findVideoChapterAd", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                        Result.m806constructorimpl(Unit.a);
                        throw th3;
                    } catch (Throwable th4) {
                        px8 px8Var4 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th4));
                        throw th3;
                    }
                }
            }
        } catch (Exception e) {
            yz0.n(e, "dao query exception ", TAG);
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/newleaf/app/android/victor/database/VideoChapterAdDaoRepository$Companion;", "", "<init>", "()V", "TAG", "", "instance", "Lcom/newleaf/app/android/victor/database/VideoChapterAdDaoRepository;", Constants.GET_INSTANCE, "()Lcom/newleaf/app/android/victor/database/VideoChapterAdDaoRepository;", "instance$delegate", "Lkotlin/Lazy;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VideoChapterAdDaoRepository getInstance() {
            return (VideoChapterAdDaoRepository) VideoChapterAdDaoRepository.instance$delegate.getValue();
        }

        private Companion() {
        }
    }
}
