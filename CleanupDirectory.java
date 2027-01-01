package com.unity3d.services.core.network.domain;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.unity3d.ads.core.log.Logger;
import defpackage.jx2;
import defpackage.mb9;
import defpackage.om3;
import defpackage.pn3;
import defpackage.qn3;
import defpackage.rb9;
import defpackage.ti1;
import defpackage.um3;
import defpackage.xo;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/unity3d/services/core/network/domain/CleanupDirectory;", "", "logger", "Lcom/unity3d/ads/core/log/Logger;", "<init>", "(Lcom/unity3d/ads/core/log/Logger;)V", "invoke", "", "directory", "Ljava/io/File;", "sizeLimitMb", "", "ageLimitMs", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CleanupDirectory {

    @NotNull
    private final Logger logger;

    public CleanupDirectory(@NotNull Logger logger) {
        logger.getClass();
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair invoke$lambda$3(Pair pair, File file) {
        pair.getClass();
        file.getClass();
        return new Pair(Long.valueOf(((Number) pair.component1()).longValue() - file.length()), CollectionsKt.c0((List) pair.component2(), file));
    }

    public final void invoke(@NotNull File directory, int sizeLimitMb, long ageLimitMs) {
        Object next;
        List list;
        directory.getClass();
        if (!directory.exists() || !directory.isDirectory()) {
            this.logger.debug("Directory does not exist or is not a directory: " + directory + ", nothing to clean up.");
            return;
        }
        om3 om3VarJ = um3.j(directory, FileWalkDirection.TOP_DOWN);
        CleanupDirectory$invoke$cachedFiles$1 cleanupDirectory$invoke$cachedFiles$1 = CleanupDirectory$invoke$cachedFiles$1.INSTANCE;
        cleanupDirectory$invoke$cachedFiles$1.getClass();
        qn3 qn3Var = new qn3(om3VarJ, true, cleanupDirectory$invoke$cachedFiles$1);
        pn3 pn3Var = new pn3(qn3Var);
        long length = 0;
        long length2 = 0;
        while (pn3Var.hasNext()) {
            length2 += ((File) pn3Var.next()).length();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        pn3 pn3Var2 = new pn3(qn3Var);
        while (pn3Var2.hasNext()) {
            Object next2 = pn3Var2.next();
            if (((File) next2).lastModified() + ageLimitMs < jCurrentTimeMillis) {
                arrayList.add(next2);
            } else {
                arrayList2.add(next2);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list2 = (List) pair.component1();
        List list3 = (List) pair.component2();
        List list4 = list2;
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            length += ((File) it.next()).length();
        }
        long j = length2 - length;
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
        long j2 = sizeLimitMb * ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        if (j > j2) {
            mb9 mb9VarA = rb9.a((Function2) a.l(new jx2(CollectionsKt.F(list3), new Comparator() { // from class: com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ti1.b(Long.valueOf(((File) t).lastModified()), Long.valueOf(((File) t2).lastModified()));
                }
            }, 2), new Pair(Long.valueOf(j), EmptyList.INSTANCE), new xo(11)).b);
            do {
                if (!mb9VarA.hasNext()) {
                    next = null;
                    break;
                }
                next = mb9VarA.next();
            } while (((Number) ((Pair) next).component1()).longValue() > j2);
            Pair pair2 = (Pair) next;
            if (pair2 != null && (list = (List) pair2.component2()) != null) {
                list3 = list;
            }
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                ((File) it3.next()).delete();
            }
        }
    }
}
