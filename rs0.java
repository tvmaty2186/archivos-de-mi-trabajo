package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class rs0 extends f40 {
    @Override // defpackage.f40, defpackage.k74, defpackage.c74, java.util.AbstractMap
    public rs0 clone() {
        return (rs0) super.clone();
    }

    @Override // defpackage.f40, defpackage.k74, defpackage.c74
    public rs0 set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    @Override // defpackage.f40
    public rs0 setClientId(String str) {
        super.setClientId(str);
        return this;
    }

    @Override // defpackage.f40
    public rs0 setRedirectUri(String str) {
        super.setRedirectUri(str);
        return this;
    }

    @Override // defpackage.f40
    public rs0 setResponseTypes(Collection collection) {
        super.setResponseTypes(collection);
        return this;
    }

    @Override // defpackage.f40
    public rs0 setScopes(Collection collection) {
        super.setScopes(collection);
        return this;
    }

    @Override // defpackage.f40
    public rs0 setState(String str) {
        super.setState(str);
        return this;
    }
}
