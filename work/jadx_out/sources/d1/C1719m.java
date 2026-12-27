package d1;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: d1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1719m implements InterfaceC1716j {

    /* renamed from: b, reason: collision with root package name */
    public final Map f21074b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Map f21075c;

    public C1719m(Map map) {
        this.f21074b = Collections.unmodifiableMap(map);
    }

    public final HashMap a() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f21074b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                String str = ((C1718l) list.get(i6)).f21073a;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i6 != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put(entry.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public final Map b() {
        if (this.f21075c == null) {
            synchronized (this) {
                try {
                    if (this.f21075c == null) {
                        this.f21075c = Collections.unmodifiableMap(a());
                    }
                } finally {
                }
            }
        }
        return this.f21075c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1719m) {
            return this.f21074b.equals(((C1719m) obj).f21074b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21074b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f21074b + '}';
    }
}
