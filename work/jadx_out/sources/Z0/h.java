package Z0;

import B1.S0;
import com.google.android.gms.internal.ads.ZD;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4221a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4222b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4223c;

    public h(S0 s02) {
        this.f4221a = s02.f330k;
        this.f4222b = s02.f331l;
        this.f4223c = s02.f332m;
    }

    public boolean a() {
        if ((this.f4223c || this.f4222b) && this.f4221a) {
            return true;
        }
        return false;
    }

    public ZD b() {
        if (!this.f4221a && (this.f4222b || this.f4223c)) {
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }
        return new ZD(this);
    }

    public h(boolean z5, boolean z6, boolean z7) {
        this.f4221a = z5;
        this.f4222b = z6;
        this.f4223c = z7;
    }
}
