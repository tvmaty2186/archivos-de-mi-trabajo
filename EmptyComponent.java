package io.reactivex.internal.util;

import defpackage.am9;
import defpackage.bh7;
import defpackage.da6;
import defpackage.e1a;
import defpackage.ic7;
import defpackage.nj1;
import defpackage.ww2;
import defpackage.z0a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum EmptyComponent implements z0a, ic7, da6, am9, nj1, e1a, ww2 {
    INSTANCE;

    public static <T> ic7 asObserver() {
        return INSTANCE;
    }

    public static <T> z0a asSubscriber() {
        return INSTANCE;
    }

    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.z0a
    public void onError(Throwable th) {
        bh7.C(th);
    }

    @Override // defpackage.ic7
    public void onSubscribe(ww2 ww2Var) {
        ww2Var.dispose();
    }

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        e1aVar.cancel();
    }

    @Override // defpackage.e1a
    public void cancel() {
    }

    @Override // defpackage.ww2
    public void dispose() {
    }

    @Override // defpackage.z0a
    public void onComplete() {
    }

    @Override // defpackage.z0a
    public void onNext(Object obj) {
    }

    public void onSuccess(Object obj) {
    }

    @Override // defpackage.e1a
    public void request(long j) {
    }
}
