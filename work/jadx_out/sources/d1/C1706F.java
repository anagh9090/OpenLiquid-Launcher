package d1;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: d1.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1706F implements s {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f21050b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a, reason: collision with root package name */
    public final s f21051a;

    public C1706F(s sVar) {
        this.f21051a = sVar;
    }

    @Override // d1.s
    public final r a(Object obj, int i6, int i7, X0.i iVar) {
        return this.f21051a.a(new C1715i(((Uri) obj).toString()), i6, i7, iVar);
    }

    @Override // d1.s
    public final boolean b(Object obj) {
        return f21050b.contains(((Uri) obj).getScheme());
    }
}
