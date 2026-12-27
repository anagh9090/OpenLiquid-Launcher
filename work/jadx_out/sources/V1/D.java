package V1;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.ads.Xs;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import k0.AbstractC1854a;
import r.C2044j;

/* loaded from: classes.dex */
public final class D extends androidx.fragment.app.o implements f {
    public static final WeakHashMap f0 = new WeakHashMap();

    /* renamed from: c0, reason: collision with root package name */
    public final Map f3673c0 = Collections.synchronizedMap(new C2044j(0));

    /* renamed from: d0, reason: collision with root package name */
    public int f3674d0 = 0;

    /* renamed from: e0, reason: collision with root package name */
    public Bundle f3675e0;

    @Override // androidx.fragment.app.o
    public final void C() {
        this.f6183N = true;
        this.f3674d0 = 3;
        Iterator it = this.f3673c0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e();
        }
    }

    @Override // androidx.fragment.app.o
    public final void D(Bundle bundle) {
        for (Map.Entry entry : this.f3673c0.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).f(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.o
    public final void E() {
        this.f6183N = true;
        this.f3674d0 = 2;
        Iterator it = this.f3673c0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    @Override // androidx.fragment.app.o
    public final void F() {
        this.f6183N = true;
        this.f3674d0 = 4;
        Iterator it = this.f3673c0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    public final LifecycleCallback U(Class cls, String str) {
        return (LifecycleCallback) cls.cast(this.f3673c0.get(str));
    }

    @Override // V1.f
    public final void c(String str, LifecycleCallback lifecycleCallback) {
        Map map = this.f3673c0;
        if (!map.containsKey(str)) {
            map.put(str, lifecycleCallback);
            if (this.f3674d0 > 0) {
                new Xs(Looper.getMainLooper(), 2).post(new B3.g(this, lifecycleCallback, str, 11));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(AbstractC1854a.o("LifecycleCallback with tag ", str, " already added to this fragment."));
    }

    @Override // androidx.fragment.app.o
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f3673c0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.o
    public final void r(int i6, int i7, Intent intent) {
        super.r(i6, i7, intent);
        Iterator it = this.f3673c0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).c(i6, i7, intent);
        }
    }

    @Override // androidx.fragment.app.o
    public final void w(Bundle bundle) {
        Bundle bundle2;
        super.w(bundle);
        this.f3674d0 = 1;
        this.f3675e0 = bundle;
        for (Map.Entry entry : this.f3673c0.entrySet()) {
            LifecycleCallback lifecycleCallback = (LifecycleCallback) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            lifecycleCallback.d(bundle2);
        }
    }

    @Override // androidx.fragment.app.o
    public final void y() {
        this.f6183N = true;
        this.f3674d0 = 5;
        Iterator it = this.f3673c0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).getClass();
        }
    }
}
