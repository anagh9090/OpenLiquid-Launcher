package t;

import java.util.concurrent.CancellationException;

/* renamed from: t.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2120a {

    /* renamed from: b, reason: collision with root package name */
    public static final C2120a f24070b;

    /* renamed from: c, reason: collision with root package name */
    public static final C2120a f24071c;

    /* renamed from: a, reason: collision with root package name */
    public final CancellationException f24072a;

    static {
        if (g.f24086n) {
            f24071c = null;
            f24070b = null;
        } else {
            f24071c = new C2120a(false, null);
            f24070b = new C2120a(true, null);
        }
    }

    public C2120a(boolean z5, CancellationException cancellationException) {
        this.f24072a = cancellationException;
    }
}
