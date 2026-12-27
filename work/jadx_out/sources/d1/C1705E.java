package d1;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: d1.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1705E implements s {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f21048b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* renamed from: a, reason: collision with root package name */
    public final Object f21049a;

    public C1705E(InterfaceC1704D interfaceC1704D) {
        this.f21049a = interfaceC1704D;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, d1.D] */
    @Override // d1.s
    public final r a(Object obj, int i6, int i7, X0.i iVar) {
        Uri uri = (Uri) obj;
        return new r(new r1.d(uri), this.f21049a.h(uri));
    }

    @Override // d1.s
    public final boolean b(Object obj) {
        return f21048b.contains(((Uri) obj).getScheme());
    }
}
