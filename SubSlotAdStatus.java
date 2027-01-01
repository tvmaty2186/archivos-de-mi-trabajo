package com.cms.ad.sdk.cache;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/cache/SubSlotAdStatus;", "", "<init>", "()V", "Idle", "Loading", "Show", "Lcom/cms/ad/sdk/cache/SubSlotAdStatus$Idle;", "Lcom/cms/ad/sdk/cache/SubSlotAdStatus$Loading;", "Lcom/cms/ad/sdk/cache/SubSlotAdStatus$Show;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SubSlotAdStatus {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/cms/ad/sdk/cache/SubSlotAdStatus$Idle;", "Lcom/cms/ad/sdk/cache/SubSlotAdStatus;", "<init>", "()V", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends SubSlotAdStatus {

        @NotNull
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/cms/ad/sdk/cache/SubSlotAdStatus$Loading;", "Lcom/cms/ad/sdk/cache/SubSlotAdStatus;", "<init>", "()V", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends SubSlotAdStatus {

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/cms/ad/sdk/cache/SubSlotAdStatus$Show;", "Lcom/cms/ad/sdk/cache/SubSlotAdStatus;", "<init>", "()V", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Show extends SubSlotAdStatus {

        @NotNull
        public static final Show INSTANCE = new Show();

        private Show() {
            super(null);
        }

        @NotNull
        public String toString() {
            return "Show";
        }
    }

    public /* synthetic */ SubSlotAdStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SubSlotAdStatus() {
    }
}
