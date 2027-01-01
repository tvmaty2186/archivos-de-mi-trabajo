package io.reactivex.internal.util;

import defpackage.e1a;
import defpackage.ic7;
import defpackage.ww2;
import defpackage.z0a;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum NotificationLite {
    COMPLETE;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final ww2 upstream;

        public DisposableNotification(ww2 ww2Var) {
            this.upstream = ww2Var;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        final Throwable e;

        public ErrorNotification(Throwable th) {
            this.e = th;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ErrorNotification)) {
                return false;
            }
            Throwable th = this.e;
            Throwable th2 = ((ErrorNotification) obj).e;
            if (th != th2) {
                return th != null && th.equals(th2);
            }
            return true;
        }

        public int hashCode() {
            return this.e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final e1a upstream;

        public SubscriptionNotification(e1a e1aVar) {
            this.upstream = e1aVar;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    public static <T> boolean accept(Object obj, z0a z0aVar) {
        if (obj == COMPLETE) {
            z0aVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            z0aVar.onError(((ErrorNotification) obj).e);
            return true;
        }
        z0aVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, z0a z0aVar) {
        if (obj == COMPLETE) {
            z0aVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            z0aVar.onError(((ErrorNotification) obj).e);
            return true;
        }
        if (obj instanceof SubscriptionNotification) {
            z0aVar.onSubscribe(((SubscriptionNotification) obj).upstream);
            return false;
        }
        z0aVar.onNext(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(ww2 ww2Var) {
        return new DisposableNotification(ww2Var);
    }

    public static Object error(Throwable th) {
        return new ErrorNotification(th);
    }

    public static ww2 getDisposable(Object obj) {
        return ((DisposableNotification) obj).upstream;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).e;
    }

    public static e1a getSubscription(Object obj) {
        return ((SubscriptionNotification) obj).upstream;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static Object subscription(e1a e1aVar) {
        return new SubscriptionNotification(e1aVar);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, ic7 ic7Var) {
        if (obj == COMPLETE) {
            ic7Var.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            ic7Var.onError(((ErrorNotification) obj).e);
            return true;
        }
        ic7Var.onNext(obj);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static <T> boolean acceptFull(Object obj, ic7 ic7Var) {
        if (obj == COMPLETE) {
            ic7Var.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            ic7Var.onError(((ErrorNotification) obj).e);
            return true;
        }
        if (obj instanceof DisposableNotification) {
            ic7Var.onSubscribe(((DisposableNotification) obj).upstream);
            return false;
        }
        ic7Var.onNext(obj);
        return false;
    }
}
