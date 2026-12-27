package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6268a = new LinkedHashMap();

    public final void a() {
        for (K k5 : this.f6268a.values()) {
            HashMap hashMap = k5.f6263a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        for (Object obj : k5.f6263a.values()) {
                            if (obj instanceof Closeable) {
                                try {
                                    ((Closeable) obj).close();
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = k5.f6264b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        for (Closeable closeable : k5.f6264b) {
                            if (AbstractC1854a.v(closeable)) {
                                try {
                                    closeable.close();
                                } catch (IOException e4) {
                                    throw new RuntimeException(e4);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
            k5.a();
        }
        this.f6268a.clear();
    }
}
