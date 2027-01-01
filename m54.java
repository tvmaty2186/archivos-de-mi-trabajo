package defpackage;

import io.bidmachine.AdsFormat;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.ads.networks.gam_dynamic.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m54 {
    public final b7a a;
    public final ArrayList b = new ArrayList();
    public final Object c = new Object();
    public final WeakHashMap d = new WeakHashMap();
    public final Object e = new Object();

    public m54(String str) {
        this.a = new b7a(do3.i(str, "AdManager"));
    }

    public final e a(AdsFormat adsFormat) {
        synchronized (this.c) {
            try {
                int size = this.b.size() - 1;
                while (true) {
                    if (size < 0) {
                        return null;
                    }
                    e eVar = (e) this.b.get(size);
                    if (eVar.c == adsFormat && !e(eVar)) {
                        return eVar;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(AdsFormat adsFormat) {
        int i2;
        synchronized (this.c) {
            try {
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    if (((e) obj).c == adsFormat) {
                        i2++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public final e c(NetworkAdUnit networkAdUnit) {
        e eVar;
        synchronized (this.e) {
            eVar = (e) this.d.get(networkAdUnit);
        }
        return eVar;
    }

    public final int d(AdsFormat adsFormat) {
        int i2;
        synchronized (this.e) {
            try {
                Iterator it = this.d.values().iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((e) it.next()).c == adsFormat) {
                        i2++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public final boolean e(e eVar) {
        boolean zContainsValue;
        synchronized (this.e) {
            zContainsValue = this.d.containsValue(eVar);
        }
        return zContainsValue;
    }

    public final boolean f(e eVar) {
        boolean zRemove;
        synchronized (this.c) {
            try {
                zRemove = this.b.remove(eVar);
                if (zRemove) {
                    az5.b(this.a, new k54(this, eVar, 0));
                }
                j(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemove;
    }

    public final e g(NetworkAdUnit networkAdUnit, AdsFormat adsFormat) {
        int i2;
        e eVar;
        synchronized (this.c) {
            try {
                synchronized (this.c) {
                    try {
                        ArrayList arrayList = this.b;
                        int size = arrayList.size();
                        i2 = 0;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                eVar = null;
                                break;
                            }
                            Object obj = arrayList.get(i3);
                            i3++;
                            eVar = (e) obj;
                            if (eVar.c == adsFormat && !e(eVar)) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (eVar == null) {
                    return null;
                }
                synchronized (this.e) {
                    az5.b(this.a, new j54(this, networkAdUnit, eVar, i2));
                    this.d.put(networkAdUnit, eVar);
                }
                return eVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(e eVar) {
        synchronized (this.c) {
            try {
                if (this.b.contains(eVar)) {
                    return;
                }
                this.b.add(eVar);
                Collections.sort(this.b, new u(29));
                az5.b(this.a, new k54(this, eVar, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(NetworkAdUnit networkAdUnit) {
        synchronized (this.e) {
            try {
                e eVar = (e) this.d.remove(networkAdUnit);
                if (eVar != null) {
                    az5.b(this.a, new j54(this, networkAdUnit, eVar, 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(e eVar) {
        synchronized (this.e) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : this.d.entrySet()) {
                    if (((e) entry.getValue()).equals(eVar)) {
                        arrayList.add((NetworkAdUnit) entry.getKey());
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    i((NetworkAdUnit) obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
