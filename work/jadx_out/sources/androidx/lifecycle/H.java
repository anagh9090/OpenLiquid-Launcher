package androidx.lifecycle;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import java.util.Iterator;
import java.util.Map;
import v0.InterfaceC2165c;

/* loaded from: classes.dex */
public final class H implements InterfaceC2165c {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.D f6255a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6256b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f6257c;

    /* renamed from: d, reason: collision with root package name */
    public final v4.e f6258d;

    public H(com.google.android.gms.ads.internal.util.D d6, ComponentActivity componentActivity) {
        I4.d.e(d6, "savedStateRegistry");
        this.f6255a = d6;
        this.f6258d = new v4.e(new G(0, componentActivity));
    }

    @Override // v0.InterfaceC2165c
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6257c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((I) this.f6258d.a()).f6259c.entrySet().iterator();
        if (!it.hasNext()) {
            this.f6256b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getValue().getClass();
        throw new ClassCastException();
    }
}
