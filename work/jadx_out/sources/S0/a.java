package S0;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f3017c;

    /* renamed from: d, reason: collision with root package name */
    public static final a f3018d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3019a;

    /* renamed from: b, reason: collision with root package name */
    public final CancellationException f3020b;

    static {
        if (i.f3036n) {
            f3018d = null;
            f3017c = null;
        } else {
            f3018d = new a(false, null);
            f3017c = new a(true, null);
        }
    }

    public a(boolean z5, CancellationException cancellationException) {
        this.f3019a = z5;
        this.f3020b = cancellationException;
    }
}
