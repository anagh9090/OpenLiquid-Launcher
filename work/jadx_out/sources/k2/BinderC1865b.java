package k2;

import android.os.Bundle;
import i2.AbstractBinderC1824a;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: k2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1865b extends AbstractBinderC1824a {

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReference f21997l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f21998m;

    public BinderC1865b() {
        super(2);
        attachInterface(this, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f21997l = new AtomicReference();
    }

    public static final Object d3(Bundle bundle, Class cls) {
        Object obj;
        if (bundle != null && (obj = bundle.get("r")) != null) {
            return cls.cast(obj);
        }
        return null;
    }

    public final Bundle A2(long j6) {
        Bundle bundle;
        synchronized (this.f21997l) {
            if (!this.f21998m) {
                try {
                    this.f21997l.wait(j6);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f21997l.get();
        }
        return bundle;
    }

    public final void U2(Bundle bundle) {
        synchronized (this.f21997l) {
            try {
                try {
                    this.f21997l.set(bundle);
                    this.f21998m = true;
                } finally {
                    this.f21997l.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
