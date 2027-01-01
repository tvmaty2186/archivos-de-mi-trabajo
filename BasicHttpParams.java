package org.apache.http.params;

import defpackage.gm4;
import defpackage.w0;
import defpackage.zg0;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class BasicHttpParams extends w0 implements Serializable, Cloneable {
    private static final long serialVersionUID = -7086398485908701455L;
    private final Map<String, Object> parameters = new ConcurrentHashMap();

    public void clear() {
        this.parameters.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        BasicHttpParams basicHttpParams = (BasicHttpParams) super.clone();
        copyParams(basicHttpParams);
        return basicHttpParams;
    }

    public gm4 copy() {
        try {
            return (gm4) clone();
        } catch (CloneNotSupportedException unused) {
            zg0.v("Cloning not supported");
            return null;
        }
    }

    public void copyParams(gm4 gm4Var) {
        for (Map.Entry<String, Object> entry : this.parameters.entrySet()) {
            gm4Var.setParameter(entry.getKey(), entry.getValue());
        }
    }

    public Set<String> getNames() {
        return new HashSet(this.parameters.keySet());
    }

    @Override // defpackage.gm4
    public Object getParameter(String str) {
        return this.parameters.get(str);
    }

    public boolean isParameterSet(String str) {
        return getParameter(str) != null;
    }

    public boolean isParameterSetLocally(String str) {
        return this.parameters.get(str) != null;
    }

    public boolean removeParameter(String str) {
        if (!this.parameters.containsKey(str)) {
            return false;
        }
        this.parameters.remove(str);
        return true;
    }

    @Override // defpackage.gm4
    public gm4 setParameter(String str, Object obj) {
        if (str == null) {
            return this;
        }
        Map<String, Object> map = this.parameters;
        if (obj != null) {
            map.put(str, obj);
            return this;
        }
        map.remove(str);
        return this;
    }

    public void setParameters(String[] strArr, Object obj) {
        for (String str : strArr) {
            setParameter(str, obj);
        }
    }

    public String toString() {
        return "[parameters=" + this.parameters + "]";
    }
}
